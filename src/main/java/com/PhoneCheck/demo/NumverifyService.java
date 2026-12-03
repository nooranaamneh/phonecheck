
package com.PhoneCheck.demo;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestClientResponseException;

@Service
public class NumverifyService {

    private final RestClient restClient = RestClient.create();

    public PhoneValidationResponse validatePhone(String number) {

        String apiKey = System.getenv("NUMVERIFY_API_KEY");

        if (apiKey == null || apiKey.trim().isEmpty()) {
            throw new RuntimeException("Numverify API Key is missing!");
        }

        try {
            PhoneValidationResponse response = restClient.get()
                    .uri(uriBuilder -> uriBuilder
                            .scheme("https")
                            .host("apilayer.net")
                            .path("/api/validate")
                            .queryParam("access_key", apiKey.trim())
                            .queryParam("number", number)
                            .build())
                    .retrieve()
                    .body(PhoneValidationResponse.class);

            return response;

        } catch (RestClientResponseException e) {
            throw new RuntimeException(
                    "Numverify API returned an error. Status: "
                            + e.getStatusCode().value()
            );

        } catch (RestClientException e) {
            throw new RuntimeException(
                    "Could not connect to Numverify API. Please try again later."
            );
        }
    }
}

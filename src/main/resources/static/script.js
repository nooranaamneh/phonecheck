let contacts = [];

const contactForm = document.getElementById("contactForm");
const searchInput = document.getElementById("searchInput");

async function loadContacts() {
    try {
        const res = await fetch("/api/phones");
        const data = await res.json();

        contacts = data.map(function(c) {
            return {
                id: c.id,
                name: c.name || "---",
                phone: c.internationalFormat || c.number,
                country: c.countryName || "Unknown",
                countryCode: c.countryCode || ""
            };
        });

        renderContacts();
    } catch (error) {
        console.log("Error loading contacts:", error);
    }
}

contactForm.addEventListener("submit", async function(event) {

    event.preventDefault();

    const name = document.getElementById("contactName").value.trim();
    const phone = document.getElementById("phoneNumber").value.trim();

    try {

        const response = await fetch(
            "/api/phones/validate?number=" + encodeURIComponent(phone) +
            "&name=" + encodeURIComponent(name)
        );

        const data = await response.json();

        if (!response.ok) {
            alert(data.message || "Something went wrong!");
            return;
        }

        document.getElementById("resultPhone").textContent =
            data.international_format || data.number || "---";
        document.getElementById("resultCountry").textContent =
            data.country_name || "---";
        document.getElementById("resultCarrier").textContent =
            data.carrier || "---";
        document.getElementById("resultType").textContent =
            data.line_type || "---";

        const status = document.getElementById("validationStatus");

        if (data.valid) {

            status.textContent = "Valid";
            status.className = "status-badge valid";

            document.getElementById("countryCode").value =
                data.country_code || "";

            contactForm.reset();

            await loadContacts();   // reload from the database

            alert("Contact added successfully!");

        } else {

            status.textContent = "Invalid";
            status.className = "status-badge invalid";

            alert("This phone number is invalid. Contact was not saved.");
        }

    } catch (error) {
        console.log("Error:", error);
        alert("Could not connect to the server!");
    }

});

function renderContacts(contactList = contacts) {

    const table = document.getElementById("contactsTable");
    table.innerHTML = "";

    if (contactList.length === 0) {

        const row = document.createElement("tr");
        const cell = document.createElement("td");

        cell.colSpan = 5;
        cell.className = "empty-message";
        cell.textContent = "No contacts found.";

        row.appendChild(cell);
        table.appendChild(row);

        updateDashboard();
        return;
    }

    contactList.forEach(function(contact) {

        const row = document.createElement("tr");

        const nameCell = document.createElement("td");
        nameCell.textContent = contact.name;

        const phoneCell = document.createElement("td");
        phoneCell.textContent = contact.phone;

        const countryCell = document.createElement("td");
        countryCell.textContent = contact.country;

        const statusCell = document.createElement("td");
        const badge = document.createElement("span");
        badge.textContent = "Valid";
        badge.className = "status-badge valid";
        statusCell.appendChild(badge);

        const actionCell = document.createElement("td");
        const deleteButton = document.createElement("button");
        deleteButton.textContent = "Delete";
        deleteButton.className = "delete-btn";

        deleteButton.addEventListener("click", async function() {
            try {
                await fetch("/api/phones/" + contact.id, { method: "DELETE" });
                await loadContacts();
            } catch (error) {
                alert("Could not delete the contact!");
            }
        });

        actionCell.appendChild(deleteButton);

        row.appendChild(nameCell);
        row.appendChild(phoneCell);
        row.appendChild(countryCell);
        row.appendChild(statusCell);
        row.appendChild(actionCell);

        table.appendChild(row);
    });

    updateDashboard();
}

searchInput.addEventListener("input", function() {

    const searchValue = searchInput.value.toLowerCase();

    const filteredContacts = contacts.filter(function(contact) {
        return contact.name.toLowerCase().includes(searchValue) ||
            contact.phone.toLowerCase().includes(searchValue);
    });

    renderContacts(filteredContacts);
});

function updateDashboard() {

    document.getElementById("totalContacts").textContent = contacts.length;
    document.getElementById("validContacts").textContent = contacts.length;
    document.getElementById("invalidContacts").textContent = 0;

    const countries = new Set(
        contacts.map(function(contact) {
            return contact.country;
        })
    );

    document.getElementById("totalCountries").textContent = countries.size;
}

loadContacts();
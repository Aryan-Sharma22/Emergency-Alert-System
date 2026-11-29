
// const contactForm = document.getElementById("contactForm");
// const alertForm = document.getElementById("alertForm");

// async function apiRequest(url, method = "GET", data = null) {

//     const options = {
//         method: method
//     };

//     if (data) {
//         options.headers = {
//             "Content-Type": "application/x-www-form-urlencoded"
//         };

//         options.body = new URLSearchParams(data);
//     }

//     const response = await fetch(url, options);

//     const result = await response.json();

//     if (!response.ok) {
//         throw new Error(result.message || "Request failed");
//     }

//     return result;
// }

// function showMessage(elementId, message) {
//     document.getElementById(elementId).textContent = message;
// }

// // Load registered contacts
// async function loadContacts() {

//     try {
//         const contacts = await apiRequest("/api/contacts");

//         document.getElementById("contactCount").textContent =
//             contacts.length;

//         const list = document.getElementById("contactList");

//         if (contacts.length === 0) {
//             list.innerHTML = "<p>No contacts registered.</p>";
//             return;
//         }

//         list.innerHTML = "";

//         contacts.forEach(contact => {

//             const item = document.createElement("div");
//             item.className = "contact-item";

//             const name = document.createElement("strong");
//             name.textContent = contact.name;

//             const details = document.createElement("p");
//             details.textContent =
//                 `${contact.phone} | ${contact.relationship}`;

//             item.append(name, details);
//             list.appendChild(item);
//         });

//     } catch (error) {
//         console.error(error);
//     }
// }

// // Register a contact
// contactForm.addEventListener("submit", async (event) => {

//     event.preventDefault();

//     try {
//         const result = await apiRequest(
//             "/api/contacts",
//             "POST",
//             {
//                 name: document.getElementById("contactName").value,
//                 phone: document.getElementById("contactPhone").value,
//                 relationship: document.getElementById("relationship").value
//             }
//         );

//         alert(result.message);
//         contactForm.reset();

//         loadContacts();

//     } catch (error) {
//         alert(error.message);
//     }
// });

// // Create an SOS alert
// alertForm.addEventListener("submit", async (event) => {

//     event.preventDefault();

//     try {
//         const result = await apiRequest(
//             "/api/alerts",
//             "POST",
//             {
//                 description:
//                     document.getElementById("description").value,

//                 severity:
//                     document.getElementById("severity").value
//             }
//         );

//         alert(result.message);

//         alertForm.reset();

//         loadNotifications();

//     } catch (error) {
//         alert(error.message);
//     }
// });

// // Process highest-priority alert
// document.getElementById("processBtn").addEventListener(
//     "click", async () => {

//         try {
//             const result = await apiRequest(
//                 "/api/process",
//                 "POST"
//             );

//             showMessage(
//                 "processMessage",
//                 result.message + " | Alert ID: " + result.alertId
//             );

//         } catch (error) {
//             showMessage("processMessage", error.message);
//         }
//     }
// );

// // Initial page loading
// async function loadNotifications() {

//     // Notification history endpoint will be connected next.
//     document.getElementById("notificationCount").textContent = "-";
// }

// loadContacts();

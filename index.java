// Data for your superbike inventory
const superBikes = [
    { name: "Apex Sport 1000", price: "$22,000", speed: "299 km/h" },
    { name: "Thunder Cruiser", price: "$18,500", speed: "240 km/h" },
    { name: "Velocity Racer", price: "$25,000", speed: "310 km/h" }
];

// Function to dynamically render bike cards to the page
function displayBikes() {
    const container = document.getElementById('bike-container');
    superBikes.forEach(bike => {
        const bikeCard = document.createElement('div');
        bikeCard.className = 'bike-card';
        bikeCard.innerHTML = `
            <h3>${bike.name}</h3>
            <p>Price: ${bike.price}</p>
            <p>Top Speed: ${bike.speed}</p>
            <button onclick="alert('Inquiry sent for ${bike.name}')">View Details</button>
        `;
        container.appendChild(bikeCard);
    });
}

// Initialize the display when the page loads
document.addEventListener('DOMContentLoaded', displayBikes);

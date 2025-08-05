document.addEventListener('DOMContentLoaded', () => {
    console.log('DOM is fully loaded and parsed.');

    const searchInput = document.querySelector('.search-bar input[type="text"]');
    const searchResultsContainer = document.querySelector('.search-results');
    const categoryItems = document.querySelectorAll('.categories .category-item');
    const restaurantGrid = document.querySelector('.restaurant-grid');
    const cartItemCount = document.getElementById('cart-item-count');
    const currentLocationDisplay = document.getElementById('current-location-display');
    const changeLocationBtn = document.getElementById('change-location-btn');
    const locationModal = document.getElementById('location-modal');
    const modalBackdrop = document.getElementById('modal-backdrop');
    const newLocationInput = document.getElementById('new-location-input');
    const updateLocationBtn = document.getElementById('update-location-btn');
    const cancelLocationBtn = document.getElementById('cancel-location-btn');
    let currentCity = 'Greater Noida'; // Default city
    let cart = [];

    function updateCartBadge() {
        cartItemCount.textContent = cart.length;
    }

    function displayCurrentLocation(location) {
        currentLocationDisplay.textContent = location;
    }

    // --- Function to Load Restaurants Based on Location and Category ---
    async function loadRestaurants(city, category) {
        restaurantGrid.innerHTML = '<p>Loading restaurants...</p>';
        try {
            const response = await fetch(`/api/restaurants?city=${city}&category=${category}`); // Backend API
            if (!response.ok) {
                throw new Error(`HTTP error! status: ${response.status}`);
            }
            const restaurants = await response.json();
            displayRestaurants(restaurants);
        } catch (error) {
            console.error('Error fetching restaurants:', error);
            restaurantGrid.innerHTML = '<p>Error loading restaurants.</p>';
        }
    }

    // --- Function to Display Restaurants (unchanged) ---
    function displayRestaurants(restaurants) { /* ... */ }

    // --- Basic Add to Cart Functionality (unchanged) ---
    function addToCart(item) { /* ... */ }

    // --- Enhanced Search Functionality (needs backend integration with location) ---
    searchInput.addEventListener('input', async function() {
        const searchTerm = this.value.trim();
        searchResultsContainer.innerHTML = '';
        if (searchTerm.length > 2) {
            try {
                const response = await fetch(`/api/search?city=${currentCity}&query=${searchTerm}`); // Include city
                if (!response.ok) {
                    throw new Error(`HTTP error! status: ${response.status}`);
                }
                const results = await response.json();
                // ... (display search results) ...
            } catch (error) {
                console.error('Error fetching search results:', error);
            }
        } else {
            searchResultsContainer.style.display = 'none';
        }
    });
    document.addEventListener('click', (event) => { /* ... */ });

    // --- Category Selection and Restaurant Loading (now includes city) ---
    categoryItems.forEach(item => {
        item.addEventListener('click', async function(event) {
            event.preventDefault();
            categoryItems.forEach(cat => cat.classList.remove('active'));
            this.classList.add('active');
            const category = this.dataset.category;
            console.log(`Category selected: ${category} in ${currentCity}`);
            await loadRestaurants(currentCity, category);
        });
    });

    // --- Handle "Change Location" Button Click ---
    changeLocationBtn.addEventListener('click', () => {
        locationModal.style.display = 'block';
        modalBackdrop.style.display = 'block';
        newLocationInput.value = currentCity; // Pre-fill with current city
    });

    // --- Handle "Update Location" Button Click ---
    updateLocationBtn.addEventListener('click', async () => {
        const newCity = newLocationInput.value.trim();
        if (newCity) {
            currentCity = newCity;
            displayCurrentLocation(currentCity);
            locationModal.style.display = 'none';
            modalBackdrop.style.display = 'none';
            await loadRestaurants(currentCity, 'All'); // Reload restaurants for the new city (default category)
        } else {
            alert('Please enter a location.');
        }
    });

    // --- Handle "Cancel" Button Click ---
    cancelLocationBtn.addEventListener('click', () => {
        locationModal.style.display = 'none';
        modalBackdrop.style.display = 'none';
    });

    // --- Load default restaurants on page load for the initial city ---
    loadRestaurants(currentCity, 'All');
    displayCurrentLocation(currentCity);

    // --- Basic Bottom Navigation Highlighting (unchanged) ---
    const navItems = document.querySelectorAll('.bottom-nav .nav-item');
    navItems.forEach(item => { /* ... */ });

    // --- Optional: Implement Promotion Banner Auto-Scroll (unchanged) ---
    const promotionSection = document.querySelector('.promotions');
    if (promotionSection) { /* ... */ }
});
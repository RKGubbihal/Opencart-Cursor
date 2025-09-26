// E-commerce UI JavaScript functionality

document.addEventListener('DOMContentLoaded', function() {
    // Initialize the application
    initializeApp();
});

function initializeApp() {
    // Set up event listeners
    setupCurrencySelector();
    setupAddToCartButtons();
    setupCategoryNavigation();
    setupResponsiveNavigation();
    loadProductsFromAPI();
    updateCartDisplay();
}

// Load products from backend API
async function loadProductsFromAPI() {
    try {
        const products = await apiClient.getFeaturedProducts();
        displayProducts(products);
    } catch (error) {
        console.error('Failed to load products:', error);
        // Fallback to static products if API fails
        showNotification('Using offline mode - some features may be limited', 'warning');
    }
}

// Display products from API
function displayProducts(products) {
    const productsGrid = document.querySelector('.products-grid');
    if (!productsGrid) return;

    productsGrid.innerHTML = '';
    
    products.forEach(product => {
        const productCard = createProductCard(product);
        productsGrid.appendChild(productCard);
    });
}

// Create product card element
function createProductCard(product) {
    const card = document.createElement('div');
    card.className = 'product-card';
    card.innerHTML = `
        <div class="product-image">
            <img src="${product.imageUrl || 'https://via.placeholder.com/300x200/007bff/ffffff?text=' + encodeURIComponent(product.name)}" alt="${product.name}">
        </div>
        <div class="product-info">
            <h3>${product.name}</h3>
            <p class="product-description">${product.description || ''}</p>
            <div class="product-price">
                ${product.oldPrice ? `<span class="price-old">$${product.oldPrice}</span>` : ''}
                <span class="price">$${product.price}</span>
                <span class="ex-tax">Ex Tax:$${(product.price * 0.8).toFixed(2)}</span>
            </div>
            <button class="add-to-cart" data-product-id="${product.id}">Add to Cart</button>
        </div>
    `;
    
    return card;
}

// Currency selector functionality
function setupCurrencySelector() {
    const currencySelect = document.getElementById('currency');
    if (currencySelect) {
        currencySelect.addEventListener('change', function() {
            const selectedCurrency = this.value;
            updatePrices(selectedCurrency);
            console.log('Currency changed to:', selectedCurrency);
        });
    }
}

// Update prices based on selected currency
function updatePrices(currency) {
    const prices = document.querySelectorAll('.price');
    const exTaxes = document.querySelectorAll('.ex-tax');
    
    // Simple currency conversion rates (in real app, these would come from an API)
    const rates = {
        'usd': 1.0,
        'eur': 0.85,
        'gbp': 0.73
    };
    
    const symbols = {
        'usd': '$',
        'eur': '€',
        'gbp': '£'
    };
    
    const rate = rates[currency] || 1.0;
    const symbol = symbols[currency] || '$';
    
    prices.forEach(price => {
        const originalText = price.textContent;
        const numericValue = parseFloat(originalText.replace(/[^0-9.]/g, ''));
        if (!isNaN(numericValue)) {
            const convertedPrice = (numericValue * rate).toFixed(2);
            price.textContent = `${symbol}${convertedPrice}`;
        }
    });
    
    exTaxes.forEach(exTax => {
        const originalText = exTax.textContent;
        const numericValue = parseFloat(originalText.replace(/[^0-9.]/g, ''));
        if (!isNaN(numericValue)) {
            const convertedPrice = (numericValue * rate).toFixed(2);
            exTax.textContent = `Ex Tax:${symbol}${convertedPrice}`;
        }
    });
}

// Add to cart functionality
function setupAddToCartButtons() {
    // Use event delegation for dynamically added buttons
    document.addEventListener('click', async function(e) {
        if (e.target.classList.contains('add-to-cart')) {
            e.preventDefault();
            
            const productId = e.target.getAttribute('data-product-id');
            const productCard = e.target.closest('.product-card');
            const productName = productCard.querySelector('h3').textContent;
            
            try {
                // Get current user ID (you might want to get this from authentication)
                const currentUser = getCurrentUser();
                if (!currentUser) {
                    showNotification('Please login to add items to cart', 'warning');
                    return;
                }
                
                await addToCartAPI(currentUser.id, productId, 1);
                
                // Visual feedback
                e.target.textContent = 'Added!';
                e.target.style.backgroundColor = '#28a745';
                
                setTimeout(() => {
                    e.target.textContent = 'Add to Cart';
                    e.target.style.backgroundColor = '#007bff';
                }, 2000);
                
                showNotification(`${productName} added to cart!`, 'success');
                updateCartDisplay();
                
            } catch (error) {
                console.error('Failed to add to cart:', error);
                showNotification('Failed to add item to cart', 'error');
            }
        }
    });
}

// Add to cart using API
async function addToCartAPI(userId, productId, quantity) {
    return await apiClient.addToCart(userId, productId, quantity);
}

// Get current user from localStorage
function getCurrentUser() {
    const userData = localStorage.getItem('currentUser');
    return userData ? JSON.parse(userData) : null;
}

// Add item to cart
function addToCart(productName, price) {
    // Get current cart from localStorage or initialize empty cart
    let cart = JSON.parse(localStorage.getItem('cart')) || [];
    
    // Check if item already exists in cart
    const existingItem = cart.find(item => item.name === productName);
    
    if (existingItem) {
        existingItem.quantity += 1;
    } else {
        cart.push({
            name: productName,
            price: price,
            quantity: 1
        });
    }
    
    // Save to localStorage
    localStorage.setItem('cart', JSON.stringify(cart));
    
    // Update cart display
    updateCartDisplay();
    
    // Show notification
    showNotification(`${productName} added to cart!`);
}

// Update cart display
async function updateCartDisplay() {
    const currentUser = getCurrentUser();
    const cartItems = document.querySelector('.cart-items');
    const cartEmpty = document.querySelector('.cart-empty');
    
    if (!currentUser) {
        if (cartItems) cartItems.textContent = '0 item(s) - $0.00';
        if (cartEmpty) cartEmpty.textContent = 'Your shopping cart is empty!';
        return;
    }
    
    try {
        const [itemCount, totalPrice] = await Promise.all([
            apiClient.getCartItemCount(currentUser.id),
            apiClient.getCartTotal(currentUser.id)
        ]);
        
        if (cartItems) {
            cartItems.textContent = `${itemCount || 0} item(s) - $${(totalPrice || 0).toFixed(2)}`;
        }
        
        if (cartEmpty) {
            cartEmpty.textContent = (itemCount || 0) === 0 ? 'Your shopping cart is empty!' : '';
        }
        
    } catch (error) {
        console.error('Failed to update cart display:', error);
        // Fallback to local storage
        const cart = JSON.parse(localStorage.getItem('cart')) || [];
        if (cart.length === 0) {
            if (cartItems) cartItems.textContent = '0 item(s) - $0.00';
            if (cartEmpty) cartEmpty.textContent = 'Your shopping cart is empty!';
        } else {
            const totalItems = cart.reduce((sum, item) => sum + item.quantity, 0);
            const totalPrice = cart.reduce((sum, item) => {
                const price = parseFloat(item.price.replace(/[^0-9.]/g, ''));
                return sum + (price * item.quantity);
            }, 0);
            
            if (cartItems) {
                cartItems.textContent = `${totalItems} item(s) - $${totalPrice.toFixed(2)}`;
            }
            if (cartEmpty) {
                cartEmpty.textContent = '';
            }
        }
    }
}

// Category navigation functionality
function setupCategoryNavigation() {
    const categoryItems = document.querySelectorAll('.category-item');
    
    categoryItems.forEach(item => {
        const subcategory = item.querySelector('.subcategory');
        if (subcategory) {
            item.addEventListener('mouseenter', function() {
                subcategory.style.display = 'block';
            });
            
            item.addEventListener('mouseleave', function() {
                subcategory.style.display = 'none';
            });
        }
    });
}

// Responsive navigation
function setupResponsiveNavigation() {
    // Mobile menu toggle (if needed for smaller screens)
    const createMobileMenu = () => {
        const nav = document.querySelector('.navigation');
        if (nav && window.innerWidth <= 768) {
            // Add mobile menu functionality here if needed
            console.log('Mobile navigation active');
        }
    };
    
    window.addEventListener('resize', createMobileMenu);
    createMobileMenu();
}

// Show notification
function showNotification(message) {
    // Create notification element
    const notification = document.createElement('div');
    notification.className = 'notification';
    notification.textContent = message;
    notification.style.cssText = `
        position: fixed;
        top: 20px;
        right: 20px;
        background-color: #28a745;
        color: white;
        padding: 15px 20px;
        border-radius: 4px;
        box-shadow: 0 4px 6px rgba(0,0,0,0.1);
        z-index: 10000;
        animation: slideIn 0.3s ease-out;
    `;
    
    // Add animation styles
    const style = document.createElement('style');
    style.textContent = `
        @keyframes slideIn {
            from {
                transform: translateX(100%);
                opacity: 0;
            }
            to {
                transform: translateX(0);
                opacity: 1;
            }
        }
    `;
    document.head.appendChild(style);
    
    document.body.appendChild(notification);
    
    // Remove notification after 3 seconds
    setTimeout(() => {
        notification.style.animation = 'slideIn 0.3s ease-out reverse';
        setTimeout(() => {
            if (notification.parentNode) {
                notification.parentNode.removeChild(notification);
            }
        }, 300);
    }, 3000);
}

// Product search functionality (if search input is added)
function setupProductSearch() {
    const searchInput = document.querySelector('#product-search');
    if (searchInput) {
        searchInput.addEventListener('input', function() {
            const searchTerm = this.value.toLowerCase();
            const productCards = document.querySelectorAll('.product-card');
            
            productCards.forEach(card => {
                const productName = card.querySelector('h3').textContent.toLowerCase();
                const productDescription = card.querySelector('.product-description').textContent.toLowerCase();
                
                if (productName.includes(searchTerm) || productDescription.includes(searchTerm)) {
                    card.style.display = 'block';
                } else {
                    card.style.display = 'none';
                }
            });
        });
    }
}

// Wishlist functionality
function setupWishlist() {
    const wishlistButtons = document.querySelectorAll('.wishlist-btn');
    
    wishlistButtons.forEach(button => {
        button.addEventListener('click', function(e) {
            e.preventDefault();
            
            const productCard = this.closest('.product-card');
            const productName = productCard.querySelector('h3').textContent;
            
            toggleWishlist(productName);
        });
    });
}

// Toggle wishlist item
function toggleWishlist(productName) {
    let wishlist = JSON.parse(localStorage.getItem('wishlist')) || [];
    
    const existingIndex = wishlist.indexOf(productName);
    
    if (existingIndex > -1) {
        wishlist.splice(existingIndex, 1);
        showNotification(`${productName} removed from wishlist!`);
    } else {
        wishlist.push(productName);
        showNotification(`${productName} added to wishlist!`);
    }
    
    localStorage.setItem('wishlist', JSON.stringify(wishlist));
    updateWishlistDisplay();
}

// Update wishlist display
function updateWishlistDisplay() {
    const wishlist = JSON.parse(localStorage.getItem('wishlist')) || [];
    const wishlistLink = document.querySelector('a[href*="Wish List"]');
    
    if (wishlistLink) {
        wishlistLink.textContent = `Wish List (${wishlist.length})`;
    }
}

// Initialize wishlist display on page load
document.addEventListener('DOMContentLoaded', function() {
    updateWishlistDisplay();
});

// Smooth scrolling for anchor links
function setupSmoothScrolling() {
    const anchorLinks = document.querySelectorAll('a[href^="#"]');
    
    anchorLinks.forEach(link => {
        link.addEventListener('click', function(e) {
            e.preventDefault();
            
            const targetId = this.getAttribute('href').substring(1);
            const targetElement = document.getElementById(targetId);
            
            if (targetElement) {
                targetElement.scrollIntoView({
                    behavior: 'smooth',
                    block: 'start'
                });
            }
        });
    });
}

// Initialize smooth scrolling
setupSmoothScrolling();

// Lazy loading for images (performance optimization)
function setupLazyLoading() {
    const images = document.querySelectorAll('img[data-src]');
    
    const imageObserver = new IntersectionObserver((entries, observer) => {
        entries.forEach(entry => {
            if (entry.isIntersecting) {
                const img = entry.target;
                img.src = img.dataset.src;
                img.classList.remove('lazy');
                observer.unobserve(img);
            }
        });
    });
    
    images.forEach(img => imageObserver.observe(img));
}

// Initialize lazy loading
setupLazyLoading();

// Error handling
window.addEventListener('error', function(e) {
    console.error('JavaScript error:', e.error);
});

// Performance monitoring
window.addEventListener('load', function() {
    const loadTime = performance.now();
    console.log(`Page loaded in ${loadTime.toFixed(2)}ms`);
});

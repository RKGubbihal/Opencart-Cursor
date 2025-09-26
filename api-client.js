// API Client for Backend Integration
class ApiClient {
    constructor() {
        this.baseUrl = 'http://localhost:8080/api';
        this.token = localStorage.getItem('authToken');
    }

    // Set authentication token
    setToken(token) {
        this.token = token;
        localStorage.setItem('authToken', token);
    }

    // Clear authentication token
    clearToken() {
        this.token = null;
        localStorage.removeItem('authToken');
    }

    // Get headers for API requests
    getHeaders() {
        const headers = {
            'Content-Type': 'application/json',
        };
        
        if (this.token) {
            headers['Authorization'] = `Bearer ${this.token}`;
        }
        
        return headers;
    }

    // Generic API request method
    async request(endpoint, options = {}) {
        const url = `${this.baseUrl}${endpoint}`;
        const config = {
            headers: this.getHeaders(),
            ...options
        };

        try {
            const response = await fetch(url, config);
            
            if (!response.ok) {
                const errorData = await response.json().catch(() => ({ message: 'Request failed' }));
                throw new Error(errorData.message || `HTTP error! status: ${response.status}`);
            }
            
            return await response.json();
        } catch (error) {
            console.error('API request failed:', error);
            throw error;
        }
    }

    // Authentication API
    async register(userData) {
        return this.request('/auth/register', {
            method: 'POST',
            body: JSON.stringify(userData)
        });
    }

    async login(credentials) {
        return this.request('/auth/login', {
            method: 'POST',
            body: JSON.stringify(credentials)
        });
    }

    async validateToken() {
        return this.request('/auth/validate');
    }

    // Products API
    async getProducts() {
        return this.request('/products');
    }

    async getFeaturedProducts() {
        return this.request('/products/featured');
    }

    async getProductById(id) {
        return this.request(`/products/${id}`);
    }

    async searchProducts(query) {
        return this.request(`/products/search?q=${encodeURIComponent(query)}`);
    }

    async getProductsByCategory(categoryId) {
        return this.request(`/products/category/${categoryId}`);
    }

    // Cart API
    async getCartItems(userId) {
        return this.request(`/cart/${userId}`);
    }

    async addToCart(userId, productId, quantity = 1) {
        return this.request(`/cart/${userId}/add?productId=${productId}&quantity=${quantity}`, {
            method: 'POST'
        });
    }

    async updateCartItem(userId, productId, quantity) {
        return this.request(`/cart/${userId}/update?productId=${productId}&quantity=${quantity}`, {
            method: 'PUT'
        });
    }

    async removeFromCart(userId, productId) {
        return this.request(`/cart/${userId}/remove?productId=${productId}`, {
            method: 'DELETE'
        });
    }

    async clearCart(userId) {
        return this.request(`/cart/${userId}/clear`, {
            method: 'DELETE'
        });
    }

    async getCartItemCount(userId) {
        return this.request(`/cart/${userId}/count`);
    }

    async getCartTotal(userId) {
        return this.request(`/cart/${userId}/total`);
    }
}

// Create global API client instance
window.apiClient = new ApiClient();

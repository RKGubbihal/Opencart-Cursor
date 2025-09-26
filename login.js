// Login page JavaScript functionality

document.addEventListener('DOMContentLoaded', function() {
    initializeLogin();
});

function initializeLogin() {
    setupLoginForm();
    setupPasswordToggle();
    setupFormValidation();
    setupAutoLogin();
}

// Login form setup
function setupLoginForm() {
    const loginForm = document.getElementById('loginForm');
    if (!loginForm) return;

    loginForm.addEventListener('submit', function(e) {
        e.preventDefault();
        
        if (validateLoginForm()) {
            authenticateUser();
        }
    });
}

// Password toggle functionality
function setupPasswordToggle() {
    const passwordToggle = document.getElementById('passwordToggle');
    const passwordInput = document.getElementById('password');
    
    if (passwordToggle && passwordInput) {
        passwordToggle.addEventListener('click', function() {
            const type = passwordInput.getAttribute('type') === 'password' ? 'text' : 'password';
            passwordInput.setAttribute('type', type);
            
            const icon = this.querySelector('i');
            icon.classList.toggle('fa-eye');
            icon.classList.toggle('fa-eye-slash');
        });
    }
}

// Form validation setup
function setupFormValidation() {
    const emailInput = document.getElementById('email');
    const passwordInput = document.getElementById('password');
    
    if (emailInput) {
        emailInput.addEventListener('blur', function() {
            validateEmail(this);
        });
        
        emailInput.addEventListener('input', function() {
            clearFieldError(this);
        });
    }
    
    if (passwordInput) {
        passwordInput.addEventListener('blur', function() {
            validatePassword(this);
        });
        
        passwordInput.addEventListener('input', function() {
            clearFieldError(this);
        });
    }
}

// Validate login form
function validateLoginForm() {
    const email = document.getElementById('email');
    const password = document.getElementById('password');
    
    let isValid = true;
    
    // Validate email
    if (!validateEmail(email)) {
        isValid = false;
    }
    
    // Validate password
    if (!validatePassword(password)) {
        isValid = false;
    }
    
    return isValid;
}

// Validate email field
function validateEmail(field) {
    const value = field.value.trim();
    const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
    
    clearFieldError(field);
    
    if (!value) {
        showFieldError(field, 'Email is required');
        return false;
    }
    
    if (!emailRegex.test(value)) {
        showFieldError(field, 'Please enter a valid email address');
        return false;
    }
    
    showFieldSuccess(field);
    return true;
}

// Validate password field
function validatePassword(field) {
    const value = field.value;
    
    clearFieldError(field);
    
    if (!value) {
        showFieldError(field, 'Password is required');
        return false;
    }
    
    if (value.length < 6) {
        showFieldError(field, 'Password must be at least 6 characters');
        return false;
    }
    
    showFieldSuccess(field);
    return true;
}

// Show field error
function showFieldError(field, message) {
    const formGroup = field.closest('.form-group');
    const errorElement = formGroup.querySelector('.error-message');
    
    if (errorElement) {
        errorElement.textContent = message;
    }
    
    formGroup.classList.add('error');
    formGroup.classList.remove('success');
}

// Show field success
function showFieldSuccess(field) {
    const formGroup = field.closest('.form-group');
    
    formGroup.classList.remove('error');
    formGroup.classList.add('success');
}

// Clear field error
function clearFieldError(field) {
    const formGroup = field.closest('.form-group');
    const errorElement = formGroup.querySelector('.error-message');
    
    if (errorElement) {
        errorElement.textContent = '';
    }
    
    formGroup.classList.remove('error', 'success');
}

// Authenticate user
async function authenticateUser() {
    const email = document.getElementById('email').value.trim();
    const password = document.getElementById('password').value;
    const loginButton = document.querySelector('.btn-login');
    
    // Show loading state
    loginButton.classList.add('loading');
    loginButton.textContent = 'Logging in...';
    
    try {
        // Login with backend API
        const response = await apiClient.login({ email, password });
        
        // Store authentication token and user data
        apiClient.setToken(response.token);
        localStorage.setItem('currentUser', JSON.stringify({
            id: response.userId,
            email: response.email,
            firstName: response.firstName,
            lastName: response.lastName
        }));
        
        // Login successful
        loginSuccess(response);
        
    } catch (error) {
        console.error('Login failed:', error);
        showLoginError(error.message || 'Login failed. Please check your credentials.');
        resetLoginButton(loginButton);
    }
}

// Handle successful login
function loginSuccess(user) {
    // Show success message
    showNotification('Login successful! Welcome back, ' + user.firstName + '!', 'success');
    
    // Redirect to home page
    setTimeout(() => {
        window.location.href = 'index.html';
    }, 2000);
}

// Show login error
function showLoginError(message) {
    showNotification(message, 'error');
}

// Reset login button
function resetLoginButton(button) {
    button.classList.remove('loading');
    button.textContent = 'Login';
}

// Show notification
function showNotification(message, type = 'info') {
    const notification = document.createElement('div');
    notification.className = `notification notification-${type}`;
    notification.textContent = message;
    
    const colors = {
        success: '#28a745',
        error: '#dc3545',
        info: '#007bff',
        warning: '#ffc107'
    };
    
    notification.style.cssText = `
        position: fixed;
        top: 20px;
        right: 20px;
        background-color: ${colors[type]};
        color: white;
        padding: 15px 20px;
        border-radius: 4px;
        box-shadow: 0 4px 6px rgba(0,0,0,0.1);
        z-index: 10000;
        animation: slideIn 0.3s ease-out;
        max-width: 300px;
    `;
    
    // Add animation styles if not already added
    if (!document.querySelector('#notification-styles')) {
        const style = document.createElement('style');
        style.id = 'notification-styles';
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
    }
    
    document.body.appendChild(notification);
    
    // Remove notification after 5 seconds
    setTimeout(() => {
        notification.style.animation = 'slideIn 0.3s ease-out reverse';
        setTimeout(() => {
            if (notification.parentNode) {
                notification.parentNode.removeChild(notification);
            }
        }, 300);
    }, 5000);
}

// Auto-login setup (check if user is already logged in)
function setupAutoLogin() {
    const currentUser = localStorage.getItem('currentUser');
    
    if (currentUser) {
        try {
            const user = JSON.parse(currentUser);
            const loginTime = new Date(user.loginTime);
            const now = new Date();
            const hoursSinceLogin = (now - loginTime) / (1000 * 60 * 60);
            
            // If logged in within last 24 hours, redirect to home
            if (hoursSinceLogin < 24) {
                showNotification('You are already logged in. Redirecting...', 'info');
                setTimeout(() => {
                    window.location.href = 'index.html';
                }, 1500);
            } else {
                // Session expired, clear storage
                localStorage.removeItem('currentUser');
            }
        } catch (error) {
            // Invalid session data, clear storage
            localStorage.removeItem('currentUser');
        }
    }
}

// Demo user creation (for testing purposes)
function createDemoUser() {
    const demoUser = {
        id: Date.now(),
        customerGroup: 'default',
        firstName: 'John',
        lastName: 'Doe',
        email: 'demo@qafox.com',
        telephone: '123-456-7890',
        password: 'demo123',
        newsletter: 'yes',
        privacyPolicy: 'on',
        createdAt: new Date().toISOString()
    };
    
    const users = JSON.parse(localStorage.getItem('users')) || [];
    
    // Check if demo user already exists
    if (!users.find(user => user.email === demoUser.email)) {
        users.push(demoUser);
        localStorage.setItem('users', JSON.stringify(users));
        console.log('Demo user created: demo@qafox.com / demo123');
    }
}

// Initialize demo user
createDemoUser();

// Forgot password functionality
function setupForgotPassword() {
    const forgotPasswordLink = document.querySelector('.forgot-password');
    
    if (forgotPasswordLink) {
        forgotPasswordLink.addEventListener('click', function(e) {
            e.preventDefault();
            showForgotPasswordModal();
        });
    }
}

// Show forgot password modal
function showForgotPasswordModal() {
    const modal = document.createElement('div');
    modal.className = 'forgot-password-modal';
    modal.innerHTML = `
        <div class="modal-content">
            <div class="modal-header">
                <h3>Forgot Password</h3>
                <button class="modal-close">&times;</button>
            </div>
            <div class="modal-body">
                <p>Enter your email address and we'll send you a link to reset your password.</p>
                <form id="forgotPasswordForm">
                    <div class="form-group">
                        <label for="resetEmail">Email Address</label>
                        <input type="email" id="resetEmail" name="resetEmail" required>
                    </div>
                    <div class="form-actions">
                        <button type="submit" class="btn-reset">Send Reset Link</button>
                        <button type="button" class="btn-cancel">Cancel</button>
                    </div>
                </form>
            </div>
        </div>
    `;
    
    modal.style.cssText = `
        position: fixed;
        top: 0;
        left: 0;
        width: 100%;
        height: 100%;
        background-color: rgba(0,0,0,0.5);
        display: flex;
        justify-content: center;
        align-items: center;
        z-index: 10000;
    `;
    
    document.body.appendChild(modal);
    
    // Close modal functionality
    const closeModal = () => {
        document.body.removeChild(modal);
    };
    
    modal.querySelector('.modal-close').addEventListener('click', closeModal);
    modal.querySelector('.btn-cancel').addEventListener('click', closeModal);
    modal.addEventListener('click', function(e) {
        if (e.target === modal) {
            closeModal();
        }
    });
    
    // Handle form submission
    modal.querySelector('#forgotPasswordForm').addEventListener('submit', function(e) {
        e.preventDefault();
        const email = this.querySelector('#resetEmail').value;
        
        // Simulate sending reset email
        showNotification('Password reset link sent to ' + email, 'success');
        closeModal();
    });
}

// Initialize forgot password
setupForgotPassword();

// Keyboard navigation
function setupKeyboardNavigation() {
    const loginForm = document.getElementById('loginForm');
    if (!loginForm) return;

    const inputs = loginForm.querySelectorAll('input');
    
    inputs.forEach((input, index) => {
        input.addEventListener('keydown', function(e) {
            if (e.key === 'Enter') {
                e.preventDefault();
                const nextInput = inputs[index + 1];
                if (nextInput) {
                    nextInput.focus();
                } else {
                    // If it's the last field, submit the form
                    loginForm.dispatchEvent(new Event('submit'));
                }
            }
        });
    });
}

// Initialize keyboard navigation
setupKeyboardNavigation();

// Remember me functionality (if checkbox is added)
function setupRememberMe() {
    const rememberMeCheckbox = document.querySelector('#rememberMe');
    
    if (rememberMeCheckbox) {
        rememberMeCheckbox.addEventListener('change', function() {
            if (this.checked) {
                // Store remember me preference
                localStorage.setItem('rememberMe', 'true');
            } else {
                localStorage.removeItem('rememberMe');
            }
        });
        
        // Check if remember me was previously selected
        if (localStorage.getItem('rememberMe') === 'true') {
            rememberMeCheckbox.checked = true;
        }
    }
}

// Initialize remember me
setupRememberMe();

// Social login functionality (if social buttons are added)
function setupSocialLogin() {
    const socialButtons = document.querySelectorAll('.social-btn');
    
    socialButtons.forEach(button => {
        button.addEventListener('click', function(e) {
            e.preventDefault();
            const provider = this.dataset.provider;
            
            // Simulate social login
            showNotification('Social login with ' + provider + ' is not implemented in this demo', 'info');
        });
    });
}

// Initialize social login
setupSocialLogin();

// Session management
function checkSession() {
    const currentUser = localStorage.getItem('currentUser');
    
    if (currentUser) {
        try {
            const user = JSON.parse(currentUser);
            console.log('User logged in:', user.firstName + ' ' + user.lastName);
        } catch (error) {
            localStorage.removeItem('currentUser');
        }
    }
}

// Check session on page load
checkSession();

// Logout functionality (for other pages)
function logout() {
    localStorage.removeItem('currentUser');
    showNotification('You have been logged out successfully', 'info');
    
    // Redirect to login page
    setTimeout(() => {
        window.location.href = 'login.html';
    }, 1500);
}

// Make logout function globally available
window.logout = logout;

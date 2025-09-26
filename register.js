// Registration page JavaScript functionality

document.addEventListener('DOMContentLoaded', function() {
    initializeRegistration();
});

function initializeRegistration() {
    setupFormValidation();
    setupPasswordStrength();
    setupFormSubmission();
    setupRealTimeValidation();
}

// Form validation setup
function setupFormValidation() {
    const form = document.getElementById('registerForm');
    if (!form) return;

    // Real-time validation for all inputs
    const inputs = form.querySelectorAll('input, select');
    inputs.forEach(input => {
        input.addEventListener('blur', function() {
            validateField(this);
        });
        
        input.addEventListener('input', function() {
            clearFieldError(this);
        });
    });

    // Special handling for password confirmation
    const passwordConfirm = document.getElementById('passwordConfirm');
    if (passwordConfirm) {
        passwordConfirm.addEventListener('input', function() {
            validatePasswordMatch();
        });
    }
}

// Real-time validation setup
function setupRealTimeValidation() {
    const emailInput = document.getElementById('email');
    if (emailInput) {
        emailInput.addEventListener('input', debounce(function() {
            validateEmail(this.value);
        }, 500));
    }

    const telephoneInput = document.getElementById('telephone');
    if (telephoneInput) {
        telephoneInput.addEventListener('input', function() {
            formatTelephone(this);
        });
    }
}

// Validate individual field
function validateField(field) {
    const fieldName = field.name;
    const value = field.value.trim();
    let isValid = true;
    let errorMessage = '';

    // Clear previous errors
    clearFieldError(field);

    switch (fieldName) {
        case 'firstName':
        case 'lastName':
            if (!value) {
                errorMessage = 'This field is required';
                isValid = false;
            } else if (value.length < 2) {
                errorMessage = 'Must be at least 2 characters';
                isValid = false;
            }
            break;

        case 'email':
            if (!value) {
                errorMessage = 'Email is required';
                isValid = false;
            } else if (!isValidEmail(value)) {
                errorMessage = 'Please enter a valid email address';
                isValid = false;
            }
            break;

        case 'telephone':
            if (!value) {
                errorMessage = 'Telephone is required';
                isValid = false;
            } else if (!isValidTelephone(value)) {
                errorMessage = 'Please enter a valid phone number';
                isValid = false;
            }
            break;

        case 'password':
            if (!value) {
                errorMessage = 'Password is required';
                isValid = false;
            } else if (value.length < 8) {
                errorMessage = 'Password must be at least 8 characters';
                isValid = false;
            }
            break;

        case 'passwordConfirm':
            const password = document.getElementById('password').value;
            if (!value) {
                errorMessage = 'Please confirm your password';
                isValid = false;
            } else if (value !== password) {
                errorMessage = 'Passwords do not match';
                isValid = false;
            }
            break;

        case 'privacyPolicy':
            if (!field.checked) {
                errorMessage = 'You must agree to the Privacy Policy';
                isValid = false;
            }
            break;
    }

    if (!isValid) {
        showFieldError(field, errorMessage);
    } else {
        showFieldSuccess(field);
    }

    return isValid;
}

// Validate email format
function validateEmail(email) {
    const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
    return emailRegex.test(email);
}

// Check if email is valid
function isValidEmail(email) {
    return validateEmail(email);
}

// Validate telephone format
function isValidTelephone(phone) {
    const phoneRegex = /^[\+]?[1-9][\d]{0,15}$/;
    const cleanPhone = phone.replace(/[\s\-\(\)]/g, '');
    return phoneRegex.test(cleanPhone) && cleanPhone.length >= 10;
}

// Format telephone input
function formatTelephone(input) {
    let value = input.value.replace(/\D/g, '');
    if (value.length > 0) {
        if (value.length <= 3) {
            value = value;
        } else if (value.length <= 6) {
            value = value.slice(0, 3) + '-' + value.slice(3);
        } else {
            value = value.slice(0, 3) + '-' + value.slice(3, 6) + '-' + value.slice(6, 10);
        }
    }
    input.value = value;
}

// Validate password match
function validatePasswordMatch() {
    const password = document.getElementById('password');
    const passwordConfirm = document.getElementById('passwordConfirm');
    
    if (password && passwordConfirm) {
        if (passwordConfirm.value && password.value !== passwordConfirm.value) {
            showFieldError(passwordConfirm, 'Passwords do not match');
            return false;
        } else if (passwordConfirm.value && password.value === passwordConfirm.value) {
            showFieldSuccess(passwordConfirm);
            return true;
        }
    }
    return true;
}

// Password strength indicator
function setupPasswordStrength() {
    const passwordInput = document.getElementById('password');
    const strengthIndicator = document.getElementById('passwordStrength');
    
    if (passwordInput && strengthIndicator) {
        passwordInput.addEventListener('input', function() {
            const strength = calculatePasswordStrength(this.value);
            updatePasswordStrengthIndicator(strengthIndicator, strength);
        });
    }
}

// Calculate password strength
function calculatePasswordStrength(password) {
    let score = 0;
    
    if (password.length >= 8) score++;
    if (password.length >= 12) score++;
    if (/[a-z]/.test(password)) score++;
    if (/[A-Z]/.test(password)) score++;
    if (/[0-9]/.test(password)) score++;
    if (/[^A-Za-z0-9]/.test(password)) score++;
    
    if (score <= 2) return 'weak';
    if (score <= 4) return 'medium';
    return 'strong';
}

// Update password strength indicator
function updatePasswordStrengthIndicator(indicator, strength) {
    indicator.className = `password-strength ${strength}`;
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

// Form submission setup
function setupFormSubmission() {
    const form = document.getElementById('registerForm');
    if (!form) return;

    form.addEventListener('submit', function(e) {
        e.preventDefault();
        
        if (validateForm()) {
            submitForm();
        }
    });
}

// Validate entire form
function validateForm() {
    const form = document.getElementById('registerForm');
    const requiredFields = form.querySelectorAll('input[required], select[required]');
    let isFormValid = true;

    // Validate all required fields
    requiredFields.forEach(field => {
        if (!validateField(field)) {
            isFormValid = false;
        }
    });

    // Validate password match
    if (!validatePasswordMatch()) {
        isFormValid = false;
    }

    return isFormValid;
}

// Submit form
async function submitForm() {
    const form = document.getElementById('registerForm');
    const submitButton = form.querySelector('.btn-register');
    
    // Show loading state
    submitButton.classList.add('loading');
    submitButton.textContent = 'Creating Account...';
    
    // Collect form data
    const formData = new FormData(form);
    const userData = {
        customerGroup: formData.get('customerGroup'),
        firstName: formData.get('firstName'),
        lastName: formData.get('lastName'),
        email: formData.get('email'),
        telephone: formData.get('telephone'),
        password: formData.get('password'),
        newsletterSubscription: formData.get('newsletter') === 'yes'
    };

    try {
        // Register user with backend API
        const response = await apiClient.register(userData);
        
        // Store authentication token and user data
        apiClient.setToken(response.token);
        localStorage.setItem('currentUser', JSON.stringify({
            id: response.userId,
            email: response.email,
            firstName: response.firstName,
            lastName: response.lastName
        }));
        
        // Show success message
        showNotification('Account created successfully! Welcome to Qafox.com', 'success');
        
        // Redirect to home page after delay
        setTimeout(() => {
            window.location.href = 'index.html';
        }, 2000);
        
    } catch (error) {
        console.error('Registration failed:', error);
        showNotification(error.message || 'Registration failed. Please try again.', 'error');
        resetSubmitButton(submitButton);
    }
}

// Reset submit button
function resetSubmitButton(button) {
    button.classList.remove('loading');
    button.textContent = 'Register';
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

// Debounce function for performance
function debounce(func, wait) {
    let timeout;
    return function executedFunction(...args) {
        const later = () => {
            clearTimeout(timeout);
            func(...args);
        };
        clearTimeout(timeout);
        timeout = setTimeout(later, wait);
    };
}

// Initialize currency selector (inherit from main script)
function setupCurrencySelector() {
    const currencySelect = document.getElementById('currency');
    if (currencySelect) {
        currencySelect.addEventListener('change', function() {
            const selectedCurrency = this.value;
            console.log('Currency changed to:', selectedCurrency);
            // Currency conversion logic would go here
        });
    }
}

// Initialize currency selector
setupCurrencySelector();

// Form field focus management
function setupFieldFocus() {
    const form = document.getElementById('registerForm');
    if (!form) return;

    const inputs = form.querySelectorAll('input, select');
    inputs.forEach((input, index) => {
        input.addEventListener('keydown', function(e) {
            if (e.key === 'Enter') {
                e.preventDefault();
                const nextInput = inputs[index + 1];
                if (nextInput) {
                    nextInput.focus();
                } else {
                    // If it's the last field, submit the form
                    form.dispatchEvent(new Event('submit'));
                }
            }
        });
    });
}

// Initialize field focus management
setupFieldFocus();

// Auto-save form data (draft functionality)
function setupAutoSave() {
    const form = document.getElementById('registerForm');
    if (!form) return;

    const inputs = form.querySelectorAll('input, select');
    inputs.forEach(input => {
        input.addEventListener('input', debounce(function() {
            saveFormDraft();
        }, 1000));
    });

    // Load draft on page load
    loadFormDraft();
}

// Save form draft
function saveFormDraft() {
    const form = document.getElementById('registerForm');
    const formData = new FormData(form);
    const draftData = {};
    
    for (let [key, value] of formData.entries()) {
        draftData[key] = value;
    }
    
    localStorage.setItem('registrationDraft', JSON.stringify(draftData));
}

// Load form draft
function loadFormDraft() {
    const draftData = localStorage.getItem('registrationDraft');
    if (!draftData) return;

    try {
        const draft = JSON.parse(draftData);
        const form = document.getElementById('registerForm');
        
        Object.keys(draft).forEach(key => {
            const field = form.querySelector(`[name="${key}"]`);
            if (field) {
                if (field.type === 'checkbox' || field.type === 'radio') {
                    field.checked = draft[key] === field.value;
                } else {
                    field.value = draft[key];
                }
            }
        });
    } catch (error) {
        console.error('Error loading form draft:', error);
    }
}

// Clear draft on successful submission
function clearFormDraft() {
    localStorage.removeItem('registrationDraft');
}

// Initialize auto-save
setupAutoSave();

// Clear draft when form is successfully submitted
document.addEventListener('DOMContentLoaded', function() {
    const form = document.getElementById('registerForm');
    if (form) {
        form.addEventListener('submit', function() {
            if (validateForm()) {
                clearFormDraft();
            }
        });
    }
});

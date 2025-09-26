# Qafox.com - E-commerce UI Project

A modern, responsive e-commerce website UI based on the OpenCart demo from [tutorialsninja.com](https://tutorialsninja.com/demo/). This project recreates the key features and design elements of the original demo site with enhanced modern styling and functionality.

## Features

### 🛍️ E-commerce Functionality
- **Product Catalog**: Featured products with detailed information
- **Shopping Cart**: Add/remove items with real-time updates
- **Currency Conversion**: Multi-currency support (USD, EUR, GBP)
- **Category Navigation**: Hierarchical product categories with subcategories
- **Wishlist**: Save favorite products for later

### 🎨 Modern Design
- **Responsive Layout**: Mobile-first design that works on all devices
- **Interactive Elements**: Hover effects, animations, and smooth transitions
- **Clean Typography**: Professional font choices and spacing
- **Brand Showcase**: Partner brand logos and information sections

### ⚡ Performance & UX
- **Fast Loading**: Optimized images and efficient CSS
- **Smooth Animations**: CSS transitions and keyframe animations
- **Accessibility**: Focus states and keyboard navigation support
- **Local Storage**: Persistent cart and wishlist data

## Project Structure

```
opencart-cursor/
├── index.html          # Main HTML structure
├── styles.css          # CSS styling and responsive design
├── script.js           # JavaScript functionality
└── README.md           # Project documentation
```

## Technologies Used

- **HTML5**: Semantic markup and modern structure
- **CSS3**: Flexbox, Grid, animations, and responsive design
- **JavaScript (ES6+)**: Modern JavaScript with local storage
- **Font Awesome**: Icons for enhanced UI elements

## Key Components

### Header Section
- Currency selector with real-time conversion
- Account links (Login, Register, Wishlist, Cart)
- Shopping cart status display
- Responsive navigation

### Product Showcase
- Featured products grid layout
- Product images with hover effects
- Price display with tax information
- Add to cart functionality

### Category Navigation
- Hierarchical category structure
- Hover-activated subcategories
- Mobile-responsive design
- Smooth transitions

### Footer
- Information links (About, Delivery, Privacy, Terms)
- Customer service links
- Account management links
- Brand attribution

## Getting Started

1. **Clone or Download** the project files
2. **Open** `index.html` in a web browser
3. **Explore** the interactive features:
   - Try adding products to cart
   - Change currency settings
   - Navigate through categories
   - Test responsive design on different screen sizes

## Browser Compatibility

- Chrome (latest)
- Firefox (latest)
- Safari (latest)
- Edge (latest)
- Mobile browsers (iOS Safari, Chrome Mobile)

## Customization

### Colors
The color scheme can be easily customized by modifying CSS custom properties in `styles.css`:

```css
:root {
    --primary-color: #007bff;
    --secondary-color: #6c757d;
    --success-color: #28a745;
    --danger-color: #dc3545;
}
```

### Products
Add new products by duplicating the product card structure in `index.html` and updating the JavaScript product data.

### Styling
All styles are contained in `styles.css` with clear section comments for easy modification.

## Features in Detail

### Shopping Cart
- Real-time item counting
- Price calculations
- Local storage persistence
- Visual feedback on add/remove

### Currency Conversion
- Live currency switching
- Price updates across all products
- Symbol changes based on currency

### Responsive Design
- Mobile-first approach
- Flexible grid layouts
- Touch-friendly interactions
- Optimized for all screen sizes

## Performance Optimizations

- **Lazy Loading**: Images load as they come into view
- **Efficient CSS**: Minimal and optimized stylesheets
- **Local Storage**: Fast data persistence
- **Smooth Animations**: Hardware-accelerated transitions

## Future Enhancements

- Product search functionality
- User authentication system
- Payment integration
- Product reviews and ratings
- Advanced filtering options
- Admin dashboard

## License

This project is created for educational and demonstration purposes. The original OpenCart demo design is referenced from [tutorialsninja.com](https://tutorialsninja.com/demo/).

## Support

For questions or issues with this project, please refer to the code comments or create an issue in the project repository.

---

**Powered By OpenCart** | **Qafox.com © 2025**

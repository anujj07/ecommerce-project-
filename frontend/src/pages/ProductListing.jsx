
import React from 'react';
import './ProductListing.css';

const products = [
  {
    id: 1,
    name: 'Error 03 – The Rally – Padel Tshirt',
    image: '/images/black-tshirt.jpg',
    price: 1499,
    oldPrice: 2299,
    badge: 'Sale!'
  },
  {
    id: 2,
    name: 'Back Embroidery Patch Box Unisex T-shirt – Brown',
    image: '/images/brown-tshirt.jpg',
    price: 1499,
    oldPrice: 2299,
    badge: 'Sale!'
  },
  {
    id: 3,
    name: 'Back Embroidery Patch Box Unisex T-shirt – Blue',
    image: '/images/blue-tshirt.jpg',
    price: 1499,
    oldPrice: 2299,
    badge: 'Sale!'
  },
  // Add more products as needed
];

const categories = [
  {
    name: 'Footware',
    children: []
  },
  {
    name: 'Men',
    children: [
      'Accessories', 'Bottomware', 'Hoodies', 'Jackets', 'Shirt', 'Sweat Shirt', 'Tshirt'
    ]
  },
  {
    name: 'Special Collections',
    children: []
  },
  {
    name: 'Unisex',
    children: []
  },
  {
    name: 'Women',
    children: []
  },
  {
    name: 'Artisanal',
    children: []
  }
];

const ProductListing = () => {
  return (
    <div className="product-listing-page">
      <aside className="sidebar">
        <div className="logo-search">
          <img src="/images/logo.png" alt="Logo" className="logo" />
          <div className="search-bar">
            <input type="text" placeholder="Search products..." />
            <span className="search-icon">🔍</span>
          </div>
        </div>
        <div className="categories">
          <h3>Categories</h3>
          <ul>
            {categories.map((cat) => (
              <li key={cat.name}>
                {cat.name}
                {cat.children.length > 0 && (
                  <ul>
                    {cat.children.map((child) => (
                      <li key={child} className="subcategory">{child}</li>
                    ))}
                  </ul>
                )}
              </li>
            ))}
          </ul>
        </div>
        <div className="filter-price">
          <h3>Filter By Price</h3>
          {/* Add price filter UI here */}
        </div>
      </aside>
      <main className="products-main">
        <header className="products-header">
          <nav className="main-nav">
            <a href="/">Home</a>
            <a href="/shop">Shop</a>
            <a href="/men">Men</a>
            <a href="/women">Women</a>
            <a href="/unisex">Unisex</a>
          </nav>
          <div className="header-icons">
            <span className="icon">🔍</span>
            <span className="icon">👤</span>
            <span className="icon">🛒</span>
            <select className="sort-dropdown">
              <option>Sort by latest</option>
              {/* Add more sort options */}
            </select>
          </div>
        </header>
        <section className="products-grid">
          {products.map((product) => (
            <div className="product-card" key={product.id}>
              <span className="badge">{product.badge}</span>
              <img src={product.image} alt={product.name} className="product-img" />
              <div className="product-name">{product.name}</div>
              <div className="product-prices">
                <span className="old-price">₹{product.oldPrice.toLocaleString('en-IN', { minimumFractionDigits: 2 })}</span>
                <span className="price">₹{product.price.toLocaleString('en-IN', { minimumFractionDigits: 2 })}</span>
              </div>
            </div>
          ))}
        </section>
      </main>
    </div>
  );
};

export default ProductListing;

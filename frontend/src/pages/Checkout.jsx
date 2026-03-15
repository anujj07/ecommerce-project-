
import React, { useState } from 'react';
import './Checkout.css';

const initialCart = [
  {
    id: 1,
    name: 'Error 03 – The Rally – Padel Tshirt',
    image: '/images/black-tshirt.jpg',
    price: 1499,
    size: 'M',
    quantity: 1
  }
];

function Checkout() {
  const [cart, setCart] = useState(initialCart);
  const [coupon, setCoupon] = useState('');

  const subtotal = cart.reduce((sum, item) => sum + item.price * item.quantity, 0);
  const shipping = 0;
  const total = subtotal + shipping;

  const handleQuantity = (id, delta) => {
    setCart(cart => cart.map(item =>
      item.id === id ? { ...item, quantity: Math.max(1, item.quantity + delta) } : item
    ));
  };

  const handleRemove = (id) => {
    setCart(cart => cart.filter(item => item.id !== id));
  };

  return (
    <div className="checkout-page">
      <div className="cart-section">
        <div className="cart-header">
          <img src="/images/logo.png" alt="Logo" className="logo" />
        </div>
        <table className="cart-table">
          <thead>
            <tr>
              <th></th>
              <th>Product</th>
              <th>Price</th>
              <th>Quantity</th>
              <th>Subtotal</th>
            </tr>
          </thead>
          <tbody>
            {cart.map(item => (
              <tr key={item.id}>
                <td><button className="remove-btn" onClick={() => handleRemove(item.id)}>×</button></td>
                <td className="product-info">
                  <img src={item.image} alt={item.name} className="cart-img" />
                  <div>
                    <div className="product-title">{item.name}</div>
                    <div className="product-size">Size: {item.size}</div>
                  </div>
                </td>
                <td>₹{item.price.toLocaleString('en-IN', { minimumFractionDigits: 2 })}</td>
                <td>
                  <div className="qty-control">
                    <button onClick={() => handleQuantity(item.id, -1)}>-</button>
                    <span>{item.quantity}</span>
                    <button onClick={() => handleQuantity(item.id, 1)}>+</button>
                  </div>
                </td>
                <td className="subtotal">₹{(item.price * item.quantity).toLocaleString('en-IN', { minimumFractionDigits: 2 })}</td>
              </tr>
            ))}
          </tbody>
        </table>
        <div className="cart-actions">
          <input
            type="text"
            placeholder="Coupon code"
            value={coupon}
            onChange={e => setCoupon(e.target.value)}
          />
          <button className="apply-coupon">Apply coupon</button>
          <button className="update-cart">Update cart</button>
        </div>
      </div>
      <div className="cart-totals-section">
        <div className="cart-totals-card">
          <h2>Cart totals</h2>
          <div className="totals-row">
            <span>Subtotal</span>
            <span className="totals-amount">₹{subtotal.toLocaleString('en-IN', { minimumFractionDigits: 2 })}</span>
          </div>
          <div className="totals-row">
            <span>Shipping 14</span>
            <span style={{ color: '#bdbdbd' }}>Free shipping</span>
          </div>
          <div className="totals-row">
            <span>Shipping to <b>Delhi, India</b>.</span>
            <span className="change-address">Change address</span>
          </div>
          <hr />
          <div className="totals-row totals-total">
            <span>Total</span>
            <span className="totals-amount total">₹{total.toLocaleString('en-IN', { minimumFractionDigits: 2 })}</span>
          </div>
          <button className="proceed-checkout">PROCEED TO CHECKOUT</button>
        </div>
      </div>
    </div>
  );
}

export default Checkout;

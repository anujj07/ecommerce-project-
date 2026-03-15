import React from 'react';
import { Link } from 'react-router-dom';
import { FiArrowRight } from 'react-icons/fi';
import './Hero.css';

function Hero() {
  return (
    <section className="hero">
      <div className="hero-overlay" />

      <div className="container hero-content">
        <span className="hero-badge">NEW COLLECTION 2026</span>
        <h1 className="hero-title">Redefine Your<br />Silhouette</h1>
        <p className="hero-sub">Premium crafted baggy pants & trousers designed for comfort, movement, and unapologetic style.</p>

        <div className="hero-actions">
          <Link to="/products" className="btn-primary">
            Explore Collection <FiArrowRight style={{ marginLeft: '8px' }} />
          </Link>
          <Link to="/products?filter=new" className="btn-secondary">
            New Arrivals
          </Link>
        </div>
      </div>

      <div className="hero-scroll">SCROLL
        <span className="hero-scroll-line" />
      </div>
    </section>
  );
}

export default Hero;

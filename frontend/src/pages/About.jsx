
import React from 'react';
import './About.css';

function About() {
  return (
    <div className="about-page">
      <div className="about-hero">
        <img src="/images/logo.png" alt="Brand Logo" className="about-logo" />
        <h1>About Klane</h1>
        <p className="about-tagline">A marketplace for Indian streetwear and artisanal fashion</p>
      </div>
      <div className="about-content">
        <section>
          <h2>Our Story</h2>
          <p>
            Klane was founded with a passion for unique, high-quality streetwear and a mission to bring the best of Indian fashion to the world. We curate collections from emerging designers and artisans, blending modern style with traditional craftsmanship.
          </p>
        </section>
        <section>
          <h2>Our Mission</h2>
          <p>
            To empower local creators, celebrate individuality, and make premium streetwear accessible to everyone. We believe in ethical sourcing, fair trade, and supporting the creative community.
          </p>
        </section>
        <section>
          <h2>Why Shop With Us?</h2>
          <ul>
            <li>Curated, original collections</li>
            <li>Premium quality and comfort</li>
            <li>Secure shopping & fast shipping</li>
            <li>Dedicated customer support</li>
          </ul>
        </section>
      </div>
    </div>
  );
}

export default About;

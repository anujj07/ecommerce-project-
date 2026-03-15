import { Link } from 'react-router-dom';
import { FaFacebook, FaInstagram, FaTwitter } from 'react-icons/fa';
import './Footer.css';

function Footer() {
  return (
    <footer className="footer">
      <div className="footer-container">
        <div className="footer-section">
          <h3>BAGGY PANTS</h3>
          <p>Premium clothing for modern lifestyle</p>
        </div>

        <div className="footer-section">
          <h4>Quick Links</h4>
          <Link to="/products">Shop</Link>
          <Link to="/about">About Us</Link>
          <Link to="/contact">Contact</Link>
        </div>

        <div className="footer-section">
          <h4>Follow Us</h4>
          <div className="social-links">
            <a href="#"><FaFacebook /></a>
            <a href="#"><FaInstagram /></a>
            <a href="#"><FaTwitter /></a>
          </div>
        </div>

        <div className="footer-section">
          <h4>Newsletter</h4>
          <input type="email" placeholder="Your email" />
          <button className="btn-primary">Subscribe</button>
        </div>
      </div>
      
      <div className="footer-bottom">
        <p>&copy; 2026 Baggy Pants. All rights reserved.</p>
      </div>
    </footer>
  );
}

export default Footer;

import React from 'react';
import './Contact.css';

function Contact() {
  return (
    <div className="contact-page">
      <div className="contact-hero">
        <img src="/images/logo.png" alt="Klane Logo" className="contact-logo" />
      </div>
      <div className="contact-content">
        <p>You may contact us using the information below:</p>
        <p><b>Customer Care:</b> <a href="mailto:care@klane.in" className="contact-link">care@Anuj.in</a></p>
        <p><b>Merchant Legal entity name:</b> Anuj ENTERPRISE PRIVATE LIMITED</p>
        <p><b>Corporate Office:</b>Sadguru house Ashok nagar , <b>PUNE 411033</b></p>
        <p><b>Corporate Inquiries:</b> <a href="mailto:anujgawande5@gmail.com" className="contact-link">director@Anuj.in</a></p>
      </div>
    </div>
  );
}

export default Contact;

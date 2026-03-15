
import React from 'react';
import './UserAccount.css';

function UserAccount() {
  // Example user data (replace with real data or props)
  const user = {
    name: 'Anuj Gupta',
    email: 'anuj@example.com',
    address: '123 Main Street, Delhi, India',
    phone: '+91 9876543210',
    joined: 'Jan 2024',
  };

  return (
    <div className="user-account-page">
      <div className="user-card">
        <div className="user-avatar">{user.name[0]}</div>
        <h2 className="user-name">{user.name}</h2>
        <div className="user-info"><b>Email:</b> {user.email}</div>
        <div className="user-info"><b>Phone:</b> {user.phone}</div>
        <div className="user-info"><b>Address:</b> {user.address}</div>
        <div className="user-info"><b>Member since:</b> {user.joined}</div>
        <button className="edit-profile-btn">Edit Profile</button>
      </div>
      <div className="user-orders">
        <h3>Order History</h3>
        <div className="order-list-empty">No orders yet.</div>
      </div>
    </div>
  );
}

export default UserAccount;

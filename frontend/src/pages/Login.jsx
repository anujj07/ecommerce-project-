
import React, { useState } from 'react';
import './Login.css';

function Login() {
  const [form, setForm] = useState({ identifier: '', password: '', remember: false });
  const [showPassword, setShowPassword] = useState(false);

  const handleChange = (e) => {
    const { name, value, type, checked } = e.target;
    setForm((s) => ({ ...s, [name]: type === 'checkbox' ? checked : value }));
  };

  const handleSubmit = (e) => {
    e.preventDefault();
    // Add login logic here
  };

  return (
    <div className="login-page">
      <div className="login-card" style={{ boxShadow: 'none', border: '1.5px dashed #e0e0e0', background: '#fff' }}>
        <form className="login-form" onSubmit={handleSubmit} style={{ width: '100%' }}>
          <h2 style={{ textAlign: 'center', marginBottom: '1.5rem' }}>Login</h2>
          <div className="form-row">
            <label htmlFor="identifier">Username or email address <span style={{ color: 'red' }}>*</span></label>
            <input
              type="text"
              id="identifier"
              name="identifier"
              value={form.identifier}
              onChange={handleChange}
              required
              style={{ width: '100%', padding: '0.75rem 1rem', marginTop: '0.5rem' }}
            />
          </div>
          <div className="form-row">
            <label htmlFor="password">Password <span style={{ color: 'red' }}>*</span></label>
            <div className="input-group">
              <input
                type={showPassword ? 'text' : 'password'}
                id="password"
                name="password"
                value={form.password}
                onChange={handleChange}
                required
                style={{ width: '100%', padding: '0.75rem 1rem', marginTop: '0.5rem' }}
              />
              <span className="input-icon" onClick={() => setShowPassword((prev) => !prev)} style={{ cursor: 'pointer' }}>
                {showPassword ? '🙈' : '👁️'}
              </span>
            </div>
          </div>
          <div className="login-actions">
            <label className="remember">
              <input type="checkbox" name="remember" checked={form.remember} onChange={handleChange} /> Remember me
            </label>
          </div>
          <div style={{ textAlign: 'center', margin: '1.5rem 0 0.5rem 0' }}>
            <button className="btn-login" type="submit" style={{ width: '160px', fontSize: '1.1rem' }}>
              Log in
            </button>
          </div>
          <div style={{ textAlign: 'center', marginTop: '1.2rem' }}>
            <a className="forgot" href="#">Lost your password?</a>
          </div>
        </form>
      </div>
    </div>
  );
}

export default Login;

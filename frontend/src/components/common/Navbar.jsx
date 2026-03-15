import { Link } from 'react-router-dom';
import { useSelector, useDispatch } from 'react-redux';
import { FiShoppingCart, FiUser, FiSearch } from 'react-icons/fi';
import { logout } from '../../redux/slices/authSlice';
import './Navbar.css';

function Navbar() {
  const { user } = useSelector((state) => state.auth);
  const dispatch = useDispatch();

  const handleLogout = () => {
    dispatch(logout());
  };

  return (
    <nav className="navbar">
      <div className="navbar-container">
        <Link to="/" className="logo">
          BAGGY PANTS
        </Link>

        <div className="nav-links">
          <Link to="/products">Shop</Link>
          <Link to="/about">About</Link>
          <Link to="/contact">Contact</Link>
        </div>

        <div className="nav-actions">
          <button className="icon-btn">
            <FiSearch />
          </button>
          {user ? (
            <>
              <Link to="/cart" className="icon-btn">
                <FiShoppingCart />
              </Link>
              <Link to="/account" className="icon-btn">
                <FiUser />
              </Link>
              <button onClick={handleLogout} className="btn-link">
                Logout
              </button>
            </>
          ) : (
            <Link to="/login" className="btn-primary">
              Login
            </Link>
          )}
        </div>
      </div>
    </nav>
  );
}

export default Navbar;
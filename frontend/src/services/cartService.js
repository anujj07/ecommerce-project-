import api from './api';

export const cartService = {
  getCart: () => api.get('/cart'),
  addItem: (item) => api.post('/cart/items', item),
  updateItem: (itemId, data) => api.put(`/cart/items/${itemId}`, data),
  removeItem: (itemId) => api.delete(`/cart/items/${itemId}`),
  clearCart: () => api.delete('/cart'),
};
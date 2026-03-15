import { createSlice, createAsyncThunk } from '@reduxjs/toolkit';
import { cartService } from '../../services/cartService';

export const fetchCart = createAsyncThunk('cart/fetch', async () => {
  const response = await cartService.getCart();
  return response.data;
});

export const addToCart = createAsyncThunk('cart/add', async (item) => {
  const response = await cartService.addItem(item);
  return response.data;
});

const cartSlice = createSlice({
  name: 'cart',
  initialState: {
    items: [],
    total: 0,
    loading: false,
  },
  reducers: {},
  extraReducers: (builder) => {
    builder
      .addCase(fetchCart.fulfilled, (state, action) => {
        state.items = action.payload.items;
        state.total = action.payload.total;
      })
      .addCase(addToCart.fulfilled, (state) => {
        state.loading = false;
      });
  },
});

export default cartSlice.reducer;
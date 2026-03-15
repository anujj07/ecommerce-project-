import React from 'react';
import { useParams } from 'react-router-dom';

function ProductDetail() {
  const { id } = useParams();
  return (
    <div className="page">
      <h1>Product {id}</h1>
    </div>
  );
}

export default ProductDetail;

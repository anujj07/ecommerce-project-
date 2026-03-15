import React from 'react';
import Hero from '../components/common/Hero';

function Home() {
  return (
    <div className="page"> 
      <Hero />

      <section className="container" style={{ padding: '4rem 0' }}>
        <h2 style={{ marginBottom: '1.25rem' }}>Featured</h2>
        <p style={{ color: 'var(--color-text-light)', marginBottom: '1.5rem' }}>Hand-picked styles to get you started this season.</p>

        <div style={{ display: 'grid', gridTemplateColumns: 'repeat(auto-fit, minmax(220px, 1fr))', gap: '1.25rem' }}>
          <div style={{ background: '#fff', padding: '1rem', borderRadius: '6px', boxShadow: 'var(--shadow-sm)' }}>
            <div style={{height: 160, background: '#eee', borderRadius: 4}} />
            <h4 style={{marginTop: '0.75rem'}}>Baggy Cargo</h4>
            <p style={{color: 'var(--color-text-light)'}}>Relaxed fit with utility pockets.</p>
          </div>

          <div style={{ background: '#fff', padding: '1rem', borderRadius: '6px', boxShadow: 'var(--shadow-sm)' }}>
            <div style={{height: 160, background: '#eee', borderRadius: 4}} />
            <h4 style={{marginTop: '0.75rem'}}>Wide Trousers</h4>
            <p style={{color: 'var(--color-text-light)'}}>Clean lines and room to move.</p>
          </div>

          <div style={{ background: '#fff', padding: '1rem', borderRadius: '6px', boxShadow: 'var(--shadow-sm)' }}>
            <div style={{height: 160, background: '#eee', borderRadius: 4}} />
            <h4 style={{marginTop: '0.75rem'}}>Denim Oversized</h4>
            <p style={{color: 'var(--color-text-light)'}}>Heritage denim, modern silhouette.</p>
          </div>
        </div>

        <div style={{ marginTop: '1.5rem' }}>
          <a href="/products" className="btn-secondary">View All</a>
        </div>
      </section>

    </div>
  );
}

export default Home;

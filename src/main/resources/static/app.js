document.addEventListener('DOMContentLoaded', () => {
    const loginForm = document.getElementById('loginForm');
    const registerForm = document.getElementById('registerForm');
  
    if (loginForm) {
      loginForm.addEventListener('submit', async (e) => {
        e.preventDefault();
        const email = document.getElementById('email').value;
        const password = document.getElementById('password').value;
        try {
          const response = await fetch('/api/auth/login', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ email, password })
          });
          const data = await response.json();
          if (response.ok) {
            localStorage.setItem('token', data.token);
            window.location.href = 'dashboard.html';
          } else {
            alert(data.message || 'Login failed');
          }
        } catch (error) {
          alert('Error: ' + error);
        }
      });
    }
  
    if (registerForm) {
      registerForm.addEventListener('submit', async (e) => {
        e.preventDefault();
        const email = document.getElementById('email').value;
        const password = document.getElementById('password').value;
        try {
          const response = await fetch('/api/auth/register', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ email, password })
          });
          if (response.ok) {
            alert('User registered');
            window.location.href = 'index.html';
          } else {
            const data = await response.json();
            alert(data.message || 'Registration failed');
          }
        } catch (error) {
          alert('Error: ' + error);
        }
      });
    }
  });
  
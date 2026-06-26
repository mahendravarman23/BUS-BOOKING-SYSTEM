async function handleLogin(role) {
    let phone, password;
    if (role === 'user') {
        phone = document.getElementById('userPhone').value;
        password = document.getElementById('userPass').value;
    } else {
        phone = document.getElementById('adminId').value;
        password = document.getElementById('adminPass').value;
    }

    if (role === 'user' && phone.length !== 10) {
        alert('Please enter a valid 10-digit phone number');
        return;
    }

    const res = await fetch('/api/auth/login', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ phone, password })
    });

    if (res.ok) {
        const user = await res.json();
        localStorage.setItem('user', JSON.stringify(user));
        if (user.role === 'ADMIN') window.location.href = 'admin.html';
        else window.location.href = 'buses.html';
    } else {
        const errorMsg = await res.text();
        alert(errorMsg);
    }
}

async function handleRegister() {
    const payload = {
        name: document.getElementById('regName').value,
        phone: document.getElementById('regPhone').value,
        gender: document.getElementById('regGender').value,
        password: document.getElementById('regPass').value,
        role: 'USER'
    };

    if (!payload.name || !payload.phone || !payload.password) {
        alert('Please fill all fields');
        return;
    }

    if (payload.phone.length !== 10) {
        alert('Phone number must be exactly 10 digits');
        return;
    }

    const res = await fetch('/api/auth/register', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(payload)
    });

    if (res.ok) {
        alert('Registration Successful! Please login.');
        toggleRegister(false); // Switch back to login view
    } else {
        const msg = await res.text();
        alert(msg || 'Registration failed');
    }
}

function logout() {
    localStorage.removeItem('user');
    localStorage.removeItem('selectedBusId');
    window.location.href = 'index.html';
}

// Format time from 24h to 12h for display
function formatTime(timeStr) {
    if (!timeStr) return '';
    const [h, m] = timeStr.split(':');
    let hh = parseInt(h);
    const ampm = hh >= 12 ? 'PM' : 'AM';
    hh = hh % 12 || 12;
    return `${hh}:${m} ${ampm}`;
}

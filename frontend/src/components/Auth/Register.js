import React, { useState } from 'react';
import { register } from '../../api';
import { TextField, Button, Container, Typography } from '@mui/material';

const Register = () => {
    const [user, setUser] = useState({ username: '', password: '', email: '' });

    const handleChange = (e) => {
        setUser({ ...user, [e.target.name]: e.target.value });
    };

    const handleSubmit = async (e) => {
        e.preventDefault();
        try {
            await register(user);
            alert('User registered successfully');
        } catch (error) {
            console.error(error);
            alert('Error registering user');
        }
    };

    return (
        <Container maxWidth="xs">
            <Typography variant="h4" gutterBottom>Register</Typography>
            <form onSubmit={handleSubmit}>
                <TextField name="username" label="Username" fullWidth margin="normal" onChange={handleChange} />
                <TextField name="password" label="Password" type="password" fullWidth margin="normal" onChange={handleChange} />
                <TextField name="email" label="Email" fullWidth margin="normal" onChange={handleChange} />
                <Button type="submit" variant="contained" color="primary" fullWidth>Register</Button>
            </form>
        </Container>
    );
};

export default Register;

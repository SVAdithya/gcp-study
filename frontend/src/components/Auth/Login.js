import React, { useState } from 'react';
import { login } from '../../api';
import { TextField, Button, Container, Typography } from '@mui/material';

const Login = () => {
    const [credentials, setCredentials] = useState({ username: '', password: '' });

    const handleChange = (e) => {
        setCredentials({ ...credentials, [e.target.name]: e.target.value });
    };

    const handleSubmit = async (e) => {
        e.preventDefault();
        try {
            const response = await login(credentials.username, credentials.password);
            console.log(response.data);
            alert('User logged in successfully');
        } catch (error) {
            console.error(error);
            alert('Error logging in');
        }
    };

    return (
        <Container maxWidth="xs">
            <Typography variant="h4" gutterBottom>Login</Typography>
            <form onSubmit={handleSubmit}>
                <TextField name="username" label="Username" fullWidth margin="normal" onChange={handleChange} />
                <TextField name="password" label="Password" type="password" fullWidth margin="normal" onChange={handleChange} />
                <Button type="submit" variant="contained" color="primary" fullWidth>Login</Button>
            </form>
        </Container>
    );
};

export default Login;

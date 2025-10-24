import React, { useEffect, useState } from 'react';
import { getTasks } from '../../api';
import { Link } from 'react-router-dom';
import { List, ListItem, ListItemText, Button, Container, Typography } from '@mui/material';

const TaskList = () => {
    const [tasks, setTasks] = useState([]);
    const token = localStorage.getItem('token');

    useEffect(() => {
        const fetchTasks = async () => {
            try {
                const response = await getTasks(token);
                setTasks(response.data);
            } catch (error) {
                console.error(error);
            }
        };
        fetchTasks();
    }, [token]);

    return (
        <Container>
            <Typography variant="h4" gutterBottom>Tasks</Typography>
            <Button variant="contained" color="primary" component={Link} to="/tasks/new">New Task</Button>
            <List>
                {tasks.map(task => (
                    <ListItem key={task.id} button component={Link} to={`/tasks/${task.id}`}>
                        <ListItemText primary={task.title} secondary={task.status} />
                    </ListItem>
                ))}
            </List>
        </Container>
    );
};

export default TaskList;

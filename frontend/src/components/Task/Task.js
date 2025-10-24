import React, { useEffect, useState } from 'react';
import { getTask, deleteTask } from '../../api';
import { useParams, useNavigate, Link } from 'react-router-dom';
import { Container, Typography, Button, Card, CardContent, CardActions } from '@mui/material';

const Task = () => {
    const [task, setTask] = useState(null);
    const { id } = useParams();
    const navigate = useNavigate();
    const token = localStorage.getItem('token');

    useEffect(() => {
        const fetchTask = async () => {
            try {
                const response = await getTask(id, token);
                setTask(response.data);
            } catch (error) {
                console.error(error);
            }
        };
        fetchTask();
    }, [id, token]);

    const handleDelete = async () => {
        try {
            await deleteTask(id, token);
            navigate('/tasks');
        } catch (error) {
            console.error(error);
        }
    };

    if (!task) return <div>Loading...</div>;

    return (
        <Container>
            <Card>
                <CardContent>
                    <Typography variant="h4" gutterBottom>{task.title}</Typography>
                    <Typography variant="body1">{task.description}</Typography>
                    <Typography variant="body2">Status: {task.status}</Typography>
                    <Typography variant="body2">Assignee: {task.assignee ? task.assignee.username : 'Unassigned'}</Typography>
                </CardContent>
                <CardActions>
                    <Button variant="contained" color="primary" component={Link} to={`/tasks/edit/${id}`}>Edit</Button>
                    <Button variant="contained" color="secondary" onClick={handleDelete}>Delete</Button>
                </CardActions>
            </Card>
        </Container>
    );
};

export default Task;

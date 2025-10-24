import React, { useState, useEffect } from 'react';
import { createTask, getTask, updateTask } from '../../api';
import { useParams, useNavigate } from 'react-router-dom';
import { TextField, Button, Container, Typography, MenuItem } from '@mui/material';

const TaskForm = () => {
    const [task, setTask] = useState({ title: '', description: '', status: '', assignee: { username: '' } });
    const { id } = useParams();
    const navigate = useNavigate();
    const token = localStorage.getItem('token');
    const [assigneename, setAssigneename] = useState('');


    useEffect(() => {
        if (id) {
            const fetchTask = async () => {
                try {
                    const response = await getTask(id, token);
                    setTask(response.data);
                    setAssigneename(response.data.assignee.username)
                } catch (error) {
                    console.error(error);
                }
            };
            fetchTask();
        }
    }, [id, token]);

    const handleChange = (e) => {
        setTask({ ...task, [e.target.name]: e.target.value });
    };

    const handleAssigneeChange = (e) => {
        setTask({ ...task, assignee: { ...task.assignee, username: e.target.value } });
        setAssigneename(e.target.value);
    };

    const handleSubmit = async (e) => {
        e.preventDefault();
        try {
            if (id) {
                await updateTask(id, task, token);
            } else {
                await createTask(task, assigneename, token);
            }
            navigate('/tasks');
        } catch (error) {
            console.error(error);
        }
    };

    return (
        <Container maxWidth="xs">
            <Typography variant="h4" gutterBottom>{id ? 'Edit Task' : 'New Task'}</Typography>
            <form onSubmit={handleSubmit}>
                <TextField name="title" label="Title" value={task.title} fullWidth margin="normal" onChange={handleChange} />
                <TextField name="description" label="Description" value={task.description} fullWidth margin="normal" onChange={handleChange} />
                <TextField name="status" label="Status" value={task.status} select fullWidth margin="normal" onChange={handleChange}>
                    <MenuItem value="TO_DO">To Do</MenuItem>
                    <MenuItem value="IN_PROGRESS">In Progress</MenuItem>
                    <MenuItem value="DONE">Done</MenuItem>
                </TextField>
                <TextField name="assignee" label="Assignee" value={assigneename} fullWidth margin="normal" onChange={handleAssigneeChange} />
                <Button type="submit" variant="contained" color="primary" fullWidth>{id ? 'Update' : 'Create'}</Button>
            </form>
        </Container>
    );
};

export default TaskForm;

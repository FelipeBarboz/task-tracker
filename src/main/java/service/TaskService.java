package service;

import model.TaskModel;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class TaskService {

    private List<TaskModel> tasks = new ArrayList<>();
    private int nextId = 1;

    public void addTask(String description) {

        TaskModel novaTask = new TaskModel(
                nextId,
                description,
                "todo",
                new Date(),
                new Date()
        );

        tasks.add(novaTask);
        nextId++;

        System.out.println("Tarefa adicionada!");
    }

    public void listTasks() {

        for (TaskModel task : tasks) {
            System.out.println(
                    STR."\{task.getId()} - \{task.getDescription()} [\{task.getStatus()}]"
            );
        }
    }

    public void deleteTask(int id) {

        boolean removed = tasks.removeIf(task -> task.getId() == id);

        if (removed) {
            System.out.println("Tarefa removida com sucesso!");
        } else {
            System.out.println("Tarefa não encontrada!");
        }
    }
}
package fr.esir.omd.ci;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.ArrayList;
import java.util.List;

/**
 * Gère la liste des tâches de l'application.
 */
public class TaskManager {
    private List<Task> tasks;
    private static final Logger logger = LoggerFactory.getLogger(TaskManager.class);

    public TaskManager() {
        tasks = new ArrayList<>();
    }

    /**
     * Ajoute une tâche à la liste.
     *
     * @param task la tâche à ajouter
     */
    public void addTask(Task task) {
        tasks.add(task);
        logger.info("Nouvelle tâche ajoutée {}", task.getTitle());
    }

    /**
     * Retourne la liste des tâches.
     *
     * @return la liste des tâches
     */
    public List<Task> getTasks() {
        logger.debug("Récupération de la liste des {} tâches", tasks.size());
        return tasks;
    }

}

package fr.esir.omd.ci;

import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Gère la liste des tâches de l'application. */
public class TaskManager {
  private List<Task> tasks;
  private static final Logger logger = LoggerFactory.getLogger(TaskManager.class);

  private int compteurInutile; // champ jamais utilisé

  private void methodeMorte(String parametre) { // méthode jamais appelée
    int variable = 42;
  }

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

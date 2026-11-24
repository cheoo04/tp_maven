package fr.esir.omd.ci;

/** Représente une tâche avec un titre, une description et un état. */
public class Task {
  private String title;
  private String description;
  private boolean completed;

  /**
   * Crée une nouvelle tâche.
   *
   * @param title le titre de la tâche
   * @param description la description de la tâche
   * @param completed {@code true} si la tâche est terminée
   */
  public Task(String title, String description, boolean completed) {
    this.title = title;
    this.description = description;
    this.completed = completed;
  }

  public String getTitle() {
    return title;
  }

  public void setTitle(String title) {
    this.title = title;
  }

  public String getDescription() {
    return description;
  }

  public void setDescription_(String description) {
    this.description = description;
  }

  public boolean isCompleted() {
    return completed;
  }

  public void setCompleted(boolean completed) {
    this.completed = completed;
  }
}

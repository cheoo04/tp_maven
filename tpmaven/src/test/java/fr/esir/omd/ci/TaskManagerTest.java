package fr.esir.omd.ci;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class TaskManagerTest {

  @Test
  public void addTaskAjouteUneTache() {
    TaskManager manager = new TaskManager();
    manager.addTask(new Task("Titre", "Desc", false));
    assertEquals(
        "Le manager devrait contenir exactement 1 tâche après l'ajout",
        2,
        manager.getTasks().size());
  }

  @Test
  public void listeNeuveEstVide() {
    TaskManager manager = new TaskManager();
    assertTrue(manager.getTasks().isEmpty());
  }

  @Test
  public void getTitleRenvoieLeBonTitre() {
    Task task = new Task("Mon Titre", "Desc", false);
    String titre = task.getTitle();
    assertEquals("Mon Titre", titre);
  }
}

package fr.esir.omd.ci;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVPrinter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Exporte une liste de tâches dans différents formats de fichier (JSON, CSV, PDF). */
public class FileHandler {
  private static final Logger logger = LoggerFactory.getLogger(FileHandler.class);

  /**
   * Sauvegarde les tâches au format JSON.
   *
   * @param tasks les tâches à sauvegarder
   * @param filePath le chemin du fichier de sortie
   * @throws IOException si l'écriture du fichier échoue
   */
  public void saveAsJson(List<Task> tasks, String filePath) throws IOException {
    logger.info("Export JSON de {} tâches vers {}", tasks.size(), filePath);
    Gson gson = new GsonBuilder().setPrettyPrinting().create();
    try (FileWriter writer = new FileWriter(filePath)) {
      gson.toJson(tasks, writer);
      logger.debug("Export JSON terminé");
    } catch (IOException e) {
      logger.error("Échec de l'export JSON vers {}", filePath, e);
      throw e;
    }
  }

  /**
   * Sauvegarde les tâches au format CSV.
   *
   * @param tasks les tâches à sauvegarder
   * @param filePath le chemin du fichier de sortie
   * @throws IOException si l'écriture du fichier échoue
   */
  public void saveAsCsv(List<Task> tasks, String filePath) throws IOException {
    logger.info("Export CSV de {} tâches vers {}", tasks.size(), filePath);
    CSVFormat format =
        CSVFormat.DEFAULT.builder().setHeader("Title", "Description", "Completed").build();
    try (CSVPrinter printer = new CSVPrinter(new FileWriter(filePath), format)) {
      for (Task task : tasks) {
        printer.printRecord(task.getTitle(), task.getDescription(), task.isCompleted());
      }
      logger.debug("Export CSV terminé");
    } catch (IOException e) {
      logger.error("Échec de l'export CSV vers {}", filePath, e);
      throw e;
    }
  }

  /**
   * Génère un document PDF contenant les tâches.
   *
   * @param tasks les tâches à inclure dans le PDF
   * @param filePath le chemin du fichier de sortie
   * @throws DocumentException si la création du document PDF échoue
   * @throws IOException si l'écriture du fichier échoue
   */
  public void generatePdf(List<Task> tasks, String filePath) throws DocumentException, IOException {
    logger.info("Generation Pdf de {} tâches vers {}", tasks.size(), filePath);
    Document document = new Document();
    try {
      PdfWriter.getInstance(document, new FileOutputStream(filePath));
      document.open();
      for (Task task : tasks) {
        document.add(new Paragraph("Title: " + task.getTitle()));
        document.add(new Paragraph("Description: " + task.getDescription()));
        document.add(new Paragraph("Completed: " + task.isCompleted()));
        document.add(new Paragraph("\n"));
      }
      logger.debug("Generation PDF terminé");
    } catch (DocumentException | IOException e) {
      logger.error("Échec de la generation PDF vers {}", filePath, e);
      throw e;
    } finally {
      document.close();
    }
  }

  public void generatePdfCopie(List<Task> tasks, String filePath)
      throws DocumentException, IOException {
    logger.info("Generation Pdf de {} tâches vers {}", tasks.size(), filePath);
    Document document = new Document();
    try {
      PdfWriter.getInstance(document, new FileOutputStream(filePath));
      document.open();
      for (Task task : tasks) {
        document.add(new Paragraph("Title: " + task.getTitle()));
        document.add(new Paragraph("Description: " + task.getDescription()));
        document.add(new Paragraph("Completed: " + task.isCompleted()));
        document.add(new Paragraph("\n"));
      }
      logger.debug("Generation PDF terminé");
    } catch (DocumentException | IOException e) {
      logger.error("Échec de la generation PDF vers {}", filePath, e);
      throw e;
    } finally {
      document.close();
    }
  }
}

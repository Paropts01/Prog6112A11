
package rstvseries;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class serieslists extends JFrame
{
  
    private JTable seriesTable;
    private DefaultTableModel tableModel;
    private JButton btnBackExit;
    
    public serieslists() {
        setTitle("Series List");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        initComponents();
        loadSeriesData();
        
        
    }
    
    private void initComponents() {
        // Table columns
        String[] columns = {"ID", "Series Name", "Age Restriction", "Number of Episodes"};

        // DefaultTableModel makes it easy to add rows dynamically
        tableModel = new DefaultTableModel(columns, 0);
        seriesTable = new JTable(tableModel);
        seriesTable.setFillsViewportHeight(true);

        JScrollPane scrollPane = new JScrollPane(seriesTable);
        add(scrollPane, BorderLayout.CENTER);
        
        btnBackExit = new JButton("Back / Exit");
        btnBackExit.addActionListener(e -> handleBackExit());
        add(btnBackExit, BorderLayout.SOUTH);
        
    }

    private void loadSeriesData() {
        // if SeriesModel has a method that returns ArrayList<Series>
        ArrayList<Series> seriesList = SeriesModel.getAllSeries();

        // Clear existing rows
        tableModel.setRowCount(0);

        // Populate the table
        for (Series s : seriesList) {
            Object[] row = {s.getSeriesID(), s.getSeriesName(), s.getSeriesAgeRestriction(), s.getNumOfEpisodes()};
            tableModel.addRow(row);
        }
    }

    // Optional: Refresh button if series are updated dynamically
    public void refreshTable() {
        loadSeriesData();
    }
    
    private void handleBackExit() {
    String input = JOptionPane.showInputDialog(
        this,
        "Press 1 to go back to Menu\nPress any other key to Exit"
    );

    if ("1".equals(input)) {
        new Menu().setVisible(true);  // show menu frame
        this.dispose();               // close current frame
    } else {
        System.exit(0);               // exit program
    }
}


    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new serieslists().setVisible(true); // match class name
        });
    }
}

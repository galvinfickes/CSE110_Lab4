package edu.ucsd.spendingtracker.view.charts;
import edu.ucsd.spendingtracker.model.Category;
import javafx.collections.FXCollections;
import javafx.scene.Node;
import javafx.scene.chart.*;

import java.util.ArrayList;
import java.util.Map;

public class PieChartProvider implements IChartProvider {

    @Override
    public Node createChart(Map<Category, Double> data) {


        ArrayList<PieChart.Data> pieChartData = new ArrayList<PieChart.Data>();

        data.forEach((cat, sum) -> {
            pieChartData.add(new PieChart.Data( cat.name(), sum ));
        });

        PieChart chart = new PieChart(FXCollections.observableArrayList(pieChartData));

        for (PieChart.Data entry : chart.getData()) {
            String color = Category.valueOf(entry.getName() ).color;
            Node slice = entry.getNode();
            
            if (slice != null) { slice.setStyle("-fx-pie-color: " + color + ";"); }
        }

        chart.setLegendVisible(false);
        return chart;
    }

    @Override
    public String getDisplayName() {
        return "Pie Chart";
    }
}
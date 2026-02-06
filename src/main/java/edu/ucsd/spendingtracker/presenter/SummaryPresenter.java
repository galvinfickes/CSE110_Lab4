package edu.ucsd.spendingtracker.presenter;

import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import edu.ucsd.spendingtracker.model.Category;
import edu.ucsd.spendingtracker.model.Expense;
import edu.ucsd.spendingtracker.model.Model;
import edu.ucsd.spendingtracker.view.SummaryView;
import edu.ucsd.spendingtracker.view.charts.IChartProvider;
import javafx.scene.Node;

public class SummaryPresenter extends AbstractPresenter<SummaryView> {
    private Runnable onBack;
    private final List<IChartProvider> chartProviders;

    // MARK: SummaryPresenter
    public SummaryPresenter(Model model, SummaryView view, List<IChartProvider> chartProviders ) {
        super(model, view);
        this.chartProviders = chartProviders;
        this.view.getChartSelector().getItems().addAll(this.chartProviders);

        if (!chartProviders.isEmpty()) {
            this.view.getChartSelector().setValue(this.chartProviders.get(0));
        }

        this.view.getBackButton().setOnAction(e -> {
            if (onBack != null)
                onBack.run();
        });

        this.view.getChartSelector().setOnAction(e -> refresh());
        refresh();
    }

    // MARK: refresh
    public void refresh() {
        List<Expense> expenses = model.getExpenses();
        Map<Category, Double> totals = new TreeMap<>();

        for (Category cat : Category.values()) {
            totals.put(cat, 0.0);
        }

        for (Expense expense : expenses) {
            Category category = expense.getCategory();
            double amount = expense.getAmount();

            double currentTotal = totals.getOrDefault (category, 0.0);
            totals.put (category, currentTotal + amount);
        }

        view.setTotal(model.getTotalSpending());

        IChartProvider selectedProvider = view.getChartSelector().getValue();

        if (selectedProvider != null) {

            Node chartNode = selectedProvider.createChart(totals);
            view.setChartDisplay(chartNode);
        }
    }

    // MARK: setOnBack
    public void setOnBack(Runnable action) {
        this.onBack = action;
    }

    // MARK: updateView
    @Override
    public void updateView() {
        view.setTotal(model.getTotalSpending());
    }

    // MARK: getViewTitle
    @Override
    public String getViewTitle() {
        return "Summary";
    }
}

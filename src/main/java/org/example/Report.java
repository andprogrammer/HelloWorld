package org.example;

public class Report {
    private final String name;
    private final AssetClass assetClass;
    private String premiumAmount;

    public Report(String name, AssetClass assetClass) {
        this.name = name;
        this.assetClass = assetClass;
    }

    public String getName() {
        return name;
    }

    public AssetClass getAssetClass() {
        return assetClass;
    }

    public String getPremiumAmount() {
        return premiumAmount;
    }

    public static class ReportBuilder {
        private final Report report;

        public ReportBuilder(String name, AssetClass assetClass) {
            report = new Report(name, assetClass);
        }

        public ReportBuilder withPremiumAmount(String premiumAmount) {
            report.premiumAmount = premiumAmount;
            return this;
        }

        public Report build() {
            return report;
        }
    }

    @Override
    public String toString() {
        return "Report name: " + name + " asset class: " + assetClass;
    }
}

package org.example;

public final class ReportFactory {
    private ReportFactory() {
    }

    public static Report create(ReportType reportType) {
        return reportType.getReport();
    }
}

package org.example;

public class SnapshotReport {

    public Report generateReport(ReportType reportType) {
        return ReportFactory.create(reportType);
    }
}

package org.example;

import static org.example.AssetClass.EQUITIES;

public class DatabaseEventReportGenerator implements ReportType {
    public Report getReport() {
        return new Report.ReportBuilder("DatabaseEventReport", EQUITIES)
                .withPremiumAmount("2048")
                .build();
    }
}

package org.example;

import static org.example.AssetClass.RATES;

public class XmlReportGenerator implements ReportType {
    public Report getReport() {
        return new Report.ReportBuilder("xmlReport", RATES)
                .withPremiumAmount("1024")
                .build();
    }
}

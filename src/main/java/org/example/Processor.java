package org.example;

public class Processor {
    public static void run() {
        SnapshotReport snapshotReport = new SnapshotReport();
        System.out.println(snapshotReport.generateReport(new XmlReportGenerator()));
        System.out.println(snapshotReport.generateReport(new DatabaseEventReportGenerator()));
    }
}

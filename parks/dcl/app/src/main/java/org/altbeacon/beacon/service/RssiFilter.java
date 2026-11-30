package org.altbeacon.beacon.service;

/* JADX INFO: loaded from: classes7.dex */
public interface RssiFilter {
    void addMeasurement(Integer num);

    double calculateRssi();

    int getMeasurementCount();

    boolean noMeasurementsAvailable();
}

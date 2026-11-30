package com.assaabloy.mobilekeys.api.ble.filter;

import android.os.SystemClock;
import java.util.ArrayList;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class WeightedRunningAverage implements SignalFilter {
    private final long maxAge;
    private double lastAverage = 127.0d;
    private ArrayList<RssiSample> rssiSamples = new ArrayList<>();

    public WeightedRunningAverage(long j) {
        this.maxAge = j;
    }

    private void addMeasurement(Integer num) {
        this.rssiSamples.add(new RssiSample(num, SystemClock.elapsedRealtime()));
    }

    private double calculateRssi(double d) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        refreshMeasurements(jElapsedRealtime);
        double d2 = this.lastAverage;
        if (d2 != 127.0d) {
            d = d2;
        }
        for (RssiSample rssiSample : this.rssiSamples) {
            double dCoeff = coeff(rssiSample.timestamp, jElapsedRealtime);
            d = ((1.0d - dCoeff) * ((double) rssiSample.rssi.intValue())) + (dCoeff * d);
        }
        this.lastAverage = d;
        return d;
    }

    private double coeff(long j, long j2) {
        return Math.exp(((j2 - j) / this.maxAge) * (-1.0d));
    }

    private synchronized void refreshMeasurements(long j) {
        try {
            ArrayList<RssiSample> arrayList = new ArrayList<>();
            for (RssiSample rssiSample : this.rssiSamples) {
                if (j - rssiSample.timestamp < this.maxAge) {
                    arrayList.add(rssiSample);
                }
            }
            this.rssiSamples = arrayList;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.assaabloy.mobilekeys.api.ble.filter.SignalFilter
    public double filter(double d) {
        addMeasurement(Integer.valueOf((int) d));
        return calculateRssi(d);
    }
}

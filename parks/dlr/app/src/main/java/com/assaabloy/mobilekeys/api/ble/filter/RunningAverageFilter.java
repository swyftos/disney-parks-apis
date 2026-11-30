package com.assaabloy.mobilekeys.api.ble.filter;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class RunningAverageFilter implements SignalFilter {
    private ArrayList<RssiSample> mRssiSamples = new ArrayList<>();
    private final long maxAge;

    public RunningAverageFilter(long j) {
        this.maxAge = j;
    }

    private void addMeasurement(Integer num) {
        this.mRssiSamples.add(new RssiSample(num, SystemClock.elapsedRealtime()));
    }

    private double calculateRssi() {
        int i;
        refreshMeasurements();
        int size = this.mRssiSamples.size();
        int i2 = size - 1;
        if (size > 2) {
            int i3 = size / 10;
            i = i3 + 1;
            i2 = (size - i3) - 2;
        } else {
            i = 0;
        }
        double dIntValue = 0.0d;
        for (int i4 = i; i4 <= i2; i4++) {
            dIntValue += (double) this.mRssiSamples.get(i4).rssi.intValue();
        }
        return dIntValue / ((double) ((i2 - i) + 1));
    }

    private synchronized void refreshMeasurements() {
        try {
            ArrayList<RssiSample> arrayList = new ArrayList<>();
            for (RssiSample rssiSample : this.mRssiSamples) {
                if (SystemClock.elapsedRealtime() - rssiSample.timestamp < this.maxAge) {
                    arrayList.add(rssiSample);
                }
            }
            this.mRssiSamples = arrayList;
            Collections.sort(arrayList);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.assaabloy.mobilekeys.api.ble.filter.SignalFilter
    public double filter(double d) {
        addMeasurement(Integer.valueOf((int) d));
        return calculateRssi();
    }
}

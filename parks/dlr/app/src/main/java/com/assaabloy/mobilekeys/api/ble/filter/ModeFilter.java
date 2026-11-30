package com.assaabloy.mobilekeys.api.ble.filter;

import android.os.SystemClock;
import android.util.SparseIntArray;
import androidx.preference.Preference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class ModeFilter implements SignalFilter {
    private final long maxAge;
    private final CircularArray<RssiSample> samples;

    public ModeFilter(int i, long j) {
        this.maxAge = j;
        this.samples = new CircularArray<>(i);
    }

    private int mode(Integer[] numArr) {
        SparseIntArray sparseIntArray = new SparseIntArray();
        int i = SignalFilter.MIN_RSSI;
        int i2 = 1;
        for (Integer num : numArr) {
            int iIntValue = num.intValue();
            if (sparseIntArray.get(iIntValue, Preference.DEFAULT_ORDER) != Integer.MAX_VALUE) {
                int i3 = sparseIntArray.get(iIntValue) + 1;
                sparseIntArray.put(iIntValue, i3);
                if (i3 > i2) {
                    i = iIntValue;
                    i2 = i3;
                }
            } else {
                sparseIntArray.put(iIntValue, 1);
            }
        }
        return i;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.filter.SignalFilter
    public double filter(double d) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.samples.add(new RssiSample(Integer.valueOf((int) d), jElapsedRealtime));
        List<RssiSample> list = this.samples.get();
        ArrayList arrayList = new ArrayList();
        for (RssiSample rssiSample : list) {
            if (jElapsedRealtime - rssiSample.timestamp < this.maxAge) {
                arrayList.add(rssiSample.rssi);
            }
        }
        int iMode = mode((Integer[]) arrayList.toArray(new Integer[0]));
        return iMode != -127 ? iMode : d;
    }
}

package com.assaabloy.mobilekeys.api.ble.filter;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import νεββρλνλοϕγώγθθ.σσσύσσσ;
import νεββρλνλοϕγώγθθ.σύσσσσσ;
import νεββρλνλοϕγώγθθ.σύύσσσσ;
import νεββρλνλοϕγώγθθ.χχχχξχχ;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class RunningAverageFilter implements SignalFilter {
    private ArrayList<RssiSample> mRssiSamples = new ArrayList<>();
    private final long maxAge;

    public RunningAverageFilter(long j) {
        this.maxAge = j;
    }

    private void addMeasurement(Integer num) throws Throwable {
        try {
            this.mRssiSamples.add(new RssiSample(num, ((Long) Class.forName(χχχχξχχ.ЏЏЏЏ040F040F040F("\tf:%\u00026IC1&JE<D%pS\u0013\u0015{,|", (char) (σσσύσσσ.ѭѭ046Dѭ046Dѭ046D() ^ 1672317586), (char) (σσσύσσσ.ѭѭ046Dѭ046Dѭ046D() ^ 1672317489))).getMethod(χχχχξχχ.ЏЏЏЏ040F040F040F("\f\u0012\u0006\u0014\u0016\u0007\u0005q\u0004~\t\u0010\u0004\u0007}", (char) (σσσύσσσ.ѭѭ046Dѭ046Dѭ046D() ^ 1672317549), (char) (σσσύσσσ.ѭѭ046Dѭ046Dѭ046D() ^ 1672317491)), new Class[0]).invoke(null, new Object[0])).longValue()));
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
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
                try {
                    if (((Long) Class.forName(χχχχξχχ.ЏЏЏЏ040F040F040F(",:1@>95\u007fBG\u0003)PKM?H\u001fIMBK", (char) (σύύσσσσ.ѭ046Dѭ046D046Dѭ046D() ^ (-2116079636)), (char) (σύσσσσσ.ѭѭѭ046Dѭѭ046D() ^ 831682818))).getMethod(χχχχξχχ.ЏЏЏЏ040F040F040F("BH<JL=;(:5?F:=4", (char) (σύύσσσσ.ѭ046Dѭ046D046Dѭ046D() ^ (-2116079756)), (char) (σύσσσσσ.ѭѭѭ046Dѭѭ046D() ^ 831682819)), new Class[0]).invoke(null, new Object[0])).longValue() - rssiSample.timestamp < this.maxAge) {
                        arrayList.add(rssiSample);
                    }
                } catch (InvocationTargetException e) {
                    throw e.getCause();
                }
            }
            this.mRssiSamples = arrayList;
            Collections.sort(arrayList);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.assaabloy.mobilekeys.api.ble.filter.SignalFilter
    public double filter(double d) throws Throwable {
        addMeasurement(Integer.valueOf((int) d));
        return calculateRssi();
    }
}

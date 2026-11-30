package com.assaabloy.mobilekeys.api.ble.filter;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import νεββρλνλοϕγώγθθ.σσσύσσσ;
import νεββρλνλοϕγώγθθ.σσύσσσσ;
import νεββρλνλοϕγώγθθ.σύσσσσσ;
import νεββρλνλοϕγώγθθ.σύύσσσσ;
import νεββρλνλοϕγώγθθ.χχχχξχχ;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class WeightedRunningAverage implements SignalFilter {
    private final long maxAge;
    private double lastAverage = 127.0d;
    private ArrayList<RssiSample> rssiSamples = new ArrayList<>();

    public WeightedRunningAverage(long j) {
        this.maxAge = j;
    }

    private void addMeasurement(Integer num) throws Throwable {
        try {
            this.rssiSamples.add(new RssiSample(num, ((Long) Class.forName(χχχχξχχ.ЏЏЏЏ040F040F040F("iwn}{vr=\u007f\u0005@f\u000e\t\u000b|\u0006\\\u0007\u000b\u007f\t", (char) (σσσύσσσ.ѭѭ046Dѭ046Dѭ046D() ^ 1672317500), (char) (σσσύσσσ.ѭѭ046Dѭ046Dѭ046D() ^ 1672317494))).getMethod(χχχχξχχ.ЏЏЏЏ040F040F040F("QYO_cVVEYVbkaf_", (char) (σσύσσσσ.ѭѭ046D046Dѭѭ046D() ^ 402053525), (char) (σσσύσσσ.ѭѭ046Dѭ046Dѭ046D() ^ 1672317501)), new Class[0]).invoke(null, new Object[0])).longValue()));
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }

    private double calculateRssi(double d) throws Throwable {
        try {
            long jLongValue = ((Long) Class.forName(χχχχξχχ.ЏЏ040FЏ040F040F040F("\t\u0015\n\u0017\u0013\f\u0006N\u000f\u0012Ko\u0015\u000e\u000e}\u0005Y\u0002\u0004v}", (char) (σύσσσσσ.ѭѭѭ046Dѭѭ046D() ^ 831682996), (char) (σσσύσσσ.ѭѭ046Dѭ046Dѭ046D() ^ 1672317590), (char) (σσύσσσσ.ѭѭ046D046Dѭѭ046D() ^ 402053593))).getMethod(χχχχξχχ.ЏЏ040FЏ040F040F040F("\b)+S\u0005pE(<;\u00053;|\u0016", (char) (σσύσσσσ.ѭѭ046D046Dѭѭ046D() ^ 402053498), (char) (σύσσσσσ.ѭѭѭ046Dѭѭ046D() ^ 831682882), (char) (σύύσσσσ.ѭ046Dѭ046D046Dѭ046D() ^ (-2116079834))), new Class[0]).invoke(null, new Object[0])).longValue();
            refreshMeasurements(jLongValue);
            double d2 = this.lastAverage;
            if (d2 != 127.0d) {
                d = d2;
            }
            for (RssiSample rssiSample : this.rssiSamples) {
                double dCoeff = coeff(rssiSample.timestamp, jLongValue);
                d = (dCoeff * d) + ((1.0d - dCoeff) * ((double) rssiSample.rssi.intValue()));
            }
            this.lastAverage = d;
            return d;
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }

    private double coeff(long j, long j2) {
        return Math.exp(((j2 - j) / this.maxAge) * (-1.0d));
    }

    private synchronized void refreshMeasurements(long j) {
        ArrayList<RssiSample> arrayList = new ArrayList<>();
        for (RssiSample rssiSample : this.rssiSamples) {
            if (j - rssiSample.timestamp < this.maxAge) {
                arrayList.add(rssiSample);
            }
        }
        this.rssiSamples = arrayList;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.filter.SignalFilter
    public double filter(double d) throws Throwable {
        addMeasurement(Integer.valueOf((int) d));
        return calculateRssi(d);
    }
}

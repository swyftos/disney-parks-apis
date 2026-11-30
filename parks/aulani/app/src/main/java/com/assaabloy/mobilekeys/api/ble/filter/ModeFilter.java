package com.assaabloy.mobilekeys.api.ble.filter;

import android.util.SparseIntArray;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import νεββρλνλοϕγώγθθ.σσσύσσσ;
import νεββρλνλοϕγώγθθ.σύσσσσσ;
import νεββρλνλοϕγώγθθ.σύύσσσσ;
import νεββρλνλοϕγώγθθ.χχχχξχχ;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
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
            if (sparseIntArray.get(iIntValue, Integer.MAX_VALUE) != Integer.MAX_VALUE) {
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
    public double filter(double d) throws Throwable {
        try {
            long jLongValue = ((Long) Class.forName(χχχχξχχ.ЏЏЏЏ040F040F040F("u\u0002v\u0004\u007fxr;{~8\\\u0002zzjqFnpcj", (char) (σύσσσσσ.ѭѭѭ046Dѭѭ046D() ^ 831683050), (char) (σσσύσσσ.ѭѭ046Dѭ046Dѭ046D() ^ 1672317491))).getMethod(χχχχξχχ.ЏЏ040FЏ040F040F040F("IOCQSDB/A<FMAD;", (char) (σύύσσσσ.ѭ046Dѭ046D046Dѭ046D() ^ (-2116079771)), (char) (σύύσσσσ.ѭ046Dѭ046D046Dѭ046D() ^ (-2116079871)), (char) (σσσύσσσ.ѭѭ046Dѭ046Dѭ046D() ^ 1672317493)), new Class[0]).invoke(null, new Object[0])).longValue();
            this.samples.add(new RssiSample(Integer.valueOf((int) d), jLongValue));
            List<RssiSample> list = this.samples.get();
            ArrayList arrayList = new ArrayList();
            for (RssiSample rssiSample : list) {
                if (jLongValue - rssiSample.timestamp < this.maxAge) {
                    arrayList.add(rssiSample.rssi);
                }
            }
            int iMode = mode((Integer[]) arrayList.toArray(new Integer[0]));
            return iMode != -127 ? iMode : d;
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }
}

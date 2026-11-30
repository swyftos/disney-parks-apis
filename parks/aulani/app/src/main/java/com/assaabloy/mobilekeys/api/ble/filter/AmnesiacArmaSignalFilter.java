package com.assaabloy.mobilekeys.api.ble.filter;

import java.lang.reflect.InvocationTargetException;
import νεββρλνλοϕγώγθθ.σσσύσσσ;
import νεββρλνλοϕγώγθθ.σσύσσσσ;
import νεββρλνλοϕγώγθθ.σύσσσσσ;
import νεββρλνλοϕγώγθθ.σύύσσσσ;
import νεββρλνλοϕγώγθθ.χχχχξχχ;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class AmnesiacArmaSignalFilter extends ArmaSignalFilter {
    public static final long SIGNAL_FILTER_RESET_TIME = 2000;
    private long mLastEventTime;
    private final long mMemorySpan;

    public AmnesiacArmaSignalFilter(double d, long j) {
        super(d);
        this.mMemorySpan = j;
    }

    public AmnesiacArmaSignalFilter(long j) {
        this.mMemorySpan = j;
    }

    @Override // com.assaabloy.mobilekeys.api.ble.filter.ArmaSignalFilter, com.assaabloy.mobilekeys.api.ble.filter.SignalFilter
    public double filter(double d) throws Throwable {
        try {
            long jLongValue = ((Long) Class.forName(χχχχξχχ.ЏЏЏЏ040F040F040F("9E:GC<6~?B{ E>>.5\n24'.", (char) (σύύσσσσ.ѭ046Dѭ046D046Dѭ046D() ^ (-2116079801)), (char) (σύσσσσσ.ѭѭѭ046Dѭѭ046D() ^ 831682820))).getMethod(χχχχξχχ.ЏЏ040FЏ040F040F040F("4Bbw\u001e\u0017@5j\u000e$VNx{", (char) (σσύσσσσ.ѭѭ046D046Dѭѭ046D() ^ 402053398), (char) (σύσσσσσ.ѭѭѭ046Dѭѭ046D() ^ 831682841), (char) (σσσύσσσ.ѭѭ046Dѭ046Dѭ046D() ^ 1672317491)), new Class[0]).invoke(null, new Object[0])).longValue();
            if (jLongValue - this.mLastEventTime >= this.mMemorySpan) {
                set(d);
            } else {
                d = super.filter(d);
            }
            this.mLastEventTime = jLongValue;
            return d;
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }
}

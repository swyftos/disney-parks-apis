package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.FilterStatistic;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class zd3 implements FilterStatistic.Monitor {
    private final bd4 a;
    private final sc3 b;
    private final nj1 c;
    private final long d;
    private final TimeUnit e;

    public zd3(bd4 bd4Var, sc3 sc3Var, nj1 nj1Var, long j, TimeUnit timeUnit) {
        vc0.j(bd4Var, "observableLensCore");
        vc0.j(sc3Var, "qualifiedSchedulers");
        vc0.j(nj1Var, "disposeOnClose");
        vc0.j(timeUnit, "filterStatisticRequestIntervalTimeUnit");
        this.a = bd4Var;
        this.b = sc3Var;
        this.c = nj1Var;
        this.d = j;
        this.e = timeUnit;
    }

    public /* synthetic */ zd3(bd4 bd4Var, sc3 sc3Var, nj1 nj1Var, long j, TimeUnit timeUnit, int i, c4 c4Var) {
        this(bd4Var, sc3Var, nj1Var, (i & 8) != 0 ? 500L : j, (i & 16) != 0 ? TimeUnit.MILLISECONDS : timeUnit);
    }
}

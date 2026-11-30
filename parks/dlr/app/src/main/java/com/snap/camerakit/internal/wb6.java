package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class wb6 {
    public final int a;
    public final eo1 b;
    public final hj4 c;
    public final hr3 d;
    public final i90 e;
    public final fb4 f;
    public final r72 g;
    public final String h;

    public wb6(Integer num, ci2 ci2Var, hj4 hj4Var, hr3 hr3Var, i90 i90Var, fb4 fb4Var, r72 r72Var, String str) {
        this.a = num.intValue();
        this.b = (eo1) gt0.a(ci2Var, "proxyDetector not set");
        this.c = hj4Var;
        this.d = hr3Var;
        this.e = i90Var;
        this.f = fb4Var;
        this.g = r72Var;
        this.h = str;
    }

    public final String toString() {
        return new lx0(wb6.class.getSimpleName()).a(String.valueOf(this.a), "defaultPort").a(this.b, "proxyDetector").a(this.c, "syncContext").a(this.d, "serviceConfigParser").a(this.e, "scheduledExecutorService").a(this.f, "channelLogger").a(this.g, "executor").a(this.h, "overrideAuthority").toString();
    }
}

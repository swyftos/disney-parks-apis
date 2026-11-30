package com.snap.camerakit.internal;

import com.snap.camerakit.extension.profiling.Profiler;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class jl5 implements Profiler, cs1 {
    private final Profiler.Configuration a;
    private final nj1 b;
    private final sc3 c;
    private final gy d;

    public jl5(Profiler.Configuration configuration, nj1 nj1Var, sc3 sc3Var) {
        vc0.j(configuration, "configuration");
        vc0.j(nj1Var, "disposeOnClose");
        vc0.j(sc3Var, "schedulers");
        this.a = configuration;
        this.b = nj1Var;
        this.c = sc3Var;
        this.d = l15.a();
    }

    @Override // com.snap.camerakit.internal.cs1
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void a(Profiler.Event event) {
        vc0.j(event, "event");
        if (sd5.a(this.a, event.getClass())) {
            this.d.a(event);
        }
    }
}

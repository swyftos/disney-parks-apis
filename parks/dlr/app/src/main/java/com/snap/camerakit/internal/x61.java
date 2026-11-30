package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensesComponent;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class x61 implements LensesComponent.RemoteApiService.Factory {
    public final LensesComponent.RemoteApiService.Factory a;
    public final cs1 b;
    public final gn4 c;
    public final r8 d;
    public final r8 e;

    public x61(LensesComponent.RemoteApiService.Factory factory, cs1 cs1Var, gn4 gn4Var) {
        ec6 ec6Var = ec6.a;
        a aVar = a.a;
        vc0.j(factory, "delegate");
        vc0.j(cs1Var, "operationalMetricEventReporter");
        this.a = factory;
        this.b = cs1Var;
        this.c = gn4Var;
        this.d = ec6Var;
        this.e = aVar;
    }

    @Override // com.snap.camerakit.lenses.LensesComponent.RemoteApiService.Factory
    public final LensesComponent.RemoteApiService createFor(LensesComponent.Lens lens) {
        long jA;
        vc0.j(lens, "lens");
        r8 r8Var = this.e;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long jA2 = r8Var.a(timeUnit);
        long jA3 = this.d.a(timeUnit);
        try {
            LensesComponent.RemoteApiService remoteApiServiceCreateFor = this.a.createFor(lens);
            r8 r8Var2 = this.d;
            return new fx0(remoteApiServiceCreateFor, this);
        } finally {
            jA = this.d.a(TimeUnit.MILLISECONDS) - jA3;
            this.b.a(new ur4("lens.remote_api.create.count", jA2, 1L));
            this.b.a(new r56("lens.remote_api.create.latency", jA2, jA));
        }
    }

    @Override // com.snap.camerakit.lenses.LensesComponent.RemoteApiService.Factory
    public final Set getSupportedApiSpecIds() {
        return this.a.getSupportedApiSpecIds();
    }
}

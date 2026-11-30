package com.snap.camerakit.internal;

import com.snap.camerakit.extension.profiling.Profiler;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class y72 implements mo2 {
    public final /* synthetic */ cs1 a;
    public final /* synthetic */ r8 b;

    public y72(cs1 cs1Var, r8 r8Var) {
        this.a = cs1Var;
        this.b = r8Var;
    }

    @Override // com.snap.camerakit.internal.mo2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void accept(y56 y56Var) {
        vc0.j(y56Var, "<name for destructuring parameter 0>");
        this.a.a(new Profiler.Event.Lenses.EstimatedMemoryUsageChanged(((tb0) y56Var.a()).a(), ((Number) y56Var.b()).intValue(), this.b.a(TimeUnit.MILLISECONDS)));
    }
}

package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class hq5 implements mo2 {
    public final /* synthetic */ a51 a;
    public final /* synthetic */ l61 b;

    public hq5(a51 a51Var, l61 l61Var) {
        this.a = a51Var;
        this.b = l61Var;
    }

    @Override // com.snap.camerakit.internal.mo2
    public final void accept(Object obj) {
        vc0.j((gc0) obj, "it");
        this.a.a = this.b.i.a(TimeUnit.MILLISECONDS);
    }
}

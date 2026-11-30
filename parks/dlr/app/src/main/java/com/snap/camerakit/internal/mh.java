package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class mh implements mo2 {
    public final /* synthetic */ cs a;

    public mh(cs csVar) {
        this.a = csVar;
    }

    @Override // com.snap.camerakit.internal.mo2
    public final void accept(Object obj) {
        e91 e91Var = (e91) obj;
        vc0.j(e91Var, "lensAdjustmentProperties");
        cs1 cs1Var = this.a.c;
        String str = e91Var.c;
        String str2 = e91Var.a.a.a;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        vc0.j(timeUnit, "timeUnit");
        cs1Var.a(new ba0(str, str2, timeUnit.convert(System.currentTimeMillis(), timeUnit)));
    }
}

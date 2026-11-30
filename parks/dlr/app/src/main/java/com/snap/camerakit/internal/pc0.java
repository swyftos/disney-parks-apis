package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class pc0 extends lm {
    public final /* synthetic */ wm0 b;
    public final /* synthetic */ String c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pc0(wm0 wm0Var, String str, nd0 nd0Var) {
        super(nd0Var);
        this.b = wm0Var;
        this.c = str;
    }

    @Override // com.snap.camerakit.internal.ax, com.snap.camerakit.internal.nd0
    public final void c(p30 p30Var, jg1 jg1Var) {
        this.b.getClass();
        f().c(new s20(p30Var, this.b, ec6.a.a(TimeUnit.MILLISECONDS), this.c), jg1Var);
    }
}

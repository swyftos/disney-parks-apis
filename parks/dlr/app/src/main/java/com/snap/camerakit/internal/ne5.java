package com.snap.camerakit.internal;

import android.os.Handler;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ne5 extends ec2 implements hc {
    public final /* synthetic */ a5 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ne5(a5 a5Var) {
        super(0);
        this.b = a5Var;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        Handler handler = (Handler) this.b.e.getValue();
        l2 l2Var = this.b.a;
        et4 et4Var = ts1.a;
        vc0.j(handler, "<this>");
        return new o70(handler, l2Var);
    }
}

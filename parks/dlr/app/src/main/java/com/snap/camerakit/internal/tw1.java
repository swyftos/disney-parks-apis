package com.snap.camerakit.internal;

import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class tw1 extends IOException {
    public final ql2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tw1(ql2 ql2Var) {
        super("stream was reset: " + ql2Var);
        vc0.j(ql2Var, "errorCode");
        this.a = ql2Var;
    }
}

package com.snap.camerakit.internal;

import java.util.Iterator;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class pz5 implements r9 {
    public final String a;
    public final int b;
    public final int c;
    public final ec2 d;

    /* JADX WARN: Multi-variable type inference failed */
    public pz5(String str, int i, int i2, fv3 fv3Var) {
        vc0.j(str, "input");
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = (ec2) fv3Var;
    }

    @Override // com.snap.camerakit.internal.r9
    public final Iterator iterator() {
        return new jp5(this);
    }
}

package com.snap.camerakit.internal;

import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class bf5 extends wi0 {
    public final /* synthetic */ n5 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bf5(n5 n5Var) {
        super(ej1.a(new StringBuilder(), n5Var.l, " writer"), true);
        this.e = n5Var;
    }

    @Override // com.snap.camerakit.internal.wi0
    public final long a() {
        try {
            return this.e.j() ? 0L : -1L;
        } catch (IOException e) {
            this.e.e(e, null);
            return -1L;
        }
    }
}

package com.snap.camerakit.internal;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class po2 implements pq2 {
    public final /* synthetic */ String a;
    public final /* synthetic */ r83 b;

    public po2(r83 r83Var, String str) {
        this.a = str;
        this.b = r83Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        bd4 bd4Var = (bd4) obj;
        vc0.j(bd4Var, "it");
        return bd4Var.v0(new je2(new AtomicLong(), this.a, this.b));
    }
}

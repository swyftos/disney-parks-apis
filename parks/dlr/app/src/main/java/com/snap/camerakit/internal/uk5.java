package com.snap.camerakit.internal;

import java.net.ConnectException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class uk5 implements pq2 {
    public final /* synthetic */ s46 a;

    public uk5(s46 s46Var) {
        this.a = s46Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        my4 my4Var = (my4) obj;
        vc0.j(my4Var, "status");
        return my4Var.a ? wj0.d(new ConnectException("Connection exists. Skip to essential retries")) : new pp4(this.a.a.e(ta5.a));
    }
}

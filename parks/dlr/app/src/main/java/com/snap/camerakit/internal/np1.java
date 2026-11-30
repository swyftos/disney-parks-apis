package com.snap.camerakit.internal;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class np1 implements mo2 {
    public final /* synthetic */ j52 a;

    public np1(j52 j52Var) {
        this.a = j52Var;
    }

    @Override // com.snap.camerakit.internal.mo2
    public final void accept(Object obj) {
        List list = (List) obj;
        vc0.j(list, "services");
        this.a.b(list);
    }
}

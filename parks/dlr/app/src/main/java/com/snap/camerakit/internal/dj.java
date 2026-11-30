package com.snap.camerakit.internal;

import com.snap.camerakit.ImageProcessor;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class dj implements pq2 {
    public final /* synthetic */ cs1 a;
    public final /* synthetic */ cs1 b;
    public final /* synthetic */ cs1 c;

    public dj(cs1 cs1Var, cs1 cs1Var2, cs1 cs1Var3) {
        this.a = cs1Var;
        this.b = cs1Var2;
        this.c = cs1Var3;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        y56 y56Var = (y56) obj;
        vc0.j(y56Var, "<name for destructuring parameter 0>");
        return new i04((qy2) y56Var.a, (ImageProcessor) ((y56) y56Var.b).b, this.a, this.b, this.c);
    }
}

package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;
import java.io.Closeable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class kk2 implements com.snap.camerakit.c.a {
    public final /* synthetic */ uu2 a;

    public kk2(uu2 uu2Var) {
        this.a = uu2Var;
    }

    public final Closeable a(com.snap.camerakit.c.a.a aVar, com.snap.camerakit.c.a.b bVar, Consumer consumer) {
        vc0.j(aVar, "prompt");
        vc0.j(bVar, "requestUpdate");
        vc0.j(consumer, "onResult");
        uu2 uu2Var = this.a;
        ep4 ep4VarU = uu2Var.c.u(new j02(uu2Var, aVar, bVar, new la2(uu2Var, aVar, consumer)));
        kr5 kr5Var = new kr5();
        ep4VarU.m(kr5Var);
        return ki1.c(kr5Var);
    }
}

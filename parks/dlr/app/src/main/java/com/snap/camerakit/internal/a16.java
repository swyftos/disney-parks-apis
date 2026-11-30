package com.snap.camerakit.internal;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class a16 implements ek0.b.a.a {
    public final ek0.b.a a;
    public final ek0.b.a.a b;
    public final bd4 c;
    public final cs1 d;
    public final d83 e;
    public final a5 f;
    public final nj1 g;
    public final ConcurrentHashMap h;

    public a16(ek0.b.a aVar, ek0.b.a.a aVar2, bd4 bd4Var, cs1 cs1Var, d83 d83Var, a5 a5Var, nj1 nj1Var) {
        vc0.j(aVar, "adjustment");
        vc0.j(aVar2, "controller");
        this.a = aVar;
        this.b = aVar2;
        this.c = bd4Var;
        this.d = cs1Var;
        this.e = d83Var;
        this.f = a5Var;
        this.g = nj1Var;
        this.h = new ConcurrentHashMap();
    }
}

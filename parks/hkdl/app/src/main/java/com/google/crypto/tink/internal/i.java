package com.google.crypto.tink.internal;

import com.google.crypto.tink.shaded.protobuf.a1;
import com.google.crypto.tink.shaded.protobuf.s0;
import java.security.GeneralSecurityException;
import zb0.o0;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public class i<P> implements ob0.h<P> {
    final String a;
    final Class<P> b;
    final zb0.e0.c c;
    final a1<? extends s0> d;

    i(String str, Class<P> cls, zb0.e0.c cVar, a1<? extends s0> a1Var) {
        this.d = a1Var;
        this.a = str;
        this.b = cls;
        this.c = cVar;
    }

    public static <P> ob0.h<P> e(String str, Class<P> cls, zb0.e0.c cVar, a1<? extends s0> a1Var) {
        return new i(str, cls, cVar, a1Var);
    }

    @Override // ob0.h
    public final Class<P> a() {
        return this.b;
    }

    @Override // ob0.h
    public final zb0.e0 b(com.google.crypto.tink.shaded.protobuf.h hVar) throws GeneralSecurityException {
        f0 f0Var = (f0) w.c().n(p.f().c(w.c().h(g0.b(zb0.g0.Y().t(this.a).u(hVar).s(o0.RAW).build())), null), f0.class, ob0.f.a());
        return zb0.e0.Y().t(f0Var.f()).u(f0Var.g()).s(f0Var.d()).build();
    }

    @Override // ob0.h
    public P c(com.google.crypto.tink.shaded.protobuf.h hVar) throws GeneralSecurityException {
        return (P) t.b().a(w.c().f(f0.b(this.a, hVar, this.c, o0.RAW, null), ob0.f.a()), this.b);
    }

    @Override // ob0.h
    public final String d() {
        return this.a;
    }
}

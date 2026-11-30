package com.google.crypto.tink.internal;

import com.google.crypto.tink.shaded.protobuf.a1;
import com.google.crypto.tink.shaded.protobuf.s0;
import java.security.GeneralSecurityException;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public class i<P> implements na0.h<P> {
    final String a;
    final Class<P> b;
    final ya0.e0.c c;
    final a1<? extends s0> d;

    i(String str, Class<P> cls, ya0.e0.c cVar, a1<? extends s0> a1Var) {
        this.d = a1Var;
        this.a = str;
        this.b = cls;
        this.c = cVar;
    }

    public static <P> na0.h<P> e(String str, Class<P> cls, ya0.e0.c cVar, a1<? extends s0> a1Var) {
        return new i(str, cls, cVar, a1Var);
    }

    @Override // na0.h
    public final Class<P> a() {
        return this.b;
    }

    @Override // na0.h
    public final ya0.e0 b(com.google.crypto.tink.shaded.protobuf.h hVar) throws GeneralSecurityException {
        f0 f0Var = (f0) w.c().n(p.f().c(w.c().h(g0.b(ya0.g0.X().s(this.a).t(hVar).r(o0.RAW).e())), null), f0.class, na0.f.a());
        return ya0.e0.X().s(f0Var.f()).t(f0Var.g()).r(f0Var.d()).e();
    }

    @Override // na0.h
    public P c(com.google.crypto.tink.shaded.protobuf.h hVar) throws GeneralSecurityException {
        return (P) t.b().a(w.c().f(f0.b(this.a, hVar, this.c, o0.RAW, null), na0.f.a()), this.b);
    }

    @Override // na0.h
    public final String d() {
        return this.a;
    }
}

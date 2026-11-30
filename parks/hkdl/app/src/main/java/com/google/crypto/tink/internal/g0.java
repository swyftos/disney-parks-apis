package com.google.crypto.tink.internal;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class g0 implements j0 {
    private final dc0.a a;
    private final zb0.g0 b;

    private g0(zb0.g0 g0Var, dc0.a aVar) {
        this.b = g0Var;
        this.a = aVar;
    }

    public static g0 b(zb0.g0 g0Var) throws GeneralSecurityException {
        return new g0(g0Var, m0.b(g0Var.W()));
    }

    public static g0 c(zb0.g0 g0Var) {
        return new g0(g0Var, m0.h(g0Var.W()));
    }

    @Override // com.google.crypto.tink.internal.j0
    public dc0.a a() {
        return this.a;
    }

    public zb0.g0 d() {
        return this.b;
    }
}

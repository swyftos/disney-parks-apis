package com.google.crypto.tink.internal;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes34.dex */
public final class g0 implements j0 {
    private final kc0.a a;
    private final gc0.g0 b;

    private g0(gc0.g0 g0Var, kc0.a aVar) {
        this.b = g0Var;
        this.a = aVar;
    }

    public static g0 b(gc0.g0 g0Var) throws GeneralSecurityException {
        return new g0(g0Var, m0.b(g0Var.V()));
    }

    public static g0 c(gc0.g0 g0Var) {
        return new g0(g0Var, m0.h(g0Var.V()));
    }

    @Override // com.google.crypto.tink.internal.j0
    public kc0.a a() {
        return this.a;
    }

    public gc0.g0 d() {
        return this.b;
    }
}

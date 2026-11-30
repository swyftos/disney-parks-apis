package com.google.crypto.tink.internal;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class g0 implements j0 {
    private final cb0.a a;
    private final ya0.g0 b;

    private g0(ya0.g0 g0Var, cb0.a aVar) {
        this.b = g0Var;
        this.a = aVar;
    }

    public static g0 b(ya0.g0 g0Var) throws GeneralSecurityException {
        return new g0(g0Var, m0.b(g0Var.V()));
    }

    public static g0 c(ya0.g0 g0Var) {
        return new g0(g0Var, m0.h(g0Var.V()));
    }

    @Override // com.google.crypto.tink.internal.j0
    public cb0.a a() {
        return this.a;
    }

    public ya0.g0 d() {
        return this.b;
    }
}

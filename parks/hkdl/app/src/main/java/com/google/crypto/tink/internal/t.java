package com.google.crypto.tink.internal;

import java.security.GeneralSecurityException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class t {
    private static t b = new t();
    private final AtomicReference<d0> a = new AtomicReference<>(d0.d().c());

    t() {
    }

    public static t b() {
        return b;
    }

    public <KeyT extends ob0.g, PrimitiveT> PrimitiveT a(KeyT keyt, Class<PrimitiveT> cls) throws GeneralSecurityException {
        return (PrimitiveT) this.a.get().f(keyt, cls);
    }

    public synchronized <KeyT extends ob0.g, PrimitiveT> void c(b0<KeyT, PrimitiveT> b0Var) throws GeneralSecurityException {
        this.a.set(d0.e(this.a.get()).d(b0Var).c());
    }

    public synchronized <InputPrimitiveT, WrapperPrimitiveT> void d(e0<InputPrimitiveT, WrapperPrimitiveT> e0Var) throws GeneralSecurityException {
        this.a.set(d0.e(this.a.get()).e(e0Var).c());
    }

    public <WrapperPrimitiveT> WrapperPrimitiveT e(h hVar, l lVar, Class<WrapperPrimitiveT> cls) throws GeneralSecurityException {
        return (WrapperPrimitiveT) this.a.get().g(hVar, lVar, cls);
    }
}

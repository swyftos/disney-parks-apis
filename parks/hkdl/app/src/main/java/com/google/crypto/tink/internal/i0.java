package com.google.crypto.tink.internal;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class i0 extends d {
    private static final i0 a = new i0();

    private i0() {
    }

    public static i0 b() {
        return a;
    }

    @Override // com.google.crypto.tink.internal.d
    public <P> P a(h hVar, l lVar, Class<P> cls) throws GeneralSecurityException {
        return (P) t.b().e(hVar, lVar, cls);
    }
}

package com.google.crypto.tink.internal;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public interface e0<B, P> {

    public interface a<B> {
        B a(h.a aVar) throws GeneralSecurityException;
    }

    Class<P> a();

    Class<B> b();

    P c(h hVar, l lVar, a<B> aVar) throws GeneralSecurityException;
}

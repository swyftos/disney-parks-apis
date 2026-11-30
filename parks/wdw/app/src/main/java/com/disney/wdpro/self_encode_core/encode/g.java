package com.disney.wdpro.self_encode_core.encode;

import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: classes27.dex */
public final class g implements jm0.e<e> {
    private final jm0.j<c80.a> aesEncryptionAndDecryptionProvider;
    private final jm0.j<x70.a> desfireEV1AdapterImplProvider;
    private final jm0.j<l0> ioDispatcherProvider;
    private final jm0.j<a80.c> nfcReaderModeDelegateProvider;

    private g(jm0.j<a80.c> jVar, jm0.j<c80.a> jVar2, jm0.j<x70.a> jVar3, jm0.j<l0> jVar4) {
        this.nfcReaderModeDelegateProvider = jVar;
        this.aesEncryptionAndDecryptionProvider = jVar2;
        this.desfireEV1AdapterImplProvider = jVar3;
        this.ioDispatcherProvider = jVar4;
    }

    public static g a(jm0.j<a80.c> jVar, jm0.j<c80.a> jVar2, jm0.j<x70.a> jVar3, jm0.j<l0> jVar4) {
        return new g(jVar, jVar2, jVar3, jVar4);
    }

    public static e c(a80.c cVar, c80.a aVar, x70.a aVar2, l0 l0Var) {
        return new e(cVar, aVar, aVar2, l0Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e get() {
        return c((a80.c) this.nfcReaderModeDelegateProvider.get(), (c80.a) this.aesEncryptionAndDecryptionProvider.get(), (x70.a) this.desfireEV1AdapterImplProvider.get(), (l0) this.ioDispatcherProvider.get());
    }
}

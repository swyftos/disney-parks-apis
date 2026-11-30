package com.disney.wdpro.photopasslib.business;

import com.google.zxing.p;
import if0.b;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes23.dex */
public final class QRCodeGeneratorImpl_Factory implements e<QRCodeGeneratorImpl> {
    private final j<b> qrCodeWriterProvider;
    private final j<p> readerProvider;

    private QRCodeGeneratorImpl_Factory(j<b> jVar, j<p> jVar2) {
        this.qrCodeWriterProvider = jVar;
        this.readerProvider = jVar2;
    }

    public static QRCodeGeneratorImpl_Factory create(j<b> jVar, j<p> jVar2) {
        return new QRCodeGeneratorImpl_Factory(jVar, jVar2);
    }

    public static QRCodeGeneratorImpl newInstance(b bVar, p pVar) {
        return new QRCodeGeneratorImpl(bVar, pVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public QRCodeGeneratorImpl m28get() {
        return newInstance((b) this.qrCodeWriterProvider.get(), (p) this.readerProvider.get());
    }
}

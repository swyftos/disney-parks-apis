package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.photopasslib.business.QRCodeGenerator;
import com.google.zxing.p;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassLibraryDaggerModule_ProvidesQRCodeGeneratorFactory implements e<QRCodeGenerator> {
    private final PhotoPassLibraryDaggerModule module;
    private final j<ae0.b> qrCodeWriterProvider;
    private final j<p> readerProvider;

    private PhotoPassLibraryDaggerModule_ProvidesQRCodeGeneratorFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<ae0.b> jVar, j<p> jVar2) {
        this.module = photoPassLibraryDaggerModule;
        this.qrCodeWriterProvider = jVar;
        this.readerProvider = jVar2;
    }

    public static PhotoPassLibraryDaggerModule_ProvidesQRCodeGeneratorFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<ae0.b> jVar, j<p> jVar2) {
        return new PhotoPassLibraryDaggerModule_ProvidesQRCodeGeneratorFactory(photoPassLibraryDaggerModule, jVar, jVar2);
    }

    public static QRCodeGenerator providesQRCodeGenerator(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, ae0.b bVar, p pVar) {
        return (QRCodeGenerator) i.e(photoPassLibraryDaggerModule.providesQRCodeGenerator(bVar, pVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public QRCodeGenerator m210get() {
        return providesQRCodeGenerator(this.module, (ae0.b) this.qrCodeWriterProvider.get(), (p) this.readerProvider.get());
    }
}

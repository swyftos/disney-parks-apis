package com.disney.wdpro.photopasslib.di;

import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassLibraryDaggerModule_ProvidesQRCodeWriterFactory implements e<ae0.b> {
    private final PhotoPassLibraryDaggerModule module;

    private PhotoPassLibraryDaggerModule_ProvidesQRCodeWriterFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule) {
        this.module = photoPassLibraryDaggerModule;
    }

    public static PhotoPassLibraryDaggerModule_ProvidesQRCodeWriterFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule) {
        return new PhotoPassLibraryDaggerModule_ProvidesQRCodeWriterFactory(photoPassLibraryDaggerModule);
    }

    public static ae0.b providesQRCodeWriter(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule) {
        return (ae0.b) i.e(photoPassLibraryDaggerModule.providesQRCodeWriter());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ae0.b m211get() {
        return providesQRCodeWriter(this.module);
    }
}

package com.disney.wdpro.photopasslib.di;

import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes23.dex */
public final class PhotoPassLibraryDaggerModule_ProvidesQRCodeWriterFactory implements e<if0.b> {
    private final PhotoPassLibraryDaggerModule module;

    private PhotoPassLibraryDaggerModule_ProvidesQRCodeWriterFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule) {
        this.module = photoPassLibraryDaggerModule;
    }

    public static PhotoPassLibraryDaggerModule_ProvidesQRCodeWriterFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule) {
        return new PhotoPassLibraryDaggerModule_ProvidesQRCodeWriterFactory(photoPassLibraryDaggerModule);
    }

    public static if0.b providesQRCodeWriter(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule) {
        return (if0.b) i.e(photoPassLibraryDaggerModule.providesQRCodeWriter());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public if0.b m211get() {
        return providesQRCodeWriter(this.module);
    }
}

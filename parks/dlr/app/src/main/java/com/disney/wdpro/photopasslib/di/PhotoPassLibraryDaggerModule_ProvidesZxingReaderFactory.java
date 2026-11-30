package com.disney.wdpro.photopasslib.di;

import com.google.zxing.p;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassLibraryDaggerModule_ProvidesZxingReaderFactory implements e<p> {
    private final PhotoPassLibraryDaggerModule module;

    private PhotoPassLibraryDaggerModule_ProvidesZxingReaderFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule) {
        this.module = photoPassLibraryDaggerModule;
    }

    public static PhotoPassLibraryDaggerModule_ProvidesZxingReaderFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule) {
        return new PhotoPassLibraryDaggerModule_ProvidesZxingReaderFactory(photoPassLibraryDaggerModule);
    }

    public static p providesZxingReader(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule) {
        return (p) i.e(photoPassLibraryDaggerModule.providesZxingReader());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public p m215get() {
        return providesZxingReader(this.module);
    }
}

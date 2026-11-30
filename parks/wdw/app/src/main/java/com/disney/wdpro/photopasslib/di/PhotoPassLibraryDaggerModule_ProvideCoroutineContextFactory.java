package com.disney.wdpro.photopasslib.di;

import jm0.e;
import jm0.i;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes23.dex */
public final class PhotoPassLibraryDaggerModule_ProvideCoroutineContextFactory implements e<CoroutineContext> {
    private final PhotoPassLibraryDaggerModule module;

    private PhotoPassLibraryDaggerModule_ProvideCoroutineContextFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule) {
        this.module = photoPassLibraryDaggerModule;
    }

    public static PhotoPassLibraryDaggerModule_ProvideCoroutineContextFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule) {
        return new PhotoPassLibraryDaggerModule_ProvideCoroutineContextFactory(photoPassLibraryDaggerModule);
    }

    public static CoroutineContext provideCoroutineContext(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule) {
        return (CoroutineContext) i.e(photoPassLibraryDaggerModule.provideCoroutineContext());
    }

    public CoroutineContext get() {
        return provideCoroutineContext(this.module);
    }
}

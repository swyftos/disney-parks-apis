package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.photopasslib.ui.util.LoadingViewConfigBuilder;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassLibraryDaggerModule_ProvidesLoadingViewConfigBuilderFactory implements e<LoadingViewConfigBuilder> {
    private final PhotoPassLibraryDaggerModule module;

    private PhotoPassLibraryDaggerModule_ProvidesLoadingViewConfigBuilderFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule) {
        this.module = photoPassLibraryDaggerModule;
    }

    public static PhotoPassLibraryDaggerModule_ProvidesLoadingViewConfigBuilderFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule) {
        return new PhotoPassLibraryDaggerModule_ProvidesLoadingViewConfigBuilderFactory(photoPassLibraryDaggerModule);
    }

    public static LoadingViewConfigBuilder providesLoadingViewConfigBuilder(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule) {
        return (LoadingViewConfigBuilder) i.e(photoPassLibraryDaggerModule.providesLoadingViewConfigBuilder());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LoadingViewConfigBuilder m204get() {
        return providesLoadingViewConfigBuilder(this.module);
    }
}

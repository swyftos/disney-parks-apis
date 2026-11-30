package com.disney.wdpro.photopasslib.di;

import androidx.lifecycle.r1;
import com.disney.wdpro.photopasslib.vpw.manager.AttractionPreviewWallManager;
import kotlin.coroutines.CoroutineContext;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassLibraryDaggerModule_ProvideAttractionPreviewWallViewModelFactory implements e<r1> {
    private final j<AttractionPreviewWallManager> attractionPreviewWallManagerProvider;
    private final j<CoroutineContext> coroutineContextProvider;
    private final PhotoPassLibraryDaggerModule module;

    private PhotoPassLibraryDaggerModule_ProvideAttractionPreviewWallViewModelFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<AttractionPreviewWallManager> jVar, j<CoroutineContext> jVar2) {
        this.module = photoPassLibraryDaggerModule;
        this.attractionPreviewWallManagerProvider = jVar;
        this.coroutineContextProvider = jVar2;
    }

    public static PhotoPassLibraryDaggerModule_ProvideAttractionPreviewWallViewModelFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<AttractionPreviewWallManager> jVar, j<CoroutineContext> jVar2) {
        return new PhotoPassLibraryDaggerModule_ProvideAttractionPreviewWallViewModelFactory(photoPassLibraryDaggerModule, jVar, jVar2);
    }

    public static r1 provideAttractionPreviewWallViewModel(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, AttractionPreviewWallManager attractionPreviewWallManager, CoroutineContext coroutineContext) {
        return (r1) i.e(photoPassLibraryDaggerModule.provideAttractionPreviewWallViewModel(attractionPreviewWallManager, coroutineContext));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r1 m142get() {
        return provideAttractionPreviewWallViewModel(this.module, (AttractionPreviewWallManager) this.attractionPreviewWallManagerProvider.get(), (CoroutineContext) this.coroutineContextProvider.get());
    }
}

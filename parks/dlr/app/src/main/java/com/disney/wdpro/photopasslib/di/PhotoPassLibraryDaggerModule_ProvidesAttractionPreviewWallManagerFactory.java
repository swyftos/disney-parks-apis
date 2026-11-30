package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.photopasslib.vpw.manager.AttractionPreviewWallManager;
import com.disney.wdpro.photopasslib.vpw.manager.AttractionPreviewWallManagerImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassLibraryDaggerModule_ProvidesAttractionPreviewWallManagerFactory implements e<AttractionPreviewWallManager> {
    private final j<AttractionPreviewWallManagerImpl> attractionPreviewWallManagerProvider;
    private final PhotoPassLibraryDaggerModule module;

    private PhotoPassLibraryDaggerModule_ProvidesAttractionPreviewWallManagerFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<AttractionPreviewWallManagerImpl> jVar) {
        this.module = photoPassLibraryDaggerModule;
        this.attractionPreviewWallManagerProvider = jVar;
    }

    public static PhotoPassLibraryDaggerModule_ProvidesAttractionPreviewWallManagerFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<AttractionPreviewWallManagerImpl> jVar) {
        return new PhotoPassLibraryDaggerModule_ProvidesAttractionPreviewWallManagerFactory(photoPassLibraryDaggerModule, jVar);
    }

    public static AttractionPreviewWallManager providesAttractionPreviewWallManager(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, AttractionPreviewWallManagerImpl attractionPreviewWallManagerImpl) {
        return (AttractionPreviewWallManager) i.e(photoPassLibraryDaggerModule.providesAttractionPreviewWallManager(attractionPreviewWallManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AttractionPreviewWallManager m181get() {
        return providesAttractionPreviewWallManager(this.module, (AttractionPreviewWallManagerImpl) this.attractionPreviewWallManagerProvider.get());
    }
}

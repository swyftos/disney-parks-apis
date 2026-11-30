package com.disney.wdpro.photopasslib.vpw;

import com.disney.wdpro.photopasslib.vpw.manager.AttractionPreviewWallManager;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes23.dex */
public final class AttractionPreviewWallPhotoSelectorViewModel_Factory implements jm0.e<AttractionPreviewWallPhotoSelectorViewModel> {
    private final jm0.j<AttractionPreviewWallManager> attractionPreviewWallManagerProvider;
    private final jm0.j<CoroutineContext> coroutineContextProvider;

    private AttractionPreviewWallPhotoSelectorViewModel_Factory(jm0.j<AttractionPreviewWallManager> jVar, jm0.j<CoroutineContext> jVar2) {
        this.attractionPreviewWallManagerProvider = jVar;
        this.coroutineContextProvider = jVar2;
    }

    public static AttractionPreviewWallPhotoSelectorViewModel_Factory create(jm0.j<AttractionPreviewWallManager> jVar, jm0.j<CoroutineContext> jVar2) {
        return new AttractionPreviewWallPhotoSelectorViewModel_Factory(jVar, jVar2);
    }

    public static AttractionPreviewWallPhotoSelectorViewModel newInstance(AttractionPreviewWallManager attractionPreviewWallManager, CoroutineContext coroutineContext) {
        return new AttractionPreviewWallPhotoSelectorViewModel(attractionPreviewWallManager, coroutineContext);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AttractionPreviewWallPhotoSelectorViewModel m483get() {
        return newInstance((AttractionPreviewWallManager) this.attractionPreviewWallManagerProvider.get(), (CoroutineContext) this.coroutineContextProvider.get());
    }
}

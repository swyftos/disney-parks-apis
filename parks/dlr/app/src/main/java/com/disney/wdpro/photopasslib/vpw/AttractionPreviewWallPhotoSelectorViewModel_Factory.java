package com.disney.wdpro.photopasslib.vpw;

import com.disney.wdpro.photopasslib.vpw.manager.AttractionPreviewWallManager;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class AttractionPreviewWallPhotoSelectorViewModel_Factory implements tk0.e<AttractionPreviewWallPhotoSelectorViewModel> {
    private final tk0.j<AttractionPreviewWallManager> attractionPreviewWallManagerProvider;
    private final tk0.j<CoroutineContext> coroutineContextProvider;

    private AttractionPreviewWallPhotoSelectorViewModel_Factory(tk0.j<AttractionPreviewWallManager> jVar, tk0.j<CoroutineContext> jVar2) {
        this.attractionPreviewWallManagerProvider = jVar;
        this.coroutineContextProvider = jVar2;
    }

    public static AttractionPreviewWallPhotoSelectorViewModel_Factory create(tk0.j<AttractionPreviewWallManager> jVar, tk0.j<CoroutineContext> jVar2) {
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

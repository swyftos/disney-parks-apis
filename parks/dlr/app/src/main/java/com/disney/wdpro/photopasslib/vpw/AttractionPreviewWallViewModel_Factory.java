package com.disney.wdpro.photopasslib.vpw;

import com.disney.wdpro.photopasslib.vpw.manager.AttractionPreviewWallManager;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class AttractionPreviewWallViewModel_Factory implements tk0.e<AttractionPreviewWallViewModel> {
    private final tk0.j<AttractionPreviewWallManager> attractionPreviewWallManagerProvider;
    private final tk0.j<CoroutineContext> coroutineContextProvider;

    private AttractionPreviewWallViewModel_Factory(tk0.j<AttractionPreviewWallManager> jVar, tk0.j<CoroutineContext> jVar2) {
        this.attractionPreviewWallManagerProvider = jVar;
        this.coroutineContextProvider = jVar2;
    }

    public static AttractionPreviewWallViewModel_Factory create(tk0.j<AttractionPreviewWallManager> jVar, tk0.j<CoroutineContext> jVar2) {
        return new AttractionPreviewWallViewModel_Factory(jVar, jVar2);
    }

    public static AttractionPreviewWallViewModel newInstance(AttractionPreviewWallManager attractionPreviewWallManager, CoroutineContext coroutineContext) {
        return new AttractionPreviewWallViewModel(attractionPreviewWallManager, coroutineContext);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AttractionPreviewWallViewModel m484get() {
        return newInstance((AttractionPreviewWallManager) this.attractionPreviewWallManagerProvider.get(), (CoroutineContext) this.coroutineContextProvider.get());
    }
}

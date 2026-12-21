package com.go.disney.disneycruise.onboard.legacyfolio.di;

import com.go.disney.disneycruise.onboard.legacyfolio.ui.adapter.FolioAdapter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardFolioModule_ProvideFolioAdapterFactory implements Factory<FolioAdapter> {
    private final DclOnBoardFolioModule module;

    private DclOnBoardFolioModule_ProvideFolioAdapterFactory(DclOnBoardFolioModule module) {
        this.module = module;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FolioAdapter m1584get() {
        return provideFolioAdapter(this.module);
    }

    public static DclOnBoardFolioModule_ProvideFolioAdapterFactory create(DclOnBoardFolioModule module) {
        return new DclOnBoardFolioModule_ProvideFolioAdapterFactory(module);
    }

    public static FolioAdapter provideFolioAdapter(DclOnBoardFolioModule instance) {
        return (FolioAdapter) Preconditions.checkNotNullFromProvides(instance.provideFolioAdapter());
    }
}

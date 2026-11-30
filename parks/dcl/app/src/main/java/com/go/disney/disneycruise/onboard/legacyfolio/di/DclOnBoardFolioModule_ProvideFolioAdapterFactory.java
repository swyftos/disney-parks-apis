package com.go.disney.disneycruise.onboard.legacyfolio.di;

import com.go.disney.disneycruise.onboard.legacyfolio.ui.adapter.FolioAdapter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardFolioModule_ProvideFolioAdapterFactory implements Factory<FolioAdapter> {
    private final DclOnBoardFolioModule module;

    private DclOnBoardFolioModule_ProvideFolioAdapterFactory(DclOnBoardFolioModule module) {
        this.module = module;
    }

    @Override // javax.inject.Provider
    public FolioAdapter get() {
        return provideFolioAdapter(this.module);
    }

    public static DclOnBoardFolioModule_ProvideFolioAdapterFactory create(DclOnBoardFolioModule module) {
        return new DclOnBoardFolioModule_ProvideFolioAdapterFactory(module);
    }

    public static FolioAdapter provideFolioAdapter(DclOnBoardFolioModule instance) {
        return (FolioAdapter) Preconditions.checkNotNullFromProvides(instance.provideFolioAdapter());
    }
}

package com.go.disney.disneycruise.onboard.folio.di;

import android.content.Context;
import com.go.disney.disneycruise.onboard.folio.data.local.OnboardFolioDataBase;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardFolioModule_ProvideOnboardFolioDataBaseFactory implements Factory<OnboardFolioDataBase> {
    private final Provider<Context> contextProvider;
    private final DclOnBoardFolioModule module;

    private DclOnBoardFolioModule_ProvideOnboardFolioDataBaseFactory(DclOnBoardFolioModule module, Provider<Context> contextProvider) {
        this.module = module;
        this.contextProvider = contextProvider;
    }

    @Override // javax.inject.Provider
    public OnboardFolioDataBase get() {
        return provideOnboardFolioDataBase(this.module, this.contextProvider.get());
    }

    public static DclOnBoardFolioModule_ProvideOnboardFolioDataBaseFactory create(DclOnBoardFolioModule module, Provider<Context> contextProvider) {
        return new DclOnBoardFolioModule_ProvideOnboardFolioDataBaseFactory(module, contextProvider);
    }

    public static OnboardFolioDataBase provideOnboardFolioDataBase(DclOnBoardFolioModule instance, Context context) {
        return (OnboardFolioDataBase) Preconditions.checkNotNullFromProvides(instance.provideOnboardFolioDataBase(context));
    }
}

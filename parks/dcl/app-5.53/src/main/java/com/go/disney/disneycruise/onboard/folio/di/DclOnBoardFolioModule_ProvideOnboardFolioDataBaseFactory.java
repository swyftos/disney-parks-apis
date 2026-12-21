package com.go.disney.disneycruise.onboard.folio.di;

import android.content.Context;
import com.go.disney.disneycruise.onboard.folio.data.local.OnboardFolioDataBase;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardFolioModule_ProvideOnboardFolioDataBaseFactory implements Factory<OnboardFolioDataBase> {
    private final Provider<Context> contextProvider;
    private final DclOnBoardFolioModule module;

    private DclOnBoardFolioModule_ProvideOnboardFolioDataBaseFactory(DclOnBoardFolioModule module, Provider<Context> contextProvider) {
        this.module = module;
        this.contextProvider = contextProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OnboardFolioDataBase m1557get() {
        return provideOnboardFolioDataBase(this.module, (Context) this.contextProvider.get());
    }

    public static DclOnBoardFolioModule_ProvideOnboardFolioDataBaseFactory create(DclOnBoardFolioModule module, Provider<Context> contextProvider) {
        return new DclOnBoardFolioModule_ProvideOnboardFolioDataBaseFactory(module, contextProvider);
    }

    public static OnboardFolioDataBase provideOnboardFolioDataBase(DclOnBoardFolioModule instance, Context context) {
        return (OnboardFolioDataBase) Preconditions.checkNotNullFromProvides(instance.provideOnboardFolioDataBase(context));
    }
}

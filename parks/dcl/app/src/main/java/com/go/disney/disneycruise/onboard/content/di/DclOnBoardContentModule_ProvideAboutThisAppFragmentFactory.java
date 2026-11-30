package com.go.disney.disneycruise.onboard.content.di;

import android.content.Intent;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardContentModule_ProvideAboutThisAppFragmentFactory implements Factory<Intent> {
    private final DclOnBoardContentModule module;

    private DclOnBoardContentModule_ProvideAboutThisAppFragmentFactory(DclOnBoardContentModule module) {
        this.module = module;
    }

    @Override // javax.inject.Provider
    public Intent get() {
        return provideAboutThisAppFragment(this.module);
    }

    public static DclOnBoardContentModule_ProvideAboutThisAppFragmentFactory create(DclOnBoardContentModule module) {
        return new DclOnBoardContentModule_ProvideAboutThisAppFragmentFactory(module);
    }

    public static Intent provideAboutThisAppFragment(DclOnBoardContentModule instance) {
        return (Intent) Preconditions.checkNotNullFromProvides(instance.provideAboutThisAppFragment());
    }
}

package com.go.disney.disneycruise.onboard.content.di;

import android.content.Intent;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardContentModule_ProvideAboutThisAppFragmentFactory implements Factory<Intent> {
    private final DclOnBoardContentModule module;

    private DclOnBoardContentModule_ProvideAboutThisAppFragmentFactory(DclOnBoardContentModule module) {
        this.module = module;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Intent m1229get() {
        return provideAboutThisAppFragment(this.module);
    }

    public static DclOnBoardContentModule_ProvideAboutThisAppFragmentFactory create(DclOnBoardContentModule module) {
        return new DclOnBoardContentModule_ProvideAboutThisAppFragmentFactory(module);
    }

    public static Intent provideAboutThisAppFragment(DclOnBoardContentModule instance) {
        return (Intent) Preconditions.checkNotNullFromProvides(instance.provideAboutThisAppFragment());
    }
}

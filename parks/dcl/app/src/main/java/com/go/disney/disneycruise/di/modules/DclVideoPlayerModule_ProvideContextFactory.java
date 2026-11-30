package com.go.disney.disneycruise.di.modules;

import android.content.Context;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class DclVideoPlayerModule_ProvideContextFactory implements Factory<Context> {
    private final DclVideoPlayerModule module;

    private DclVideoPlayerModule_ProvideContextFactory(DclVideoPlayerModule dclVideoPlayerModule) {
        this.module = dclVideoPlayerModule;
    }

    @Override // javax.inject.Provider
    public Context get() {
        return provideContext(this.module);
    }

    public static DclVideoPlayerModule_ProvideContextFactory create(DclVideoPlayerModule dclVideoPlayerModule) {
        return new DclVideoPlayerModule_ProvideContextFactory(dclVideoPlayerModule);
    }

    public static Context provideContext(DclVideoPlayerModule dclVideoPlayerModule) {
        return (Context) Preconditions.checkNotNullFromProvides(dclVideoPlayerModule.getContext());
    }
}

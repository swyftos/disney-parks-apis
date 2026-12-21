package com.go.disney.disneycruise.di.modules;

import android.content.Context;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclVideoPlayerModule_ProvideContextFactory implements Factory<Context> {
    private final DclVideoPlayerModule module;

    private DclVideoPlayerModule_ProvideContextFactory(DclVideoPlayerModule dclVideoPlayerModule) {
        this.module = dclVideoPlayerModule;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public Context m1116get() {
        return provideContext(this.module);
    }

    public static DclVideoPlayerModule_ProvideContextFactory create(DclVideoPlayerModule dclVideoPlayerModule) {
        return new DclVideoPlayerModule_ProvideContextFactory(dclVideoPlayerModule);
    }

    public static Context provideContext(DclVideoPlayerModule dclVideoPlayerModule) {
        return (Context) Preconditions.checkNotNullFromProvides(dclVideoPlayerModule.getContext());
    }
}

package com.disney.id.android.dagger;

import android.content.Context;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class OneIDModule_ProvideContextFactory implements Factory<Context> {
    private final OneIDModule module;

    public OneIDModule_ProvideContextFactory(OneIDModule oneIDModule) {
        this.module = oneIDModule;
    }

    @Override // javax.inject.Provider
    public Context get() {
        return provideContext(this.module);
    }

    public static OneIDModule_ProvideContextFactory create(OneIDModule oneIDModule) {
        return new OneIDModule_ProvideContextFactory(oneIDModule);
    }

    public static Context provideContext(OneIDModule oneIDModule) {
        return (Context) Preconditions.checkNotNullFromProvides(oneIDModule.provideContext());
    }
}

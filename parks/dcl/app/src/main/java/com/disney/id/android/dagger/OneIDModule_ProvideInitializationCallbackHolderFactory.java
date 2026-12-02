package com.disney.id.android.dagger;

import com.disney.id.android.InitializationCallbackHolder;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class OneIDModule_ProvideInitializationCallbackHolderFactory implements Factory<InitializationCallbackHolder> {
    private final OneIDModule module;

    public OneIDModule_ProvideInitializationCallbackHolderFactory(OneIDModule oneIDModule) {
        this.module = oneIDModule;
    }

    @Override // javax.inject.Provider
    public InitializationCallbackHolder get() {
        return provideInitializationCallbackHolder(this.module);
    }

    public static OneIDModule_ProvideInitializationCallbackHolderFactory create(OneIDModule oneIDModule) {
        return new OneIDModule_ProvideInitializationCallbackHolderFactory(oneIDModule);
    }

    public static InitializationCallbackHolder provideInitializationCallbackHolder(OneIDModule oneIDModule) {
        return (InitializationCallbackHolder) Preconditions.checkNotNullFromProvides(oneIDModule.provideInitializationCallbackHolder());
    }
}

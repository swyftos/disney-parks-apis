package com.disney.wdpro.commons.di;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class CommonsModule_ProvideDefaultCoroutineDispatcherFactory implements Factory<CoroutineDispatcher> {
    @Override // javax.inject.Provider
    public CoroutineDispatcher get() {
        return provideDefaultCoroutineDispatcher();
    }

    public static CommonsModule_ProvideDefaultCoroutineDispatcherFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CoroutineDispatcher provideDefaultCoroutineDispatcher() {
        return (CoroutineDispatcher) Preconditions.checkNotNullFromProvides(CommonsModule.provideDefaultCoroutineDispatcher());
    }

    private static final class InstanceHolder {
        private static final CommonsModule_ProvideDefaultCoroutineDispatcherFactory INSTANCE = new CommonsModule_ProvideDefaultCoroutineDispatcherFactory();

        private InstanceHolder() {
        }
    }
}

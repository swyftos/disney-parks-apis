package com.disney.cruise.disneycruise.di;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class DispatchersModule_Companion_ProvideIoDispatcherFactory implements Factory<CoroutineDispatcher> {
    @Override // javax.inject.Provider
    public CoroutineDispatcher get() {
        return provideIoDispatcher();
    }

    public static DispatchersModule_Companion_ProvideIoDispatcherFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CoroutineDispatcher provideIoDispatcher() {
        return (CoroutineDispatcher) Preconditions.checkNotNullFromProvides(DispatchersModule.INSTANCE.provideIoDispatcher());
    }

    private static final class InstanceHolder {
        static final DispatchersModule_Companion_ProvideIoDispatcherFactory INSTANCE = new DispatchersModule_Companion_ProvideIoDispatcherFactory();

        private InstanceHolder() {
        }
    }
}

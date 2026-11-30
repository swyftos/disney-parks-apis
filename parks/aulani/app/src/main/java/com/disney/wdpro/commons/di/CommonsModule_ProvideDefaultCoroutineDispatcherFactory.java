package com.disney.wdpro.commons.di;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class CommonsModule_ProvideDefaultCoroutineDispatcherFactory implements Factory<CoroutineDispatcher> {
    private static final CommonsModule_ProvideDefaultCoroutineDispatcherFactory INSTANCE = new CommonsModule_ProvideDefaultCoroutineDispatcherFactory();

    public CoroutineDispatcher get() {
        return provideInstance();
    }

    public static CoroutineDispatcher provideInstance() {
        return proxyProvideDefaultCoroutineDispatcher();
    }

    public static CommonsModule_ProvideDefaultCoroutineDispatcherFactory create() {
        return INSTANCE;
    }

    public static CoroutineDispatcher proxyProvideDefaultCoroutineDispatcher() {
        return (CoroutineDispatcher) Preconditions.checkNotNull(CommonsModule.provideDefaultCoroutineDispatcher(), "Cannot return null from a non-@Nullable @Provides method");
    }
}

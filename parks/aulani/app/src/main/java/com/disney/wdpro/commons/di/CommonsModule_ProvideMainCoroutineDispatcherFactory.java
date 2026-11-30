package com.disney.wdpro.commons.di;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class CommonsModule_ProvideMainCoroutineDispatcherFactory implements Factory<CoroutineDispatcher> {
    private static final CommonsModule_ProvideMainCoroutineDispatcherFactory INSTANCE = new CommonsModule_ProvideMainCoroutineDispatcherFactory();

    public CoroutineDispatcher get() {
        return provideInstance();
    }

    public static CoroutineDispatcher provideInstance() {
        return proxyProvideMainCoroutineDispatcher();
    }

    public static CommonsModule_ProvideMainCoroutineDispatcherFactory create() {
        return INSTANCE;
    }

    public static CoroutineDispatcher proxyProvideMainCoroutineDispatcher() {
        return (CoroutineDispatcher) Preconditions.checkNotNull(CommonsModule.provideMainCoroutineDispatcher(), "Cannot return null from a non-@Nullable @Provides method");
    }
}

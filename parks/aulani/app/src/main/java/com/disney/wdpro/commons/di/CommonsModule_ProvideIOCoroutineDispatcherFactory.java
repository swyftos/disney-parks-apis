package com.disney.wdpro.commons.di;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class CommonsModule_ProvideIOCoroutineDispatcherFactory implements Factory<CoroutineDispatcher> {
    private static final CommonsModule_ProvideIOCoroutineDispatcherFactory INSTANCE = new CommonsModule_ProvideIOCoroutineDispatcherFactory();

    public CoroutineDispatcher get() {
        return provideInstance();
    }

    public static CoroutineDispatcher provideInstance() {
        return proxyProvideIOCoroutineDispatcher();
    }

    public static CommonsModule_ProvideIOCoroutineDispatcherFactory create() {
        return INSTANCE;
    }

    public static CoroutineDispatcher proxyProvideIOCoroutineDispatcher() {
        return (CoroutineDispatcher) Preconditions.checkNotNull(CommonsModule.provideIOCoroutineDispatcher(), "Cannot return null from a non-@Nullable @Provides method");
    }
}

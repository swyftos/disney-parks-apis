package com.disney.wdpro.commons.di;

import com.disney.wdpro.commons.managers.ILocaleManager;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class CommonsModule_ProvideLocaleManagerFactory implements Factory<ILocaleManager> {
    private static final CommonsModule_ProvideLocaleManagerFactory INSTANCE = new CommonsModule_ProvideLocaleManagerFactory();

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ILocaleManager m435get() {
        return provideInstance();
    }

    public static ILocaleManager provideInstance() {
        return proxyProvideLocaleManager();
    }

    public static CommonsModule_ProvideLocaleManagerFactory create() {
        return INSTANCE;
    }

    public static ILocaleManager proxyProvideLocaleManager() {
        return (ILocaleManager) Preconditions.checkNotNull(CommonsModule.provideLocaleManager(), "Cannot return null from a non-@Nullable @Provides method");
    }
}

package com.disney.wdpro.support;

import android.content.Context;
import com.disney.wdpro.commons.deeplink.DeepLinkNavigationProvider;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class FtueModule_ProvideFtueDeepLinksFactory implements Factory<DeepLinkNavigationProvider> {
    private final Provider<Context> contextProvider;
    private final FtueModule module;

    public FtueModule_ProvideFtueDeepLinksFactory(FtueModule module, Provider<Context> contextProvider) {
        this.module = module;
        this.contextProvider = contextProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DeepLinkNavigationProvider m4get() {
        return provideInstance(this.module, this.contextProvider);
    }

    public static DeepLinkNavigationProvider provideInstance(FtueModule module, Provider<Context> contextProvider) {
        return proxyProvideFtueDeepLinks(module, (Context) contextProvider.get());
    }

    public static FtueModule_ProvideFtueDeepLinksFactory create(FtueModule module, Provider<Context> contextProvider) {
        return new FtueModule_ProvideFtueDeepLinksFactory(module, contextProvider);
    }

    public static DeepLinkNavigationProvider proxyProvideFtueDeepLinks(FtueModule instance, Context context) {
        return (DeepLinkNavigationProvider) Preconditions.checkNotNull(instance.provideFtueDeepLinks(context), "Cannot return null from a non-@Nullable @Provides method");
    }
}

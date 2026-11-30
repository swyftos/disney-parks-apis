package com.disney.wdpro.support;

import android.content.Context;
import com.disney.wdpro.commons.deeplink.DeepLinkNavigationProvider;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public final class SupportModule_ProvideFtueDeepLinksFactory implements Factory<DeepLinkNavigationProvider> {
    private final Provider<Context> contextProvider;
    private final SupportModule module;

    public SupportModule_ProvideFtueDeepLinksFactory(SupportModule module, Provider<Context> contextProvider) {
        this.module = module;
        this.contextProvider = contextProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DeepLinkNavigationProvider m17get() {
        return provideInstance(this.module, this.contextProvider);
    }

    public static DeepLinkNavigationProvider provideInstance(SupportModule module, Provider<Context> contextProvider) {
        return proxyProvideFtueDeepLinks(module, (Context) contextProvider.get());
    }

    public static SupportModule_ProvideFtueDeepLinksFactory create(SupportModule module, Provider<Context> contextProvider) {
        return new SupportModule_ProvideFtueDeepLinksFactory(module, contextProvider);
    }

    public static DeepLinkNavigationProvider proxyProvideFtueDeepLinks(SupportModule instance, Context context) {
        return (DeepLinkNavigationProvider) Preconditions.checkNotNull(instance.provideFtueDeepLinks(context), "Cannot return null from a non-@Nullable @Provides method");
    }
}

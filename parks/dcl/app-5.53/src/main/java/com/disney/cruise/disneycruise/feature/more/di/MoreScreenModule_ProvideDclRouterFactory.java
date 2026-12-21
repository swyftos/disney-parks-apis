package com.disney.cruise.disneycruise.feature.more.di;

import android.content.Context;
import com.go.disney.disneycruise.analytics.NewRelicDeepLinkHandler;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.navigation.DclRouter;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class MoreScreenModule_ProvideDclRouterFactory implements Factory<DclRouter> {
    private final Provider<Context> contextProvider;
    private final Provider<GuestData> guestDataProvider;
    private final MoreScreenModule module;
    private final Provider<NewRelicDeepLinkHandler> newRelicDeepLinkHandlerProvider;
    private final Provider<RemoteConfig> remoteConfigProvider;

    private MoreScreenModule_ProvideDclRouterFactory(MoreScreenModule module, Provider<Context> contextProvider, Provider<GuestData> guestDataProvider, Provider<NewRelicDeepLinkHandler> newRelicDeepLinkHandlerProvider, Provider<RemoteConfig> remoteConfigProvider) {
        this.module = module;
        this.contextProvider = contextProvider;
        this.guestDataProvider = guestDataProvider;
        this.newRelicDeepLinkHandlerProvider = newRelicDeepLinkHandlerProvider;
        this.remoteConfigProvider = remoteConfigProvider;
    }

    @Override // javax.inject.Provider
    public DclRouter get() {
        return provideDclRouter(this.module, this.contextProvider.get(), this.guestDataProvider.get(), this.newRelicDeepLinkHandlerProvider.get(), this.remoteConfigProvider.get());
    }

    public static MoreScreenModule_ProvideDclRouterFactory create(MoreScreenModule module, Provider<Context> contextProvider, Provider<GuestData> guestDataProvider, Provider<NewRelicDeepLinkHandler> newRelicDeepLinkHandlerProvider, Provider<RemoteConfig> remoteConfigProvider) {
        return new MoreScreenModule_ProvideDclRouterFactory(module, contextProvider, guestDataProvider, newRelicDeepLinkHandlerProvider, remoteConfigProvider);
    }

    public static DclRouter provideDclRouter(MoreScreenModule instance, Context context, GuestData guestData, NewRelicDeepLinkHandler newRelicDeepLinkHandler, RemoteConfig remoteConfig) {
        return (DclRouter) Preconditions.checkNotNullFromProvides(instance.provideDclRouter(context, guestData, newRelicDeepLinkHandler, remoteConfig));
    }
}

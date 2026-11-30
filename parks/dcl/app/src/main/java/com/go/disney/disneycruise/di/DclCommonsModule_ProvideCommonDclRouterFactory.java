package com.go.disney.disneycruise.di;

import com.go.disney.disneycruise.analytics.NewRelicDeepLinkHandler;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.navigation.CommonDclRouter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclCommonsModule_ProvideCommonDclRouterFactory implements Factory<CommonDclRouter> {
    private final Provider<GuestData> guestDataProvider;
    private final DclCommonsModule module;
    private final Provider<NewRelicDeepLinkHandler> newRelicDeepLinkHandlerProvider;

    private DclCommonsModule_ProvideCommonDclRouterFactory(DclCommonsModule dclCommonsModule, Provider<GuestData> provider, Provider<NewRelicDeepLinkHandler> provider2) {
        this.module = dclCommonsModule;
        this.guestDataProvider = provider;
        this.newRelicDeepLinkHandlerProvider = provider2;
    }

    @Override // javax.inject.Provider
    public CommonDclRouter get() {
        return provideCommonDclRouter(this.module, this.guestDataProvider.get(), this.newRelicDeepLinkHandlerProvider.get());
    }

    public static DclCommonsModule_ProvideCommonDclRouterFactory create(DclCommonsModule dclCommonsModule, Provider<GuestData> provider, Provider<NewRelicDeepLinkHandler> provider2) {
        return new DclCommonsModule_ProvideCommonDclRouterFactory(dclCommonsModule, provider, provider2);
    }

    public static CommonDclRouter provideCommonDclRouter(DclCommonsModule dclCommonsModule, GuestData guestData, NewRelicDeepLinkHandler newRelicDeepLinkHandler) {
        return (CommonDclRouter) Preconditions.checkNotNullFromProvides(dclCommonsModule.provideCommonDclRouter(guestData, newRelicDeepLinkHandler));
    }
}

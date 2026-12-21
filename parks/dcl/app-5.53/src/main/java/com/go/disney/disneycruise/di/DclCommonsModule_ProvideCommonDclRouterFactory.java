package com.go.disney.disneycruise.di;

import com.go.disney.disneycruise.analytics.NewRelicDeepLinkHandler;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.navigation.CommonDclRouter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclCommonsModule_ProvideCommonDclRouterFactory implements Factory<CommonDclRouter> {
    private final Provider<GuestData> guestDataProvider;
    private final DclCommonsModule module;
    private final Provider<NewRelicDeepLinkHandler> newRelicDeepLinkHandlerProvider;

    private DclCommonsModule_ProvideCommonDclRouterFactory(DclCommonsModule dclCommonsModule, Provider<GuestData> provider, Provider<NewRelicDeepLinkHandler> provider2) {
        this.module = dclCommonsModule;
        this.guestDataProvider = provider;
        this.newRelicDeepLinkHandlerProvider = provider2;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CommonDclRouter m1062get() {
        return provideCommonDclRouter(this.module, (GuestData) this.guestDataProvider.get(), (NewRelicDeepLinkHandler) this.newRelicDeepLinkHandlerProvider.get());
    }

    public static DclCommonsModule_ProvideCommonDclRouterFactory create(DclCommonsModule dclCommonsModule, Provider<GuestData> provider, Provider<NewRelicDeepLinkHandler> provider2) {
        return new DclCommonsModule_ProvideCommonDclRouterFactory(dclCommonsModule, provider, provider2);
    }

    public static CommonDclRouter provideCommonDclRouter(DclCommonsModule dclCommonsModule, GuestData guestData, NewRelicDeepLinkHandler newRelicDeepLinkHandler) {
        return (CommonDclRouter) Preconditions.checkNotNullFromProvides(dclCommonsModule.provideCommonDclRouter(guestData, newRelicDeepLinkHandler));
    }
}

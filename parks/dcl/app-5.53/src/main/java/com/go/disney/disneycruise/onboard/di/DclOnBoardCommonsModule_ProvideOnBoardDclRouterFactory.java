package com.go.disney.disneycruise.onboard.di;

import com.go.disney.disneycruise.analytics.NewRelicDeepLinkHandler;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.navigation.OnBoardDclRouter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclOnBoardCommonsModule_ProvideOnBoardDclRouterFactory implements Factory<OnBoardDclRouter> {
    private final Provider<GuestData> guestDataProvider;
    private final DclOnBoardCommonsModule module;
    private final Provider<NewRelicDeepLinkHandler> newRelicDeepLinkHandlerProvider;

    private DclOnBoardCommonsModule_ProvideOnBoardDclRouterFactory(DclOnBoardCommonsModule module, Provider<GuestData> guestDataProvider, Provider<NewRelicDeepLinkHandler> newRelicDeepLinkHandlerProvider) {
        this.module = module;
        this.guestDataProvider = guestDataProvider;
        this.newRelicDeepLinkHandlerProvider = newRelicDeepLinkHandlerProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OnBoardDclRouter m1397get() {
        return provideOnBoardDclRouter(this.module, (GuestData) this.guestDataProvider.get(), (NewRelicDeepLinkHandler) this.newRelicDeepLinkHandlerProvider.get());
    }

    public static DclOnBoardCommonsModule_ProvideOnBoardDclRouterFactory create(DclOnBoardCommonsModule module, Provider<GuestData> guestDataProvider, Provider<NewRelicDeepLinkHandler> newRelicDeepLinkHandlerProvider) {
        return new DclOnBoardCommonsModule_ProvideOnBoardDclRouterFactory(module, guestDataProvider, newRelicDeepLinkHandlerProvider);
    }

    public static OnBoardDclRouter provideOnBoardDclRouter(DclOnBoardCommonsModule instance, GuestData guestData, NewRelicDeepLinkHandler newRelicDeepLinkHandler) {
        return (OnBoardDclRouter) Preconditions.checkNotNullFromProvides(instance.provideOnBoardDclRouter(guestData, newRelicDeepLinkHandler));
    }
}

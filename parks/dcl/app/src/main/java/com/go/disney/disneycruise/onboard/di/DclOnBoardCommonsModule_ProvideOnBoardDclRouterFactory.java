package com.go.disney.disneycruise.onboard.di;

import com.go.disney.disneycruise.analytics.NewRelicDeepLinkHandler;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.navigation.OnBoardDclRouter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DclOnBoardCommonsModule_ProvideOnBoardDclRouterFactory implements Factory<OnBoardDclRouter> {
    private final Provider<GuestData> guestDataProvider;
    private final DclOnBoardCommonsModule module;
    private final Provider<NewRelicDeepLinkHandler> newRelicDeepLinkHandlerProvider;

    private DclOnBoardCommonsModule_ProvideOnBoardDclRouterFactory(DclOnBoardCommonsModule module, Provider<GuestData> guestDataProvider, Provider<NewRelicDeepLinkHandler> newRelicDeepLinkHandlerProvider) {
        this.module = module;
        this.guestDataProvider = guestDataProvider;
        this.newRelicDeepLinkHandlerProvider = newRelicDeepLinkHandlerProvider;
    }

    @Override // javax.inject.Provider
    public OnBoardDclRouter get() {
        return provideOnBoardDclRouter(this.module, this.guestDataProvider.get(), this.newRelicDeepLinkHandlerProvider.get());
    }

    public static DclOnBoardCommonsModule_ProvideOnBoardDclRouterFactory create(DclOnBoardCommonsModule module, Provider<GuestData> guestDataProvider, Provider<NewRelicDeepLinkHandler> newRelicDeepLinkHandlerProvider) {
        return new DclOnBoardCommonsModule_ProvideOnBoardDclRouterFactory(module, guestDataProvider, newRelicDeepLinkHandlerProvider);
    }

    public static OnBoardDclRouter provideOnBoardDclRouter(DclOnBoardCommonsModule instance, GuestData guestData, NewRelicDeepLinkHandler newRelicDeepLinkHandler) {
        return (OnBoardDclRouter) Preconditions.checkNotNullFromProvides(instance.provideOnBoardDclRouter(guestData, newRelicDeepLinkHandler));
    }
}

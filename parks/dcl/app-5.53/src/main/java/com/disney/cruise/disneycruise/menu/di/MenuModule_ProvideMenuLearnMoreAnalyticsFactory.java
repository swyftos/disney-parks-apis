package com.disney.cruise.disneycruise.menu.di;

import com.disney.cruise.disneycruise.analytics.MenuLearnMoreAnalytics;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class MenuModule_ProvideMenuLearnMoreAnalyticsFactory implements Factory<MenuLearnMoreAnalytics> {
    private final Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider;
    private final MenuModule module;

    private MenuModule_ProvideMenuLearnMoreAnalyticsFactory(MenuModule module, Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider) {
        this.module = module;
        this.dclOnBoardAnalyticsHelperProvider = dclOnBoardAnalyticsHelperProvider;
    }

    @Override // javax.inject.Provider
    public MenuLearnMoreAnalytics get() {
        return provideMenuLearnMoreAnalytics(this.module, this.dclOnBoardAnalyticsHelperProvider.get());
    }

    public static MenuModule_ProvideMenuLearnMoreAnalyticsFactory create(MenuModule module, Provider<DclOnBoardAnalyticsHelper> dclOnBoardAnalyticsHelperProvider) {
        return new MenuModule_ProvideMenuLearnMoreAnalyticsFactory(module, dclOnBoardAnalyticsHelperProvider);
    }

    public static MenuLearnMoreAnalytics provideMenuLearnMoreAnalytics(MenuModule instance, DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        return (MenuLearnMoreAnalytics) Preconditions.checkNotNullFromProvides(instance.provideMenuLearnMoreAnalytics(dclOnBoardAnalyticsHelper));
    }
}

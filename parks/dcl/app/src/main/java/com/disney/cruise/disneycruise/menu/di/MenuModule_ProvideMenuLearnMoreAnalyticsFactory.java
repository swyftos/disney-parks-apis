package com.disney.cruise.disneycruise.menu.di;

import com.disney.cruise.disneycruise.analytics.MenuLearnMoreAnalytics;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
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

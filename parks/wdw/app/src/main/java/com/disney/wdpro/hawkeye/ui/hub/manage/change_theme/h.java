package com.disney.wdpro.hawkeye.ui.hub.manage.change_theme;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.views.HawkeyeColorThemesListView;
import com.disney.wdpro.ma.support.banner.MABannerFactory;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements im0.b<HawkeyeChangeThemeModalFragment> {
    private final jm0.j<MABannerFactory> bannerFactoryProvider;
    private final jm0.j<o> crashHelperProvider;
    private final jm0.j<MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx>> dimensionTransformerProvider;
    private final jm0.j<n> parkAppConfigurationProvider;
    private final jm0.j<com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.views.e> themeSelectionHandlerProvider;
    private final jm0.j<HawkeyeColorThemesListView.ThemesGridViewDisplayConfiguration> themesDisplayConfigurationProvider;
    private final jm0.j<MAViewModelFactory<i>> viewModelFactoryProvider;

    public static void a(HawkeyeChangeThemeModalFragment hawkeyeChangeThemeModalFragment, MABannerFactory mABannerFactory) {
        hawkeyeChangeThemeModalFragment.bannerFactory = mABannerFactory;
    }

    public static void b(HawkeyeChangeThemeModalFragment hawkeyeChangeThemeModalFragment, o oVar) {
        hawkeyeChangeThemeModalFragment.crashHelper = oVar;
    }

    public static void c(HawkeyeChangeThemeModalFragment hawkeyeChangeThemeModalFragment, MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer) {
        hawkeyeChangeThemeModalFragment.dimensionTransformer = mADimensionSpecTransformer;
    }

    public static void d(HawkeyeChangeThemeModalFragment hawkeyeChangeThemeModalFragment, n nVar) {
        hawkeyeChangeThemeModalFragment.parkAppConfiguration = nVar;
    }

    public static void e(HawkeyeChangeThemeModalFragment hawkeyeChangeThemeModalFragment, com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.views.e eVar) {
        hawkeyeChangeThemeModalFragment.themeSelectionHandler = eVar;
    }

    public static void f(HawkeyeChangeThemeModalFragment hawkeyeChangeThemeModalFragment, HawkeyeColorThemesListView.ThemesGridViewDisplayConfiguration themesGridViewDisplayConfiguration) {
        hawkeyeChangeThemeModalFragment.themesDisplayConfiguration = themesGridViewDisplayConfiguration;
    }

    public static void g(HawkeyeChangeThemeModalFragment hawkeyeChangeThemeModalFragment, MAViewModelFactory<i> mAViewModelFactory) {
        hawkeyeChangeThemeModalFragment.viewModelFactory = mAViewModelFactory;
    }
}

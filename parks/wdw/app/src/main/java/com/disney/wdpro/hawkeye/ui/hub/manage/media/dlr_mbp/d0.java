package com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp;

import com.disney.wdpro.ma.support.banner.MABannerFactory;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.ma_loader.MALoaderLayout;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;

/* JADX INFO: loaded from: classes3.dex */
public final class d0 implements im0.b<HawkeyeMagicBandPlusFragmentCompose> {
    private final jm0.j<MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.b>> activateBandRowViewModelFactoryProvider;
    private final jm0.j<MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.f>> assignAdmissionRowViewModelFactoryProvider;
    private final jm0.j<MABannerFactory> bannerFactoryProvider;
    private final jm0.j<MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.m>> bluetoothRowViewModelFactoryProvider;
    private final jm0.j<MAViewModelFactory<o0>> carouselViewModelFactoryProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<MAViewModelFactory<d>> detailsViewModelFactoryProvider;
    private final jm0.j<MAHeaderHelper> headerHelperProvider;
    private final jm0.j<MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.p>> lightUpThemeRowViewModelFactoryProvider;
    private final jm0.j<MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.t>> linkedBandRowViewModelFactoryProvider;
    private final jm0.j<MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.w>> linkedStatusRowViewModelFactoryProvider;
    private final jm0.j<bv.a<MALoaderLayout.Config>> loaderConfigurationProvider;
    private final jm0.j<dv.e.a> permissionsInvokerInputProvider;
    private final jm0.j<MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.e0>> reportLostRowViewModelFactoryProvider;
    private final jm0.j<MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.z>> settingsRowViewModelFactoryProvider;
    private final jm0.j<MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.c0>> updateRowViewModelFactoryProvider;

    public static void a(HawkeyeMagicBandPlusFragmentCompose hawkeyeMagicBandPlusFragmentCompose, MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.b> mAViewModelFactory) {
        hawkeyeMagicBandPlusFragmentCompose.activateBandRowViewModelFactory = mAViewModelFactory;
    }

    public static void b(HawkeyeMagicBandPlusFragmentCompose hawkeyeMagicBandPlusFragmentCompose, MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.f> mAViewModelFactory) {
        hawkeyeMagicBandPlusFragmentCompose.assignAdmissionRowViewModelFactory = mAViewModelFactory;
    }

    public static void c(HawkeyeMagicBandPlusFragmentCompose hawkeyeMagicBandPlusFragmentCompose, MABannerFactory mABannerFactory) {
        hawkeyeMagicBandPlusFragmentCompose.bannerFactory = mABannerFactory;
    }

    public static void d(HawkeyeMagicBandPlusFragmentCompose hawkeyeMagicBandPlusFragmentCompose, MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.m> mAViewModelFactory) {
        hawkeyeMagicBandPlusFragmentCompose.bluetoothRowViewModelFactory = mAViewModelFactory;
    }

    public static void e(HawkeyeMagicBandPlusFragmentCompose hawkeyeMagicBandPlusFragmentCompose, MAViewModelFactory<o0> mAViewModelFactory) {
        hawkeyeMagicBandPlusFragmentCompose.carouselViewModelFactory = mAViewModelFactory;
    }

    public static void f(HawkeyeMagicBandPlusFragmentCompose hawkeyeMagicBandPlusFragmentCompose, com.disney.wdpro.analytics.o oVar) {
        hawkeyeMagicBandPlusFragmentCompose.crashHelper = oVar;
    }

    public static void g(HawkeyeMagicBandPlusFragmentCompose hawkeyeMagicBandPlusFragmentCompose, MAViewModelFactory<d> mAViewModelFactory) {
        hawkeyeMagicBandPlusFragmentCompose.detailsViewModelFactory = mAViewModelFactory;
    }

    public static void h(HawkeyeMagicBandPlusFragmentCompose hawkeyeMagicBandPlusFragmentCompose, MAHeaderHelper mAHeaderHelper) {
        hawkeyeMagicBandPlusFragmentCompose.headerHelper = mAHeaderHelper;
    }

    public static void i(HawkeyeMagicBandPlusFragmentCompose hawkeyeMagicBandPlusFragmentCompose, MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.p> mAViewModelFactory) {
        hawkeyeMagicBandPlusFragmentCompose.lightUpThemeRowViewModelFactory = mAViewModelFactory;
    }

    public static void j(HawkeyeMagicBandPlusFragmentCompose hawkeyeMagicBandPlusFragmentCompose, MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.t> mAViewModelFactory) {
        hawkeyeMagicBandPlusFragmentCompose.linkedBandRowViewModelFactory = mAViewModelFactory;
    }

    public static void k(HawkeyeMagicBandPlusFragmentCompose hawkeyeMagicBandPlusFragmentCompose, MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.w> mAViewModelFactory) {
        hawkeyeMagicBandPlusFragmentCompose.linkedStatusRowViewModelFactory = mAViewModelFactory;
    }

    public static void l(HawkeyeMagicBandPlusFragmentCompose hawkeyeMagicBandPlusFragmentCompose, bv.a<MALoaderLayout.Config> aVar) {
        hawkeyeMagicBandPlusFragmentCompose.loaderConfigurationProvider = aVar;
    }

    public static void m(HawkeyeMagicBandPlusFragmentCompose hawkeyeMagicBandPlusFragmentCompose, dv.e.a aVar) {
        hawkeyeMagicBandPlusFragmentCompose.permissionsInvokerInput = aVar;
    }

    public static void n(HawkeyeMagicBandPlusFragmentCompose hawkeyeMagicBandPlusFragmentCompose, MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.e0> mAViewModelFactory) {
        hawkeyeMagicBandPlusFragmentCompose.reportLostRowViewModelFactory = mAViewModelFactory;
    }

    public static void o(HawkeyeMagicBandPlusFragmentCompose hawkeyeMagicBandPlusFragmentCompose, MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.z> mAViewModelFactory) {
        hawkeyeMagicBandPlusFragmentCompose.settingsRowViewModelFactory = mAViewModelFactory;
    }

    public static void p(HawkeyeMagicBandPlusFragmentCompose hawkeyeMagicBandPlusFragmentCompose, MAViewModelFactory<com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.row.c0> mAViewModelFactory) {
        hawkeyeMagicBandPlusFragmentCompose.updateRowViewModelFactory = mAViewModelFactory;
    }
}

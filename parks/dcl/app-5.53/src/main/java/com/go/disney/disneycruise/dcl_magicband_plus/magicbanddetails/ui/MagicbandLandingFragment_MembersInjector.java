package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui;

import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.go.disney.disneycruise.common.DclViewModelFactory;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.analytics.ManagementOptionsAnalytics;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.common.HawkeyeScaledPageTransformerFactory;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.adapter.HawkeyeMagicBandPlusAdapter;
import com.go.disney.disneycruise.location.GpsConnectionHelper;
import com.go.disney.disneycruise.navigation.OnBoardDclRouter;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class MagicbandLandingFragment_MembersInjector implements MembersInjector<MagicbandLandingFragment> {
    public static void injectGpsConnectionHelper(MagicbandLandingFragment magicbandLandingFragment, GpsConnectionHelper gpsConnectionHelper) {
        magicbandLandingFragment.gpsConnectionHelper = gpsConnectionHelper;
    }

    public static void injectRendererFactory(MagicbandLandingFragment magicbandLandingFragment, MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        magicbandLandingFragment.rendererFactory = mAAssetTypeRendererFactory;
    }

    public static void injectPageTransformerFactory(MagicbandLandingFragment magicbandLandingFragment, HawkeyeScaledPageTransformerFactory hawkeyeScaledPageTransformerFactory) {
        magicbandLandingFragment.pageTransformerFactory = hawkeyeScaledPageTransformerFactory;
    }

    public static void injectAdapter(MagicbandLandingFragment magicbandLandingFragment, HawkeyeMagicBandPlusAdapter hawkeyeMagicBandPlusAdapter) {
        magicbandLandingFragment.adapter = hawkeyeMagicBandPlusAdapter;
    }

    public static void injectAnalytics(MagicbandLandingFragment magicbandLandingFragment, ManagementOptionsAnalytics managementOptionsAnalytics) {
        magicbandLandingFragment.analytics = managementOptionsAnalytics;
    }

    public static void injectDclRouter(MagicbandLandingFragment magicbandLandingFragment, OnBoardDclRouter onBoardDclRouter) {
        magicbandLandingFragment.dclRouter = onBoardDclRouter;
    }

    public static void injectViewModelFactory(MagicbandLandingFragment magicbandLandingFragment, DclViewModelFactory<MagicBandLandingViewModel> dclViewModelFactory) {
        magicbandLandingFragment.viewModelFactory = dclViewModelFactory;
    }
}

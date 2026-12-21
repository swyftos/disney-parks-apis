package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update;

import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactoryProvider;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.analytics.ManagementOptionsAnalytics;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class HawkeyeMagicBandPlusUpdateFragment_MembersInjector implements MembersInjector<HawkeyeMagicBandPlusUpdateFragment> {
    public static void injectViewModelFactory(HawkeyeMagicBandPlusUpdateFragment hawkeyeMagicBandPlusUpdateFragment, MAViewModelFactory<HawkeyeMagicBandPlusUpdateViewModel> mAViewModelFactory) {
        hawkeyeMagicBandPlusUpdateFragment.viewModelFactory = mAViewModelFactory;
    }

    public static void injectRendererFactory(HawkeyeMagicBandPlusUpdateFragment hawkeyeMagicBandPlusUpdateFragment, MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        hawkeyeMagicBandPlusUpdateFragment.rendererFactory = mAAssetTypeRendererFactory;
    }

    public static void injectDrawableFactory(HawkeyeMagicBandPlusUpdateFragment hawkeyeMagicBandPlusUpdateFragment, MADrawableFactoryProvider mADrawableFactoryProvider) {
        hawkeyeMagicBandPlusUpdateFragment.drawableFactory = mADrawableFactoryProvider;
    }

    public static void injectDimensionTransformer(HawkeyeMagicBandPlusUpdateFragment hawkeyeMagicBandPlusUpdateFragment, MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer) {
        hawkeyeMagicBandPlusUpdateFragment.dimensionTransformer = mADimensionSpecTransformer;
    }

    public static void injectAnalytics(HawkeyeMagicBandPlusUpdateFragment hawkeyeMagicBandPlusUpdateFragment, ManagementOptionsAnalytics managementOptionsAnalytics) {
        hawkeyeMagicBandPlusUpdateFragment.analytics = managementOptionsAnalytics;
    }
}

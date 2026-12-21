package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.management_options.settings;

import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.ma_loader.MALoaderLayout;
import com.disney.wdpro.ma.ui.views.MASwitchWithLoader;
import com.go.disney.disneycruise.common.DclViewModelFactory;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class HawkeyeSettingsModalFragment_MembersInjector implements MembersInjector<HawkeyeSettingsModalFragment> {
    public static void injectRendererFactory(HawkeyeSettingsModalFragment hawkeyeSettingsModalFragment, MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        hawkeyeSettingsModalFragment.rendererFactory = mAAssetTypeRendererFactory;
    }

    public static void injectLoaderConfig(HawkeyeSettingsModalFragment hawkeyeSettingsModalFragment, MALoaderLayout.Config config) {
        hawkeyeSettingsModalFragment.loaderConfig = config;
    }

    public static void injectSwitchColors(HawkeyeSettingsModalFragment hawkeyeSettingsModalFragment, MASwitchWithLoader.MASwitchColors mASwitchColors) {
        hawkeyeSettingsModalFragment.switchColors = mASwitchColors;
    }

    public static void injectHawkeyeSettingsViewModelFactory(HawkeyeSettingsModalFragment hawkeyeSettingsModalFragment, DclViewModelFactory<HawkeyeSettingsModalViewModel> dclViewModelFactory) {
        hawkeyeSettingsModalFragment.hawkeyeSettingsViewModelFactory = dclViewModelFactory;
    }
}

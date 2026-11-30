package com.disney.wdpro.hawkeye.ui.hub.manage;

import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class k implements sk0.b<HawkeyeManageScreenFragment> {
    private final tk0.j<MAViewModelFactory<a>> guestMediaTypesViewModelFactoryProvider;
    private final tk0.j<MAAssetTypeRendererFactory> rendererFactoryProvider;
    private final tk0.j<xw.b> tabConfigurationStrategyProvider;

    public static void a(HawkeyeManageScreenFragment hawkeyeManageScreenFragment, MAViewModelFactory<a> mAViewModelFactory) {
        hawkeyeManageScreenFragment.guestMediaTypesViewModelFactory = mAViewModelFactory;
    }

    public static void b(HawkeyeManageScreenFragment hawkeyeManageScreenFragment, MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        hawkeyeManageScreenFragment.rendererFactory = mAAssetTypeRendererFactory;
    }

    public static void c(HawkeyeManageScreenFragment hawkeyeManageScreenFragment, xw.b bVar) {
        hawkeyeManageScreenFragment.tabConfigurationStrategy = bVar;
    }
}

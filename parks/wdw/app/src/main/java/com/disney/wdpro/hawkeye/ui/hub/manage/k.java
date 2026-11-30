package com.disney.wdpro.hawkeye.ui.hub.manage;

import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;

/* JADX INFO: loaded from: classes3.dex */
public final class k implements im0.b<HawkeyeManageScreenFragment> {
    private final jm0.j<MAViewModelFactory<a>> guestMediaTypesViewModelFactoryProvider;
    private final jm0.j<MAAssetTypeRendererFactory> rendererFactoryProvider;
    private final jm0.j<kx.b> tabConfigurationStrategyProvider;

    public static void a(HawkeyeManageScreenFragment hawkeyeManageScreenFragment, MAViewModelFactory<a> mAViewModelFactory) {
        hawkeyeManageScreenFragment.guestMediaTypesViewModelFactory = mAViewModelFactory;
    }

    public static void b(HawkeyeManageScreenFragment hawkeyeManageScreenFragment, MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        hawkeyeManageScreenFragment.rendererFactory = mAAssetTypeRendererFactory;
    }

    public static void c(HawkeyeManageScreenFragment hawkeyeManageScreenFragment, kx.b bVar) {
        hawkeyeManageScreenFragment.tabConfigurationStrategy = bVar;
    }
}

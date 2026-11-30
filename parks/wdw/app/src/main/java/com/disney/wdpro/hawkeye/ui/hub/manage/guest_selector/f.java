package com.disney.wdpro.hawkeye.ui.hub.manage.guest_selector;

import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements im0.b<HawkeyeManageGuestSelectorFragment> {
    private final j<MAAssetTypeRendererFactory> rendererFactoryProvider;
    private final j<com.disney.wdpro.hawkeye.ui.hub.manage.guest_selector.pager.b> tabConfigurationStrategyProvider;
    private final j<MAViewModelFactory<g>> viewModelFactoryProvider;

    public static void a(HawkeyeManageGuestSelectorFragment hawkeyeManageGuestSelectorFragment, MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        hawkeyeManageGuestSelectorFragment.rendererFactory = mAAssetTypeRendererFactory;
    }

    public static void b(HawkeyeManageGuestSelectorFragment hawkeyeManageGuestSelectorFragment, com.disney.wdpro.hawkeye.ui.hub.manage.guest_selector.pager.b bVar) {
        hawkeyeManageGuestSelectorFragment.tabConfigurationStrategy = bVar;
    }

    public static void c(HawkeyeManageGuestSelectorFragment hawkeyeManageGuestSelectorFragment, MAViewModelFactory<g> mAViewModelFactory) {
        hawkeyeManageGuestSelectorFragment.viewModelFactory = mAViewModelFactory;
    }
}

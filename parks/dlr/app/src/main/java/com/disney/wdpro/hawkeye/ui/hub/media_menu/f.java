package com.disney.wdpro.hawkeye.ui.hub.media_menu;

import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class f implements sk0.b<HawkeyeMediaTypeMenuBottomSheet> {
    private final tk0.j<com.disney.wdpro.hawkeye.ui.hub.media_menu.adater.b> menuItemsAdapterProvider;
    private final tk0.j<MAViewModelFactory<i>> viewModelFactoryProvider;

    public static void a(HawkeyeMediaTypeMenuBottomSheet hawkeyeMediaTypeMenuBottomSheet, com.disney.wdpro.hawkeye.ui.hub.media_menu.adater.b bVar) {
        hawkeyeMediaTypeMenuBottomSheet.menuItemsAdapter = bVar;
    }

    public static void b(HawkeyeMediaTypeMenuBottomSheet hawkeyeMediaTypeMenuBottomSheet, MAViewModelFactory<i> mAViewModelFactory) {
        hawkeyeMediaTypeMenuBottomSheet.viewModelFactory = mAViewModelFactory;
    }
}

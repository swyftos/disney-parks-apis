package com.disney.wdpro.sag.bag.adapter;

import com.disney.wdpro.sag.common.adapter.OnAccessibilityItemFocusedEvent;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class DvicBannerDelegateAdapter_Factory implements e<DvicBannerDelegateAdapter> {
    private final j<OnAccessibilityItemFocusedEvent> accessibilityItemListenerProvider;
    private final j<DvicBannerDelegateAdapter.Listener> listenerProvider;

    private DvicBannerDelegateAdapter_Factory(j<OnAccessibilityItemFocusedEvent> jVar, j<DvicBannerDelegateAdapter.Listener> jVar2) {
        this.accessibilityItemListenerProvider = jVar;
        this.listenerProvider = jVar2;
    }

    public static DvicBannerDelegateAdapter_Factory create(j<OnAccessibilityItemFocusedEvent> jVar, j<DvicBannerDelegateAdapter.Listener> jVar2) {
        return new DvicBannerDelegateAdapter_Factory(jVar, jVar2);
    }

    public static DvicBannerDelegateAdapter newInstance(OnAccessibilityItemFocusedEvent onAccessibilityItemFocusedEvent, DvicBannerDelegateAdapter.Listener listener) {
        return new DvicBannerDelegateAdapter(onAccessibilityItemFocusedEvent, listener);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DvicBannerDelegateAdapter m112get() {
        return newInstance((OnAccessibilityItemFocusedEvent) this.accessibilityItemListenerProvider.get(), (DvicBannerDelegateAdapter.Listener) this.listenerProvider.get());
    }
}

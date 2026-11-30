package com.disney.wdpro.sag.bag.adapter;

import com.disney.wdpro.sag.common.adapter.OnAccessibilityItemFocusedEvent;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes27.dex */
public final class DisneyDiscountDelegateAdapter_Factory implements e<DisneyDiscountDelegateAdapter> {
    private final j<OnAccessibilityItemFocusedEvent> accessibilityItemListenerProvider;

    private DisneyDiscountDelegateAdapter_Factory(j<OnAccessibilityItemFocusedEvent> jVar) {
        this.accessibilityItemListenerProvider = jVar;
    }

    public static DisneyDiscountDelegateAdapter_Factory create(j<OnAccessibilityItemFocusedEvent> jVar) {
        return new DisneyDiscountDelegateAdapter_Factory(jVar);
    }

    public static DisneyDiscountDelegateAdapter newInstance(OnAccessibilityItemFocusedEvent onAccessibilityItemFocusedEvent) {
        return new DisneyDiscountDelegateAdapter(onAccessibilityItemFocusedEvent);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DisneyDiscountDelegateAdapter m11get() {
        return newInstance((OnAccessibilityItemFocusedEvent) this.accessibilityItemListenerProvider.get());
    }
}

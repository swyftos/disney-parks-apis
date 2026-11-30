package com.disney.wdpro.sag.bag.adapter;

import com.disney.wdpro.sag.common.adapter.OnAccessibilityItemFocusedEvent;
import com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class MyBagItemDelegateAdapter_Factory implements e<MyBagItemDelegateAdapter> {
    private final j<OnAccessibilityItemFocusedEvent> accessibilityItemListenerProvider;
    private final j<OnBagAdapterEvent> bagListenerProvider;
    private final j<ScanAndGoCopyProvider> copyProvider;

    private MyBagItemDelegateAdapter_Factory(j<OnBagAdapterEvent> jVar, j<OnAccessibilityItemFocusedEvent> jVar2, j<ScanAndGoCopyProvider> jVar3) {
        this.bagListenerProvider = jVar;
        this.accessibilityItemListenerProvider = jVar2;
        this.copyProvider = jVar3;
    }

    public static MyBagItemDelegateAdapter_Factory create(j<OnBagAdapterEvent> jVar, j<OnAccessibilityItemFocusedEvent> jVar2, j<ScanAndGoCopyProvider> jVar3) {
        return new MyBagItemDelegateAdapter_Factory(jVar, jVar2, jVar3);
    }

    public static MyBagItemDelegateAdapter newInstance(OnBagAdapterEvent onBagAdapterEvent, OnAccessibilityItemFocusedEvent onAccessibilityItemFocusedEvent, ScanAndGoCopyProvider scanAndGoCopyProvider) {
        return new MyBagItemDelegateAdapter(onBagAdapterEvent, onAccessibilityItemFocusedEvent, scanAndGoCopyProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MyBagItemDelegateAdapter m119get() {
        return newInstance((OnBagAdapterEvent) this.bagListenerProvider.get(), (OnAccessibilityItemFocusedEvent) this.accessibilityItemListenerProvider.get(), (ScanAndGoCopyProvider) this.copyProvider.get());
    }
}

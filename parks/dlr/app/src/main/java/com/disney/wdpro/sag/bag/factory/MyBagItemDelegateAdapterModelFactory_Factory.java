package com.disney.wdpro.sag.bag.factory;

import com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class MyBagItemDelegateAdapterModelFactory_Factory implements e<MyBagItemDelegateAdapterModelFactory> {
    private final j<ScanAndGoCopyProvider> copyProvider;

    private MyBagItemDelegateAdapterModelFactory_Factory(j<ScanAndGoCopyProvider> jVar) {
        this.copyProvider = jVar;
    }

    public static MyBagItemDelegateAdapterModelFactory_Factory create(j<ScanAndGoCopyProvider> jVar) {
        return new MyBagItemDelegateAdapterModelFactory_Factory(jVar);
    }

    public static MyBagItemDelegateAdapterModelFactory newInstance(ScanAndGoCopyProvider scanAndGoCopyProvider) {
        return new MyBagItemDelegateAdapterModelFactory(scanAndGoCopyProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MyBagItemDelegateAdapterModelFactory m137get() {
        return newInstance((ScanAndGoCopyProvider) this.copyProvider.get());
    }
}

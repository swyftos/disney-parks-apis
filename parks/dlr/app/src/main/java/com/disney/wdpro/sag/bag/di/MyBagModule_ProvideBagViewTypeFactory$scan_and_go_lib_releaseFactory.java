package com.disney.wdpro.sag.bag.di;

import com.disney.wdpro.sag.bag.factory.MyBagItemDelegateAdapterModelFactory;
import com.disney.wdpro.sag.bag.factory.MyBagViewModelFactory;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class MyBagModule_ProvideBagViewTypeFactory$scan_and_go_lib_releaseFactory implements e<MyBagViewModelFactory> {
    private final j<MyBagItemDelegateAdapterModelFactory> bagViewTypeFactoryProvider;
    private final MyBagModule module;

    private MyBagModule_ProvideBagViewTypeFactory$scan_and_go_lib_releaseFactory(MyBagModule myBagModule, j<MyBagItemDelegateAdapterModelFactory> jVar) {
        this.module = myBagModule;
        this.bagViewTypeFactoryProvider = jVar;
    }

    public static MyBagModule_ProvideBagViewTypeFactory$scan_and_go_lib_releaseFactory create(MyBagModule myBagModule, j<MyBagItemDelegateAdapterModelFactory> jVar) {
        return new MyBagModule_ProvideBagViewTypeFactory$scan_and_go_lib_releaseFactory(myBagModule, jVar);
    }

    public static MyBagViewModelFactory provideBagViewTypeFactory$scan_and_go_lib_release(MyBagModule myBagModule, MyBagItemDelegateAdapterModelFactory myBagItemDelegateAdapterModelFactory) {
        return (MyBagViewModelFactory) i.e(myBagModule.provideBagViewTypeFactory$scan_and_go_lib_release(myBagItemDelegateAdapterModelFactory));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MyBagViewModelFactory m123get() {
        return provideBagViewTypeFactory$scan_and_go_lib_release(this.module, (MyBagItemDelegateAdapterModelFactory) this.bagViewTypeFactoryProvider.get());
    }
}

package com.disney.wdpro.sag.bag.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes27.dex */
public final class MyBagModule_ProvideBagItemDelegateAdapter$scan_and_go_lib_releaseFactory implements e<c<?, ?>> {
    private final MyBagModule module;
    private final j<MyBagItemDelegateAdapter> myBagItemDelegateAdapterProvider;

    private MyBagModule_ProvideBagItemDelegateAdapter$scan_and_go_lib_releaseFactory(MyBagModule myBagModule, j<MyBagItemDelegateAdapter> jVar) {
        this.module = myBagModule;
        this.myBagItemDelegateAdapterProvider = jVar;
    }

    public static MyBagModule_ProvideBagItemDelegateAdapter$scan_and_go_lib_releaseFactory create(MyBagModule myBagModule, j<MyBagItemDelegateAdapter> jVar) {
        return new MyBagModule_ProvideBagItemDelegateAdapter$scan_and_go_lib_releaseFactory(myBagModule, jVar);
    }

    public static c<?, ?> provideBagItemDelegateAdapter$scan_and_go_lib_release(MyBagModule myBagModule, MyBagItemDelegateAdapter myBagItemDelegateAdapter) {
        return (c) i.e(myBagModule.provideBagItemDelegateAdapter$scan_and_go_lib_release(myBagItemDelegateAdapter));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m23get() {
        return provideBagItemDelegateAdapter$scan_and_go_lib_release(this.module, (MyBagItemDelegateAdapter) this.myBagItemDelegateAdapterProvider.get());
    }
}

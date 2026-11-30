package com.disney.wdpro.sag.bag.di;

import com.disney.wdpro.sag.bag.adapter.OnBagAdapterEvent;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class MyBagModule_ProvideOnBagAdapterEvent$scan_and_go_lib_releaseFactory implements e<OnBagAdapterEvent> {
    private final MyBagModule module;

    private MyBagModule_ProvideOnBagAdapterEvent$scan_and_go_lib_releaseFactory(MyBagModule myBagModule) {
        this.module = myBagModule;
    }

    public static MyBagModule_ProvideOnBagAdapterEvent$scan_and_go_lib_releaseFactory create(MyBagModule myBagModule) {
        return new MyBagModule_ProvideOnBagAdapterEvent$scan_and_go_lib_releaseFactory(myBagModule);
    }

    public static OnBagAdapterEvent provideOnBagAdapterEvent$scan_and_go_lib_release(MyBagModule myBagModule) {
        return (OnBagAdapterEvent) i.e(myBagModule.provideOnBagAdapterEvent$scan_and_go_lib_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OnBagAdapterEvent m133get() {
        return provideOnBagAdapterEvent$scan_and_go_lib_release(this.module);
    }
}

package com.disney.wdpro.sag.bag.di;

import com.disney.wdpro.commons.adapter.c;
import jm0.e;
import jm0.i;

/* JADX INFO: loaded from: classes27.dex */
public final class MyBagModule_ProvideDisneyDiscountDelegateAdapter$scan_and_go_lib_releaseFactory implements e<c<?, ?>> {
    private final MyBagModule module;

    private MyBagModule_ProvideDisneyDiscountDelegateAdapter$scan_and_go_lib_releaseFactory(MyBagModule myBagModule) {
        this.module = myBagModule;
    }

    public static MyBagModule_ProvideDisneyDiscountDelegateAdapter$scan_and_go_lib_releaseFactory create(MyBagModule myBagModule) {
        return new MyBagModule_ProvideDisneyDiscountDelegateAdapter$scan_and_go_lib_releaseFactory(myBagModule);
    }

    public static c<?, ?> provideDisneyDiscountDelegateAdapter$scan_and_go_lib_release(MyBagModule myBagModule) {
        return (c) i.e(myBagModule.provideDisneyDiscountDelegateAdapter$scan_and_go_lib_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m27get() {
        return provideDisneyDiscountDelegateAdapter$scan_and_go_lib_release(this.module);
    }
}

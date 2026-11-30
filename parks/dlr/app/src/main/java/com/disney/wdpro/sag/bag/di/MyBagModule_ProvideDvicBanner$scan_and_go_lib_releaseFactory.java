package com.disney.wdpro.sag.bag.di;

import com.disney.wdpro.commons.adapter.c;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class MyBagModule_ProvideDvicBanner$scan_and_go_lib_releaseFactory implements e<c<?, ?>> {
    private final MyBagModule module;

    private MyBagModule_ProvideDvicBanner$scan_and_go_lib_releaseFactory(MyBagModule myBagModule) {
        this.module = myBagModule;
    }

    public static MyBagModule_ProvideDvicBanner$scan_and_go_lib_releaseFactory create(MyBagModule myBagModule) {
        return new MyBagModule_ProvideDvicBanner$scan_and_go_lib_releaseFactory(myBagModule);
    }

    public static c<?, ?> provideDvicBanner$scan_and_go_lib_release(MyBagModule myBagModule) {
        return (c) i.e(myBagModule.provideDvicBanner$scan_and_go_lib_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m127get() {
        return provideDvicBanner$scan_and_go_lib_release(this.module);
    }
}

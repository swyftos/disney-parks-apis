package com.disney.wdpro.opp.dine.data.services.di;

import com.disney.wdpro.httpclient.h;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class MobileOrderServiceModule_ProvideCustomGsonDecoderFactory implements e<h.a> {
    private final MobileOrderServiceModule module;

    private MobileOrderServiceModule_ProvideCustomGsonDecoderFactory(MobileOrderServiceModule mobileOrderServiceModule) {
        this.module = mobileOrderServiceModule;
    }

    public static MobileOrderServiceModule_ProvideCustomGsonDecoderFactory create(MobileOrderServiceModule mobileOrderServiceModule) {
        return new MobileOrderServiceModule_ProvideCustomGsonDecoderFactory(mobileOrderServiceModule);
    }

    public static h.a provideCustomGsonDecoder(MobileOrderServiceModule mobileOrderServiceModule) {
        return (h.a) i.e(mobileOrderServiceModule.provideCustomGsonDecoder());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public h.a m1008get() {
        return provideCustomGsonDecoder(this.module);
    }
}

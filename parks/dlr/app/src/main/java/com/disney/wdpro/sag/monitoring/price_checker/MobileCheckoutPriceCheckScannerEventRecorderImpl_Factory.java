package com.disney.wdpro.sag.monitoring.price_checker;

import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorder;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class MobileCheckoutPriceCheckScannerEventRecorderImpl_Factory implements e<MobileCheckoutPriceCheckScannerEventRecorderImpl> {
    private final j<f> authenticationManagerProvider;
    private final j<MobileCheckoutEventRecorder> recorderProvider;

    private MobileCheckoutPriceCheckScannerEventRecorderImpl_Factory(j<MobileCheckoutEventRecorder> jVar, j<f> jVar2) {
        this.recorderProvider = jVar;
        this.authenticationManagerProvider = jVar2;
    }

    public static MobileCheckoutPriceCheckScannerEventRecorderImpl_Factory create(j<MobileCheckoutEventRecorder> jVar, j<f> jVar2) {
        return new MobileCheckoutPriceCheckScannerEventRecorderImpl_Factory(jVar, jVar2);
    }

    public static MobileCheckoutPriceCheckScannerEventRecorderImpl newInstance(MobileCheckoutEventRecorder mobileCheckoutEventRecorder, f fVar) {
        return new MobileCheckoutPriceCheckScannerEventRecorderImpl(mobileCheckoutEventRecorder, fVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileCheckoutPriceCheckScannerEventRecorderImpl m259get() {
        return newInstance((MobileCheckoutEventRecorder) this.recorderProvider.get(), (f) this.authenticationManagerProvider.get());
    }
}

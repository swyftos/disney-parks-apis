package com.disney.wdpro.sag.monitoring.checkout;

import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorder;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class MobileCheckoutCheckoutEventRecorderImpl_Factory implements e<MobileCheckoutCheckoutEventRecorderImpl> {
    private final j<f> authenticationManagerProvider;
    private final j<MobileCheckoutEventRecorder> recorderProvider;

    private MobileCheckoutCheckoutEventRecorderImpl_Factory(j<MobileCheckoutEventRecorder> jVar, j<f> jVar2) {
        this.recorderProvider = jVar;
        this.authenticationManagerProvider = jVar2;
    }

    public static MobileCheckoutCheckoutEventRecorderImpl_Factory create(j<MobileCheckoutEventRecorder> jVar, j<f> jVar2) {
        return new MobileCheckoutCheckoutEventRecorderImpl_Factory(jVar, jVar2);
    }

    public static MobileCheckoutCheckoutEventRecorderImpl newInstance(MobileCheckoutEventRecorder mobileCheckoutEventRecorder, f fVar) {
        return new MobileCheckoutCheckoutEventRecorderImpl(mobileCheckoutEventRecorder, fVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileCheckoutCheckoutEventRecorderImpl m254get() {
        return newInstance((MobileCheckoutEventRecorder) this.recorderProvider.get(), (f) this.authenticationManagerProvider.get());
    }
}

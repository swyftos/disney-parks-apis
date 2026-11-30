package com.disney.wdpro.sag.monitoring.confirmation;

import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorder;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class MobileCheckoutConfirmationEventRecorderImpl_Factory implements e<MobileCheckoutConfirmationEventRecorderImpl> {
    private final j<f> authenticationManagerProvider;
    private final j<MobileCheckoutEventRecorder> recorderProvider;

    private MobileCheckoutConfirmationEventRecorderImpl_Factory(j<MobileCheckoutEventRecorder> jVar, j<f> jVar2) {
        this.recorderProvider = jVar;
        this.authenticationManagerProvider = jVar2;
    }

    public static MobileCheckoutConfirmationEventRecorderImpl_Factory create(j<MobileCheckoutEventRecorder> jVar, j<f> jVar2) {
        return new MobileCheckoutConfirmationEventRecorderImpl_Factory(jVar, jVar2);
    }

    public static MobileCheckoutConfirmationEventRecorderImpl newInstance(MobileCheckoutEventRecorder mobileCheckoutEventRecorder, f fVar) {
        return new MobileCheckoutConfirmationEventRecorderImpl(mobileCheckoutEventRecorder, fVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileCheckoutConfirmationEventRecorderImpl m255get() {
        return newInstance((MobileCheckoutEventRecorder) this.recorderProvider.get(), (f) this.authenticationManagerProvider.get());
    }
}

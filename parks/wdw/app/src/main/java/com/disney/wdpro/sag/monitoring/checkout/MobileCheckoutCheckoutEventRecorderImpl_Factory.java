package com.disney.wdpro.sag.monitoring.checkout;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorder;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes27.dex */
public final class MobileCheckoutCheckoutEventRecorderImpl_Factory implements e<MobileCheckoutCheckoutEventRecorderImpl> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<MobileCheckoutEventRecorder> recorderProvider;

    private MobileCheckoutCheckoutEventRecorderImpl_Factory(j<MobileCheckoutEventRecorder> jVar, j<AuthenticationManager> jVar2) {
        this.recorderProvider = jVar;
        this.authenticationManagerProvider = jVar2;
    }

    public static MobileCheckoutCheckoutEventRecorderImpl_Factory create(j<MobileCheckoutEventRecorder> jVar, j<AuthenticationManager> jVar2) {
        return new MobileCheckoutCheckoutEventRecorderImpl_Factory(jVar, jVar2);
    }

    public static MobileCheckoutCheckoutEventRecorderImpl newInstance(MobileCheckoutEventRecorder mobileCheckoutEventRecorder, AuthenticationManager authenticationManager) {
        return new MobileCheckoutCheckoutEventRecorderImpl(mobileCheckoutEventRecorder, authenticationManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileCheckoutCheckoutEventRecorderImpl m155get() {
        return newInstance((MobileCheckoutEventRecorder) this.recorderProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get());
    }
}

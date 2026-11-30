package com.disney.wdpro.sag.monitoring.manual_enter_code;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorder;
import com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes27.dex */
public final class MobileCheckoutManualEnterCodeEventRecorderImpl_Factory implements e<MobileCheckoutManualEnterCodeEventRecorderImpl> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<MobileCheckoutEventRecorder> recorderProvider;
    private final j<MobileCheckoutEventRecorderResourceWrapper> resourceWrapperProvider;

    private MobileCheckoutManualEnterCodeEventRecorderImpl_Factory(j<MobileCheckoutEventRecorder> jVar, j<AuthenticationManager> jVar2, j<MobileCheckoutEventRecorderResourceWrapper> jVar3) {
        this.recorderProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.resourceWrapperProvider = jVar3;
    }

    public static MobileCheckoutManualEnterCodeEventRecorderImpl_Factory create(j<MobileCheckoutEventRecorder> jVar, j<AuthenticationManager> jVar2, j<MobileCheckoutEventRecorderResourceWrapper> jVar3) {
        return new MobileCheckoutManualEnterCodeEventRecorderImpl_Factory(jVar, jVar2, jVar3);
    }

    public static MobileCheckoutManualEnterCodeEventRecorderImpl newInstance(MobileCheckoutEventRecorder mobileCheckoutEventRecorder, AuthenticationManager authenticationManager, MobileCheckoutEventRecorderResourceWrapper mobileCheckoutEventRecorderResourceWrapper) {
        return new MobileCheckoutManualEnterCodeEventRecorderImpl(mobileCheckoutEventRecorder, authenticationManager, mobileCheckoutEventRecorderResourceWrapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileCheckoutManualEnterCodeEventRecorderImpl m157get() {
        return newInstance((MobileCheckoutEventRecorder) this.recorderProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (MobileCheckoutEventRecorderResourceWrapper) this.resourceWrapperProvider.get());
    }
}

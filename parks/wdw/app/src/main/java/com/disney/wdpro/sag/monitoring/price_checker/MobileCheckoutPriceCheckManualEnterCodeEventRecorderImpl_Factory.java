package com.disney.wdpro.sag.monitoring.price_checker;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorder;
import com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes27.dex */
public final class MobileCheckoutPriceCheckManualEnterCodeEventRecorderImpl_Factory implements e<MobileCheckoutPriceCheckManualEnterCodeEventRecorderImpl> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<MobileCheckoutEventRecorder> recorderProvider;
    private final j<MobileCheckoutEventRecorderResourceWrapper> resourceWrapperProvider;

    private MobileCheckoutPriceCheckManualEnterCodeEventRecorderImpl_Factory(j<MobileCheckoutEventRecorder> jVar, j<AuthenticationManager> jVar2, j<MobileCheckoutEventRecorderResourceWrapper> jVar3) {
        this.recorderProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.resourceWrapperProvider = jVar3;
    }

    public static MobileCheckoutPriceCheckManualEnterCodeEventRecorderImpl_Factory create(j<MobileCheckoutEventRecorder> jVar, j<AuthenticationManager> jVar2, j<MobileCheckoutEventRecorderResourceWrapper> jVar3) {
        return new MobileCheckoutPriceCheckManualEnterCodeEventRecorderImpl_Factory(jVar, jVar2, jVar3);
    }

    public static MobileCheckoutPriceCheckManualEnterCodeEventRecorderImpl newInstance(MobileCheckoutEventRecorder mobileCheckoutEventRecorder, AuthenticationManager authenticationManager, MobileCheckoutEventRecorderResourceWrapper mobileCheckoutEventRecorderResourceWrapper) {
        return new MobileCheckoutPriceCheckManualEnterCodeEventRecorderImpl(mobileCheckoutEventRecorder, authenticationManager, mobileCheckoutEventRecorderResourceWrapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileCheckoutPriceCheckManualEnterCodeEventRecorderImpl m159get() {
        return newInstance((MobileCheckoutEventRecorder) this.recorderProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (MobileCheckoutEventRecorderResourceWrapper) this.resourceWrapperProvider.get());
    }
}

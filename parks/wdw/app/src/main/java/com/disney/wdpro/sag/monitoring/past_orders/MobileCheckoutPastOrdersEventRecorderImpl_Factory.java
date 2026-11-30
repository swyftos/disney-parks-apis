package com.disney.wdpro.sag.monitoring.past_orders;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorder;
import com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes27.dex */
public final class MobileCheckoutPastOrdersEventRecorderImpl_Factory implements e<MobileCheckoutPastOrdersEventRecorderImpl> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<MobileCheckoutEventRecorder> recorderProvider;
    private final j<MobileCheckoutEventRecorderResourceWrapper> resourceWrapperProvider;

    private MobileCheckoutPastOrdersEventRecorderImpl_Factory(j<MobileCheckoutEventRecorder> jVar, j<AuthenticationManager> jVar2, j<MobileCheckoutEventRecorderResourceWrapper> jVar3) {
        this.recorderProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.resourceWrapperProvider = jVar3;
    }

    public static MobileCheckoutPastOrdersEventRecorderImpl_Factory create(j<MobileCheckoutEventRecorder> jVar, j<AuthenticationManager> jVar2, j<MobileCheckoutEventRecorderResourceWrapper> jVar3) {
        return new MobileCheckoutPastOrdersEventRecorderImpl_Factory(jVar, jVar2, jVar3);
    }

    public static MobileCheckoutPastOrdersEventRecorderImpl newInstance(MobileCheckoutEventRecorder mobileCheckoutEventRecorder, AuthenticationManager authenticationManager, MobileCheckoutEventRecorderResourceWrapper mobileCheckoutEventRecorderResourceWrapper) {
        return new MobileCheckoutPastOrdersEventRecorderImpl(mobileCheckoutEventRecorder, authenticationManager, mobileCheckoutEventRecorderResourceWrapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileCheckoutPastOrdersEventRecorderImpl m158get() {
        return newInstance((MobileCheckoutEventRecorder) this.recorderProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (MobileCheckoutEventRecorderResourceWrapper) this.resourceWrapperProvider.get());
    }
}

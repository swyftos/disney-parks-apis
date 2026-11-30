package com.disney.wdpro.sag.monitoring.store_list;

import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorder;
import com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class MobileCheckoutStoreListEventRecorderImpl_Factory implements e<MobileCheckoutStoreListEventRecorderImpl> {
    private final j<f> authenticationManagerProvider;
    private final j<MobileCheckoutEventRecorder> recorderProvider;
    private final j<MobileCheckoutEventRecorderResourceWrapper> resourceWrapperProvider;

    private MobileCheckoutStoreListEventRecorderImpl_Factory(j<MobileCheckoutEventRecorder> jVar, j<f> jVar2, j<MobileCheckoutEventRecorderResourceWrapper> jVar3) {
        this.recorderProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.resourceWrapperProvider = jVar3;
    }

    public static MobileCheckoutStoreListEventRecorderImpl_Factory create(j<MobileCheckoutEventRecorder> jVar, j<f> jVar2, j<MobileCheckoutEventRecorderResourceWrapper> jVar3) {
        return new MobileCheckoutStoreListEventRecorderImpl_Factory(jVar, jVar2, jVar3);
    }

    public static MobileCheckoutStoreListEventRecorderImpl newInstance(MobileCheckoutEventRecorder mobileCheckoutEventRecorder, f fVar, MobileCheckoutEventRecorderResourceWrapper mobileCheckoutEventRecorderResourceWrapper) {
        return new MobileCheckoutStoreListEventRecorderImpl(mobileCheckoutEventRecorder, fVar, mobileCheckoutEventRecorderResourceWrapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileCheckoutStoreListEventRecorderImpl m262get() {
        return newInstance((MobileCheckoutEventRecorder) this.recorderProvider.get(), (f) this.authenticationManagerProvider.get(), (MobileCheckoutEventRecorderResourceWrapper) this.resourceWrapperProvider.get());
    }
}

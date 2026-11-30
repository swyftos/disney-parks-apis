package com.disney.wdpro.sag.monitoring.shopping_bag;

import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorder;
import com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class MobileCheckoutShoppingBagEventRecorderImpl_Factory implements e<MobileCheckoutShoppingBagEventRecorderImpl> {
    private final j<f> authenticationManagerProvider;
    private final j<MobileCheckoutEventRecorder> recorderProvider;
    private final j<MobileCheckoutEventRecorderResourceWrapper> resourceWrapperProvider;

    private MobileCheckoutShoppingBagEventRecorderImpl_Factory(j<MobileCheckoutEventRecorder> jVar, j<f> jVar2, j<MobileCheckoutEventRecorderResourceWrapper> jVar3) {
        this.recorderProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.resourceWrapperProvider = jVar3;
    }

    public static MobileCheckoutShoppingBagEventRecorderImpl_Factory create(j<MobileCheckoutEventRecorder> jVar, j<f> jVar2, j<MobileCheckoutEventRecorderResourceWrapper> jVar3) {
        return new MobileCheckoutShoppingBagEventRecorderImpl_Factory(jVar, jVar2, jVar3);
    }

    public static MobileCheckoutShoppingBagEventRecorderImpl newInstance(MobileCheckoutEventRecorder mobileCheckoutEventRecorder, f fVar, MobileCheckoutEventRecorderResourceWrapper mobileCheckoutEventRecorderResourceWrapper) {
        return new MobileCheckoutShoppingBagEventRecorderImpl(mobileCheckoutEventRecorder, fVar, mobileCheckoutEventRecorderResourceWrapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileCheckoutShoppingBagEventRecorderImpl m261get() {
        return newInstance((MobileCheckoutEventRecorder) this.recorderProvider.get(), (f) this.authenticationManagerProvider.get(), (MobileCheckoutEventRecorderResourceWrapper) this.resourceWrapperProvider.get());
    }
}

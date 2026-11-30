package com.disney.wdpro.sag.monitoring.store_list_uplift;

import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorder;
import com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper;
import com.disney.wdpro.sag.store_list_uplift.data.api.StoreListUpliftApiClient;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class MobileCheckoutStoreListUpLiftEventRecorderImpl_Factory implements e<MobileCheckoutStoreListUpLiftEventRecorderImpl> {
    private final j<f> authenticationManagerProvider;
    private final j<MobileCheckoutEventRecorder> recorderProvider;
    private final j<MobileCheckoutEventRecorderResourceWrapper> resourceWrapperProvider;
    private final j<StoreListUpliftApiClient> storeListUpliftApiClientProvider;

    private MobileCheckoutStoreListUpLiftEventRecorderImpl_Factory(j<MobileCheckoutEventRecorder> jVar, j<f> jVar2, j<MobileCheckoutEventRecorderResourceWrapper> jVar3, j<StoreListUpliftApiClient> jVar4) {
        this.recorderProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.resourceWrapperProvider = jVar3;
        this.storeListUpliftApiClientProvider = jVar4;
    }

    public static MobileCheckoutStoreListUpLiftEventRecorderImpl_Factory create(j<MobileCheckoutEventRecorder> jVar, j<f> jVar2, j<MobileCheckoutEventRecorderResourceWrapper> jVar3, j<StoreListUpliftApiClient> jVar4) {
        return new MobileCheckoutStoreListUpLiftEventRecorderImpl_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static MobileCheckoutStoreListUpLiftEventRecorderImpl newInstance(MobileCheckoutEventRecorder mobileCheckoutEventRecorder, f fVar, MobileCheckoutEventRecorderResourceWrapper mobileCheckoutEventRecorderResourceWrapper, StoreListUpliftApiClient storeListUpliftApiClient) {
        return new MobileCheckoutStoreListUpLiftEventRecorderImpl(mobileCheckoutEventRecorder, fVar, mobileCheckoutEventRecorderResourceWrapper, storeListUpliftApiClient);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileCheckoutStoreListUpLiftEventRecorderImpl m263get() {
        return newInstance((MobileCheckoutEventRecorder) this.recorderProvider.get(), (f) this.authenticationManagerProvider.get(), (MobileCheckoutEventRecorderResourceWrapper) this.resourceWrapperProvider.get(), (StoreListUpliftApiClient) this.storeListUpliftApiClientProvider.get());
    }
}

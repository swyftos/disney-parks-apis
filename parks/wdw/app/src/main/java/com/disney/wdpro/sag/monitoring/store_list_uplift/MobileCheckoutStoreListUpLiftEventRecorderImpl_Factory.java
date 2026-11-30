package com.disney.wdpro.sag.monitoring.store_list_uplift;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorder;
import com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper;
import com.disney.wdpro.sag.store_list_uplift.data.api.StoreListUpliftApiClient;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes27.dex */
public final class MobileCheckoutStoreListUpLiftEventRecorderImpl_Factory implements e<MobileCheckoutStoreListUpLiftEventRecorderImpl> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<MobileCheckoutEventRecorder> recorderProvider;
    private final j<MobileCheckoutEventRecorderResourceWrapper> resourceWrapperProvider;
    private final j<StoreListUpliftApiClient> storeListUpliftApiClientProvider;

    private MobileCheckoutStoreListUpLiftEventRecorderImpl_Factory(j<MobileCheckoutEventRecorder> jVar, j<AuthenticationManager> jVar2, j<MobileCheckoutEventRecorderResourceWrapper> jVar3, j<StoreListUpliftApiClient> jVar4) {
        this.recorderProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.resourceWrapperProvider = jVar3;
        this.storeListUpliftApiClientProvider = jVar4;
    }

    public static MobileCheckoutStoreListUpLiftEventRecorderImpl_Factory create(j<MobileCheckoutEventRecorder> jVar, j<AuthenticationManager> jVar2, j<MobileCheckoutEventRecorderResourceWrapper> jVar3, j<StoreListUpliftApiClient> jVar4) {
        return new MobileCheckoutStoreListUpLiftEventRecorderImpl_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static MobileCheckoutStoreListUpLiftEventRecorderImpl newInstance(MobileCheckoutEventRecorder mobileCheckoutEventRecorder, AuthenticationManager authenticationManager, MobileCheckoutEventRecorderResourceWrapper mobileCheckoutEventRecorderResourceWrapper, StoreListUpliftApiClient storeListUpliftApiClient) {
        return new MobileCheckoutStoreListUpLiftEventRecorderImpl(mobileCheckoutEventRecorder, authenticationManager, mobileCheckoutEventRecorderResourceWrapper, storeListUpliftApiClient);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileCheckoutStoreListUpLiftEventRecorderImpl m164get() {
        return newInstance((MobileCheckoutEventRecorder) this.recorderProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (MobileCheckoutEventRecorderResourceWrapper) this.resourceWrapperProvider.get(), (StoreListUpliftApiClient) this.storeListUpliftApiClientProvider.get());
    }
}

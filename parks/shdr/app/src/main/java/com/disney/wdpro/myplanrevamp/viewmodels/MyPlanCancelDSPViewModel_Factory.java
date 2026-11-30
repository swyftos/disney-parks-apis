package com.disney.wdpro.myplanrevamp.viewmodels;

import com.disney.wdpro.guestphotolib.manager.GuestPhotoManager;
import com.disney.wdpro.myplanrevamp.manager.MyPlanRevampApiClient;
import com.squareup.otto.StickyEventBus;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class MyPlanCancelDSPViewModel_Factory implements Factory {
    private final Provider<StickyEventBus> busProvider;
    private final Provider<GuestPhotoManager> guestPhotoManagerProvider;
    private final Provider<MyPlanRevampApiClient> myPlanRevampApiClientProvider;

    public MyPlanCancelDSPViewModel_Factory(Provider<MyPlanRevampApiClient> provider, Provider<GuestPhotoManager> provider2, Provider<StickyEventBus> provider3) {
        this.myPlanRevampApiClientProvider = provider;
        this.guestPhotoManagerProvider = provider2;
        this.busProvider = provider3;
    }

    public static MyPlanCancelDSPViewModel_Factory create(Provider<MyPlanRevampApiClient> provider, Provider<GuestPhotoManager> provider2, Provider<StickyEventBus> provider3) {
        return new MyPlanCancelDSPViewModel_Factory(provider, provider2, provider3);
    }

    public static MyPlanCancelDSPViewModel newMyPlanCancelDSPViewModel(MyPlanRevampApiClient myPlanRevampApiClient, GuestPhotoManager guestPhotoManager, StickyEventBus stickyEventBus) {
        return new MyPlanCancelDSPViewModel(myPlanRevampApiClient, guestPhotoManager, stickyEventBus);
    }

    public static MyPlanCancelDSPViewModel provideInstance(Provider<MyPlanRevampApiClient> provider, Provider<GuestPhotoManager> provider2, Provider<StickyEventBus> provider3) {
        return new MyPlanCancelDSPViewModel(provider.get(), provider2.get(), provider3.get());
    }

    @Override // javax.inject.Provider
    public MyPlanCancelDSPViewModel get() {
        return provideInstance(this.myPlanRevampApiClientProvider, this.guestPhotoManagerProvider, this.busProvider);
    }
}

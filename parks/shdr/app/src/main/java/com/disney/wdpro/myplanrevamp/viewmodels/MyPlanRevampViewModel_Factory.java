package com.disney.wdpro.myplanrevamp.viewmodels;

import android.content.Context;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.facilityui.manager.ParkHoursManager;
import com.disney.wdpro.facilityui.util.WaitTimesUpdateTask;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.myplanrevamp.manager.MyPlanViewAssemble;
import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingHelper;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.util.SHDRTime;
import com.squareup.otto.StickyEventBus;
import dagger.Lazy;
import dagger.internal.DoubleCheck;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class MyPlanRevampViewModel_Factory implements Factory {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<StickyEventBus> busProvider;
    private final Provider<Context> contextProvider;
    private final Provider<FacilityUIManager> facilityUIManagerProvider;
    private final Provider<MyPlanTrackingHelper> myPlanTrackingHelperProvider;
    private final Provider<MyPlanViewAssemble> myPlanViewAssembleProvider;
    private final Provider<ParkHoursManager> parkHoursManagerProvider;
    private final Provider<SHDRTime> timeProvider;
    private final Provider<WaitTimesUpdateTask> waitTimesUpdateTaskLazyProvider;

    public MyPlanRevampViewModel_Factory(Provider<Context> provider, Provider<MyPlanViewAssemble> provider2, Provider<FacilityUIManager> provider3, Provider<ParkHoursManager> provider4, Provider<WaitTimesUpdateTask> provider5, Provider<AuthenticationManager> provider6, Provider<StickyEventBus> provider7, Provider<SHDRTime> provider8, Provider<ACPUtils> provider9, Provider<MyPlanTrackingHelper> provider10) {
        this.contextProvider = provider;
        this.myPlanViewAssembleProvider = provider2;
        this.facilityUIManagerProvider = provider3;
        this.parkHoursManagerProvider = provider4;
        this.waitTimesUpdateTaskLazyProvider = provider5;
        this.authenticationManagerProvider = provider6;
        this.busProvider = provider7;
        this.timeProvider = provider8;
        this.acpUtilsProvider = provider9;
        this.myPlanTrackingHelperProvider = provider10;
    }

    public static MyPlanRevampViewModel_Factory create(Provider<Context> provider, Provider<MyPlanViewAssemble> provider2, Provider<FacilityUIManager> provider3, Provider<ParkHoursManager> provider4, Provider<WaitTimesUpdateTask> provider5, Provider<AuthenticationManager> provider6, Provider<StickyEventBus> provider7, Provider<SHDRTime> provider8, Provider<ACPUtils> provider9, Provider<MyPlanTrackingHelper> provider10) {
        return new MyPlanRevampViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10);
    }

    public static MyPlanRevampViewModel newMyPlanRevampViewModel(Context context, MyPlanViewAssemble myPlanViewAssemble, FacilityUIManager facilityUIManager, ParkHoursManager parkHoursManager, Lazy lazy, AuthenticationManager authenticationManager, StickyEventBus stickyEventBus, SHDRTime sHDRTime, ACPUtils aCPUtils, MyPlanTrackingHelper myPlanTrackingHelper) {
        return new MyPlanRevampViewModel(context, myPlanViewAssemble, facilityUIManager, parkHoursManager, lazy, authenticationManager, stickyEventBus, sHDRTime, aCPUtils, myPlanTrackingHelper);
    }

    public static MyPlanRevampViewModel provideInstance(Provider<Context> provider, Provider<MyPlanViewAssemble> provider2, Provider<FacilityUIManager> provider3, Provider<ParkHoursManager> provider4, Provider<WaitTimesUpdateTask> provider5, Provider<AuthenticationManager> provider6, Provider<StickyEventBus> provider7, Provider<SHDRTime> provider8, Provider<ACPUtils> provider9, Provider<MyPlanTrackingHelper> provider10) {
        return new MyPlanRevampViewModel(provider.get(), provider2.get(), provider3.get(), provider4.get(), DoubleCheck.lazy(provider5), provider6.get(), provider7.get(), provider8.get(), provider9.get(), provider10.get());
    }

    @Override // javax.inject.Provider
    public MyPlanRevampViewModel get() {
        return provideInstance(this.contextProvider, this.myPlanViewAssembleProvider, this.facilityUIManagerProvider, this.parkHoursManagerProvider, this.waitTimesUpdateTaskLazyProvider, this.authenticationManagerProvider, this.busProvider, this.timeProvider, this.acpUtilsProvider, this.myPlanTrackingHelperProvider);
    }
}

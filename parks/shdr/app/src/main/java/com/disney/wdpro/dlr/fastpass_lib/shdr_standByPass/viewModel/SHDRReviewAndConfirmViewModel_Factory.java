package com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.viewModel;

import android.app.Application;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.manager.SHDRStandByPassManager;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.tracking.SHDRSBPTrackingHelper;
import com.disney.wdpro.support.acp.ACPUtils;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class SHDRReviewAndConfirmViewModel_Factory implements Factory {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<Application> contextProvider;
    private final Provider<SHDRStandByPassManager> standbyPassManagerProvider;
    private final Provider<Time> timeProvider;
    private final Provider<SHDRSBPTrackingHelper> trackingHelperProvider;

    public SHDRReviewAndConfirmViewModel_Factory(Provider<Application> provider, Provider<Time> provider2, Provider<SHDRStandByPassManager> provider3, Provider<SHDRSBPTrackingHelper> provider4, Provider<ACPUtils> provider5) {
        this.contextProvider = provider;
        this.timeProvider = provider2;
        this.standbyPassManagerProvider = provider3;
        this.trackingHelperProvider = provider4;
        this.acpUtilsProvider = provider5;
    }

    public static SHDRReviewAndConfirmViewModel_Factory create(Provider<Application> provider, Provider<Time> provider2, Provider<SHDRStandByPassManager> provider3, Provider<SHDRSBPTrackingHelper> provider4, Provider<ACPUtils> provider5) {
        return new SHDRReviewAndConfirmViewModel_Factory(provider, provider2, provider3, provider4, provider5);
    }

    public static SHDRReviewAndConfirmViewModel newSHDRReviewAndConfirmViewModel(Application application, Time time, SHDRStandByPassManager sHDRStandByPassManager, SHDRSBPTrackingHelper sHDRSBPTrackingHelper, ACPUtils aCPUtils) {
        return new SHDRReviewAndConfirmViewModel(application, time, sHDRStandByPassManager, sHDRSBPTrackingHelper, aCPUtils);
    }

    public static SHDRReviewAndConfirmViewModel provideInstance(Provider<Application> provider, Provider<Time> provider2, Provider<SHDRStandByPassManager> provider3, Provider<SHDRSBPTrackingHelper> provider4, Provider<ACPUtils> provider5) {
        return new SHDRReviewAndConfirmViewModel(provider.get(), provider2.get(), provider3.get(), provider4.get(), provider5.get());
    }

    @Override // javax.inject.Provider
    public SHDRReviewAndConfirmViewModel get() {
        return provideInstance(this.contextProvider, this.timeProvider, this.standbyPassManagerProvider, this.trackingHelperProvider, this.acpUtilsProvider);
    }
}

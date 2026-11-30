package com.disney.wdpro.myplanrevamp.di;

import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingHelper;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class MyPlanRevampUIModule_ProvideMyPlanTrackingHelperFactory implements Factory {
    private final Provider<AnalyticsHelper> analyticsHelperProvider;
    private final MyPlanRevampUIModule module;

    public MyPlanRevampUIModule_ProvideMyPlanTrackingHelperFactory(MyPlanRevampUIModule myPlanRevampUIModule, Provider<AnalyticsHelper> provider) {
        this.module = myPlanRevampUIModule;
        this.analyticsHelperProvider = provider;
    }

    public static MyPlanRevampUIModule_ProvideMyPlanTrackingHelperFactory create(MyPlanRevampUIModule myPlanRevampUIModule, Provider<AnalyticsHelper> provider) {
        return new MyPlanRevampUIModule_ProvideMyPlanTrackingHelperFactory(myPlanRevampUIModule, provider);
    }

    public static MyPlanTrackingHelper provideInstance(MyPlanRevampUIModule myPlanRevampUIModule, Provider<AnalyticsHelper> provider) {
        return proxyProvideMyPlanTrackingHelper(myPlanRevampUIModule, provider.get());
    }

    public static MyPlanTrackingHelper proxyProvideMyPlanTrackingHelper(MyPlanRevampUIModule myPlanRevampUIModule, AnalyticsHelper analyticsHelper) {
        return (MyPlanTrackingHelper) Preconditions.checkNotNull(myPlanRevampUIModule.provideMyPlanTrackingHelper(analyticsHelper), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    public MyPlanTrackingHelper get() {
        return provideInstance(this.module, this.analyticsHelperProvider);
    }
}

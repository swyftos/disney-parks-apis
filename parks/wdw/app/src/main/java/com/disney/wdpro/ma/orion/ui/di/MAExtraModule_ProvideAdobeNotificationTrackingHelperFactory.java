package com.disney.wdpro.ma.orion.ui.di;

/* JADX INFO: loaded from: classes14.dex */
public final class MAExtraModule_ProvideAdobeNotificationTrackingHelperFactory implements jm0.e<vm.a> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final MAExtraModule module;

    private MAExtraModule_ProvideAdobeNotificationTrackingHelperFactory(MAExtraModule mAExtraModule, jm0.j<com.disney.wdpro.analytics.k> jVar) {
        this.module = mAExtraModule;
        this.analyticsHelperProvider = jVar;
    }

    public static MAExtraModule_ProvideAdobeNotificationTrackingHelperFactory create(MAExtraModule mAExtraModule, jm0.j<com.disney.wdpro.analytics.k> jVar) {
        return new MAExtraModule_ProvideAdobeNotificationTrackingHelperFactory(mAExtraModule, jVar);
    }

    public static vm.a provideAdobeNotificationTrackingHelper(MAExtraModule mAExtraModule, com.disney.wdpro.analytics.k kVar) {
        return (vm.a) jm0.i.e(mAExtraModule.provideAdobeNotificationTrackingHelper(kVar));
    }

    public vm.a get() {
        return provideAdobeNotificationTrackingHelper(this.module, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
    }
}

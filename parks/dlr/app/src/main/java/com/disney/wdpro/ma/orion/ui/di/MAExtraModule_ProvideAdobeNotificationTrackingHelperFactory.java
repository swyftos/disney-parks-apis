package com.disney.wdpro.ma.orion.ui.di;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class MAExtraModule_ProvideAdobeNotificationTrackingHelperFactory implements tk0.e<cm.a> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final MAExtraModule module;

    private MAExtraModule_ProvideAdobeNotificationTrackingHelperFactory(MAExtraModule mAExtraModule, tk0.j<com.disney.wdpro.analytics.k> jVar) {
        this.module = mAExtraModule;
        this.analyticsHelperProvider = jVar;
    }

    public static MAExtraModule_ProvideAdobeNotificationTrackingHelperFactory create(MAExtraModule mAExtraModule, tk0.j<com.disney.wdpro.analytics.k> jVar) {
        return new MAExtraModule_ProvideAdobeNotificationTrackingHelperFactory(mAExtraModule, jVar);
    }

    public static cm.a provideAdobeNotificationTrackingHelper(MAExtraModule mAExtraModule, com.disney.wdpro.analytics.k kVar) {
        return (cm.a) tk0.i.e(mAExtraModule.provideAdobeNotificationTrackingHelper(kVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public cm.a m192get() {
        return provideAdobeNotificationTrackingHelper(this.module, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
    }
}

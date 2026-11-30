package com.disney.wdpro.dlr;

import com.disney.wdpro.magicble.manager.MbleManager;
import com.disney.wdpro.mmdp.api.DigitalPass;
import com.disney.wdpro.opp.dine.di.MobileOrderFeatureInitializer;
import com.disney.wdpro.park.deeplink.w;
import com.disney.wdpro.profile_ui.di.ProfileStartup;
import com.disney.wdpro.recommender.core.di.RecommenderInitializer;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class o implements tk0.e<n> {
    private final tk0.j<com.disney.wdpro.park.adobe.c> adobeExperiencePlatformConfigProvider;
    private final tk0.j<my.a> akamaiManagerProvider;
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<com.disney.wdpro.park.analytics.i> appInstanceIdProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<DigitalPass> digitalPassProvider;
    private final tk0.j<com.disney.wdpro.dlr.beacon.a> dlrBeaconManagerProvider;
    private final tk0.j<w> dynamicDeeplinkConfigHelperProvider;
    private final tk0.j<com.disney.wdpro.park.analytics.n> feedbackHandlerProvider;
    private final tk0.j<MbleManager> mbleManagerProvider;
    private final tk0.j<com.disney.wdpro.park.adobe.q> mobileAdobeCampaignHelperProvider;
    private final tk0.j<MobileOrderFeatureInitializer> mobileOrderFeatureInitializerProvider;
    private final tk0.j<com.disney.wdpro.park.onetrust.e> oneTrustManagerProvider;
    private final tk0.j<com.disney.wdpro.park.settings.t> parkLibEnvironmentProvider;
    private final tk0.j<i40.a> parkWorkManagerUtilsProvider;
    private final tk0.j<com.disney.wdpro.park.util.t> performanceTrackingUtilProvider;
    private final tk0.j<com.squareup.picasso.w> picassoDownloaderProvider;
    private final tk0.j<com.disney.wdpro.park.analytics.t> playInstallReferrerManagerProvider;
    private final tk0.j<com.disney.wdpro.park.listeners.j> profileListenerProvider;
    private final tk0.j<ProfileStartup> profileStartupProvider;
    private final tk0.j<RecommenderInitializer> recommenderInitializerProvider;
    private final tk0.j<com.disney.wdpro.ref_unify_messaging.manager.a> subscriptionListsManagerProvider;
    private final tk0.j<com.disney.wdpro.analytics.t> timeTrackerProvider;

    private o(tk0.j<com.disney.wdpro.dlr.beacon.a> jVar, tk0.j<MobileOrderFeatureInitializer> jVar2, tk0.j<RecommenderInitializer> jVar3, tk0.j<MbleManager> jVar4, tk0.j<com.disney.wdpro.ref_unify_messaging.manager.a> jVar5, tk0.j<ProfileStartup> jVar6, tk0.j<com.disney.wdpro.analytics.k> jVar7, tk0.j<com.disney.wdpro.park.analytics.n> jVar8, tk0.j<com.disney.wdpro.park.util.t> jVar9, tk0.j<i40.a> jVar10, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar11, tk0.j<com.disney.wdpro.park.adobe.c> jVar12, tk0.j<com.disney.wdpro.park.adobe.q> jVar13, tk0.j<com.disney.wdpro.park.settings.t> jVar14, tk0.j<com.disney.wdpro.park.analytics.t> jVar15, tk0.j<com.squareup.picasso.w> jVar16, tk0.j<w> jVar17, tk0.j<com.disney.wdpro.park.listeners.j> jVar18, tk0.j<com.disney.wdpro.park.analytics.i> jVar19, tk0.j<DigitalPass> jVar20, tk0.j<my.a> jVar21, tk0.j<com.disney.wdpro.park.onetrust.e> jVar22, tk0.j<com.disney.wdpro.analytics.o> jVar23, tk0.j<com.disney.wdpro.analytics.t> jVar24) {
        this.dlrBeaconManagerProvider = jVar;
        this.mobileOrderFeatureInitializerProvider = jVar2;
        this.recommenderInitializerProvider = jVar3;
        this.mbleManagerProvider = jVar4;
        this.subscriptionListsManagerProvider = jVar5;
        this.profileStartupProvider = jVar6;
        this.analyticsHelperProvider = jVar7;
        this.feedbackHandlerProvider = jVar8;
        this.performanceTrackingUtilProvider = jVar9;
        this.parkWorkManagerUtilsProvider = jVar10;
        this.authenticationManagerProvider = jVar11;
        this.adobeExperiencePlatformConfigProvider = jVar12;
        this.mobileAdobeCampaignHelperProvider = jVar13;
        this.parkLibEnvironmentProvider = jVar14;
        this.playInstallReferrerManagerProvider = jVar15;
        this.picassoDownloaderProvider = jVar16;
        this.dynamicDeeplinkConfigHelperProvider = jVar17;
        this.profileListenerProvider = jVar18;
        this.appInstanceIdProvider = jVar19;
        this.digitalPassProvider = jVar20;
        this.akamaiManagerProvider = jVar21;
        this.oneTrustManagerProvider = jVar22;
        this.crashHelperProvider = jVar23;
        this.timeTrackerProvider = jVar24;
    }

    public static o a(tk0.j<com.disney.wdpro.dlr.beacon.a> jVar, tk0.j<MobileOrderFeatureInitializer> jVar2, tk0.j<RecommenderInitializer> jVar3, tk0.j<MbleManager> jVar4, tk0.j<com.disney.wdpro.ref_unify_messaging.manager.a> jVar5, tk0.j<ProfileStartup> jVar6, tk0.j<com.disney.wdpro.analytics.k> jVar7, tk0.j<com.disney.wdpro.park.analytics.n> jVar8, tk0.j<com.disney.wdpro.park.util.t> jVar9, tk0.j<i40.a> jVar10, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar11, tk0.j<com.disney.wdpro.park.adobe.c> jVar12, tk0.j<com.disney.wdpro.park.adobe.q> jVar13, tk0.j<com.disney.wdpro.park.settings.t> jVar14, tk0.j<com.disney.wdpro.park.analytics.t> jVar15, tk0.j<com.squareup.picasso.w> jVar16, tk0.j<w> jVar17, tk0.j<com.disney.wdpro.park.listeners.j> jVar18, tk0.j<com.disney.wdpro.park.analytics.i> jVar19, tk0.j<DigitalPass> jVar20, tk0.j<my.a> jVar21, tk0.j<com.disney.wdpro.park.onetrust.e> jVar22, tk0.j<com.disney.wdpro.analytics.o> jVar23, tk0.j<com.disney.wdpro.analytics.t> jVar24) {
        return new o(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19, jVar20, jVar21, jVar22, jVar23, jVar24);
    }

    public static n c(sk0.a<com.disney.wdpro.dlr.beacon.a> aVar, sk0.a<MobileOrderFeatureInitializer> aVar2, sk0.a<RecommenderInitializer> aVar3, sk0.a<MbleManager> aVar4, sk0.a<com.disney.wdpro.ref_unify_messaging.manager.a> aVar5, ProfileStartup profileStartup, sk0.a<com.disney.wdpro.analytics.k> aVar6, sk0.a<com.disney.wdpro.park.analytics.n> aVar7, sk0.a<com.disney.wdpro.park.util.t> aVar8, sk0.a<i40.a> aVar9, sk0.a<com.disney.wdpro.httpclient.authentication.f> aVar10, sk0.a<com.disney.wdpro.park.adobe.c> aVar11, sk0.a<com.disney.wdpro.park.adobe.q> aVar12, sk0.a<com.disney.wdpro.park.settings.t> aVar13, sk0.a<com.disney.wdpro.park.analytics.t> aVar14, sk0.a<com.squareup.picasso.w> aVar15, sk0.a<w> aVar16, com.disney.wdpro.park.listeners.j jVar, com.disney.wdpro.park.analytics.i iVar, DigitalPass digitalPass, sk0.a<my.a> aVar17, sk0.a<com.disney.wdpro.park.onetrust.e> aVar18, sk0.a<com.disney.wdpro.analytics.o> aVar19, sk0.a<com.disney.wdpro.analytics.t> aVar20) {
        return new n(aVar, aVar2, aVar3, aVar4, aVar5, profileStartup, aVar6, aVar7, aVar8, aVar9, aVar10, aVar11, aVar12, aVar13, aVar14, aVar15, aVar16, jVar, iVar, digitalPass, aVar17, aVar18, aVar19, aVar20);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public n get() {
        return c(tk0.d.c(this.dlrBeaconManagerProvider), tk0.d.c(this.mobileOrderFeatureInitializerProvider), tk0.d.c(this.recommenderInitializerProvider), tk0.d.c(this.mbleManagerProvider), tk0.d.c(this.subscriptionListsManagerProvider), (ProfileStartup) this.profileStartupProvider.get(), tk0.d.c(this.analyticsHelperProvider), tk0.d.c(this.feedbackHandlerProvider), tk0.d.c(this.performanceTrackingUtilProvider), tk0.d.c(this.parkWorkManagerUtilsProvider), tk0.d.c(this.authenticationManagerProvider), tk0.d.c(this.adobeExperiencePlatformConfigProvider), tk0.d.c(this.mobileAdobeCampaignHelperProvider), tk0.d.c(this.parkLibEnvironmentProvider), tk0.d.c(this.playInstallReferrerManagerProvider), tk0.d.c(this.picassoDownloaderProvider), tk0.d.c(this.dynamicDeeplinkConfigHelperProvider), (com.disney.wdpro.park.listeners.j) this.profileListenerProvider.get(), (com.disney.wdpro.park.analytics.i) this.appInstanceIdProvider.get(), (DigitalPass) this.digitalPassProvider.get(), tk0.d.c(this.akamaiManagerProvider), tk0.d.c(this.oneTrustManagerProvider), tk0.d.c(this.crashHelperProvider), tk0.d.c(this.timeTrackerProvider));
    }
}

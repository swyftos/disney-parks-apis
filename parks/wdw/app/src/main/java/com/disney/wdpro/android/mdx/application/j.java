package com.disney.wdpro.android.mdx.application;

import com.disney.wdpro.android.mdx.application.di.c5;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.locationservices.location_regions.configuration.LocationRegionsConfiguration;
import com.disney.wdpro.magicble.manager.MbleManager;
import com.disney.wdpro.mmdp.api.DigitalPass;
import com.disney.wdpro.opp.dine.di.MobileOrderFeatureInitializer;
import com.disney.wdpro.park.adobe.q;
import com.disney.wdpro.park.deeplink.w;
import com.disney.wdpro.park.settings.t;
import com.disney.wdpro.profile_ui.di.ProfileStartup;
import com.disney.wdpro.recommender.core.di.RecommenderInitializer;
import com.squareup.picasso.PicassoDownloader;

/* JADX INFO: loaded from: classes32.dex */
public final class j implements jm0.e<i> {
    private final jm0.j<com.disney.wdpro.park.adobe.c> adobeExperiencePlatformConfigProvider;
    private final jm0.j<az.a> akamaiManagerProvider;
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<com.disney.wdpro.park.analytics.i> appInstanceIdProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<DigitalPass> digitalPassProvider;
    private final jm0.j<w> dynamicDeeplinkConfigHelperProvider;
    private final jm0.j<com.disney.wdpro.park.analytics.n> feedbackHandlerProvider;
    private final jm0.j<LocationRegionsConfiguration> locationRegionConfigProvider;
    private final jm0.j<MbleManager> mbleManagerProvider;
    private final jm0.j<ol.a> mdxBeaconManagerProvider;
    private final jm0.j<c5> mdxSecretConfigProvider;
    private final jm0.j<g> mdxSessionProvider;
    private final jm0.j<q> mobileAdobeCampaignHelperProvider;
    private final jm0.j<MobileOrderFeatureInitializer> mobileOrderFeatureInitializerProvider;
    private final jm0.j<com.disney.wdpro.park.onetrust.e> oneTrustManagerProvider;
    private final jm0.j<t> parkLibEnvironmentProvider;
    private final jm0.j<v40.a> parkWorkManagerUtilsProvider;
    private final jm0.j<com.disney.wdpro.park.util.t> performanceTrackingUtilProvider;
    private final jm0.j<PicassoDownloader> picassoDownloaderProvider;
    private final jm0.j<com.disney.wdpro.park.analytics.t> playInstallReferrerManagerProvider;
    private final jm0.j<com.disney.wdpro.park.listeners.j> profileListenerProvider;
    private final jm0.j<ProfileStartup> profileStartupProvider;
    private final jm0.j<RecommenderInitializer> recommenderInitializerProvider;
    private final jm0.j<com.disney.wdpro.ref_unify_messaging.manager.a> subscriptionListsManagerProvider;
    private final jm0.j<com.disney.wdpro.analytics.t> timeTrackerProvider;

    private j(jm0.j<c5> jVar, jm0.j<g> jVar2, jm0.j<ol.a> jVar3, jm0.j<MobileOrderFeatureInitializer> jVar4, jm0.j<MbleManager> jVar5, jm0.j<LocationRegionsConfiguration> jVar6, jm0.j<RecommenderInitializer> jVar7, jm0.j<DigitalPass> jVar8, jm0.j<com.disney.wdpro.ref_unify_messaging.manager.a> jVar9, jm0.j<ProfileStartup> jVar10, jm0.j<com.disney.wdpro.analytics.k> jVar11, jm0.j<com.disney.wdpro.park.analytics.n> jVar12, jm0.j<com.disney.wdpro.park.util.t> jVar13, jm0.j<v40.a> jVar14, jm0.j<AuthenticationManager> jVar15, jm0.j<com.disney.wdpro.park.adobe.c> jVar16, jm0.j<q> jVar17, jm0.j<t> jVar18, jm0.j<com.disney.wdpro.park.analytics.t> jVar19, jm0.j<PicassoDownloader> jVar20, jm0.j<w> jVar21, jm0.j<com.disney.wdpro.park.listeners.j> jVar22, jm0.j<com.disney.wdpro.park.analytics.i> jVar23, jm0.j<az.a> jVar24, jm0.j<com.disney.wdpro.park.onetrust.e> jVar25, jm0.j<com.disney.wdpro.analytics.o> jVar26, jm0.j<com.disney.wdpro.analytics.t> jVar27) {
        this.mdxSecretConfigProvider = jVar;
        this.mdxSessionProvider = jVar2;
        this.mdxBeaconManagerProvider = jVar3;
        this.mobileOrderFeatureInitializerProvider = jVar4;
        this.mbleManagerProvider = jVar5;
        this.locationRegionConfigProvider = jVar6;
        this.recommenderInitializerProvider = jVar7;
        this.digitalPassProvider = jVar8;
        this.subscriptionListsManagerProvider = jVar9;
        this.profileStartupProvider = jVar10;
        this.analyticsHelperProvider = jVar11;
        this.feedbackHandlerProvider = jVar12;
        this.performanceTrackingUtilProvider = jVar13;
        this.parkWorkManagerUtilsProvider = jVar14;
        this.authenticationManagerProvider = jVar15;
        this.adobeExperiencePlatformConfigProvider = jVar16;
        this.mobileAdobeCampaignHelperProvider = jVar17;
        this.parkLibEnvironmentProvider = jVar18;
        this.playInstallReferrerManagerProvider = jVar19;
        this.picassoDownloaderProvider = jVar20;
        this.dynamicDeeplinkConfigHelperProvider = jVar21;
        this.profileListenerProvider = jVar22;
        this.appInstanceIdProvider = jVar23;
        this.akamaiManagerProvider = jVar24;
        this.oneTrustManagerProvider = jVar25;
        this.crashHelperProvider = jVar26;
        this.timeTrackerProvider = jVar27;
    }

    public static j a(jm0.j<c5> jVar, jm0.j<g> jVar2, jm0.j<ol.a> jVar3, jm0.j<MobileOrderFeatureInitializer> jVar4, jm0.j<MbleManager> jVar5, jm0.j<LocationRegionsConfiguration> jVar6, jm0.j<RecommenderInitializer> jVar7, jm0.j<DigitalPass> jVar8, jm0.j<com.disney.wdpro.ref_unify_messaging.manager.a> jVar9, jm0.j<ProfileStartup> jVar10, jm0.j<com.disney.wdpro.analytics.k> jVar11, jm0.j<com.disney.wdpro.park.analytics.n> jVar12, jm0.j<com.disney.wdpro.park.util.t> jVar13, jm0.j<v40.a> jVar14, jm0.j<AuthenticationManager> jVar15, jm0.j<com.disney.wdpro.park.adobe.c> jVar16, jm0.j<q> jVar17, jm0.j<t> jVar18, jm0.j<com.disney.wdpro.park.analytics.t> jVar19, jm0.j<PicassoDownloader> jVar20, jm0.j<w> jVar21, jm0.j<com.disney.wdpro.park.listeners.j> jVar22, jm0.j<com.disney.wdpro.park.analytics.i> jVar23, jm0.j<az.a> jVar24, jm0.j<com.disney.wdpro.park.onetrust.e> jVar25, jm0.j<com.disney.wdpro.analytics.o> jVar26, jm0.j<com.disney.wdpro.analytics.t> jVar27) {
        return new j(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19, jVar20, jVar21, jVar22, jVar23, jVar24, jVar25, jVar26, jVar27);
    }

    public static i c(im0.a<c5> aVar, im0.a<g> aVar2, im0.a<ol.a> aVar3, im0.a<MobileOrderFeatureInitializer> aVar4, im0.a<MbleManager> aVar5, LocationRegionsConfiguration locationRegionsConfiguration, im0.a<RecommenderInitializer> aVar6, im0.a<DigitalPass> aVar7, im0.a<com.disney.wdpro.ref_unify_messaging.manager.a> aVar8, ProfileStartup profileStartup, im0.a<com.disney.wdpro.analytics.k> aVar9, im0.a<com.disney.wdpro.park.analytics.n> aVar10, im0.a<com.disney.wdpro.park.util.t> aVar11, im0.a<v40.a> aVar12, im0.a<AuthenticationManager> aVar13, im0.a<com.disney.wdpro.park.adobe.c> aVar14, im0.a<q> aVar15, im0.a<t> aVar16, im0.a<com.disney.wdpro.park.analytics.t> aVar17, im0.a<PicassoDownloader> aVar18, im0.a<w> aVar19, com.disney.wdpro.park.listeners.j jVar, com.disney.wdpro.park.analytics.i iVar, im0.a<az.a> aVar20, im0.a<com.disney.wdpro.park.onetrust.e> aVar21, im0.a<com.disney.wdpro.analytics.o> aVar22, im0.a<com.disney.wdpro.analytics.t> aVar23) {
        return new i(aVar, aVar2, aVar3, aVar4, aVar5, locationRegionsConfiguration, aVar6, aVar7, aVar8, profileStartup, aVar9, aVar10, aVar11, aVar12, aVar13, aVar14, aVar15, aVar16, aVar17, aVar18, aVar19, jVar, iVar, aVar20, aVar21, aVar22, aVar23);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public i get() {
        return c(jm0.d.c(this.mdxSecretConfigProvider), jm0.d.c(this.mdxSessionProvider), jm0.d.c(this.mdxBeaconManagerProvider), jm0.d.c(this.mobileOrderFeatureInitializerProvider), jm0.d.c(this.mbleManagerProvider), (LocationRegionsConfiguration) this.locationRegionConfigProvider.get(), jm0.d.c(this.recommenderInitializerProvider), jm0.d.c(this.digitalPassProvider), jm0.d.c(this.subscriptionListsManagerProvider), (ProfileStartup) this.profileStartupProvider.get(), jm0.d.c(this.analyticsHelperProvider), jm0.d.c(this.feedbackHandlerProvider), jm0.d.c(this.performanceTrackingUtilProvider), jm0.d.c(this.parkWorkManagerUtilsProvider), jm0.d.c(this.authenticationManagerProvider), jm0.d.c(this.adobeExperiencePlatformConfigProvider), jm0.d.c(this.mobileAdobeCampaignHelperProvider), jm0.d.c(this.parkLibEnvironmentProvider), jm0.d.c(this.playInstallReferrerManagerProvider), jm0.d.c(this.picassoDownloaderProvider), jm0.d.c(this.dynamicDeeplinkConfigHelperProvider), (com.disney.wdpro.park.listeners.j) this.profileListenerProvider.get(), (com.disney.wdpro.park.analytics.i) this.appInstanceIdProvider.get(), jm0.d.c(this.akamaiManagerProvider), jm0.d.c(this.oneTrustManagerProvider), jm0.d.c(this.crashHelperProvider), jm0.d.c(this.timeTrackerProvider));
    }
}

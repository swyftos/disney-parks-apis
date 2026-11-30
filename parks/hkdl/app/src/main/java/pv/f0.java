package pv;

import com.disney.commerce.hkdlcommercelib.di.manager.HKDLCommerceResourceManager;
import com.disney.hkdlcore.di.managers.HKDLCommonResourceManager;
import com.disney.hkdlprofile.hkdlauthentication.HKDLOAuthNotifier;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.locationservices.location_regions.DisneyLocationRegionsMonitor;
import com.disney.wdpro.locationservices.location_regions.configuration.LocationRegionsConfiguration;
import java.util.Optional;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class f0 implements dl0.e<e0> {
    private final dl0.j<a10.c> adobeExperiencePlatformConfigProvider;
    private final dl0.j<kw.a> akamaiManagerProvider;
    private final dl0.j<qm.j> analyticsHelperProvider;
    private final dl0.j<com.disney.wdpro.park.analytics.i> appInstanceIdProvider;
    private final dl0.j<AuthenticationManager> authenticationManagerProvider;
    private final dl0.j<xt.e> baiduMapStatusProvider;
    private final dl0.j<HKDLCommerceResourceManager> commerceResourceManagerProvider;
    private final dl0.j<HKDLCommonResourceManager> commonResourceManagerProvider;
    private final dl0.j<qm.n> crashHelperProvider;
    private final dl0.j<Optional<com.disney.wdpro.dash.dash_secure.h>> dashSecureManagerProvider;
    private final dl0.j<v10.w> dynamicDeeplinkConfigHelperProvider;
    private final dl0.j<com.disney.wdpro.park.analytics.n> feedbackHandlerProvider;
    private final dl0.j<HKDLOAuthNotifier> hkdlAuthNotifierProvider;
    private final dl0.j<LocationRegionsConfiguration> locationRegionConfigProvider;
    private final dl0.j<DisneyLocationRegionsMonitor> locationRegionsMonitorProvider;
    private final dl0.j<a10.n> mobileAdobeCampaignHelperProvider;
    private final dl0.j<x20.e> oneTrustManagerProvider;
    private final dl0.j<y20.t> parkLibEnvironmentProvider;
    private final dl0.j<e30.a> parkWorkManagerUtilsProvider;
    private final dl0.j<b30.v> performanceTrackingUtilProvider;
    private final dl0.j<com.squareup.picasso.w> picassoDownloaderProvider;
    private final dl0.j<com.disney.wdpro.park.analytics.s> playInstallReferrerManagerProvider;
    private final dl0.j<m20.a> profileListenerProvider;
    private final dl0.j<zo.b> screenReporterProvider;
    private final dl0.j<r60.a> subscriptionListsManagerProvider;
    private final dl0.j<qm.r> timeTrackerProvider;

    private f0(dl0.j<qm.j> jVar, dl0.j<com.disney.wdpro.park.analytics.n> jVar2, dl0.j<b30.v> jVar3, dl0.j<e30.a> jVar4, dl0.j<r60.a> jVar5, dl0.j<AuthenticationManager> jVar6, dl0.j<a10.c> jVar7, dl0.j<a10.n> jVar8, dl0.j<y20.t> jVar9, dl0.j<com.disney.wdpro.park.analytics.s> jVar10, dl0.j<com.squareup.picasso.w> jVar11, dl0.j<v10.w> jVar12, dl0.j<m20.a> jVar13, dl0.j<com.disney.wdpro.park.analytics.i> jVar14, dl0.j<HKDLCommonResourceManager> jVar15, dl0.j<HKDLCommerceResourceManager> jVar16, dl0.j<Optional<com.disney.wdpro.dash.dash_secure.h>> jVar17, dl0.j<kw.a> jVar18, dl0.j<x20.e> jVar19, dl0.j<qm.n> jVar20, dl0.j<qm.r> jVar21, dl0.j<xt.e> jVar22, dl0.j<zo.b> jVar23, dl0.j<DisneyLocationRegionsMonitor> jVar24, dl0.j<LocationRegionsConfiguration> jVar25, dl0.j<HKDLOAuthNotifier> jVar26) {
        this.analyticsHelperProvider = jVar;
        this.feedbackHandlerProvider = jVar2;
        this.performanceTrackingUtilProvider = jVar3;
        this.parkWorkManagerUtilsProvider = jVar4;
        this.subscriptionListsManagerProvider = jVar5;
        this.authenticationManagerProvider = jVar6;
        this.adobeExperiencePlatformConfigProvider = jVar7;
        this.mobileAdobeCampaignHelperProvider = jVar8;
        this.parkLibEnvironmentProvider = jVar9;
        this.playInstallReferrerManagerProvider = jVar10;
        this.picassoDownloaderProvider = jVar11;
        this.dynamicDeeplinkConfigHelperProvider = jVar12;
        this.profileListenerProvider = jVar13;
        this.appInstanceIdProvider = jVar14;
        this.commonResourceManagerProvider = jVar15;
        this.commerceResourceManagerProvider = jVar16;
        this.dashSecureManagerProvider = jVar17;
        this.akamaiManagerProvider = jVar18;
        this.oneTrustManagerProvider = jVar19;
        this.crashHelperProvider = jVar20;
        this.timeTrackerProvider = jVar21;
        this.baiduMapStatusProvider = jVar22;
        this.screenReporterProvider = jVar23;
        this.locationRegionsMonitorProvider = jVar24;
        this.locationRegionConfigProvider = jVar25;
        this.hkdlAuthNotifierProvider = jVar26;
    }

    public static f0 a(dl0.j<qm.j> jVar, dl0.j<com.disney.wdpro.park.analytics.n> jVar2, dl0.j<b30.v> jVar3, dl0.j<e30.a> jVar4, dl0.j<r60.a> jVar5, dl0.j<AuthenticationManager> jVar6, dl0.j<a10.c> jVar7, dl0.j<a10.n> jVar8, dl0.j<y20.t> jVar9, dl0.j<com.disney.wdpro.park.analytics.s> jVar10, dl0.j<com.squareup.picasso.w> jVar11, dl0.j<v10.w> jVar12, dl0.j<m20.a> jVar13, dl0.j<com.disney.wdpro.park.analytics.i> jVar14, dl0.j<HKDLCommonResourceManager> jVar15, dl0.j<HKDLCommerceResourceManager> jVar16, dl0.j<Optional<com.disney.wdpro.dash.dash_secure.h>> jVar17, dl0.j<kw.a> jVar18, dl0.j<x20.e> jVar19, dl0.j<qm.n> jVar20, dl0.j<qm.r> jVar21, dl0.j<xt.e> jVar22, dl0.j<zo.b> jVar23, dl0.j<DisneyLocationRegionsMonitor> jVar24, dl0.j<LocationRegionsConfiguration> jVar25, dl0.j<HKDLOAuthNotifier> jVar26) {
        return new f0(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19, jVar20, jVar21, jVar22, jVar23, jVar24, jVar25, jVar26);
    }

    public static e0 c(bl0.a<qm.j> aVar, bl0.a<com.disney.wdpro.park.analytics.n> aVar2, bl0.a<b30.v> aVar3, bl0.a<e30.a> aVar4, bl0.a<r60.a> aVar5, bl0.a<AuthenticationManager> aVar6, bl0.a<a10.c> aVar7, bl0.a<a10.n> aVar8, bl0.a<y20.t> aVar9, bl0.a<com.disney.wdpro.park.analytics.s> aVar10, bl0.a<com.squareup.picasso.w> aVar11, bl0.a<v10.w> aVar12, m20.a aVar13, com.disney.wdpro.park.analytics.i iVar, HKDLCommonResourceManager hKDLCommonResourceManager, HKDLCommerceResourceManager hKDLCommerceResourceManager, Optional<com.disney.wdpro.dash.dash_secure.h> optional, bl0.a<kw.a> aVar14, bl0.a<x20.e> aVar15, bl0.a<qm.n> aVar16, bl0.a<qm.r> aVar17, xt.e eVar, bl0.a<zo.b> aVar18, bl0.a<DisneyLocationRegionsMonitor> aVar19, LocationRegionsConfiguration locationRegionsConfiguration, HKDLOAuthNotifier hKDLOAuthNotifier) {
        return new e0(aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar9, aVar10, aVar11, aVar12, aVar13, iVar, hKDLCommonResourceManager, hKDLCommerceResourceManager, optional, aVar14, aVar15, aVar16, aVar17, eVar, aVar18, aVar19, locationRegionsConfiguration, hKDLOAuthNotifier);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public e0 get() {
        return c(dl0.d.b(this.analyticsHelperProvider), dl0.d.b(this.feedbackHandlerProvider), dl0.d.b(this.performanceTrackingUtilProvider), dl0.d.b(this.parkWorkManagerUtilsProvider), dl0.d.b(this.subscriptionListsManagerProvider), dl0.d.b(this.authenticationManagerProvider), dl0.d.b(this.adobeExperiencePlatformConfigProvider), dl0.d.b(this.mobileAdobeCampaignHelperProvider), dl0.d.b(this.parkLibEnvironmentProvider), dl0.d.b(this.playInstallReferrerManagerProvider), dl0.d.b(this.picassoDownloaderProvider), dl0.d.b(this.dynamicDeeplinkConfigHelperProvider), (m20.a) this.profileListenerProvider.get(), (com.disney.wdpro.park.analytics.i) this.appInstanceIdProvider.get(), (HKDLCommonResourceManager) this.commonResourceManagerProvider.get(), (HKDLCommerceResourceManager) this.commerceResourceManagerProvider.get(), (Optional) this.dashSecureManagerProvider.get(), dl0.d.b(this.akamaiManagerProvider), dl0.d.b(this.oneTrustManagerProvider), dl0.d.b(this.crashHelperProvider), dl0.d.b(this.timeTrackerProvider), (xt.e) this.baiduMapStatusProvider.get(), dl0.d.b(this.screenReporterProvider), dl0.d.b(this.locationRegionsMonitorProvider), (LocationRegionsConfiguration) this.locationRegionConfigProvider.get(), (HKDLOAuthNotifier) this.hkdlAuthNotifierProvider.get());
    }
}

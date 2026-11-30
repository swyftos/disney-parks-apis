package com.disney.wdpro.photopasslib.ui.linker;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.g;
import com.disney.wdpro.photopasslib.PhotoPassConfig;
import com.disney.wdpro.photopasslib.util.linkhub.LinkHubTabsAnalyticsUtil;
import com.disney.wdpro.photopasslib.util.linkhub.LinkHubTabsUtil;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassLinkingHubFragment_MembersInjector implements sk0.b<PhotoPassLinkingHubFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<LinkHubTabsAnalyticsUtil> linkHubTabsAnalyticsUtilProvider;
    private final j<LinkHubTabsUtil> linkHubTabsUtilProvider;
    private final j<LinkingHubTabsState> linkingHubStateProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<PhotoPassConfig> photoPassConfigProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;

    private PhotoPassLinkingHubFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<PhotoPassConfig> jVar9, j<LinkingHubTabsState> jVar10, j<LinkHubTabsAnalyticsUtil> jVar11, j<LinkHubTabsUtil> jVar12) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.photoPassConfigProvider = jVar9;
        this.linkingHubStateProvider = jVar10;
        this.linkHubTabsAnalyticsUtilProvider = jVar11;
        this.linkHubTabsUtilProvider = jVar12;
    }

    public static sk0.b<PhotoPassLinkingHubFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<PhotoPassConfig> jVar9, j<LinkingHubTabsState> jVar10, j<LinkHubTabsAnalyticsUtil> jVar11, j<LinkHubTabsUtil> jVar12) {
        return new PhotoPassLinkingHubFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12);
    }

    public static void injectLinkHubTabsAnalyticsUtil(PhotoPassLinkingHubFragment photoPassLinkingHubFragment, LinkHubTabsAnalyticsUtil linkHubTabsAnalyticsUtil) {
        photoPassLinkingHubFragment.linkHubTabsAnalyticsUtil = linkHubTabsAnalyticsUtil;
    }

    public static void injectLinkHubTabsUtil(PhotoPassLinkingHubFragment photoPassLinkingHubFragment, LinkHubTabsUtil linkHubTabsUtil) {
        photoPassLinkingHubFragment.linkHubTabsUtil = linkHubTabsUtil;
    }

    public static void injectLinkingHubState(PhotoPassLinkingHubFragment photoPassLinkingHubFragment, LinkingHubTabsState linkingHubTabsState) {
        photoPassLinkingHubFragment.linkingHubState = linkingHubTabsState;
    }

    public static void injectPhotoPassConfig(PhotoPassLinkingHubFragment photoPassLinkingHubFragment, PhotoPassConfig photoPassConfig) {
        photoPassLinkingHubFragment.photoPassConfig = photoPassConfig;
    }

    public void injectMembers(PhotoPassLinkingHubFragment photoPassLinkingHubFragment) {
        g.d(photoPassLinkingHubFragment, (StickyEventBus) this.busProvider.get());
        g.a(photoPassLinkingHubFragment, (k) this.analyticsHelperProvider.get());
        g.c(photoPassLinkingHubFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        g.e(photoPassLinkingHubFragment, (o) this.crashHelperProvider.get());
        g.f(photoPassLinkingHubFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        g.g(photoPassLinkingHubFragment, (Optional) this.screenReporterProvider.get());
        g.h(photoPassLinkingHubFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        g.b(photoPassLinkingHubFragment, (f) this.androidInjectorProvider.get());
        injectPhotoPassConfig(photoPassLinkingHubFragment, (PhotoPassConfig) this.photoPassConfigProvider.get());
        injectLinkingHubState(photoPassLinkingHubFragment, (LinkingHubTabsState) this.linkingHubStateProvider.get());
        injectLinkHubTabsAnalyticsUtil(photoPassLinkingHubFragment, (LinkHubTabsAnalyticsUtil) this.linkHubTabsAnalyticsUtilProvider.get());
        injectLinkHubTabsUtil(photoPassLinkingHubFragment, (LinkHubTabsUtil) this.linkHubTabsUtilProvider.get());
    }
}

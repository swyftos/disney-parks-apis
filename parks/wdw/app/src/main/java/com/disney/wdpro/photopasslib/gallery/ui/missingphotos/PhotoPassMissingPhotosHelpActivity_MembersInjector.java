package com.disney.wdpro.photopasslib.gallery.ui.missingphotos;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.e;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.photopasslib.PhotoPassConfig;
import com.disney.wdpro.support.bottombar.i0;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import jm0.j;

/* JADX INFO: loaded from: classes23.dex */
public final class PhotoPassMissingPhotosHelpActivity_MembersInjector implements im0.b<PhotoPassMissingPhotosHelpActivity> {
    private final j<vm.a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<k> analyticsHelperProvider2;
    private final j<f<Object>> androidInjectorProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<i0> navigationBarStrategyProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<PhotoPassConfig> photoPassConfigProvider;
    private final j<dn.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<dn.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<x> timeProvider;

    private PhotoPassMissingPhotosHelpActivity_MembersInjector(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<vm.a> jVar6, j<f<Object>> jVar7, j<Optional<dn.b>> jVar8, j<dn.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<PhotoPassConfig> jVar13, j<k> jVar14) {
        this.busProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.navigationListenerProvider = jVar3;
        this.analyticsHelperProvider = jVar4;
        this.crashHelperProvider = jVar5;
        this.adobeNotificationTrackingHelperProvider = jVar6;
        this.androidInjectorProvider = jVar7;
        this.screenReporterProvider = jVar8;
        this.screenReporterLifecycleObserverProvider = jVar9;
        this.secretConfigProvider = jVar10;
        this.timeProvider = jVar11;
        this.navigationBarStrategyProvider = jVar12;
        this.photoPassConfigProvider = jVar13;
        this.analyticsHelperProvider2 = jVar14;
    }

    public static im0.b<PhotoPassMissingPhotosHelpActivity> create(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<vm.a> jVar6, j<f<Object>> jVar7, j<Optional<dn.b>> jVar8, j<dn.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<PhotoPassConfig> jVar13, j<k> jVar14) {
        return new PhotoPassMissingPhotosHelpActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14);
    }

    public static void injectAnalyticsHelper(PhotoPassMissingPhotosHelpActivity photoPassMissingPhotosHelpActivity, k kVar) {
        photoPassMissingPhotosHelpActivity.analyticsHelper = kVar;
    }

    public static void injectPhotoPassConfig(PhotoPassMissingPhotosHelpActivity photoPassMissingPhotosHelpActivity, PhotoPassConfig photoPassConfig) {
        photoPassMissingPhotosHelpActivity.photoPassConfig = photoPassConfig;
    }

    public void injectMembers(PhotoPassMissingPhotosHelpActivity photoPassMissingPhotosHelpActivity) {
        e.e(photoPassMissingPhotosHelpActivity, (StickyEventBus) this.busProvider.get());
        e.d(photoPassMissingPhotosHelpActivity, (AuthenticationManager) this.authenticationManagerProvider.get());
        e.g(photoPassMissingPhotosHelpActivity, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        e.b(photoPassMissingPhotosHelpActivity, (k) this.analyticsHelperProvider.get());
        e.f(photoPassMissingPhotosHelpActivity, (o) this.crashHelperProvider.get());
        e.a(photoPassMissingPhotosHelpActivity, (vm.a) this.adobeNotificationTrackingHelperProvider.get());
        e.c(photoPassMissingPhotosHelpActivity, (f) this.androidInjectorProvider.get());
        e.h(photoPassMissingPhotosHelpActivity, (Optional) this.screenReporterProvider.get());
        e.i(photoPassMissingPhotosHelpActivity, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        e.j(photoPassMissingPhotosHelpActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        com.disney.wdpro.support.activities.e.b(photoPassMissingPhotosHelpActivity, (x) this.timeProvider.get());
        com.disney.wdpro.support.activities.e.a(photoPassMissingPhotosHelpActivity, (i0) this.navigationBarStrategyProvider.get());
        injectPhotoPassConfig(photoPassMissingPhotosHelpActivity, (PhotoPassConfig) this.photoPassConfigProvider.get());
        injectAnalyticsHelper(photoPassMissingPhotosHelpActivity, (k) this.analyticsHelperProvider2.get());
    }
}

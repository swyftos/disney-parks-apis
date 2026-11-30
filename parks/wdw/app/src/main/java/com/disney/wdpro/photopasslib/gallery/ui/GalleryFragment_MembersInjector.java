package com.disney.wdpro.photopasslib.gallery.ui;

import android.content.SharedPreferences;
import androidx.lifecycle.u1;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.photopass.services.configuration.PhotoPassServicesConfig;
import com.disney.wdpro.photopasslib.config.PhotoPassSecretConfig;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes23.dex */
public final class GalleryFragment_MembersInjector implements im0.b<GalleryFragment> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<PhotoPassSecretConfig> photoPassSecretConfigProvider;
    private final jm0.j<RemoteConfiguration> remoteConfigurationProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;
    private final jm0.j<PhotoPassServicesConfig> servicesConfigProvider;
    private final jm0.j<SharedPreferences> sharedPreferencesProvider;
    private final jm0.j<com.disney.wdpro.commons.x> timeProvider;
    private final jm0.j<u1.c> viewModelFactoryProvider;

    private GalleryFragment_MembersInjector(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<com.disney.wdpro.commons.x> jVar9, jm0.j<RemoteConfiguration> jVar10, jm0.j<SharedPreferences> jVar11, jm0.j<u1.c> jVar12, jm0.j<PhotoPassSecretConfig> jVar13, jm0.j<PhotoPassServicesConfig> jVar14) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.timeProvider = jVar9;
        this.remoteConfigurationProvider = jVar10;
        this.sharedPreferencesProvider = jVar11;
        this.viewModelFactoryProvider = jVar12;
        this.photoPassSecretConfigProvider = jVar13;
        this.servicesConfigProvider = jVar14;
    }

    public static im0.b<GalleryFragment> create(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<com.disney.wdpro.commons.x> jVar9, jm0.j<RemoteConfiguration> jVar10, jm0.j<SharedPreferences> jVar11, jm0.j<u1.c> jVar12, jm0.j<PhotoPassSecretConfig> jVar13, jm0.j<PhotoPassServicesConfig> jVar14) {
        return new GalleryFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14);
    }

    public static void injectPhotoPassSecretConfig(GalleryFragment galleryFragment, PhotoPassSecretConfig photoPassSecretConfig) {
        galleryFragment.photoPassSecretConfig = photoPassSecretConfig;
    }

    public static void injectRemoteConfiguration(GalleryFragment galleryFragment, RemoteConfiguration remoteConfiguration) {
        galleryFragment.remoteConfiguration = remoteConfiguration;
    }

    public static void injectServicesConfig(GalleryFragment galleryFragment, PhotoPassServicesConfig photoPassServicesConfig) {
        galleryFragment.servicesConfig = photoPassServicesConfig;
    }

    public static void injectSharedPreferences(GalleryFragment galleryFragment, SharedPreferences sharedPreferences) {
        galleryFragment.sharedPreferences = sharedPreferences;
    }

    public static void injectTime(GalleryFragment galleryFragment, com.disney.wdpro.commons.x xVar) {
        galleryFragment.time = xVar;
    }

    public static void injectViewModelFactory(GalleryFragment galleryFragment, u1.c cVar) {
        galleryFragment.viewModelFactory = cVar;
    }

    public void injectMembers(GalleryFragment galleryFragment) {
        com.disney.wdpro.commons.g.d(galleryFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(galleryFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(galleryFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(galleryFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(galleryFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(galleryFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(galleryFragment, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(galleryFragment, (dagger.android.f) this.androidInjectorProvider.get());
        injectTime(galleryFragment, (com.disney.wdpro.commons.x) this.timeProvider.get());
        injectRemoteConfiguration(galleryFragment, (RemoteConfiguration) this.remoteConfigurationProvider.get());
        injectSharedPreferences(galleryFragment, (SharedPreferences) this.sharedPreferencesProvider.get());
        injectViewModelFactory(galleryFragment, (u1.c) this.viewModelFactoryProvider.get());
        injectPhotoPassSecretConfig(galleryFragment, (PhotoPassSecretConfig) this.photoPassSecretConfigProvider.get());
        injectServicesConfig(galleryFragment, (PhotoPassServicesConfig) this.servicesConfigProvider.get());
    }
}

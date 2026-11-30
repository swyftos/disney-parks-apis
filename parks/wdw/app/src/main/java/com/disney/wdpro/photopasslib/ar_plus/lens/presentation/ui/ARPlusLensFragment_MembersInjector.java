package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui;

import android.content.SharedPreferences;
import androidx.lifecycle.u1;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.UserInteractor;
import com.disney.wdpro.photopasslib.config.PhotoPassSecretConfig;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassBannerHelper;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes23.dex */
public final class ARPlusLensFragment_MembersInjector implements im0.b<ARPlusLensFragment> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<PhotoPassBannerHelper> bannerHelperProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<PhotoPassSecretConfig> photoPassSecretConfigProvider;
    private final jm0.j<RemoteConfiguration> remoteConfigurationProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;
    private final jm0.j<SharedPreferences> sharedPrefProvider;
    private final jm0.j<UserInteractor> userInteractorProvider;
    private final jm0.j<u1.c> viewModelFactoryProvider;

    private ARPlusLensFragment_MembersInjector(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<SharedPreferences> jVar9, jm0.j<u1.c> jVar10, jm0.j<PhotoPassBannerHelper> jVar11, jm0.j<UserInteractor> jVar12, jm0.j<PhotoPassSecretConfig> jVar13, jm0.j<RemoteConfiguration> jVar14, jm0.j<com.disney.wdpro.commons.utils.a> jVar15) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.sharedPrefProvider = jVar9;
        this.viewModelFactoryProvider = jVar10;
        this.bannerHelperProvider = jVar11;
        this.userInteractorProvider = jVar12;
        this.photoPassSecretConfigProvider = jVar13;
        this.remoteConfigurationProvider = jVar14;
        this.appVersionUtilsProvider = jVar15;
    }

    public static im0.b<ARPlusLensFragment> create(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<SharedPreferences> jVar9, jm0.j<u1.c> jVar10, jm0.j<PhotoPassBannerHelper> jVar11, jm0.j<UserInteractor> jVar12, jm0.j<PhotoPassSecretConfig> jVar13, jm0.j<RemoteConfiguration> jVar14, jm0.j<com.disney.wdpro.commons.utils.a> jVar15) {
        return new ARPlusLensFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15);
    }

    public static void injectAppVersionUtils(ARPlusLensFragment aRPlusLensFragment, com.disney.wdpro.commons.utils.a aVar) {
        aRPlusLensFragment.appVersionUtils = aVar;
    }

    public static void injectBannerHelper(ARPlusLensFragment aRPlusLensFragment, PhotoPassBannerHelper photoPassBannerHelper) {
        aRPlusLensFragment.bannerHelper = photoPassBannerHelper;
    }

    public static void injectPhotoPassSecretConfig(ARPlusLensFragment aRPlusLensFragment, PhotoPassSecretConfig photoPassSecretConfig) {
        aRPlusLensFragment.photoPassSecretConfig = photoPassSecretConfig;
    }

    public static void injectRemoteConfiguration(ARPlusLensFragment aRPlusLensFragment, RemoteConfiguration remoteConfiguration) {
        aRPlusLensFragment.remoteConfiguration = remoteConfiguration;
    }

    public static void injectSharedPref(ARPlusLensFragment aRPlusLensFragment, SharedPreferences sharedPreferences) {
        aRPlusLensFragment.sharedPref = sharedPreferences;
    }

    public static void injectUserInteractor(ARPlusLensFragment aRPlusLensFragment, UserInteractor userInteractor) {
        aRPlusLensFragment.userInteractor = userInteractor;
    }

    public static void injectViewModelFactory(ARPlusLensFragment aRPlusLensFragment, u1.c cVar) {
        aRPlusLensFragment.viewModelFactory = cVar;
    }

    public void injectMembers(ARPlusLensFragment aRPlusLensFragment) {
        com.disney.wdpro.commons.g.d(aRPlusLensFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(aRPlusLensFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(aRPlusLensFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(aRPlusLensFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(aRPlusLensFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(aRPlusLensFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(aRPlusLensFragment, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(aRPlusLensFragment, (dagger.android.f) this.androidInjectorProvider.get());
        injectSharedPref(aRPlusLensFragment, (SharedPreferences) this.sharedPrefProvider.get());
        injectViewModelFactory(aRPlusLensFragment, (u1.c) this.viewModelFactoryProvider.get());
        injectBannerHelper(aRPlusLensFragment, (PhotoPassBannerHelper) this.bannerHelperProvider.get());
        injectUserInteractor(aRPlusLensFragment, (UserInteractor) this.userInteractorProvider.get());
        injectPhotoPassSecretConfig(aRPlusLensFragment, (PhotoPassSecretConfig) this.photoPassSecretConfigProvider.get());
        injectRemoteConfiguration(aRPlusLensFragment, (RemoteConfiguration) this.remoteConfigurationProvider.get());
        injectAppVersionUtils(aRPlusLensFragment, (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
    }
}

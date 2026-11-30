package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui;

import android.content.SharedPreferences;
import androidx.lifecycle.u1;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.UserInteractor;
import com.disney.wdpro.photopasslib.config.PhotoPassSecretConfig;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassBannerHelper;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class ARPlusLensFragment_MembersInjector implements sk0.b<ARPlusLensFragment> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<PhotoPassBannerHelper> bannerHelperProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<PhotoPassSecretConfig> photoPassSecretConfigProvider;
    private final tk0.j<RemoteConfiguration> remoteConfigurationProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;
    private final tk0.j<SharedPreferences> sharedPrefProvider;
    private final tk0.j<UserInteractor> userInteractorProvider;
    private final tk0.j<u1.c> viewModelFactoryProvider;

    private ARPlusLensFragment_MembersInjector(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<SharedPreferences> jVar9, tk0.j<u1.c> jVar10, tk0.j<PhotoPassBannerHelper> jVar11, tk0.j<UserInteractor> jVar12, tk0.j<PhotoPassSecretConfig> jVar13, tk0.j<RemoteConfiguration> jVar14, tk0.j<com.disney.wdpro.commons.utils.a> jVar15) {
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

    public static sk0.b<ARPlusLensFragment> create(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<SharedPreferences> jVar9, tk0.j<u1.c> jVar10, tk0.j<PhotoPassBannerHelper> jVar11, tk0.j<UserInteractor> jVar12, tk0.j<PhotoPassSecretConfig> jVar13, tk0.j<RemoteConfiguration> jVar14, tk0.j<com.disney.wdpro.commons.utils.a> jVar15) {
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
        com.disney.wdpro.commons.g.c(aRPlusLensFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(aRPlusLensFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(aRPlusLensFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(aRPlusLensFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(aRPlusLensFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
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

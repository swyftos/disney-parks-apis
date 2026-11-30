package com.disney.wdpro.photopass_plus.fragments;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.base_sales_ui_lib.fragments.BaseSelectionFragment_MembersInjector;
import com.disney.wdpro.base_sales_ui_lib.manager.ResidentOfferManager;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.g;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.photopass.services.cb.CBPhotoPassDocumentRepository;
import com.disney.wdpro.photopass.services.dto.CBPhotopassProductsScreen;
import com.disney.wdpro.ticket_sales_managers.fragments.BaseSelectionVASFragment_MembersInjector;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class PhotoPassPaywallFragment_MembersInjector implements sk0.b<PhotoPassPaywallFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<CBPhotoPassDocumentRepository<CBPhotopassProductsScreen>> photoPassDAOProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<ResidentOfferManager> residentOfferManagerProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<x> timeProvider;
    private final j<x> timeProvider2;

    private PhotoPassPaywallFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<ResidentOfferManager> jVar9, j<x> jVar10, j<x> jVar11, j<RemoteConfiguration> jVar12, j<CBPhotoPassDocumentRepository<CBPhotopassProductsScreen>> jVar13) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.residentOfferManagerProvider = jVar9;
        this.timeProvider = jVar10;
        this.timeProvider2 = jVar11;
        this.remoteConfigurationProvider = jVar12;
        this.photoPassDAOProvider = jVar13;
    }

    public static sk0.b<PhotoPassPaywallFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<ResidentOfferManager> jVar9, j<x> jVar10, j<x> jVar11, j<RemoteConfiguration> jVar12, j<CBPhotoPassDocumentRepository<CBPhotopassProductsScreen>> jVar13) {
        return new PhotoPassPaywallFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13);
    }

    public static void injectPhotoPassDAO(PhotoPassPaywallFragment photoPassPaywallFragment, CBPhotoPassDocumentRepository<CBPhotopassProductsScreen> cBPhotoPassDocumentRepository) {
        photoPassPaywallFragment.photoPassDAO = cBPhotoPassDocumentRepository;
    }

    public static void injectRemoteConfiguration(PhotoPassPaywallFragment photoPassPaywallFragment, RemoteConfiguration remoteConfiguration) {
        photoPassPaywallFragment.remoteConfiguration = remoteConfiguration;
    }

    public void injectMembers(PhotoPassPaywallFragment photoPassPaywallFragment) {
        g.d(photoPassPaywallFragment, (StickyEventBus) this.busProvider.get());
        g.a(photoPassPaywallFragment, (k) this.analyticsHelperProvider.get());
        g.c(photoPassPaywallFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        g.e(photoPassPaywallFragment, (o) this.crashHelperProvider.get());
        g.f(photoPassPaywallFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        g.g(photoPassPaywallFragment, (Optional) this.screenReporterProvider.get());
        g.h(photoPassPaywallFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        g.b(photoPassPaywallFragment, (f) this.androidInjectorProvider.get());
        BaseSelectionFragment_MembersInjector.injectResidentOfferManager(photoPassPaywallFragment, (ResidentOfferManager) this.residentOfferManagerProvider.get());
        BaseSelectionFragment_MembersInjector.injectTime(photoPassPaywallFragment, (x) this.timeProvider.get());
        BaseSelectionVASFragment_MembersInjector.injectTime(photoPassPaywallFragment, (x) this.timeProvider2.get());
        injectRemoteConfiguration(photoPassPaywallFragment, (RemoteConfiguration) this.remoteConfigurationProvider.get());
        injectPhotoPassDAO(photoPassPaywallFragment, (CBPhotoPassDocumentRepository) this.photoPassDAOProvider.get());
    }
}

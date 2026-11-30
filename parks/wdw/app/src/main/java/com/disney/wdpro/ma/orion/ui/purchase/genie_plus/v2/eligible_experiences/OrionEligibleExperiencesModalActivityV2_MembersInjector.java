package com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.e;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import jm0.j;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionEligibleExperiencesModalActivityV2_MembersInjector implements im0.b<OrionEligibleExperiencesModalActivityV2> {
    private final j<vm.a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<dn.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<dn.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<MAViewModelFactory<OrionEligibleExperiencesModalViewModel>> viewModelFactoryProvider;

    private OrionEligibleExperiencesModalActivityV2_MembersInjector(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<vm.a> jVar6, j<f<Object>> jVar7, j<Optional<dn.b>> jVar8, j<dn.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<MAViewModelFactory<OrionEligibleExperiencesModalViewModel>> jVar11) {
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
        this.viewModelFactoryProvider = jVar11;
    }

    public static im0.b<OrionEligibleExperiencesModalActivityV2> create(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<vm.a> jVar6, j<f<Object>> jVar7, j<Optional<dn.b>> jVar8, j<dn.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<MAViewModelFactory<OrionEligibleExperiencesModalViewModel>> jVar11) {
        return new OrionEligibleExperiencesModalActivityV2_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11);
    }

    public static void injectViewModelFactory(OrionEligibleExperiencesModalActivityV2 orionEligibleExperiencesModalActivityV2, MAViewModelFactory<OrionEligibleExperiencesModalViewModel> mAViewModelFactory) {
        orionEligibleExperiencesModalActivityV2.viewModelFactory = mAViewModelFactory;
    }

    public void injectMembers(OrionEligibleExperiencesModalActivityV2 orionEligibleExperiencesModalActivityV2) {
        e.e(orionEligibleExperiencesModalActivityV2, (StickyEventBus) this.busProvider.get());
        e.d(orionEligibleExperiencesModalActivityV2, (AuthenticationManager) this.authenticationManagerProvider.get());
        e.g(orionEligibleExperiencesModalActivityV2, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        e.b(orionEligibleExperiencesModalActivityV2, (k) this.analyticsHelperProvider.get());
        e.f(orionEligibleExperiencesModalActivityV2, (o) this.crashHelperProvider.get());
        e.a(orionEligibleExperiencesModalActivityV2, (vm.a) this.adobeNotificationTrackingHelperProvider.get());
        e.c(orionEligibleExperiencesModalActivityV2, (f) this.androidInjectorProvider.get());
        e.h(orionEligibleExperiencesModalActivityV2, (Optional) this.screenReporterProvider.get());
        e.i(orionEligibleExperiencesModalActivityV2, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        e.j(orionEligibleExperiencesModalActivityV2, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        injectViewModelFactory(orionEligibleExperiencesModalActivityV2, (MAViewModelFactory) this.viewModelFactoryProvider.get());
    }
}

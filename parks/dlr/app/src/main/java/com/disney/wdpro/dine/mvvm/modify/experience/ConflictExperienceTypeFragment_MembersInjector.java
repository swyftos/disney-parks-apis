package com.disney.wdpro.dine.mvvm.modify.experience;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.g;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ConflictExperienceTypeFragment_MembersInjector implements sk0.b<ConflictExperienceTypeFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<com.disney.wdpro.fnb.commons.k<ConflictExperienceViewModel>> conflictExperienceViewModelFactoryProvider;
    private final j<o> crashHelperProvider;
    private final j<HeaderActions> headerActionsProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;

    private ConflictExperienceTypeFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<com.disney.wdpro.fnb.commons.k<ConflictExperienceViewModel>> jVar9, j<HeaderActions> jVar10) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.conflictExperienceViewModelFactoryProvider = jVar9;
        this.headerActionsProvider = jVar10;
    }

    public static sk0.b<ConflictExperienceTypeFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<com.disney.wdpro.fnb.commons.k<ConflictExperienceViewModel>> jVar9, j<HeaderActions> jVar10) {
        return new ConflictExperienceTypeFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static void injectConflictExperienceViewModelFactory(ConflictExperienceTypeFragment conflictExperienceTypeFragment, com.disney.wdpro.fnb.commons.k<ConflictExperienceViewModel> kVar) {
        conflictExperienceTypeFragment.conflictExperienceViewModelFactory = kVar;
    }

    public static void injectHeaderActions(ConflictExperienceTypeFragment conflictExperienceTypeFragment, HeaderActions headerActions) {
        conflictExperienceTypeFragment.headerActions = headerActions;
    }

    public void injectMembers(ConflictExperienceTypeFragment conflictExperienceTypeFragment) {
        g.d(conflictExperienceTypeFragment, (StickyEventBus) this.busProvider.get());
        g.a(conflictExperienceTypeFragment, (k) this.analyticsHelperProvider.get());
        g.c(conflictExperienceTypeFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        g.e(conflictExperienceTypeFragment, (o) this.crashHelperProvider.get());
        g.f(conflictExperienceTypeFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        g.g(conflictExperienceTypeFragment, (Optional) this.screenReporterProvider.get());
        g.h(conflictExperienceTypeFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        g.b(conflictExperienceTypeFragment, (f) this.androidInjectorProvider.get());
        injectConflictExperienceViewModelFactory(conflictExperienceTypeFragment, (com.disney.wdpro.fnb.commons.k) this.conflictExperienceViewModelFactoryProvider.get());
        injectHeaderActions(conflictExperienceTypeFragment, (HeaderActions) this.headerActionsProvider.get());
    }
}

package com.disney.wdpro.dine.mvvm.modify.party;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.dine.mvvm.modify.party.adapter.UpdatePartyAdapter;
import com.disney.wdpro.dine.service.manager.cms.CBCommerceDineDetailManager;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class UpdatePartyFragment_MembersInjector implements sk0.b<UpdatePartyFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<dagger.android.f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<CBCommerceDineDetailManager> cbCommerceDineDetailManagerProvider;
    private final j<o> crashHelperProvider;
    private final j<HeaderActions> headerActionsProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<UpdatePartyAdapter> updatePartyAdapterProvider;
    private final j<com.disney.wdpro.fnb.commons.k<UpdatePartyViewModel>> updatePartyViewModelFactoryProvider;

    private UpdatePartyFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<dagger.android.f<Object>> jVar8, j<HeaderActions> jVar9, j<UpdatePartyAdapter> jVar10, j<com.disney.wdpro.fnb.commons.k<UpdatePartyViewModel>> jVar11, j<CBCommerceDineDetailManager> jVar12) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.headerActionsProvider = jVar9;
        this.updatePartyAdapterProvider = jVar10;
        this.updatePartyViewModelFactoryProvider = jVar11;
        this.cbCommerceDineDetailManagerProvider = jVar12;
    }

    public static sk0.b<UpdatePartyFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<dagger.android.f<Object>> jVar8, j<HeaderActions> jVar9, j<UpdatePartyAdapter> jVar10, j<com.disney.wdpro.fnb.commons.k<UpdatePartyViewModel>> jVar11, j<CBCommerceDineDetailManager> jVar12) {
        return new UpdatePartyFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12);
    }

    public static void injectCbCommerceDineDetailManager(UpdatePartyFragment updatePartyFragment, CBCommerceDineDetailManager cBCommerceDineDetailManager) {
        updatePartyFragment.cbCommerceDineDetailManager = cBCommerceDineDetailManager;
    }

    public static void injectHeaderActions(UpdatePartyFragment updatePartyFragment, HeaderActions headerActions) {
        updatePartyFragment.headerActions = headerActions;
    }

    public static void injectUpdatePartyAdapter(UpdatePartyFragment updatePartyFragment, UpdatePartyAdapter updatePartyAdapter) {
        updatePartyFragment.updatePartyAdapter = updatePartyAdapter;
    }

    public static void injectUpdatePartyViewModelFactory(UpdatePartyFragment updatePartyFragment, com.disney.wdpro.fnb.commons.k<UpdatePartyViewModel> kVar) {
        updatePartyFragment.updatePartyViewModelFactory = kVar;
    }

    public void injectMembers(UpdatePartyFragment updatePartyFragment) {
        com.disney.wdpro.commons.g.d(updatePartyFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(updatePartyFragment, (k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(updatePartyFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(updatePartyFragment, (o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(updatePartyFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(updatePartyFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(updatePartyFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(updatePartyFragment, (dagger.android.f) this.androidInjectorProvider.get());
        injectHeaderActions(updatePartyFragment, (HeaderActions) this.headerActionsProvider.get());
        injectUpdatePartyAdapter(updatePartyFragment, (UpdatePartyAdapter) this.updatePartyAdapterProvider.get());
        injectUpdatePartyViewModelFactory(updatePartyFragment, (com.disney.wdpro.fnb.commons.k) this.updatePartyViewModelFactoryProvider.get());
        injectCbCommerceDineDetailManager(updatePartyFragment, (CBCommerceDineDetailManager) this.cbCommerceDineDetailManagerProvider.get());
    }
}

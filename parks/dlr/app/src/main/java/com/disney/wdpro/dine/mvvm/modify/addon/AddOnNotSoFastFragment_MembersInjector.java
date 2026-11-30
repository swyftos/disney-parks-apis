package com.disney.wdpro.dine.mvvm.modify.addon;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryProductDecorator;
import com.disney.wdpro.dine.mvvm.modify.addon.di.AddOnNotSoFastModule;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import javax.inject.Named;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class AddOnNotSoFastFragment_MembersInjector implements sk0.b<AddOnNotSoFastFragment> {
    private final j<AddOnSummaryProductDecorator> addOnSummaryProductDecoratorProvider;
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<HeaderActions> headerActionsProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<com.disney.wdpro.commons.adapter.e<g>> notSoFastAdapterProvider;
    private final j<com.disney.wdpro.fnb.commons.k<AddOnNotSoFastViewModel>> notSoFastViewModelFactoryProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;

    private AddOnNotSoFastFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<HeaderActions> jVar9, j<AddOnSummaryProductDecorator> jVar10, j<com.disney.wdpro.fnb.commons.k<AddOnNotSoFastViewModel>> jVar11, j<com.disney.wdpro.commons.adapter.e<g>> jVar12) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.headerActionsProvider = jVar9;
        this.addOnSummaryProductDecoratorProvider = jVar10;
        this.notSoFastViewModelFactoryProvider = jVar11;
        this.notSoFastAdapterProvider = jVar12;
    }

    public static sk0.b<AddOnNotSoFastFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<HeaderActions> jVar9, j<AddOnSummaryProductDecorator> jVar10, j<com.disney.wdpro.fnb.commons.k<AddOnNotSoFastViewModel>> jVar11, j<com.disney.wdpro.commons.adapter.e<g>> jVar12) {
        return new AddOnNotSoFastFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12);
    }

    public static void injectAddOnSummaryProductDecorator(AddOnNotSoFastFragment addOnNotSoFastFragment, AddOnSummaryProductDecorator addOnSummaryProductDecorator) {
        addOnNotSoFastFragment.addOnSummaryProductDecorator = addOnSummaryProductDecorator;
    }

    public static void injectHeaderActions(AddOnNotSoFastFragment addOnNotSoFastFragment, HeaderActions headerActions) {
        addOnNotSoFastFragment.headerActions = headerActions;
    }

    @Named(AddOnNotSoFastModule.ADAPTER)
    public static void injectNotSoFastAdapter(AddOnNotSoFastFragment addOnNotSoFastFragment, com.disney.wdpro.commons.adapter.e<g> eVar) {
        addOnNotSoFastFragment.notSoFastAdapter = eVar;
    }

    public static void injectNotSoFastViewModelFactory(AddOnNotSoFastFragment addOnNotSoFastFragment, com.disney.wdpro.fnb.commons.k<AddOnNotSoFastViewModel> kVar) {
        addOnNotSoFastFragment.notSoFastViewModelFactory = kVar;
    }

    public void injectMembers(AddOnNotSoFastFragment addOnNotSoFastFragment) {
        com.disney.wdpro.commons.g.d(addOnNotSoFastFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(addOnNotSoFastFragment, (k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(addOnNotSoFastFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(addOnNotSoFastFragment, (o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(addOnNotSoFastFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(addOnNotSoFastFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(addOnNotSoFastFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(addOnNotSoFastFragment, (f) this.androidInjectorProvider.get());
        injectHeaderActions(addOnNotSoFastFragment, (HeaderActions) this.headerActionsProvider.get());
        injectAddOnSummaryProductDecorator(addOnNotSoFastFragment, (AddOnSummaryProductDecorator) this.addOnSummaryProductDecoratorProvider.get());
        injectNotSoFastViewModelFactory(addOnNotSoFastFragment, (com.disney.wdpro.fnb.commons.k) this.notSoFastViewModelFactoryProvider.get());
        injectNotSoFastAdapter(addOnNotSoFastFragment, (com.disney.wdpro.commons.adapter.e) this.notSoFastAdapterProvider.get());
    }
}

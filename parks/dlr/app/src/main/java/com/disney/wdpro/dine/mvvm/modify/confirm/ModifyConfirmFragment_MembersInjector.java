package com.disney.wdpro.dine.mvvm.modify.confirm;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.dine.mvvm.common.adapter.addons.AddOnSummaryProductDecorator;
import com.disney.wdpro.dine.mvvm.modify.confirm.adapter.ModifyConfirmAdapter;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class ModifyConfirmFragment_MembersInjector implements sk0.b<ModifyConfirmFragment> {
    private final j<AddOnSummaryProductDecorator> addOnSummaryProductDecoratorProvider;
    private final j<k> analyticsHelperProvider;
    private final j<dagger.android.f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<HeaderActions> headerActionsProvider;
    private final j<ModifyConfirmAdapter> modifyConfirmAdapterProvider;
    private final j<com.disney.wdpro.fnb.commons.k<ModifyConfirmViewModel>> modifyConfirmViewModelFactoryProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;

    private ModifyConfirmFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<dagger.android.f<Object>> jVar8, j<HeaderActions> jVar9, j<ModifyConfirmAdapter> jVar10, j<com.disney.wdpro.fnb.commons.k<ModifyConfirmViewModel>> jVar11, j<AddOnSummaryProductDecorator> jVar12) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.headerActionsProvider = jVar9;
        this.modifyConfirmAdapterProvider = jVar10;
        this.modifyConfirmViewModelFactoryProvider = jVar11;
        this.addOnSummaryProductDecoratorProvider = jVar12;
    }

    public static sk0.b<ModifyConfirmFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<dagger.android.f<Object>> jVar8, j<HeaderActions> jVar9, j<ModifyConfirmAdapter> jVar10, j<com.disney.wdpro.fnb.commons.k<ModifyConfirmViewModel>> jVar11, j<AddOnSummaryProductDecorator> jVar12) {
        return new ModifyConfirmFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12);
    }

    public static void injectAddOnSummaryProductDecorator(ModifyConfirmFragment modifyConfirmFragment, AddOnSummaryProductDecorator addOnSummaryProductDecorator) {
        modifyConfirmFragment.addOnSummaryProductDecorator = addOnSummaryProductDecorator;
    }

    public static void injectHeaderActions(ModifyConfirmFragment modifyConfirmFragment, HeaderActions headerActions) {
        modifyConfirmFragment.headerActions = headerActions;
    }

    public static void injectModifyConfirmAdapter(ModifyConfirmFragment modifyConfirmFragment, ModifyConfirmAdapter modifyConfirmAdapter) {
        modifyConfirmFragment.modifyConfirmAdapter = modifyConfirmAdapter;
    }

    public static void injectModifyConfirmViewModelFactory(ModifyConfirmFragment modifyConfirmFragment, com.disney.wdpro.fnb.commons.k<ModifyConfirmViewModel> kVar) {
        modifyConfirmFragment.modifyConfirmViewModelFactory = kVar;
    }

    public void injectMembers(ModifyConfirmFragment modifyConfirmFragment) {
        com.disney.wdpro.commons.g.d(modifyConfirmFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(modifyConfirmFragment, (k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(modifyConfirmFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(modifyConfirmFragment, (o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(modifyConfirmFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(modifyConfirmFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(modifyConfirmFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(modifyConfirmFragment, (dagger.android.f) this.androidInjectorProvider.get());
        injectHeaderActions(modifyConfirmFragment, (HeaderActions) this.headerActionsProvider.get());
        injectModifyConfirmAdapter(modifyConfirmFragment, (ModifyConfirmAdapter) this.modifyConfirmAdapterProvider.get());
        injectModifyConfirmViewModelFactory(modifyConfirmFragment, (com.disney.wdpro.fnb.commons.k) this.modifyConfirmViewModelFactoryProvider.get());
        injectAddOnSummaryProductDecorator(modifyConfirmFragment, (AddOnSummaryProductDecorator) this.addOnSummaryProductDecoratorProvider.get());
    }
}

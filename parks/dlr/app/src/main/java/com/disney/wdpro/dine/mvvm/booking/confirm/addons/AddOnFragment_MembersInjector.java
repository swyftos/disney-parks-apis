package com.disney.wdpro.dine.mvvm.booking.confirm.addons;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter.AddOnAdapter;
import com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter.AddOnItemDecorator;
import com.disney.wdpro.dine.mvvm.booking.confirm.addons.di.AddOnModule;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import javax.inject.Named;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class AddOnFragment_MembersInjector implements sk0.b<AddOnFragment> {
    private final tk0.j<com.disney.wdpro.fnb.commons.k<AddOnViewModel>> activityViewModelFactoryProvider;
    private final tk0.j<AddOnAdapter> addOnAdapterProvider;
    private final tk0.j<AddOnItemDecorator> addOnItemDecoratorProvider;
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<com.disney.wdpro.commons.adapter.e<com.disney.wdpro.commons.adapter.g>> bottomSheetAdapterProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<o> crashHelperProvider;
    private final tk0.j<HeaderActions> headerActionsProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;

    private AddOnFragment_MembersInjector(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<com.disney.wdpro.fnb.commons.k<AddOnViewModel>> jVar9, tk0.j<HeaderActions> jVar10, tk0.j<AddOnAdapter> jVar11, tk0.j<AddOnItemDecorator> jVar12, tk0.j<com.disney.wdpro.commons.adapter.e<com.disney.wdpro.commons.adapter.g>> jVar13) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.activityViewModelFactoryProvider = jVar9;
        this.headerActionsProvider = jVar10;
        this.addOnAdapterProvider = jVar11;
        this.addOnItemDecoratorProvider = jVar12;
        this.bottomSheetAdapterProvider = jVar13;
    }

    public static sk0.b<AddOnFragment> create(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<com.disney.wdpro.fnb.commons.k<AddOnViewModel>> jVar9, tk0.j<HeaderActions> jVar10, tk0.j<AddOnAdapter> jVar11, tk0.j<AddOnItemDecorator> jVar12, tk0.j<com.disney.wdpro.commons.adapter.e<com.disney.wdpro.commons.adapter.g>> jVar13) {
        return new AddOnFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13);
    }

    public static void injectActivityViewModelFactory(AddOnFragment addOnFragment, com.disney.wdpro.fnb.commons.k<AddOnViewModel> kVar) {
        addOnFragment.activityViewModelFactory = kVar;
    }

    public static void injectAddOnAdapter(AddOnFragment addOnFragment, AddOnAdapter addOnAdapter) {
        addOnFragment.addOnAdapter = addOnAdapter;
    }

    public static void injectAddOnItemDecorator(AddOnFragment addOnFragment, AddOnItemDecorator addOnItemDecorator) {
        addOnFragment.addOnItemDecorator = addOnItemDecorator;
    }

    @Named(AddOnModule.BOTTOM_SHEET_ADD_ON_ADAPTER)
    public static void injectBottomSheetAdapter(AddOnFragment addOnFragment, com.disney.wdpro.commons.adapter.e<com.disney.wdpro.commons.adapter.g> eVar) {
        addOnFragment.bottomSheetAdapter = eVar;
    }

    public static void injectHeaderActions(AddOnFragment addOnFragment, HeaderActions headerActions) {
        addOnFragment.headerActions = headerActions;
    }

    public void injectMembers(AddOnFragment addOnFragment) {
        com.disney.wdpro.commons.g.d(addOnFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(addOnFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(addOnFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(addOnFragment, (o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(addOnFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(addOnFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(addOnFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(addOnFragment, (dagger.android.f) this.androidInjectorProvider.get());
        injectActivityViewModelFactory(addOnFragment, (com.disney.wdpro.fnb.commons.k) this.activityViewModelFactoryProvider.get());
        injectHeaderActions(addOnFragment, (HeaderActions) this.headerActionsProvider.get());
        injectAddOnAdapter(addOnFragment, (AddOnAdapter) this.addOnAdapterProvider.get());
        injectAddOnItemDecorator(addOnFragment, (AddOnItemDecorator) this.addOnItemDecoratorProvider.get());
        injectBottomSheetAdapter(addOnFragment, (com.disney.wdpro.commons.adapter.e) this.bottomSheetAdapterProvider.get());
    }
}

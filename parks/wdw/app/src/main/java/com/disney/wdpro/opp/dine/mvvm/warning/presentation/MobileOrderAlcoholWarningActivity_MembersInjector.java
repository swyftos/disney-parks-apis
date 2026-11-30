package com.disney.wdpro.opp.dine.mvvm.warning.presentation;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.e;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import jm0.j;

/* JADX INFO: loaded from: classes15.dex */
public final class MobileOrderAlcoholWarningActivity_MembersInjector implements im0.b<MobileOrderAlcoholWarningActivity> {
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
    private final j<com.disney.wdpro.fnb.commons.k<MobileOrderAlcoholWarningViewModel>> viewModelFactoryProvider;

    private MobileOrderAlcoholWarningActivity_MembersInjector(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<vm.a> jVar6, j<f<Object>> jVar7, j<Optional<dn.b>> jVar8, j<dn.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<com.disney.wdpro.fnb.commons.k<MobileOrderAlcoholWarningViewModel>> jVar11) {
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

    public static im0.b<MobileOrderAlcoholWarningActivity> create(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<vm.a> jVar6, j<f<Object>> jVar7, j<Optional<dn.b>> jVar8, j<dn.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<com.disney.wdpro.fnb.commons.k<MobileOrderAlcoholWarningViewModel>> jVar11) {
        return new MobileOrderAlcoholWarningActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11);
    }

    public static void injectViewModelFactory(MobileOrderAlcoholWarningActivity mobileOrderAlcoholWarningActivity, com.disney.wdpro.fnb.commons.k<MobileOrderAlcoholWarningViewModel> kVar) {
        mobileOrderAlcoholWarningActivity.viewModelFactory = kVar;
    }

    public void injectMembers(MobileOrderAlcoholWarningActivity mobileOrderAlcoholWarningActivity) {
        e.e(mobileOrderAlcoholWarningActivity, (StickyEventBus) this.busProvider.get());
        e.d(mobileOrderAlcoholWarningActivity, (AuthenticationManager) this.authenticationManagerProvider.get());
        e.g(mobileOrderAlcoholWarningActivity, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        e.b(mobileOrderAlcoholWarningActivity, (k) this.analyticsHelperProvider.get());
        e.f(mobileOrderAlcoholWarningActivity, (o) this.crashHelperProvider.get());
        e.a(mobileOrderAlcoholWarningActivity, (vm.a) this.adobeNotificationTrackingHelperProvider.get());
        e.c(mobileOrderAlcoholWarningActivity, (f) this.androidInjectorProvider.get());
        e.h(mobileOrderAlcoholWarningActivity, (Optional) this.screenReporterProvider.get());
        e.i(mobileOrderAlcoholWarningActivity, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        e.j(mobileOrderAlcoholWarningActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        injectViewModelFactory(mobileOrderAlcoholWarningActivity, (com.disney.wdpro.fnb.commons.k) this.viewModelFactoryProvider.get());
    }
}

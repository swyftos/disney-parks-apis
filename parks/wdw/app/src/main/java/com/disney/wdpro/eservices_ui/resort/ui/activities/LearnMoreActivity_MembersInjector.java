package com.disney.wdpro.eservices_ui.resort.ui.activities;

import com.disney.wdpro.aligator.c;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.e;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.eservices_ui.commons.manager.CommonsManager;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.support.activities.g;
import com.disney.wdpro.support.bottombar.i0;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class LearnMoreActivity_MembersInjector implements im0.b<LearnMoreActivity> {
    private final j<vm.a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<CommonsManager> commonManagerProvider;
    private final j<o> crashHelperProvider;
    private final j<i0> navigationBarStrategyProvider;
    private final j<c.b> navigationListenerProvider;
    private final j<dn.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<dn.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<x> timeProvider;

    private LearnMoreActivity_MembersInjector(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<vm.a> jVar6, j<f<Object>> jVar7, j<Optional<dn.b>> jVar8, j<dn.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<CommonsManager> jVar13) {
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
        this.timeProvider = jVar11;
        this.navigationBarStrategyProvider = jVar12;
        this.commonManagerProvider = jVar13;
    }

    public static im0.b<LearnMoreActivity> create(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<vm.a> jVar6, j<f<Object>> jVar7, j<Optional<dn.b>> jVar8, j<dn.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<CommonsManager> jVar13) {
        return new LearnMoreActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13);
    }

    public static void injectCommonManager(LearnMoreActivity learnMoreActivity, CommonsManager commonsManager) {
        learnMoreActivity.commonManager = commonsManager;
    }

    public void injectMembers(LearnMoreActivity learnMoreActivity) {
        e.e(learnMoreActivity, (StickyEventBus) this.busProvider.get());
        e.d(learnMoreActivity, (AuthenticationManager) this.authenticationManagerProvider.get());
        e.g(learnMoreActivity, (c.b) this.navigationListenerProvider.get());
        e.b(learnMoreActivity, (k) this.analyticsHelperProvider.get());
        e.f(learnMoreActivity, (o) this.crashHelperProvider.get());
        e.a(learnMoreActivity, (vm.a) this.adobeNotificationTrackingHelperProvider.get());
        e.c(learnMoreActivity, (f) this.androidInjectorProvider.get());
        e.h(learnMoreActivity, (Optional) this.screenReporterProvider.get());
        e.i(learnMoreActivity, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        e.j(learnMoreActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        g.b(learnMoreActivity, (x) this.timeProvider.get());
        g.a(learnMoreActivity, (i0) this.navigationBarStrategyProvider.get());
        injectCommonManager(learnMoreActivity, (CommonsManager) this.commonManagerProvider.get());
    }
}

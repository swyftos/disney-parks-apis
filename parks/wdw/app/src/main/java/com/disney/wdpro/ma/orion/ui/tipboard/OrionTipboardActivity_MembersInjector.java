package com.disney.wdpro.ma.orion.ui.tipboard;

import com.disney.wdpro.aligator.c;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.e;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.support.core.common.MANavigationIconFactory;
import com.disney.wdpro.support.activities.g;
import com.disney.wdpro.support.bottombar.i0;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import im0.b;
import java.util.Optional;
import jm0.j;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionTipboardActivity_MembersInjector implements b<OrionTipboardActivity> {
    private final j<vm.a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<i0> navigationBarStrategyProvider;
    private final j<MANavigationIconFactory> navigationIconFactoryProvider;
    private final j<c.b> navigationListenerProvider;
    private final j<dn.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<dn.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<x> timeProvider;

    private OrionTipboardActivity_MembersInjector(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<vm.a> jVar6, j<f<Object>> jVar7, j<Optional<dn.b>> jVar8, j<dn.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<MANavigationIconFactory> jVar13) {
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
        this.navigationIconFactoryProvider = jVar13;
    }

    public static b<OrionTipboardActivity> create(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<vm.a> jVar6, j<f<Object>> jVar7, j<Optional<dn.b>> jVar8, j<dn.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<MANavigationIconFactory> jVar13) {
        return new OrionTipboardActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13);
    }

    public static void injectNavigationIconFactory(OrionTipboardActivity orionTipboardActivity, MANavigationIconFactory mANavigationIconFactory) {
        orionTipboardActivity.navigationIconFactory = mANavigationIconFactory;
    }

    public void injectMembers(OrionTipboardActivity orionTipboardActivity) {
        e.e(orionTipboardActivity, (StickyEventBus) this.busProvider.get());
        e.d(orionTipboardActivity, (AuthenticationManager) this.authenticationManagerProvider.get());
        e.g(orionTipboardActivity, (c.b) this.navigationListenerProvider.get());
        e.b(orionTipboardActivity, (k) this.analyticsHelperProvider.get());
        e.f(orionTipboardActivity, (o) this.crashHelperProvider.get());
        e.a(orionTipboardActivity, (vm.a) this.adobeNotificationTrackingHelperProvider.get());
        e.c(orionTipboardActivity, (f) this.androidInjectorProvider.get());
        e.h(orionTipboardActivity, (Optional) this.screenReporterProvider.get());
        e.i(orionTipboardActivity, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        e.j(orionTipboardActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        g.b(orionTipboardActivity, (x) this.timeProvider.get());
        g.a(orionTipboardActivity, (i0) this.navigationBarStrategyProvider.get());
        injectNavigationIconFactory(orionTipboardActivity, (MANavigationIconFactory) this.navigationIconFactoryProvider.get());
    }
}

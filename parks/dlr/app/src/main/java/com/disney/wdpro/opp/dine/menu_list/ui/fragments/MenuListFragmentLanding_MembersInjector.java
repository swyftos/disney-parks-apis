package com.disney.wdpro.opp.dine.menu_list.ui.fragments;

import com.disney.wdpro.aligator.c;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.g;
import com.disney.wdpro.commons.utils.l;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import sk0.b;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class MenuListFragmentLanding_MembersInjector implements b<MenuListFragmentLanding> {
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<l> glueTextUtilProvider;
    private final j<c.b> navigationListenerProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;

    private MenuListFragmentLanding_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<l> jVar9) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.glueTextUtilProvider = jVar9;
    }

    public static b<MenuListFragmentLanding> create(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<l> jVar9) {
        return new MenuListFragmentLanding_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static void injectGlueTextUtil(MenuListFragmentLanding menuListFragmentLanding, l lVar) {
        menuListFragmentLanding.glueTextUtil = lVar;
    }

    public void injectMembers(MenuListFragmentLanding menuListFragmentLanding) {
        g.d(menuListFragmentLanding, (StickyEventBus) this.busProvider.get());
        g.a(menuListFragmentLanding, (k) this.analyticsHelperProvider.get());
        g.c(menuListFragmentLanding, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        g.e(menuListFragmentLanding, (o) this.crashHelperProvider.get());
        g.f(menuListFragmentLanding, (c.b) this.navigationListenerProvider.get());
        g.g(menuListFragmentLanding, (Optional) this.screenReporterProvider.get());
        g.h(menuListFragmentLanding, (km.c) this.screenReporterLifecycleObserverProvider.get());
        g.b(menuListFragmentLanding, (f) this.androidInjectorProvider.get());
        injectGlueTextUtil(menuListFragmentLanding, (l) this.glueTextUtilProvider.get());
    }
}

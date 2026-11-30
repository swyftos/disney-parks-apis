package com.disney.wdpro.ma.orion.ui.before_we_get_started;

import com.disney.wdpro.aligator.c;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.e;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import jm0.j;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionPamBWGSRouterActivity_MembersInjector implements im0.b<OrionPamBWGSRouterActivity> {
    private final j<vm.a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<c.b> navigationListenerProvider;
    private final j<ScreenNavigationHelper> screenNavigationHelperProvider;
    private final j<dn.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<dn.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<MAViewModelFactory<OrionPamBWGSRouterViewModel>> viewModelFactoryProvider;

    private OrionPamBWGSRouterActivity_MembersInjector(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<vm.a> jVar6, j<f<Object>> jVar7, j<Optional<dn.b>> jVar8, j<dn.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<MAViewModelFactory<OrionPamBWGSRouterViewModel>> jVar11, j<ScreenNavigationHelper> jVar12) {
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
        this.screenNavigationHelperProvider = jVar12;
    }

    public static im0.b<OrionPamBWGSRouterActivity> create(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<vm.a> jVar6, j<f<Object>> jVar7, j<Optional<dn.b>> jVar8, j<dn.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<MAViewModelFactory<OrionPamBWGSRouterViewModel>> jVar11, j<ScreenNavigationHelper> jVar12) {
        return new OrionPamBWGSRouterActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12);
    }

    public static void injectScreenNavigationHelper(OrionPamBWGSRouterActivity orionPamBWGSRouterActivity, ScreenNavigationHelper screenNavigationHelper) {
        orionPamBWGSRouterActivity.screenNavigationHelper = screenNavigationHelper;
    }

    public static void injectViewModelFactory(OrionPamBWGSRouterActivity orionPamBWGSRouterActivity, MAViewModelFactory<OrionPamBWGSRouterViewModel> mAViewModelFactory) {
        orionPamBWGSRouterActivity.viewModelFactory = mAViewModelFactory;
    }

    public void injectMembers(OrionPamBWGSRouterActivity orionPamBWGSRouterActivity) {
        e.e(orionPamBWGSRouterActivity, (StickyEventBus) this.busProvider.get());
        e.d(orionPamBWGSRouterActivity, (AuthenticationManager) this.authenticationManagerProvider.get());
        e.g(orionPamBWGSRouterActivity, (c.b) this.navigationListenerProvider.get());
        e.b(orionPamBWGSRouterActivity, (k) this.analyticsHelperProvider.get());
        e.f(orionPamBWGSRouterActivity, (o) this.crashHelperProvider.get());
        e.a(orionPamBWGSRouterActivity, (vm.a) this.adobeNotificationTrackingHelperProvider.get());
        e.c(orionPamBWGSRouterActivity, (f) this.androidInjectorProvider.get());
        e.h(orionPamBWGSRouterActivity, (Optional) this.screenReporterProvider.get());
        e.i(orionPamBWGSRouterActivity, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        e.j(orionPamBWGSRouterActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        injectViewModelFactory(orionPamBWGSRouterActivity, (MAViewModelFactory) this.viewModelFactoryProvider.get());
        injectScreenNavigationHelper(orionPamBWGSRouterActivity, (ScreenNavigationHelper) this.screenNavigationHelperProvider.get());
    }
}

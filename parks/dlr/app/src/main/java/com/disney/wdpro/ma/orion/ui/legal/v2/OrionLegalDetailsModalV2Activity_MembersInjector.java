package com.disney.wdpro.ma.orion.ui.legal.v2;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.e;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionLegalDetailsModalV2Activity_MembersInjector implements sk0.b<OrionLegalDetailsModalV2Activity> {
    private final j<cm.a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<MAViewModelFactory<OrionLegalDetailsModalV2ViewModel>> viewModelFactoryProvider;

    private OrionLegalDetailsModalV2Activity_MembersInjector(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<MAViewModelFactory<OrionLegalDetailsModalV2ViewModel>> jVar11) {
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

    public static sk0.b<OrionLegalDetailsModalV2Activity> create(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<MAViewModelFactory<OrionLegalDetailsModalV2ViewModel>> jVar11) {
        return new OrionLegalDetailsModalV2Activity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11);
    }

    public static void injectViewModelFactory(OrionLegalDetailsModalV2Activity orionLegalDetailsModalV2Activity, MAViewModelFactory<OrionLegalDetailsModalV2ViewModel> mAViewModelFactory) {
        orionLegalDetailsModalV2Activity.viewModelFactory = mAViewModelFactory;
    }

    public void injectMembers(OrionLegalDetailsModalV2Activity orionLegalDetailsModalV2Activity) {
        e.e(orionLegalDetailsModalV2Activity, (StickyEventBus) this.busProvider.get());
        e.d(orionLegalDetailsModalV2Activity, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        e.g(orionLegalDetailsModalV2Activity, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        e.b(orionLegalDetailsModalV2Activity, (k) this.analyticsHelperProvider.get());
        e.f(orionLegalDetailsModalV2Activity, (o) this.crashHelperProvider.get());
        e.a(orionLegalDetailsModalV2Activity, (cm.a) this.adobeNotificationTrackingHelperProvider.get());
        e.c(orionLegalDetailsModalV2Activity, (f) this.androidInjectorProvider.get());
        e.h(orionLegalDetailsModalV2Activity, (Optional) this.screenReporterProvider.get());
        e.i(orionLegalDetailsModalV2Activity, (km.c) this.screenReporterLifecycleObserverProvider.get());
        e.j(orionLegalDetailsModalV2Activity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        injectViewModelFactory(orionLegalDetailsModalV2Activity, (MAViewModelFactory) this.viewModelFactoryProvider.get());
    }
}

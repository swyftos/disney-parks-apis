package com.disney.wdpro.eservices_ui.olci.ui.activities;

import androidx.lifecycle.u1;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.e;
import com.disney.wdpro.eservices_ui.olci.config.OlciConfig;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ResortCheckInActivity_MembersInjector implements sk0.b<ResortCheckInActivity> {
    private final j<cm.a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<OlciConfig> olciConfigProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<u1.c> viewModelFactoryProvider;

    private ResortCheckInActivity_MembersInjector(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<u1.c> jVar11, j<OlciConfig> jVar12) {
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
        this.olciConfigProvider = jVar12;
    }

    public static sk0.b<ResortCheckInActivity> create(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<com.disney.wdpro.aligator.c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<u1.c> jVar11, j<OlciConfig> jVar12) {
        return new ResortCheckInActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12);
    }

    public static void injectOlciConfig(ResortCheckInActivity resortCheckInActivity, OlciConfig olciConfig) {
        resortCheckInActivity.olciConfig = olciConfig;
    }

    public static void injectViewModelFactory(ResortCheckInActivity resortCheckInActivity, u1.c cVar) {
        resortCheckInActivity.viewModelFactory = cVar;
    }

    public void injectMembers(ResortCheckInActivity resortCheckInActivity) {
        e.e(resortCheckInActivity, (StickyEventBus) this.busProvider.get());
        e.d(resortCheckInActivity, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        e.g(resortCheckInActivity, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        e.b(resortCheckInActivity, (k) this.analyticsHelperProvider.get());
        e.f(resortCheckInActivity, (o) this.crashHelperProvider.get());
        e.a(resortCheckInActivity, (cm.a) this.adobeNotificationTrackingHelperProvider.get());
        e.c(resortCheckInActivity, (f) this.androidInjectorProvider.get());
        e.h(resortCheckInActivity, (Optional) this.screenReporterProvider.get());
        e.i(resortCheckInActivity, (km.c) this.screenReporterLifecycleObserverProvider.get());
        e.j(resortCheckInActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        injectViewModelFactory(resortCheckInActivity, (u1.c) this.viewModelFactoryProvider.get());
        injectOlciConfig(resortCheckInActivity, (OlciConfig) this.olciConfigProvider.get());
    }
}

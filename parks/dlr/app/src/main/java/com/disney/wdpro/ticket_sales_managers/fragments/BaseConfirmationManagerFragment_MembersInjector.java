package com.disney.wdpro.ticket_sales_managers.fragments;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.g;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public final class BaseConfirmationManagerFragment_MembersInjector implements sk0.b<BaseConfirmationManagerFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;

    private BaseConfirmationManagerFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<RemoteConfiguration> jVar9, j<com.disney.wdpro.commons.utils.a> jVar10) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.remoteConfigurationProvider = jVar9;
        this.appVersionUtilsProvider = jVar10;
    }

    public static sk0.b<BaseConfirmationManagerFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<f<Object>> jVar8, j<RemoteConfiguration> jVar9, j<com.disney.wdpro.commons.utils.a> jVar10) {
        return new BaseConfirmationManagerFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static void injectAppVersionUtils(BaseConfirmationManagerFragment baseConfirmationManagerFragment, com.disney.wdpro.commons.utils.a aVar) {
        baseConfirmationManagerFragment.appVersionUtils = aVar;
    }

    public static void injectRemoteConfiguration(BaseConfirmationManagerFragment baseConfirmationManagerFragment, RemoteConfiguration remoteConfiguration) {
        baseConfirmationManagerFragment.remoteConfiguration = remoteConfiguration;
    }

    public void injectMembers(BaseConfirmationManagerFragment baseConfirmationManagerFragment) {
        g.d(baseConfirmationManagerFragment, (StickyEventBus) this.busProvider.get());
        g.a(baseConfirmationManagerFragment, (k) this.analyticsHelperProvider.get());
        g.c(baseConfirmationManagerFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        g.e(baseConfirmationManagerFragment, (o) this.crashHelperProvider.get());
        g.f(baseConfirmationManagerFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        g.g(baseConfirmationManagerFragment, (Optional) this.screenReporterProvider.get());
        g.h(baseConfirmationManagerFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        g.b(baseConfirmationManagerFragment, (f) this.androidInjectorProvider.get());
        injectRemoteConfiguration(baseConfirmationManagerFragment, (RemoteConfiguration) this.remoteConfigurationProvider.get());
        injectAppVersionUtils(baseConfirmationManagerFragment, (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
    }
}

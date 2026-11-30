package com.disney.wdpro.dlr.settings;

import com.disney.wdpro.commons.monitor.FakeLocationManager;
import com.disney.wdpro.opp.dine.service.manager.OppDataStorageManager;
import com.disney.wdpro.park.fragments.s4;
import java.util.Optional;
import javax.inject.Named;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class DLRSettingsFragment_MembersInjector implements sk0.b<DLRSettingsFragment> {
    private final tk0.j<com.disney.wdpro.park.analytics.i> appInstanceIdProvider;
    private final tk0.j<com.disney.wdpro.commons.settings.b> appSettingsProvider;
    private final tk0.j<com.disney.wdpro.park.analytics.j> apptentiveFeedbackHandlerProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<com.disney.wdpro.park.dashboard.i> dashboardProvider;
    private final tk0.j<com.disney.wdpro.park.settings.f> dashboardSecretSettingsProvider;
    private final tk0.j<com.disney.wdpro.dash.couchbase.m> dbManagerProvider;
    private final tk0.j<pm.a> disneySqliteProvider;
    private final tk0.j<DLRSecretConfig> dlrSecretConfigProvider;
    private final tk0.j<com.disney.wdpro.park.helpers.d> eventWatcherHelperProvider;
    private final tk0.j<FakeLocationManager> fakeLocationManagerProvider;
    private final tk0.j<com.disney.wdpro.park.finder.b> finderConfigurationProvider;
    private final tk0.j<com.disney.wdpro.facilityui.maps.r> mapConfigurationProvider;
    private final tk0.j<z70.b> mapFeatureToggleProvider;
    private final tk0.j<Optional<com.disney.wdpro.park.util.n>> mapUtilsProvider;
    private final tk0.j<com.disney.wdpro.park.onetrust.l> oneTrustTokenApiProvider;
    private final tk0.j<OppDataStorageManager> oppDataStorageManagerProvider;
    private final tk0.j<com.disney.wdpro.commons.settings.b> oppMooSettingsProvider;
    private final tk0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;
    private final tk0.j<com.disney.wdpro.park.settings.u> secretConfigProvider;

    private DLRSettingsFragment_MembersInjector(tk0.j<com.disney.wdpro.commons.settings.b> jVar, tk0.j<com.disney.wdpro.park.settings.u> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<pm.a> jVar4, tk0.j<com.disney.wdpro.park.finder.b> jVar5, tk0.j<com.disney.wdpro.facilityui.maps.r> jVar6, tk0.j<com.disney.wdpro.commons.n> jVar7, tk0.j<com.disney.wdpro.park.dashboard.i> jVar8, tk0.j<FakeLocationManager> jVar9, tk0.j<com.disney.wdpro.park.settings.f> jVar10, tk0.j<com.disney.wdpro.park.helpers.d> jVar11, tk0.j<com.disney.wdpro.park.analytics.j> jVar12, tk0.j<com.disney.wdpro.park.analytics.i> jVar13, tk0.j<com.disney.wdpro.dash.couchbase.m> jVar14, tk0.j<Optional<com.disney.wdpro.park.util.n>> jVar15, tk0.j<z70.b> jVar16, tk0.j<com.disney.wdpro.park.onetrust.l> jVar17, tk0.j<com.disney.wdpro.commons.settings.b> jVar18, tk0.j<DLRSecretConfig> jVar19, tk0.j<OppDataStorageManager> jVar20) {
        this.appSettingsProvider = jVar;
        this.secretConfigProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.disneySqliteProvider = jVar4;
        this.finderConfigurationProvider = jVar5;
        this.mapConfigurationProvider = jVar6;
        this.parkAppConfigurationProvider = jVar7;
        this.dashboardProvider = jVar8;
        this.fakeLocationManagerProvider = jVar9;
        this.dashboardSecretSettingsProvider = jVar10;
        this.eventWatcherHelperProvider = jVar11;
        this.apptentiveFeedbackHandlerProvider = jVar12;
        this.appInstanceIdProvider = jVar13;
        this.dbManagerProvider = jVar14;
        this.mapUtilsProvider = jVar15;
        this.mapFeatureToggleProvider = jVar16;
        this.oneTrustTokenApiProvider = jVar17;
        this.oppMooSettingsProvider = jVar18;
        this.dlrSecretConfigProvider = jVar19;
        this.oppDataStorageManagerProvider = jVar20;
    }

    public static sk0.b<DLRSettingsFragment> create(tk0.j<com.disney.wdpro.commons.settings.b> jVar, tk0.j<com.disney.wdpro.park.settings.u> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<pm.a> jVar4, tk0.j<com.disney.wdpro.park.finder.b> jVar5, tk0.j<com.disney.wdpro.facilityui.maps.r> jVar6, tk0.j<com.disney.wdpro.commons.n> jVar7, tk0.j<com.disney.wdpro.park.dashboard.i> jVar8, tk0.j<FakeLocationManager> jVar9, tk0.j<com.disney.wdpro.park.settings.f> jVar10, tk0.j<com.disney.wdpro.park.helpers.d> jVar11, tk0.j<com.disney.wdpro.park.analytics.j> jVar12, tk0.j<com.disney.wdpro.park.analytics.i> jVar13, tk0.j<com.disney.wdpro.dash.couchbase.m> jVar14, tk0.j<Optional<com.disney.wdpro.park.util.n>> jVar15, tk0.j<z70.b> jVar16, tk0.j<com.disney.wdpro.park.onetrust.l> jVar17, tk0.j<com.disney.wdpro.commons.settings.b> jVar18, tk0.j<DLRSecretConfig> jVar19, tk0.j<OppDataStorageManager> jVar20) {
        return new DLRSettingsFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19, jVar20);
    }

    public static void injectDlrSecretConfig(DLRSettingsFragment dLRSettingsFragment, DLRSecretConfig dLRSecretConfig) {
        dLRSettingsFragment.dlrSecretConfig = dLRSecretConfig;
    }

    public static void injectOppDataStorageManager(DLRSettingsFragment dLRSettingsFragment, OppDataStorageManager oppDataStorageManager) {
        dLRSettingsFragment.oppDataStorageManager = oppDataStorageManager;
    }

    @Named("OPP_MOO_APP_SETTINGS")
    public static void injectOppMooSettings(DLRSettingsFragment dLRSettingsFragment, com.disney.wdpro.commons.settings.b bVar) {
        dLRSettingsFragment.oppMooSettings = bVar;
    }

    public void injectMembers(DLRSettingsFragment dLRSettingsFragment) {
        s4.b(dLRSettingsFragment, (com.disney.wdpro.commons.settings.b) this.appSettingsProvider.get());
        s4.q(dLRSettingsFragment, (com.disney.wdpro.park.settings.u) this.secretConfigProvider.get());
        s4.d(dLRSettingsFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        s4.h(dLRSettingsFragment, (pm.a) this.disneySqliteProvider.get());
        s4.k(dLRSettingsFragment, (com.disney.wdpro.park.finder.b) this.finderConfigurationProvider.get());
        s4.l(dLRSettingsFragment, (com.disney.wdpro.facilityui.maps.r) this.mapConfigurationProvider.get());
        s4.p(dLRSettingsFragment, (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get());
        s4.e(dLRSettingsFragment, (com.disney.wdpro.park.dashboard.i) this.dashboardProvider.get());
        s4.j(dLRSettingsFragment, (FakeLocationManager) this.fakeLocationManagerProvider.get());
        s4.f(dLRSettingsFragment, (com.disney.wdpro.park.settings.f) this.dashboardSecretSettingsProvider.get());
        s4.i(dLRSettingsFragment, (com.disney.wdpro.park.helpers.d) this.eventWatcherHelperProvider.get());
        s4.c(dLRSettingsFragment, (com.disney.wdpro.park.analytics.j) this.apptentiveFeedbackHandlerProvider.get());
        s4.a(dLRSettingsFragment, (com.disney.wdpro.park.analytics.i) this.appInstanceIdProvider.get());
        s4.g(dLRSettingsFragment, (com.disney.wdpro.dash.couchbase.m) this.dbManagerProvider.get());
        s4.n(dLRSettingsFragment, (Optional) this.mapUtilsProvider.get());
        s4.m(dLRSettingsFragment, (z70.b) this.mapFeatureToggleProvider.get());
        s4.o(dLRSettingsFragment, (com.disney.wdpro.park.onetrust.l) this.oneTrustTokenApiProvider.get());
        injectOppMooSettings(dLRSettingsFragment, (com.disney.wdpro.commons.settings.b) this.oppMooSettingsProvider.get());
        injectDlrSecretConfig(dLRSettingsFragment, (DLRSecretConfig) this.dlrSecretConfigProvider.get());
        injectOppDataStorageManager(dLRSettingsFragment, (OppDataStorageManager) this.oppDataStorageManagerProvider.get());
    }
}

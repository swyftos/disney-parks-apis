package com.disney.wdpro.android.mdx.fragments;

import com.disney.wdpro.android.mdx.application.di.c5;
import com.disney.wdpro.commons.monitor.FakeLocationManager;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.opp.dine.service.manager.OppDataStorageManager;
import java.util.Optional;
import javax.inject.Named;

/* JADX INFO: loaded from: classes33.dex */
public final class y0 implements im0.b<x0> {
    private final jm0.j<com.disney.wdpro.park.analytics.i> appInstanceIdProvider;
    private final jm0.j<com.disney.wdpro.commons.settings.b> appSettingsProvider;
    private final jm0.j<com.disney.wdpro.park.analytics.j> apptentiveFeedbackHandlerProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<com.disney.wdpro.park.dashboard.i> dashboardProvider;
    private final jm0.j<com.disney.wdpro.park.settings.f> dashboardSecretSettingsProvider;
    private final jm0.j<com.disney.wdpro.dash.couchbase.m> dbManagerProvider;
    private final jm0.j<hn.a> disneySqliteProvider;
    private final jm0.j<com.disney.wdpro.park.helpers.d> eventWatcherHelperProvider;
    private final jm0.j<FakeLocationManager> fakeLocationManagerProvider;
    private final jm0.j<com.disney.wdpro.park.finder.b> finderConfigurationProvider;
    private final jm0.j<com.disney.wdpro.facilityui.maps.r> mapConfigurationProvider;
    private final jm0.j<z80.b> mapFeatureToggleProvider;
    private final jm0.j<Optional<com.disney.wdpro.park.util.n>> mapUtilsProvider;
    private final jm0.j<c5> mdxSecretConfigProvider;
    private final jm0.j<com.disney.wdpro.android.mdx.application.g> mdxSessionProvider;
    private final jm0.j<com.disney.wdpro.park.onetrust.l> oneTrustTokenApiProvider;
    private final jm0.j<OppDataStorageManager> oppDataStorageManagerProvider;
    private final jm0.j<com.disney.wdpro.commons.settings.b> oppMooSettingsProvider;
    private final jm0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;
    private final jm0.j<com.disney.wdpro.park.settings.u> secretConfigProvider;

    public static void a(x0 x0Var, c5 c5Var) {
        x0Var.mdxSecretConfig = c5Var;
    }

    public static void b(x0 x0Var, com.disney.wdpro.android.mdx.application.g gVar) {
        x0Var.mdxSession = gVar;
    }

    public static void c(x0 x0Var, OppDataStorageManager oppDataStorageManager) {
        x0Var.oppDataStorageManager = oppDataStorageManager;
    }

    @Named("OPP_MOO_APP_SETTINGS")
    public static void d(x0 x0Var, com.disney.wdpro.commons.settings.b bVar) {
        x0Var.oppMooSettings = bVar;
    }
}

package com.disney.wdpro.park.analytics;

import com.disney.wdpro.support.permissions.a0;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class h implements sk0.b<f> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<com.disney.wdpro.park.monitor.a> analyticsUserSettingsCacheProvider;
    private final tk0.j<a0> permissionsUtilProvider;

    public static void a(f fVar, com.disney.wdpro.analytics.k kVar) {
        fVar.analyticsHelper = kVar;
    }

    public static void b(f fVar, com.disney.wdpro.park.monitor.a aVar) {
        fVar.analyticsUserSettingsCache = aVar;
    }

    public static void c(f fVar, a0 a0Var) {
        fVar.permissionsUtil = a0Var;
    }
}

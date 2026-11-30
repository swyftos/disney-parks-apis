package com.disney.wdpro.dine.util;

import android.content.Context;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineCrashHelper_Factory implements tk0.e<DineCrashHelper> {
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<Context> contextProvider;
    private final j<o> crashHelperProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<x> timeProvider;

    private DineCrashHelper_Factory(j<o> jVar, j<RemoteConfiguration> jVar2, j<com.disney.wdpro.commons.utils.a> jVar3, j<x> jVar4, j<Context> jVar5) {
        this.crashHelperProvider = jVar;
        this.remoteConfigurationProvider = jVar2;
        this.appVersionUtilsProvider = jVar3;
        this.timeProvider = jVar4;
        this.contextProvider = jVar5;
    }

    public static DineCrashHelper_Factory create(j<o> jVar, j<RemoteConfiguration> jVar2, j<com.disney.wdpro.commons.utils.a> jVar3, j<x> jVar4, j<Context> jVar5) {
        return new DineCrashHelper_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static DineCrashHelper newInstance(o oVar, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, x xVar, Context context) {
        return new DineCrashHelper(oVar, remoteConfiguration, aVar, xVar, context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DineCrashHelper m592get() {
        return newInstance((o) this.crashHelperProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (x) this.timeProvider.get(), (Context) this.contextProvider.get());
    }
}

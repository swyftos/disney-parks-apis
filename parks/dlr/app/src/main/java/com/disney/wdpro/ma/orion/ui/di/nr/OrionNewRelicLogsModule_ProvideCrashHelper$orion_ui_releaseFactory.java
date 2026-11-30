package com.disney.wdpro.ma.orion.ui.di.nr;

import android.content.Context;
import com.disney.wdpro.analytics.p;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.ma.coroutines.MADispatchers;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionNewRelicLogsModule_ProvideCrashHelper$orion_ui_releaseFactory implements e<p> {
    private final j<Context> contextProvider;
    private final j<MADispatchers> maDispatchersProvider;
    private final OrionNewRelicLogsModule module;
    private final j<n> parkAppConfigProvider;

    private OrionNewRelicLogsModule_ProvideCrashHelper$orion_ui_releaseFactory(OrionNewRelicLogsModule orionNewRelicLogsModule, j<n> jVar, j<MADispatchers> jVar2, j<Context> jVar3) {
        this.module = orionNewRelicLogsModule;
        this.parkAppConfigProvider = jVar;
        this.maDispatchersProvider = jVar2;
        this.contextProvider = jVar3;
    }

    public static OrionNewRelicLogsModule_ProvideCrashHelper$orion_ui_releaseFactory create(OrionNewRelicLogsModule orionNewRelicLogsModule, j<n> jVar, j<MADispatchers> jVar2, j<Context> jVar3) {
        return new OrionNewRelicLogsModule_ProvideCrashHelper$orion_ui_releaseFactory(orionNewRelicLogsModule, jVar, jVar2, jVar3);
    }

    public static p provideCrashHelper$orion_ui_release(OrionNewRelicLogsModule orionNewRelicLogsModule, n nVar, MADispatchers mADispatchers, Context context) {
        return (p) i.e(orionNewRelicLogsModule.provideCrashHelper$orion_ui_release(nVar, mADispatchers, context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public p m220get() {
        return provideCrashHelper$orion_ui_release(this.module, (n) this.parkAppConfigProvider.get(), (MADispatchers) this.maDispatchersProvider.get(), (Context) this.contextProvider.get());
    }
}

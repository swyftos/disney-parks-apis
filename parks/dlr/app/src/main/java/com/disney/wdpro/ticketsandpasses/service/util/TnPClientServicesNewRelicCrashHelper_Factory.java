package com.disney.wdpro.ticketsandpasses.service.util;

import com.disney.wdpro.analytics.o;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public final class TnPClientServicesNewRelicCrashHelper_Factory implements e<TnPClientServicesNewRelicCrashHelper> {
    private final j<o> crashHelperProvider;

    private TnPClientServicesNewRelicCrashHelper_Factory(j<o> jVar) {
        this.crashHelperProvider = jVar;
    }

    public static TnPClientServicesNewRelicCrashHelper_Factory create(j<o> jVar) {
        return new TnPClientServicesNewRelicCrashHelper_Factory(jVar);
    }

    public static TnPClientServicesNewRelicCrashHelper newInstance(o oVar) {
        return new TnPClientServicesNewRelicCrashHelper(oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TnPClientServicesNewRelicCrashHelper m64get() {
        return newInstance((o) this.crashHelperProvider.get());
    }
}

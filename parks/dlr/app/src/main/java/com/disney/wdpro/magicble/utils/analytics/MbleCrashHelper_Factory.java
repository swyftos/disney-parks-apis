package com.disney.wdpro.magicble.utils.analytics;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.magicble.common.config.MbleConfigProvider;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
public final class MbleCrashHelper_Factory implements e<MbleCrashHelper> {
    private final j<MbleConfigProvider> configProvider;
    private final j<o> crashHelperProvider;

    private MbleCrashHelper_Factory(j<o> jVar, j<MbleConfigProvider> jVar2) {
        this.crashHelperProvider = jVar;
        this.configProvider = jVar2;
    }

    public static MbleCrashHelper_Factory create(j<o> jVar, j<MbleConfigProvider> jVar2) {
        return new MbleCrashHelper_Factory(jVar, jVar2);
    }

    public static MbleCrashHelper newInstance(o oVar, MbleConfigProvider mbleConfigProvider) {
        return new MbleCrashHelper(oVar, mbleConfigProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MbleCrashHelper m37get() {
        return newInstance((o) this.crashHelperProvider.get(), (MbleConfigProvider) this.configProvider.get());
    }
}

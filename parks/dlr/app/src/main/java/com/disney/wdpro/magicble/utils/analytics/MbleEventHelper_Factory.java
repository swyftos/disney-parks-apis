package com.disney.wdpro.magicble.utils.analytics;

import android.content.Context;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.magicble.common.config.MbleConfigProvider;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
public final class MbleEventHelper_Factory implements e<MbleEventHelper> {
    private final j<MbleConfigProvider> configProvider;
    private final j<Context> contextProvider;
    private final j<o> crashHelperProvider;
    private final j<l> httpApiClientProvider;

    private MbleEventHelper_Factory(j<o> jVar, j<Context> jVar2, j<MbleConfigProvider> jVar3, j<l> jVar4) {
        this.crashHelperProvider = jVar;
        this.contextProvider = jVar2;
        this.configProvider = jVar3;
        this.httpApiClientProvider = jVar4;
    }

    public static MbleEventHelper_Factory create(j<o> jVar, j<Context> jVar2, j<MbleConfigProvider> jVar3, j<l> jVar4) {
        return new MbleEventHelper_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static MbleEventHelper newInstance(o oVar, Context context, MbleConfigProvider mbleConfigProvider, l lVar) {
        return new MbleEventHelper(oVar, context, mbleConfigProvider, lVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MbleEventHelper m38get() {
        return newInstance((o) this.crashHelperProvider.get(), (Context) this.contextProvider.get(), (MbleConfigProvider) this.configProvider.get(), (l) this.httpApiClientProvider.get());
    }
}

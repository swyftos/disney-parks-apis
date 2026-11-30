package com.disney.wdpro.opp.dine.data.services.util;

import android.content.Context;
import com.disney.wdpro.analytics.o;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OppServicesCrashHelper_Factory implements e<OppServicesCrashHelper> {
    private final j<Context> contextProvider;
    private final j<o> crashHelperProvider;

    private OppServicesCrashHelper_Factory(j<o> jVar, j<Context> jVar2) {
        this.crashHelperProvider = jVar;
        this.contextProvider = jVar2;
    }

    public static OppServicesCrashHelper_Factory create(j<o> jVar, j<Context> jVar2) {
        return new OppServicesCrashHelper_Factory(jVar, jVar2);
    }

    public static OppServicesCrashHelper newInstance(o oVar, Context context) {
        return new OppServicesCrashHelper(oVar, context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OppServicesCrashHelper m1012get() {
        return newInstance((o) this.crashHelperProvider.get(), (Context) this.contextProvider.get());
    }
}

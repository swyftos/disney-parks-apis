package com.disney.wdpro.opp.dine.common.crash_helper;

import android.content.Context;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes16.dex */
public final class OppCrashHelperResourceWrapper_Factory implements e<OppCrashHelperResourceWrapper> {
    private final j<Context> contextProvider;

    private OppCrashHelperResourceWrapper_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static OppCrashHelperResourceWrapper_Factory create(j<Context> jVar) {
        return new OppCrashHelperResourceWrapper_Factory(jVar);
    }

    public static OppCrashHelperResourceWrapper newInstance(Context context) {
        return new OppCrashHelperResourceWrapper(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OppCrashHelperResourceWrapper m45get() {
        return newInstance((Context) this.contextProvider.get());
    }
}

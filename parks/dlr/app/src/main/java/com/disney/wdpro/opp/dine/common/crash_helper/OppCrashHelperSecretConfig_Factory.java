package com.disney.wdpro.opp.dine.common.crash_helper;

import android.content.Context;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public final class OppCrashHelperSecretConfig_Factory implements e<OppCrashHelperSecretConfig> {
    private final j<Context> contextProvider;

    private OppCrashHelperSecretConfig_Factory(j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static OppCrashHelperSecretConfig_Factory create(j<Context> jVar) {
        return new OppCrashHelperSecretConfig_Factory(jVar);
    }

    public static OppCrashHelperSecretConfig newInstance(Context context) {
        return new OppCrashHelperSecretConfig(context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OppCrashHelperSecretConfig m46get() {
        return newInstance((Context) this.contextProvider.get());
    }
}

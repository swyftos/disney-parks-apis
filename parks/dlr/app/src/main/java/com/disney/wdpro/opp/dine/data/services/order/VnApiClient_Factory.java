package com.disney.wdpro.opp.dine.data.services.order;

import com.disney.wdpro.opp.dine.data.services.util.OppServicesCrashHelper;
import com.google.gson.Gson;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class VnApiClient_Factory implements e<VnApiClient> {
    private final j<OppServicesCrashHelper> crashHelperProvider;
    private final j<Gson> gsonProvider;

    private VnApiClient_Factory(j<Gson> jVar, j<OppServicesCrashHelper> jVar2) {
        this.gsonProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static VnApiClient_Factory create(j<Gson> jVar, j<OppServicesCrashHelper> jVar2) {
        return new VnApiClient_Factory(jVar, jVar2);
    }

    public static VnApiClient newInstance(Gson gson, OppServicesCrashHelper oppServicesCrashHelper) {
        return new VnApiClient(gson, oppServicesCrashHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public VnApiClient m1009get() {
        return newInstance((Gson) this.gsonProvider.get(), (OppServicesCrashHelper) this.crashHelperProvider.get());
    }
}

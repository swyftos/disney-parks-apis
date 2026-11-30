package com.disney.wdpro.eservices_ui.olci.utils;

import com.disney.wdpro.analytics.o;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class OlciNewRelicUtils_Factory implements e<OlciNewRelicUtils> {
    private final j<o> crashHelperProvider;

    private OlciNewRelicUtils_Factory(j<o> jVar) {
        this.crashHelperProvider = jVar;
    }

    public static OlciNewRelicUtils_Factory create(j<o> jVar) {
        return new OlciNewRelicUtils_Factory(jVar);
    }

    public static OlciNewRelicUtils newInstance(o oVar) {
        return new OlciNewRelicUtils(oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OlciNewRelicUtils m358get() {
        return newInstance((o) this.crashHelperProvider.get());
    }
}

package com.disney.wdpro.ma.orion.cms.dynamicdata.hub;

import com.disney.wdpro.analytics.o;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionHubScreenContentMapper_Factory implements e<OrionHubScreenContentMapper> {
    private final j<o> crashHelperProvider;

    private OrionHubScreenContentMapper_Factory(j<o> jVar) {
        this.crashHelperProvider = jVar;
    }

    public static OrionHubScreenContentMapper_Factory create(j<o> jVar) {
        return new OrionHubScreenContentMapper_Factory(jVar);
    }

    public static OrionHubScreenContentMapper newInstance(o oVar) {
        return new OrionHubScreenContentMapper(oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionHubScreenContentMapper m187get() {
        return newInstance((o) this.crashHelperProvider.get());
    }
}

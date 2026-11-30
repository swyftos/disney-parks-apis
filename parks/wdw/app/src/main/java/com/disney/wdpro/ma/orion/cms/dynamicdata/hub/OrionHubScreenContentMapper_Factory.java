package com.disney.wdpro.ma.orion.cms.dynamicdata.hub;

import com.disney.wdpro.analytics.o;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes9.dex */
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
    public OrionHubScreenContentMapper m185get() {
        return newInstance((o) this.crashHelperProvider.get());
    }
}

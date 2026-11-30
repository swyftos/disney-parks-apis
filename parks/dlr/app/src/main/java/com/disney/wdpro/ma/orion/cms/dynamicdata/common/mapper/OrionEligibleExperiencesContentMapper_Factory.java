package com.disney.wdpro.ma.orion.cms.dynamicdata.common.mapper;

import com.disney.wdpro.analytics.o;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionEligibleExperiencesContentMapper_Factory implements e<OrionEligibleExperiencesContentMapper> {
    private final j<o> crashHelperProvider;

    private OrionEligibleExperiencesContentMapper_Factory(j<o> jVar) {
        this.crashHelperProvider = jVar;
    }

    public static OrionEligibleExperiencesContentMapper_Factory create(j<o> jVar) {
        return new OrionEligibleExperiencesContentMapper_Factory(jVar);
    }

    public static OrionEligibleExperiencesContentMapper newInstance(o oVar) {
        return new OrionEligibleExperiencesContentMapper(oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionEligibleExperiencesContentMapper m22get() {
        return newInstance((o) this.crashHelperProvider.get());
    }
}

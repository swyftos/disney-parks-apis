package com.disney.wdpro.ma.orion.ui.party.confirm.v1.common;

import com.disney.wdpro.analytics.o;
import tk0.e;
import tk0.j;
import yn.l;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionDefaultPartyExperienceInfoFactory_Factory implements e<OrionDefaultPartyExperienceInfoFactory> {
    private final j<o> crashHelperProvider;
    private final j<l> facilityRepositoryProvider;

    private OrionDefaultPartyExperienceInfoFactory_Factory(j<l> jVar, j<o> jVar2) {
        this.facilityRepositoryProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static OrionDefaultPartyExperienceInfoFactory_Factory create(j<l> jVar, j<o> jVar2) {
        return new OrionDefaultPartyExperienceInfoFactory_Factory(jVar, jVar2);
    }

    public static OrionDefaultPartyExperienceInfoFactory newInstance(l lVar, o oVar) {
        return new OrionDefaultPartyExperienceInfoFactory(lVar, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionDefaultPartyExperienceInfoFactory m676get() {
        return newInstance((l) this.facilityRepositoryProvider.get(), (o) this.crashHelperProvider.get());
    }
}

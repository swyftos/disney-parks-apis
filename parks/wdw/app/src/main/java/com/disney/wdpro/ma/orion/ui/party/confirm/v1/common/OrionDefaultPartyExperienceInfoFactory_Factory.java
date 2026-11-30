package com.disney.wdpro.ma.orion.ui.party.confirm.v1.common;

import com.disney.wdpro.analytics.o;
import jm0.e;
import jm0.j;
import oo.m;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionDefaultPartyExperienceInfoFactory_Factory implements e<OrionDefaultPartyExperienceInfoFactory> {
    private final j<o> crashHelperProvider;
    private final j<m> facilityRepositoryProvider;

    private OrionDefaultPartyExperienceInfoFactory_Factory(j<m> jVar, j<o> jVar2) {
        this.facilityRepositoryProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static OrionDefaultPartyExperienceInfoFactory_Factory create(j<m> jVar, j<o> jVar2) {
        return new OrionDefaultPartyExperienceInfoFactory_Factory(jVar, jVar2);
    }

    public static OrionDefaultPartyExperienceInfoFactory newInstance(m mVar, o oVar) {
        return new OrionDefaultPartyExperienceInfoFactory(mVar, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionDefaultPartyExperienceInfoFactory m676get() {
        return newInstance((m) this.facilityRepositoryProvider.get(), (o) this.crashHelperProvider.get());
    }
}

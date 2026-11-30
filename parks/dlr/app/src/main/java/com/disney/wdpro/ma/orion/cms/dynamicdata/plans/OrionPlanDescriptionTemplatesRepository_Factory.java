package com.disney.wdpro.ma.orion.cms.dynamicdata.plans;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionPlanDescriptionTemplatesRepository_Factory implements e<OrionPlanDescriptionTemplatesRepository> {
    private final j<MagicAccessDynamicData<OrionCMSDocument>> dynamicDataProvider;

    private OrionPlanDescriptionTemplatesRepository_Factory(j<MagicAccessDynamicData<OrionCMSDocument>> jVar) {
        this.dynamicDataProvider = jVar;
    }

    public static OrionPlanDescriptionTemplatesRepository_Factory create(j<MagicAccessDynamicData<OrionCMSDocument>> jVar) {
        return new OrionPlanDescriptionTemplatesRepository_Factory(jVar);
    }

    public static OrionPlanDescriptionTemplatesRepository newInstance(MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData) {
        return new OrionPlanDescriptionTemplatesRepository(magicAccessDynamicData);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPlanDescriptionTemplatesRepository m216get() {
        return newInstance((MagicAccessDynamicData) this.dynamicDataProvider.get());
    }
}

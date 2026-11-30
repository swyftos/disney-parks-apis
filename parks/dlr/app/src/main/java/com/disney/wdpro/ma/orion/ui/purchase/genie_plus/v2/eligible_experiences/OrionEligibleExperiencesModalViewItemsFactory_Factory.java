package com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionEligibleExperiencesModalViewItemsFactory_Factory implements e<OrionEligibleExperiencesModalViewItemsFactory> {
    private final j<o> crashHelperProvider;
    private final j<MagicAccessDynamicData<OrionCMSDocument>> dynamicDataProvider;

    private OrionEligibleExperiencesModalViewItemsFactory_Factory(j<o> jVar, j<MagicAccessDynamicData<OrionCMSDocument>> jVar2) {
        this.crashHelperProvider = jVar;
        this.dynamicDataProvider = jVar2;
    }

    public static OrionEligibleExperiencesModalViewItemsFactory_Factory create(j<o> jVar, j<MagicAccessDynamicData<OrionCMSDocument>> jVar2) {
        return new OrionEligibleExperiencesModalViewItemsFactory_Factory(jVar, jVar2);
    }

    public static OrionEligibleExperiencesModalViewItemsFactory newInstance(o oVar, MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData) {
        return new OrionEligibleExperiencesModalViewItemsFactory(oVar, magicAccessDynamicData);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionEligibleExperiencesModalViewItemsFactory m749get() {
        return newInstance((o) this.crashHelperProvider.get(), (MagicAccessDynamicData) this.dynamicDataProvider.get());
    }
}

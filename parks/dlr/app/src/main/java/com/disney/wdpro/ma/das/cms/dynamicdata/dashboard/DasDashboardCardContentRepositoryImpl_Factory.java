package com.disney.wdpro.ma.das.cms.dynamicdata.dashboard;

import com.disney.wdpro.ma.das.cms.dynamicdata.DasCMSDocument;
import com.disney.wdpro.ma.das.cms.dynamicdata.DasDetailMainDocument;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class DasDashboardCardContentRepositoryImpl_Factory implements e<DasDashboardCardContentRepositoryImpl> {
    private final j<MagicAccessDynamicData<DasCMSDocument>> dasMainDynamicDataProvider;
    private final j<MagicAccessDynamicData<DasDetailMainDocument>> detailMainDynamicDataProvider;

    private DasDashboardCardContentRepositoryImpl_Factory(j<MagicAccessDynamicData<DasCMSDocument>> jVar, j<MagicAccessDynamicData<DasDetailMainDocument>> jVar2) {
        this.dasMainDynamicDataProvider = jVar;
        this.detailMainDynamicDataProvider = jVar2;
    }

    public static DasDashboardCardContentRepositoryImpl_Factory create(j<MagicAccessDynamicData<DasCMSDocument>> jVar, j<MagicAccessDynamicData<DasDetailMainDocument>> jVar2) {
        return new DasDashboardCardContentRepositoryImpl_Factory(jVar, jVar2);
    }

    public static DasDashboardCardContentRepositoryImpl newInstance(MagicAccessDynamicData<DasCMSDocument> magicAccessDynamicData, MagicAccessDynamicData<DasDetailMainDocument> magicAccessDynamicData2) {
        return new DasDashboardCardContentRepositoryImpl(magicAccessDynamicData, magicAccessDynamicData2);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasDashboardCardContentRepositoryImpl m212get() {
        return newInstance((MagicAccessDynamicData) this.dasMainDynamicDataProvider.get(), (MagicAccessDynamicData) this.detailMainDynamicDataProvider.get());
    }
}

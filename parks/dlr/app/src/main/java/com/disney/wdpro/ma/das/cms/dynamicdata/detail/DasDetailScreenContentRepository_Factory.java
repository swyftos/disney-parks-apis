package com.disney.wdpro.ma.das.cms.dynamicdata.detail;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.das.cms.dynamicdata.DasCMSDocument;
import com.disney.wdpro.ma.das.cms.dynamicdata.DasDetailMainDocument;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class DasDetailScreenContentRepository_Factory implements e<DasDetailScreenContentRepository> {
    private final j<o> crashHelperProvider;
    private final j<MagicAccessDynamicData<DasCMSDocument>> dasMainDynamicDataProvider;
    private final j<MagicAccessDynamicData<DasDetailMainDocument>> detailMainDynamicDataProvider;

    private DasDetailScreenContentRepository_Factory(j<MagicAccessDynamicData<DasCMSDocument>> jVar, j<MagicAccessDynamicData<DasDetailMainDocument>> jVar2, j<o> jVar3) {
        this.dasMainDynamicDataProvider = jVar;
        this.detailMainDynamicDataProvider = jVar2;
        this.crashHelperProvider = jVar3;
    }

    public static DasDetailScreenContentRepository_Factory create(j<MagicAccessDynamicData<DasCMSDocument>> jVar, j<MagicAccessDynamicData<DasDetailMainDocument>> jVar2, j<o> jVar3) {
        return new DasDetailScreenContentRepository_Factory(jVar, jVar2, jVar3);
    }

    public static DasDetailScreenContentRepository newInstance(MagicAccessDynamicData<DasCMSDocument> magicAccessDynamicData, MagicAccessDynamicData<DasDetailMainDocument> magicAccessDynamicData2, o oVar) {
        return new DasDetailScreenContentRepository(magicAccessDynamicData, magicAccessDynamicData2, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasDetailScreenContentRepository m213get() {
        return newInstance((MagicAccessDynamicData) this.dasMainDynamicDataProvider.get(), (MagicAccessDynamicData) this.detailMainDynamicDataProvider.get(), (o) this.crashHelperProvider.get());
    }
}

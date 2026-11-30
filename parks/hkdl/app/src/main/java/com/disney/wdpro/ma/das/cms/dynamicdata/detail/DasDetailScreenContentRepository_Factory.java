package com.disney.wdpro.ma.das.cms.dynamicdata.detail;

import com.disney.wdpro.ma.das.cms.dynamicdata.DasCMSDocument;
import com.disney.wdpro.ma.das.cms.dynamicdata.DasDetailMainDocument;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import dl0.e;
import dl0.j;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
public final class DasDetailScreenContentRepository_Factory implements e<DasDetailScreenContentRepository> {
    private final j<n> crashHelperProvider;
    private final j<MagicAccessDynamicData<DasCMSDocument>> dasMainDynamicDataProvider;
    private final j<MagicAccessDynamicData<DasDetailMainDocument>> detailMainDynamicDataProvider;

    private DasDetailScreenContentRepository_Factory(j<MagicAccessDynamicData<DasCMSDocument>> jVar, j<MagicAccessDynamicData<DasDetailMainDocument>> jVar2, j<n> jVar3) {
        this.dasMainDynamicDataProvider = jVar;
        this.detailMainDynamicDataProvider = jVar2;
        this.crashHelperProvider = jVar3;
    }

    public static DasDetailScreenContentRepository_Factory create(j<MagicAccessDynamicData<DasCMSDocument>> jVar, j<MagicAccessDynamicData<DasDetailMainDocument>> jVar2, j<n> jVar3) {
        return new DasDetailScreenContentRepository_Factory(jVar, jVar2, jVar3);
    }

    public static DasDetailScreenContentRepository newInstance(MagicAccessDynamicData<DasCMSDocument> magicAccessDynamicData, MagicAccessDynamicData<DasDetailMainDocument> magicAccessDynamicData2, n nVar) {
        return new DasDetailScreenContentRepository(magicAccessDynamicData, magicAccessDynamicData2, nVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasDetailScreenContentRepository m16get() {
        return newInstance((MagicAccessDynamicData) this.dasMainDynamicDataProvider.get(), (MagicAccessDynamicData) this.detailMainDynamicDataProvider.get(), (n) this.crashHelperProvider.get());
    }
}

package com.disney.wdpro.ma.orion.cms.dynamicdata.common;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.configuration.OrionRawCmsConfiguration;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionCommonContentRepositoryImpl_Factory implements e<OrionCommonContentRepositoryImpl> {
    private final j<MagicAccessDynamicData<OrionRawCmsConfiguration>> configDaoProvider;
    private final j<MagicAccessDynamicData<OrionCMSDocument>> documentDaoProvider;

    private OrionCommonContentRepositoryImpl_Factory(j<MagicAccessDynamicData<OrionCMSDocument>> jVar, j<MagicAccessDynamicData<OrionRawCmsConfiguration>> jVar2) {
        this.documentDaoProvider = jVar;
        this.configDaoProvider = jVar2;
    }

    public static OrionCommonContentRepositoryImpl_Factory create(j<MagicAccessDynamicData<OrionCMSDocument>> jVar, j<MagicAccessDynamicData<OrionRawCmsConfiguration>> jVar2) {
        return new OrionCommonContentRepositoryImpl_Factory(jVar, jVar2);
    }

    public static OrionCommonContentRepositoryImpl newInstance(MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData, MagicAccessDynamicData<OrionRawCmsConfiguration> magicAccessDynamicData2) {
        return new OrionCommonContentRepositoryImpl(magicAccessDynamicData, magicAccessDynamicData2);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionCommonContentRepositoryImpl m4get() {
        return newInstance((MagicAccessDynamicData) this.documentDaoProvider.get(), (MagicAccessDynamicData) this.configDaoProvider.get());
    }
}

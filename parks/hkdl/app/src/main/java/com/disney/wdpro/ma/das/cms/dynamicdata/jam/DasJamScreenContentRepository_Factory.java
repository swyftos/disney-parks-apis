package com.disney.wdpro.ma.das.cms.dynamicdata.jam;

import com.disney.wdpro.ma.das.cms.dynamicdata.DasCMSDocument;
import com.disney.wdpro.ma.das.cms.dynamicdata.JamDocument;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import dl0.e;
import dl0.j;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
public final class DasJamScreenContentRepository_Factory implements e<DasJamScreenContentRepository> {
    private final j<n> crashHelperProvider;
    private final j<MagicAccessDynamicData<DasCMSDocument>> dynamicDataDaoProvider;
    private final j<ModelMapper<JamDocument, DasJamScreenContent>> mapperProvider;

    private DasJamScreenContentRepository_Factory(j<MagicAccessDynamicData<DasCMSDocument>> jVar, j<ModelMapper<JamDocument, DasJamScreenContent>> jVar2, j<n> jVar3) {
        this.dynamicDataDaoProvider = jVar;
        this.mapperProvider = jVar2;
        this.crashHelperProvider = jVar3;
    }

    public static DasJamScreenContentRepository_Factory create(j<MagicAccessDynamicData<DasCMSDocument>> jVar, j<ModelMapper<JamDocument, DasJamScreenContent>> jVar2, j<n> jVar3) {
        return new DasJamScreenContentRepository_Factory(jVar, jVar2, jVar3);
    }

    public static DasJamScreenContentRepository newInstance(MagicAccessDynamicData<DasCMSDocument> magicAccessDynamicData, ModelMapper<JamDocument, DasJamScreenContent> modelMapper, n nVar) {
        return new DasJamScreenContentRepository(magicAccessDynamicData, modelMapper, nVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasJamScreenContentRepository m41get() {
        return newInstance((MagicAccessDynamicData) this.dynamicDataDaoProvider.get(), (ModelMapper) this.mapperProvider.get(), (n) this.crashHelperProvider.get());
    }
}

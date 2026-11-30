package com.disney.wdpro.ma.das.cms.dynamicdata.jam;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.das.cms.dynamicdata.DasCMSDocument;
import com.disney.wdpro.ma.das.cms.dynamicdata.JamDocument;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class DasJamScreenContentRepository_Factory implements e<DasJamScreenContentRepository> {
    private final j<o> crashHelperProvider;
    private final j<MagicAccessDynamicData<DasCMSDocument>> dynamicDataDaoProvider;
    private final j<ModelMapper<JamDocument, DasJamScreenContent>> mapperProvider;

    private DasJamScreenContentRepository_Factory(j<MagicAccessDynamicData<DasCMSDocument>> jVar, j<ModelMapper<JamDocument, DasJamScreenContent>> jVar2, j<o> jVar3) {
        this.dynamicDataDaoProvider = jVar;
        this.mapperProvider = jVar2;
        this.crashHelperProvider = jVar3;
    }

    public static DasJamScreenContentRepository_Factory create(j<MagicAccessDynamicData<DasCMSDocument>> jVar, j<ModelMapper<JamDocument, DasJamScreenContent>> jVar2, j<o> jVar3) {
        return new DasJamScreenContentRepository_Factory(jVar, jVar2, jVar3);
    }

    public static DasJamScreenContentRepository newInstance(MagicAccessDynamicData<DasCMSDocument> magicAccessDynamicData, ModelMapper<JamDocument, DasJamScreenContent> modelMapper, o oVar) {
        return new DasJamScreenContentRepository(magicAccessDynamicData, modelMapper, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasJamScreenContentRepository m238get() {
        return newInstance((MagicAccessDynamicData) this.dynamicDataDaoProvider.get(), (ModelMapper) this.mapperProvider.get(), (o) this.crashHelperProvider.get());
    }
}

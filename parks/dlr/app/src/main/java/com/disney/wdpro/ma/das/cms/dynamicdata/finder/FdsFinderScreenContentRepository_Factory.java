package com.disney.wdpro.ma.das.cms.dynamicdata.finder;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.das.cms.dynamicdata.DasCMSDocument;
import com.disney.wdpro.ma.das.cms.dynamicdata.FdsFinder;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class FdsFinderScreenContentRepository_Factory implements e<FdsFinderScreenContentRepository> {
    private final j<o> crashHelperProvider;
    private final j<MagicAccessDynamicData<DasCMSDocument>> dynamicDataDaoProvider;
    private final j<ModelMapper<FdsFinder, FdsFinderScreenContent>> mapperProvider;

    private FdsFinderScreenContentRepository_Factory(j<MagicAccessDynamicData<DasCMSDocument>> jVar, j<ModelMapper<FdsFinder, FdsFinderScreenContent>> jVar2, j<o> jVar3) {
        this.dynamicDataDaoProvider = jVar;
        this.mapperProvider = jVar2;
        this.crashHelperProvider = jVar3;
    }

    public static FdsFinderScreenContentRepository_Factory create(j<MagicAccessDynamicData<DasCMSDocument>> jVar, j<ModelMapper<FdsFinder, FdsFinderScreenContent>> jVar2, j<o> jVar3) {
        return new FdsFinderScreenContentRepository_Factory(jVar, jVar2, jVar3);
    }

    public static FdsFinderScreenContentRepository newInstance(MagicAccessDynamicData<DasCMSDocument> magicAccessDynamicData, ModelMapper<FdsFinder, FdsFinderScreenContent> modelMapper, o oVar) {
        return new FdsFinderScreenContentRepository(magicAccessDynamicData, modelMapper, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public FdsFinderScreenContentRepository m236get() {
        return newInstance((MagicAccessDynamicData) this.dynamicDataDaoProvider.get(), (ModelMapper) this.mapperProvider.get(), (o) this.crashHelperProvider.get());
    }
}

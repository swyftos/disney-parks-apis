package com.disney.wdpro.ma.orion.cms.dynamicdata.jam;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionJamDocument;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionJamContentRepositoryImpl_Factory implements e<OrionJamContentRepositoryImpl> {
    private final j<o> crashHelperProvider;
    private final j<MagicAccessDynamicData<OrionCMSDocument>> dynamicDataProvider;
    private final j<ModelMapper<OrionJamDocument, OrionJamContent>> mapperProvider;

    private OrionJamContentRepositoryImpl_Factory(j<MagicAccessDynamicData<OrionCMSDocument>> jVar, j<ModelMapper<OrionJamDocument, OrionJamContent>> jVar2, j<o> jVar3) {
        this.dynamicDataProvider = jVar;
        this.mapperProvider = jVar2;
        this.crashHelperProvider = jVar3;
    }

    public static OrionJamContentRepositoryImpl_Factory create(j<MagicAccessDynamicData<OrionCMSDocument>> jVar, j<ModelMapper<OrionJamDocument, OrionJamContent>> jVar2, j<o> jVar3) {
        return new OrionJamContentRepositoryImpl_Factory(jVar, jVar2, jVar3);
    }

    public static OrionJamContentRepositoryImpl newInstance(MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData, ModelMapper<OrionJamDocument, OrionJamContent> modelMapper, o oVar) {
        return new OrionJamContentRepositoryImpl(magicAccessDynamicData, modelMapper, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionJamContentRepositoryImpl m191get() {
        return newInstance((MagicAccessDynamicData) this.dynamicDataProvider.get(), (ModelMapper) this.mapperProvider.get(), (o) this.crashHelperProvider.get());
    }
}

package com.disney.wdpro.mmdp.data.repositories.content.manage;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.mmdp.data.dynamic_data.MmdpDynamicData;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDocument;
import com.disney.wdpro.mmdp.data.model.content.MmdpManagePassesScreenContent;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpManagePassesContentCachedRepository_Factory implements e<MmdpManagePassesContentCachedRepository> {
    private final j<MmdpDynamicData<MmdpCMSDocument>> dynamicDataProvider;
    private final j<ModelMapper<MmdpManagePassesDynamicContent, MmdpManagePassesScreenContent>> mapperProvider;

    private MmdpManagePassesContentCachedRepository_Factory(j<MmdpDynamicData<MmdpCMSDocument>> jVar, j<ModelMapper<MmdpManagePassesDynamicContent, MmdpManagePassesScreenContent>> jVar2) {
        this.dynamicDataProvider = jVar;
        this.mapperProvider = jVar2;
    }

    public static MmdpManagePassesContentCachedRepository_Factory create(j<MmdpDynamicData<MmdpCMSDocument>> jVar, j<ModelMapper<MmdpManagePassesDynamicContent, MmdpManagePassesScreenContent>> jVar2) {
        return new MmdpManagePassesContentCachedRepository_Factory(jVar, jVar2);
    }

    public static MmdpManagePassesContentCachedRepository newInstance(MmdpDynamicData<MmdpCMSDocument> mmdpDynamicData, ModelMapper<MmdpManagePassesDynamicContent, MmdpManagePassesScreenContent> modelMapper) {
        return new MmdpManagePassesContentCachedRepository(mmdpDynamicData, modelMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MmdpManagePassesContentCachedRepository m93get() {
        return newInstance((MmdpDynamicData) this.dynamicDataProvider.get(), (ModelMapper) this.mapperProvider.get());
    }
}

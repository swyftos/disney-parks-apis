package com.disney.wdpro.ma.orion.cms.dynamicdata.common.styles.di;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import com.disney.wdpro.ma.support.couchbase_styles.MATextStylesContentRepository;
import com.disney.wdpro.ma.support.couchbase_styles.model.MATextStyle;
import com.disney.wdpro.ma.support.couchbase_styles.model.raw.MARawStylesContent;
import com.disney.wdpro.ma.support.couchbase_styles.model.raw.MARawTextStyle;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionCmsStylesModule_ProvideCmsTextStylesRepositoryFactory implements e<MATextStylesContentRepository> {
    private final j<ModelMapper<MARawTextStyle, MATextStyle>> mapperProvider;
    private final OrionCmsStylesModule module;
    private final j<MagicAccessDynamicData<MARawStylesContent>> stylesDynamicDataDAOProvider;

    private OrionCmsStylesModule_ProvideCmsTextStylesRepositoryFactory(OrionCmsStylesModule orionCmsStylesModule, j<MagicAccessDynamicData<MARawStylesContent>> jVar, j<ModelMapper<MARawTextStyle, MATextStyle>> jVar2) {
        this.module = orionCmsStylesModule;
        this.stylesDynamicDataDAOProvider = jVar;
        this.mapperProvider = jVar2;
    }

    public static OrionCmsStylesModule_ProvideCmsTextStylesRepositoryFactory create(OrionCmsStylesModule orionCmsStylesModule, j<MagicAccessDynamicData<MARawStylesContent>> jVar, j<ModelMapper<MARawTextStyle, MATextStyle>> jVar2) {
        return new OrionCmsStylesModule_ProvideCmsTextStylesRepositoryFactory(orionCmsStylesModule, jVar, jVar2);
    }

    public static MATextStylesContentRepository provideCmsTextStylesRepository(OrionCmsStylesModule orionCmsStylesModule, MagicAccessDynamicData<MARawStylesContent> magicAccessDynamicData, ModelMapper<MARawTextStyle, MATextStyle> modelMapper) {
        return (MATextStylesContentRepository) i.e(orionCmsStylesModule.provideCmsTextStylesRepository(magicAccessDynamicData, modelMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MATextStylesContentRepository m30get() {
        return provideCmsTextStylesRepository(this.module, (MagicAccessDynamicData) this.stylesDynamicDataDAOProvider.get(), (ModelMapper) this.mapperProvider.get());
    }
}

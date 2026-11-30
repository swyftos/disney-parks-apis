package com.disney.wdpro.ma.orion.cms.dynamicdata.select_time;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCmsTextWithIcon;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionTextWithIcon;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class OrionSelectTimeMapper_Factory implements e<OrionSelectTimeMapper> {
    private final j<ModelMapper<OrionCmsTextWithIcon, OrionTextWithIcon>> assetTypeMapperProvider;
    private final j<o> crashHelperProvider;

    private OrionSelectTimeMapper_Factory(j<o> jVar, j<ModelMapper<OrionCmsTextWithIcon, OrionTextWithIcon>> jVar2) {
        this.crashHelperProvider = jVar;
        this.assetTypeMapperProvider = jVar2;
    }

    public static OrionSelectTimeMapper_Factory create(j<o> jVar, j<ModelMapper<OrionCmsTextWithIcon, OrionTextWithIcon>> jVar2) {
        return new OrionSelectTimeMapper_Factory(jVar, jVar2);
    }

    public static OrionSelectTimeMapper newInstance(o oVar, ModelMapper<OrionCmsTextWithIcon, OrionTextWithIcon> modelMapper) {
        return new OrionSelectTimeMapper(oVar, modelMapper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionSelectTimeMapper m242get() {
        return newInstance((o) this.crashHelperProvider.get(), (ModelMapper) this.assetTypeMapperProvider.get());
    }
}

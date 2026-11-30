package com.disney.wdpro.ma.orion.domain.usecases;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.common_content.OrionCommonScreenContentRepositoryV2;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionGeniePlusV2GetCommonContentUseCaseImpl_Factory implements e<OrionGeniePlusV2GetCommonContentUseCaseImpl> {
    private final j<o> crashHelperProvider;
    private final j<OrionCommonScreenContentRepositoryV2> screenContentRepositoryProvider;

    private OrionGeniePlusV2GetCommonContentUseCaseImpl_Factory(j<OrionCommonScreenContentRepositoryV2> jVar, j<o> jVar2) {
        this.screenContentRepositoryProvider = jVar;
        this.crashHelperProvider = jVar2;
    }

    public static OrionGeniePlusV2GetCommonContentUseCaseImpl_Factory create(j<OrionCommonScreenContentRepositoryV2> jVar, j<o> jVar2) {
        return new OrionGeniePlusV2GetCommonContentUseCaseImpl_Factory(jVar, jVar2);
    }

    public static OrionGeniePlusV2GetCommonContentUseCaseImpl newInstance(OrionCommonScreenContentRepositoryV2 orionCommonScreenContentRepositoryV2, o oVar) {
        return new OrionGeniePlusV2GetCommonContentUseCaseImpl(orionCommonScreenContentRepositoryV2, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionGeniePlusV2GetCommonContentUseCaseImpl m119get() {
        return newInstance((OrionCommonScreenContentRepositoryV2) this.screenContentRepositoryProvider.get(), (o) this.crashHelperProvider.get());
    }
}

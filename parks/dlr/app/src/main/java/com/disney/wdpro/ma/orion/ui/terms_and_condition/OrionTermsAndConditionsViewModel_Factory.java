package com.disney.wdpro.ma.orion.ui.terms_and_condition;

import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.legal.OrionGenieLegalDetailsScreenContentRepositoryV2;
import com.disney.wdpro.ma.orion.domain.repositories.planning.flowtype.PamFlowTypeRepository;
import com.disney.wdpro.ma.orion.ui.terms_and_condition.factory.OrionTermsAndConditionViewTypeFactory;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionTermsAndConditionsViewModel_Factory implements e<OrionTermsAndConditionsViewModel> {
    private final j<PamFlowTypeRepository> flowTypeRepositoryProvider;
    private final j<OrionGenieLegalDetailsScreenContentRepositoryV2> screenContentRepository2Provider;
    private final j<OrionTermsAndConditionViewTypeFactory> viewItemsFactoryProvider;

    private OrionTermsAndConditionsViewModel_Factory(j<OrionTermsAndConditionViewTypeFactory> jVar, j<PamFlowTypeRepository> jVar2, j<OrionGenieLegalDetailsScreenContentRepositoryV2> jVar3) {
        this.viewItemsFactoryProvider = jVar;
        this.flowTypeRepositoryProvider = jVar2;
        this.screenContentRepository2Provider = jVar3;
    }

    public static OrionTermsAndConditionsViewModel_Factory create(j<OrionTermsAndConditionViewTypeFactory> jVar, j<PamFlowTypeRepository> jVar2, j<OrionGenieLegalDetailsScreenContentRepositoryV2> jVar3) {
        return new OrionTermsAndConditionsViewModel_Factory(jVar, jVar2, jVar3);
    }

    public static OrionTermsAndConditionsViewModel newInstance(OrionTermsAndConditionViewTypeFactory orionTermsAndConditionViewTypeFactory, PamFlowTypeRepository pamFlowTypeRepository, OrionGenieLegalDetailsScreenContentRepositoryV2 orionGenieLegalDetailsScreenContentRepositoryV2) {
        return new OrionTermsAndConditionsViewModel(orionTermsAndConditionViewTypeFactory, pamFlowTypeRepository, orionGenieLegalDetailsScreenContentRepositoryV2);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionTermsAndConditionsViewModel m954get() {
        return newInstance((OrionTermsAndConditionViewTypeFactory) this.viewItemsFactoryProvider.get(), (PamFlowTypeRepository) this.flowTypeRepositoryProvider.get(), (OrionGenieLegalDetailsScreenContentRepositoryV2) this.screenContentRepository2Provider.get());
    }
}

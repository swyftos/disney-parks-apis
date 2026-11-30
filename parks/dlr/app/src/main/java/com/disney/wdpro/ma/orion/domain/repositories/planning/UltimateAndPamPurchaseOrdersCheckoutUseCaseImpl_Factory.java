package com.disney.wdpro.ma.orion.domain.repositories.planning;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.domain.repositories.new_relic.OrionPamNewRelicReporter;
import com.disney.wdpro.ma.orion.domain.repositories.planning.flowtype.PamFlowTypeRepository;
import com.disney.wdpro.ma.orion.domain.repositories.planning.model.PlanningCheckoutResponseDomainModel;
import com.disney.wdpro.ma.orion.domain.repositories.planning.model.PlanningOrderFulfillmentResponseDomainModel;
import com.disney.wdpro.ma.orion.services.ea.client.OrionVASEaApiClient;
import com.disney.wdpro.ma.orion.services.ea.models.response.PlanningCheckoutResponse;
import com.disney.wdpro.ma.orion.services.ea.models.response.PlanningModifyOrderCheckoutResponse;
import com.disney.wdpro.ma.orion.services.ea.models.response.PlanningModifyOrderFulfillmentResponse;
import com.disney.wdpro.ma.orion.services.ea.models.response.PlanningOrderFulfillmentResponse;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class UltimateAndPamPurchaseOrdersCheckoutUseCaseImpl_Factory implements e<UltimateAndPamPurchaseOrdersCheckoutUseCaseImpl> {
    private final j<OrionVASEaApiClient> apiClientProvider;
    private final j<o> crashHelperProvider;
    private final j<ModelMapper<PlanningModifyOrderFulfillmentResponse, PlanningOrderFulfillmentResponseDomainModel>> mapModificationCheckoutFulfillmentMapperProvider;
    private final j<ModelMapper<PlanningModifyOrderCheckoutResponse, PlanningCheckoutResponseDomainModel>> mapModificationCheckoutInitializeMapperProvider;
    private final j<ModelMapper<PlanningOrderFulfillmentResponse, PlanningOrderFulfillmentResponseDomainModel>> mapPamCheckoutFulfillMapperProvider;
    private final j<ModelMapper<PlanningCheckoutResponse, PlanningCheckoutResponseDomainModel>> mapPamCheckoutInitializeMapperProvider;
    private final j<OrionPamNewRelicReporter> newRelicReporterProvider;
    private final j<PamFlowTypeRepository> pamFlowTypeRepositoryProvider;

    private UltimateAndPamPurchaseOrdersCheckoutUseCaseImpl_Factory(j<OrionVASEaApiClient> jVar, j<o> jVar2, j<ModelMapper<PlanningCheckoutResponse, PlanningCheckoutResponseDomainModel>> jVar3, j<ModelMapper<PlanningOrderFulfillmentResponse, PlanningOrderFulfillmentResponseDomainModel>> jVar4, j<ModelMapper<PlanningModifyOrderCheckoutResponse, PlanningCheckoutResponseDomainModel>> jVar5, j<ModelMapper<PlanningModifyOrderFulfillmentResponse, PlanningOrderFulfillmentResponseDomainModel>> jVar6, j<PamFlowTypeRepository> jVar7, j<OrionPamNewRelicReporter> jVar8) {
        this.apiClientProvider = jVar;
        this.crashHelperProvider = jVar2;
        this.mapPamCheckoutInitializeMapperProvider = jVar3;
        this.mapPamCheckoutFulfillMapperProvider = jVar4;
        this.mapModificationCheckoutInitializeMapperProvider = jVar5;
        this.mapModificationCheckoutFulfillmentMapperProvider = jVar6;
        this.pamFlowTypeRepositoryProvider = jVar7;
        this.newRelicReporterProvider = jVar8;
    }

    public static UltimateAndPamPurchaseOrdersCheckoutUseCaseImpl_Factory create(j<OrionVASEaApiClient> jVar, j<o> jVar2, j<ModelMapper<PlanningCheckoutResponse, PlanningCheckoutResponseDomainModel>> jVar3, j<ModelMapper<PlanningOrderFulfillmentResponse, PlanningOrderFulfillmentResponseDomainModel>> jVar4, j<ModelMapper<PlanningModifyOrderCheckoutResponse, PlanningCheckoutResponseDomainModel>> jVar5, j<ModelMapper<PlanningModifyOrderFulfillmentResponse, PlanningOrderFulfillmentResponseDomainModel>> jVar6, j<PamFlowTypeRepository> jVar7, j<OrionPamNewRelicReporter> jVar8) {
        return new UltimateAndPamPurchaseOrdersCheckoutUseCaseImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static UltimateAndPamPurchaseOrdersCheckoutUseCaseImpl newInstance(OrionVASEaApiClient orionVASEaApiClient, o oVar, ModelMapper<PlanningCheckoutResponse, PlanningCheckoutResponseDomainModel> modelMapper, ModelMapper<PlanningOrderFulfillmentResponse, PlanningOrderFulfillmentResponseDomainModel> modelMapper2, ModelMapper<PlanningModifyOrderCheckoutResponse, PlanningCheckoutResponseDomainModel> modelMapper3, ModelMapper<PlanningModifyOrderFulfillmentResponse, PlanningOrderFulfillmentResponseDomainModel> modelMapper4, PamFlowTypeRepository pamFlowTypeRepository, OrionPamNewRelicReporter orionPamNewRelicReporter) {
        return new UltimateAndPamPurchaseOrdersCheckoutUseCaseImpl(orionVASEaApiClient, oVar, modelMapper, modelMapper2, modelMapper3, modelMapper4, pamFlowTypeRepository, orionPamNewRelicReporter);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public UltimateAndPamPurchaseOrdersCheckoutUseCaseImpl m79get() {
        return newInstance((OrionVASEaApiClient) this.apiClientProvider.get(), (o) this.crashHelperProvider.get(), (ModelMapper) this.mapPamCheckoutInitializeMapperProvider.get(), (ModelMapper) this.mapPamCheckoutFulfillMapperProvider.get(), (ModelMapper) this.mapModificationCheckoutInitializeMapperProvider.get(), (ModelMapper) this.mapModificationCheckoutFulfillmentMapperProvider.get(), (PamFlowTypeRepository) this.pamFlowTypeRepositoryProvider.get(), (OrionPamNewRelicReporter) this.newRelicReporterProvider.get());
    }
}

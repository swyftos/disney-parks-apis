package com.disney.wdpro.ma.orion.domain.repositories.planning.di;

import com.disney.wdpro.ma.orion.domain.repositories.planning.model.PlanningCheckoutResponseDomainModel;
import com.disney.wdpro.ma.orion.domain.repositories.planning.model.PlanningOrderFulfillmentResponseDomainModel;
import com.disney.wdpro.ma.orion.domain.repositories.planning.model.mapper.PlanningCheckoutResponseMapper;
import com.disney.wdpro.ma.orion.domain.repositories.planning.model.mapper.PlanningFulfillResponseMapper;
import com.disney.wdpro.ma.orion.domain.repositories.planning.model.mapper.PlanningModificationCheckoutResponseMapper;
import com.disney.wdpro.ma.orion.domain.repositories.planning.model.mapper.PlanningModificationFulfillResponseMapper;
import com.disney.wdpro.ma.orion.services.ea.models.response.PlanningCheckoutResponse;
import com.disney.wdpro.ma.orion.services.ea.models.response.PlanningModifyOrderCheckoutResponse;
import com.disney.wdpro.ma.orion.services.ea.models.response.PlanningModifyOrderFulfillmentResponse;
import com.disney.wdpro.ma.orion.services.ea.models.response.PlanningOrderFulfillmentResponse;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u0006\u0010\b\u001a\u00020\tH'J\u001c\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\u00052\u0006\u0010\b\u001a\u00020\rH'J\u001c\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00070\u00052\u0006\u0010\b\u001a\u00020\u0010H'J\u001c\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\f0\u00052\u0006\u0010\b\u001a\u00020\u0013H'¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/planning/di/PlanningMappingBindingsModule;", "", "<init>", "()V", "provideCheckoutResponseMapper", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningCheckoutResponse;", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningCheckoutResponseDomainModel;", "mapper", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/mapper/PlanningCheckoutResponseMapper;", "provideFulfillResponseMapper", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningOrderFulfillmentResponse;", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderFulfillmentResponseDomainModel;", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/mapper/PlanningFulfillResponseMapper;", "provideModificationCheckoutInitializeResponseMapper", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningModifyOrderCheckoutResponse;", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/mapper/PlanningModificationCheckoutResponseMapper;", "provideModificationCheckoutFulfillmentResponseMapper", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningModifyOrderFulfillmentResponse;", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/mapper/PlanningModificationFulfillResponseMapper;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class PlanningMappingBindingsModule {
    @NotNull
    public abstract ModelMapper<PlanningCheckoutResponse, PlanningCheckoutResponseDomainModel> provideCheckoutResponseMapper(@NotNull PlanningCheckoutResponseMapper mapper);

    @NotNull
    public abstract ModelMapper<PlanningOrderFulfillmentResponse, PlanningOrderFulfillmentResponseDomainModel> provideFulfillResponseMapper(@NotNull PlanningFulfillResponseMapper mapper);

    @NotNull
    public abstract ModelMapper<PlanningModifyOrderFulfillmentResponse, PlanningOrderFulfillmentResponseDomainModel> provideModificationCheckoutFulfillmentResponseMapper(@NotNull PlanningModificationFulfillResponseMapper mapper);

    @NotNull
    public abstract ModelMapper<PlanningModifyOrderCheckoutResponse, PlanningCheckoutResponseDomainModel> provideModificationCheckoutInitializeResponseMapper(@NotNull PlanningModificationCheckoutResponseMapper mapper);
}

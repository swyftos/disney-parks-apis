package com.disney.wdpro.ma.orion.domain.repositories.planning.model.mapper;

import com.disney.wdpro.ma.orion.domain.repositories.planning.model.PlanningOrderFulfillmentResponseDomainModel;
import com.disney.wdpro.ma.orion.services.ea.models.response.PlanningModifyOrderFulfillmentResponse;
import com.disney.wdpro.ma.orion.services.ea.models.response.PlanningOrderFulfillmentResponse;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0002H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/mapper/PlanningModificationFulfillResponseMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningModifyOrderFulfillmentResponse;", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderFulfillmentResponseDomainModel;", "mapper", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/mapper/PlanningFulfillResponseMapper;", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/mapper/PlanningFulfillResponseMapper;)V", "getMapper", "()Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/mapper/PlanningFulfillResponseMapper;", "map", "input", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PlanningModificationFulfillResponseMapper implements ModelMapper<PlanningModifyOrderFulfillmentResponse, PlanningOrderFulfillmentResponseDomainModel> {

    @NotNull
    private final PlanningFulfillResponseMapper mapper;

    @Inject
    public PlanningModificationFulfillResponseMapper(@NotNull PlanningFulfillResponseMapper planningFulfillResponseMapper) {
        Intrinsics.checkNotNullParameter(planningFulfillResponseMapper, "mapper");
        this.mapper = planningFulfillResponseMapper;
    }

    @NotNull
    public final PlanningFulfillResponseMapper getMapper() {
        return this.mapper;
    }

    @NotNull
    public PlanningOrderFulfillmentResponseDomainModel map(@NotNull PlanningModifyOrderFulfillmentResponse input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return this.mapper.map(new PlanningOrderFulfillmentResponse(input.getOrder(), input.getPaymentsUsed()));
    }
}

package com.disney.wdpro.ma.orion.domain.repositories.planning.model.mapper;

import com.disney.wdpro.ma.orion.domain.repositories.planning.model.PlanningCheckoutResponseDomainModel;
import com.disney.wdpro.ma.orion.services.ea.models.response.PlanningCheckoutResponse;
import com.disney.wdpro.ma.orion.services.ea.models.response.PlanningModifyOrderCheckoutResponse;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0002H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/mapper/PlanningModificationCheckoutResponseMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningModifyOrderCheckoutResponse;", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningCheckoutResponseDomainModel;", "mapper", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/mapper/PlanningCheckoutResponseMapper;", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/mapper/PlanningCheckoutResponseMapper;)V", "getMapper", "()Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/mapper/PlanningCheckoutResponseMapper;", "map", "input", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PlanningModificationCheckoutResponseMapper implements ModelMapper<PlanningModifyOrderCheckoutResponse, PlanningCheckoutResponseDomainModel> {

    @NotNull
    private final PlanningCheckoutResponseMapper mapper;

    @Inject
    public PlanningModificationCheckoutResponseMapper(@NotNull PlanningCheckoutResponseMapper planningCheckoutResponseMapper) {
        Intrinsics.checkNotNullParameter(planningCheckoutResponseMapper, "mapper");
        this.mapper = planningCheckoutResponseMapper;
    }

    @NotNull
    public final PlanningCheckoutResponseMapper getMapper() {
        return this.mapper;
    }

    @NotNull
    public PlanningCheckoutResponseDomainModel map(@NotNull PlanningModifyOrderCheckoutResponse input) throws IllegalStateException {
        Intrinsics.checkNotNullParameter(input, "input");
        return this.mapper.map(new PlanningCheckoutResponse(input.getOrder(), input.getPaymentSession()));
    }
}

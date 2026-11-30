package com.disney.wdpro.ma.orion.domain.repositories.planning.model.mapper;

import com.disney.wdpro.locationservices.location_regions.data.repositories.common.Mapper;
import com.disney.wdpro.ma.orion.domain.repositories.planning.model.PlanningOrderItemDomainModel;
import com.disney.wdpro.ma.orion.domain.repositories.planning.model.PlanningOrderProductDomainModel;
import com.disney.wdpro.ma.orion.services.ea.models.response.PlanningOrderItem;
import com.disney.wdpro.ma.orion.services.ea.models.response.PlanningOrderProduct;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/mapper/PlanningOrderItemModelMapper;", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/Mapper;", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningOrderItem;", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderItemDomainModel;", "planningOrderProductModelMapper", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/mapper/PlanningOrderProductModelMapper;", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/mapper/PlanningOrderProductModelMapper;)V", "map", "input", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPlanningOrderItemModelMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlanningOrderItemModelMapper.kt\ncom/disney/wdpro/ma/orion/domain/repositories/planning/model/mapper/PlanningOrderItemModelMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,31:1\n1#2:32\n*E\n"})
public final class PlanningOrderItemModelMapper implements Mapper<PlanningOrderItem, PlanningOrderItemDomainModel> {

    @NotNull
    private final PlanningOrderProductModelMapper planningOrderProductModelMapper;

    @Inject
    public PlanningOrderItemModelMapper(@NotNull PlanningOrderProductModelMapper planningOrderProductModelMapper) {
        Intrinsics.checkNotNullParameter(planningOrderProductModelMapper, "planningOrderProductModelMapper");
        this.planningOrderProductModelMapper = planningOrderProductModelMapper;
    }

    @NotNull
    public PlanningOrderItemDomainModel map(@NotNull PlanningOrderItem input) {
        PlanningOrderProductDomainModel map;
        Intrinsics.checkNotNullParameter(input, "input");
        String id = input.getId();
        if (id == null) {
            throw new IllegalArgumentException("id is required");
        }
        PlanningOrderProduct planningProduct = input.getPlanningProduct();
        if (planningProduct == null || (map = this.planningOrderProductModelMapper.map(planningProduct)) == null) {
            throw new IllegalArgumentException("planningProduct is required");
        }
        List guestIds = input.getGuestIds();
        if (guestIds == null) {
            throw new IllegalArgumentException("guestIds is required");
        }
        Float pricePer = input.getPricePer();
        if (pricePer == null) {
            throw new IllegalArgumentException("pricePer is required");
        }
        float fFloatValue = pricePer.floatValue();
        Float subtotal = input.getSubtotal();
        if (subtotal == null) {
            throw new IllegalArgumentException("subtotal is required");
        }
        float fFloatValue2 = subtotal.floatValue();
        Float total = input.getTotal();
        if (total != null) {
            return new PlanningOrderItemDomainModel(id, null, map, guestIds, fFloatValue, fFloatValue2, total.floatValue(), null);
        }
        throw new IllegalArgumentException("total is required");
    }
}

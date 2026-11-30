package com.disney.wdpro.ma.orion.domain.repositories.planning.model.mapper;

import com.disney.wdpro.locationservices.location_regions.data.repositories.common.Mapper;
import com.disney.wdpro.ma.orion.domain.repositories.planning.model.PlanningOrderDomainModel;
import com.disney.wdpro.ma.orion.services.ea.models.response.PlanningOrder;
import com.disney.wdpro.ma.orion.services.ea.models.response.PlanningOrderItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/mapper/PlanningOrderModelMapper;", "Lcom/disney/wdpro/locationservices/location_regions/data/repositories/common/Mapper;", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PlanningOrder;", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderDomainModel;", "planningOrderItemModelMapper", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/mapper/PlanningOrderItemModelMapper;", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/mapper/PlanningOrderItemModelMapper;)V", "map", "input", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPlanningOrderModelMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlanningOrderModelMapper.kt\ncom/disney/wdpro/ma/orion/domain/repositories/planning/model/mapper/PlanningOrderModelMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,28:1\n1563#2:29\n1634#2,3:30\n*S KotlinDebug\n*F\n+ 1 PlanningOrderModelMapper.kt\ncom/disney/wdpro/ma/orion/domain/repositories/planning/model/mapper/PlanningOrderModelMapper\n*L\n14#1:29\n14#1:30,3\n*E\n"})
public final class PlanningOrderModelMapper implements Mapper<PlanningOrder, PlanningOrderDomainModel> {

    @NotNull
    private final PlanningOrderItemModelMapper planningOrderItemModelMapper;

    @Inject
    public PlanningOrderModelMapper(@NotNull PlanningOrderItemModelMapper planningOrderItemModelMapper) {
        Intrinsics.checkNotNullParameter(planningOrderItemModelMapper, "planningOrderItemModelMapper");
        this.planningOrderItemModelMapper = planningOrderItemModelMapper;
    }

    @NotNull
    public PlanningOrderDomainModel map(@NotNull PlanningOrder input) throws IllegalArgumentException {
        Intrinsics.checkNotNullParameter(input, "input");
        String id = input.getId();
        if (id == null) {
            throw new IllegalArgumentException("id is required");
        }
        List items = input.getItems();
        if (items == null) {
            throw new IllegalArgumentException("items is required");
        }
        List list = items;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(this.planningOrderItemModelMapper.map((PlanningOrderItem) it.next()));
        }
        Float subtotal = input.getSubtotal();
        if (subtotal == null) {
            throw new IllegalArgumentException("subtotal is required");
        }
        float fFloatValue = subtotal.floatValue();
        Float tax = input.getTax();
        if (tax == null) {
            throw new IllegalArgumentException("tax is required");
        }
        float fFloatValue2 = tax.floatValue();
        Float total = input.getTotal();
        if (total != null) {
            return new PlanningOrderDomainModel(id, arrayList, fFloatValue, fFloatValue2, total.floatValue());
        }
        throw new IllegalArgumentException("total is required");
    }
}

package com.disney.wdpro.ma.orion.domain.repositories.order.mapper;

import com.disney.wdpro.ma.orion.domain.repositories.order.model.OrionGeniePlusOrderDetails;
import com.disney.wdpro.ma.orion.services.ea.models.response.OrderItemResource;
import com.disney.wdpro.ma.orion.services.ea.models.response.OrderWithItems;
import com.disney.wdpro.ma.orion.services.ea.models.response.OrderWithItemsResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0086\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/order/mapper/OrionGeniePlusOrderDetailsMapper;", "", "orderItemsDetailsMapper", "Lcom/disney/wdpro/ma/orion/domain/repositories/order/mapper/OrionGeniePlusOrderItemDetailsMapper;", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/order/mapper/OrionGeniePlusOrderItemDetailsMapper;)V", "invoke", "Lcom/disney/wdpro/ma/orion/domain/repositories/order/model/OrionGeniePlusOrderDetails;", "response", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderWithItemsResponse;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionGeniePlusOrderDetailsMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionGeniePlusOrderDetailsMapper.kt\ncom/disney/wdpro/ma/orion/domain/repositories/order/mapper/OrionGeniePlusOrderDetailsMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,43:1\n1617#2,9:44\n1869#2:53\n1870#2:55\n1626#2:56\n1#3:54\n*S KotlinDebug\n*F\n+ 1 OrionGeniePlusOrderDetailsMapper.kt\ncom/disney/wdpro/ma/orion/domain/repositories/order/mapper/OrionGeniePlusOrderDetailsMapper\n*L\n20#1:44,9\n20#1:53\n20#1:55\n20#1:56\n20#1:54\n*E\n"})
public final class OrionGeniePlusOrderDetailsMapper {

    @NotNull
    private final OrionGeniePlusOrderItemDetailsMapper orderItemsDetailsMapper;

    @Inject
    public OrionGeniePlusOrderDetailsMapper(@NotNull OrionGeniePlusOrderItemDetailsMapper orionGeniePlusOrderItemDetailsMapper) {
        Intrinsics.checkNotNullParameter(orionGeniePlusOrderItemDetailsMapper, "orderItemsDetailsMapper");
        this.orderItemsDetailsMapper = orionGeniePlusOrderItemDetailsMapper;
    }

    @NotNull
    public final OrionGeniePlusOrderDetails invoke(@NotNull OrderWithItemsResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        OrderWithItems order = response.getOrder();
        if (order == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        String id = order.getId();
        if (id == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        String displayTotal = order.getDisplayTotal();
        if (displayTotal == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        String displaySubTotal = order.getDisplaySubTotal();
        if (displaySubTotal == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        List items = order.getItems();
        if (items == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        OrionGeniePlusOrderItemDetailsMapper orionGeniePlusOrderItemDetailsMapper = this.orderItemsDetailsMapper;
        ArrayList arrayList = new ArrayList();
        Iterator it = items.iterator();
        while (it.hasNext()) {
            OrionGeniePlusOrderDetails.OrionGeniePlusOrderItemDetails orionGeniePlusOrderItemDetailsInvoke = orionGeniePlusOrderItemDetailsMapper.invoke((OrderItemResource) it.next());
            if (orionGeniePlusOrderItemDetailsInvoke != null) {
                arrayList.add(orionGeniePlusOrderItemDetailsInvoke);
            }
        }
        return new OrionGeniePlusOrderDetails(id, displayTotal, displaySubTotal, arrayList);
    }
}

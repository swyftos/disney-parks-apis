package com.disney.wdpro.ma.orion.services.ea.client.ordersv2;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.ma.orion.services.ea.models.response.OrderCheckoutResponse;
import com.disney.wdpro.ma.orion.services.ea.models.response.OrderWithItemsResponse;
import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00042\u0006\u0010\u0003\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00042\u0006\u0010\u0003\u001a\u00020\fH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00042\u0006\u0010\u0003\u001a\u00020\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/client/ordersv2/OrdersV2Resource;", "", "Lcom/disney/wdpro/ma/orion/services/ea/client/ordersv2/CreateCheckoutV2Payload;", "request", "Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderCheckoutResponse;", "createCheckoutV2", "(Lcom/disney/wdpro/ma/orion/services/ea/client/ordersv2/CreateCheckoutV2Payload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/client/ordersv2/DeleteOrderV2Payload;", "", "deleteOrderV2", "(Lcom/disney/wdpro/ma/orion/services/ea/client/ordersv2/DeleteOrderV2Payload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/client/ordersv2/DeleteOrderItemV2Payload;", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderWithItemsResponse;", "deleteOrderItemV2", "(Lcom/disney/wdpro/ma/orion/services/ea/client/ordersv2/DeleteOrderItemV2Payload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/client/ordersv2/GetOrderV2Payload;", "getOrderV2", "(Lcom/disney/wdpro/ma/orion/services/ea/client/ordersv2/GetOrderV2Payload;)Lcom/disney/wdpro/httpclient/f0;", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrdersV2Resource {
    @NotNull
    f0<OrderCheckoutResponse> createCheckoutV2(@NotNull CreateCheckoutV2Payload request);

    @NotNull
    f0<OrderWithItemsResponse> deleteOrderItemV2(@NotNull DeleteOrderItemV2Payload request);

    @NotNull
    f0<Unit> deleteOrderV2(@NotNull DeleteOrderV2Payload request);

    @NotNull
    f0<OrderWithItemsResponse> getOrderV2(@NotNull GetOrderV2Payload request);
}

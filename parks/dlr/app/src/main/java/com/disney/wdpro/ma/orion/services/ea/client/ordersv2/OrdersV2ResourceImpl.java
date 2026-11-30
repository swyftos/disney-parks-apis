package com.disney.wdpro.ma.orion.services.ea.client.ordersv2;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.ma.orion.services.ea.models.response.OrderCheckoutResponse;
import com.disney.wdpro.ma.orion.services.ea.models.response.OrderWithItemsResponse;
import com.disney.wdpro.ma.services.controllers.ControllerConfiguration;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\b2\u0006\u0010\u0007\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\b2\u0006\u0010\u0007\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\b2\u0006\u0010\u0007\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/client/ordersv2/OrdersV2ResourceImpl;", "Lcom/disney/wdpro/ma/orion/services/ea/client/ordersv2/OrdersV2Resource;", "Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;", "config", "<init>", "(Lcom/disney/wdpro/ma/services/controllers/ControllerConfiguration;)V", "Lcom/disney/wdpro/ma/orion/services/ea/client/ordersv2/CreateCheckoutV2Payload;", "request", "Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderCheckoutResponse;", "createCheckoutV2", "(Lcom/disney/wdpro/ma/orion/services/ea/client/ordersv2/CreateCheckoutV2Payload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/client/ordersv2/DeleteOrderV2Payload;", "", "deleteOrderV2", "(Lcom/disney/wdpro/ma/orion/services/ea/client/ordersv2/DeleteOrderV2Payload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/client/ordersv2/DeleteOrderItemV2Payload;", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/OrderWithItemsResponse;", "deleteOrderItemV2", "(Lcom/disney/wdpro/ma/orion/services/ea/client/ordersv2/DeleteOrderItemV2Payload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/client/ordersv2/GetOrderV2Payload;", "getOrderV2", "(Lcom/disney/wdpro/ma/orion/services/ea/client/ordersv2/GetOrderV2Payload;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/ma/orion/services/ea/client/ordersv2/CreateCheckoutController;", "createCheckoutController", "Lcom/disney/wdpro/ma/orion/services/ea/client/ordersv2/CreateCheckoutController;", "Lcom/disney/wdpro/ma/orion/services/ea/client/ordersv2/DeleteOrderController;", "deleteOrderController", "Lcom/disney/wdpro/ma/orion/services/ea/client/ordersv2/DeleteOrderController;", "Lcom/disney/wdpro/ma/orion/services/ea/client/ordersv2/DeleteOrderItemController;", "deleteOrderItemController", "Lcom/disney/wdpro/ma/orion/services/ea/client/ordersv2/DeleteOrderItemController;", "Lcom/disney/wdpro/ma/orion/services/ea/client/ordersv2/GetOrderController;", "getOrderController", "Lcom/disney/wdpro/ma/orion/services/ea/client/ordersv2/GetOrderController;", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrdersV2ResourceImpl implements OrdersV2Resource {

    @NotNull
    private final CreateCheckoutController createCheckoutController;

    @NotNull
    private final DeleteOrderController deleteOrderController;

    @NotNull
    private final DeleteOrderItemController deleteOrderItemController;

    @NotNull
    private final GetOrderController getOrderController;

    public OrdersV2ResourceImpl(@NotNull ControllerConfiguration controllerConfiguration) {
        Intrinsics.checkNotNullParameter(controllerConfiguration, "config");
        this.createCheckoutController = new CreateCheckoutController(controllerConfiguration.withAkamaiHeaders());
        this.deleteOrderController = new DeleteOrderController(controllerConfiguration.withAkamaiHeaders());
        this.deleteOrderItemController = new DeleteOrderItemController(controllerConfiguration.withAkamaiHeaders());
        this.getOrderController = new GetOrderController(controllerConfiguration.withAkamaiHeaders());
    }

    @Override // com.disney.wdpro.ma.orion.services.ea.client.ordersv2.OrdersV2Resource
    @NotNull
    public f0<OrderCheckoutResponse> createCheckoutV2(@NotNull CreateCheckoutV2Payload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.createCheckoutController.execute(request);
    }

    @Override // com.disney.wdpro.ma.orion.services.ea.client.ordersv2.OrdersV2Resource
    @NotNull
    public f0<OrderWithItemsResponse> deleteOrderItemV2(@NotNull DeleteOrderItemV2Payload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.deleteOrderItemController.execute(request);
    }

    @Override // com.disney.wdpro.ma.orion.services.ea.client.ordersv2.OrdersV2Resource
    @NotNull
    public f0<Unit> deleteOrderV2(@NotNull DeleteOrderV2Payload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.deleteOrderController.execute(request);
    }

    @Override // com.disney.wdpro.ma.orion.services.ea.client.ordersv2.OrdersV2Resource
    @NotNull
    public f0<OrderWithItemsResponse> getOrderV2(@NotNull GetOrderV2Payload request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.getOrderController.execute(request);
    }
}

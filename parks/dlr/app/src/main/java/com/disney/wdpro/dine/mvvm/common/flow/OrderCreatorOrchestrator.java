package com.disney.wdpro.dine.mvvm.common.flow;

import androidx.lifecycle.m0;
import com.disney.wdpro.dine.mvvm.conflict.ConflictResolutionModel;
import com.disney.wdpro.dine.service.manager.order.CreateDineOrderModel;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\f¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/flow/OrderCreatorOrchestrator;", "", "Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;", "model", "Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderState;", "createOrder", "(Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;)Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionModel;", "conflictResolutionModel", "Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderWithConflictState;", "createOrderWithConflicts", "(Lcom/disney/wdpro/dine/mvvm/conflict/ConflictResolutionModel;)Landroidx/lifecycle/m0;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrderCreatorOrchestrator {
    @NotNull
    m0<CreateOrderState> createOrder(@NotNull CreateDineOrderModel model);

    @NotNull
    m0<CreateOrderWithConflictState> createOrderWithConflicts(@NotNull ConflictResolutionModel conflictResolutionModel);
}

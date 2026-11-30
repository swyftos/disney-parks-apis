package com.disney.wdpro.dine.mvvm.modify.order;

import androidx.lifecycle.m0;
import com.disney.wdpro.dine.mvvm.common.flow.CreateOrderWithConflictState;
import com.disney.wdpro.dine.service.manager.order.CreateDineOrderModel;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/order/ExperienceConflictOrderCreatorOrchestrator;", "", "Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;", "createDineOrderModel", "Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/dine/mvvm/common/flow/CreateOrderWithConflictState;", "createOrderWithExperienceConflict", "(Lcom/disney/wdpro/dine/service/manager/order/CreateDineOrderModel;)Landroidx/lifecycle/m0;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ExperienceConflictOrderCreatorOrchestrator {
    @NotNull
    m0<CreateOrderWithConflictState> createOrderWithExperienceConflict(@NotNull CreateDineOrderModel createDineOrderModel);
}

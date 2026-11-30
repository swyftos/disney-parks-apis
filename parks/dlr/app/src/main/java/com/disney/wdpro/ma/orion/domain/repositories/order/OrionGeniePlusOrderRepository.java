package com.disney.wdpro.ma.orion.domain.repositories.order;

import com.disney.wdpro.ma.orion.domain.repositories.order.model.OrionGeniePlusOrderDetails;
import com.disney.wdpro.ma.orion.domain.repositories.payment.OrionOrderInformation;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00052\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\bJ.\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\u000bJ&\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\r0\u0003j\b\u0012\u0004\u0012\u00020\r`\u00052\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\bJ&\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u000f0\u0003j\b\u0012\u0004\u0012\u00020\u000f`\u00052\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\b¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/order/OrionGeniePlusOrderRepository;", "", "genieGetOrderDetails", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/domain/repositories/order/model/OrionGeniePlusOrderDetails;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", EADetailsManagerImpl.ORDER_ID, "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "genieDeleteOrderItem", EADetailsManagerImpl.ORDER_ITEM_ID, "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "genieDeleteOrder", "", "genieCheckout", "Lcom/disney/wdpro/ma/orion/domain/repositories/payment/OrionOrderInformation;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionGeniePlusOrderRepository {
    @Nullable
    Object genieCheckout(@NotNull String str, @NotNull Continuation<? super Result<OrionOrderInformation>> continuation);

    @Nullable
    Object genieDeleteOrder(@NotNull String str, @NotNull Continuation<? super Result<Unit>> continuation);

    @Nullable
    Object genieDeleteOrderItem(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super Result<OrionGeniePlusOrderDetails>> continuation);

    @Nullable
    Object genieGetOrderDetails(@NotNull String str, @NotNull Continuation<? super Result<OrionGeniePlusOrderDetails>> continuation);
}

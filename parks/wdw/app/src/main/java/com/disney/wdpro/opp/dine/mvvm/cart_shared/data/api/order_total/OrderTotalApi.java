package com.disney.wdpro.opp.dine.mvvm.cart_shared.data.api.order_total;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.data.services.order.model.OrderTotalRequestWrapper;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.OrderTotal;
import com.disney.wdpro.opp.dine.mvvm.core.data.api.base.OppResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/cart_shared/data/api/order_total/OrderTotalApi;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getOrderTotal", "Lcom/disney/wdpro/opp/dine/mvvm/core/data/api/base/OppResponse;", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/OrderTotal;", "orderTotalRequestWrapper", "Lcom/disney/wdpro/opp/dine/data/services/order/model/OrderTotalRequestWrapper;", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/OrderTotalRequestWrapper;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrderTotalApi {
    @Nullable
    Object getOrderTotal(@NotNull OrderTotalRequestWrapper orderTotalRequestWrapper, @NotNull Continuation<? super OppResponse<OrderTotal>> continuation);
}

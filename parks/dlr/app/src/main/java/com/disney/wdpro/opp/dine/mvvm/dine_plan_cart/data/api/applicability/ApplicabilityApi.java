package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.data.api.applicability;

import com.disney.wdpro.opp.dine.data.services.order.model.Cart;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.DinePlan;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.DinePlanApplicability;
import com.disney.wdpro.opp.dine.mvvm.core.data.api.base.OppResponse;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J4\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH¦@¢\u0006\u0002\u0010\rø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/data/api/applicability/ApplicabilityApi;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "ddpApplicability", "Lcom/disney/wdpro/opp/dine/mvvm/core/data/api/base/OppResponse;", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/DinePlanApplicability;", "customApplicability", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "cart", "Lcom/disney/wdpro/opp/dine/data/services/order/model/Cart;", "dinePlan", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/DinePlan;", "startTime", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "(ZLcom/disney/wdpro/opp/dine/data/services/order/model/Cart;Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/DinePlan;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ApplicabilityApi {
    @Nullable
    Object ddpApplicability(boolean z, @NotNull Cart cart, @NotNull DinePlan dinePlan, @NotNull String str, @NotNull Continuation<? super OppResponse<DinePlanApplicability>> continuation);
}

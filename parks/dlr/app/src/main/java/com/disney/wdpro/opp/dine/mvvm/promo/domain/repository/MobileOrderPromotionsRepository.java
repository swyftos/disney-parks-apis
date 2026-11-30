package com.disney.wdpro.opp.dine.mvvm.promo.domain.repository;

import com.disney.wdpro.opp.dine.data.services.order.moo.model.promos.GuestPromotionsResponse;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0005À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/promo/domain/repository/MobileOrderPromotionsRepository;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "fetchCurrentPromotions", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/promos/GuestPromotionsResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MobileOrderPromotionsRepository {
    @Nullable
    Object fetchCurrentPromotions(@NotNull Continuation<? super GuestPromotionsResponse> continuation);
}

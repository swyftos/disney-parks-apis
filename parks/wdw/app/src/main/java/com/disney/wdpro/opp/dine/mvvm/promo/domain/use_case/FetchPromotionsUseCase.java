package com.disney.wdpro.opp.dine.mvvm.promo.domain.use_case;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.promos.GuestPromotionsResponse;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H¦B¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/promo/domain/use_case/FetchPromotionsUseCase;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "invoke", "Lkotlin/Result;", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/promos/GuestPromotionsResponse;", "invoke-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface FetchPromotionsUseCase {
    @Nullable
    /* JADX INFO: renamed from: invoke-IoAF18A, reason: not valid java name */
    Object mo288invokeIoAF18A(@NotNull Continuation<? super Result<? extends GuestPromotionsResponse>> continuation);
}

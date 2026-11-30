package com.disney.wdpro.ma.orion.domain.repositories.booking.genie_plus.v2;

import com.disney.wdpro.ma.orion.domain.repositories.booking.OrionSimplifiedPaymentSession;
import com.disney.wdpro.ma.orion.domain.repositories.booking.genie_plus.OrionGenieBookingInformation;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J.\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH¦@¢\u0006\u0002\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/booking/genie_plus/v2/OrionGeniePlusV2BookingRepository;", "", "createGeniePlusBooking", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/domain/repositories/booking/genie_plus/OrionGenieBookingInformation;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", EADetailsManagerImpl.ORDER_ID, "", "paymentSession", "Lcom/disney/wdpro/ma/orion/domain/repositories/booking/OrionSimplifiedPaymentSession;", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/booking/OrionSimplifiedPaymentSession;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionGeniePlusV2BookingRepository {
    @Nullable
    Object createGeniePlusBooking(@NotNull String str, @NotNull OrionSimplifiedPaymentSession orionSimplifiedPaymentSession, @NotNull Continuation<? super Result<OrionGenieBookingInformation>> continuation);
}

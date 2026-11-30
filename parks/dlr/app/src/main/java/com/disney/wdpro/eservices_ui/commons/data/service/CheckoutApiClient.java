package com.disney.wdpro.eservices_ui.commons.data.service;

import com.disney.wdpro.eservices_ui.commons.business.RoomDetailsApiClientImpl;
import com.disney.wdpro.eservices_ui.commons.data.dto.CheckoutDetails;
import java.io.IOException;
import kotlin.Metadata;
import kotlinx.coroutines.w0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J/\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\f¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/data/service/CheckoutApiClient;", "", "", RoomDetailsApiClientImpl.QUERY_PARAM_RESERVATION_NUMBER, "resortId", "screenTitle", "Lkotlinx/coroutines/w0;", "Lcom/disney/wdpro/eservices_ui/commons/data/dto/CheckoutDetails;", "fetchCheckoutDetailsAsync", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lkotlinx/coroutines/w0;", "", "updateCheckoutAsync", "(Ljava/lang/String;Ljava/lang/String;)Lkotlinx/coroutines/w0;", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface CheckoutApiClient {
    @NotNull
    w0<CheckoutDetails> fetchCheckoutDetailsAsync(@NotNull String reservationNumber, @NotNull String resortId, @NotNull String screenTitle) throws IOException;

    @NotNull
    w0<Integer> updateCheckoutAsync(@NotNull String reservationNumber, @NotNull String resortId) throws IOException;
}

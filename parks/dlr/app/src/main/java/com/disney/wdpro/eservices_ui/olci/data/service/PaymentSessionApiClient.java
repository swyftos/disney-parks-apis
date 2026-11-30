package com.disney.wdpro.eservices_ui.olci.data.service;

import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PaymentSessionDetailsResponse;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PaymentSessionRequest;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PaymentSessionResponse;
import java.io.IOException;
import kotlin.Metadata;
import kotlinx.coroutines.w0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J)\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\b\u0010\tJ'\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\n\u001a\u00020\u0002H&¢\u0006\u0004\b\f\u0010\r¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/service/PaymentSessionApiClient;", "", "", "swid", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PaymentSessionRequest;", "sessionRequest", "Lkotlinx/coroutines/w0;", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PaymentSessionResponse;", "establishPaymentSession", "(Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PaymentSessionRequest;)Lkotlinx/coroutines/w0;", "sessionToken", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PaymentSessionDetailsResponse;", "retrievePaymentSessionDetails", "(Ljava/lang/String;Ljava/lang/String;)Lkotlinx/coroutines/w0;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface PaymentSessionApiClient {
    @NotNull
    w0<PaymentSessionResponse> establishPaymentSession(@Nullable String swid, @Nullable PaymentSessionRequest sessionRequest) throws IOException;

    @NotNull
    w0<PaymentSessionDetailsResponse> retrievePaymentSessionDetails(@Nullable String swid, @NotNull String sessionToken) throws IOException;
}

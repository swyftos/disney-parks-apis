package com.disney.wdpro.eservices_ui.olci.data.datasource.remote.payment;

import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PaymentSessionDetailsResponse;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PaymentSessionRequest;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PaymentSessionResponse;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H¦@¢\u0006\u0004\b\u0007\u0010\bJ\u001e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00032\u0006\u0010\u000b\u001a\u00020\fH¦@¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/datasource/remote/payment/PaymentSessionRemoteDataSource;", "", "establishPaymentSession", "Lkotlin/Result;", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PaymentSessionResponse;", "request", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PaymentSessionRequest;", "establishPaymentSession-gIAlu-s", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PaymentSessionRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "retrievePaymentSessionDetails", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PaymentSessionDetailsResponse;", "sessionToken", "", "retrievePaymentSessionDetails-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface PaymentSessionRemoteDataSource {
    @Nullable
    /* JADX INFO: renamed from: establishPaymentSession-gIAlu-s, reason: not valid java name */
    Object mo157establishPaymentSessiongIAlus(@Nullable PaymentSessionRequest paymentSessionRequest, @NotNull Continuation<? super Result<? extends PaymentSessionResponse>> continuation);

    @Nullable
    /* JADX INFO: renamed from: retrievePaymentSessionDetails-gIAlu-s, reason: not valid java name */
    Object mo158retrievePaymentSessionDetailsgIAlus(@NotNull String str, @NotNull Continuation<? super Result<? extends PaymentSessionDetailsResponse>> continuation);
}

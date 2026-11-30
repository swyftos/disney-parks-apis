package com.disney.wdpro.eservices_ui.olci.data.datasource.remote.payment;

import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PaymentSessionRequest;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PaymentSessionResponse;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.w0;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PaymentSessionResponse;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.eservices_ui.olci.data.datasource.remote.payment.PaymentSessionRemoteDataSourceImpl$establishPaymentSession$2", f = "PaymentSessionRemoteDataSourceImpl.kt", i = {0, 0, 0}, l = {27}, m = "invokeSuspend", n = {"oAuthToken", "$this$invokeSuspend_u24lambda_u240", "$i$a$-runCatching-PaymentSessionRemoteDataSourceImpl$establishPaymentSession$2$1"}, s = {"L$0", "L$1", "I$0"}, v = 1)
final class PaymentSessionRemoteDataSourceImpl$establishPaymentSession$2 extends SuspendLambda implements Function1<Continuation<? super Result<? extends PaymentSessionResponse>>, Object> {
    final /* synthetic */ PaymentSessionRequest $request;
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ PaymentSessionRemoteDataSourceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PaymentSessionRemoteDataSourceImpl$establishPaymentSession$2(PaymentSessionRemoteDataSourceImpl paymentSessionRemoteDataSourceImpl, PaymentSessionRequest paymentSessionRequest, Continuation<? super PaymentSessionRemoteDataSourceImpl$establishPaymentSession$2> continuation) {
        super(1, continuation);
        this.this$0 = paymentSessionRemoteDataSourceImpl;
        this.$request = paymentSessionRequest;
    }

    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new PaymentSessionRemoteDataSourceImpl$establishPaymentSession$2(this.this$0, this.$request, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object obj2;
        String str;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String authToken = this.this$0.profileUserInfoManager.getAuthToken();
                if (authToken.length() == 0) {
                    Result.Companion companion = Result.Companion;
                    obj2 = Result.constructor-impl(ResultKt.createFailure(new IllegalArgumentException("oAuth token cannot be null or empty")));
                } else {
                    PaymentSessionRemoteDataSourceImpl paymentSessionRemoteDataSourceImpl = this.this$0;
                    PaymentSessionRequest paymentSessionRequest = this.$request;
                    Result.Companion companion2 = Result.Companion;
                    w0<PaymentSessionResponse> w0VarEstablishPaymentSession = paymentSessionRemoteDataSourceImpl.paymentSessionApiClient.establishPaymentSession(paymentSessionRemoteDataSourceImpl.profileUserInfoManager.getSwid(), paymentSessionRequest);
                    this.L$0 = authToken;
                    this.L$1 = SpillingKt.nullOutSpilledVariable(paymentSessionRemoteDataSourceImpl);
                    this.I$0 = 0;
                    this.label = 1;
                    Object objAwait = w0VarEstablishPaymentSession.await(this);
                    if (objAwait == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = objAwait;
                    str = authToken;
                }
                return Result.box-impl(obj2);
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) this.L$0;
            ResultKt.throwOnFailure(obj);
            PaymentSessionResponse paymentSessionResponse = (PaymentSessionResponse) obj;
            paymentSessionResponse.setOauth(str);
            if (paymentSessionResponse.isNullOrEmpty()) {
                throw new IllegalArgumentException("Payment Session response cannot be null or empty");
            }
            obj2 = Result.constructor-impl(paymentSessionResponse);
            return Result.box-impl(obj2);
        } catch (Throwable th) {
            Result.Companion companion3 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    public final Object invoke(Continuation<? super Result<? extends PaymentSessionResponse>> continuation) {
        return create(continuation).invokeSuspend(Unit.INSTANCE);
    }
}

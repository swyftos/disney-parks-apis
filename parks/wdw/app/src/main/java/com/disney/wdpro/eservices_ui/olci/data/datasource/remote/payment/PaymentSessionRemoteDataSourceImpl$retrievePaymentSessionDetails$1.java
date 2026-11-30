package com.disney.wdpro.eservices_ui.olci.data.datasource.remote.payment;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.eservices_ui.olci.data.datasource.remote.payment.PaymentSessionRemoteDataSourceImpl", f = "PaymentSessionRemoteDataSourceImpl.kt", i = {0}, l = {38}, m = "retrievePaymentSessionDetails-gIAlu-s", n = {"sessionToken"}, s = {"L$0"}, v = 1)
final class PaymentSessionRemoteDataSourceImpl$retrievePaymentSessionDetails$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PaymentSessionRemoteDataSourceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PaymentSessionRemoteDataSourceImpl$retrievePaymentSessionDetails$1(PaymentSessionRemoteDataSourceImpl paymentSessionRemoteDataSourceImpl, Continuation<? super PaymentSessionRemoteDataSourceImpl$retrievePaymentSessionDetails$1> continuation) {
        super(continuation);
        this.this$0 = paymentSessionRemoteDataSourceImpl;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo60retrievePaymentSessionDetailsgIAlus = this.this$0.mo60retrievePaymentSessionDetailsgIAlus(null, this);
        return objMo60retrievePaymentSessionDetailsgIAlus == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo60retrievePaymentSessionDetailsgIAlus : Result.box-impl(objMo60retrievePaymentSessionDetailsgIAlus);
    }
}

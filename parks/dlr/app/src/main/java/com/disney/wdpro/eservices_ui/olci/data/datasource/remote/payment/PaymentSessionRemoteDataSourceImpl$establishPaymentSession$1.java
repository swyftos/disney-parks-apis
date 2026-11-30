package com.disney.wdpro.eservices_ui.olci.data.datasource.remote.payment;

import com.disney.wdpro.eservices_ui.key.domain.BluetoothController;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.eservices_ui.olci.data.datasource.remote.payment.PaymentSessionRemoteDataSourceImpl", f = "PaymentSessionRemoteDataSourceImpl.kt", i = {0}, l = {18}, m = "establishPaymentSession-gIAlu-s", n = {"request"}, s = {"L$0"}, v = 1)
final class PaymentSessionRemoteDataSourceImpl$establishPaymentSession$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PaymentSessionRemoteDataSourceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PaymentSessionRemoteDataSourceImpl$establishPaymentSession$1(PaymentSessionRemoteDataSourceImpl paymentSessionRemoteDataSourceImpl, Continuation<? super PaymentSessionRemoteDataSourceImpl$establishPaymentSession$1> continuation) {
        super(continuation);
        this.this$0 = paymentSessionRemoteDataSourceImpl;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= BluetoothController.ERROR;
        Object objMo157establishPaymentSessiongIAlus = this.this$0.mo157establishPaymentSessiongIAlus(null, this);
        return objMo157establishPaymentSessiongIAlus == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo157establishPaymentSessiongIAlus : Result.box-impl(objMo157establishPaymentSessiongIAlus);
    }
}

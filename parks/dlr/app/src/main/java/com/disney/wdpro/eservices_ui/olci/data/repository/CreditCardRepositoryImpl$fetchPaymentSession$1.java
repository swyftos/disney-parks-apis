package com.disney.wdpro.eservices_ui.olci.data.repository;

import com.disney.wdpro.eservices_ui.commons.manager.impl.ResortStaticContentRepositoryImpl;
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
@DebugMetadata(c = "com.disney.wdpro.eservices_ui.olci.data.repository.CreditCardRepositoryImpl", f = "CreditCardRepositoryImpl.kt", i = {0, 0, 0}, l = {ResortStaticContentRepositoryImpl.MINUTES}, m = "fetchPaymentSession-IoAF18A", n = {"paymentLibrarySession", "paymentScreenStaticCopies", "generalErrorScreen"}, s = {"L$0", "L$1", "L$2"}, v = 1)
final class CreditCardRepositoryImpl$fetchPaymentSession$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CreditCardRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CreditCardRepositoryImpl$fetchPaymentSession$1(CreditCardRepositoryImpl creditCardRepositoryImpl, Continuation<? super CreditCardRepositoryImpl$fetchPaymentSession$1> continuation) {
        super(continuation);
        this.this$0 = creditCardRepositoryImpl;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= BluetoothController.ERROR;
        Object objMo175fetchPaymentSessionIoAF18A = this.this$0.mo175fetchPaymentSessionIoAF18A(this);
        return objMo175fetchPaymentSessionIoAF18A == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo175fetchPaymentSessionIoAF18A : Result.box-impl(objMo175fetchPaymentSessionIoAF18A);
    }
}

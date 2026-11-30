package com.disney.wdpro.eservices_ui.olci.data.repository;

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
@DebugMetadata(c = "com.disney.wdpro.eservices_ui.olci.data.repository.CreditCardRepositoryImpl", f = "CreditCardRepositoryImpl.kt", i = {}, l = {85}, m = "fetchPaymentSessionDetails-IoAF18A", n = {}, s = {}, v = 1)
final class CreditCardRepositoryImpl$fetchPaymentSessionDetails$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CreditCardRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CreditCardRepositoryImpl$fetchPaymentSessionDetails$1(CreditCardRepositoryImpl creditCardRepositoryImpl, Continuation<? super CreditCardRepositoryImpl$fetchPaymentSessionDetails$1> continuation) {
        super(continuation);
        this.this$0 = creditCardRepositoryImpl;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo78fetchPaymentSessionDetailsIoAF18A = this.this$0.mo78fetchPaymentSessionDetailsIoAF18A(this);
        return objMo78fetchPaymentSessionDetailsIoAF18A == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo78fetchPaymentSessionDetailsIoAF18A : Result.box-impl(objMo78fetchPaymentSessionDetailsIoAF18A);
    }
}

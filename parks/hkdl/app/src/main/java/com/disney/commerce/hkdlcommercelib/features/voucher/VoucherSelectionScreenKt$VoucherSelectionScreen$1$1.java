package com.disney.commerce.hkdlcommercelib.features.voucher;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.voucher.VoucherSelectionScreenKt$VoucherSelectionScreen$1$1", f = "VoucherSelectionScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class VoucherSelectionScreenKt$VoucherSelectionScreen$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isManual;
    final /* synthetic */ String $scanCode;
    final /* synthetic */ VoucherViewModelV2 $viewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VoucherSelectionScreenKt$VoucherSelectionScreen$1$1(String str, VoucherViewModelV2 voucherViewModelV2, boolean z, Continuation<? super VoucherSelectionScreenKt$VoucherSelectionScreen$1$1> continuation) {
        super(2, continuation);
        this.$scanCode = str;
        this.$viewModel = voucherViewModelV2;
        this.$isManual = z;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VoucherSelectionScreenKt$VoucherSelectionScreen$1$1(this.$scanCode, this.$viewModel, this.$isManual, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (this.$scanCode.length() > 0) {
            this.$viewModel.onScannedVoucher(this.$scanCode, this.$isManual);
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}

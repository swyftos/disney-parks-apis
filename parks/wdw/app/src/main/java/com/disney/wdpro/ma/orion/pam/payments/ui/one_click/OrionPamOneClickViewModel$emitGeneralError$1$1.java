package com.disney.wdpro.ma.orion.pam.payments.ui.one_click;

import com.disney.wdpro.ma.orion.pam.payments.data.content.OrionPamOneClickPaymentScreenContent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamOneClickViewModel$emitGeneralError$1$1", f = "OrionPamOneClickViewModel.kt", i = {1, 2, 2, 2, 2}, l = {685, 686, 704}, m = "invokeSuspend", n = {"email", "email", "phoneNumber", "screenStateFactory", "loadedState"}, s = {"L$0", "L$0", "L$1", "L$2", "L$3"}, v = 1)
final class OrionPamOneClickViewModel$emitGeneralError$1$1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ OrionPamOneClickPaymentScreenContent $it;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ OrionPamOneClickViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OrionPamOneClickViewModel$emitGeneralError$1$1(OrionPamOneClickViewModel orionPamOneClickViewModel, OrionPamOneClickPaymentScreenContent orionPamOneClickPaymentScreenContent, Continuation<? super OrionPamOneClickViewModel$emitGeneralError$1$1> continuation) {
        super(2, continuation);
        this.this$0 = orionPamOneClickViewModel;
        this.$it = orionPamOneClickPaymentScreenContent;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OrionPamOneClickViewModel$emitGeneralError$1$1(this.this$0, this.$it, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:24:0x0088  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0112, code lost:
    
        if (r7.emit(r8, r16) == r1) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) throws kotlin.NoWhenBranchMatchedException {
        /*
            Method dump skipped, instruction units count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.ma.orion.pam.payments.ui.one_click.OrionPamOneClickViewModel$emitGeneralError$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}

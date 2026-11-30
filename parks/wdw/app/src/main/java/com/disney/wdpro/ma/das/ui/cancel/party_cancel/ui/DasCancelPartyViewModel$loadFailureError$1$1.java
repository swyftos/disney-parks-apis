package com.disney.wdpro.ma.das.ui.cancel.party_cancel.ui;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;
import okhttp3.internal.url._UrlKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", _UrlKt.FRAGMENT_ENCODE_SET, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.ma.das.ui.cancel.party_cancel.ui.DasCancelPartyViewModel$loadFailureError$1$1", f = "DasCancelPartyViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class DasCancelPartyViewModel$loadFailureError$1$1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function0<Unit> $retryTask;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DasCancelPartyViewModel$loadFailureError$1$1(Function0<Unit> function0, Continuation<? super DasCancelPartyViewModel$loadFailureError$1$1> continuation) {
        super(2, continuation);
        this.$retryTask = function0;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DasCancelPartyViewModel$loadFailureError$1$1(this.$retryTask, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.$retryTask.invoke();
        return Unit.INSTANCE;
    }

    public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}

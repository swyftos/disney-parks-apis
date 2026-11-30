package com.disney.wdpro.ma.orion.domain.repositories.tipboard;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.w0;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"T", "Lkotlinx/coroutines/p0;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.repositories.tipboard.OrionTipBoardExperiencesAvailabilityRepositoryImpl$awaitWithTimeout$2$1", f = "OrionTipBoardExperiencesAvailabilityRepository.kt", i = {}, l = {173}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class OrionTipBoardExperiencesAvailabilityRepositoryImpl$awaitWithTimeout$2$1<T> extends SuspendLambda implements Function2<p0, Continuation<? super T>, Object> {
    final /* synthetic */ w0<T> $this_awaitWithTimeout;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    OrionTipBoardExperiencesAvailabilityRepositoryImpl$awaitWithTimeout$2$1(w0<? extends T> w0Var, Continuation<? super OrionTipBoardExperiencesAvailabilityRepositoryImpl$awaitWithTimeout$2$1> continuation) {
        super(2, continuation);
        this.$this_awaitWithTimeout = w0Var;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OrionTipBoardExperiencesAvailabilityRepositoryImpl$awaitWithTimeout$2$1(this.$this_awaitWithTimeout, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        w0<T> w0Var = this.$this_awaitWithTimeout;
        this.label = 1;
        Object objAwait = w0Var.await(this);
        return objAwait == coroutine_suspended ? coroutine_suspended : objAwait;
    }

    public final Object invoke(p0 p0Var, Continuation<? super T> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}

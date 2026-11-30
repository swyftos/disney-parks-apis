package com.disney.wdpro.scanner.zxing.client;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, 6, 0})
@DebugMetadata(c = "com.disney.wdpro.scanner.zxing.client.InactivityTimer$InactivityCoroutineTask$execute$1", f = "InactivityTimer.kt", i = {}, l = {68}, m = "invokeSuspend", n = {}, s = {})
final class InactivityTimer$InactivityCoroutineTask$execute$1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ InactivityTimer.InactivityCoroutineTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InactivityTimer$InactivityCoroutineTask$execute$1(InactivityTimer.InactivityCoroutineTask inactivityCoroutineTask, Continuation<? super InactivityTimer$InactivityCoroutineTask$execute$1> continuation) {
        super(2, continuation);
        this.this$0 = inactivityCoroutineTask;
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new InactivityTimer$InactivityCoroutineTask$execute$1(this.this$0, continuation);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            InactivityTimer.InactivityCoroutineTask inactivityCoroutineTask = this.this$0;
            this.label = 1;
            if (inactivityCoroutineTask.doInBackground(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public final Object invoke(@NotNull p0 p0Var, @Nullable Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}

package com.disney.commerce.hkdlcommercelib.extensions;

import android.view.View;
import com.couchbase.lite.internal.core.C4Constants;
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
import kotlinx.coroutines.z0;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.extensions.ViewXKt$slideUpWithFadeOut$2$1", f = "ViewX.kt", i = {}, l = {102}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class ViewXKt$slideUpWithFadeOut$2$1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $fadeOutDelayMs;
    final /* synthetic */ long $fadeOutDuration;
    final /* synthetic */ Function0<Unit> $onEnd;
    final /* synthetic */ long $slideUpDuration;
    final /* synthetic */ View $this_run;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ViewXKt$slideUpWithFadeOut$2$1(View view, long j, long j2, long j3, Function0<Unit> function0, Continuation<? super ViewXKt$slideUpWithFadeOut$2$1> continuation) {
        super(2, continuation);
        this.$this_run = view;
        this.$slideUpDuration = j;
        this.$fadeOutDelayMs = j2;
        this.$fadeOutDuration = j3;
        this.$onEnd = function0;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ViewXKt$slideUpWithFadeOut$2$1(this.$this_run, this.$slideUpDuration, this.$fadeOutDelayMs, this.$fadeOutDuration, this.$onEnd, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ViewXKt.animateSlidingUp(this.$this_run, this.$slideUpDuration);
            long j = this.$slideUpDuration + this.$fadeOutDelayMs;
            this.label = 1;
            if (z0.b(j, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        ViewXKt.fadeOut$default(this.$this_run, this.$fadeOutDuration, null, 2, null);
        Function0<Unit> function0 = this.$onEnd;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}

package com.contentsquare.android.sdk;

import android.app.Activity;
import com.contentsquare.android.R;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.explanation.LongSnapshotExplanationLayoutManager$displayExplanation$1", f = "LongSnapshotExplanationLayoutManager.kt", i = {}, l = {41}, m = "invokeSuspend", n = {}, s = {})
public final class U2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public DialogFragmentC0146c1 a;
    public W2 b;
    public int c;
    public final /* synthetic */ W2 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U2(W2 w2, Continuation<? super U2> continuation) {
        super(2, continuation);
        this.d = w2;
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new U2(this.d, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new U2(this.d, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        DialogFragmentC0146c1 dialogFragmentC0146c1;
        W2 w2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.c;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            W2 w3 = this.d;
            dialogFragmentC0146c1 = new DialogFragmentC0146c1();
            W2 w4 = this.d;
            Activity activity = w4.a.a.get();
            if (activity != null) {
                this.a = dialogFragmentC0146c1;
                this.b = w3;
                this.c = 1;
                if (dialogFragmentC0146c1.a(activity, w4, (Continuation<? super Unit>) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            w2 = w3;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            w2 = this.b;
            dialogFragmentC0146c1 = this.a;
            ResultKt.throwOnFailure(obj);
        }
        w2.d = dialogFragmentC0146c1;
        W2 w5 = this.d;
        Function1<? super C0156d1, Unit> function1 = w5.e;
        if (function1 != null) {
            function1.invoke(new C0156d1(new AbstractC0331u7.a(R.string.contentsquare_snapshot_explanation_title), new AbstractC0331u7.a(R.string.contentsquare_snapshot_explanation_message), new AbstractC0159d4.b(R.drawable.contentsquare_swipe_up), new C0235l0(R.string.contentsquare_snapshot_explanation_button, new V2(w5)), null, 16));
        }
        return Unit.INSTANCE;
    }
}

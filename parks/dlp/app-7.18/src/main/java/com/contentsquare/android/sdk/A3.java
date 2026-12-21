package com.contentsquare.android.sdk;

import com.contentsquare.android.core.communication.compose.ComposeLazyScroller;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.OverlayViewModel$captureComposeLazySnapshot$1", f = "OverlayViewModel.kt", i = {}, l = {181}, m = "invokeSuspend", n = {}, s = {})
public final class A3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int a;
    public final /* synthetic */ H3 b;
    public final /* synthetic */ ComposeLazyScroller c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A3(H3 h3, ComposeLazyScroller composeLazyScroller, Continuation<? super A3> continuation) {
        super(2, continuation);
        this.b = h3;
        this.c = composeLazyScroller;
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new A3(this.b, this.c, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new A3(this.b, this.c, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.a;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            T7 t7 = this.b.e;
            ComposeLazyScroller composeLazyScroller = this.c;
            this.a = 1;
            t7.getClass();
            Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new S7(t7, composeLazyScroller, null), this);
            if (objWithContext != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objWithContext = Unit.INSTANCE;
            }
            if (objWithContext == coroutine_suspended) {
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
}

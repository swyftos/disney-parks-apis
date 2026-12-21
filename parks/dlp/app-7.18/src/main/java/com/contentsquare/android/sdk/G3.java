package com.contentsquare.android.sdk;

import com.contentsquare.android.api.Currencies;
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
@DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.OverlayViewModel$resumeSnapshot$1", f = "OverlayViewModel.kt", i = {}, l = {Currencies.CNY}, m = "invokeSuspend", n = {}, s = {})
public final class G3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int a;
    public final /* synthetic */ H3 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G3(H3 h3, Continuation<? super G3> continuation) {
        super(2, continuation);
        this.b = h3;
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new G3(this.b, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new G3(this.b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0043  */
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object objWithContext;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.a;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            C0270o5 c0270o5 = this.b.b;
            this.a = 1;
            c0270o5.c.a.set(false);
            C0270o5.d dVar = c0270o5.e;
            if (dVar != null) {
                c0270o5.e = null;
                objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new C0280p5(dVar, null), this);
                if (objWithContext != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objWithContext = Unit.INSTANCE;
                }
            } else {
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

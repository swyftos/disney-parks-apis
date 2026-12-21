package com.contentsquare.android.sdk;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.YieldKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.captureusecase.RegularSnapshotCaptureUseCase$capture$2", f = "RegularSnapshotCaptureUseCase.kt", i = {1}, l = {14, 16}, m = "invokeSuspend", n = {"throwable"}, s = {"L$2"})
public final class F4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Unit>>, Object> {
    public G4 a;
    public Throwable b;
    public int c;
    public /* synthetic */ Object d;
    public final /* synthetic */ G4 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F4(G4 g4, Continuation<? super F4> continuation) {
        super(2, continuation);
        this.e = g4;
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        F4 f4 = new F4(this.e, continuation);
        f4.d = obj;
        return f4;
    }

    public final Object invoke(Object obj, Object obj2) {
        F4 f4 = new F4(this.e, (Continuation) obj2);
        f4.d = (CoroutineScope) obj;
        return f4.invokeSuspend(Unit.INSTANCE);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object obj2;
        G4 g4;
        Object obj3;
        Throwable th;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.c;
        try {
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    th = this.b;
                    g4 = this.a;
                    obj3 = this.d;
                    ResultKt.throwOnFailure(obj);
                }
                g4.a.a(th);
                obj2 = obj3;
                return Result.box-impl(obj2);
            }
            ResultKt.throwOnFailure(obj);
            G4 g5 = this.e;
            Result.Companion companion = Result.Companion;
            E4 e4 = g5.a;
            AbstractC0161d6.c cVar = AbstractC0161d6.c.a;
            this.c = 1;
            if (e4.a(cVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj2 = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        g4 = this.e;
        Throwable th3 = Result.exceptionOrNull-impl(obj2);
        if (th3 != null) {
            this.d = obj2;
            this.a = g4;
            this.b = th3;
            this.c = 2;
            if (YieldKt.yield(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj3 = obj2;
            th = th3;
            g4.a.a(th);
            obj2 = obj3;
        }
        return Result.box-impl(obj2);
    }
}

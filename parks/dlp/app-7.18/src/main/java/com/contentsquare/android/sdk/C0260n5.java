package com.contentsquare.android.sdk;

import android.graphics.Point;
import android.view.View;
import com.contentsquare.android.core.features.logging.Logger;
import java.lang.ref.WeakReference;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.YieldKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.n5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.captureusecase.ScrollViewCaptureUseCase$capture$2", f = "ScrollViewCaptureUseCase.kt", i = {2}, l = {37, 42, 49}, m = "invokeSuspend", n = {"throwable"}, s = {"L$2"})
public final class C0260n5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Unit>>, Object> {
    public Object a;
    public Object b;
    public int c;
    public /* synthetic */ Object d;
    public final /* synthetic */ C0270o5 e;
    public final /* synthetic */ AbstractC0348w5 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0260n5(C0270o5 c0270o5, AbstractC0348w5 abstractC0348w5, Continuation<? super C0260n5> continuation) {
        super(2, continuation);
        this.e = c0270o5;
        this.f = abstractC0348w5;
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        C0260n5 c0260n5 = new C0260n5(this.e, this.f, continuation);
        c0260n5.d = obj;
        return c0260n5;
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((CoroutineScope) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:48:0x010c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x010d  */
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object obj2;
        C0270o5 c0270o5;
        Throwable th;
        Object obj3;
        Throwable th2;
        C0270o5 c0270o6;
        AbstractC0348w5 abstractC0348w5;
        C0270o5 c0270o7;
        Point point;
        Unit unitD;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.c;
        try {
            if (i != 0) {
                if (i == 1) {
                    c0270o6 = (C0270o5) this.b;
                    abstractC0348w5 = (AbstractC0348w5) this.a;
                    c0270o7 = (C0270o5) this.d;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                        unitD = Unit.INSTANCE;
                        obj2 = Result.constructor-impl(unitD);
                        c0270o5 = this.e;
                        th = Result.exceptionOrNull-impl(obj2);
                        if (th != null) {
                            this.d = obj2;
                            this.a = c0270o5;
                            this.b = th;
                            this.c = 3;
                            if (YieldKt.yield(this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            obj3 = obj2;
                            th2 = th;
                        }
                        return Result.box-impl(obj2);
                    }
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    th2 = (Throwable) this.b;
                    c0270o5 = (C0270o5) this.a;
                    obj3 = this.d;
                    ResultKt.throwOnFailure(obj);
                }
                c0270o5.a.a(th2);
                obj2 = obj3;
                return Result.box-impl(obj2);
            }
            ResultKt.throwOnFailure(obj);
            c0270o6 = this.e;
            abstractC0348w5 = this.f;
            Result.Companion companion = Result.Companion;
            c0270o6.c.a.set(false);
            View viewA = abstractC0348w5.a();
            c0270o6.b.getClass();
            Intrinsics.checkNotNullParameter(viewA, "view");
            c0270o6.g = new C0332u8.a(new WeakReference(viewA), new Point(viewA.getScrollX(), viewA.getScrollY()));
            C0369z c0369z = c0270o6.d;
            this.d = c0270o6;
            this.a = abstractC0348w5;
            this.b = c0270o6;
            this.c = 1;
            obj = c0369z.a(abstractC0348w5, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            c0270o7 = c0270o6;
            c0270o6.f = (C0369z.a) obj;
            c0270o7.getClass();
            View viewA2 = abstractC0348w5.a();
            if (abstractC0348w5 instanceof AbstractC0348w5.a) {
                point = new Point(viewA2.getScrollX(), 0);
            } else {
                if (!(abstractC0348w5 instanceof AbstractC0348w5.b ? true : abstractC0348w5 instanceof AbstractC0348w5.c)) {
                    throw new NoWhenBranchMatchedException();
                }
                point = new Point(0, viewA2.getScrollY());
            }
            if (point.x < 0 || point.y < 0) {
                unitD = new Logger(null, 1, null).d("Unable to determine target scroll coordinates");
            } else {
                this.d = null;
                this.a = null;
                this.b = null;
                this.c = 2;
                if (C0270o5.a(c0270o7, point, abstractC0348w5, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                unitD = Unit.INSTANCE;
            }
            obj2 = Result.constructor-impl(unitD);
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th3));
        }
        c0270o5 = this.e;
        th = Result.exceptionOrNull-impl(obj2);
        if (th != null) {
            this.d = obj2;
            this.a = c0270o5;
            this.b = th;
            this.c = 3;
            if (YieldKt.yield(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj3 = obj2;
            th2 = th;
            c0270o5.a.a(th2);
            obj2 = obj3;
        }
        return Result.box-impl(obj2);
    }
}

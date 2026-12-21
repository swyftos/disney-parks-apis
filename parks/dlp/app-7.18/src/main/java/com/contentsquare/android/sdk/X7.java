package com.contentsquare.android.sdk;

import androidx.profileinstaller.ProfileVersion;
import androidx.work.impl.WorkDatabaseVersions;
import com.contentsquare.android.core.communication.compose.ComposePageScroller;
import java.util.UUID;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.YieldKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.captureusecase.VerticalComposeScrollUseCase$capture$2", f = "VerticalComposeScrollUseCase.kt", i = {1}, l = {WorkDatabaseVersions.VERSION_19, ProfileVersion.MAX_SUPPORTED_SDK}, m = "invokeSuspend", n = {"throwable"}, s = {"L$2"})
public final class X7 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Unit>>, Object> {
    public Y7 a;
    public Throwable b;
    public int c;
    public /* synthetic */ Object d;
    public final /* synthetic */ ComposePageScroller e;
    public final /* synthetic */ Y7 f;

    @DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.captureusecase.VerticalComposeScrollUseCase$capture$2$1$1", f = "VerticalComposeScrollUseCase.kt", i = {0}, l = {20, 29}, m = "invokeSuspend", n = {"page"}, s = {"I$0"})
    public static final class a extends SuspendLambda implements Function2<Integer, Continuation<? super Unit>, Object> {
        public int a;
        public /* synthetic */ int b;
        public final /* synthetic */ Y7 c;
        public final /* synthetic */ String d;
        public final /* synthetic */ ComposePageScroller e;

        /* JADX INFO: renamed from: com.contentsquare.android.sdk.X7$a$a, reason: collision with other inner class name */
        public static final class C0031a extends Lambda implements Function0<Unit> {
            public final /* synthetic */ Y7 a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0031a(Y7 y7) {
                super(0);
                this.a = y7;
            }

            public final Object invoke() {
                this.a.a.a.tryEmit(Z4.d.a);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Y7 y7, String str, ComposePageScroller composePageScroller, Continuation<? super a> continuation) {
            super(2, continuation);
            this.c = y7;
            this.d = str;
            this.e = composePageScroller;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            a aVar = new a(this.c, this.d, this.e, continuation);
            aVar.b = ((Number) obj).intValue();
            return aVar;
        }

        public final Object invoke(Object obj, Object obj2) {
            return create(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            int i;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.a;
            if (i2 != 0) {
                if (i2 == 1) {
                    i = this.b;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            i = this.b;
            Y7 y7 = this.c;
            C0171e6 c0171e6 = y7.b;
            C0031a c0031a = new C0031a(y7);
            this.b = i;
            this.a = 1;
            if (c0171e6.a(c0031a, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            AbstractC0161d6.b bVar = new AbstractC0161d6.b(this.d, i, this.e);
            this.c.a.a.tryEmit(new Z4.e(bVar.b, bVar.c.getNumberOfPages()));
            W7 w7 = this.c.a;
            this.a = 2;
            if (w7.a(bVar, (Continuation<? super Unit>) this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X7(ComposePageScroller composePageScroller, Y7 y7, Continuation<? super X7> continuation) {
        super(2, continuation);
        this.e = composePageScroller;
        this.f = y7;
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        X7 x7 = new X7(this.e, this.f, continuation);
        x7.d = obj;
        return x7;
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((CoroutineScope) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object obj2;
        Y7 y7;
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
                    y7 = this.a;
                    obj3 = this.d;
                    ResultKt.throwOnFailure(obj);
                }
                y7.a.a(th);
                obj2 = obj3;
                return Result.box-impl(obj2);
            }
            ResultKt.throwOnFailure(obj);
            ComposePageScroller composePageScroller = this.e;
            Y7 y8 = this.f;
            Result.Companion companion = Result.Companion;
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
            a aVar = new a(y8, string, composePageScroller, null);
            this.c = 1;
            if (composePageScroller.scrollForCapture(aVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj2 = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        y7 = this.f;
        Throwable th3 = Result.exceptionOrNull-impl(obj2);
        if (th3 != null) {
            this.d = obj2;
            this.a = y7;
            this.b = th3;
            this.c = 2;
            if (YieldKt.yield(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj3 = obj2;
            th = th3;
            y7.a.a(th);
            obj2 = obj3;
        }
        return Result.box-impl(obj2);
    }
}

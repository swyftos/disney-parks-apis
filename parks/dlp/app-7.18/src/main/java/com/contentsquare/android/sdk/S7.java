package com.contentsquare.android.sdk;

import android.graphics.Rect;
import android.graphics.RectF;
import ch.qos.logback.core.CoreConstants;
import com.contentsquare.android.api.Currencies;
import com.contentsquare.android.core.communication.compose.ComposeLazyScroller;
import com.contentsquare.android.core.communication.compose.ViewNode;
import com.contentsquare.android.core.features.preferences.PreferencesKey;
import java.util.List;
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
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.YieldKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.captureusecase.VerticalComposeLazyUseCase$capture$2", f = "VerticalComposeLazyUseCase.kt", i = {1}, l = {29, Currencies.AMD}, m = "invokeSuspend", n = {"throwable"}, s = {"L$2"})
public final class S7 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Unit>>, Object> {
    public T7 a;
    public Throwable b;
    public int c;
    public /* synthetic */ Object d;
    public final /* synthetic */ T7 e;
    public final /* synthetic */ ComposeLazyScroller f;

    @DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.captureusecase.VerticalComposeLazyUseCase$capture$2$1$1", f = "VerticalComposeLazyUseCase.kt", i = {0, 0, 0, 0, 0, 1}, l = {30, 41, 48}, m = "invokeSuspend", n = {"itemsToProcess", "pageRect", "itemsCount", "processedItemsCount", "isLastPage", CoreConstants.CONTEXT_SCOPE_VALUE}, s = {"L$0", "L$1", "I$0", "I$1", "Z$0", "L$0"})
    @SourceDebugExtension({"SMAP\nVerticalComposeLazyUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VerticalComposeLazyUseCase.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/ui/overlay/captureusecase/VerticalComposeLazyUseCase$capture$2$1$1\n+ 2 Rect.kt\nandroidx/core/graphics/RectKt\n*L\n1#1,56:1\n337#2,10:57\n*S KotlinDebug\n*F\n+ 1 VerticalComposeLazyUseCase.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/ui/overlay/captureusecase/VerticalComposeLazyUseCase$capture$2$1$1\n*L\n36#1:57,10\n*E\n"})
    public static final class a extends SuspendLambda implements Function6<Integer, Integer, List<? extends ViewNode>, Rect, Boolean, Continuation<? super Unit>, Object> {
        public int a;
        public /* synthetic */ int b;
        public /* synthetic */ int c;
        public /* synthetic */ Object d;
        public /* synthetic */ Rect e;
        public /* synthetic */ boolean f;
        public final /* synthetic */ long g;
        public final /* synthetic */ String h;
        public final /* synthetic */ ComposeLazyScroller i;
        public final /* synthetic */ T7 j;

        /* JADX INFO: renamed from: com.contentsquare.android.sdk.S7$a$a, reason: collision with other inner class name */
        public static final class C0030a extends Lambda implements Function0<Unit> {
            public final /* synthetic */ T7 a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0030a(T7 t7) {
                super(0);
                this.a = t7;
            }

            public final Object invoke() {
                this.a.a.a.tryEmit(Z4.d.a);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(long j, String str, ComposeLazyScroller composeLazyScroller, T7 t7, Continuation<? super a> continuation) {
            super(6, continuation);
            this.g = j;
            this.h = str;
            this.i = composeLazyScroller;
            this.j = t7;
        }

        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
            int iIntValue = ((Number) obj).intValue();
            int iIntValue2 = ((Number) obj2).intValue();
            boolean zBooleanValue = ((Boolean) obj5).booleanValue();
            a aVar = new a(this.g, this.h, this.i, this.j, (Continuation) obj6);
            aVar.b = iIntValue;
            aVar.c = iIntValue2;
            aVar.d = (List) obj3;
            aVar.e = (Rect) obj4;
            aVar.f = zBooleanValue;
            return aVar.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:21:0x00c2 A[RETURN] */
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            int i;
            int i2;
            Rect rect;
            List list;
            boolean z;
            AbstractC0161d6.a aVar;
            Q7 q7;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i3 = this.a;
            if (i3 != 0) {
                if (i3 == 1) {
                    boolean z2 = this.f;
                    int i4 = this.c;
                    int i5 = this.b;
                    Rect rect2 = this.e;
                    List list2 = (List) this.d;
                    ResultKt.throwOnFailure(obj);
                    z = z2;
                    i = i4;
                    i2 = i5;
                    rect = rect2;
                    list = list2;
                } else if (i3 == 2) {
                    aVar = (AbstractC0161d6.a) this.d;
                    ResultKt.throwOnFailure(obj);
                    this.j.a.a.tryEmit(new Z4.e(aVar.d, aVar.c));
                    q7 = this.j.a;
                    this.d = null;
                    this.a = 3;
                    if (q7.a(aVar, (Continuation<? super Unit>) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i3 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            int i6 = this.b;
            int i7 = this.c;
            List list3 = (List) this.d;
            Rect rect3 = this.e;
            boolean z3 = this.f;
            long j = this.g;
            this.d = list3;
            this.e = rect3;
            this.b = i6;
            this.c = i7;
            this.f = z3;
            this.a = 1;
            if (DelayKt.delay-VtjQ1oo(j, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            i = i7;
            i2 = i6;
            rect = rect3;
            list = list3;
            z = z3;
            String str = this.h;
            ComposeLazyScroller composeLazyScroller = this.i;
            RectF rectF = new RectF(composeLazyScroller.getScrollableRect());
            Rect rect4 = new Rect();
            rectF.roundOut(rect4);
            aVar = new AbstractC0161d6.a(str, composeLazyScroller, i2, i, rect4, list, rect, z);
            T7 t7 = this.j;
            C0171e6 c0171e6 = t7.b;
            C0030a c0030a = new C0030a(t7);
            this.d = aVar;
            this.e = null;
            this.a = 2;
            if (c0171e6.a(c0030a, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            this.j.a.a.tryEmit(new Z4.e(aVar.d, aVar.c));
            q7 = this.j.a;
            this.d = null;
            this.a = 3;
            if (q7.a(aVar, (Continuation<? super Unit>) this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S7(T7 t7, ComposeLazyScroller composeLazyScroller, Continuation<? super S7> continuation) {
        super(2, continuation);
        this.e = t7;
        this.f = composeLazyScroller;
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        S7 s7 = new S7(this.e, this.f, continuation);
        s7.d = obj;
        return s7;
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((CoroutineScope) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object obj2;
        T7 t7;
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
                    t7 = this.a;
                    obj3 = this.d;
                    ResultKt.throwOnFailure(obj);
                }
                t7.a.a(th);
                obj2 = obj3;
                return Result.box-impl(obj2);
            }
            ResultKt.throwOnFailure(obj);
            T7 t8 = this.e;
            ComposeLazyScroller composeLazyScroller = this.f;
            Result.Companion companion = Result.Companion;
            Duration.Companion companion2 = Duration.Companion;
            long duration = DurationKt.toDuration(t8.c.getInt(PreferencesKey.CLIENT_MODE_LONG_SNAPSHOT_SCROLL_DELAY_MILLISECONDS, 0), DurationUnit.MILLISECONDS);
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
            a aVar = new a(duration, string, composeLazyScroller, t8, null);
            this.c = 1;
            if (composeLazyScroller.scrollForCapture(aVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj2 = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion3 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        t7 = this.e;
        Throwable th3 = Result.exceptionOrNull-impl(obj2);
        if (th3 != null) {
            this.d = obj2;
            this.a = t7;
            this.b = th3;
            this.c = 2;
            if (YieldKt.yield(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj3 = obj2;
            th = th3;
            t7.a.a(th);
            obj2 = obj3;
        }
        return Result.box-impl(obj2);
    }
}

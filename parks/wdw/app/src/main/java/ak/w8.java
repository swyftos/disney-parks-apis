package ak;

import android.graphics.Rect;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.captureusecase.VerticalComposeLazyUseCase$capture$2", f = "VerticalComposeLazyUseCase.kt", i = {1}, l = {29, 51}, m = "invokeSuspend", n = {"throwable"}, s = {"L$2"})
public final class w8 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Result<? extends Unit>>, Object> {
    public h9 o;
    public Throwable p;
    public int q;
    public /* synthetic */ Object r;
    public final /* synthetic */ h9 s;
    public final /* synthetic */ ui.b t;

    @DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.captureusecase.VerticalComposeLazyUseCase$capture$2$1$1", f = "VerticalComposeLazyUseCase.kt", i = {0, 0, 0, 0, 0, 1}, l = {30, 41, 48}, m = "invokeSuspend", n = {"itemsToProcess", "pageRect", "itemsCount", "processedItemsCount", "isLastPage", "context"}, s = {"L$0", "L$1", "I$0", "I$1", "Z$0", "L$0"})
    @SourceDebugExtension({"SMAP\nVerticalComposeLazyUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VerticalComposeLazyUseCase.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/ui/overlay/captureusecase/VerticalComposeLazyUseCase$capture$2$1$1\n+ 2 Rect.kt\nandroidx/core/graphics/RectKt\n*L\n1#1,56:1\n337#2,10:57\n*S KotlinDebug\n*F\n+ 1 VerticalComposeLazyUseCase.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/ui/overlay/captureusecase/VerticalComposeLazyUseCase$capture$2$1$1\n*L\n36#1:57,10\n*E\n"})
    public static final class a extends SuspendLambda implements Function6<Integer, Integer, List<? extends ui.e>, Rect, Boolean, Continuation<? super Unit>, Object> {
        public int o;
        public /* synthetic */ int p;
        public /* synthetic */ int q;
        public /* synthetic */ Object r;
        public /* synthetic */ Rect s;
        public /* synthetic */ boolean t;
        public final /* synthetic */ long u;
        public final /* synthetic */ String v;
        public final /* synthetic */ ui.b w;
        public final /* synthetic */ h9 x;

        /* JADX INFO: renamed from: ak.w8$a$a, reason: collision with other inner class name */
        public static final class C0017a extends Lambda implements Function0<Unit> {
            public final /* synthetic */ h9 l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0017a(h9 h9Var) {
                super(0);
                this.l = h9Var;
            }

            public final Object invoke() {
                this.l.a.a.h(t1.d.a);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(long j, String str, ui.b bVar, h9 h9Var, Continuation<? super a> continuation) {
            super(6, continuation);
            this.u = j;
            this.v = str;
            this.w = bVar;
            this.x = h9Var;
        }

        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
            int iIntValue = ((Number) obj).intValue();
            int iIntValue2 = ((Number) obj2).intValue();
            boolean zBooleanValue = ((Boolean) obj5).booleanValue();
            a aVar = new a(this.u, this.v, this.w, this.x, (Continuation) obj6);
            aVar.p = iIntValue;
            aVar.q = iIntValue2;
            aVar.r = (List) obj3;
            aVar.s = (Rect) obj4;
            aVar.t = zBooleanValue;
            return aVar.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x00bc, code lost:
        
            if (r5.b(r2, r20) == r1) goto L23;
         */
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r21) {
            /*
                r20 = this;
                r0 = r20
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.o
                r3 = 0
                r4 = 3
                r5 = 2
                r6 = 1
                if (r2 == 0) goto L42
                if (r2 == r6) goto L2a
                if (r2 == r5) goto L21
                if (r2 != r4) goto L19
                kotlin.ResultKt.throwOnFailure(r21)
                goto Lbf
            L19:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L21:
                java.lang.Object r2 = r0.r
                ak.k7$a r2 = (ak.k7.a) r2
                kotlin.ResultKt.throwOnFailure(r21)
                goto L9e
            L2a:
                boolean r2 = r0.t
                int r6 = r0.q
                int r7 = r0.p
                android.graphics.Rect r8 = r0.s
                java.lang.Object r9 = r0.r
                java.util.List r9 = (java.util.List) r9
                kotlin.ResultKt.throwOnFailure(r21)
                r19 = r2
                r15 = r6
            L3c:
                r14 = r7
                r18 = r8
                r17 = r9
                goto L6b
            L42:
                kotlin.ResultKt.throwOnFailure(r21)
                int r7 = r0.p
                int r2 = r0.q
                java.lang.Object r8 = r0.r
                r9 = r8
                java.util.List r9 = (java.util.List) r9
                android.graphics.Rect r8 = r0.s
                boolean r10 = r0.t
                long r11 = r0.u
                r0.r = r9
                r0.s = r8
                r0.p = r7
                r0.q = r2
                r0.t = r10
                r0.o = r6
                java.lang.Object r6 = kotlinx.coroutines.z0.c(r11, r0)
                if (r6 != r1) goto L67
                goto Lbe
            L67:
                r15 = r2
                r19 = r10
                goto L3c
            L6b:
                ak.k7$a r11 = new ak.k7$a
                java.lang.String r12 = r0.v
                ui.b r13 = r0.w
                android.graphics.Rect r2 = r13.a()
                android.graphics.RectF r6 = new android.graphics.RectF
                r6.<init>(r2)
                android.graphics.Rect r2 = new android.graphics.Rect
                r2.<init>()
                r6.roundOut(r2)
                r16 = r2
                r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19)
                ak.h9 r2 = r0.x
                ak.i8 r6 = r2.b
                ak.w8$a$a r7 = new ak.w8$a$a
                r7.<init>(r2)
                r0.r = r11
                r0.s = r3
                r0.o = r5
                java.lang.Object r2 = r6.a(r7, r0)
                if (r2 != r1) goto L9d
                goto Lbe
            L9d:
                r2 = r11
            L9e:
                ak.h9 r5 = r0.x
                ak.r5 r5 = r5.a
                int r6 = r2.d
                int r7 = r2.c
                po0.d0<ak.t1> r5 = r5.a
                ak.t1$e r8 = new ak.t1$e
                r8.<init>(r6, r7)
                r5.h(r8)
                ak.h9 r5 = r0.x
                ak.r5 r5 = r5.a
                r0.r = r3
                r0.o = r4
                java.lang.Object r0 = r5.b(r2, r0)
                if (r0 != r1) goto Lbf
            Lbe:
                return r1
            Lbf:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: ak.w8.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w8(h9 h9Var, ui.b bVar, Continuation<? super w8> continuation) {
        super(2, continuation);
        this.s = h9Var;
        this.t = bVar;
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        w8 w8Var = new w8(this.s, this.t, continuation);
        w8Var.r = obj;
        return w8Var;
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((kotlinx.coroutines.p0) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object obj2;
        Object obj3;
        h9 h9Var;
        Throwable th2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.q;
        try {
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    th2 = this.p;
                    h9Var = this.o;
                    obj3 = this.r;
                    ResultKt.throwOnFailure(obj);
                }
                h9Var.a.d(th2);
                obj2 = obj3;
                return Result.box-impl(obj2);
            }
            ResultKt.throwOnFailure(obj);
            h9 h9Var2 = this.s;
            ui.b bVar = this.t;
            Result.Companion companion = Result.Companion;
            Duration.Companion companion2 = Duration.Companion;
            long duration = DurationKt.toDuration(h9Var2.c.d(dj.c.CLIENT_MODE_LONG_SNAPSHOT_SCROLL_DELAY_MILLISECONDS, 0), DurationUnit.MILLISECONDS);
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
            a aVar = new a(duration, string, bVar, h9Var2, null);
            this.q = 1;
            if (bVar.b(aVar, this) == coroutine_suspended) {
            }
            return coroutine_suspended;
            obj2 = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th3) {
            Result.Companion companion3 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th3));
        }
        h9 h9Var3 = this.s;
        Throwable th4 = Result.exceptionOrNull-impl(obj2);
        if (th4 != null) {
            this.r = obj2;
            this.o = h9Var3;
            this.p = th4;
            this.q = 2;
            if (kotlinx.coroutines.s3.a(this) != coroutine_suspended) {
                obj3 = obj2;
                h9Var = h9Var3;
                th2 = th4;
                h9Var.a.d(th2);
                obj2 = obj3;
            }
            return coroutine_suspended;
        }
        return Result.box-impl(obj2);
    }
}

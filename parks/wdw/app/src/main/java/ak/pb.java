package ak;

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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.captureusecase.VerticalComposeScrollUseCase$capture$2", f = "VerticalComposeScrollUseCase.kt", i = {1}, l = {19, 34}, m = "invokeSuspend", n = {"throwable"}, s = {"L$2"})
public final class pb extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Result<? extends Unit>>, Object> {
    public bc o;
    public Throwable p;
    public int q;
    public /* synthetic */ Object r;
    public final /* synthetic */ ui.c s;
    public final /* synthetic */ bc t;

    @DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.captureusecase.VerticalComposeScrollUseCase$capture$2$1$1", f = "VerticalComposeScrollUseCase.kt", i = {0}, l = {20, 29}, m = "invokeSuspend", n = {"page"}, s = {"I$0"})
    public static final class a extends SuspendLambda implements Function2<Integer, Continuation<? super Unit>, Object> {
        public int o;
        public /* synthetic */ int p;
        public final /* synthetic */ bc q;
        public final /* synthetic */ String r;
        public final /* synthetic */ ui.c s;

        /* JADX INFO: renamed from: ak.pb$a$a, reason: collision with other inner class name */
        public static final class C0012a extends Lambda implements Function0<Unit> {
            public final /* synthetic */ bc l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0012a(bc bcVar) {
                super(0);
                this.l = bcVar;
            }

            public final Object invoke() {
                this.l.a.a.h(t1.d.a);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(bc bcVar, String str, ui.c cVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.q = bcVar;
            this.r = str;
            this.s = cVar;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            a aVar = new a(this.q, this.r, this.s, continuation);
            aVar.p = ((Number) obj).intValue();
            return aVar;
        }

        public final Object invoke(Object obj, Object obj2) {
            return create(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0062, code lost:
        
            if (r1.b(r7, r6) == r0) goto L15;
         */
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.o
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L20
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r7)
                goto L65
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1a:
                int r1 = r6.p
                kotlin.ResultKt.throwOnFailure(r7)
                goto L39
            L20:
                kotlin.ResultKt.throwOnFailure(r7)
                int r1 = r6.p
                ak.bc r7 = r6.q
                ak.i8 r4 = r7.b
                ak.pb$a$a r5 = new ak.pb$a$a
                r5.<init>(r7)
                r6.p = r1
                r6.o = r3
                java.lang.Object r7 = r4.a(r5, r6)
                if (r7 != r0) goto L39
                goto L64
            L39:
                ak.k7$b r7 = new ak.k7$b
                java.lang.String r3 = r6.r
                ui.c r4 = r6.s
                r7.<init>(r3, r1, r4)
                ak.bc r1 = r6.q
                ak.cb r1 = r1.a
                int r3 = r7.b
                ui.c r4 = r7.c
                int r4 = r4.getNumberOfPages()
                po0.d0<ak.t1> r1 = r1.a
                ak.t1$e r5 = new ak.t1$e
                r5.<init>(r3, r4)
                r1.h(r5)
                ak.bc r1 = r6.q
                ak.cb r1 = r1.a
                r6.o = r2
                java.lang.Object r6 = r1.b(r7, r6)
                if (r6 != r0) goto L65
            L64:
                return r0
            L65:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: ak.pb.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pb(ui.c cVar, bc bcVar, Continuation<? super pb> continuation) {
        super(2, continuation);
        this.s = cVar;
        this.t = bcVar;
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        pb pbVar = new pb(this.s, this.t, continuation);
        pbVar.r = obj;
        return pbVar;
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((kotlinx.coroutines.p0) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object obj2;
        bc bcVar;
        Object obj3;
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
                    bcVar = this.o;
                    obj3 = this.r;
                    ResultKt.throwOnFailure(obj);
                }
                bcVar.a.d(th2);
                obj2 = obj3;
                return Result.box-impl(obj2);
            }
            ResultKt.throwOnFailure(obj);
            ui.c cVar = this.s;
            bc bcVar2 = this.t;
            Result.Companion companion = Result.Companion;
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
            a aVar = new a(bcVar2, string, cVar, null);
            this.q = 1;
            if (cVar.e(aVar, this) == coroutine_suspended) {
            }
            return coroutine_suspended;
            obj2 = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th3));
        }
        bcVar = this.t;
        Throwable th4 = Result.exceptionOrNull-impl(obj2);
        if (th4 != null) {
            this.r = obj2;
            this.o = bcVar;
            this.p = th4;
            this.q = 2;
            if (kotlinx.coroutines.s3.a(this) != coroutine_suspended) {
                obj3 = obj2;
                th2 = th4;
                bcVar.a.d(th2);
                obj2 = obj3;
            }
            return coroutine_suspended;
        }
        return Result.box-impl(obj2);
    }
}

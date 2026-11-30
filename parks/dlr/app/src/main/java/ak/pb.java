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
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            int i;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.o;
            if (i2 != 0) {
                if (i2 == 1) {
                    i = this.p;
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
            i = this.p;
            bc bcVar = this.q;
            i8 i8Var = bcVar.b;
            C0012a c0012a = new C0012a(bcVar);
            this.p = i;
            this.o = 1;
            if (i8Var.a(c0012a, this) != coroutine_suspended) {
            }
            return coroutine_suspended;
            k7.b bVar = new k7.b(this.r, i, this.s);
            this.q.a.a.h(new t1.e(bVar.b, bVar.c.getNumberOfPages()));
            cb cbVar = this.q.a;
            this.o = 2;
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

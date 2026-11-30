package yj;

import com.baidu.platform.comapi.map.MapBundleKey;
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

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.captureusecase.VerticalComposeScrollUseCase$capture$2", f = "VerticalComposeScrollUseCase.kt", i = {1}, l = {19, 34}, m = "invokeSuspend", n = {"throwable"}, s = {"L$2"})
public final class pb extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Result<? extends Unit>>, Object> {
    public bc j;
    public Throwable k;
    public int l;
    public /* synthetic */ Object m;
    public final /* synthetic */ si.c n;
    public final /* synthetic */ bc o;

    @DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.captureusecase.VerticalComposeScrollUseCase$capture$2$1$1", f = "VerticalComposeScrollUseCase.kt", i = {0}, l = {20, MapBundleKey.MapLayerType.EMAP_SHARELOCATIONBUBBLE}, m = "invokeSuspend", n = {"page"}, s = {"I$0"})
    public static final class a extends SuspendLambda implements Function2<Integer, Continuation<? super Unit>, Object> {
        public int j;
        public /* synthetic */ int k;
        public final /* synthetic */ bc l;
        public final /* synthetic */ String m;
        public final /* synthetic */ si.c n;

        /* JADX INFO: renamed from: yj.pb$a$a, reason: collision with other inner class name */
        public static final class C0321a extends Lambda implements Function0<Unit> {
            public final /* synthetic */ bc a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0321a(bc bcVar) {
                super(0);
                this.a = bcVar;
            }

            public final Object invoke() {
                this.a.a.a.h(t1.d.a);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(bc bcVar, String str, si.c cVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.l = bcVar;
            this.m = str;
            this.n = cVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.l, this.m, this.n, continuation);
            aVar.k = ((Number) obj).intValue();
            return aVar;
        }

        public final Object invoke(Object obj, Object obj2) {
            return create(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0062, code lost:
        
            if (r1.b(r7, r6) == r0) goto L15;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            int i;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.j;
            if (i2 != 0) {
                if (i2 == 1) {
                    i = this.k;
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
            i = this.k;
            bc bcVar = this.l;
            i8 i8Var = bcVar.b;
            C0321a c0321a = new C0321a(bcVar);
            this.k = i;
            this.j = 1;
            if (i8Var.a(c0321a, this) != coroutine_suspended) {
            }
            return coroutine_suspended;
            k7.b bVar = new k7.b(this.m, i, this.n);
            this.l.a.a.h(new t1.e(bVar.b, bVar.c.getNumberOfPages()));
            cb cbVar = this.l.a;
            this.j = 2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pb(si.c cVar, bc bcVar, Continuation<? super pb> continuation) {
        super(2, continuation);
        this.n = cVar;
        this.o = bcVar;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        pb pbVar = new pb(this.n, this.o, continuation);
        pbVar.m = obj;
        return pbVar;
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((kotlinx.coroutines.p0) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        Object obj2;
        bc bcVar;
        Object obj3;
        Throwable th2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.l;
        try {
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    th2 = this.k;
                    bcVar = this.j;
                    obj3 = this.m;
                    ResultKt.throwOnFailure(obj);
                }
                bcVar.a.c(th2);
                obj2 = obj3;
                return Result.box-impl(obj2);
            }
            ResultKt.throwOnFailure(obj);
            si.c cVar = this.n;
            bc bcVar2 = this.o;
            Result.Companion companion = Result.Companion;
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
            a aVar = new a(bcVar2, string, cVar, null);
            this.l = 1;
            if (cVar.e(aVar, this) == coroutine_suspended) {
            }
            return coroutine_suspended;
            obj2 = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th3));
        }
        bcVar = this.o;
        Throwable th4 = Result.exceptionOrNull-impl(obj2);
        if (th4 != null) {
            this.m = obj2;
            this.j = bcVar;
            this.k = th4;
            this.l = 2;
            if (kotlinx.coroutines.s3.a(this) != coroutine_suspended) {
                obj3 = obj2;
                th2 = th4;
                bcVar.a.c(th2);
                obj2 = obj3;
            }
            return coroutine_suspended;
        }
        return Result.box-impl(obj2);
    }
}

package yj;

import android.graphics.Point;
import android.view.View;
import com.baidu.mapapi.UIMsg;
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

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.captureusecase.ScrollViewCaptureUseCase$capture$2", f = "ScrollViewCaptureUseCase.kt", i = {2}, l = {37, 42, UIMsg.k_event.V_WM_STREET_JUMP}, m = "invokeSuspend", n = {"throwable"}, s = {"L$2"})
public final class t8 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Result<? extends Unit>>, Object> {
    public Object j;
    public Object k;
    public int l;
    public /* synthetic */ Object m;
    public final /* synthetic */ mb n;
    public final /* synthetic */ zd o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t8(mb mbVar, zd zdVar, Continuation<? super t8> continuation) {
        super(2, continuation);
        this.n = mbVar;
        this.o = zdVar;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        t8 t8Var = new t8(this.n, this.o, continuation);
        t8Var.m = obj;
        return t8Var;
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((kotlinx.coroutines.p0) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:49:0x010d  */
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        mb mbVar;
        Throwable th2;
        Object obj3;
        Throwable th3;
        mb mbVar2;
        zd zdVar;
        mb mbVar3;
        Point point;
        Unit unitF;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.l;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                mbVar2 = this.n;
                zdVar = this.o;
                Result.Companion companion = Result.Companion;
                mbVar2.c.a.set(false);
                View viewA = zdVar.a();
                mbVar2.b.getClass();
                Intrinsics.checkNotNullParameter(viewA, "view");
                mbVar2.g = new m1.a(new WeakReference(viewA), new Point(viewA.getScrollX(), viewA.getScrollY()));
                al alVar = mbVar2.d;
                this.m = mbVar2;
                this.j = zdVar;
                this.k = mbVar2;
                this.l = 1;
                obj = alVar.a(zdVar, this);
                if (obj != coroutine_suspended) {
                    mbVar3 = mbVar2;
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                mbVar2 = (mb) this.k;
                zdVar = (zd) this.j;
                mbVar3 = (mb) this.m;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    unitF = Unit.INSTANCE;
                    obj2 = Result.constructor-impl(unitF);
                    mbVar = this.n;
                    th2 = Result.exceptionOrNull-impl(obj2);
                    if (th2 != null) {
                        this.m = obj2;
                        this.j = mbVar;
                        this.k = th2;
                        this.l = 3;
                        if (kotlinx.coroutines.s3.a(this) != coroutine_suspended) {
                            obj3 = obj2;
                            th3 = th2;
                        }
                        return coroutine_suspended;
                    }
                    return Result.box-impl(obj2);
                }
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                th3 = (Throwable) this.k;
                mbVar = (mb) this.j;
                obj3 = this.m;
                ResultKt.throwOnFailure(obj);
            }
            mbVar.a.c(th3);
            obj2 = obj3;
            return Result.box-impl(obj2);
            mbVar2.f = (al.a) obj;
            mbVar3.getClass();
            View viewA2 = zdVar.a();
            if (zdVar instanceof zd.a) {
                point = new Point(viewA2.getScrollX(), 0);
            } else {
                if (!(zdVar instanceof zd.b ? true : zdVar instanceof zd.c)) {
                    throw new NoWhenBranchMatchedException();
                }
                point = new Point(0, viewA2.getScrollY());
            }
            if (point.x < 0 || point.y < 0) {
                unitF = new aj.c(null, 1, null).f("Unable to determine target scroll coordinates");
                obj2 = Result.constructor-impl(unitF);
                mbVar = this.n;
                th2 = Result.exceptionOrNull-impl(obj2);
                if (th2 != null) {
                    this.m = obj2;
                    this.j = mbVar;
                    this.k = th2;
                    this.l = 3;
                    if (kotlinx.coroutines.s3.a(this) != coroutine_suspended) {
                        obj3 = obj2;
                        th3 = th2;
                        mbVar.a.c(th3);
                        obj2 = obj3;
                    }
                }
                return Result.box-impl(obj2);
            }
            this.m = null;
            this.j = null;
            this.k = null;
            this.l = 2;
            if (mb.c(mbVar3, point, zdVar, this) != coroutine_suspended) {
                unitF = Unit.INSTANCE;
                obj2 = Result.constructor-impl(unitF);
                mbVar = this.n;
                th2 = Result.exceptionOrNull-impl(obj2);
                if (th2 != null) {
                    this.m = obj2;
                    this.j = mbVar;
                    this.k = th2;
                    this.l = 3;
                    if (kotlinx.coroutines.s3.a(this) != coroutine_suspended) {
                        obj3 = obj2;
                        th3 = th2;
                        mbVar.a.c(th3);
                        obj2 = obj3;
                    }
                }
                return Result.box-impl(obj2);
            }
        } catch (Throwable th4) {
            Result.Companion companion2 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th4));
        }
        return coroutine_suspended;
    }
}

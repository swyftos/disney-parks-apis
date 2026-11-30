package yj;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.captureusecase.RegularSnapshotCaptureUseCase$capture$2", f = "RegularSnapshotCaptureUseCase.kt", i = {1}, l = {14, 16}, m = "invokeSuspend", n = {"throwable"}, s = {"L$2"})
public final class zg extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Result<? extends Unit>>, Object> {
    public lh j;
    public Throwable k;
    public int l;
    public /* synthetic */ Object m;
    public final /* synthetic */ lh n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zg(lh lhVar, Continuation<? super zg> continuation) {
        super(2, continuation);
        this.n = lhVar;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        zg zgVar = new zg(this.n, continuation);
        zgVar.m = obj;
        return zgVar;
    }

    public final Object invoke(Object obj, Object obj2) {
        zg zgVar = new zg(this.n, (Continuation) obj2);
        zgVar.m = (kotlinx.coroutines.p0) obj;
        return zgVar.invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        Object obj2;
        lh lhVar;
        Object obj3;
        Throwable th2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.l;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                lh lhVar2 = this.n;
                Result.Companion companion = Result.Companion;
                og ogVar = lhVar2.a;
                k7.c cVar = k7.c.a;
                this.l = 1;
                if (ogVar.b(cVar, this) == coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                th2 = this.k;
                lhVar = this.j;
                obj3 = this.m;
                ResultKt.throwOnFailure(obj);
            }
            lhVar.a.c(th2);
            obj2 = obj3;
            return Result.box-impl(obj2);
            obj2 = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th3));
        }
        lhVar = this.n;
        Throwable th4 = Result.exceptionOrNull-impl(obj2);
        if (th4 != null) {
            this.m = obj2;
            this.j = lhVar;
            this.k = th4;
            this.l = 2;
            if (kotlinx.coroutines.s3.a(this) != coroutine_suspended) {
                obj3 = obj2;
                th2 = th4;
                lhVar.a.c(th2);
                obj2 = obj3;
            }
            return coroutine_suspended;
        }
        return Result.box-impl(obj2);
    }
}

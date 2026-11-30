package yj;

import android.app.Activity;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.explanation.LongSnapshotExplanationLayoutManager$displayExplanation$1", f = "LongSnapshotExplanationLayoutManager.kt", i = {}, l = {41}, m = "invokeSuspend", n = {}, s = {})
public final class mf extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
    public hj j;
    public mg k;
    public int l;
    public final /* synthetic */ mg m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mf(mg mgVar, Continuation<? super mf> continuation) {
        super(2, continuation);
        this.m = mgVar;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new mf(this.m, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new mf(this.m, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        hj hjVar;
        mg mgVar;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.l;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mg mgVar2 = this.m;
            hjVar = new hj();
            mg mgVar3 = this.m;
            Activity activity = mgVar3.a.a.get();
            if (activity != null) {
                this.j = hjVar;
                this.k = mgVar2;
                this.l = 1;
                if (hjVar.a(activity, mgVar3, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            mgVar = mgVar2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mgVar = this.k;
            hjVar = this.j;
            ResultKt.throwOnFailure(obj);
        }
        mgVar.d = hjVar;
        mg mgVar4 = this.m;
        fi fiVar = mgVar4.e;
        if (fiVar != null) {
            fiVar.invoke(new sj(new kk.a(sh.p.o), new kk.a(sh.p.n), new s1.b(sh.m.c), new dj(sh.p.m, new ag(mgVar4)), null, 16));
        }
        return Unit.INSTANCE;
    }
}

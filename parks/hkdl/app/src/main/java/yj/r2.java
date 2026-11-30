package yj;

import android.app.Activity;
import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@SourceDebugExtension({"SMAP\nStatusDialogManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StatusDialogManager.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/ui/overlay/statusdialog/StatusDialogManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,141:1\n1#2:142\n*E\n"})
public final class r2 implements ek {
    public final jb a;
    public final s7.f b;
    public hj c;
    public fi d;

    public r2(jb jbVar, s7.f fVar) {
        Intrinsics.checkNotNullParameter(jbVar, "liveActivityProvider");
        Intrinsics.checkNotNullParameter(fVar, "onDialogDismissed");
        this.a = jbVar;
        this.b = fVar;
    }

    @Override // yj.ek
    public final void a(fi fiVar) {
        Intrinsics.checkNotNullParameter(fiVar, "callback");
        this.d = fiVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(ContinuationImpl continuationImpl) {
        y0 y0Var;
        hj hjVar;
        if (continuationImpl instanceof y0) {
            y0Var = (y0) continuationImpl;
            int i = y0Var.n;
            if ((i & LinearLayoutManager.INVALID_OFFSET) != 0) {
                y0Var.n = i - LinearLayoutManager.INVALID_OFFSET;
            } else {
                y0Var = new y0(this, continuationImpl);
            }
        } else {
            y0Var = new y0(this, continuationImpl);
        }
        Object obj = y0Var.l;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = y0Var.n;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            hj hjVar2 = new hj();
            Activity activity = this.a.a.get();
            if (activity != null) {
                y0Var.j = hjVar2;
                y0Var.k = this;
                y0Var.n = 1;
                if (hjVar2.a(activity, this, y0Var) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            hjVar = hjVar2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = y0Var.k;
            hjVar = y0Var.j;
            ResultKt.throwOnFailure(obj);
        }
        this.c = hjVar;
        return Unit.INSTANCE;
    }

    @Override // yj.ek
    public final void a() {
        this.b.invoke();
        this.c = null;
        this.d = null;
    }
}

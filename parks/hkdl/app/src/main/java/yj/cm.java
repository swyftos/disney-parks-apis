package yj;

import android.view.View;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@SourceDebugExtension({"SMAP\nViewExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewExt.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/ui/overlay/captureusecase/ViewExtKt\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,49:1\n314#2,11:50\n314#2,11:61\n*S KotlinDebug\n*F\n+ 1 ViewExt.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/ui/overlay/captureusecase/ViewExtKt\n*L\n16#1:50,11\n41#1:61,11\n*E\n"})
public final class cm {
    public static final Object a(View view, ContinuationImpl continuationImpl) {
        if (androidx.core.view.q0.R(view) && !view.isLayoutRequested()) {
            return Unit.INSTANCE;
        }
        kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.intercepted(continuationImpl), 1);
        pVar.D();
        sl slVar = new sl(pVar);
        pVar.u(new zk(view, slVar));
        view.addOnLayoutChangeListener(slVar);
        Object objV = pVar.v();
        if (objV == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuationImpl);
        }
        return objV == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objV : Unit.INSTANCE;
    }

    public static final Object b(View view, e9 e9Var) {
        kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.intercepted(e9Var), 1);
        pVar.D();
        lk lkVar = new lk(pVar);
        pVar.u(new bk(view, lkVar));
        view.postOnAnimation(lkVar);
        Object objV = pVar.v();
        if (objV == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(e9Var);
        }
        return objV == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objV : Unit.INSTANCE;
    }
}

package ak;

import android.view.View;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nViewExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewExt.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/ui/overlay/captureusecase/ViewExtKt\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,49:1\n314#2,11:50\n314#2,11:61\n*S KotlinDebug\n*F\n+ 1 ViewExt.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/ui/overlay/captureusecase/ViewExtKt\n*L\n16#1:50,11\n41#1:61,11\n*E\n"})
public final class cm {
    @Nullable
    public static final Object a(@NotNull View view, @NotNull e9 e9Var) {
        kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.intercepted(e9Var), 1);
        pVar.C();
        lk lkVar = new lk(pVar);
        pVar.v(new bk(view, lkVar));
        view.postOnAnimation(lkVar);
        Object objU = pVar.u();
        if (objU == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(e9Var);
        }
        return objU == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objU : Unit.INSTANCE;
    }

    @Nullable
    public static final Object b(@NotNull View view, @NotNull ContinuationImpl continuationImpl) {
        if (androidx.core.view.r0.T(view) && !view.isLayoutRequested()) {
            return Unit.INSTANCE;
        }
        kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.intercepted(continuationImpl), 1);
        pVar.C();
        sl slVar = new sl(pVar);
        pVar.v(new zk(view, slVar));
        view.addOnLayoutChangeListener(slVar);
        Object objU = pVar.u();
        if (objU == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuationImpl);
        }
        return objU == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objU : Unit.INSTANCE;
    }
}

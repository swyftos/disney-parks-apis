package yj;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final /* synthetic */ class p9 extends FunctionReferenceImpl implements Function2<l6, Continuation<? super Boolean>, Object>, SuspendFunction {
    public p9(s7 s7Var) {
        super(2, s7Var, s7.class, "showSnapshotDialog", "showSnapshotDialog(Lcom/contentsquare/android/analytics/internal/features/clientmode/screencapture/screenrecorder/SnapshotConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((s7) ((CallableReference) this).receiver).b((l6) obj, (Continuation) obj2);
    }
}

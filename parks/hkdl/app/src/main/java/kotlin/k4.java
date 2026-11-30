package kotlin;

import androidx.compose.runtime.k0;
import kotlin.jvm.internal.SourceDebugExtension;
import p008k1.o1;
import rn0.a;
import rn0.g;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R/\u0010\u000f\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\u0005\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lb1/k4;", "", "<init>", "()V", "Lrn0/a;", "a", "Lrn0/a;", "mutex", "Lb1/z3;", "<set-?>", "b", "Lk1/o1;", "()Lb1/z3;", "setCurrentSnackbarData", "(Lb1/z3;)V", "currentSnackbarData", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSnackbarHost.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnackbarHost.kt\nandroidx/compose/material/SnackbarHostState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 4 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,362:1\n85#2:363\n117#2,2:364\n116#3,7:366\n124#3:384\n318#4,11:373\n*S KotlinDebug\n*F\n+ 1 SnackbarHost.kt\nandroidx/compose/material/SnackbarHostState\n*L\n73#1:363\n73#1:364,2\n103#1:366,7\n103#1:384\n105#1:373,11\n*E\n"})
public final class k4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final a mutex = g.b(false, 1, (Object) null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final o1 currentSnackbarData = k0.d(null, null, 2, null);

    public final z3 a() {
        return (z3) this.currentSnackbarData.getValue();
    }
}

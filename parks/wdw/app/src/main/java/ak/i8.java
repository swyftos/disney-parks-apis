package ak;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nSnapshotPausingController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotPausingController.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/ui/overlay/captureusecase/SnapshotPausingController\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,68:1\n120#2,10:69\n*S KotlinDebug\n*F\n+ 1 SnapshotPausingController.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/ui/overlay/captureusecase/SnapshotPausingController\n*L\n65#1:69,10\n*E\n"})
public final class i8 {

    @NotNull
    public final wo0.a a = wo0.g.a(false);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object a(@NotNull Function0 function0, @NotNull ContinuationImpl continuationImpl) {
        w7 w7Var;
        wo0.a aVar;
        if (continuationImpl instanceof w7) {
            w7Var = (w7) continuationImpl;
            int i = w7Var.r;
            if ((i & Integer.MIN_VALUE) != 0) {
                w7Var.r = i - Integer.MIN_VALUE;
            } else {
                w7Var = new w7(this, continuationImpl);
            }
        } else {
            w7Var = new w7(this, continuationImpl);
        }
        Object obj = w7Var.p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = w7Var.r;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (!this.a.n()) {
                return Unit.INSTANCE;
            }
            function0.invoke();
            aVar = this.a;
            w7Var.o = aVar;
            w7Var.r = 1;
            if (aVar.q((Object) null, w7Var) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = w7Var.o;
            ResultKt.throwOnFailure(obj);
        }
        try {
            return Unit.INSTANCE;
        } finally {
            aVar.E((Object) null);
        }
    }
}

package ak;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.captureusecase.SnapshotPausingController", f = "SnapshotPausingController.kt", i = {0}, l = {74}, m = "waitIfPaused", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
public final class w7 extends ContinuationImpl {
    public wo0.a o;
    public /* synthetic */ Object p;
    public final /* synthetic */ i8 q;
    public int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w7(i8 i8Var, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.q = i8Var;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.p = obj;
        this.r |= Integer.MIN_VALUE;
        return this.q.a(null, this);
    }
}

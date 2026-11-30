package yj;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.captureusecase.SnapshotPausingController", f = "SnapshotPausingController.kt", i = {0}, l = {74}, m = "waitIfPaused", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
public final class w7 extends ContinuationImpl {
    public rn0.a j;
    public /* synthetic */ Object k;
    public final /* synthetic */ i8 l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w7(i8 i8Var, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.l = i8Var;
    }

    public final Object invokeSuspend(Object obj) {
        this.k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return this.l.a(null, this);
    }
}

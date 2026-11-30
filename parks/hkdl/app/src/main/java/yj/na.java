package yj;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.captureusecase.ScrollViewCaptureUseCase", f = "ScrollViewCaptureUseCase.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1}, l = {144, 163, 166}, m = "scrollView", n = {"this", "snapshotId", "snapshotConfig", "$this$scrollView_u24lambda_u241", "numberOfSnapshots", "scrollContainerLength", "singleTargetCoordinate", "page", "this", "throwable"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "I$2", "I$3", "L$0", "L$2"})
public final class na extends ContinuationImpl {
    public mb j;
    public Object k;
    public Object l;
    public mb m;
    public int n;
    public int o;
    public int p;
    public int q;
    public /* synthetic */ Object r;
    public final /* synthetic */ mb s;
    public int t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public na(mb mbVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.s = mbVar;
    }

    public final Object invokeSuspend(Object obj) {
        this.r = obj;
        this.t |= LinearLayoutManager.INVALID_OFFSET;
        return this.s.a(0, 0, 0, 0, null, null, this);
    }
}

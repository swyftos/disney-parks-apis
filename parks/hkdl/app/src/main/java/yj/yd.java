package yj;

import android.graphics.Rect;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.captureusecase.RecyclerViewCaptureUseCase", f = "RecyclerViewCaptureUseCase.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {141, 150}, m = "scrollViewUntilTargetPosition", n = {"this", "config", "snapshotId", "scrollContainer", "scrollRect", "numberOfItems", "delayAfterScrollMilliseconds", "this", "config", "snapshotId", "scrollContainer", "scrollRect", "numberOfItems", "delayAfterScrollMilliseconds"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1"})
public final class yd extends ContinuationImpl {
    public ma j;
    public zd k;
    public String l;
    public RecyclerView m;
    public Rect n;
    public int o;
    public int p;
    public /* synthetic */ Object q;
    public final /* synthetic */ ma r;
    public int s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yd(ma maVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.r = maVar;
    }

    public final Object invokeSuspend(Object obj) {
        this.q = obj;
        this.s |= LinearLayoutManager.INVALID_OFFSET;
        return ma.b(this.r, null, null, null, null, 0, 0, this);
    }
}

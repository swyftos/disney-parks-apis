package ak;

import android.graphics.Rect;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.captureusecase.RecyclerViewCaptureUseCase", f = "RecyclerViewCaptureUseCase.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {141, 150}, m = "scrollViewUntilTargetPosition", n = {"this", "config", "snapshotId", "scrollContainer", "scrollRect", "numberOfItems", "delayAfterScrollMilliseconds", "this", "config", "snapshotId", "scrollContainer", "scrollRect", "numberOfItems", "delayAfterScrollMilliseconds"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1"})
public final class yd extends ContinuationImpl {
    public ma o;
    public zd p;
    public String q;
    public RecyclerView r;
    public Rect s;
    public int t;
    public int u;
    public /* synthetic */ Object v;
    public final /* synthetic */ ma w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yd(ma maVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.w = maVar;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return ma.b(this.w, null, null, null, null, 0, 0, this);
    }
}

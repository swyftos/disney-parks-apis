package ak;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.captureusecase.ScrollViewCaptureUseCase", f = "ScrollViewCaptureUseCase.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1}, l = {144, 163, 166}, m = "scrollView", n = {"this", "snapshotId", "snapshotConfig", "$this$scrollView_u24lambda_u241", "numberOfSnapshots", "scrollContainerLength", "singleTargetCoordinate", "page", "this", "throwable"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "I$2", "I$3", "L$0", "L$2"})
public final class na extends ContinuationImpl {
    public mb o;
    public Object p;
    public Object q;
    public mb r;
    public int s;
    public int t;
    public int u;
    public int v;
    public /* synthetic */ Object w;
    public final /* synthetic */ mb x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public na(mb mbVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.x = mbVar;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.w = obj;
        this.y |= Integer.MIN_VALUE;
        return this.x.a(0, 0, 0, 0, null, null, this);
    }
}

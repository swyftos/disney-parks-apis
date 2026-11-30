package ak;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.captureusecase.RecyclerViewScroller", f = "RecyclerViewScroller.kt", i = {0}, l = {17, 20}, m = "scrollToPositionAndWait", n = {"delayAfterScrollMilliseconds"}, s = {"I$0"})
public final class cg extends ContinuationImpl {
    public int o;
    public /* synthetic */ Object p;
    public final /* synthetic */ af q;
    public int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cg(af afVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.q = afVar;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.p = obj;
        this.r |= Integer.MIN_VALUE;
        return this.q.b(null, 0, this);
    }
}

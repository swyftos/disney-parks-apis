package yj;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.captureusecase.RecyclerViewScroller", f = "RecyclerViewScroller.kt", i = {0}, l = {17, 20}, m = "scrollToPositionAndWait", n = {"delayAfterScrollMilliseconds"}, s = {"I$0"})
public final class cg extends ContinuationImpl {
    public int j;
    public /* synthetic */ Object k;
    public final /* synthetic */ af l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cg(af afVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.l = afVar;
    }

    public final Object invokeSuspend(Object obj) {
        this.k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return this.l.b(null, 0, this);
    }
}

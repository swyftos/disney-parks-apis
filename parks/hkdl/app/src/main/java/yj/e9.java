package yj;

import android.graphics.Point;
import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.captureusecase.ScrollViewCaptureUseCase", f = "ScrollViewCaptureUseCase.kt", i = {0, 0, 0, 0, 0, 0}, l = {185, 196}, m = "onScrollCalculated", n = {"this", "config", "snapshotId", "coordinates", "snapshotIndex", "numberOfSnapshots"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$1"})
public final class e9 extends ContinuationImpl {
    public mb j;
    public zd k;
    public String l;
    public Point m;
    public int n;
    public int o;
    public /* synthetic */ Object p;
    public final /* synthetic */ mb q;
    public int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e9(mb mbVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.q = mbVar;
    }

    public final Object invokeSuspend(Object obj) {
        this.p = obj;
        this.r |= LinearLayoutManager.INVALID_OFFSET;
        return this.q.d(null, null, null, 0, 0, this);
    }
}

package ak;

import android.graphics.Point;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.captureusecase.ScrollViewCaptureUseCase", f = "ScrollViewCaptureUseCase.kt", i = {0, 0, 0, 0, 0, 0}, l = {185, 196}, m = "onScrollCalculated", n = {"this", "config", "snapshotId", "coordinates", "snapshotIndex", "numberOfSnapshots"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$1"})
public final class e9 extends ContinuationImpl {
    public mb o;
    public zd p;
    public String q;
    public Point r;
    public int s;
    public int t;
    public /* synthetic */ Object u;
    public final /* synthetic */ mb v;
    public int w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e9(mb mbVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.v = mbVar;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.u = obj;
        this.w |= Integer.MIN_VALUE;
        return this.v.c(null, null, null, 0, 0, this);
    }
}

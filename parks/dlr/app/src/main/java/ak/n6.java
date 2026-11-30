package ak;

import android.graphics.Bitmap;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.screencapture.screenrecorder.VerticalComposeLazyScreenRecorder", f = "VerticalComposeLazyScreenRecorder.kt", i = {0, 0}, l = {140, 148}, m = "handleLastSnapshot", n = {"this", "previewBitmap"}, s = {"L$0", "L$1"})
public final class n6 extends ContinuationImpl {
    public r5 o;
    public Bitmap p;
    public /* synthetic */ Object q;
    public final /* synthetic */ r5 r;
    public int s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n6(r5 r5Var, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.r = r5Var;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.q = obj;
        this.s |= Integer.MIN_VALUE;
        return this.r.l(null, null, this);
    }
}

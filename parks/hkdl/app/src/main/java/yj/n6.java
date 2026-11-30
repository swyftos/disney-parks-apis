package yj;

import android.graphics.Bitmap;
import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.screencapture.screenrecorder.VerticalComposeLazyScreenRecorder", f = "VerticalComposeLazyScreenRecorder.kt", i = {0, 0}, l = {140, 148}, m = "handleLastSnapshot", n = {"this", "previewBitmap"}, s = {"L$0", "L$1"})
public final class n6 extends ContinuationImpl {
    public r5 j;
    public Bitmap k;
    public /* synthetic */ Object l;
    public final /* synthetic */ r5 m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n6(r5 r5Var, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.m = r5Var;
    }

    public final Object invokeSuspend(Object obj) {
        this.l = obj;
        this.n |= LinearLayoutManager.INVALID_OFFSET;
        return this.m.k(null, null, this);
    }
}

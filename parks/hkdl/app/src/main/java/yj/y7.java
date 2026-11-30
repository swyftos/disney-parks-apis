package yj;

import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.screencapture.screenrecorder.VerticalComposeLazyScreenRecorder", f = "VerticalComposeLazyScreenRecorder.kt", i = {0, 0, 0, 1, 1}, l = {80, 82}, m = "runRecorder", n = {"this", "context", "root", "root", "result"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1"})
public final class y7 extends ContinuationImpl {
    public Object j;
    public Object k;
    public ViewGroup l;
    public /* synthetic */ Object m;
    public final /* synthetic */ r5 n;
    public int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y7(r5 r5Var, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.n = r5Var;
    }

    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.o |= LinearLayoutManager.INVALID_OFFSET;
        return this.n.f(null, this);
    }
}

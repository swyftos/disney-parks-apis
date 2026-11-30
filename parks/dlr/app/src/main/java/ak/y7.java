package ak;

import android.view.ViewGroup;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.screencapture.screenrecorder.VerticalComposeLazyScreenRecorder", f = "VerticalComposeLazyScreenRecorder.kt", i = {0, 0, 0, 1, 1}, l = {80, 82}, m = "runRecorder", n = {"this", "context", "root", "root", "result"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1"})
public final class y7 extends ContinuationImpl {
    public Object o;
    public Object p;
    public ViewGroup q;
    public /* synthetic */ Object r;
    public final /* synthetic */ r5 s;
    public int t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y7(r5 r5Var, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.s = r5Var;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.r = obj;
        this.t |= Integer.MIN_VALUE;
        return this.s.f(null, this);
    }
}

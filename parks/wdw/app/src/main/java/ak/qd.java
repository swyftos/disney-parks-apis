package ak;

import android.view.ViewGroup;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.screencapture.screenrecorder.VerticalRecyclerViewScreenRecorder", f = "VerticalRecyclerViewScreenRecorder.kt", i = {0, 0, 0}, l = {73}, m = "runRecorder", n = {"this", "context", "root"}, s = {"L$0", "L$1", "L$2"})
public final class qd extends ContinuationImpl {
    public ed o;
    public k7.d p;
    public ViewGroup q;
    public /* synthetic */ Object r;
    public final /* synthetic */ ed s;
    public int t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qd(ed edVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.s = edVar;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.r = obj;
        this.t |= Integer.MIN_VALUE;
        return this.s.f(null, this);
    }
}

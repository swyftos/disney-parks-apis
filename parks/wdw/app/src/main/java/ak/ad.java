package ak;

import java.util.ArrayList;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.captureusecase.RecyclerViewCaptureUseCase", f = "RecyclerViewCaptureUseCase.kt", i = {0, 0, 0, 1}, l = {202, 210}, m = "onScrollCalculated", n = {"this", "itemIndexes", "context", "itemIndexes"}, s = {"L$0", "L$1", "L$2", "L$0"})
public final class ad extends ContinuationImpl {
    public Object o;
    public ArrayList p;
    public k7.d q;
    public /* synthetic */ Object r;
    public final /* synthetic */ ma s;
    public int t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ad(ma maVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.s = maVar;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.r = obj;
        this.t |= Integer.MIN_VALUE;
        return this.s.c(null, null, null, null, 0, this);
    }
}

package ak;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.statusdialog.StatusDialogManager", f = "StatusDialogManager.kt", i = {}, l = {36}, m = "showDialog", n = {}, s = {})
public final class y0 extends ContinuationImpl {
    public hj o;
    public r2 p;
    public /* synthetic */ Object q;
    public final /* synthetic */ r2 r;
    public int s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(r2 r2Var, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.r = r2Var;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.q = obj;
        this.s |= Integer.MIN_VALUE;
        return this.r.b(this);
    }
}

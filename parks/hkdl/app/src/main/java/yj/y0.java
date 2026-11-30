package yj;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.statusdialog.StatusDialogManager", f = "StatusDialogManager.kt", i = {}, l = {36}, m = "showDialog", n = {}, s = {})
public final class y0 extends ContinuationImpl {
    public hj j;
    public r2 k;
    public /* synthetic */ Object l;
    public final /* synthetic */ r2 m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(r2 r2Var, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.m = r2Var;
    }

    public final Object invokeSuspend(Object obj) {
        this.l = obj;
        this.n |= LinearLayoutManager.INVALID_OFFSET;
        return this.m.b(this);
    }
}

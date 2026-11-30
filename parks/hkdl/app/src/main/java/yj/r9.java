package yj;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.captureusecase.ScrollViewCaptureUseCase", f = "ScrollViewCaptureUseCase.kt", i = {0}, l = {56}, m = "restoreInitialScrollState", n = {"this"}, s = {"L$0"})
public final class r9 extends ContinuationImpl {
    public mb j;
    public /* synthetic */ Object k;
    public final /* synthetic */ mb l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r9(mb mbVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.l = mbVar;
    }

    public final Object invokeSuspend(Object obj) {
        this.k = obj;
        this.m |= LinearLayoutManager.INVALID_OFFSET;
        return this.l.b(this);
    }
}

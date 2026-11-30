package yj;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.baidu.platform.comapi.license.LicenseCode;
import java.util.ArrayList;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.captureusecase.RecyclerViewCaptureUseCase", f = "RecyclerViewCaptureUseCase.kt", i = {0, 0, 0, 1}, l = {LicenseCode.CODE_LICENSE_SERVICE_LICENSE_SIGN_ERROR, 210}, m = "onScrollCalculated", n = {"this", "itemIndexes", "context", "itemIndexes"}, s = {"L$0", "L$1", "L$2", "L$0"})
public final class ad extends ContinuationImpl {
    public Object j;
    public ArrayList k;
    public k7.d l;
    public /* synthetic */ Object m;
    public final /* synthetic */ ma n;
    public int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ad(ma maVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.n = maVar;
    }

    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.o |= LinearLayoutManager.INVALID_OFFSET;
        return this.n.c(null, null, null, null, 0, this);
    }
}

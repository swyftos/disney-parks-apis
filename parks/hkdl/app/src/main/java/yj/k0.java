package yj;

import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.baidu.platform.comapi.map.MapBundleKey;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.screencapture.ScreenGraphProducer", f = "ScreenGraphProducer.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {43}, m = "obtain", n = {"this", "rootView", MapBundleKey.MapObjKey.OBJ_URL, "screenName", "customVars", "screenGraphCallbackListener", "composeScreenGraphGenerator"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6"})
public final class k0 extends ContinuationImpl {
    public w0 j;
    public ViewGroup k;
    public String l;
    public String m;
    public ci.a[] n;
    public n8 o;
    public Function2 p;
    public /* synthetic */ Object q;
    public final /* synthetic */ w0 r;
    public int s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(w0 w0Var, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.r = w0Var;
    }

    public final Object invokeSuspend(Object obj) {
        this.q = obj;
        this.s |= LinearLayoutManager.INVALID_OFFSET;
        return this.r.a(null, null, null, null, null, null, this);
    }
}

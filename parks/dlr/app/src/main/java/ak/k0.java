package ak;

import android.view.ViewGroup;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.screencapture.ScreenGraphProducer", f = "ScreenGraphProducer.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {43}, m = "obtain", n = {"this", "rootView", "url", "screenName", "customVars", "screenGraphCallbackListener", "composeScreenGraphGenerator"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6"})
public final class k0 extends ContinuationImpl {
    public w0 o;
    public ViewGroup p;
    public String q;
    public String r;
    public ei.a[] s;
    public n8 t;
    public Function2 u;
    public /* synthetic */ Object v;
    public final /* synthetic */ w0 w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(w0 w0Var, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.w = w0Var;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.a(null, null, null, null, null, null, this);
    }
}

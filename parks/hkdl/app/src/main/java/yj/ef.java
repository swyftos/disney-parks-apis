package yj;

import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.screencapture.screenrecorder.VerticalScrollViewScreenRecorder", f = "VerticalScrollViewScreenRecorder.kt", i = {0, 0, 0}, l = {69}, m = "runRecorder", n = {"this", "context", "root"}, s = {"L$0", "L$1", "L$2"})
public final class ef extends ContinuationImpl {
    public sf j;
    public k7.e k;
    public ViewGroup l;
    public /* synthetic */ Object m;
    public final /* synthetic */ sf n;
    public int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ef(sf sfVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.n = sfVar;
    }

    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.o |= LinearLayoutManager.INVALID_OFFSET;
        return this.n.f(null, this);
    }
}

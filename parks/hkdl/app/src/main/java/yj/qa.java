package yj;

import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.baidu.platform.comapi.bmsdk.animation.BmTrackAnimation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.screencapture.screenrecorder.VerticalComposeScrollRecorder", f = "VerticalComposeScrollRecorder.kt", i = {0, 0, 0}, l = {BmTrackAnimation.TRACK_BACKWARD}, m = "runRecorder", n = {"this", "context", "root"}, s = {"L$0", "L$1", "L$2"})
public final class qa extends ContinuationImpl {
    public cb j;
    public k7.b k;
    public ViewGroup l;
    public /* synthetic */ Object m;
    public final /* synthetic */ cb n;
    public int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qa(cb cbVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.n = cbVar;
    }

    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.o |= LinearLayoutManager.INVALID_OFFSET;
        return this.n.f(null, this);
    }
}

package Xa;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;

/* JADX INFO: renamed from: Xa.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EventLoop.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"LXa/f;", "LXa/h0;", "Ljava/lang/Thread;", "thread", "<init>", "(Ljava/lang/Thread;)V", "h", "Ljava/lang/Thread;", "k1", "()Ljava/lang/Thread;", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C0534f extends AbstractC0539h0 {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final Thread thread;

    public C0534f(Thread thread) {
        this.thread = thread;
    }

    @Override // Xa.AbstractC0541i0
    /* JADX INFO: renamed from: k1, reason: from getter */
    protected Thread getThread() {
        return this.thread;
    }
}

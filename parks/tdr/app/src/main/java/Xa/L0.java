package Xa;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;

/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"LXa/L0;", "T", "LXa/A0;", "LXa/n;", "continuation", "<init>", "(LXa/n;)V", "", "cause", "Lza/G;", "x", "(Ljava/lang/Throwable;)V", "e", "LXa/n;", "", "w", "()Z", "onCancelling", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
final class L0<T> extends A0 {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final C0550n<T> continuation;

    /* JADX WARN: Multi-variable type inference failed */
    public L0(C0550n<? super T> c0550n) {
        this.continuation = c0550n;
    }

    @Override // Xa.A0
    public boolean w() {
        return false;
    }

    @Override // Xa.A0
    public void x(Throwable cause) {
        Object objS = v().S();
        if (objS instanceof A) {
            C0550n<T> c0550n = this.continuation;
            p079za.r.Companion companion = p079za.r.INSTANCE;
            c0550n.resumeWith(p079za.r.b(p079za.s.a(((A) objS).cause)));
        } else {
            C0550n<T> c0550n2 = this.continuation;
            p079za.r.Companion companion2 = p079za.r.INSTANCE;
            c0550n2.resumeWith(p079za.r.b(C0.h(objS)));
        }
    }
}

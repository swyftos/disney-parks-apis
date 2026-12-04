package Xa;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;

/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"LXa/M0;", "LXa/A0;", "LCa/e;", "Lza/G;", "continuation", "<init>", "(LCa/e;)V", "", "cause", "x", "(Ljava/lang/Throwable;)V", "e", "LCa/e;", "", "w", "()Z", "onCancelling", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
final class M0 extends A0 {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Ca.e<p079za.G> continuation;

    /* JADX WARN: Multi-variable type inference failed */
    public M0(Ca.e<? super p079za.G> eVar) {
        this.continuation = eVar;
    }

    @Override // Xa.A0
    public boolean w() {
        return false;
    }

    @Override // Xa.A0
    public void x(Throwable cause) {
        Ca.e<p079za.G> eVar = this.continuation;
        p079za.r.Companion companion = p079za.r.INSTANCE;
        eVar.resumeWith(p079za.r.b(p079za.G.a));
    }
}

package Xa;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;

/* JADX INFO: renamed from: Xa.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"LXa/t;", "LXa/A0;", "LXa/s;", "LXa/u;", "childJob", "<init>", "(LXa/u;)V", "", "cause", "Lza/G;", "x", "(Ljava/lang/Throwable;)V", "", "b", "(Ljava/lang/Throwable;)Z", "e", "LXa/u;", "LXa/w0;", "getParent", "()LXa/w0;", "parent", "w", "()Z", "onCancelling", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
final class C0561t extends A0 implements InterfaceC0559s {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final InterfaceC0563u childJob;

    public C0561t(InterfaceC0563u interfaceC0563u) {
        this.childJob = interfaceC0563u;
    }

    @Override // Xa.InterfaceC0559s
    public boolean b(Throwable cause) {
        return v().B(cause);
    }

    @Override // Xa.InterfaceC0559s
    public InterfaceC0568w0 getParent() {
        return v();
    }

    @Override // Xa.A0
    public boolean w() {
        return true;
    }

    @Override // Xa.A0
    public void x(Throwable cause) {
        this.childJob.N0(v());
    }
}

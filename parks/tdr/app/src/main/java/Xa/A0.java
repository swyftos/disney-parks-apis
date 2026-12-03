package Xa;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0016\u001a\u00020\u000f8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0019R\u0016\u0010 \u001a\u0004\u0018\u00010\u001d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"LXa/A0;", "Lcb/n;", "LXa/c0;", "LXa/s0;", "<init>", "()V", "Lza/G;", "g", "", "toString", "()Ljava/lang/String;", "", "cause", "x", "(Ljava/lang/Throwable;)V", "LXa/B0;", "d", "LXa/B0;", "v", "()LXa/B0;", "y", "(LXa/B0;)V", "job", "", "w", "()Z", "onCancelling", "a", "isActive", "LXa/G0;", "c", "()LXa/G0;", "list", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public abstract class A0 extends p007cb.n implements InterfaceC0529c0, InterfaceC0560s0 {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public B0 job;

    @Override // Xa.InterfaceC0560s0
    /* JADX INFO: renamed from: a */
    public boolean getIsActive() {
        return true;
    }

    @Override // Xa.InterfaceC0560s0
    /* JADX INFO: renamed from: c */
    public G0 getList() {
        return null;
    }

    @Override // Xa.InterfaceC0529c0
    public void g() {
        v().u0(this);
    }

    @Override // p007cb.n
    public String toString() {
        return N.a(this) + '@' + N.b(this) + "[job@" + N.b(v()) + ']';
    }

    public final B0 v() {
        B0 b0 = this.job;
        if (b0 != null) {
            return b0;
        }
        C1346t.w("job");
        return null;
    }

    public abstract boolean w();

    public abstract void x(Throwable cause);

    public final void y(B0 b0) {
        this.job = b0;
    }
}

package Za;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p079za.G;

/* JADX INFO: compiled from: Produce.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\u001d\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"LZa/r;", "E", "LZa/h;", "LZa/s;", "LCa/i;", "parentContext", "LZa/g;", "channel", "<init>", "(LCa/i;LZa/g;)V", "Lza/G;", "value", "Q0", "(Lza/G;)V", "", "cause", "", "handled", "J0", "(Ljava/lang/Throwable;Z)V", "a", "()Z", "isActive", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
final class r<E> extends h<E> implements s<E> {
    public r(Ca.i iVar, g<E> gVar) {
        super(iVar, gVar, true, true);
    }

    @Override // Xa.AbstractC0524a
    protected void J0(Throwable cause, boolean handled) {
        if (P0().l(cause) || handled) {
            return;
        }
        kotlinx.coroutines.a.a(getContext(), cause);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // Xa.AbstractC0524a
    /* JADX INFO: renamed from: Q0, reason: merged with bridge method [inline-methods] */
    public void M0(G value) {
        v.a.a(P0(), null, 1, null);
    }

    @Override // Xa.AbstractC0524a, Xa.B0, Xa.InterfaceC0568w0
    public boolean a() {
        return super.a();
    }
}

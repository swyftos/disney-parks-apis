package Xa;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p007cb.C0655g;
import p032kotlin.Metadata;

/* JADX INFO: renamed from: Xa.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CancellableContinuation.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a)\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t\"\u0004\b\u0000\u0010\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u001f\u0010\u000e\u001a\u00020\u0004*\u0006\u0012\u0002\b\u00030\u00012\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"T", "LXa/l;", "LXa/k;", "handler", "Lza/G;", "c", "(LXa/l;LXa/k;)V", "LCa/e;", "delegate", "LXa/n;", "b", "(LCa/e;)LXa/n;", "LXa/c0;", "handle", "a", "(LXa/l;LXa/c0;)V", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C0554p {
    public static final void a(InterfaceC0546l<?> interfaceC0546l, InterfaceC0529c0 interfaceC0529c0) {
        c(interfaceC0546l, new C0531d0(interfaceC0529c0));
    }

    public static final <T> C0550n<T> b(Ca.e<? super T> eVar) {
        if (!(eVar instanceof C0655g)) {
            return new C0550n<>(eVar, 1);
        }
        C0550n<T> c0550nL = ((C0655g) eVar).l();
        if (c0550nL != null) {
            if (!c0550nL.O()) {
                c0550nL = null;
            }
            if (c0550nL != null) {
                return c0550nL;
            }
        }
        return new C0550n<>(eVar, 2);
    }

    public static final <T> void c(InterfaceC0546l<? super T> interfaceC0546l, InterfaceC0544k interfaceC0544k) {
        if (!(interfaceC0546l instanceof C0550n)) {
            throw new UnsupportedOperationException("third-party implementation of CancellableContinuation is not supported");
        }
        ((C0550n) interfaceC0546l).H(interfaceC0544k);
    }
}

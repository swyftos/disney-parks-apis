package Xa;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;

/* JADX INFO: renamed from: Xa.x0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0011\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\r\u001a\u00020\u00078\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\tR\u0014\u0010\u000f\u001a\u00020\u00078PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\t¨\u0006\u0010"}, d2 = {"LXa/x0;", "LXa/B0;", "LXa/y;", "LXa/w0;", "parent", "<init>", "(LXa/w0;)V", "", "I0", "()Z", "c", "Z", "K", "handlesException", "L", "onCancelComplete", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public class C0570x0 extends B0 implements InterfaceC0571y {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final boolean handlesException;

    public C0570x0(InterfaceC0568w0 interfaceC0568w0) {
        super(true);
        a0(interfaceC0568w0);
        this.handlesException = I0();
    }

    private final boolean I0() {
        B0 b0V;
        InterfaceC0559s interfaceC0559sQ = Q();
        C0561t c0561t = interfaceC0559sQ instanceof C0561t ? (C0561t) interfaceC0559sQ : null;
        if (c0561t != null && (b0V = c0561t.v()) != null) {
            while (!b0V.getHandlesException()) {
                InterfaceC0559s interfaceC0559sQ2 = b0V.Q();
                C0561t c0561t2 = interfaceC0559sQ2 instanceof C0561t ? (C0561t) interfaceC0559sQ2 : null;
                if (c0561t2 == null || (b0V = c0561t2.v()) == null) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // Xa.B0
    /* JADX INFO: renamed from: K, reason: from getter */
    public boolean getHandlesException() {
        return this.handlesException;
    }

    @Override // Xa.B0
    public boolean L() {
        return true;
    }
}

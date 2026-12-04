package p041nb;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p079za.B;
import p079za.E;
import p079za.x;
import p079za.z;

/* JADX INFO: renamed from: nb.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Composers.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lnb/j;", "Lnb/h;", "Lnb/o;", "writer", "", "forceQuoting", "<init>", "(Lnb/o;Z)V", "", "v", "Lza/G;", "i", "(I)V", "", "j", "(J)V", "", "e", "(B)V", "", "l", "(S)V", "c", "Z", "kotlinx-serialization-json"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1453j extends C1451h {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final boolean forceQuoting;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1453j(o writer, boolean z) {
        super(writer);
        C1346t.f(writer, "writer");
        this.forceQuoting = z;
    }

    @Override // p041nb.C1451h
    public void e(byte v) {
        boolean z = this.forceQuoting;
        String strJ = x.j(x.b(v));
        if (z) {
            n(strJ);
        } else {
            k(strJ);
        }
    }

    @Override // p041nb.C1451h
    public void i(int v) {
        boolean z = this.forceQuoting;
        String unsignedString = Integer.toUnsignedString(z.b(v));
        if (z) {
            n(unsignedString);
        } else {
            k(unsignedString);
        }
    }

    @Override // p041nb.C1451h
    public void j(long v) {
        boolean z = this.forceQuoting;
        String unsignedString = Long.toUnsignedString(B.b(v));
        if (z) {
            n(unsignedString);
        } else {
            k(unsignedString);
        }
    }

    @Override // p041nb.C1451h
    public void l(short v) {
        boolean z = this.forceQuoting;
        String strJ = E.j(E.b(v));
        if (z) {
            n(strJ);
        } else {
            k(strJ);
        }
    }
}

package p041nb;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1313i;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;

/* JADX INFO: renamed from: nb.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ArrayPools.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0019\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0010\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006H\u0004¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u000eR\u0016\u0010\u0011\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0010¨\u0006\u0012"}, d2 = {"Lnb/f;", "", "<init>", "()V", "", "size", "", "b", "(I)[C", "array", "Lza/G;", "a", "([C)V", "Lkotlin/collections/i;", "Lkotlin/collections/i;", "arrays", "I", "charsTotal", "kotlinx-serialization-json"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public class C1449f {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final C1313i<char[]> arrays = new C1313i<>();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int charsTotal;

    protected final void a(char[] array) {
        C1346t.f(array, "array");
        synchronized (this) {
            try {
                if (this.charsTotal + array.length < C1447d.a) {
                    this.charsTotal += array.length;
                    this.arrays.addLast(array);
                }
                G g = G.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected final char[] b(int size) {
        char[] cArrY;
        synchronized (this) {
            cArrY = this.arrays.y();
            if (cArrY != null) {
                this.charsTotal -= cArrY.length;
            } else {
                cArrY = null;
            }
        }
        return cArrY == null ? new char[size] : cArrY;
    }
}

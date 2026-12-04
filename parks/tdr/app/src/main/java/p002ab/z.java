package p002ab;

import Ca.i;
import Za.a;
import kotlin.l;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p007cb.B;
import p032kotlin.Metadata;

/* JADX INFO: compiled from: StateFlow.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a!\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a=\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00052\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\r\u0010\u000e\"\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010\"\u0014\u0010\u0013\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010¨\u0006\u0014"}, d2 = {"T", "value", "Lab/p;", "a", "(Ljava/lang/Object;)Lab/p;", "Lab/x;", "LCa/i;", "context", "", "capacity", "LZa/a;", "onBufferOverflow", "Lab/d;", "d", "(Lab/x;LCa/i;ILZa/a;)Lab/d;", "Lcb/B;", "Lcb/B;", "NONE", "b", "PENDING", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class z {
    private static final B a = new B("NONE");
    private static final B b = new B("PENDING");

    public static final <T> p<T> a(T t) {
        if (t == null) {
            t = (T) l.a;
        }
        return new y(t);
    }

    public static final <T> d<T> d(x<? extends T> xVar, i iVar, int i, a aVar) {
        return (((i < 0 || i >= 2) && i != -2) || aVar != a.DROP_OLDEST) ? v.e(xVar, iVar, i, aVar) : xVar;
    }
}

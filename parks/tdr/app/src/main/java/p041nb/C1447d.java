package p041nb;

import Ua.s;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p079za.r;

/* JADX INFO: renamed from: nb.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ArrayPools.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0004\"\u0014\u0010\u0003\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0001\u0010\u0002¨\u0006\u0004"}, d2 = {"", "a", "I", "MAX_CHARS_IN_POOL", "kotlinx-serialization-json"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1447d {
    private static final int a;

    static {
        Object objB;
        try {
            r.Companion companion = r.INSTANCE;
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            objB = r.b(property != null ? s.p(property) : null);
        } catch (Throwable th) {
            r.Companion companion2 = r.INSTANCE;
            objB = r.b(p079za.s.a(th));
        }
        Integer num = (Integer) (r.g(objB) ? null : objB);
        a = num != null ? num.intValue() : 2097152;
    }
}

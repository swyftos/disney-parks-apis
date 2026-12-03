package Db;

import Eb.C0325d;
import Pa.f;
import java.io.EOFException;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: utf8.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LEb/d;", "", "a", "(LEb/d;)Z", "okhttp-logging-interceptor"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class b {
    public static final boolean a(C0325d c0325d) {
        C1346t.f(c0325d, "<this>");
        try {
            C0325d c0325d2 = new C0325d();
            c0325d.j0(c0325d2, 0L, f.f(c0325d.getSize(), 64L));
            int i = 0;
            while (i < 16) {
                i++;
                if (c0325d2.r0()) {
                    return true;
                }
                int iZ0 = c0325d2.Z0();
                if (Character.isISOControl(iZ0) && !Character.isWhitespace(iZ0)) {
                    return false;
                }
            }
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }
}

package p007cb;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"cb/D", "cb/E"}, d2 = {}, k = 4, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C {
    public static final int a() {
        return D.a();
    }

    public static final int b(String str, int i, int i2, int i3) {
        return E.a(str, i, i2, i3);
    }

    public static final long c(String str, long j, long j2, long j3) {
        return E.b(str, j, j2, j3);
    }

    public static final String d(String str) {
        return D.b(str);
    }

    public static final String e(String str, String str2) {
        return E.c(str, str2);
    }

    public static final boolean f(String str, boolean z) {
        return E.d(str, z);
    }
}

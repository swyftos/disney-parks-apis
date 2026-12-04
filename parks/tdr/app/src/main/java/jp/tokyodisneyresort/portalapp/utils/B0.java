package jp.tokyodisneyresort.portalapp.utils;

import java.io.IOException;
import java.util.List;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: RegularValidation.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\u0004\b\b\u0010\tJ#\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"Ljp/tokyodisneyresort/portalapp/utils/B0;", "", "<init>", "()V", "", "target", "", "regulars", "b", "(Ljava/lang/String;Ljava/util/List;)Ljava/lang/String;", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class B0 {
    public static final B0 a = new B0();

    private B0() {
    }

    public final String a(String target, List<String> regulars) throws IOException {
        C1346t.f(target, "target");
        C1346t.f(regulars, "regulars");
        Ua.p pVar = new Ua.p(C1321q.v0(regulars, "|", "[", "]", 0, null, null, 56, null));
        StringBuilder sb2 = new StringBuilder();
        int length = target.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = target.charAt(i);
            if (pVar.i(String.valueOf(cCharAt))) {
                sb2.append(cCharAt);
            }
        }
        return C1321q.v0(Ua.s.j1(sb2.toString()), "", null, null, 0, null, null, 62, null);
    }

    public final String b(String target, List<String> regulars) {
        C1346t.f(target, "target");
        C1346t.f(regulars, "regulars");
        return new Ua.p(C1321q.v0(regulars, "|", "[", "]", 0, null, null, 56, null)).k(target, "");
    }
}

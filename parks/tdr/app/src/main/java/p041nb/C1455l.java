package p041nb;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p038mb.AbstractC1415b;

/* JADX INFO: renamed from: nb.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Composers.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lnb/o;", "sb", "Lmb/b;", "json", "Lnb/h;", "a", "(Lnb/o;Lmb/b;)Lnb/h;", "kotlinx-serialization-json"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1455l {
    public static final C1451h a(o sb2, AbstractC1415b json) {
        C1346t.f(sb2, "sb");
        C1346t.f(json, "json");
        return json.getConfiguration().getPrettyPrint() ? new C1454k(sb2, json) : new C1451h(sb2);
    }
}

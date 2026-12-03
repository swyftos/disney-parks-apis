package U7;

import O7.N;
import io.realm.M;
import io.realm.W;
import io.realm.Z;
import java.util.List;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: RealmListExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\u001a9\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lio/realm/Z;", "E", "Lio/realm/W;", "Lio/realm/M;", "realm", "LO7/N;", "parkType", "", "a", "(Lio/realm/W;Lio/realm/M;LO7/N;)Ljava/util/List;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class K0 {
    public static final <E extends Z> List<E> a(W<E> w, M realm, N n) {
        C1346t.f(w, "<this>");
        C1346t.f(realm, "realm");
        if (n != null) {
            List<E> listW0 = realm.W0(w.x().t("parkTypeValue", n.b()).w());
            C1346t.c(listW0);
            return listW0;
        }
        List<E> listW1 = realm.W0(w);
        C1346t.c(listW1);
        return listW1;
    }
}

package jp.tokyodisneyresort.portalapp.ui.common.map;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: TdrMapAlgorithm.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J%\u0010\t\u001a\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u00020\u00020\b0\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/map/o;", "Lx6/c;", "Ljp/tokyodisneyresort/portalapp/ui/common/map/m;", "<init>", "()V", "", "zoom", "", "Lw6/a;", "f", "(F)Ljava/util/Set;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class o extends x6.c<TdrClusterItem> {
    public Set<? extends w6.a<TdrClusterItem>> f(float zoom) {
        if (zoom < 18.0f) {
            Set<? extends w6.a<TdrClusterItem>> setF = super.f(zoom);
            C1346t.e(setF, "getClusters(...)");
            return setF;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Collection<TdrClusterItem> collectionA = a();
        C1346t.e(collectionA, "getItems(...)");
        for (TdrClusterItem tdrClusterItem : collectionA) {
            x6.g gVar = new x6.g(tdrClusterItem.getLatLng());
            gVar.b(tdrClusterItem);
            linkedHashSet.add(gVar);
        }
        return linkedHashSet;
    }
}

package jp.tokyodisneyresort.portalapp.ui.common.map;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: TdrMapAlgorithm.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J%\u0010\t\u001a\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u00020\u00020\b0\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/map/o;", "Lt6/c;", "Ljp/tokyodisneyresort/portalapp/ui/common/map/m;", "<init>", "()V", "", "zoom", "", "Ls6/a;", "f", "(F)Ljava/util/Set;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class o extends p255t6.c<TdrClusterItem> {
    @Override // p255t6.c, p255t6.b
    public Set<? extends p242s6.a<TdrClusterItem>> f(float zoom) {
        if (zoom < 18.0f) {
            Set<? extends p242s6.a<TdrClusterItem>> setF = super.f(zoom);
            C4448t.e(setF, "getClusters(...)");
            return setF;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Collection<TdrClusterItem> collectionA = a();
        C4448t.e(collectionA, "getItems(...)");
        for (TdrClusterItem tdrClusterItem : collectionA) {
            p255t6.g gVar = new p255t6.g(tdrClusterItem.getLatLng());
            gVar.b(tdrClusterItem);
            linkedHashSet.add(gVar);
        }
        return linkedHashSet;
    }
}

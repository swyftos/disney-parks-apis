package jp.tokyodisneyresort.portalapp.ui.details.map;

import android.content.Context;
import java.util.Collection;
import java.util.Iterator;
import jp.tokyodisneyresort.portalapp.ui.common.map.TdrClusterItem;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: DetailMapClusterRender.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0015\u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u0017\u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u00112\u0006\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001a\u001a\u00020\u00192\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u0011H\u0014¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010!\u001a\u00020\u001c8\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R.\u0010)\u001a\u0004\u0018\u00010\u00072\b\u0010\"\u001a\u0004\u0018\u00010\u00078\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u0006*"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/details/map/E;", "Ljp/tokyodisneyresort/portalapp/ui/common/map/n;", "Landroid/content/Context;", "context", "Lcom/google/android/gms/maps/c;", "map", "Lw6/c;", "Ljp/tokyodisneyresort/portalapp/ui/common/map/m;", "clusterManager", "<init>", "(Landroid/content/Context;Lcom/google/android/gms/maps/c;Lw6/c;)V", "item", "Lcom/google/android/gms/maps/model/g;", "markerOptions", "Lza/G;", "f0", "(Ljp/tokyodisneyresort/portalapp/ui/common/map/m;Lcom/google/android/gms/maps/model/g;)V", "Lw6/a;", "cluster", "Lcom/google/android/gms/maps/model/f;", "marker", "W", "(Lw6/a;Lcom/google/android/gms/maps/model/f;)V", "S", "(Lw6/a;Lcom/google/android/gms/maps/model/g;)V", "", "Y", "(Lw6/a;)Z", "Ljp/tokyodisneyresort/portalapp/ui/common/map/F;", "x", "Ljp/tokyodisneyresort/portalapp/ui/common/map/F;", "b0", "()Ljp/tokyodisneyresort/portalapp/ui/common/map/F;", "markerIconCreator", "value", "y", "Ljp/tokyodisneyresort/portalapp/ui/common/map/m;", "e0", "()Ljp/tokyodisneyresort/portalapp/ui/common/map/m;", "g0", "(Ljp/tokyodisneyresort/portalapp/ui/common/map/m;)V", "selectedItem", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class E extends jp.tokyodisneyresort.portalapp.ui.common.map.n {

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private final jp.tokyodisneyresort.portalapp.ui.common.map.F markerIconCreator;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private TdrClusterItem selectedItem;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(Context context, com.google.android.gms.maps.c map, w6.c<TdrClusterItem> clusterManager) {
        super(context, map, clusterManager);
        C1346t.f(context, "context");
        C1346t.f(map, "map");
        C1346t.f(clusterManager, "clusterManager");
        this.markerIconCreator = new jp.tokyodisneyresort.portalapp.ui.common.map.F(context);
    }

    protected void S(w6.a<TdrClusterItem> cluster, com.google.android.gms.maps.model.g markerOptions) {
        C1346t.f(cluster, "cluster");
        C1346t.f(markerOptions, "markerOptions");
        boolean zContains = cluster.a().contains(getSelectedItem());
        jp.tokyodisneyresort.portalapp.ui.common.map.F markerIconCreator = getMarkerIconCreator();
        TdrClusterItem selectedItem = getSelectedItem();
        markerOptions.g0(com.google.android.gms.maps.model.b.a(markerIconCreator.m(cluster, selectedItem != null ? selectedItem.getParkType() : null, zContains).getIcon()));
    }

    protected void W(w6.a<TdrClusterItem> cluster, com.google.android.gms.maps.model.f marker) {
        C1346t.f(cluster, "cluster");
        C1346t.f(marker, "marker");
        boolean zContains = cluster.a().contains(getSelectedItem());
        jp.tokyodisneyresort.portalapp.ui.common.map.F markerIconCreator = getMarkerIconCreator();
        TdrClusterItem selectedItem = getSelectedItem();
        marker.f(com.google.android.gms.maps.model.b.a(markerIconCreator.m(cluster, selectedItem != null ? selectedItem.getParkType() : null, zContains).getIcon()));
    }

    protected boolean Y(w6.a<TdrClusterItem> cluster) {
        C1346t.f(cluster, "cluster");
        Collection collectionA = cluster.a();
        C1346t.e(collectionA, "getItems(...)");
        if (!collectionA.isEmpty()) {
            Iterator it = collectionA.iterator();
            while (it.hasNext()) {
                if (!((TdrClusterItem) it.next()).getMapItem().ta()) {
                    return false;
                }
            }
        }
        return cluster.d() > 1;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.common.map.n
    /* JADX INFO: renamed from: b0, reason: from getter */
    protected jp.tokyodisneyresort.portalapp.ui.common.map.F getMarkerIconCreator() {
        return this.markerIconCreator;
    }

    /* JADX INFO: renamed from: e0, reason: from getter */
    public TdrClusterItem getSelectedItem() {
        return this.selectedItem;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
    public void R(TdrClusterItem item, com.google.android.gms.maps.model.g markerOptions) {
        C1346t.f(item, "item");
        C1346t.f(markerOptions, "markerOptions");
        markerOptions.g0(com.google.android.gms.maps.model.b.a(getMarkerIconCreator().p(item, C1346t.a(item, getSelectedItem())).getIcon()));
    }

    public void g0(TdrClusterItem tdrClusterItem) {
        if (C1346t.a(this.selectedItem, tdrClusterItem)) {
            return;
        }
        TdrClusterItem tdrClusterItem2 = this.selectedItem;
        if (tdrClusterItem2 != null) {
            Z(tdrClusterItem2);
        }
        this.selectedItem = tdrClusterItem;
        if (tdrClusterItem != null) {
            c0(tdrClusterItem);
        }
    }
}

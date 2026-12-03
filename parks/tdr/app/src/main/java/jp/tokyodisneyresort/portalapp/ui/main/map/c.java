package jp.tokyodisneyresort.portalapp.ui.main.map;

import android.content.Context;
import android.graphics.Bitmap;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import jp.tokyodisneyresort.portalapp.ui.common.map.F;
import jp.tokyodisneyresort.portalapp.ui.common.map.TdrClusterItem;
import jp.tokyodisneyresort.portalapp.ui.common.map.n;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: MainMapClusterRenderer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0017\u001a\u00020\u000b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u0019\u001a\u00020\u000b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u00132\u0006\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001c\u001a\u00020\u001b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u0013H\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001e\u0010\rR\u001a\u0010$\u001a\u00020\u001f8\u0014X\u0094\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R<\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020&0%2\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020&0%8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+RH\u0010/\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0013\u0012\u0004\u0012\u00020&0%2\u0018\u0010'\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0013\u0012\u0004\u0012\u00020&0%8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b-\u0010)\u001a\u0004\b.\u0010+R.\u00106\u001a\u0004\u0018\u00010\u00072\b\u0010'\u001a\u0004\u0018\u00010\u00078\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105¨\u00067"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/map/c;", "Ljp/tokyodisneyresort/portalapp/ui/common/map/n;", "Landroid/content/Context;", "context", "Lcom/google/android/gms/maps/c;", "map", "Lw6/c;", "Ljp/tokyodisneyresort/portalapp/ui/common/map/m;", "clusterManager", "<init>", "(Landroid/content/Context;Lcom/google/android/gms/maps/c;Lw6/c;)V", "Lza/G;", "i0", "()V", "item", "Lcom/google/android/gms/maps/model/g;", "markerOptions", "h0", "(Ljp/tokyodisneyresort/portalapp/ui/common/map/m;Lcom/google/android/gms/maps/model/g;)V", "Lw6/a;", "cluster", "Lcom/google/android/gms/maps/model/f;", "marker", "W", "(Lw6/a;Lcom/google/android/gms/maps/model/f;)V", "S", "(Lw6/a;Lcom/google/android/gms/maps/model/g;)V", "", "Y", "(Lw6/a;)Z", "g", "Ljp/tokyodisneyresort/portalapp/ui/common/map/F;", "x", "Ljp/tokyodisneyresort/portalapp/ui/common/map/F;", "b0", "()Ljp/tokyodisneyresort/portalapp/ui/common/map/F;", "markerIconCreator", "", "Landroid/graphics/Bitmap;", "value", "y", "Ljava/util/Map;", "f0", "()Ljava/util/Map;", "clusterItemIcons", "z", "e0", "clusterIcons", "A", "Ljp/tokyodisneyresort/portalapp/ui/common/map/m;", "g0", "()Ljp/tokyodisneyresort/portalapp/ui/common/map/m;", "j0", "(Ljp/tokyodisneyresort/portalapp/ui/common/map/m;)V", "selectedItem", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class c extends n {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private TdrClusterItem selectedItem;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private final F markerIconCreator;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private Map<TdrClusterItem, Bitmap> clusterItemIcons;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private Map<w6.a<TdrClusterItem>, Bitmap> clusterIcons;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Context context, com.google.android.gms.maps.c map, w6.c<TdrClusterItem> clusterManager) {
        super(context, map, clusterManager);
        C1346t.f(context, "context");
        C1346t.f(map, "map");
        C1346t.f(clusterManager, "clusterManager");
        this.markerIconCreator = new F(context);
        this.clusterItemIcons = new LinkedHashMap();
        this.clusterIcons = new LinkedHashMap();
    }

    protected void S(w6.a<TdrClusterItem> cluster, com.google.android.gms.maps.model.g markerOptions) {
        C1346t.f(cluster, "cluster");
        C1346t.f(markerOptions, "markerOptions");
        boolean zContains = cluster.a().contains(getSelectedItem());
        F markerIconCreator = getMarkerIconCreator();
        TdrClusterItem selectedItem = getSelectedItem();
        F.TdrMarkerIcon tdrMarkerIconM = markerIconCreator.m(cluster, selectedItem != null ? selectedItem.getParkType() : null, zContains);
        markerOptions.g0(com.google.android.gms.maps.model.b.a(tdrMarkerIconM.getIcon()));
        this.clusterIcons.put(cluster, tdrMarkerIconM.getIcon());
    }

    protected void W(w6.a<TdrClusterItem> cluster, com.google.android.gms.maps.model.f marker) {
        C1346t.f(cluster, "cluster");
        C1346t.f(marker, "marker");
        boolean zContains = cluster.a().contains(getSelectedItem());
        F markerIconCreator = getMarkerIconCreator();
        TdrClusterItem selectedItem = getSelectedItem();
        F.TdrMarkerIcon tdrMarkerIconM = markerIconCreator.m(cluster, selectedItem != null ? selectedItem.getParkType() : null, zContains);
        marker.f(com.google.android.gms.maps.model.b.a(tdrMarkerIconM.getIcon()));
        this.clusterIcons.put(cluster, tdrMarkerIconM.getIcon());
    }

    protected boolean Y(w6.a<TdrClusterItem> cluster) {
        C1346t.f(cluster, "cluster");
        return cluster.d() > 1;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.common.map.n
    /* JADX INFO: renamed from: b0, reason: from getter */
    protected F getMarkerIconCreator() {
        return this.markerIconCreator;
    }

    public final Map<w6.a<TdrClusterItem>, Bitmap> e0() {
        return this.clusterIcons;
    }

    public final Map<TdrClusterItem, Bitmap> f0() {
        return this.clusterItemIcons;
    }

    public void g() {
        super.g();
        this.clusterItemIcons.clear();
        this.clusterIcons.clear();
    }

    /* JADX INFO: renamed from: g0, reason: from getter */
    public TdrClusterItem getSelectedItem() {
        return this.selectedItem;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
    public void R(TdrClusterItem item, com.google.android.gms.maps.model.g markerOptions) throws IOException {
        C1346t.f(item, "item");
        C1346t.f(markerOptions, "markerOptions");
        F.TdrMarkerIcon tdrMarkerIconN = getMarkerIconCreator().n(item, C1346t.a(item, getSelectedItem()));
        markerOptions.g0(com.google.android.gms.maps.model.b.a(tdrMarkerIconN.getIcon())).n0(item.getZIndex());
        this.clusterItemIcons.put(item, tdrMarkerIconN.getIcon());
    }

    public final void i0() {
        this.clusterItemIcons.clear();
        this.clusterIcons.clear();
    }

    public void j0(TdrClusterItem tdrClusterItem) {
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

package jp.tokyodisneyresort.portalapp.ui.common.map;

import O7.N;
import U7.C1908E0;
import com.google.android.gms.maps.model.LatLng;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.common.map.m, reason: from toString */
/* JADX INFO: compiled from: TdrClusterItem.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0011\n\u0002\u0010\u0006\n\u0002\b\u001d\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB+\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J0\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000fJ\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010!\u001a\u0004\b\"\u0010#R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010$R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010%\u001a\u0004\b&\u0010'R\"\u0010.\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u00105\u001a\u00020/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b0\u00102\"\u0004\b3\u00104R\"\u00108\u001a\u00020/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u00101\u001a\u0004\b6\u00102\"\u0004\b7\u00104R*\u0010@\u001a\u00020\n2\u0006\u00109\u001a\u00020\n8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u0016\u0010B\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010AR\u001a\u0010D\u001a\u00020\u001a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010C\u001a\u0004\b:\u0010\u001cR\u001a\u0010G\u001a\u00020\u001a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bE\u0010C\u001a\u0004\bF\u0010\u001cR\u0017\u0010I\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bF\u0010$\u001a\u0004\bE\u0010HR\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010;\u001a\u0004\bJ\u0010=\"\u0004\bK\u0010?¨\u0006L"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/map/m;", "Lw6/b;", "LP7/c;", "mapItem", "LO7/N;", "currentLocation", "Lg8/a;", "openState", "<init>", "(LP7/c;LO7/N;Lg8/a;)V", "", "isSnapPhoto", "(LP7/c;LO7/N;ZLg8/a;)V", "", "getTitle", "()Ljava/lang/String;", "b", "Lcom/google/android/gms/maps/model/LatLng;", "getPosition", "()Lcom/google/android/gms/maps/model/LatLng;", "", "a", "()Ljava/lang/Float;", "c", "(LP7/c;LO7/N;Lg8/a;)Ljp/tokyodisneyresort/portalapp/ui/common/map/m;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "LP7/c;", "h", "()LP7/c;", "LO7/N;", "Lg8/a;", "i", "()Lg8/a;", "d", "F", "l", "()F", "r", "(F)V", "zIndex", "", "e", "D", "()D", "o", "(D)V", "adjustedLat", "f", "p", "adjustedLng", "value", "g", "Z", "m", "()Z", "q", "(Z)V", "isPositionAdjusted", "Lcom/google/android/gms/maps/model/LatLng;", "latLng", "I", "iconRes", "j", "k", "selectedIconRes", "()LO7/N;", "parkType", "n", "setSnapPhoto", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final /* data */ class TdrClusterItem implements w6.b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final P7.c mapItem;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final N currentLocation;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final g8.a openState;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private float zIndex;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private double adjustedLat;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private double adjustedLng;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private boolean isPositionAdjusted;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private LatLng latLng;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final int iconRes;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final int selectedIconRes;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final N parkType;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private boolean isSnapPhoto;

    public TdrClusterItem(P7.c mapItem, N n, g8.a openState) {
        C1346t.f(mapItem, "mapItem");
        C1346t.f(openState, "openState");
        this.mapItem = mapItem;
        this.currentLocation = n;
        this.openState = openState;
        this.zIndex = jp.tokyodisneyresort.portalapp.ui.main.map.l.FACILITY.getZIndex();
        this.latLng = C1908E0.f(mapItem);
        this.iconRes = mapItem.ne();
        this.selectedIconRes = mapItem.id();
        this.parkType = mapItem.K6();
    }

    public static /* synthetic */ TdrClusterItem d(TdrClusterItem tdrClusterItem, P7.c cVar, N n, g8.a aVar, int i, Object obj) {
        if ((i & 1) != 0) {
            cVar = tdrClusterItem.mapItem;
        }
        if ((i & 2) != 0) {
            n = tdrClusterItem.currentLocation;
        }
        if ((i & 4) != 0) {
            aVar = tdrClusterItem.openState;
        }
        return tdrClusterItem.c(cVar, n, aVar);
    }

    public Float a() {
        return Float.valueOf(this.zIndex);
    }

    public String b() {
        return "";
    }

    public final TdrClusterItem c(P7.c mapItem, N currentLocation, g8.a openState) {
        C1346t.f(mapItem, "mapItem");
        C1346t.f(openState, "openState");
        return new TdrClusterItem(mapItem, currentLocation, openState);
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final double getAdjustedLat() {
        return this.adjustedLat;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TdrClusterItem)) {
            return false;
        }
        TdrClusterItem tdrClusterItem = (TdrClusterItem) other;
        return C1346t.a(this.mapItem, tdrClusterItem.mapItem) && this.currentLocation == tdrClusterItem.currentLocation && C1346t.a(this.openState, tdrClusterItem.openState);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final double getAdjustedLng() {
        return this.adjustedLng;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getIconRes() {
        return this.iconRes;
    }

    /* JADX INFO: renamed from: getPosition, reason: from getter */
    public LatLng getLatLng() {
        return this.latLng;
    }

    public String getTitle() {
        return this.mapItem.getTitle();
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final P7.c getMapItem() {
        return this.mapItem;
    }

    public int hashCode() {
        int iHashCode = this.mapItem.hashCode() * 31;
        N n = this.currentLocation;
        return ((iHashCode + (n == null ? 0 : n.hashCode())) * 31) + this.openState.hashCode();
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final g8.a getOpenState() {
        return this.openState;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final N getParkType() {
        return this.parkType;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final int getSelectedIconRes() {
        return this.selectedIconRes;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final float getZIndex() {
        return this.zIndex;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final boolean getIsPositionAdjusted() {
        return this.isPositionAdjusted;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final boolean getIsSnapPhoto() {
        return this.isSnapPhoto;
    }

    public final void o(double d) {
        this.adjustedLat = d;
    }

    public final void p(double d) {
        this.adjustedLng = d;
    }

    public final void q(boolean z) {
        if (this.isPositionAdjusted == z) {
            return;
        }
        this.isPositionAdjusted = z;
        this.latLng = z ? new LatLng(this.adjustedLat, this.adjustedLng) : C1908E0.f(this.mapItem);
    }

    public final void r(float f) {
        this.zIndex = f;
    }

    public String toString() {
        return "TdrClusterItem(mapItem=" + this.mapItem + ", currentLocation=" + this.currentLocation + ", openState=" + this.openState + ")";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TdrClusterItem(P7.c mapItem, N n, boolean z, g8.a openState) {
        this(mapItem, n, openState);
        C1346t.f(mapItem, "mapItem");
        C1346t.f(openState, "openState");
        this.isSnapPhoto = z;
    }
}

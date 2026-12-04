package D8;

import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import java.util.List;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p066w8.RequestStatus;

/* JADX INFO: renamed from: D8.u, reason: from toString */
/* JADX INFO: compiled from: LocationState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b)\b\u0087\b\u0018\u00002\u00020\u0001Ba\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010%\u001a\u0004\b*\u0010'\"\u0004\b+\u0010)R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R(\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b2\u00104\"\u0004\b5\u00106R\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b.\u00107\u001a\u0004\b,\u00108\"\u0004\b9\u0010:R$\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b$\u0010=\"\u0004\b>\u0010?R\"\u0010\u0011\u001a\u00020\u00108\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b&\u0010@\u001a\u0004\b;\u0010A\"\u0004\b\u001e\u0010B¨\u0006C"}, d2 = {"LD8/u;", "Lw8/j;", "Lcom/google/android/gms/maps/model/LatLng;", "latlng", "", "isInPark", "isInParkMeasure", "LO7/N;", "parkType", "", "LO7/M;", "parkAreaCoordinateTypeList", "Lg8/a;", "openState", "Lcom/google/android/gms/maps/model/CameraPosition;", "cameraPosition", "Lw8/t;", "requestStatus", "<init>", "(Lcom/google/android/gms/maps/model/LatLng;ZZLO7/N;Ljava/util/List;Lg8/a;Lcom/google/android/gms/maps/model/CameraPosition;Lw8/t;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/google/android/gms/maps/model/LatLng;", "c", "()Lcom/google/android/gms/maps/model/LatLng;", "m", "(Lcom/google/android/gms/maps/model/LatLng;)V", "b", "Z", "h", "()Z", "k", "(Z)V", "i", "l", "d", "LO7/N;", "f", "()LO7/N;", "p", "(LO7/N;)V", "e", "Ljava/util/List;", "()Ljava/util/List;", "o", "(Ljava/util/List;)V", "Lg8/a;", "()Lg8/a;", "n", "(Lg8/a;)V", "g", "Lcom/google/android/gms/maps/model/CameraPosition;", "()Lcom/google/android/gms/maps/model/CameraPosition;", "j", "(Lcom/google/android/gms/maps/model/CameraPosition;)V", "Lw8/t;", "()Lw8/t;", "(Lw8/t;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final /* data */ class LocationState implements p066w8.j {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private LatLng latlng;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private boolean isInPark;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private boolean isInParkMeasure;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private O7.N parkType;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private List<? extends O7.M> parkAreaCoordinateTypeList;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private g8.a openState;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    private CameraPosition cameraPosition;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    private RequestStatus requestStatus;

    public LocationState() {
        this(null, false, false, null, null, null, null, null, 255, null);
    }

    @Override // p066w8.j
    public void a(RequestStatus requestStatus) {
        C1346t.f(requestStatus, "<set-?>");
        this.requestStatus = requestStatus;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final CameraPosition getCameraPosition() {
        return this.cameraPosition;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final LatLng getLatlng() {
        return this.latlng;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final g8.a getOpenState() {
        return this.openState;
    }

    public final List<O7.M> e() {
        return this.parkAreaCoordinateTypeList;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocationState)) {
            return false;
        }
        LocationState locationState = (LocationState) other;
        return C1346t.a(this.latlng, locationState.latlng) && this.isInPark == locationState.isInPark && this.isInParkMeasure == locationState.isInParkMeasure && this.parkType == locationState.parkType && C1346t.a(this.parkAreaCoordinateTypeList, locationState.parkAreaCoordinateTypeList) && C1346t.a(this.openState, locationState.openState) && C1346t.a(this.cameraPosition, locationState.cameraPosition) && C1346t.a(this.requestStatus, locationState.requestStatus);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final O7.N getParkType() {
        return this.parkType;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public RequestStatus getRequestStatus() {
        return this.requestStatus;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getIsInPark() {
        return this.isInPark;
    }

    public int hashCode() {
        int iHashCode = ((((this.latlng.hashCode() * 31) + Boolean.hashCode(this.isInPark)) * 31) + Boolean.hashCode(this.isInParkMeasure)) * 31;
        O7.N n = this.parkType;
        int iHashCode2 = (((((iHashCode + (n == null ? 0 : n.hashCode())) * 31) + this.parkAreaCoordinateTypeList.hashCode()) * 31) + this.openState.hashCode()) * 31;
        CameraPosition cameraPosition = this.cameraPosition;
        return ((iHashCode2 + (cameraPosition != null ? cameraPosition.hashCode() : 0)) * 31) + this.requestStatus.hashCode();
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final boolean getIsInParkMeasure() {
        return this.isInParkMeasure;
    }

    public final void j(CameraPosition cameraPosition) {
        this.cameraPosition = cameraPosition;
    }

    public final void k(boolean z) {
        this.isInPark = z;
    }

    public final void l(boolean z) {
        this.isInParkMeasure = z;
    }

    public final void m(LatLng latLng) {
        C1346t.f(latLng, "<set-?>");
        this.latlng = latLng;
    }

    public final void n(g8.a aVar) {
        C1346t.f(aVar, "<set-?>");
        this.openState = aVar;
    }

    public final void o(List<? extends O7.M> list) {
        C1346t.f(list, "<set-?>");
        this.parkAreaCoordinateTypeList = list;
    }

    public final void p(O7.N n) {
        this.parkType = n;
    }

    public String toString() {
        return "LocationState(latlng=" + this.latlng + ", isInPark=" + this.isInPark + ", isInParkMeasure=" + this.isInParkMeasure + ", parkType=" + this.parkType + ", parkAreaCoordinateTypeList=" + this.parkAreaCoordinateTypeList + ", openState=" + this.openState + ", cameraPosition=" + this.cameraPosition + ", requestStatus=" + this.requestStatus + ")";
    }

    public LocationState(LatLng latlng, boolean z, boolean z2, O7.N n, List<? extends O7.M> parkAreaCoordinateTypeList, g8.a openState, CameraPosition cameraPosition, RequestStatus requestStatus) {
        C1346t.f(latlng, "latlng");
        C1346t.f(parkAreaCoordinateTypeList, "parkAreaCoordinateTypeList");
        C1346t.f(openState, "openState");
        C1346t.f(requestStatus, "requestStatus");
        this.latlng = latlng;
        this.isInPark = z;
        this.isInParkMeasure = z2;
        this.parkType = n;
        this.parkAreaCoordinateTypeList = parkAreaCoordinateTypeList;
        this.openState = openState;
        this.cameraPosition = cameraPosition;
        this.requestStatus = requestStatus;
    }

    public /* synthetic */ LocationState(LatLng latLng, boolean z, boolean z2, O7.N n, List list, g8.a aVar, CameraPosition cameraPosition, RequestStatus requestStatus, int i, C1338k c1338k) {
        this((i & 1) != 0 ? new LatLng(0.0d, 0.0d) : latLng, (i & 2) != 0 ? false : z, (i & 4) == 0 ? z2 : false, (i & 8) != 0 ? null : n, (i & 16) != 0 ? C1321q.k() : list, (i & 32) != 0 ? new g8.a(false, false, false, false, false, false, false, 127, (C1338k) null) : aVar, (i & 64) != 0 ? null : cameraPosition, (i & 128) != 0 ? new RequestStatus(null, null, 3, null) : requestStatus);
    }
}

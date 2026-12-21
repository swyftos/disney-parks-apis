package C8;

import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import java.util.List;
import p075f8.OpenState;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p283v8.RequestStatus;

/* JADX INFO: renamed from: C8.u, reason: from toString */
/* JADX INFO: compiled from: LocationState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b)\b\u0087\b\u0018\u00002\u00020\u0001Ba\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010%\u001a\u0004\b*\u0010'\"\u0004\b+\u0010)R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R(\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b2\u00104\"\u0004\b5\u00106R\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b.\u00107\u001a\u0004\b,\u00108\"\u0004\b9\u0010:R$\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b$\u0010=\"\u0004\b>\u0010?R\"\u0010\u0011\u001a\u00020\u00108\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b&\u0010@\u001a\u0004\b;\u0010A\"\u0004\b\u001e\u0010B¨\u0006C"}, d2 = {"LC8/u;", "Lv8/k;", "Lcom/google/android/gms/maps/model/LatLng;", "latlng", "", "isInPark", "isInParkMeasure", "LL7/N;", "parkType", "", "LL7/M;", "parkAreaCoordinateTypeList", "Lf8/a;", "openState", "Lcom/google/android/gms/maps/model/CameraPosition;", "cameraPosition", "Lv8/u;", "requestStatus", "<init>", "(Lcom/google/android/gms/maps/model/LatLng;ZZLL7/N;Ljava/util/List;Lf8/a;Lcom/google/android/gms/maps/model/CameraPosition;Lv8/u;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/google/android/gms/maps/model/LatLng;", "c", "()Lcom/google/android/gms/maps/model/LatLng;", "m", "(Lcom/google/android/gms/maps/model/LatLng;)V", "b", "Z", "h", "()Z", "k", "(Z)V", "i", "l", "d", "LL7/N;", "f", "()LL7/N;", "p", "(LL7/N;)V", "e", "Ljava/util/List;", "()Ljava/util/List;", "o", "(Ljava/util/List;)V", "Lf8/a;", "()Lf8/a;", "n", "(Lf8/a;)V", "g", "Lcom/google/android/gms/maps/model/CameraPosition;", "()Lcom/google/android/gms/maps/model/CameraPosition;", "j", "(Lcom/google/android/gms/maps/model/CameraPosition;)V", "Lv8/u;", "()Lv8/u;", "(Lv8/u;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class LocationState implements p283v8.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private LatLng latlng;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private boolean isInPark;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private boolean isInParkMeasure;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private L7.N parkType;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private List<? extends L7.M> parkAreaCoordinateTypeList;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private OpenState openState;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private CameraPosition cameraPosition;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private RequestStatus requestStatus;

    public LocationState() {
        this(null, false, false, null, null, null, null, null, 255, null);
    }

    @Override // p283v8.k
    public void a(RequestStatus requestStatus) {
        C4448t.f(requestStatus, "<set-?>");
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
    public final OpenState getOpenState() {
        return this.openState;
    }

    public final List<L7.M> e() {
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
        return C4448t.a(this.latlng, locationState.latlng) && this.isInPark == locationState.isInPark && this.isInParkMeasure == locationState.isInParkMeasure && this.parkType == locationState.parkType && C4448t.a(this.parkAreaCoordinateTypeList, locationState.parkAreaCoordinateTypeList) && C4448t.a(this.openState, locationState.openState) && C4448t.a(this.cameraPosition, locationState.cameraPosition) && C4448t.a(this.requestStatus, locationState.requestStatus);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final L7.N getParkType() {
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
        L7.N n10 = this.parkType;
        int iHashCode2 = (((((iHashCode + (n10 == null ? 0 : n10.hashCode())) * 31) + this.parkAreaCoordinateTypeList.hashCode()) * 31) + this.openState.hashCode()) * 31;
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

    public final void k(boolean z10) {
        this.isInPark = z10;
    }

    public final void l(boolean z10) {
        this.isInParkMeasure = z10;
    }

    public final void m(LatLng latLng) {
        C4448t.f(latLng, "<set-?>");
        this.latlng = latLng;
    }

    public final void n(OpenState openState) {
        C4448t.f(openState, "<set-?>");
        this.openState = openState;
    }

    public final void o(List<? extends L7.M> list) {
        C4448t.f(list, "<set-?>");
        this.parkAreaCoordinateTypeList = list;
    }

    public final void p(L7.N n10) {
        this.parkType = n10;
    }

    public String toString() {
        return "LocationState(latlng=" + this.latlng + ", isInPark=" + this.isInPark + ", isInParkMeasure=" + this.isInParkMeasure + ", parkType=" + this.parkType + ", parkAreaCoordinateTypeList=" + this.parkAreaCoordinateTypeList + ", openState=" + this.openState + ", cameraPosition=" + this.cameraPosition + ", requestStatus=" + this.requestStatus + ")";
    }

    public LocationState(LatLng latlng, boolean z10, boolean z11, L7.N n10, List<? extends L7.M> parkAreaCoordinateTypeList, OpenState openState, CameraPosition cameraPosition, RequestStatus requestStatus) {
        C4448t.f(latlng, "latlng");
        C4448t.f(parkAreaCoordinateTypeList, "parkAreaCoordinateTypeList");
        C4448t.f(openState, "openState");
        C4448t.f(requestStatus, "requestStatus");
        this.latlng = latlng;
        this.isInPark = z10;
        this.isInParkMeasure = z11;
        this.parkType = n10;
        this.parkAreaCoordinateTypeList = parkAreaCoordinateTypeList;
        this.openState = openState;
        this.cameraPosition = cameraPosition;
        this.requestStatus = requestStatus;
    }

    public /* synthetic */ LocationState(LatLng latLng, boolean z10, boolean z11, L7.N n10, List list, OpenState openState, CameraPosition cameraPosition, RequestStatus requestStatus, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? new LatLng(0.0d, 0.0d) : latLng, (i10 & 2) != 0 ? false : z10, (i10 & 4) == 0 ? z11 : false, (i10 & 8) != 0 ? null : n10, (i10 & 16) != 0 ? C4423q.k() : list, (i10 & 32) != 0 ? new OpenState(false, false, false, false, false, false, false, 127, null) : openState, (i10 & 64) != 0 ? null : cameraPosition, (i10 & 128) != 0 ? new RequestStatus(null, null, 3, null) : requestStatus);
    }
}

package C8;

import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import java.util.List;
import p075f8.OpenState;
import p283v8.RequestStatus;

/* JADX INFO: compiled from: LocationStateStore.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class v extends p178n7.a<LocationState> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final hc.a<LatLng> f1360b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final hc.a<Boolean> f1361c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final hc.a<Boolean> f1362d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final hc.a<L7.N> f1363e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final hc.a<List<? extends L7.M>> f1364f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final hc.a<OpenState> f1365g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final hc.a<CameraPosition> f1366h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final hc.a<RequestStatus> f1367i;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [C8.u, T] */
    public v() {
        this.f48859a = new LocationState();
        this.f1360b = hc.a.B();
        this.f1361c = hc.a.C(Boolean.valueOf(((LocationState) this.f48859a).getIsInPark()));
        this.f1362d = hc.a.C(Boolean.valueOf(((LocationState) this.f48859a).getIsInParkMeasure()));
        this.f1363e = hc.a.B();
        this.f1364f = hc.a.B();
        this.f1365g = hc.a.B();
        this.f1366h = hc.a.B();
        this.f1367i = hc.a.B();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p178n7.a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public LocationState a() {
        LocationState locationState = new LocationState();
        locationState.m(((LocationState) this.f48859a).getLatlng());
        locationState.k(((LocationState) this.f48859a).getIsInPark());
        locationState.l(((LocationState) this.f48859a).getIsInParkMeasure());
        locationState.p(((LocationState) this.f48859a).getParkType());
        locationState.o(((LocationState) this.f48859a).e());
        locationState.n(((LocationState) this.f48859a).getOpenState());
        locationState.j(((LocationState) this.f48859a).getCameraPosition());
        locationState.a(((LocationState) this.f48859a).getRequestStatus());
        return locationState;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p178n7.a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void c(LocationState locationState) {
        if (locationState.getLatlng() != null && (((LocationState) this.f48859a).getLatlng() == null || !((LocationState) this.f48859a).getLatlng().equals(locationState.getLatlng()))) {
            ((LocationState) this.f48859a).m(locationState.getLatlng());
            this.f1360b.e(locationState.getLatlng());
        }
        if (((LocationState) this.f48859a).getIsInPark() != locationState.getIsInPark()) {
            ((LocationState) this.f48859a).k(locationState.getIsInPark());
            this.f1361c.e(Boolean.valueOf(locationState.getIsInPark()));
        }
        if (((LocationState) this.f48859a).getIsInParkMeasure() != locationState.getIsInParkMeasure()) {
            ((LocationState) this.f48859a).l(locationState.getIsInParkMeasure());
            this.f1362d.e(Boolean.valueOf(locationState.getIsInParkMeasure()));
        }
        if (((LocationState) this.f48859a).getParkType() == null || !((LocationState) this.f48859a).getParkType().equals(locationState.getParkType())) {
            ((LocationState) this.f48859a).p(locationState.getParkType());
            this.f1363e.e(locationState.getParkType());
        }
        ((LocationState) this.f48859a).o(locationState.e());
        this.f1364f.e(locationState.e());
        if (locationState.getOpenState() != null && (((LocationState) this.f48859a).getOpenState() == null || !((LocationState) this.f48859a).getOpenState().equals(locationState.getOpenState()))) {
            ((LocationState) this.f48859a).n(locationState.getOpenState());
            this.f1365g.e(locationState.getOpenState());
        }
        if (locationState.getCameraPosition() != null && (((LocationState) this.f48859a).getCameraPosition() == null || !((LocationState) this.f48859a).getCameraPosition().equals(locationState.getCameraPosition()))) {
            ((LocationState) this.f48859a).j(locationState.getCameraPosition());
            this.f1366h.e(locationState.getCameraPosition());
        }
        if (locationState.getRequestStatus() != null) {
            if (((LocationState) this.f48859a).getRequestStatus() == null || !((LocationState) this.f48859a).getRequestStatus().equals(locationState.getRequestStatus())) {
                ((LocationState) this.f48859a).a(locationState.getRequestStatus());
                this.f1367i.e(locationState.getRequestStatus());
            }
        }
    }
}

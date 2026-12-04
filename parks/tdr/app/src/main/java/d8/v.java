package D8;

import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import java.util.List;
import p066w8.RequestStatus;

/* JADX INFO: compiled from: LocationStateStore.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class v extends r7.a<LocationState> {
    public final hc.a<LatLng> b;
    public final hc.a<Boolean> c;
    public final hc.a<Boolean> d;
    public final hc.a<O7.N> e;
    public final hc.a<List<? extends O7.M>> f;
    public final hc.a<g8.a> g;
    public final hc.a<CameraPosition> h;
    public final hc.a<RequestStatus> i;

    public v() {
        ((r7.a) this).a = new LocationState();
        this.b = hc.a.B();
        this.c = hc.a.C(Boolean.valueOf(((LocationState) ((r7.a) this).a).getIsInPark()));
        this.d = hc.a.C(Boolean.valueOf(((LocationState) ((r7.a) this).a).getIsInParkMeasure()));
        this.e = hc.a.B();
        this.f = hc.a.B();
        this.g = hc.a.B();
        this.h = hc.a.B();
        this.i = hc.a.B();
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public LocationState a() {
        LocationState locationState = new LocationState();
        locationState.m(((LocationState) ((r7.a) this).a).getLatlng());
        locationState.k(((LocationState) ((r7.a) this).a).getIsInPark());
        locationState.l(((LocationState) ((r7.a) this).a).getIsInParkMeasure());
        locationState.p(((LocationState) ((r7.a) this).a).getParkType());
        locationState.o(((LocationState) ((r7.a) this).a).e());
        locationState.n(((LocationState) ((r7.a) this).a).getOpenState());
        locationState.j(((LocationState) ((r7.a) this).a).getCameraPosition());
        locationState.a(((LocationState) ((r7.a) this).a).getRequestStatus());
        return locationState;
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void c(LocationState locationState) {
        if (locationState.getLatlng() != null && (((LocationState) ((r7.a) this).a).getLatlng() == null || !((LocationState) ((r7.a) this).a).getLatlng().equals(locationState.getLatlng()))) {
            ((LocationState) ((r7.a) this).a).m(locationState.getLatlng());
            this.b.e(locationState.getLatlng());
        }
        if (((LocationState) ((r7.a) this).a).getIsInPark() != locationState.getIsInPark()) {
            ((LocationState) ((r7.a) this).a).k(locationState.getIsInPark());
            this.c.e(Boolean.valueOf(locationState.getIsInPark()));
        }
        if (((LocationState) ((r7.a) this).a).getIsInParkMeasure() != locationState.getIsInParkMeasure()) {
            ((LocationState) ((r7.a) this).a).l(locationState.getIsInParkMeasure());
            this.d.e(Boolean.valueOf(locationState.getIsInParkMeasure()));
        }
        if (((LocationState) ((r7.a) this).a).getParkType() == null || !((LocationState) ((r7.a) this).a).getParkType().equals(locationState.getParkType())) {
            ((LocationState) ((r7.a) this).a).p(locationState.getParkType());
            this.e.e(locationState.getParkType());
        }
        ((LocationState) ((r7.a) this).a).o(locationState.e());
        this.f.e(locationState.e());
        if (locationState.getOpenState() != null && (((LocationState) ((r7.a) this).a).getOpenState() == null || !((LocationState) ((r7.a) this).a).getOpenState().equals(locationState.getOpenState()))) {
            ((LocationState) ((r7.a) this).a).n(locationState.getOpenState());
            this.g.e(locationState.getOpenState());
        }
        if (locationState.getCameraPosition() != null && (((LocationState) ((r7.a) this).a).getCameraPosition() == null || !((LocationState) ((r7.a) this).a).getCameraPosition().equals(locationState.getCameraPosition()))) {
            ((LocationState) ((r7.a) this).a).j(locationState.getCameraPosition());
            this.h.e(locationState.getCameraPosition());
        }
        if (locationState.getRequestStatus() != null) {
            if (((LocationState) ((r7.a) this).a).getRequestStatus() == null || !((LocationState) ((r7.a) this).a).getRequestStatus().equals(locationState.getRequestStatus())) {
                ((LocationState) ((r7.a) this).a).a(locationState.getRequestStatus());
                this.i.e(locationState.getRequestStatus());
            }
        }
    }
}

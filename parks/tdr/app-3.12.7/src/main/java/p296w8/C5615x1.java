package p296w8;

import C8.LocationState;
import Ka.a;
import L7.M;
import L7.N;
import X7.b;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import io.realm.W;
import java.io.IOException;
import java.util.Date;
import java.util.Iterator;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.ParkConditionResponseV3;
import jp.tokyodisneyresort.portalapp.domain.data.ParkScheduleV2;
import jp.tokyodisneyresort.portalapp.domain.realm.LatestLatLng;
import p075f8.OpenState;
import p075f8.f;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p283v8.i;
import p311xa.C5737p;
import p311xa.E0;
import p335z8.B;

/* JADX INFO: renamed from: w8.x1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LocationActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000f¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000f¢\u0006\u0004\b\u0016\u0010\u0015J\u0019\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000f¢\u0006\u0004\b\u0017\u0010\u0015J\u0019\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000f¢\u0006\u0004\b\u0018\u0010\u0015J!\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000f2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lw8/x1;", "", "Lf8/f;", "parkLogic", "LX7/b;", "locationLogic", "<init>", "(Lf8/f;LX7/b;)V", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ParkConditionResponseV3;", "response", "Lf8/a;", "i", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ParkConditionResponseV3;)Lf8/a;", "Lcom/google/android/gms/maps/model/LatLng;", "currentLatLng", "Lkotlin/Function0;", "Lv8/i;", "LC8/u;", "n", "(Lcom/google/android/gms/maps/model/LatLng;)LKa/a;", "l", "()LKa/a;", "j", "g", "r", "Lcom/google/android/gms/maps/model/CameraPosition;", "cameraPosition", "p", "(Lcom/google/android/gms/maps/model/CameraPosition;)LKa/a;", "a", "Lf8/f;", "b", "LX7/b;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C5615x1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final f parkLogic;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final b locationLogic;

    public C5615x1(f parkLogic, b locationLogic) {
        C4448t.f(parkLogic, "parkLogic");
        C4448t.f(locationLogic, "locationLogic");
        this.parkLogic = parkLogic;
        this.locationLogic = locationLogic;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i h(C5615x1 c5615x1) throws ServerErrorException, IOException {
        ParkConditionResponseV3 parkConditionResponseV3K = c5615x1.parkLogic.k();
        c5615x1.parkLogic.p(parkConditionResponseV3K);
        return new i(new LocationState(null, false, false, null, null, c5615x1.i(parkConditionResponseV3K), null, null, 223, null), B.CHECK_PARK_CONDITIONS);
    }

    private final OpenState i(ParkConditionResponseV3 response) {
        ParkScheduleV2 parkScheduleV2;
        ParkScheduleV2 next;
        ParkScheduleV2 next2;
        ParkScheduleV2 next3;
        ParkScheduleV2 next4;
        ParkScheduleV2 next5;
        W<ParkScheduleV2> wGn = response.Gn();
        Iterator<ParkScheduleV2> it = wGn.iterator();
        do {
            parkScheduleV2 = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (next.K6() != N.TDL);
        ParkScheduleV2 parkScheduleV3 = next;
        boolean zHn = parkScheduleV3 != null ? parkScheduleV3.Hn() : false;
        Iterator<ParkScheduleV2> it2 = wGn.iterator();
        do {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
        } while (next2.K6() != N.TDS);
        ParkScheduleV2 parkScheduleV4 = next2;
        boolean zHn2 = parkScheduleV4 != null ? parkScheduleV4.Hn() : false;
        Iterator<ParkScheduleV2> it3 = wGn.iterator();
        do {
            if (!it3.hasNext()) {
                next3 = null;
                break;
            }
            next3 = it3.next();
        } while (next3.K6() != N.TDL);
        ParkScheduleV2 parkScheduleV5 = next3;
        boolean zFn = parkScheduleV5 != null ? parkScheduleV5.Fn() : false;
        Iterator<ParkScheduleV2> it4 = wGn.iterator();
        do {
            if (!it4.hasNext()) {
                next4 = null;
                break;
            }
            next4 = it4.next();
        } while (next4.K6() != N.TDS);
        ParkScheduleV2 parkScheduleV6 = next4;
        boolean zFn2 = parkScheduleV6 != null ? parkScheduleV6.Fn() : false;
        Iterator<ParkScheduleV2> it5 = wGn.iterator();
        do {
            if (!it5.hasNext()) {
                next5 = null;
                break;
            }
            next5 = it5.next();
        } while (next5.K6() != N.TDL);
        ParkScheduleV2 parkScheduleV7 = next5;
        boolean zGn = parkScheduleV7 != null ? parkScheduleV7.Gn() : false;
        for (ParkScheduleV2 parkScheduleV8 : wGn) {
            if (parkScheduleV8.K6() == N.TDS) {
                parkScheduleV2 = parkScheduleV8;
                break;
            }
        }
        ParkScheduleV2 parkScheduleV9 = parkScheduleV2;
        return new OpenState(zHn, zHn2, zFn, response.Fn(), zFn2, zGn, parkScheduleV9 != null ? parkScheduleV9.Gn() : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i k(C5615x1 c5615x1) throws IOException {
        c5615x1.locationLogic.c(new LatestLatLng(0.0d, 0.0d, null, 7, null));
        return new i(new LocationState(null, false, false, null, null, null, null, null, 255, null), B.NO_LOCATION);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i m(C5615x1 c5615x1) {
        Date date = new Date();
        LatestLatLng latestLatLngB = c5615x1.locationLogic.b();
        if (!C5737p.l(latestLatLngB.Fn(), date)) {
            return new i(new LocationState(null, false, false, null, null, null, null, null, 255, null), B.NO_LOCATION);
        }
        LatLng latLngGn = latestLatLngB.Gn();
        return new i(new LocationState(latLngGn, false, false, E0.k(latLngGn), E0.l(latLngGn), null, null, null, 230, null), B.UPDATE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i o(LatLng latLng, C5615x1 c5615x1) throws IOException {
        c5615x1.locationLogic.c(new LatestLatLng(latLng.f29389a, latLng.f29390b, new Date()));
        return new i(new LocationState(latLng, false, E0.o(latLng, M.TDL_IN_PARK_MEASURE, M.TDS_IN_PARK_MEASURE), E0.k(latLng), E0.l(latLng), null, null, null, 226, null), B.UPDATE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i q(CameraPosition cameraPosition) {
        return new i(new LocationState(null, false, false, null, null, null, cameraPosition, null, 191, null), B.UPDATE_MAP_CAMERA_POSITION);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i s(C5615x1 c5615x1) throws IOException {
        ParkConditionResponseV3 parkConditionResponseV3H = c5615x1.parkLogic.h();
        return parkConditionResponseV3H != null ? new i(new LocationState(null, false, false, null, null, c5615x1.i(parkConditionResponseV3H), null, null, 223, null), B.CHECK_PARK_CONDITIONS) : new i(new LocationState(null, false, false, null, null, null, null, null, 255, null), B.IGNORE);
    }

    public final a<i<LocationState>> g() {
        return new a() { // from class: w8.t1
            @Override // Ka.a
            public final Object invoke() {
                return C5615x1.h(this.f59624a);
            }
        };
    }

    public final a<i<LocationState>> j() {
        return new a() { // from class: w8.v1
            @Override // Ka.a
            public final Object invoke() {
                return C5615x1.k(this.f59657a);
            }
        };
    }

    public final a<i<LocationState>> l() {
        return new a() { // from class: w8.u1
            @Override // Ka.a
            public final Object invoke() {
                return C5615x1.m(this.f59641a);
            }
        };
    }

    public final a<i<LocationState>> n(final LatLng currentLatLng) {
        C4448t.f(currentLatLng, "currentLatLng");
        return new a() { // from class: w8.s1
            @Override // Ka.a
            public final Object invoke() {
                return C5615x1.o(currentLatLng, this);
            }
        };
    }

    public final a<i<LocationState>> p(final CameraPosition cameraPosition) {
        C4448t.f(cameraPosition, "cameraPosition");
        return new a() { // from class: w8.r1
            @Override // Ka.a
            public final Object invoke() {
                return C5615x1.q(cameraPosition);
            }
        };
    }

    public final a<i<LocationState>> r() {
        return new a() { // from class: w8.w1
            @Override // Ka.a
            public final Object invoke() {
                return C5615x1.s(this.f59667a);
            }
        };
    }
}

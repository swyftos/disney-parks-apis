package p070x8;

import A8.B;
import D8.LocationState;
import O7.M;
import O7.N;
import U7.C1940p;
import U7.D0;
import Y7.b;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import g8.a;
import g8.f;
import io.realm.W;
import java.io.IOException;
import java.util.Date;
import java.util.Iterator;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.ParkConditionResponseV3;
import jp.tokyodisneyresort.portalapp.domain.data.ParkScheduleV2;
import jp.tokyodisneyresort.portalapp.domain.realm.LatestLatLng;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p066w8.h;

/* JADX INFO: renamed from: x8.s1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LocationActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000f¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000f¢\u0006\u0004\b\u0016\u0010\u0015J\u0019\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000f¢\u0006\u0004\b\u0017\u0010\u0015J\u0019\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000f¢\u0006\u0004\b\u0018\u0010\u0015J!\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000f2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lx8/s1;", "", "Lg8/f;", "parkLogic", "LY7/b;", "locationLogic", "<init>", "(Lg8/f;LY7/b;)V", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ParkConditionResponseV3;", "response", "Lg8/a;", "i", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ParkConditionResponseV3;)Lg8/a;", "Lcom/google/android/gms/maps/model/LatLng;", "currentLatLng", "Lkotlin/Function0;", "Lw8/h;", "LD8/u;", "n", "(Lcom/google/android/gms/maps/model/LatLng;)LKa/a;", "l", "()LKa/a;", "j", "g", "r", "Lcom/google/android/gms/maps/model/CameraPosition;", "cameraPosition", "p", "(Lcom/google/android/gms/maps/model/CameraPosition;)LKa/a;", "a", "Lg8/f;", "b", "LY7/b;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1830s1 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final f parkLogic;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final b locationLogic;

    public C1830s1(f parkLogic, b locationLogic) {
        C1346t.f(parkLogic, "parkLogic");
        C1346t.f(locationLogic, "locationLogic");
        this.parkLogic = parkLogic;
        this.locationLogic = locationLogic;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h h(C1830s1 c1830s1) {
        ParkConditionResponseV3 parkConditionResponseV3J = c1830s1.parkLogic.j();
        c1830s1.parkLogic.o(parkConditionResponseV3J);
        return new h(new LocationState(null, false, false, null, null, c1830s1.i(parkConditionResponseV3J), null, null, 223, null), B.CHECK_PARK_CONDITIONS);
    }

    private final a i(ParkConditionResponseV3 response) {
        Object obj;
        Object next;
        Object next2;
        Object next3;
        Object next4;
        Object next5;
        W wAn = response.an();
        Iterator it = wAn.iterator();
        do {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((ParkScheduleV2) next).K6() != N.b);
        ParkScheduleV2 parkScheduleV2 = (ParkScheduleV2) next;
        boolean zBn = parkScheduleV2 != null ? parkScheduleV2.bn() : false;
        Iterator it2 = wAn.iterator();
        do {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
        } while (((ParkScheduleV2) next2).K6() != N.c);
        ParkScheduleV2 parkScheduleV3 = (ParkScheduleV2) next2;
        boolean zBn2 = parkScheduleV3 != null ? parkScheduleV3.bn() : false;
        Iterator it3 = wAn.iterator();
        do {
            if (!it3.hasNext()) {
                next3 = null;
                break;
            }
            next3 = it3.next();
        } while (((ParkScheduleV2) next3).K6() != N.b);
        ParkScheduleV2 parkScheduleV4 = (ParkScheduleV2) next3;
        boolean zZm = parkScheduleV4 != null ? parkScheduleV4.Zm() : false;
        Iterator it4 = wAn.iterator();
        do {
            if (!it4.hasNext()) {
                next4 = null;
                break;
            }
            next4 = it4.next();
        } while (((ParkScheduleV2) next4).K6() != N.c);
        ParkScheduleV2 parkScheduleV5 = (ParkScheduleV2) next4;
        boolean zZm2 = parkScheduleV5 != null ? parkScheduleV5.Zm() : false;
        Iterator it5 = wAn.iterator();
        do {
            if (!it5.hasNext()) {
                next5 = null;
                break;
            }
            next5 = it5.next();
        } while (((ParkScheduleV2) next5).K6() != N.b);
        ParkScheduleV2 parkScheduleV6 = (ParkScheduleV2) next5;
        boolean zAn = parkScheduleV6 != null ? parkScheduleV6.an() : false;
        for (Object obj2 : wAn) {
            if (((ParkScheduleV2) obj2).K6() == N.c) {
                obj = obj2;
                break;
            }
        }
        ParkScheduleV2 parkScheduleV7 = (ParkScheduleV2) obj;
        return new a(zBn, zBn2, zZm, response.Zm(), zZm2, zAn, parkScheduleV7 != null ? parkScheduleV7.an() : false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h k(C1830s1 c1830s1) {
        c1830s1.locationLogic.c(new LatestLatLng(0.0d, 0.0d, (Date) null, 7, (C1338k) null));
        return new h(new LocationState(null, false, false, null, null, null, null, null, 255, null), B.NO_LOCATION);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h m(C1830s1 c1830s1) {
        Date date = new Date();
        LatestLatLng latestLatLngB = c1830s1.locationLogic.b();
        if (!C1940p.l(latestLatLngB.Zm(), date)) {
            return new h(new LocationState(null, false, false, null, null, null, null, null, 255, null), B.NO_LOCATION);
        }
        LatLng latLngAn = latestLatLngB.an();
        return new h(new LocationState(latLngAn, false, false, D0.k(latLngAn), D0.l(latLngAn), null, null, null, 230, null), B.UPDATE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h o(LatLng latLng, C1830s1 c1830s1) throws IOException {
        c1830s1.locationLogic.c(new LatestLatLng(latLng.a, latLng.b, new Date()));
        return new h(new LocationState(latLng, false, D0.o(latLng, M.g, M.h), D0.k(latLng), D0.l(latLng), null, null, null, 226, null), B.UPDATE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h q(CameraPosition cameraPosition) {
        return new h(new LocationState(null, false, false, null, null, null, cameraPosition, null, 191, null), B.UPDATE_MAP_CAMERA_POSITION);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h s(C1830s1 c1830s1) {
        ParkConditionResponseV3 parkConditionResponseV3G = c1830s1.parkLogic.g();
        return parkConditionResponseV3G != null ? new h(new LocationState(null, false, false, null, null, c1830s1.i(parkConditionResponseV3G), null, null, 223, null), B.CHECK_PARK_CONDITIONS) : new h(new LocationState(null, false, false, null, null, null, null, null, 255, null), B.IGNORE);
    }

    public final Ka.a<h<LocationState>> g() {
        return new Ka.a() { // from class: x8.o1
            @Override // Ka.a
            public final Object invoke() {
                return C1830s1.h(this.a);
            }
        };
    }

    public final Ka.a<h<LocationState>> j() {
        return new Ka.a() { // from class: x8.q1
            @Override // Ka.a
            public final Object invoke() {
                return C1830s1.k(this.a);
            }
        };
    }

    public final Ka.a<h<LocationState>> l() {
        return new Ka.a() { // from class: x8.p1
            @Override // Ka.a
            public final Object invoke() {
                return C1830s1.m(this.a);
            }
        };
    }

    public final Ka.a<h<LocationState>> n(final LatLng currentLatLng) {
        C1346t.f(currentLatLng, "currentLatLng");
        return new Ka.a() { // from class: x8.n1
            @Override // Ka.a
            public final Object invoke() {
                return C1830s1.o(currentLatLng, this);
            }
        };
    }

    public final Ka.a<h<LocationState>> p(final CameraPosition cameraPosition) {
        C1346t.f(cameraPosition, "cameraPosition");
        return new Ka.a() { // from class: x8.m1
            @Override // Ka.a
            public final Object invoke() {
                return C1830s1.q(cameraPosition);
            }
        };
    }

    public final Ka.a<h<LocationState>> r() {
        return new Ka.a() { // from class: x8.r1
            @Override // Ka.a
            public final Object invoke() {
                return C1830s1.s(this.a);
            }
        };
    }
}

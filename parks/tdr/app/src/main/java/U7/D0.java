package U7;

import O7.M;
import O7.N;
import android.annotation.SuppressLint;
import android.content.Context;
import com.google.android.gms.maps.a;
import com.google.android.gms.maps.b;
import com.google.android.gms.maps.c;
import com.google.android.gms.maps.d;
import com.google.android.gms.maps.f;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.ParkAreaCoordinateV2;
import jp.tokyodisneyresort.portalapp.ui.common.map.TdrClusterItem;
import jp.tokyodisneyresort.portalapp.utils.z0;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;

/* JADX INFO: compiled from: MapExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0007\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0003\u001a#\u0010\t\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u001b\u0010\u000e\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b¢\u0006\u0004\b\u000e\u0010\u000f\u001a)\u0010\u0015\u001a\u00020\u0001*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016\u001a+\u0010\u0019\u001a\u00020\u0001*\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00122\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a!\u0010\u001c\u001a\u00020\u0012*\u00020\u00102\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0019\u0010\u001e\u001a\u00020\u0007*\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0019\u0010 \u001a\u00020\u0007*\u00020\u00102\u0006\u0010\u001b\u001a\u00020\r¢\u0006\u0004\b \u0010!\u001a%\u0010%\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020#0\"2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u000b¢\u0006\u0004\b%\u0010&\u001a\u0017\u0010)\u001a\u0004\u0018\u00010(2\u0006\u0010'\u001a\u00020\u0005¢\u0006\u0004\b)\u0010*\u001a\u001b\u0010,\u001a\b\u0012\u0004\u0012\u00020+0\u000b2\u0006\u0010'\u001a\u00020\u0005¢\u0006\u0004\b,\u0010-\u001a)\u00100\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\u00052\u0012\u0010/\u001a\n\u0012\u0006\b\u0001\u0012\u00020+0.\"\u00020+¢\u0006\u0004\b0\u00101\u001a\u001d\u00103\u001a\b\u0012\u0004\u0012\u00020\r0\u000b2\u0006\u00102\u001a\u00020+H\u0002¢\u0006\u0004\b3\u00104¨\u00065"}, d2 = {"Lcom/google/android/gms/maps/d;", "Lza/G;", "i", "(Lcom/google/android/gms/maps/d;)V", "g", "Lcom/google/android/gms/maps/model/LatLng;", "latLng", "", "shouldAnimate", "d", "(Lcom/google/android/gms/maps/d;Lcom/google/android/gms/maps/model/LatLng;Z)V", "", "latLngs", "Lcom/google/android/gms/maps/model/LatLngBounds;", "f", "(Ljava/util/List;)Lcom/google/android/gms/maps/model/LatLngBounds;", "Lcom/google/android/gms/maps/c;", "target", "", "bearing", "zoomLevel", "r", "(Lcom/google/android/gms/maps/c;Lcom/google/android/gms/maps/model/LatLng;FF)V", "xPixel", "yPixel", "s", "(Lcom/google/android/gms/maps/c;FFZ)V", "bounds", "m", "(Lcom/google/android/gms/maps/c;Lcom/google/android/gms/maps/model/LatLngBounds;F)F", "p", "(Lcom/google/android/gms/maps/c;Lcom/google/android/gms/maps/model/LatLng;)Z", "q", "(Lcom/google/android/gms/maps/c;Lcom/google/android/gms/maps/model/LatLngBounds;)Z", "Lw6/c;", "Ljp/tokyodisneyresort/portalapp/ui/common/map/m;", "clusterItems", "u", "(Lw6/c;Ljava/util/List;)V", "currentLatLng", "LO7/N;", "k", "(Lcom/google/android/gms/maps/model/LatLng;)LO7/N;", "LO7/M;", "l", "(Lcom/google/android/gms/maps/model/LatLng;)Ljava/util/List;", "", "parkAreaCoordinateType", "o", "(Lcom/google/android/gms/maps/model/LatLng;[LO7/M;)Z", "areaType", "n", "(LO7/M;)Ljava/util/List;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class D0 {
    public static final void d(d dVar, LatLng latLng, final boolean z) {
        C1346t.f(dVar, "<this>");
        C1346t.f(latLng, "latLng");
        final a aVarB = b.b(latLng);
        C1346t.e(aVarB, "newLatLng(...)");
        dVar.e(new f() { // from class: ya.A0
            public final void d(c cVar) {
                D0.e(z, aVarB, cVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(boolean z, a aVar, c it) {
        C1346t.f(it, "it");
        it.m(0);
        if (z) {
            it.c(aVar);
        } else {
            it.h(aVar);
        }
    }

    public static final LatLngBounds f(List<LatLng> latLngs) {
        C1346t.f(latLngs, "latLngs");
        ArrayList arrayList = new ArrayList(C1321q.v(latLngs, 10));
        Iterator<T> it = latLngs.iterator();
        while (it.hasNext()) {
            arrayList.add(Double.valueOf(((LatLng) it.next()).a));
        }
        Double dE0 = C1321q.E0(arrayList);
        double dDoubleValue = dE0 != null ? dE0.doubleValue() : -90.0d;
        ArrayList arrayList2 = new ArrayList(C1321q.v(latLngs, 10));
        Iterator<T> it2 = latLngs.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Double.valueOf(((LatLng) it2.next()).b));
        }
        Double dE1 = C1321q.E0(arrayList2);
        double dDoubleValue2 = dE1 != null ? dE1.doubleValue() : -180.0d;
        ArrayList arrayList3 = new ArrayList(C1321q.v(latLngs, 10));
        Iterator<T> it3 = latLngs.iterator();
        while (it3.hasNext()) {
            arrayList3.add(Double.valueOf(((LatLng) it3.next()).a));
        }
        Double dC0 = C1321q.C0(arrayList3);
        double dDoubleValue3 = dC0 != null ? dC0.doubleValue() : 90.0d;
        ArrayList arrayList4 = new ArrayList(C1321q.v(latLngs, 10));
        Iterator<T> it4 = latLngs.iterator();
        while (it4.hasNext()) {
            arrayList4.add(Double.valueOf(((LatLng) it4.next()).b));
        }
        Double dC1 = C1321q.C0(arrayList4);
        return new LatLngBounds(new LatLng(dDoubleValue, dDoubleValue2), new LatLng(dDoubleValue3, dC1 != null ? dC1.doubleValue() : 180.0d));
    }

    @SuppressLint({"MissingPermission"})
    public static final void g(d dVar) {
        C1346t.f(dVar, "<this>");
        dVar.e(new f() { // from class: ya.C0
            public final void d(c cVar) {
                D0.h(cVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(c it) {
        C1346t.f(it, "it");
        it.m(0);
        it.p(false);
    }

    @SuppressLint({"MissingPermission"})
    public static final void i(d dVar) {
        C1346t.f(dVar, "<this>");
        Context context = dVar.getContext();
        C1346t.e(context, "getContext(...)");
        if (C1936n.l(context, "android.permission.ACCESS_FINE_LOCATION")) {
            dVar.e(new f() { // from class: ya.B0
                public final void d(c cVar) {
                    D0.j(cVar);
                }
            });
        } else {
            g(dVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(c it) {
        C1346t.f(it, "it");
        it.m(0);
        it.p(true);
    }

    public static final N k(LatLng currentLatLng) throws IOException {
        C1346t.f(currentLatLng, "currentLatLng");
        List<LatLngBounds> listN = n(M.c);
        List<LatLngBounds> listN2 = n(M.d);
        List<LatLngBounds> listN3 = n(M.b);
        Iterator<T> it = listN.iterator();
        while (it.hasNext()) {
            if (((LatLngBounds) it.next()).X(currentLatLng)) {
                return N.b;
            }
        }
        Iterator<T> it2 = listN2.iterator();
        while (it2.hasNext()) {
            if (((LatLngBounds) it2.next()).X(currentLatLng)) {
                return N.c;
            }
        }
        Iterator<T> it3 = listN3.iterator();
        while (it3.hasNext()) {
            if (((LatLngBounds) it3.next()).X(currentLatLng)) {
                return N.d;
            }
        }
        return null;
    }

    public static final List<M> l(LatLng currentLatLng) {
        C1346t.f(currentLatLng, "currentLatLng");
        ArrayList arrayList = new ArrayList();
        for (M m : M.values()) {
            if (o(currentLatLng, m)) {
                arrayList.add(m);
            }
        }
        return arrayList;
    }

    public static final float m(c cVar, LatLngBounds bounds, float f) {
        C1346t.f(cVar, "<this>");
        C1346t.f(bounds, "bounds");
        float f2 = 20.0f;
        do {
            CameraPosition.a aVarE = new CameraPosition.a().c(bounds.Y()).a(f).e(f2);
            C1346t.e(aVarE, "zoom(...)");
            a aVarA = b.a(aVarE.b());
            C1346t.e(aVarA, "newCameraPosition(...)");
            cVar.h(aVarA);
            f2 -= 0.5f;
            if (q(cVar, bounds)) {
                break;
            }
        } while (f2 > 15.0f);
        float f3 = f2 - 0.7f;
        if (f3 >= 15.0f) {
            return f3;
        }
        return 15.0f;
    }

    private static final List<LatLngBounds> n(M m) throws IOException {
        C1321q.k();
        io.realm.M mC = z0.a.c();
        try {
            List listW0 = mC.W0(mC.x1(ParkAreaCoordinateV2.class).t("parkAreaCoordinateTypeValue", m.b()).w());
            G g = G.a;
            Ia.b.a(mC, null);
            ArrayList arrayList = new ArrayList();
            Iterator it = listW0.iterator();
            while (it.hasNext()) {
                LatLngBounds latLngBoundsB = N.b((ParkAreaCoordinateV2) it.next());
                if (latLngBoundsB != null) {
                    arrayList.add(latLngBoundsB);
                }
            }
            return arrayList;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Ia.b.a(mC, th);
                throw th2;
            }
        }
    }

    public static final boolean o(LatLng currentLatLng, M... parkAreaCoordinateType) {
        C1346t.f(currentLatLng, "currentLatLng");
        C1346t.f(parkAreaCoordinateType, "parkAreaCoordinateType");
        ArrayList arrayList = new ArrayList();
        for (M m : parkAreaCoordinateType) {
            C1321q.B(arrayList, n(m));
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (((LatLngBounds) it.next()).X(currentLatLng)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean p(c cVar, LatLng latLng) {
        C1346t.f(cVar, "<this>");
        C1346t.f(latLng, "latLng");
        return cVar.f().b().e.X(latLng);
    }

    public static final boolean q(c cVar, LatLngBounds bounds) {
        C1346t.f(cVar, "<this>");
        C1346t.f(bounds, "bounds");
        return cVar.f().b().e.X(bounds.a) && cVar.f().b().e.X(bounds.b);
    }

    public static final void r(c cVar, LatLng target, float f, float f2) {
        C1346t.f(cVar, "<this>");
        C1346t.f(target, "target");
        CameraPosition.a aVarE = new CameraPosition.a().c(target).a(f).e(f2);
        C1346t.e(aVarE, "zoom(...)");
        a aVarA = b.a(aVarE.b());
        C1346t.e(aVarA, "newCameraPosition(...)");
        cVar.h(aVarA);
    }

    public static final void s(c cVar, float f, float f2, boolean z) {
        C1346t.f(cVar, "<this>");
        a aVarD = b.d(f, f2);
        C1346t.e(aVarD, "scrollBy(...)");
        if (z) {
            cVar.c(aVarD);
        } else {
            cVar.h(aVarD);
        }
    }

    public static /* synthetic */ void t(c cVar, float f, float f2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        s(cVar, f, f2, z);
    }

    public static final void u(w6.c<TdrClusterItem> cVar, List<TdrClusterItem> clusterItems) {
        C1346t.f(cVar, "<this>");
        C1346t.f(clusterItems, "clusterItems");
        cVar.e();
        cVar.d(clusterItems);
        cVar.g();
    }
}

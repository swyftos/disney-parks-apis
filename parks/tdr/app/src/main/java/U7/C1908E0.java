package U7;

import P7.a;
import P7.c;
import P7.e;
import T7.h;
import com.google.android.gms.maps.model.LatLng;
import io.realm.W;
import jp.tokyodisneyresort.portalapp.domain.data.Entertainment;
import jp.tokyodisneyresort.portalapp.domain.data.ViewingLocation;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: ya.E0, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: compiled from: MapItemExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\"\u0015\u0010\u0004\u001a\u00020\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003\"\u0015\u0010\b\u001a\u00020\u0005*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\"\u0015\u0010\n\u001a\u00020\u0005*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007\"\u0017\u0010\u000e\u001a\u0004\u0018\u00010\u000b*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\f\u0010\r\"\u0017\u0010\u0012\u001a\u0004\u0018\u00010\u000f*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011\"\u0017\u0010\u0016\u001a\u0004\u0018\u00010\u0013*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"LP7/c;", "Lcom/google/android/gms/maps/model/LatLng;", "f", "(LP7/c;)Lcom/google/android/gms/maps/model/LatLng;", "latLng", "", "c", "(LP7/c;)Z", "canShowOnMainMap", "b", "canShowOnDetailMap", "", "a", "(LP7/c;)Ljava/lang/Integer;", "areaWeightForMap", "LT7/h;", "d", "(LP7/c;)LT7/h;", "facilityTypeForMap", "", "e", "(LP7/c;)Ljava/lang/Long;", "facilityWeightForMap", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1908E0 {
    public static final Integer a(c cVar) {
        C1346t.f(cVar, "<this>");
        if (cVar instanceof a) {
            return C1952v.b((a) cVar);
        }
        if (cVar instanceof e) {
            return C1911O0.g((e) cVar);
        }
        return null;
    }

    public static final boolean b(c cVar) {
        C1346t.f(cVar, "<this>");
        if (cVar instanceof Entertainment) {
            Entertainment entertainment = (Entertainment) cVar;
            if (!entertainment.rn().isEmpty()) {
                W<ViewingLocation> wRn = entertainment.rn();
                if (wRn == null || !wRn.isEmpty()) {
                    for (ViewingLocation viewingLocation : wRn) {
                        C1346t.c(viewingLocation);
                        if (C1346t.a(C1944r.n(viewingLocation), new LatLng(0.0d, 0.0d))) {
                        }
                    }
                }
                return true;
            }
        }
        return cVar.m5() && !C1346t.a(f(cVar), new LatLng(0.0d, 0.0d));
    }

    public static final boolean c(c cVar) {
        C1346t.f(cVar, "<this>");
        return cVar.m5() && !C1346t.a(f(cVar), new LatLng(0.0d, 0.0d));
    }

    public static final h d(c cVar) {
        C1346t.f(cVar, "<this>");
        if (cVar instanceof a) {
            return C1952v.e((a) cVar);
        }
        if (cVar instanceof e) {
            return C1911O0.t((e) cVar);
        }
        return null;
    }

    public static final Long e(c cVar) {
        C1346t.f(cVar, "<this>");
        if (cVar instanceof a) {
            return Long.valueOf(((a) cVar).N9());
        }
        if (cVar instanceof e) {
            return C1911O0.u((e) cVar);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001f  */
    public static final LatLng f(c cVar) {
        Double dValueOf;
        C1346t.f(cVar, "<this>");
        String latitude = cVar.getLatitude();
        Double dValueOf2 = null;
        if (latitude == null) {
            dValueOf = null;
        } else {
            if (latitude.length() <= 0) {
                latitude = null;
            }
            if (latitude != null) {
                dValueOf = Double.valueOf(Double.parseDouble(latitude));
            } else {
                dValueOf = null;
            }
        }
        String longitude = cVar.getLongitude();
        if (longitude != null) {
            if (longitude.length() <= 0) {
                longitude = null;
            }
            if (longitude != null) {
                dValueOf2 = Double.valueOf(Double.parseDouble(longitude));
            }
        }
        return (dValueOf == null || dValueOf2 == null) ? new LatLng(0.0d, 0.0d) : new LatLng(dValueOf.doubleValue(), dValueOf2.doubleValue());
    }
}

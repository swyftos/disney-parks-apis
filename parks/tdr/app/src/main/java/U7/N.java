package U7;

import Ua.s;
import android.content.Context;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.ParkAreaCoordinateV2;
import jp.tokyodisneyresort.portalapp.domain.data.ParkOperationCalendar;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.NoWhenBranchMatchedException;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: ya.F0, reason: from Kotlin metadata */
/* JADX INFO: compiled from: ParkExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\u0007\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u0019\u0010\t\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\t\u0010\b\"\u0015\u0010\r\u001a\u00020\n*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f\"\u0015\u0010\u000f\u001a\u00020\n*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\f\"\u0015\u0010\u0011\u001a\u00020\n*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\f\"\u0015\u0010\u0013\u001a\u00020\n*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\f\"\u0015\u0010\u0018\u001a\u00020\u0015*\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017\"\u0015\u0010\u001a\u001a\u00020\u0015*\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0017\"\u0017\u0010\u001e\u001a\u0004\u0018\u00010\u001b*\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d\"\u0017\u0010!\u001a\u00020\u0015*\u0004\u0018\u00010\u00008F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"LO7/N;", "Landroid/content/Context;", "context", "", "k", "(LO7/N;Landroid/content/Context;)Ljava/lang/String;", "Ljp/tokyodisneyresort/portalapp/domain/data/ParkOperationCalendar;", "g", "(Ljp/tokyodisneyresort/portalapp/domain/data/ParkOperationCalendar;Landroid/content/Context;)Ljava/lang/String;", "j", "", "d", "(LO7/N;)I", "color", "a", "bigBalloon", "h", "smallBalloon", "c", "clusterBalloon", "Ljp/tokyodisneyresort/portalapp/domain/data/ParkAreaCoordinateV2;", "Lcom/google/android/gms/maps/model/LatLng;", "i", "(Ljp/tokyodisneyresort/portalapp/domain/data/ParkAreaCoordinateV2;)Lcom/google/android/gms/maps/model/LatLng;", "southWest", "f", "northEast", "Lcom/google/android/gms/maps/model/LatLngBounds;", "b", "(Ljp/tokyodisneyresort/portalapp/domain/data/ParkAreaCoordinateV2;)Lcom/google/android/gms/maps/model/LatLngBounds;", "bounds", "e", "(LO7/N;)Lcom/google/android/gms/maps/model/LatLng;", "defaultLocation", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class N {

    /* JADX INFO: renamed from: ya.F0$a */
    /* JADX INFO: compiled from: ParkExt.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[O7.N.values().length];
            try {
                iArr[O7.N.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[O7.N.c.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[O7.N.d.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public static final int a(O7.N n) {
        C1346t.f(n, "<this>");
        int i = a.a[n.ordinal()];
        if (i == 1) {
            return R.drawable.mappin_big_select_tdl;
        }
        if (i == 2) {
            return R.drawable.mappin_big_select_tds;
        }
        if (i == 3) {
            return R.drawable.mappin_big_select_outofpark;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final LatLngBounds b(ParkAreaCoordinateV2 parkAreaCoordinateV2) {
        C1346t.f(parkAreaCoordinateV2, "<this>");
        if (i(parkAreaCoordinateV2).a > f(parkAreaCoordinateV2).a || i(parkAreaCoordinateV2).b > f(parkAreaCoordinateV2).b) {
            return null;
        }
        return new LatLngBounds(i(parkAreaCoordinateV2), f(parkAreaCoordinateV2));
    }

    public static final int c(O7.N n) {
        C1346t.f(n, "<this>");
        int i = a.a[n.ordinal()];
        if (i == 1) {
            return R.drawable.mappin_clustered_land;
        }
        if (i == 2) {
            return R.drawable.mappin_clustered_sea;
        }
        if (i == 3) {
            return R.drawable.mappin_clustered_outofpark;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final int d(O7.N n) {
        C1346t.f(n, "<this>");
        int i = a.a[n.ordinal()];
        if (i == 1) {
            return R.color.tdl;
        }
        if (i == 2) {
            return R.color.tds;
        }
        if (i == 3) {
            return R.color.tdr;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final LatLng e(O7.N n) {
        int i = n == null ? -1 : a.a[n.ordinal()];
        if (i == 1) {
            return new LatLng(35.632081d, 139.880845d);
        }
        if (i != 2) {
            return i != 3 ? new LatLng(0.0d, 0.0d) : new LatLng(35.636846d, 139.878216d);
        }
        return new LatLng(35.625754d, 139.884203d);
    }

    public static final LatLng f(ParkAreaCoordinateV2 parkAreaCoordinateV2) {
        C1346t.f(parkAreaCoordinateV2, "<this>");
        String strZm = parkAreaCoordinateV2.Zm();
        if (strZm.length() <= 0) {
            strZm = null;
        }
        Double dValueOf = strZm != null ? Double.valueOf(Double.parseDouble(strZm)) : null;
        String strAn = parkAreaCoordinateV2.an();
        if (strAn.length() <= 0) {
            strAn = null;
        }
        Double dValueOf2 = strAn != null ? Double.valueOf(Double.parseDouble(strAn)) : null;
        return (dValueOf == null || dValueOf2 == null) ? new LatLng(0.0d, 0.0d) : new LatLng(dValueOf.doubleValue(), dValueOf2.doubleValue());
    }

    public static final String g(ParkOperationCalendar parkOperationCalendar, Context context) {
        C1346t.f(parkOperationCalendar, "<this>");
        C1346t.f(context, "context");
        if (s.i0(parkOperationCalendar.cn()) || s.i0(parkOperationCalendar.Zm())) {
            return "";
        }
        String string = context.getString(R.string.label_park_info_operating_time, parkOperationCalendar.cn(), parkOperationCalendar.Zm());
        C1346t.c(string);
        return string;
    }

    public static final int h(O7.N n) {
        C1346t.f(n, "<this>");
        int i = a.a[n.ordinal()];
        if (i == 1) {
            return R.drawable.mappin_small_selected_tdl_wi;
        }
        if (i == 2) {
            return R.drawable.mappin_small_selected_tds_wi;
        }
        if (i == 3) {
            return R.drawable.mappin_small_selected_tdr_wi;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final LatLng i(ParkAreaCoordinateV2 parkAreaCoordinateV2) {
        C1346t.f(parkAreaCoordinateV2, "<this>");
        String strCn = parkAreaCoordinateV2.cn();
        if (strCn.length() <= 0) {
            strCn = null;
        }
        Double dValueOf = strCn != null ? Double.valueOf(Double.parseDouble(strCn)) : null;
        String strDn = parkAreaCoordinateV2.dn();
        if (strDn.length() <= 0) {
            strDn = null;
        }
        Double dValueOf2 = strDn != null ? Double.valueOf(Double.parseDouble(strDn)) : null;
        return (dValueOf == null || dValueOf2 == null) ? new LatLng(0.0d, 0.0d) : new LatLng(dValueOf.doubleValue(), dValueOf2.doubleValue());
    }

    public static final String j(ParkOperationCalendar parkOperationCalendar, Context context) {
        String strEn;
        C1346t.f(parkOperationCalendar, "<this>");
        C1346t.f(context, "context");
        String strFn = parkOperationCalendar.fn();
        if (strFn == null || s.i0(strFn) || (strEn = parkOperationCalendar.en()) == null || s.i0(strEn)) {
            return "";
        }
        String string = context.getString(R.string.label_park_info_operating_time, parkOperationCalendar.fn(), parkOperationCalendar.en());
        C1346t.c(string);
        return string;
    }

    public static final String k(O7.N n, Context context) {
        C1346t.f(n, "<this>");
        C1346t.f(context, "context");
        int i = a.a[n.ordinal()];
        if (i == 1) {
            String string = context.getString(R.string.label_park_tokyo_disney_land);
            C1346t.e(string, "getString(...)");
            return string;
        }
        if (i == 2) {
            String string2 = context.getString(R.string.label_park_tokyo_disney_sea);
            C1346t.e(string2, "getString(...)");
            return string2;
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        String string3 = context.getString(R.string.label_park_tokyo_disney_resort);
        C1346t.e(string3, "getString(...)");
        return string3;
    }
}

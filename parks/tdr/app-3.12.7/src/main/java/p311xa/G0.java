package p311xa;

import L7.N;
import Ua.s;
import android.content.Context;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import jp.tokyodisneyresort.portalapp.R$color;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.data.ParkAreaCoordinateV2;
import jp.tokyodisneyresort.portalapp.domain.data.ParkOperationCalendar;
import p144kotlin.Metadata;
import p144kotlin.NoWhenBranchMatchedException;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: ParkExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\u0007\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\b\"\u0015\u0010\f\u001a\u00020\t*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b\"\u0015\u0010\u000e\u001a\u00020\t*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000b\"\u0015\u0010\u0010\u001a\u00020\t*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000b\"\u0015\u0010\u0012\u001a\u00020\t*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000b\"\u0015\u0010\u0017\u001a\u00020\u0014*\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016\"\u0015\u0010\u0019\u001a\u00020\u0014*\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0016\"\u0017\u0010\u001d\u001a\u0004\u0018\u00010\u001a*\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c\"\u0017\u0010 \u001a\u00020\u0014*\u0004\u0018\u00010\u00008F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"LL7/N;", "Landroid/content/Context;", "context", "", "j", "(LL7/N;Landroid/content/Context;)Ljava/lang/String;", "Ljp/tokyodisneyresort/portalapp/domain/data/ParkOperationCalendar;", "g", "(Ljp/tokyodisneyresort/portalapp/domain/data/ParkOperationCalendar;Landroid/content/Context;)Ljava/lang/String;", "", "d", "(LL7/N;)I", "color", "a", "bigBalloon", "h", "smallBalloon", "c", "clusterBalloon", "Ljp/tokyodisneyresort/portalapp/domain/data/ParkAreaCoordinateV2;", "Lcom/google/android/gms/maps/model/LatLng;", "i", "(Ljp/tokyodisneyresort/portalapp/domain/data/ParkAreaCoordinateV2;)Lcom/google/android/gms/maps/model/LatLng;", "southWest", "f", "northEast", "Lcom/google/android/gms/maps/model/LatLngBounds;", "b", "(Ljp/tokyodisneyresort/portalapp/domain/data/ParkAreaCoordinateV2;)Lcom/google/android/gms/maps/model/LatLngBounds;", "bounds", "e", "(LL7/N;)Lcom/google/android/gms/maps/model/LatLng;", "defaultLocation", "portalapp_v3.12.7_20261207_prdRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class G0 {

    /* JADX INFO: compiled from: ParkExt.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f60550a;

        static {
            int[] iArr = new int[N.values().length];
            try {
                iArr[N.TDL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[N.TDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[N.TDR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f60550a = iArr;
        }
    }

    public static final int a(N n10) {
        C4448t.f(n10, "<this>");
        int i10 = a.f60550a[n10.ordinal()];
        if (i10 == 1) {
            return R$drawable.mappin_big_select_tdl;
        }
        if (i10 == 2) {
            return R$drawable.mappin_big_select_tds;
        }
        if (i10 == 3) {
            return R$drawable.mappin_big_select_outofpark;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final LatLngBounds b(ParkAreaCoordinateV2 parkAreaCoordinateV2) {
        C4448t.f(parkAreaCoordinateV2, "<this>");
        if (i(parkAreaCoordinateV2).f29389a > f(parkAreaCoordinateV2).f29389a || i(parkAreaCoordinateV2).f29390b > f(parkAreaCoordinateV2).f29390b) {
            return null;
        }
        return new LatLngBounds(i(parkAreaCoordinateV2), f(parkAreaCoordinateV2));
    }

    public static final int c(N n10) {
        C4448t.f(n10, "<this>");
        int i10 = a.f60550a[n10.ordinal()];
        if (i10 == 1) {
            return R$drawable.mappin_clustered_land;
        }
        if (i10 == 2) {
            return R$drawable.mappin_clustered_sea;
        }
        if (i10 == 3) {
            return R$drawable.mappin_clustered_outofpark;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final int d(N n10) {
        C4448t.f(n10, "<this>");
        int i10 = a.f60550a[n10.ordinal()];
        if (i10 == 1) {
            return R$color.tdl;
        }
        if (i10 == 2) {
            return R$color.tds;
        }
        if (i10 == 3) {
            return R$color.tdr;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final LatLng e(N n10) {
        int i10 = n10 == null ? -1 : a.f60550a[n10.ordinal()];
        if (i10 == 1) {
            return new LatLng(35.632081d, 139.880845d);
        }
        if (i10 != 2) {
            return i10 != 3 ? new LatLng(0.0d, 0.0d) : new LatLng(35.636846d, 139.878216d);
        }
        return new LatLng(35.625754d, 139.884203d);
    }

    public static final LatLng f(ParkAreaCoordinateV2 parkAreaCoordinateV2) {
        C4448t.f(parkAreaCoordinateV2, "<this>");
        String strFn = parkAreaCoordinateV2.Fn();
        if (strFn.length() <= 0) {
            strFn = null;
        }
        Double dValueOf = strFn != null ? Double.valueOf(Double.parseDouble(strFn)) : null;
        String strGn = parkAreaCoordinateV2.Gn();
        if (strGn.length() <= 0) {
            strGn = null;
        }
        Double dValueOf2 = strGn != null ? Double.valueOf(Double.parseDouble(strGn)) : null;
        return (dValueOf == null || dValueOf2 == null) ? new LatLng(0.0d, 0.0d) : new LatLng(dValueOf.doubleValue(), dValueOf2.doubleValue());
    }

    public static final String g(ParkOperationCalendar parkOperationCalendar, Context context) {
        C4448t.f(parkOperationCalendar, "<this>");
        C4448t.f(context, "context");
        if (s.i0(parkOperationCalendar.In()) || s.i0(parkOperationCalendar.Fn())) {
            return "";
        }
        String string = context.getString(R$string.label_park_info_operating_time, parkOperationCalendar.In(), parkOperationCalendar.Fn());
        C4448t.c(string);
        return string;
    }

    public static final int h(N n10) {
        C4448t.f(n10, "<this>");
        int i10 = a.f60550a[n10.ordinal()];
        if (i10 == 1) {
            return R$drawable.mappin_small_selected_tdl_wi;
        }
        if (i10 == 2) {
            return R$drawable.mappin_small_selected_tds_wi;
        }
        if (i10 == 3) {
            return R$drawable.mappin_small_selected_tdr_wi;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final LatLng i(ParkAreaCoordinateV2 parkAreaCoordinateV2) {
        C4448t.f(parkAreaCoordinateV2, "<this>");
        String strIn = parkAreaCoordinateV2.In();
        if (strIn.length() <= 0) {
            strIn = null;
        }
        Double dValueOf = strIn != null ? Double.valueOf(Double.parseDouble(strIn)) : null;
        String strJn = parkAreaCoordinateV2.Jn();
        if (strJn.length() <= 0) {
            strJn = null;
        }
        Double dValueOf2 = strJn != null ? Double.valueOf(Double.parseDouble(strJn)) : null;
        return (dValueOf == null || dValueOf2 == null) ? new LatLng(0.0d, 0.0d) : new LatLng(dValueOf.doubleValue(), dValueOf2.doubleValue());
    }

    public static final String j(N n10, Context context) {
        C4448t.f(n10, "<this>");
        C4448t.f(context, "context");
        int i10 = a.f60550a[n10.ordinal()];
        if (i10 == 1) {
            String string = context.getString(R$string.label_park_tokyo_disney_land);
            C4448t.e(string, "getString(...)");
            return string;
        }
        if (i10 == 2) {
            String string2 = context.getString(R$string.label_park_tokyo_disney_sea);
            C4448t.e(string2, "getString(...)");
            return string2;
        }
        if (i10 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        String string3 = context.getString(R$string.label_park_tokyo_disney_resort);
        C4448t.e(string3, "getString(...)");
        return string3;
    }
}

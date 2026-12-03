package U7;

import O7.H;
import O7.L;
import O7.N;
import O7.j;
import O7.k0;
import O7.y0;
import Ua.s;
import android.content.Context;
import android.text.SpannableString;
import com.google.android.gms.maps.model.LatLng;
import io.realm.W;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.Entertainment;
import jp.tokyodisneyresort.portalapp.domain.data.EntertainmentConditionV7;
import jp.tokyodisneyresort.portalapp.domain.data.EntertainmentOperatingHour;
import jp.tokyodisneyresort.portalapp.domain.data.EntertainmentOperatingV7;
import jp.tokyodisneyresort.portalapp.domain.data.EntertainmentSchedule;
import jp.tokyodisneyresort.portalapp.domain.data.EntertainmentType;
import jp.tokyodisneyresort.portalapp.domain.data.ViewingLocation;
import jp.tokyodisneyresort.portalapp.utils.M;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p054s9.h;
import p079za.q;

/* JADX INFO: renamed from: ya.r, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EntertainmentExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\u001a\u001b\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a#\u0010\t\u001a\u0004\u0018\u00010\b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n\u001a\u0019\u0010\u000b\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u000b\u0010\u0005\u001a\u001b\u0010\r\u001a\u0004\u0018\u00010\u0003*\u00020\f2\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a\u001b\u0010\u0012\u001a\u00020\u0006*\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0019\u0010\u0014\u001a\u00020\u0003*\u00020\u000f2\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0014\u0010\u0015\u001a1\u0010\u0018\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00170\u0016*\u00020\u000f2\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0003*\u00020\u000f¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001b\u0010\u001e\u001a\u0004\u0018\u00010\u0010*\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001f\u001a!\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!*\u00020\u00002\b\b\u0002\u0010 \u001a\u00020\u0006¢\u0006\u0004\b#\u0010$\u001a\u0019\u0010%\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b%\u0010&\u001a\u0019\u0010'\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b'\u0010&\u001a\u0019\u0010(\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b(\u0010&\u001a\u001b\u0010)\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b)\u0010*\u001a%\u0010,\u001a\u0004\u0018\u00010\u000f*\u00020+2\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b,\u0010-\u001a!\u0010.\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b.\u0010/\"\u0015\u00102\u001a\u00020\u0006*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b0\u00101\"#\u00106\u001a\u0010\u0012\f\u0012\n 3*\u0004\u0018\u00010\u000f0\u000f0!*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b4\u00105\"\u0015\u00108\u001a\u00020\u0006*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b7\u00101\"\u0015\u0010;\u001a\u00020\u0017*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b9\u0010:\"\u0015\u0010@\u001a\u00020=*\u00020<8F¢\u0006\u0006\u001a\u0004\b>\u0010?\"\u0015\u0010B\u001a\u00020\u0006*\u00020\u00008F¢\u0006\u0006\u001a\u0004\bA\u00101\"\u0017\u0010F\u001a\u0004\u0018\u00010C*\u00020\u00008F¢\u0006\u0006\u001a\u0004\bD\u0010E\"\u0015\u0010H\u001a\u00020\u0006*\u00020\u00008F¢\u0006\u0006\u001a\u0004\bG\u00101\"\u0015\u0010J\u001a\u00020\u0006*\u00020\u00008F¢\u0006\u0006\u001a\u0004\bI\u00101\"\u0015\u0010L\u001a\u00020\u0006*\u00020\u00008F¢\u0006\u0006\u001a\u0004\bK\u00101¨\u0006M"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;", "Landroid/content/Context;", "context", "", "w", "(Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;Landroid/content/Context;)Ljava/lang/String;", "", "shouldShowCondition", "Landroid/text/SpannableString;", "i", "(Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;Landroid/content/Context;Z)Landroid/text/SpannableString;", "h", "Ljp/tokyodisneyresort/portalapp/domain/data/EntertainmentOperatingHour;", "d", "(Ljp/tokyodisneyresort/portalapp/domain/data/EntertainmentOperatingHour;Landroid/content/Context;)Ljava/lang/String;", "Ljp/tokyodisneyresort/portalapp/domain/data/EntertainmentOperatingV7;", "Ljava/util/Date;", "targetDate", "z", "(Ljp/tokyodisneyresort/portalapp/domain/data/EntertainmentOperatingV7;Ljava/util/Date;)Z", "e", "(Ljp/tokyodisneyresort/portalapp/domain/data/EntertainmentOperatingV7;Landroid/content/Context;)Ljava/lang/String;", "Lza/q;", "", "f", "(Ljp/tokyodisneyresort/portalapp/domain/data/EntertainmentOperatingV7;Landroid/content/Context;Ljava/util/Date;)Lza/q;", "q", "(Ljp/tokyodisneyresort/portalapp/domain/data/EntertainmentOperatingV7;)Ljava/lang/String;", "Lg8/a;", "openState", "a", "(Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;Lg8/a;)Ljava/util/Date;", "allInclusive", "", "LP7/c;", "x", "(Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;Z)Ljava/util/List;", "D", "(Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;Z)Z", "C", "B", "c", "(Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;Z)Ljava/lang/String;", "Ljp/tokyodisneyresort/portalapp/domain/data/EntertainmentConditionV7;", "o", "(Ljp/tokyodisneyresort/portalapp/domain/data/EntertainmentConditionV7;ZLjava/util/Date;)Ljp/tokyodisneyresort/portalapp/domain/data/EntertainmentOperatingV7;", "s", "(Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;Landroid/content/Context;Z)Ljava/lang/String;", "k", "(Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;)Z", "hasParkInOperatings", "kotlin.jvm.PlatformType", "r", "(Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;)Ljava/util/List;", "parkInOperatings", "l", "hasParkOutOperatings", "t", "(Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;)I", "priority", "Ljp/tokyodisneyresort/portalapp/domain/data/ViewingLocation;", "Lcom/google/android/gms/maps/model/LatLng;", "n", "(Ljp/tokyodisneyresort/portalapp/domain/data/ViewingLocation;)Lcom/google/android/gms/maps/model/LatLng;", "latLng", "b", "canMakeOnlineReservation", "LO7/y0;", "u", "(Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;)LO7/y0;", "reservationSiteId", "j", "hasFacilityStatusMessage", "m", "hasShowRestaurantMessage", "v", "shouldShowOperatingTime", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1944r {

    /* JADX INFO: renamed from: ya.r$a */
    /* JADX INFO: compiled from: EntertainmentExt.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;
        public static final /* synthetic */ int[] d;

        static {
            int[] iArr = new int[L.values().length];
            try {
                iArr[L.c.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[L.d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
            int[] iArr2 = new int[j.values().length];
            try {
                iArr2[j.c.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[j.j.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[j.f.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[j.i.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[j.q.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            b = iArr2;
            int[] iArr3 = new int[N.values().length];
            try {
                iArr3[N.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[N.c.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            c = iArr3;
            int[] iArr4 = new int[H.values().length];
            try {
                iArr4[H.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr4[H.d.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr4[H.c.ordinal()] = 3;
            } catch (NoSuchFieldError unused12) {
            }
            d = iArr4;
        }
    }

    /* JADX INFO: renamed from: ya.r$b */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return Ba.a.d(((EntertainmentOperatingHour) t).bn(), ((EntertainmentOperatingHour) t2).bn());
        }
    }

    /* JADX INFO: renamed from: ya.r$c */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return Ba.a.d(((EntertainmentOperatingHour) t).bn(), ((EntertainmentOperatingHour) t2).bn());
        }
    }

    /* JADX INFO: renamed from: ya.r$d */
    /* JADX INFO: compiled from: EntertainmentExt.kt */
    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\f*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\"\u0010\t\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\r\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0004\u001a\u0004\b\u000b\u0010\u0006\"\u0004\b\f\u0010\bR$\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006\"\u0004\b\u0010\u0010\bR\"\u0010\u0019\u001a\u00020\u00128\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010!\u001a\u00020\u001a8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010%\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u0004\u001a\u0004\b#\u0010\u0006\"\u0004\b$\u0010\bR\"\u0010'\u001a\u00020&8V@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u0010-\u001a\u00020&8V@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b-\u0010(\u001a\u0004\b.\u0010*\"\u0004\b/\u0010,R\u0014\u00101\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u0010\u0016¨\u00062"}, d2 = {"ya/r$d", "LP7/c;", "", "a", "Ljava/lang/String;", "Ok", "()Ljava/lang/String;", "setMapId", "(Ljava/lang/String;)V", "mapId", "b", "getLatitude", "setLatitude", "latitude", "c", "getLongitude", "setLongitude", "longitude", "", "d", "Z", "m5", "()Z", "setInsideMap", "(Z)V", "insideMap", "LO7/N;", "e", "LO7/N;", "K6", "()LO7/N;", "setParkType", "(LO7/N;)V", "parkType", "f", "getTitle", "setTitle", "title", "", "iconRes", "I", "ne", "()I", "setIconRes", "(I)V", "selectedIconRes", "id", "setSelectedIconRes", "ta", "canClustering", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d implements P7.c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private String mapId = "viewingLocation";

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private String latitude;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private String longitude;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private boolean insideMap;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private N parkType;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private String title;
        final /* synthetic */ boolean g;

        d(ViewingLocation viewingLocation, Entertainment entertainment, boolean z) {
            this.g = z;
            this.latitude = viewingLocation.getLatitude();
            this.longitude = viewingLocation.getLongitude();
            this.insideMap = entertainment.m5();
            this.parkType = entertainment.K6();
            this.title = entertainment.getTitle();
        }

        /* JADX INFO: renamed from: K6, reason: from getter */
        public N getParkType() {
            return this.parkType;
        }

        /* JADX INFO: renamed from: Ok, reason: from getter */
        public String getMapId() {
            return this.mapId;
        }

        public String getLatitude() {
            return this.latitude;
        }

        public String getLongitude() {
            return this.longitude;
        }

        public String getTitle() {
            return this.title;
        }

        public int id() {
            return this.g ? R.drawable.icon_vacation_package_05 : R.drawable.icon_showparade_02;
        }

        /* JADX INFO: renamed from: m5, reason: from getter */
        public boolean getInsideMap() {
            return this.insideMap;
        }

        public int ne() {
            return this.g ? R.drawable.icon_vacation_package_04 : R.drawable.icon_showparade_01;
        }

        public boolean ta() {
            return false;
        }
    }

    /* JADX INFO: renamed from: ya.r$e */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class e<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return Ba.a.d(((EntertainmentOperatingV7) t).in(), ((EntertainmentOperatingV7) t2).in());
        }
    }

    public static /* synthetic */ boolean A(EntertainmentOperatingV7 entertainmentOperatingV7, Date date, int i, Object obj) {
        if ((i & 1) != 0) {
            date = new Date();
        }
        return z(entertainmentOperatingV7, date);
    }

    public static final boolean B(Entertainment entertainment, boolean z) {
        C1346t.f(entertainment, "<this>");
        return (!entertainment.ln() || z || entertainment.mn()) ? false : true;
    }

    public static final boolean C(Entertainment entertainment, boolean z) {
        C1346t.f(entertainment, "<this>");
        return entertainment.dn() && !z;
    }

    public static final boolean D(Entertainment entertainment, boolean z) {
        C1346t.f(entertainment, "<this>");
        if (z) {
            if (entertainment.an() == null) {
                return false;
            }
        } else if (entertainment.nn() == null) {
            return false;
        }
        EntertainmentType entertainmentTypeCn = entertainment.cn();
        if ((entertainmentTypeCn != null ? entertainmentTypeCn.an() : null) == j.e) {
            return false;
        }
        EntertainmentType entertainmentTypeCn2 = entertainment.cn();
        if ((entertainmentTypeCn2 != null ? entertainmentTypeCn2.an() : null) == j.g) {
            return false;
        }
        EntertainmentType entertainmentTypeCn3 = entertainment.cn();
        if ((entertainmentTypeCn3 != null ? entertainmentTypeCn3.an() : null) == j.h) {
            return false;
        }
        EntertainmentType entertainmentTypeCn4 = entertainment.cn();
        return (entertainmentTypeCn4 != null ? entertainmentTypeCn4.an() : null) != j.p;
    }

    public static final Date a(Entertainment entertainment, g8.a openState) {
        W wCn;
        List listT0;
        EntertainmentOperatingHour entertainmentOperatingHour;
        W wCn2;
        Object next;
        C1346t.f(entertainment, "<this>");
        C1346t.f(openState, "openState");
        if (!C1952v.m(entertainment, openState)) {
            EntertainmentSchedule entertainmentScheduleNn = entertainment.nn();
            if (entertainmentScheduleNn == null || (wCn = entertainmentScheduleNn.cn()) == null || (listT0 = C1321q.T0(wCn, new b())) == null || (entertainmentOperatingHour = (EntertainmentOperatingHour) C1321q.n0(listT0)) == null) {
                return null;
            }
            return entertainmentOperatingHour.bn();
        }
        EntertainmentConditionV7 entertainmentConditionV7An = entertainment.an();
        if (entertainmentConditionV7An != null && (wCn2 = entertainmentConditionV7An.cn()) != null) {
            Iterator it = wCn2.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    Date dateIn = ((EntertainmentOperatingV7) next).in();
                    do {
                        Object next2 = it.next();
                        Date dateIn2 = ((EntertainmentOperatingV7) next2).in();
                        if (dateIn.compareTo(dateIn2) > 0) {
                            next = next2;
                            dateIn = dateIn2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            EntertainmentOperatingV7 entertainmentOperatingV7 = (EntertainmentOperatingV7) next;
            if (entertainmentOperatingV7 != null) {
                return entertainmentOperatingV7.in();
            }
        }
        return null;
    }

    public static final boolean b(Entertainment entertainment) {
        C1346t.f(entertainment, "<this>");
        return entertainment.hn() != null;
    }

    public static final String c(Entertainment entertainment, boolean z) {
        C1346t.f(entertainment, "<this>");
        if (z) {
            EntertainmentConditionV7 entertainmentConditionV7An = entertainment.an();
            if (entertainmentConditionV7An != null) {
                return entertainmentConditionV7An.an();
            }
            return null;
        }
        EntertainmentSchedule entertainmentScheduleNn = entertainment.nn();
        if (entertainmentScheduleNn != null) {
            return entertainmentScheduleNn.en();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0023  */
    public static final String d(EntertainmentOperatingHour entertainmentOperatingHour, Context context) {
        String strA;
        C1346t.f(entertainmentOperatingHour, "<this>");
        C1346t.f(context, "context");
        Date dateBn = entertainmentOperatingHour.bn();
        String str = "";
        if (dateBn != null) {
            String string = context.getString(R.string.label_time);
            C1346t.e(string, "getString(...)");
            strA = M.a(dateBn, string);
            if (strA == null) {
                strA = "";
            }
        } else {
            strA = "";
        }
        Date dateZm = entertainmentOperatingHour.Zm();
        if (dateZm != null) {
            String string2 = context.getString(R.string.label_time);
            C1346t.e(string2, "getString(...)");
            String strA2 = M.a(dateZm, string2);
            if (strA2 != null) {
                str = strA2;
            }
        }
        if (strA.length() == 0) {
            return null;
        }
        if (str.length() == 0) {
            return strA;
        }
        if (str.length() > 0) {
            return context.getString(R.string.label_operating_time, strA, str);
        }
        return null;
    }

    public static final String e(EntertainmentOperatingV7 entertainmentOperatingV7, Context context) {
        C1346t.f(entertainmentOperatingV7, "<this>");
        C1346t.f(context, "context");
        if (entertainmentOperatingV7.jn()) {
            String string = context.getString(R.string.end_time_sunset);
            C1346t.e(string, "getString(...)");
            return string;
        }
        Date dateZm = entertainmentOperatingV7.Zm();
        if (dateZm == null) {
            return "";
        }
        String string2 = context.getString(R.string.label_time);
        C1346t.e(string2, "getString(...)");
        String strA = M.a(dateZm, string2);
        return strA == null ? "" : strA;
    }

    public static final q<String, Integer> f(EntertainmentOperatingV7 entertainmentOperatingV7, Context context, Date targetDate) {
        C1346t.f(entertainmentOperatingV7, "<this>");
        C1346t.f(context, "context");
        C1346t.f(targetDate, "targetDate");
        if (entertainmentOperatingV7.an() && z(entertainmentOperatingV7, targetDate)) {
            return new q<>(context.getString(R.string.label_play_entry_request), Integer.valueOf(R.color.o1));
        }
        return (entertainmentOperatingV7.bn() == L.c || entertainmentOperatingV7.bn() == L.d) ? new q<>(entertainmentOperatingV7.cn(), Integer.valueOf(R.color.b4)) : new q<>(null, Integer.valueOf(R.color.b4));
    }

    public static /* synthetic */ q g(EntertainmentOperatingV7 entertainmentOperatingV7, Context context, Date date, int i, Object obj) {
        if ((i & 2) != 0) {
            date = new Date();
        }
        return f(entertainmentOperatingV7, context, date);
    }

    public static final String h(Entertainment entertainment, Context context) {
        W wCn;
        C1346t.f(entertainment, "<this>");
        C1346t.f(context, "context");
        String string = context.getString(R.string.label_operation_time_separator);
        C1346t.e(string, "getString(...)");
        EntertainmentSchedule entertainmentScheduleNn = entertainment.nn();
        if (entertainmentScheduleNn == null || (wCn = entertainmentScheduleNn.cn()) == null) {
            return "";
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : wCn) {
            if (((EntertainmentOperatingHour) obj).bn() != null) {
                arrayList.add(obj);
            }
        }
        List<EntertainmentOperatingHour> listT0 = C1321q.T0(arrayList, new c());
        if (listT0 == null) {
            return "";
        }
        ArrayList arrayList2 = new ArrayList();
        for (EntertainmentOperatingHour entertainmentOperatingHour : listT0) {
            C1346t.c(entertainmentOperatingHour);
            String strD = d(entertainmentOperatingHour, context);
            if (strD != null) {
                arrayList2.add(strD);
            }
        }
        String strV0 = C1321q.v0(arrayList2, string, null, null, 0, null, null, 62, null);
        return strV0 != null ? strV0 : "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [kotlin.jvm.internal.k] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.util.List] */
    public static final SpannableString i(Entertainment entertainment, Context context, boolean z) {
        W wCn;
        W<EntertainmentOperatingV7> wCn2;
        C1346t.f(entertainment, "<this>");
        C1346t.f(context, "context");
        int i = 2;
        int i2 = 0;
        ?? arrayList = 0;
        arrayList = 0;
        if (j(entertainment) && z) {
            EntertainmentConditionV7 entertainmentConditionV7An = entertainment.an();
            return new p054s9.j.StatusMessage(entertainmentConditionV7An != null ? entertainmentConditionV7An.an() : null, i2, i, arrayList).a(context);
        }
        EntertainmentConditionV7 entertainmentConditionV7An2 = entertainment.an();
        if (entertainmentConditionV7An2 == null || (wCn = entertainmentConditionV7An2.cn()) == null || !(!wCn.isEmpty()) || !z || entertainment.mn()) {
            if (!m(entertainment) || z) {
                return null;
            }
            EntertainmentSchedule entertainmentScheduleNn = entertainment.nn();
            return new p054s9.j.StatusMessage(entertainmentScheduleNn != null ? entertainmentScheduleNn.en() : null, i2, i, arrayList).a(context);
        }
        EntertainmentConditionV7 entertainmentConditionV7An3 = entertainment.an();
        if (entertainmentConditionV7An3 != null && (wCn2 = entertainmentConditionV7An3.cn()) != null) {
            arrayList = new ArrayList(C1321q.v(wCn2, 10));
            for (EntertainmentOperatingV7 entertainmentOperatingV7 : wCn2) {
                arrayList.add(new h(entertainmentOperatingV7.in(), entertainmentOperatingV7.Zm(), entertainmentOperatingV7.jn(), entertainmentOperatingV7.dn(), entertainmentOperatingV7.cn()));
            }
        }
        return new p054s9.j.OpenTime(arrayList, true, 0, 4, null).a(context);
    }

    public static final boolean j(Entertainment entertainment) {
        C1346t.f(entertainment, "<this>");
        EntertainmentConditionV7 entertainmentConditionV7An = entertainment.an();
        String strAn = entertainmentConditionV7An != null ? entertainmentConditionV7An.an() : null;
        return !(strAn == null || s.i0(strAn));
    }

    public static final boolean k(Entertainment entertainment) {
        W wCn;
        C1346t.f(entertainment, "<this>");
        EntertainmentConditionV7 entertainmentConditionV7An = entertainment.an();
        return (entertainmentConditionV7An == null || (wCn = entertainmentConditionV7An.cn()) == null || !(wCn.isEmpty() ^ true)) ? false : true;
    }

    public static final boolean l(Entertainment entertainment) {
        W wCn;
        C1346t.f(entertainment, "<this>");
        EntertainmentSchedule entertainmentScheduleNn = entertainment.nn();
        if (entertainmentScheduleNn != null && (wCn = entertainmentScheduleNn.cn()) != null && !wCn.isEmpty()) {
            Iterator it = wCn.iterator();
            while (it.hasNext()) {
                if (((EntertainmentOperatingHour) it.next()).bn() != null) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean m(Entertainment entertainment) {
        C1346t.f(entertainment, "<this>");
        EntertainmentSchedule entertainmentScheduleNn = entertainment.nn();
        String strEn = entertainmentScheduleNn != null ? entertainmentScheduleNn.en() : null;
        return !(strEn == null || s.i0(strEn));
    }

    public static final LatLng n(ViewingLocation viewingLocation) {
        C1346t.f(viewingLocation, "<this>");
        String latitude = viewingLocation.getLatitude();
        if (latitude.length() <= 0) {
            latitude = null;
        }
        Double dValueOf = latitude != null ? Double.valueOf(Double.parseDouble(latitude)) : null;
        String longitude = viewingLocation.getLongitude();
        if (longitude.length() <= 0) {
            longitude = null;
        }
        Double dValueOf2 = longitude != null ? Double.valueOf(Double.parseDouble(longitude)) : null;
        return (dValueOf == null || dValueOf2 == null) ? new LatLng(0.0d, 0.0d) : new LatLng(dValueOf.doubleValue(), dValueOf2.doubleValue());
    }

    public static final EntertainmentOperatingV7 o(EntertainmentConditionV7 entertainmentConditionV7, boolean z, Date targetDate) {
        C1346t.f(entertainmentConditionV7, "<this>");
        C1346t.f(targetDate, "targetDate");
        Object next = null;
        if (!z) {
            return null;
        }
        W wCn = entertainmentConditionV7.cn();
        ArrayList arrayList = new ArrayList();
        for (Object obj : wCn) {
            EntertainmentOperatingV7 entertainmentOperatingV7 = (EntertainmentOperatingV7) obj;
            C1346t.c(entertainmentOperatingV7);
            if (z(entertainmentOperatingV7, targetDate)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                Date dateIn = ((EntertainmentOperatingV7) next).in();
                do {
                    Object next2 = it.next();
                    Date dateIn2 = ((EntertainmentOperatingV7) next2).in();
                    if (dateIn.compareTo(dateIn2) > 0) {
                        next = next2;
                        dateIn = dateIn2;
                    }
                } while (it.hasNext());
            }
        }
        return (EntertainmentOperatingV7) next;
    }

    public static /* synthetic */ EntertainmentOperatingV7 p(EntertainmentConditionV7 entertainmentConditionV7, boolean z, Date date, int i, Object obj) {
        if ((i & 2) != 0) {
            date = new Date();
        }
        return o(entertainmentConditionV7, z, date);
    }

    public static final String q(EntertainmentOperatingV7 entertainmentOperatingV7) {
        C1346t.f(entertainmentOperatingV7, "<this>");
        L lBn = entertainmentOperatingV7.bn();
        int i = lBn == null ? -1 : a.a[lBn.ordinal()];
        if (i == 1 || i == 2) {
            return entertainmentOperatingV7.cn();
        }
        return null;
    }

    public static final List<EntertainmentOperatingV7> r(Entertainment entertainment) {
        W wCn;
        List<EntertainmentOperatingV7> listT0;
        C1346t.f(entertainment, "<this>");
        EntertainmentConditionV7 entertainmentConditionV7An = entertainment.an();
        return (entertainmentConditionV7An == null || (wCn = entertainmentConditionV7An.cn()) == null || (listT0 = C1321q.T0(wCn, new e())) == null) ? C1321q.k() : listT0;
    }

    public static final String s(Entertainment entertainment, Context context, boolean z) {
        C1346t.f(entertainment, "<this>");
        C1346t.f(context, "context");
        if (!entertainment.ln()) {
            return "";
        }
        if (entertainment.ln() && !z) {
            String string = context.getString(R.string.label_premier_access_status);
            C1346t.c(string);
            return string;
        }
        EntertainmentConditionV7 entertainmentConditionV7An = entertainment.an();
        if ((entertainmentConditionV7An != null ? entertainmentConditionV7An.dn() : null) == k0.b) {
            String string2 = context.getString(R.string.label_fantasy_springs_premier_access_status_selling_text);
            C1346t.c(string2);
            return string2;
        }
        EntertainmentConditionV7 entertainmentConditionV7An2 = entertainment.an();
        if ((entertainmentConditionV7An2 != null ? entertainmentConditionV7An2.dn() : null) == k0.c) {
            String string3 = context.getString(R.string.label_fantasy_springs_premier_access_status_not_selling_now_text);
            C1346t.c(string3);
            return string3;
        }
        EntertainmentConditionV7 entertainmentConditionV7An3 = entertainment.an();
        if ((entertainmentConditionV7An3 != null ? entertainmentConditionV7An3.dn() : null) != null) {
            return "";
        }
        String string4 = context.getString(R.string.label_premier_access_status);
        C1346t.c(string4);
        return string4;
    }

    public static final int t(Entertainment entertainment) {
        j jVarAn;
        int i;
        C1346t.f(entertainment, "<this>");
        int i2 = a.c[entertainment.K6().ordinal()];
        if (i2 == 1) {
            EntertainmentType entertainmentTypeCn = entertainment.cn();
            jVarAn = entertainmentTypeCn != null ? entertainmentTypeCn.an() : null;
            i = jVarAn != null ? a.b[jVarAn.ordinal()] : -1;
            if (i == 1) {
                return 0;
            }
            if (i != 2) {
                return i != 3 ? 2 : 3;
            }
            return 1;
        }
        if (i2 != 2) {
            return 3;
        }
        EntertainmentType entertainmentTypeCn2 = entertainment.cn();
        jVarAn = entertainmentTypeCn2 != null ? entertainmentTypeCn2.an() : null;
        i = jVarAn != null ? a.b[jVarAn.ordinal()] : -1;
        if (i == 2) {
            return 1;
        }
        if (i != 3) {
            return (i == 4 || i == 5) ? 0 : 2;
        }
        return 3;
    }

    public static final y0 u(Entertainment entertainment) {
        C1346t.f(entertainment, "<this>");
        H hHn = entertainment.hn();
        int i = hHn == null ? -1 : a.d[hHn.ordinal()];
        if (i == 1) {
            return y0.c;
        }
        if (i == 2) {
            return y0.i;
        }
        if (i != 3) {
            return null;
        }
        return y0.d;
    }

    public static final boolean v(Entertainment entertainment) {
        C1346t.f(entertainment, "<this>");
        return (entertainment.mn() || j(entertainment)) ? false : true;
    }

    public static final String w(Entertainment entertainment, Context context) {
        C1346t.f(entertainment, "<this>");
        C1346t.f(context, "context");
        if (entertainment.dn()) {
            return context.getString(R.string.label_fantasy_springs_play_entry_request);
        }
        if (entertainment.mn()) {
            return context.getString(R.string.label_reservation_required);
        }
        return null;
    }

    public static final List<P7.c> x(Entertainment entertainment, boolean z) {
        C1346t.f(entertainment, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator it = entertainment.rn().iterator();
        while (it.hasNext()) {
            arrayList.add(new d((ViewingLocation) it.next(), entertainment, z));
        }
        return arrayList;
    }

    public static /* synthetic */ List y(Entertainment entertainment, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return x(entertainment, z);
    }

    public static final boolean z(EntertainmentOperatingV7 entertainmentOperatingV7, Date targetDate) {
        C1346t.f(entertainmentOperatingV7, "<this>");
        C1346t.f(targetDate, "targetDate");
        if (entertainmentOperatingV7.bn() == L.d) {
            return false;
        }
        if (entertainmentOperatingV7.jn()) {
            return true;
        }
        return entertainmentOperatingV7.Zm() != null ? targetDate.before(entertainmentOperatingV7.Zm()) : targetDate.before(entertainmentOperatingV7.in());
    }
}

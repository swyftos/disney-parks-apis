package U7;

import O7.D0;
import O7.E0;
import O7.L;
import O7.N;
import O7.k0;
import O7.l;
import O7.l0;
import O7.r0;
import P7.c;
import Ta.m;
import Ua.s;
import android.content.Context;
import android.text.Spanned;
import io.realm.W;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionOperatingV5;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionV7;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionV2;
import jp.tokyodisneyresort.portalapp.domain.data.CameramanConditionV2;
import jp.tokyodisneyresort.portalapp.domain.data.CameramanOperatingV2;
import jp.tokyodisneyresort.portalapp.domain.data.Restriction;
import jp.tokyodisneyresort.portalapp.utils.M;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.NoWhenBranchMatchedException;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: ya.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AttractionExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a-\u0010\f\u001a\u0004\u0018\u00010\u000b*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\r\u001a\u001b\u0010\u000e\u001a\u0004\u0018\u00010\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001b\u0010\u0010\u001a\u0004\u0018\u00010\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0010\u0010\u000f\u001a\u001b\u0010\u0012\u001a\u0004\u0018\u00010\u0003*\u00020\u00112\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0011\u0010\u0014\u001a\u00020\u0007*\u00020\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a%\u0010\u0016\u001a\u0004\u0018\u00010\u0000*\u00020\u00112\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0016\u0010\u0017\u001a%\u0010\u0018\u001a\u0004\u0018\u00010\u0000*\u00020\u00112\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0018\u0010\u0017\u001a-\u0010\u0019\u001a\u0004\u0018\u00010\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0019\u0010\u001a\u001a!\u0010\u001b\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a!\u0010\u001d\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u001d\u0010\u001c\u001a!\u0010\u001e\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u001e\u0010\u001c\u001a%\u0010\u001f\u001a\u0004\u0018\u00010\u0003*\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u001f\u0010 \u001a\u001f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00000!*\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\"\u0010#\u001a%\u0010%\u001a\u0004\u0018\u00010$*\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b%\u0010&\u001a\u001b\u0010'\u001a\u0004\u0018\u00010\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b'\u0010\u000f\u001a!\u0010(\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b(\u0010\u001c\u001a\u001b\u0010)\u001a\u0004\u0018\u00010\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b)\u0010\u000f\u001a/\u0010/\u001a\u00020.*\u00020\u00062\b\u0010+\u001a\u0004\u0018\u00010*2\b\u0010,\u001a\u0004\u0018\u00010\u00032\b\u0010-\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b/\u00100\"\u0015\u00103\u001a\u00020\u0007*\u00020\u00068F¢\u0006\u0006\u001a\u0004\b1\u00102\"\u0015\u00106\u001a\u00020\u0003*\u00020\u00068F¢\u0006\u0006\u001a\u0004\b4\u00105¨\u00067"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/AttractionConditionOperatingV5;", "Landroid/content/Context;", "context", "", "e", "(Ljp/tokyodisneyresort/portalapp/domain/data/AttractionConditionOperatingV5;Landroid/content/Context;)Ljava/lang/String;", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;", "", "shouldShowCondition", "Ljava/util/Date;", "targetDate", "Landroid/text/Spanned;", "f", "(Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;Landroid/content/Context;ZLjava/util/Date;)Landroid/text/Spanned;", "h", "(Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;Landroid/content/Context;)Ljava/lang/String;", "i", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionConditionV7;", "y", "(Ljp/tokyodisneyresort/portalapp/domain/data/AttractionConditionV7;Landroid/content/Context;)Ljava/lang/String;", "B", "(Ljp/tokyodisneyresort/portalapp/domain/data/AttractionConditionOperatingV5;)Z", "p", "(Ljp/tokyodisneyresort/portalapp/domain/data/AttractionConditionV7;ZLjava/util/Date;)Ljp/tokyodisneyresort/portalapp/domain/data/AttractionConditionOperatingV5;", "r", "l", "(Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;Landroid/content/Context;ZLjava/util/Date;)Ljava/lang/String;", "x", "(Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;Landroid/content/Context;Z)Ljava/lang/String;", "t", "s", "j", "(Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;ZLjava/util/Date;)Ljava/lang/String;", "", "d", "(Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;Z)Ljava/util/List;", "", "z", "(Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;ZLjava/util/Date;)Ljava/lang/Integer;", "o", "w", "v", "LO7/l;", "facilityCategory", "latitude", "longitude", "LP7/c;", "c", "(Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;LO7/l;Ljava/lang/String;Ljava/lang/String;)LP7/c;", "n", "(Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;)Z", "hasFacilityStatusMessage", "u", "(Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;)Ljava/lang/String;", "restrictionText", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1917c {

    /* JADX INFO: renamed from: ya.c$a */
    /* JADX INFO: compiled from: AttractionExt.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;
        public static final /* synthetic */ int[] d;

        static {
            int[] iArr = new int[E0.values().length];
            try {
                iArr[E0.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[E0.c.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
            int[] iArr2 = new int[D0.values().length];
            try {
                iArr2[D0.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[D0.c.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            b = iArr2;
            int[] iArr3 = new int[l0.values().length];
            try {
                iArr3[l0.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr3[l0.c.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            c = iArr3;
            int[] iArr4 = new int[k0.values().length];
            try {
                iArr4[k0.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr4[k0.c.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            d = iArr4;
        }
    }

    /* JADX INFO: renamed from: ya.c$b */
    /* JADX INFO: compiled from: AttractionExt.kt */
    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0010*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\"\u0010\t\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\r\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0004\u001a\u0004\b\u000b\u0010\u0006\"\u0004\b\f\u0010\bR$\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006\"\u0004\b\u0010\u0010\bR\"\u0010\u0019\u001a\u00020\u00128\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010!\u001a\u00020\u001a8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010)\u001a\u00020\"8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010-\u001a\u00020\"8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b*\u0010$\u001a\u0004\b+\u0010&\"\u0004\b,\u0010(R\"\u00101\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b.\u0010\u0004\u001a\u0004\b/\u0010\u0006\"\u0004\b0\u0010\b¨\u00062"}, d2 = {"ya/c$b", "LP7/c;", "", "a", "Ljava/lang/String;", "Ok", "()Ljava/lang/String;", "setMapId", "(Ljava/lang/String;)V", "mapId", "b", "getLatitude", "setLatitude", "latitude", "c", "getLongitude", "setLongitude", "longitude", "", "d", "Z", "m5", "()Z", "setInsideMap", "(Z)V", "insideMap", "LO7/N;", "e", "LO7/N;", "K6", "()LO7/N;", "setParkType", "(LO7/N;)V", "parkType", "", "f", "I", "ne", "()I", "setIconRes", "(I)V", "iconRes", "g", "id", "setSelectedIconRes", "selectedIconRes", "h", "getTitle", "setTitle", "title", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private String mapId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private String latitude;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private String longitude;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private boolean insideMap;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private N parkType;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private int iconRes;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private int selectedIconRes;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private String title;

        b(AttractionV2 attractionV2, String str, String str2, l lVar) {
            this.mapId = attractionV2.a4();
            this.latitude = (str == null || str2 == null) ? attractionV2.getLatitude() : str;
            this.longitude = (str == null || str2 == null) ? attractionV2.getLongitude() : str2;
            this.insideMap = attractionV2.m5();
            this.parkType = attractionV2.K6();
            this.iconRes = lVar != null ? C1950u.a(lVar) : attractionV2.ne();
            this.selectedIconRes = lVar != null ? C1950u.b(lVar) : attractionV2.id();
            this.title = attractionV2.getName();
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

        /* JADX INFO: renamed from: id, reason: from getter */
        public int getSelectedIconRes() {
            return this.selectedIconRes;
        }

        /* JADX INFO: renamed from: m5, reason: from getter */
        public boolean getInsideMap() {
            return this.insideMap;
        }

        /* JADX INFO: renamed from: ne, reason: from getter */
        public int getIconRes() {
            return this.iconRes;
        }

        public boolean ta() {
            return c.a.a(this);
        }
    }

    /* JADX INFO: renamed from: ya.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class C0218c<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return Ba.a.d(((AttractionConditionOperatingV5) t).fn(), ((AttractionConditionOperatingV5) t2).fn());
        }
    }

    /* JADX INFO: renamed from: ya.c$d */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return Ba.a.d(Long.valueOf(((Restriction) t).N9()), Long.valueOf(((Restriction) t2).N9()));
        }
    }

    public static /* synthetic */ Integer A(AttractionV2 attractionV2, boolean z, Date date, int i, Object obj) {
        if ((i & 2) != 0) {
            date = new Date();
        }
        return z(attractionV2, z, date);
    }

    public static final boolean B(AttractionConditionOperatingV5 attractionConditionOperatingV5) {
        C1346t.f(attractionConditionOperatingV5, "<this>");
        return attractionConditionOperatingV5.an() != L.d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String b(Restriction restriction) {
        return "・" + restriction.Zm();
    }

    public static final c c(AttractionV2 attractionV2, l lVar, String str, String str2) {
        C1346t.f(attractionV2, "<this>");
        return new b(attractionV2, str, str2, lVar);
    }

    public static final List<AttractionConditionOperatingV5> d(AttractionV2 attractionV2, boolean z) {
        W wEn;
        List<AttractionConditionOperatingV5> listT0;
        C1346t.f(attractionV2, "<this>");
        if (!z || n(attractionV2)) {
            return C1321q.k();
        }
        AttractionConditionV7 attractionConditionV7Cn = attractionV2.cn();
        return (attractionConditionV7Cn == null || (wEn = attractionConditionV7Cn.en()) == null || (listT0 = C1321q.T0(wEn, new C0218c())) == null) ? C1321q.k() : listT0;
    }

    public static final String e(AttractionConditionOperatingV5 attractionConditionOperatingV5, Context context) {
        C1346t.f(attractionConditionOperatingV5, "<this>");
        C1346t.f(context, "context");
        if (attractionConditionOperatingV5.gn()) {
            String string = context.getString(R.string.end_time_sunset);
            C1346t.e(string, "getString(...)");
            return string;
        }
        Date dateZm = attractionConditionOperatingV5.Zm();
        String string2 = context.getString(R.string.label_time);
        C1346t.e(string2, "getString(...)");
        return M.a(dateZm, string2);
    }

    public static final Spanned f(AttractionV2 attractionV2, Context context, boolean z, Date targetDate) {
        Integer numZ;
        C1346t.f(attractionV2, "<this>");
        C1346t.f(context, "context");
        C1346t.f(targetDate, "targetDate");
        if (n(attractionV2) || (numZ = z(attractionV2, z, targetDate)) == null) {
            return null;
        }
        String string = context.getString(R.string.label_stand_by_time, Integer.valueOf(numZ.intValue()));
        C1346t.e(string, "getString(...)");
        return l0.b.a(string, 63);
    }

    public static /* synthetic */ Spanned g(AttractionV2 attractionV2, Context context, boolean z, Date date, int i, Object obj) {
        if ((i & 4) != 0) {
            date = new Date();
        }
        return f(attractionV2, context, z, date);
    }

    public static final String h(AttractionV2 attractionV2, Context context) {
        C1346t.f(attractionV2, "<this>");
        C1346t.f(context, "context");
        AttractionConditionV7 attractionConditionV7Cn = attractionV2.cn();
        if (attractionConditionV7Cn != null && !n(attractionV2)) {
            AttractionConditionOperatingV5 attractionConditionOperatingV5Q = q(attractionConditionV7Cn, true, null, 2, null);
            if ((attractionConditionOperatingV5Q != null ? attractionConditionOperatingV5Q.an() : null) == L.c) {
                E0 e0Mn = attractionConditionV7Cn.mn();
                int i = e0Mn == null ? -1 : a.a[e0Mn.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        return null;
                    }
                    return context.getString(R.string.label_card_stand_by_time_fixed_at_attraction);
                }
                Integer numLn = attractionConditionV7Cn.ln();
                if (numLn != null) {
                    return context.getString(R.string.label_fastpass_select_attraction_waiting_time, Integer.valueOf(numLn.intValue()));
                }
            }
        }
        return null;
    }

    public static final String i(AttractionV2 attractionV2, Context context) {
        C1346t.f(attractionV2, "<this>");
        C1346t.f(context, "context");
        AttractionConditionV7 attractionConditionV7Cn = attractionV2.cn();
        if (attractionConditionV7Cn == null || n(attractionV2) || q(attractionConditionV7Cn, true, null, 2, null) == null) {
            return null;
        }
        return y(attractionConditionV7Cn, context);
    }

    public static final String j(AttractionV2 attractionV2, boolean z, Date targetDate) {
        AttractionConditionOperatingV5 attractionConditionOperatingV5R;
        C1346t.f(attractionV2, "<this>");
        C1346t.f(targetDate, "targetDate");
        if (!z) {
            return null;
        }
        if (n(attractionV2)) {
            AttractionConditionV7 attractionConditionV7Cn = attractionV2.cn();
            if (attractionConditionV7Cn != null) {
                return attractionConditionV7Cn.cn();
            }
            return null;
        }
        AttractionConditionV7 attractionConditionV7Cn2 = attractionV2.cn();
        if (attractionConditionV7Cn2 == null || (attractionConditionOperatingV5R = r(attractionConditionV7Cn2, z, targetDate)) == null) {
            return null;
        }
        return attractionConditionOperatingV5R.bn();
    }

    public static /* synthetic */ String k(AttractionV2 attractionV2, boolean z, Date date, int i, Object obj) {
        if ((i & 2) != 0) {
            date = new Date();
        }
        return j(attractionV2, z, date);
    }

    public static final String l(AttractionV2 attractionV2, Context context, boolean z, Date targetDate) {
        C1346t.f(attractionV2, "<this>");
        C1346t.f(context, "context");
        C1346t.f(targetDate, "targetDate");
        AttractionConditionV7 attractionConditionV7Cn = attractionV2.cn();
        AttractionConditionOperatingV5 attractionConditionOperatingV5P = attractionConditionV7Cn != null ? p(attractionConditionV7Cn, z, targetDate) : null;
        if (z && attractionConditionV7Cn != null) {
            if (n(attractionV2)) {
                return attractionConditionV7Cn.cn();
            }
            if ((attractionConditionOperatingV5P != null ? attractionConditionOperatingV5P.an() : null) == L.c && attractionConditionV7Cn.mn() == E0.c) {
                return context.getString(R.string.label_details_stand_by_time_fixed_at_attraction);
            }
        }
        return null;
    }

    public static /* synthetic */ String m(AttractionV2 attractionV2, Context context, boolean z, Date date, int i, Object obj) {
        if ((i & 4) != 0) {
            date = new Date();
        }
        return l(attractionV2, context, z, date);
    }

    public static final boolean n(AttractionV2 attractionV2) {
        C1346t.f(attractionV2, "<this>");
        AttractionConditionV7 attractionConditionV7Cn = attractionV2.cn();
        String strCn = attractionConditionV7Cn != null ? attractionConditionV7Cn.cn() : null;
        return !(strCn == null || s.i0(strCn));
    }

    public static final String o(AttractionV2 attractionV2, Context context) {
        C1346t.f(attractionV2, "<this>");
        C1346t.f(context, "context");
        String name = "";
        String name2 = "";
        for (Restriction restriction : C1321q.Y(attractionV2.ln())) {
            if (restriction.bn() == r0.b) {
                name = restriction.getName();
            }
            if (restriction.bn() == r0.c) {
                name2 = restriction.getName();
            }
        }
        if (name.length() <= 0 && name2.length() <= 0) {
            return null;
        }
        List listN = C1321q.n(name2, name);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listN) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        String string = context.getString(R.string.label_fastpass_select_attraction_height_restriction_separator);
        C1346t.e(string, "getString(...)");
        return context.getString(R.string.label_fastpass_select_attraction_height_restriction, C1321q.v0(arrayList, string, null, null, 0, null, null, 62, null));
    }

    public static final AttractionConditionOperatingV5 p(AttractionConditionV7 attractionConditionV7, boolean z, Date targetDate) {
        C1346t.f(attractionConditionV7, "<this>");
        C1346t.f(targetDate, "targetDate");
        Object next = null;
        if (!z) {
            return null;
        }
        W wEn = attractionConditionV7.en();
        ArrayList arrayList = new ArrayList();
        for (Object obj : wEn) {
            AttractionConditionOperatingV5 attractionConditionOperatingV5 = (AttractionConditionOperatingV5) obj;
            if (attractionConditionOperatingV5.Zm().after(targetDate) || (targetDate.after(attractionConditionOperatingV5.fn()) && attractionConditionOperatingV5.gn())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (((AttractionConditionOperatingV5) obj2).an() != L.d) {
                arrayList2.add(obj2);
            }
        }
        Iterator it = arrayList2.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                Date dateFn = ((AttractionConditionOperatingV5) next).fn();
                do {
                    Object next2 = it.next();
                    Date dateFn2 = ((AttractionConditionOperatingV5) next2).fn();
                    if (dateFn.compareTo(dateFn2) > 0) {
                        next = next2;
                        dateFn = dateFn2;
                    }
                } while (it.hasNext());
            }
        }
        return (AttractionConditionOperatingV5) next;
    }

    public static /* synthetic */ AttractionConditionOperatingV5 q(AttractionConditionV7 attractionConditionV7, boolean z, Date date, int i, Object obj) {
        if ((i & 2) != 0) {
            date = new Date();
        }
        return p(attractionConditionV7, z, date);
    }

    public static final AttractionConditionOperatingV5 r(AttractionConditionV7 attractionConditionV7, boolean z, Date targetDate) {
        C1346t.f(attractionConditionV7, "<this>");
        C1346t.f(targetDate, "targetDate");
        Object next = null;
        if (!z) {
            return null;
        }
        W wEn = attractionConditionV7.en();
        ArrayList arrayList = new ArrayList();
        for (Object obj : wEn) {
            AttractionConditionOperatingV5 attractionConditionOperatingV5 = (AttractionConditionOperatingV5) obj;
            if (attractionConditionOperatingV5.Zm().after(targetDate) || (targetDate.after(attractionConditionOperatingV5.fn()) && attractionConditionOperatingV5.gn())) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                Date dateFn = ((AttractionConditionOperatingV5) next).fn();
                do {
                    Object next2 = it.next();
                    Date dateFn2 = ((AttractionConditionOperatingV5) next2).fn();
                    if (dateFn.compareTo(dateFn2) > 0) {
                        next = next2;
                        dateFn = dateFn2;
                    }
                } while (it.hasNext());
            }
        }
        return (AttractionConditionOperatingV5) next;
    }

    public static final String s(AttractionV2 attractionV2, Context context, boolean z) {
        C1346t.f(attractionV2, "<this>");
        C1346t.f(context, "context");
        if (!attractionV2.jn()) {
            return "";
        }
        if (attractionV2.jn() && !z) {
            String string = context.getString(R.string.label_premier_access_status);
            C1346t.e(string, "getString(...)");
            return string;
        }
        AttractionConditionV7 attractionConditionV7Cn = attractionV2.cn();
        if (attractionConditionV7Cn == null) {
            return "";
        }
        k0 k0VarFn = attractionConditionV7Cn.fn();
        int i = k0VarFn == null ? -1 : a.d[k0VarFn.ordinal()];
        if (i == -1) {
            String string2 = context.getString(R.string.label_premier_access_status);
            C1346t.e(string2, "getString(...)");
            return string2;
        }
        if (i == 1) {
            String string3 = context.getString(R.string.label_fantasy_springs_premier_access_status_selling_text);
            C1346t.e(string3, "getString(...)");
            return string3;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        String string4 = context.getString(R.string.label_fantasy_springs_premier_access_status_not_selling_now_text);
        C1346t.e(string4, "getString(...)");
        return string4;
    }

    public static final String t(AttractionV2 attractionV2, Context context, boolean z) {
        C1346t.f(attractionV2, "<this>");
        C1346t.f(context, "context");
        if (!attractionV2.kn()) {
            return "";
        }
        if (attractionV2.kn() && !z) {
            String string = context.getString(R.string.label_priority_pass_coverage);
            C1346t.e(string, "getString(...)");
            return string;
        }
        AttractionConditionV7 attractionConditionV7Cn = attractionV2.cn();
        if (attractionConditionV7Cn == null) {
            return "";
        }
        l0 l0VarHn = attractionConditionV7Cn.hn();
        int i = l0VarHn == null ? -1 : a.c[l0VarHn.ordinal()];
        if (i == -1) {
            String string2 = context.getString(R.string.label_priority_pass_coverage);
            C1346t.e(string2, "getString(...)");
            return string2;
        }
        if (i == 1) {
            String string3 = context.getString(R.string.label_priority_pass_ticketing);
            C1346t.e(string3, "getString(...)");
            return string3;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        String string4 = context.getString(R.string.label_priority_pass_not_ticketing_now);
        C1346t.e(string4, "getString(...)");
        return string4;
    }

    public static final String u(AttractionV2 attractionV2) {
        C1346t.f(attractionV2, "<this>");
        return C1321q.v0(m.Q(m.I(m.N(C1321q.Y(attractionV2.ln()), new d()), new Ka.l() { // from class: ya.b
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C1917c.b((Restriction) obj);
            }
        })), "\n", null, null, 0, null, null, 62, null);
    }

    public static final String v(AttractionV2 attractionV2, Context context) {
        C1346t.f(attractionV2, "<this>");
        C1346t.f(context, "context");
        Integer numB4 = attractionV2.B4();
        if (numB4 == null) {
            return null;
        }
        return context.getString(R.string.label_fastpass_select_show_running_time_message, Integer.valueOf(numB4.intValue()));
    }

    public static final String w(AttractionV2 attractionV2, Context context, boolean z) {
        String strAn;
        CameramanConditionV2 cameramanConditionV2Zm;
        C1346t.f(attractionV2, "<this>");
        C1346t.f(context, "context");
        if (!z) {
            String string = context.getString(R.string.label_snap_photo_status_available);
            C1346t.c(string);
            return string;
        }
        AttractionConditionV7 attractionConditionV7Cn = attractionV2.cn();
        CameramanOperatingV2 cameramanOperatingV2B = (attractionConditionV7Cn == null || (cameramanConditionV2Zm = attractionConditionV7Cn.Zm()) == null) ? null : C1922f.b(cameramanConditionV2Zm, z, null, 2, null);
        if (cameramanOperatingV2B != null && (strAn = cameramanOperatingV2B.an()) != null) {
            String str = s.i0(strAn) ? null : strAn;
            if (str != null) {
                return str;
            }
        }
        String string2 = context.getString(R.string.label_snap_photo_status_suspended);
        C1346t.e(string2, "getString(...)");
        return string2;
    }

    public static final String x(AttractionV2 attractionV2, Context context, boolean z) {
        C1346t.f(attractionV2, "<this>");
        C1346t.f(context, "context");
        if (!attractionV2.nn()) {
            return "";
        }
        if (attractionV2.nn() && !z) {
            String string = context.getString(R.string.label_target);
            C1346t.e(string, "getString(...)");
            return string;
        }
        AttractionConditionV7 attractionConditionV7Cn = attractionV2.cn();
        if (attractionConditionV7Cn == null) {
            return "";
        }
        D0 d0Jn = attractionConditionV7Cn.jn();
        int i = d0Jn == null ? -1 : a.b[d0Jn.ordinal()];
        if (i == -1) {
            String string2 = context.getString(R.string.label_target);
            C1346t.e(string2, "getString(...)");
            return string2;
        }
        if (i == 1) {
            String string3 = context.getString(R.string.label_fast_pass_ticketing);
            C1346t.e(string3, "getString(...)");
            return string3;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        String string4 = context.getString(R.string.label_fast_pass_not_ticketing_now);
        C1346t.e(string4, "getString(...)");
        return string4;
    }

    public static final String y(AttractionConditionV7 attractionConditionV7, Context context) {
        C1346t.f(attractionConditionV7, "<this>");
        C1346t.f(context, "context");
        E0 e0Mn = attractionConditionV7.mn();
        int i = e0Mn == null ? -1 : a.a[e0Mn.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            return context.getString(R.string.label_card_stand_by_time_fixed_at_attraction);
        }
        Integer numLn = attractionConditionV7.ln();
        if (numLn != null) {
            return context.getString(R.string.label_fastpass_select_attraction_waiting_time, Integer.valueOf(numLn.intValue()));
        }
        return null;
    }

    public static final Integer z(AttractionV2 attractionV2, boolean z, Date targetDate) {
        C1346t.f(attractionV2, "<this>");
        C1346t.f(targetDate, "targetDate");
        AttractionConditionV7 attractionConditionV7Cn = attractionV2.cn();
        if (attractionConditionV7Cn != null) {
            AttractionConditionOperatingV5 attractionConditionOperatingV5P = p(attractionConditionV7Cn, z, targetDate);
            if ((attractionConditionOperatingV5P != null ? attractionConditionOperatingV5P.an() : null) == L.c && attractionConditionV7Cn.mn() == E0.b) {
                return attractionConditionV7Cn.ln();
            }
        }
        return null;
    }
}

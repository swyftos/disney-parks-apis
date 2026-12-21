package p311xa;

import Ka.l;
import L7.D0;
import L7.E0;
import L7.EnumC1450k0;
import L7.EnumC1451l;
import L7.EnumC1452l0;
import L7.L;
import L7.N;
import L7.r0;
import M7.c;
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
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionOperatingV5;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionV7;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionV2;
import jp.tokyodisneyresort.portalapp.domain.data.CameramanConditionV2;
import jp.tokyodisneyresort.portalapp.domain.data.CameramanOperatingV2;
import jp.tokyodisneyresort.portalapp.domain.data.Restriction;
import jp.tokyodisneyresort.portalapp.utils.O;
import p144kotlin.Metadata;
import p144kotlin.NoWhenBranchMatchedException;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: xa.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AttractionExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a-\u0010\f\u001a\u0004\u0018\u00010\u000b*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\r\u001a\u001b\u0010\u000e\u001a\u0004\u0018\u00010\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001b\u0010\u0010\u001a\u0004\u0018\u00010\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0010\u0010\u000f\u001a\u001b\u0010\u0012\u001a\u0004\u0018\u00010\u0003*\u00020\u00112\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0011\u0010\u0014\u001a\u00020\u0007*\u00020\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a%\u0010\u0016\u001a\u0004\u0018\u00010\u0000*\u00020\u00112\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0016\u0010\u0017\u001a%\u0010\u0018\u001a\u0004\u0018\u00010\u0000*\u00020\u00112\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0018\u0010\u0017\u001a-\u0010\u0019\u001a\u0004\u0018\u00010\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0019\u0010\u001a\u001a!\u0010\u001b\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a!\u0010\u001d\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u001d\u0010\u001c\u001a!\u0010\u001e\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u001e\u0010\u001c\u001a%\u0010\u001f\u001a\u0004\u0018\u00010\u0003*\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u001f\u0010 \u001a\u001f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00000!*\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\"\u0010#\u001a%\u0010%\u001a\u0004\u0018\u00010$*\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b%\u0010&\u001a\u001b\u0010'\u001a\u0004\u0018\u00010\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b'\u0010\u000f\u001a!\u0010(\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b(\u0010\u001c\u001a\u001b\u0010)\u001a\u0004\u0018\u00010\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b)\u0010\u000f\u001a/\u0010/\u001a\u00020.*\u00020\u00062\b\u0010+\u001a\u0004\u0018\u00010*2\b\u0010,\u001a\u0004\u0018\u00010\u00032\b\u0010-\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b/\u00100\"\u0015\u00103\u001a\u00020\u0007*\u00020\u00068F¢\u0006\u0006\u001a\u0004\b1\u00102\"\u0015\u00106\u001a\u00020\u0003*\u00020\u00068F¢\u0006\u0006\u001a\u0004\b4\u00105¨\u00067"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/AttractionConditionOperatingV5;", "Landroid/content/Context;", "context", "", "e", "(Ljp/tokyodisneyresort/portalapp/domain/data/AttractionConditionOperatingV5;Landroid/content/Context;)Ljava/lang/String;", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;", "", "shouldShowCondition", "Ljava/util/Date;", "targetDate", "Landroid/text/Spanned;", "f", "(Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;Landroid/content/Context;ZLjava/util/Date;)Landroid/text/Spanned;", "h", "(Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;Landroid/content/Context;)Ljava/lang/String;", "i", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionConditionV7;", "y", "(Ljp/tokyodisneyresort/portalapp/domain/data/AttractionConditionV7;Landroid/content/Context;)Ljava/lang/String;", "B", "(Ljp/tokyodisneyresort/portalapp/domain/data/AttractionConditionOperatingV5;)Z", "p", "(Ljp/tokyodisneyresort/portalapp/domain/data/AttractionConditionV7;ZLjava/util/Date;)Ljp/tokyodisneyresort/portalapp/domain/data/AttractionConditionOperatingV5;", "r", "l", "(Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;Landroid/content/Context;ZLjava/util/Date;)Ljava/lang/String;", "x", "(Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;Landroid/content/Context;Z)Ljava/lang/String;", "t", "s", "j", "(Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;ZLjava/util/Date;)Ljava/lang/String;", "", "d", "(Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;Z)Ljava/util/List;", "", "z", "(Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;ZLjava/util/Date;)Ljava/lang/Integer;", "o", "w", "v", "LL7/l;", "facilityCategory", "latitude", "longitude", "LM7/c;", "c", "(Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;LL7/l;Ljava/lang/String;Ljava/lang/String;)LM7/c;", "n", "(Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;)Z", "hasFacilityStatusMessage", "u", "(Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;)Ljava/lang/String;", "restrictionText", "portalapp_v3.12.7_20261207_prdRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class C5711c {

    /* JADX INFO: renamed from: xa.c$a */
    /* JADX INFO: compiled from: AttractionExt.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f60606a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f60607b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f60608c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final /* synthetic */ int[] f60609d;

        static {
            int[] iArr = new int[E0.values().length];
            try {
                iArr[E0.NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[E0.FIXED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f60606a = iArr;
            int[] iArr2 = new int[D0.values().length];
            try {
                iArr2[D0.TICKETING.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[D0.NOT_TICKETING_NOW.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            f60607b = iArr2;
            int[] iArr3 = new int[EnumC1452l0.values().length];
            try {
                iArr3[EnumC1452l0.TICKETING.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr3[EnumC1452l0.NOT_TICKETING_NOW.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            f60608c = iArr3;
            int[] iArr4 = new int[EnumC1450k0.values().length];
            try {
                iArr4[EnumC1450k0.SELLING.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr4[EnumC1450k0.NOT_SELLING_NOW.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            f60609d = iArr4;
        }
    }

    /* JADX INFO: renamed from: xa.c$b */
    /* JADX INFO: compiled from: AttractionExt.kt */
    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0010*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\"\u0010\t\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\r\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0004\u001a\u0004\b\u000b\u0010\u0006\"\u0004\b\f\u0010\bR$\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006\"\u0004\b\u0010\u0010\bR\"\u0010\u0019\u001a\u00020\u00128\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010!\u001a\u00020\u001a8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010)\u001a\u00020\"8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010-\u001a\u00020\"8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b*\u0010$\u001a\u0004\b+\u0010&\"\u0004\b,\u0010(R\"\u00101\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b.\u0010\u0004\u001a\u0004\b/\u0010\u0006\"\u0004\b0\u0010\b¨\u00062"}, d2 = {"xa/c$b", "LM7/c;", "", "a", "Ljava/lang/String;", "pl", "()Ljava/lang/String;", "setMapId", "(Ljava/lang/String;)V", "mapId", "b", "getLatitude", "setLatitude", "latitude", "c", "getLongitude", "setLongitude", "longitude", "", "d", "Z", "m5", "()Z", "setInsideMap", "(Z)V", "insideMap", "LL7/N;", "e", "LL7/N;", "K6", "()LL7/N;", "setParkType", "(LL7/N;)V", "parkType", "", "f", "I", "Ce", "()I", "setIconRes", "(I)V", "iconRes", "g", "wd", "setSelectedIconRes", "selectedIconRes", "h", "getTitle", "setTitle", "title", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private String mapId;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private String latitude;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private String longitude;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private boolean insideMap;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private N parkType;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private int iconRes;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private int selectedIconRes;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private String title;

        b(AttractionV2 attractionV2, String str, String str2, EnumC1451l enumC1451l) {
            this.mapId = attractionV2.a4();
            this.latitude = (str == null || str2 == null) ? attractionV2.getLatitude() : str;
            this.longitude = (str == null || str2 == null) ? attractionV2.getLongitude() : str2;
            this.insideMap = attractionV2.getInsideMap();
            this.parkType = attractionV2.getParkType();
            this.iconRes = enumC1451l != null ? C5748v.a(enumC1451l) : attractionV2.getIconRes();
            this.selectedIconRes = enumC1451l != null ? C5748v.b(enumC1451l) : attractionV2.getSelectedIconRes();
            this.title = attractionV2.getName();
        }

        @Override // M7.c
        public boolean Ba() {
            return c.a.a(this);
        }

        @Override // M7.c
        /* JADX INFO: renamed from: Ce, reason: from getter */
        public int getIconRes() {
            return this.iconRes;
        }

        @Override // M7.c
        /* JADX INFO: renamed from: K6, reason: from getter */
        public N getParkType() {
            return this.parkType;
        }

        @Override // M7.c
        public String getLatitude() {
            return this.latitude;
        }

        @Override // M7.c
        public String getLongitude() {
            return this.longitude;
        }

        @Override // M7.c
        public String getTitle() {
            return this.title;
        }

        @Override // M7.c
        /* JADX INFO: renamed from: m5, reason: from getter */
        public boolean getInsideMap() {
            return this.insideMap;
        }

        @Override // M7.c
        /* JADX INFO: renamed from: pl, reason: from getter */
        public String getMapId() {
            return this.mapId;
        }

        @Override // M7.c
        /* JADX INFO: renamed from: wd, reason: from getter */
        public int getSelectedIconRes() {
            return this.selectedIconRes;
        }
    }

    /* JADX INFO: renamed from: xa.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class C0575c<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return Ba.a.d(((AttractionConditionOperatingV5) t10).Ln(), ((AttractionConditionOperatingV5) t11).Ln());
        }
    }

    /* JADX INFO: renamed from: xa.c$d */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class d<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return Ba.a.d(Long.valueOf(((Restriction) t10).U9()), Long.valueOf(((Restriction) t11).U9()));
        }
    }

    public static /* synthetic */ Integer A(AttractionV2 attractionV2, boolean z10, Date date, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            date = new Date();
        }
        return z(attractionV2, z10, date);
    }

    public static final boolean B(AttractionConditionOperatingV5 attractionConditionOperatingV5) {
        C4448t.f(attractionConditionOperatingV5, "<this>");
        return attractionConditionOperatingV5.Gn() != L.CLOSE_NOTICE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String b(Restriction restriction) {
        return "・" + restriction.Fn();
    }

    public static final c c(AttractionV2 attractionV2, EnumC1451l enumC1451l, String str, String str2) {
        C4448t.f(attractionV2, "<this>");
        return new b(attractionV2, str, str2, enumC1451l);
    }

    public static final List<AttractionConditionOperatingV5> d(AttractionV2 attractionV2, boolean z10) {
        W<AttractionConditionOperatingV5> wKn;
        List<AttractionConditionOperatingV5> listT0;
        C4448t.f(attractionV2, "<this>");
        if (!z10 || n(attractionV2)) {
            return C4423q.k();
        }
        AttractionConditionV7 attractionConditionV7In = attractionV2.In();
        return (attractionConditionV7In == null || (wKn = attractionConditionV7In.Kn()) == null || (listT0 = C4423q.T0(wKn, new C0575c())) == null) ? C4423q.k() : listT0;
    }

    public static final String e(AttractionConditionOperatingV5 attractionConditionOperatingV5, Context context) {
        C4448t.f(attractionConditionOperatingV5, "<this>");
        C4448t.f(context, "context");
        if (attractionConditionOperatingV5.Mn()) {
            String string = context.getString(R$string.end_time_sunset);
            C4448t.e(string, "getString(...)");
            return string;
        }
        Date dateFn = attractionConditionOperatingV5.Fn();
        String string2 = context.getString(R$string.label_time);
        C4448t.e(string2, "getString(...)");
        return O.a(dateFn, string2);
    }

    public static final Spanned f(AttractionV2 attractionV2, Context context, boolean z10, Date targetDate) {
        Integer numZ;
        C4448t.f(attractionV2, "<this>");
        C4448t.f(context, "context");
        C4448t.f(targetDate, "targetDate");
        if (n(attractionV2) || (numZ = z(attractionV2, z10, targetDate)) == null) {
            return null;
        }
        String string = context.getString(R$string.label_stand_by_time, Integer.valueOf(numZ.intValue()));
        C4448t.e(string, "getString(...)");
        return p132k0.b.a(string, 63);
    }

    public static /* synthetic */ Spanned g(AttractionV2 attractionV2, Context context, boolean z10, Date date, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            date = new Date();
        }
        return f(attractionV2, context, z10, date);
    }

    public static final String h(AttractionV2 attractionV2, Context context) {
        C4448t.f(attractionV2, "<this>");
        C4448t.f(context, "context");
        AttractionConditionV7 attractionConditionV7In = attractionV2.In();
        if (attractionConditionV7In != null && !n(attractionV2)) {
            AttractionConditionOperatingV5 attractionConditionOperatingV5Q = q(attractionConditionV7In, true, null, 2, null);
            if ((attractionConditionOperatingV5Q != null ? attractionConditionOperatingV5Q.Gn() : null) == L.OPEN_NOTICE) {
                E0 e0Sn = attractionConditionV7In.Sn();
                int i10 = e0Sn == null ? -1 : a.f60606a[e0Sn.ordinal()];
                if (i10 != 1) {
                    if (i10 != 2) {
                        return null;
                    }
                    return context.getString(R$string.label_card_stand_by_time_fixed_at_attraction);
                }
                Integer numRn = attractionConditionV7In.Rn();
                if (numRn != null) {
                    return context.getString(R$string.label_fastpass_select_attraction_waiting_time, Integer.valueOf(numRn.intValue()));
                }
            }
        }
        return null;
    }

    public static final String i(AttractionV2 attractionV2, Context context) {
        C4448t.f(attractionV2, "<this>");
        C4448t.f(context, "context");
        AttractionConditionV7 attractionConditionV7In = attractionV2.In();
        if (attractionConditionV7In == null || n(attractionV2) || q(attractionConditionV7In, true, null, 2, null) == null) {
            return null;
        }
        return y(attractionConditionV7In, context);
    }

    public static final String j(AttractionV2 attractionV2, boolean z10, Date targetDate) {
        AttractionConditionOperatingV5 attractionConditionOperatingV5R;
        C4448t.f(attractionV2, "<this>");
        C4448t.f(targetDate, "targetDate");
        if (!z10) {
            return null;
        }
        if (n(attractionV2)) {
            AttractionConditionV7 attractionConditionV7In = attractionV2.In();
            if (attractionConditionV7In != null) {
                return attractionConditionV7In.In();
            }
            return null;
        }
        AttractionConditionV7 attractionConditionV7In2 = attractionV2.In();
        if (attractionConditionV7In2 == null || (attractionConditionOperatingV5R = r(attractionConditionV7In2, z10, targetDate)) == null) {
            return null;
        }
        return attractionConditionOperatingV5R.Hn();
    }

    public static /* synthetic */ String k(AttractionV2 attractionV2, boolean z10, Date date, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            date = new Date();
        }
        return j(attractionV2, z10, date);
    }

    public static final String l(AttractionV2 attractionV2, Context context, boolean z10, Date targetDate) {
        C4448t.f(attractionV2, "<this>");
        C4448t.f(context, "context");
        C4448t.f(targetDate, "targetDate");
        AttractionConditionV7 attractionConditionV7In = attractionV2.In();
        AttractionConditionOperatingV5 attractionConditionOperatingV5P = attractionConditionV7In != null ? p(attractionConditionV7In, z10, targetDate) : null;
        if (z10 && attractionConditionV7In != null) {
            if (n(attractionV2)) {
                return attractionConditionV7In.In();
            }
            if ((attractionConditionOperatingV5P != null ? attractionConditionOperatingV5P.Gn() : null) == L.OPEN_NOTICE && attractionConditionV7In.Sn() == E0.FIXED) {
                return context.getString(R$string.label_details_stand_by_time_fixed_at_attraction);
            }
        }
        return null;
    }

    public static /* synthetic */ String m(AttractionV2 attractionV2, Context context, boolean z10, Date date, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            date = new Date();
        }
        return l(attractionV2, context, z10, date);
    }

    public static final boolean n(AttractionV2 attractionV2) {
        C4448t.f(attractionV2, "<this>");
        AttractionConditionV7 attractionConditionV7In = attractionV2.In();
        String strIn = attractionConditionV7In != null ? attractionConditionV7In.In() : null;
        return !(strIn == null || s.i0(strIn));
    }

    public static final String o(AttractionV2 attractionV2, Context context) {
        C4448t.f(attractionV2, "<this>");
        C4448t.f(context, "context");
        String name = "";
        String name2 = "";
        for (Restriction restriction : C4423q.Y(attractionV2.Rn())) {
            if (restriction.Hn() == r0.UPPER_HEIGHT) {
                name = restriction.getName();
            }
            if (restriction.Hn() == r0.LOWER_HEIGHT) {
                name2 = restriction.getName();
            }
        }
        if (name.length() <= 0 && name2.length() <= 0) {
            return null;
        }
        List listN = C4423q.n(name2, name);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listN) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        String string = context.getString(R$string.label_fastpass_select_attraction_height_restriction_separator);
        C4448t.e(string, "getString(...)");
        return context.getString(R$string.label_fastpass_select_attraction_height_restriction, C4423q.v0(arrayList, string, null, null, 0, null, null, 62, null));
    }

    public static final AttractionConditionOperatingV5 p(AttractionConditionV7 attractionConditionV7, boolean z10, Date targetDate) {
        C4448t.f(attractionConditionV7, "<this>");
        C4448t.f(targetDate, "targetDate");
        Object next = null;
        if (!z10) {
            return null;
        }
        W<AttractionConditionOperatingV5> wKn = attractionConditionV7.Kn();
        ArrayList arrayList = new ArrayList();
        for (AttractionConditionOperatingV5 attractionConditionOperatingV5 : wKn) {
            AttractionConditionOperatingV5 attractionConditionOperatingV6 = attractionConditionOperatingV5;
            if (attractionConditionOperatingV6.Fn().after(targetDate) || (targetDate.after(attractionConditionOperatingV6.Ln()) && attractionConditionOperatingV6.Mn())) {
                arrayList.add(attractionConditionOperatingV5);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((AttractionConditionOperatingV5) obj).Gn() != L.CLOSE_NOTICE) {
                arrayList2.add(obj);
            }
        }
        Iterator it = arrayList2.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                Date dateLn = ((AttractionConditionOperatingV5) next).Ln();
                do {
                    Object next2 = it.next();
                    Date dateLn2 = ((AttractionConditionOperatingV5) next2).Ln();
                    if (dateLn.compareTo(dateLn2) > 0) {
                        next = next2;
                        dateLn = dateLn2;
                    }
                } while (it.hasNext());
            }
        }
        return (AttractionConditionOperatingV5) next;
    }

    public static /* synthetic */ AttractionConditionOperatingV5 q(AttractionConditionV7 attractionConditionV7, boolean z10, Date date, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            date = new Date();
        }
        return p(attractionConditionV7, z10, date);
    }

    public static final AttractionConditionOperatingV5 r(AttractionConditionV7 attractionConditionV7, boolean z10, Date targetDate) {
        C4448t.f(attractionConditionV7, "<this>");
        C4448t.f(targetDate, "targetDate");
        Object next = null;
        if (!z10) {
            return null;
        }
        W<AttractionConditionOperatingV5> wKn = attractionConditionV7.Kn();
        ArrayList arrayList = new ArrayList();
        for (AttractionConditionOperatingV5 attractionConditionOperatingV5 : wKn) {
            AttractionConditionOperatingV5 attractionConditionOperatingV6 = attractionConditionOperatingV5;
            if (attractionConditionOperatingV6.Fn().after(targetDate) || (targetDate.after(attractionConditionOperatingV6.Ln()) && attractionConditionOperatingV6.Mn())) {
                arrayList.add(attractionConditionOperatingV5);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                Date dateLn = ((AttractionConditionOperatingV5) next).Ln();
                do {
                    Object next2 = it.next();
                    Date dateLn2 = ((AttractionConditionOperatingV5) next2).Ln();
                    if (dateLn.compareTo(dateLn2) > 0) {
                        next = next2;
                        dateLn = dateLn2;
                    }
                } while (it.hasNext());
            }
        }
        return (AttractionConditionOperatingV5) next;
    }

    public static final String s(AttractionV2 attractionV2, Context context, boolean z10) {
        C4448t.f(attractionV2, "<this>");
        C4448t.f(context, "context");
        if (!attractionV2.Pn()) {
            return "";
        }
        if (attractionV2.Pn() && !z10) {
            String string = context.getString(R$string.label_premier_access_status);
            C4448t.e(string, "getString(...)");
            return string;
        }
        AttractionConditionV7 attractionConditionV7In = attractionV2.In();
        if (attractionConditionV7In == null) {
            return "";
        }
        EnumC1450k0 enumC1450k0Ln = attractionConditionV7In.Ln();
        int i10 = enumC1450k0Ln == null ? -1 : a.f60609d[enumC1450k0Ln.ordinal()];
        if (i10 == -1) {
            String string2 = context.getString(R$string.label_premier_access_status);
            C4448t.e(string2, "getString(...)");
            return string2;
        }
        if (i10 == 1) {
            String string3 = context.getString(R$string.label_fantasy_springs_premier_access_status_selling_text);
            C4448t.e(string3, "getString(...)");
            return string3;
        }
        if (i10 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        String string4 = context.getString(R$string.label_fantasy_springs_premier_access_status_not_selling_now_text);
        C4448t.e(string4, "getString(...)");
        return string4;
    }

    public static final String t(AttractionV2 attractionV2, Context context, boolean z10) {
        C4448t.f(attractionV2, "<this>");
        C4448t.f(context, "context");
        if (!attractionV2.Qn()) {
            return "";
        }
        if (attractionV2.Qn() && !z10) {
            String string = context.getString(R$string.label_priority_pass_coverage);
            C4448t.e(string, "getString(...)");
            return string;
        }
        AttractionConditionV7 attractionConditionV7In = attractionV2.In();
        if (attractionConditionV7In == null) {
            return "";
        }
        EnumC1452l0 enumC1452l0Nn = attractionConditionV7In.Nn();
        int i10 = enumC1452l0Nn == null ? -1 : a.f60608c[enumC1452l0Nn.ordinal()];
        if (i10 == -1) {
            String string2 = context.getString(R$string.label_priority_pass_coverage);
            C4448t.e(string2, "getString(...)");
            return string2;
        }
        if (i10 == 1) {
            String string3 = context.getString(R$string.label_priority_pass_ticketing);
            C4448t.e(string3, "getString(...)");
            return string3;
        }
        if (i10 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        String string4 = context.getString(R$string.label_priority_pass_not_ticketing_now);
        C4448t.e(string4, "getString(...)");
        return string4;
    }

    public static final String u(AttractionV2 attractionV2) {
        C4448t.f(attractionV2, "<this>");
        return C4423q.v0(m.Q(m.I(m.N(C4423q.Y(attractionV2.Rn()), new d()), new l() { // from class: xa.b
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C5711c.b((Restriction) obj);
            }
        })), "\n", null, null, 0, null, null, 62, null);
    }

    public static final String v(AttractionV2 attractionV2, Context context) {
        C4448t.f(attractionV2, "<this>");
        C4448t.f(context, "context");
        Integer numB4 = attractionV2.B4();
        if (numB4 == null) {
            return null;
        }
        return context.getString(R$string.label_fastpass_select_show_running_time_message, Integer.valueOf(numB4.intValue()));
    }

    public static final String w(AttractionV2 attractionV2, Context context, boolean z10) {
        String strGn;
        CameramanConditionV2 cameramanConditionV2Fn;
        C4448t.f(attractionV2, "<this>");
        C4448t.f(context, "context");
        if (!z10) {
            String string = context.getString(R$string.label_snap_photo_status_available);
            C4448t.c(string);
            return string;
        }
        AttractionConditionV7 attractionConditionV7In = attractionV2.In();
        CameramanOperatingV2 cameramanOperatingV2B = (attractionConditionV7In == null || (cameramanConditionV2Fn = attractionConditionV7In.Fn()) == null) ? null : C5717f.b(cameramanConditionV2Fn, z10, null, 2, null);
        if (cameramanOperatingV2B != null && (strGn = cameramanOperatingV2B.Gn()) != null) {
            String str = s.i0(strGn) ? null : strGn;
            if (str != null) {
                return str;
            }
        }
        String string2 = context.getString(R$string.label_snap_photo_status_suspended);
        C4448t.e(string2, "getString(...)");
        return string2;
    }

    public static final String x(AttractionV2 attractionV2, Context context, boolean z10) {
        C4448t.f(attractionV2, "<this>");
        C4448t.f(context, "context");
        if (!attractionV2.Tn()) {
            return "";
        }
        if (attractionV2.Tn() && !z10) {
            String string = context.getString(R$string.label_target);
            C4448t.e(string, "getString(...)");
            return string;
        }
        AttractionConditionV7 attractionConditionV7In = attractionV2.In();
        if (attractionConditionV7In == null) {
            return "";
        }
        D0 d0Pn = attractionConditionV7In.Pn();
        int i10 = d0Pn == null ? -1 : a.f60607b[d0Pn.ordinal()];
        if (i10 == -1) {
            String string2 = context.getString(R$string.label_target);
            C4448t.e(string2, "getString(...)");
            return string2;
        }
        if (i10 == 1) {
            String string3 = context.getString(R$string.label_fast_pass_ticketing);
            C4448t.e(string3, "getString(...)");
            return string3;
        }
        if (i10 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        String string4 = context.getString(R$string.label_fast_pass_not_ticketing_now);
        C4448t.e(string4, "getString(...)");
        return string4;
    }

    public static final String y(AttractionConditionV7 attractionConditionV7, Context context) {
        C4448t.f(attractionConditionV7, "<this>");
        C4448t.f(context, "context");
        E0 e0Sn = attractionConditionV7.Sn();
        int i10 = e0Sn == null ? -1 : a.f60606a[e0Sn.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                return null;
            }
            return context.getString(R$string.label_card_stand_by_time_fixed_at_attraction);
        }
        Integer numRn = attractionConditionV7.Rn();
        if (numRn != null) {
            return context.getString(R$string.label_fastpass_select_attraction_waiting_time, Integer.valueOf(numRn.intValue()));
        }
        return null;
    }

    public static final Integer z(AttractionV2 attractionV2, boolean z10, Date targetDate) {
        C4448t.f(attractionV2, "<this>");
        C4448t.f(targetDate, "targetDate");
        AttractionConditionV7 attractionConditionV7In = attractionV2.In();
        if (attractionConditionV7In != null) {
            AttractionConditionOperatingV5 attractionConditionOperatingV5P = p(attractionConditionV7In, z10, targetDate);
            if ((attractionConditionOperatingV5P != null ? attractionConditionOperatingV5P.Gn() : null) == L.OPEN_NOTICE && attractionConditionV7In.Sn() == E0.NORMAL) {
                return attractionConditionV7In.Rn();
            }
        }
        return null;
    }
}

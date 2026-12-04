package jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring;

import O7.l;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.NoWhenBranchMatchedException;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'h' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: CategoryType.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0015\b\u0086\u0081\u0002\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB;\b\u0002\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\u000f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u000e\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000b\u001a\u0004\b\u0012\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u000b\u001a\u0004\b\u0014\u0010\rj\u0002\b\u0012j\u0002\b\u0016j\u0002\b\u000fj\u0002\b\u0014j\u0002\b\f¨\u0006\u0017"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "", "", "standbyPassCategory", "premierAccessCategory", "cta", "iconRes", "selectedIconRes", "<init>", "(Ljava/lang/String;IIIIII)V", "a", "I", "k", "()I", "b", "i", "c", "d", "g", "e", "j", "f", "h", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final b g = new b("ATTRACTION", 0, R.string.label_category_standby_pass_attraction, R.string.label_category_attraction, R.drawable.ic_lv_1_img_category_attraction, R.drawable.icon_attraction_01, R.drawable.icon_attraction_02);
    public static final b h;
    public static final b i;
    public static final b j;
    public static final b k;
    private static final /* synthetic */ b[] l;
    private static final /* synthetic */ Ea.a m;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int standbyPassCategory;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int premierAccessCategory;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int cta;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final int iconRes;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final int selectedIconRes;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CategoryType.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\u0007J\u0013\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\t\u0010\u0007J\u0013\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\n\u0010\u0007J\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b$a;", "", "<init>", "()V", "", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "f", "()Ljava/util/List;", "c", "d", "e", "categoryType", "LO7/l;", "a", "(Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;)LO7/l;", "facilityCategory", "b", "(LO7/l;)Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CategoryType.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public /* synthetic */ class C0112a {
            public static final /* synthetic */ int[] a;
            public static final /* synthetic */ int[] b;

            static {
                int[] iArr = new int[b.values().length];
                try {
                    iArr[b.g.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[b.h.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[b.i.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[b.j.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[b.k.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                a = iArr;
                int[] iArr2 = new int[l.values().length];
                try {
                    iArr2[l.b.ordinal()] = 1;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr2[l.d.ordinal()] = 2;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr2[l.e.ordinal()] = 3;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr2[l.f.ordinal()] = 4;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr2[l.c.ordinal()] = 5;
                } catch (NoSuchFieldError unused10) {
                }
                b = iArr2;
            }
        }

        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public final l a(b categoryType) {
            C1346t.f(categoryType, "categoryType");
            int i = C0112a.a[categoryType.ordinal()];
            if (i == 1) {
                return l.b;
            }
            if (i == 2) {
                return l.d;
            }
            if (i == 3) {
                return l.e;
            }
            if (i == 4) {
                return l.f;
            }
            if (i == 5) {
                return l.c;
            }
            throw new NoWhenBranchMatchedException();
        }

        public final b b(l facilityCategory) {
            int i = facilityCategory == null ? -1 : C0112a.b[facilityCategory.ordinal()];
            if (i == 1) {
                return b.g;
            }
            if (i == 2) {
                return b.h;
            }
            if (i == 3) {
                return b.i;
            }
            if (i == 4) {
                return b.j;
            }
            if (i != 5) {
                return null;
            }
            return b.k;
        }

        public final List<b> c() {
            return C1321q.n(b.h, b.k);
        }

        public final List<b> d() {
            return C1321q.n(b.g, b.k);
        }

        public final List<b> e() {
            return C1321q.e(b.g);
        }

        public final List<b> f() {
            return v8.b.a.f() ? C1321q.n(b.g, b.i, b.j) : C1321q.n(b.i, b.j);
        }

        private Companion() {
        }
    }

    static {
        int i2 = R.string.label_category_greeting;
        h = new b("GREETING", 1, i2, i2, R.drawable.ic_lv_1_img_category_greeting, R.drawable.icon_character_greeting_01, R.drawable.icon_character_greeting_02);
        int i3 = R.string.label_category_shop;
        i = new b("SHOP", 2, i3, i3, R.drawable.ic_lv_1_img_category_shop, R.drawable.icon_shopping_01, R.drawable.icon_shopping_04);
        int i4 = R.string.label_category_restaurant;
        j = new b("RESTAURANT", 3, i4, i4, R.drawable.ic_lv_1_img_category_restaurant, R.drawable.icon_eating_01, R.drawable.icon_eating_03);
        k = new b("SHOW", 4, R.string.label_category_show, R.string.label_category_entertainment, R.drawable.ic_lv_1_img_category_show, R.drawable.icon_showparade_01, R.drawable.icon_showparade_02);
        b[] bVarArrA = a();
        l = bVarArrA;
        m = Ea.b.a(bVarArrA);
        INSTANCE = new Companion(null);
    }

    private b(String str, int i2, int i3, int i4, int i5, int i6, int i7) {
        super(str, i2);
        this.standbyPassCategory = i3;
        this.premierAccessCategory = i4;
        this.cta = i5;
        this.iconRes = i6;
        this.selectedIconRes = i7;
    }

    private static final /* synthetic */ b[] a() {
        return new b[]{g, h, i, j, k};
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) l.clone();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getCta() {
        return this.cta;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getIconRes() {
        return this.iconRes;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final int getPremierAccessCategory() {
        return this.premierAccessCategory;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final int getSelectedIconRes() {
        return this.selectedIconRes;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final int getStandbyPassCategory() {
        return this.standbyPassCategory;
    }
}

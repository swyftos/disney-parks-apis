package jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring;

import L7.EnumC1451l;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.R$string;
import p144kotlin.Metadata;
import p144kotlin.NoWhenBranchMatchedException;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0015\b\u0086\u0081\u0002\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB;\b\u0002\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\u000f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u000e\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000b\u001a\u0004\b\u0012\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u000b\u001a\u0004\b\u0014\u0010\rj\u0002\b\u0012j\u0002\b\u0016j\u0002\b\u000fj\u0002\b\u0014j\u0002\b\f¨\u0006\u0017"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "", "", "standbyPassCategory", "premierAccessCategory", "cta", "iconRes", "selectedIconRes", "<init>", "(Ljava/lang/String;IIIIII)V", "a", "I", "k", "()I", "b", "i", "c", "d", "g", "e", "j", "f", "h", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final b f44173g = new b("ATTRACTION", 0, R$string.label_category_standby_pass_attraction, R$string.label_category_attraction, R$drawable.ic_lv_1_img_category_attraction, R$drawable.icon_attraction_01, R$drawable.icon_attraction_02);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final b f44174h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final b f44175i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final b f44176j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final b f44177k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final /* synthetic */ b[] f44178l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final /* synthetic */ Ea.a f44179m;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int standbyPassCategory;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int premierAccessCategory;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int cta;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int iconRes;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final int selectedIconRes;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CategoryType.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\u0007J\u0013\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\t\u0010\u0007J\u0013\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\n\u0010\u0007J\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b$a;", "", "<init>", "()V", "", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "f", "()Ljava/util/List;", "c", "d", "e", "categoryType", "LL7/l;", "a", "(Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;)LL7/l;", "facilityCategory", "b", "(LL7/l;)Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CategoryType.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class C0381a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f44185a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final /* synthetic */ int[] f44186b;

            static {
                int[] iArr = new int[b.values().length];
                try {
                    iArr[b.f44173g.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[b.f44174h.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[b.f44175i.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[b.f44176j.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[b.f44177k.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                f44185a = iArr;
                int[] iArr2 = new int[EnumC1451l.values().length];
                try {
                    iArr2[EnumC1451l.ATTRACTION.ordinal()] = 1;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr2[EnumC1451l.GREETING.ordinal()] = 2;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr2[EnumC1451l.SHOP.ordinal()] = 3;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr2[EnumC1451l.RESTAURANT.ordinal()] = 4;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr2[EnumC1451l.ENTERTAINMENT.ordinal()] = 5;
                } catch (NoSuchFieldError unused10) {
                }
                f44186b = iArr2;
            }
        }

        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final EnumC1451l a(b categoryType) {
            C4448t.f(categoryType, "categoryType");
            int i10 = C0381a.f44185a[categoryType.ordinal()];
            if (i10 == 1) {
                return EnumC1451l.ATTRACTION;
            }
            if (i10 == 2) {
                return EnumC1451l.GREETING;
            }
            if (i10 == 3) {
                return EnumC1451l.SHOP;
            }
            if (i10 == 4) {
                return EnumC1451l.RESTAURANT;
            }
            if (i10 == 5) {
                return EnumC1451l.ENTERTAINMENT;
            }
            throw new NoWhenBranchMatchedException();
        }

        public final b b(EnumC1451l facilityCategory) {
            int i10 = facilityCategory == null ? -1 : C0381a.f44186b[facilityCategory.ordinal()];
            if (i10 == 1) {
                return b.f44173g;
            }
            if (i10 == 2) {
                return b.f44174h;
            }
            if (i10 == 3) {
                return b.f44175i;
            }
            if (i10 == 4) {
                return b.f44176j;
            }
            if (i10 != 5) {
                return null;
            }
            return b.f44177k;
        }

        public final List<b> c() {
            return C4423q.n(b.f44174h, b.f44177k);
        }

        public final List<b> d() {
            return C4423q.n(b.f44173g, b.f44177k);
        }

        public final List<b> e() {
            return C4423q.e(b.f44173g);
        }

        public final List<b> f() {
            return p230r7.c.f51053a.b() ? C4423q.n(b.f44173g, b.f44175i, b.f44176j) : C4423q.n(b.f44175i, b.f44176j);
        }

        private Companion() {
        }
    }

    static {
        int i10 = R$string.label_category_greeting;
        f44174h = new b("GREETING", 1, i10, i10, R$drawable.ic_lv_1_img_category_greeting, R$drawable.icon_character_greeting_01, R$drawable.icon_character_greeting_02);
        int i11 = R$string.label_category_shop;
        f44175i = new b("SHOP", 2, i11, i11, R$drawable.ic_lv_1_img_category_shop, R$drawable.icon_shopping_01, R$drawable.icon_shopping_04);
        int i12 = R$string.label_category_restaurant;
        f44176j = new b("RESTAURANT", 3, i12, i12, R$drawable.ic_lv_1_img_category_restaurant, R$drawable.icon_eating_01, R$drawable.icon_eating_03);
        f44177k = new b("SHOW", 4, R$string.label_category_show, R$string.label_category_entertainment, R$drawable.ic_lv_1_img_category_show, R$drawable.icon_showparade_01, R$drawable.icon_showparade_02);
        b[] bVarArrA = a();
        f44178l = bVarArrA;
        f44179m = Ea.b.a(bVarArrA);
        INSTANCE = new Companion(null);
    }

    private b(String str, int i10, int i11, int i12, int i13, int i14, int i15) {
        super(str, i10);
        this.standbyPassCategory = i11;
        this.premierAccessCategory = i12;
        this.cta = i13;
        this.iconRes = i14;
        this.selectedIconRes = i15;
    }

    private static final /* synthetic */ b[] a() {
        return new b[]{f44173g, f44174h, f44175i, f44176j, f44177k};
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f44178l.clone();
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

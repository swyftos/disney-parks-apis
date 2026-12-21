package p246sa;

import Ea.a;
import Ea.b;
import L7.EnumC1451l;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$drawable;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'c' uses external variables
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
/* JADX INFO: compiled from: Tab.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B!\b\u0002\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u000b¨\u0006\u0014"}, d2 = {"Lsa/h;", "", "", "LL7/l;", "facilityCategoryList", "", "background", "<init>", "(Ljava/lang/String;ILjava/util/List;I)V", "a", "Ljava/util/List;", "g", "()Ljava/util/List;", "b", "I", "()I", "c", "d", "e", "f", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h f51666c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final h f51667d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final h f51668e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final h f51669f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final h f51670g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ h[] f51671h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final /* synthetic */ a f51672i;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final List<EnumC1451l> facilityCategoryList;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int background;

    static {
        EnumC1451l enumC1451l = EnumC1451l.ATTRACTION;
        EnumC1451l enumC1451l2 = EnumC1451l.ENTERTAINMENT;
        EnumC1451l enumC1451l3 = EnumC1451l.GREETING;
        f51666c = new h("MY", 0, C4423q.n(enumC1451l, enumC1451l2, enumC1451l3), R$drawable.background_tab_my);
        f51667d = new h("PLAY", 1, C4423q.n(enumC1451l, enumC1451l2, enumC1451l3), R$drawable.background_tab_play);
        f51668e = new h("EAT", 2, C4423q.e(EnumC1451l.RESTAURANT), R$drawable.background_tab_eat);
        f51669f = new h("BUY", 3, C4423q.e(EnumC1451l.SHOP), R$drawable.background_tab_buy);
        f51670g = new h("OTHERS", 4, C4423q.e(EnumC1451l.SERVICE_SPOT), R$drawable.background_tab_others);
        h[] hVarArrA = a();
        f51671h = hVarArrA;
        f51672i = b.a(hVarArrA);
    }

    private h(String str, int i10, List list, int i11) {
        super(str, i10);
        this.facilityCategoryList = list;
        this.background = i11;
    }

    private static final /* synthetic */ h[] a() {
        return new h[]{f51666c, f51667d, f51668e, f51669f, f51670g};
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) f51671h.clone();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getBackground() {
        return this.background;
    }

    public final List<EnumC1451l> g() {
        return this.facilityCategoryList;
    }
}

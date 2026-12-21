package p246sa;

import Ea.a;
import Ea.b;
import java.util.ArrayList;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$string;
import p075f8.OpenState;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'f' uses external variables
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
/* JADX INFO: compiled from: SortType.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0086\u0081\u0002\u0018\u0000 \u00192\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB1\b\u0002\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0010\u0010\u0016R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\u0016j\u0002\b\u001aj\u0002\b\u000ej\u0002\b\u001bj\u0002\b\u0018¨\u0006\u001c"}, d2 = {"Lsa/g;", "", "", "labelId", "", "Lsa/h;", "tabs", "", "inParkOnly", "parkOpenOnly", "<init>", "(Ljava/lang/String;IILjava/util/List;ZZ)V", "a", "I", "g", "()I", "b", "Ljava/util/List;", "j", "()Ljava/util/List;", "c", "Z", "()Z", "d", "i", "e", "f", "h", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class g {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final g f51656f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final g f51657g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final g f51658h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final g f51659i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final /* synthetic */ g[] f51660j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final /* synthetic */ a f51661k;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int labelId;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final List<h> tabs;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final boolean inParkOnly;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final boolean parkOpenOnly;

    /* JADX INFO: renamed from: sa.g$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SortType.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lsa/g$a;", "", "<init>", "()V", "Lsa/h;", "tab", "", "isInPark", "Lf8/a;", "openState", "", "Lsa/g;", "a", "(Lsa/h;ZLf8/a;)Ljava/util/List;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final List<g> a(h tab, boolean isInPark, OpenState openState) {
            C4448t.f(tab, "tab");
            C4448t.f(openState, "openState");
            g[] gVarArrValues = g.values();
            ArrayList arrayList = new ArrayList();
            for (g gVar : gVarArrValues) {
                if (gVar.j().contains(tab) && ((!gVar.getInParkOnly() || isInPark) && (!gVar.getParkOpenOnly() || openState.c()))) {
                    arrayList.add(gVar);
                }
            }
            return arrayList;
        }

        private Companion() {
        }
    }

    static {
        int i10 = R$string.label_sort_area;
        h hVar = h.f51666c;
        h hVar2 = h.f51667d;
        h hVar3 = h.f51668e;
        h hVar4 = h.f51669f;
        h hVar5 = h.f51670g;
        f51656f = new g("AREA", 0, i10, C4423q.n(hVar, hVar2, hVar3, hVar4, hVar5), false, false);
        f51657g = new g("STAND_BY_TIME", 1, R$string.label_sort_stand_by_time, C4423q.n(hVar, hVar2, hVar3), false, true);
        f51658h = new g("NAME", 2, R$string.label_sort_name, C4423q.n(hVar, hVar2, hVar3, hVar4, hVar5), false, false);
        f51659i = new g("NEAR", 3, R$string.label_sort_near, C4423q.n(hVar, hVar2, hVar3, hVar4, hVar5), true, false);
        g[] gVarArrA = a();
        f51660j = gVarArrA;
        f51661k = b.a(gVarArrA);
        INSTANCE = new Companion(null);
    }

    private g(String str, int i10, int i11, List list, boolean z10, boolean z11) {
        super(str, i10);
        this.labelId = i11;
        this.tabs = list;
        this.inParkOnly = z10;
        this.parkOpenOnly = z11;
    }

    private static final /* synthetic */ g[] a() {
        return new g[]{f51656f, f51657g, f51658h, f51659i};
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) f51660j.clone();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getInParkOnly() {
        return this.inParkOnly;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getLabelId() {
        return this.labelId;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final boolean getParkOpenOnly() {
        return this.parkOpenOnly;
    }

    public final List<h> j() {
        return this.tabs;
    }
}

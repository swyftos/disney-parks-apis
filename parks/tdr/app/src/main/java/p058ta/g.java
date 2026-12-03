package p058ta;

import Ea.a;
import Ea.b;
import java.util.ArrayList;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0086\u0081\u0002\u0018\u0000 \u00192\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB1\b\u0002\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0010\u0010\u0016R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\u0016j\u0002\b\u001aj\u0002\b\u000ej\u0002\b\u001bj\u0002\b\u0018¨\u0006\u001c"}, d2 = {"Lta/g;", "", "", "labelId", "", "Lta/h;", "tabs", "", "inParkOnly", "parkOpenOnly", "<init>", "(Ljava/lang/String;IILjava/util/List;ZZ)V", "a", "I", "g", "()I", "b", "Ljava/util/List;", "j", "()Ljava/util/List;", "c", "Z", "()Z", "d", "i", "e", "f", "h", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class g {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final g f;
    public static final g g;
    public static final g h;
    public static final g i;
    private static final /* synthetic */ g[] j;
    private static final /* synthetic */ a k;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int labelId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final List<h> tabs;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final boolean inParkOnly;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final boolean parkOpenOnly;

    /* JADX INFO: renamed from: ta.g$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SortType.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lta/g$a;", "", "<init>", "()V", "Lta/h;", "tab", "", "isInPark", "Lg8/a;", "openState", "", "Lta/g;", "a", "(Lta/h;ZLg8/a;)Ljava/util/List;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public final List<g> a(h tab, boolean isInPark, g8.a openState) {
            C1346t.f(tab, "tab");
            C1346t.f(openState, "openState");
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
        int i2 = R.string.label_sort_area;
        h hVar = h.c;
        h hVar2 = h.d;
        h hVar3 = h.e;
        h hVar4 = h.f;
        h hVar5 = h.g;
        f = new g("AREA", 0, i2, C1321q.n(hVar, hVar2, hVar3, hVar4, hVar5), false, false);
        g = new g("STAND_BY_TIME", 1, R.string.label_sort_stand_by_time, C1321q.n(hVar, hVar2, hVar3), false, true);
        h = new g("NAME", 2, R.string.label_sort_name, C1321q.n(hVar, hVar2, hVar3, hVar4, hVar5), false, false);
        i = new g("NEAR", 3, R.string.label_sort_near, C1321q.n(hVar, hVar2, hVar3, hVar4, hVar5), true, false);
        g[] gVarArrA = a();
        j = gVarArrA;
        k = b.a(gVarArrA);
        INSTANCE = new Companion(null);
    }

    private g(String str, int i2, int i3, List list, boolean z, boolean z2) {
        super(str, i2);
        this.labelId = i3;
        this.tabs = list;
        this.inParkOnly = z;
        this.parkOpenOnly = z2;
    }

    private static final /* synthetic */ g[] a() {
        return new g[]{f, g, h, i};
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) j.clone();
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

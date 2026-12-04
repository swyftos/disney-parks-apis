package p058ta;

import Ea.a;
import Ea.b;
import O7.l;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;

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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B!\b\u0002\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u000b¨\u0006\u0014"}, d2 = {"Lta/h;", "", "", "LO7/l;", "facilityCategoryList", "", "background", "<init>", "(Ljava/lang/String;ILjava/util/List;I)V", "a", "Ljava/util/List;", "g", "()Ljava/util/List;", "b", "I", "()I", "c", "d", "e", "f", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class h {
    public static final h c;
    public static final h d;
    public static final h e;
    public static final h f;
    public static final h g;
    private static final /* synthetic */ h[] h;
    private static final /* synthetic */ a i;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final List<l> facilityCategoryList;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int background;

    static {
        l lVar = l.b;
        l lVar2 = l.c;
        l lVar3 = l.d;
        c = new h("MY", 0, C1321q.n(lVar, lVar2, lVar3), R.drawable.background_tab_my);
        d = new h("PLAY", 1, C1321q.n(lVar, lVar2, lVar3), R.drawable.background_tab_play);
        e = new h("EAT", 2, C1321q.e(l.f), R.drawable.background_tab_eat);
        f = new h("BUY", 3, C1321q.e(l.e), R.drawable.background_tab_buy);
        g = new h("OTHERS", 4, C1321q.e(l.g), R.drawable.background_tab_others);
        h[] hVarArrA = a();
        h = hVarArrA;
        i = b.a(hVarArrA);
    }

    private h(String str, int i2, List list, int i3) {
        super(str, i2);
        this.facilityCategoryList = list;
        this.background = i3;
    }

    private static final /* synthetic */ h[] a() {
        return new h[]{c, d, e, f, g};
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) h.clone();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getBackground() {
        return this.background;
    }

    public final List<l> g() {
        return this.facilityCategoryList;
    }
}

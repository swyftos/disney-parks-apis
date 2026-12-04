package p014f9;

import Ka.l;
import Ka.p;
import U7.C1959z;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import androidx.viewpager.widget.a;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import n0.J;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;

/* JADX INFO: compiled from: FastPassInfoPagerAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001\u0017B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010#\u001a\u0004\b\u0005\u0010$R(\u0010*\u001a\u0004\u0018\u00010%2\b\u0010&\u001a\u0004\u0018\u00010%8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\u0019\u0010'\"\u0004\b(\u0010)R.\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00160+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R4\u0010<\u001a\u0014\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020\u0016038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;¨\u0006="}, d2 = {"Lf9/y;", "Landroidx/viewpager/widget/a;", "Landroid/content/Context;", "context", "", "isInPark", "<init>", "(Landroid/content/Context;Z)V", "Landroid/view/ViewGroup;", "container", "", "position", "", "h", "(Landroid/view/ViewGroup;I)Ljava/lang/Object;", "Landroid/view/View;", "view", "object", "i", "(Landroid/view/View;Ljava/lang/Object;)Z", "d", "()I", "Lza/G;", "a", "(Landroid/view/ViewGroup;ILjava/lang/Object;)V", "e", "(Ljava/lang/Object;)I", "LU7/c;", "fastPassInfo", "x", "(LU7/c;)V", "c", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Z", "()Z", "Lf9/y$a;", "value", "Lf9/y$a;", "y", "(Lf9/y$a;)V", "fastPassInfoPagerData", "Lkotlin/Function1;", "f", "LKa/l;", "getOnPreDrawInfoContainer", "()LKa/l;", "A", "(LKa/l;)V", "onPreDrawInfoContainer", "Lkotlin/Function2;", "", "Ljava/util/Date;", "g", "LKa/p;", "getOnClickMultiAssignListener", "()LKa/p;", "z", "(LKa/p;)V", "onClickMultiAssignListener", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class y extends a {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final boolean isInPark;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private FastPassInfoPagerData fastPassInfoPagerData;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private l<? super View, G> onPreDrawInfoContainer;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private p<? super String, ? super Date, G> onClickMultiAssignListener;

    /* JADX INFO: renamed from: f9.y$a, reason: from toString */
    /* JADX INFO: compiled from: FastPassInfoPagerAdapter.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, d2 = {"Lf9/y$a;", "", "LU7/c;", "fastPassInfo", "", "LP7/b;", "entitlements", "<init>", "(LU7/c;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LU7/c;", "b", "()LU7/c;", "Ljava/util/List;", "()Ljava/util/List;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class FastPassInfoPagerData {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final U7.c fastPassInfo;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final List<P7.b> entitlements;

        public FastPassInfoPagerData(U7.c fastPassInfo, List<? extends P7.b> entitlements) {
            C1346t.f(fastPassInfo, "fastPassInfo");
            C1346t.f(entitlements, "entitlements");
            this.fastPassInfo = fastPassInfo;
            this.entitlements = entitlements;
        }

        public final List<P7.b> a() {
            return this.entitlements;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final U7.c getFastPassInfo() {
            return this.fastPassInfo;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FastPassInfoPagerData)) {
                return false;
            }
            FastPassInfoPagerData fastPassInfoPagerData = (FastPassInfoPagerData) other;
            return C1346t.a(this.fastPassInfo, fastPassInfoPagerData.fastPassInfo) && C1346t.a(this.entitlements, fastPassInfoPagerData.entitlements);
        }

        public int hashCode() {
            return (this.fastPassInfo.hashCode() * 31) + this.entitlements.hashCode();
        }

        public String toString() {
            return "FastPassInfoPagerData(fastPassInfo=" + this.fastPassInfo + ", entitlements=" + this.entitlements + ")";
        }
    }

    /* JADX INFO: compiled from: View.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lza/G;", "run", "()V", "<anonymous>"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    public static final class b implements Runnable {
        final /* synthetic */ l a;
        final /* synthetic */ View b;

        public b(l lVar, View view) {
            this.a = lVar;
            this.b = view;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.invoke(this.b);
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return Ba.a.d(((P7.b) t).eh(), ((P7.b) t2).eh());
        }
    }

    public y(Context context, boolean z) {
        C1346t.f(context, "context");
        this.context = context;
        this.isInPark = z;
        this.onPreDrawInfoContainer = new l() { // from class: f9.w
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return y.w((View) obj);
            }
        };
        this.onClickMultiAssignListener = new p() { // from class: f9.x
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return y.v((String) obj, (Date) obj2);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G v(String str, Date date) {
        C1346t.f(str, "<unused var>");
        C1346t.f(date, "<unused var>");
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G w(View it) {
        C1346t.f(it, "it");
        return G.a;
    }

    private final void y(FastPassInfoPagerData fastPassInfoPagerData) {
        if (C1346t.a(this.fastPassInfoPagerData, fastPassInfoPagerData)) {
            return;
        }
        this.fastPassInfoPagerData = fastPassInfoPagerData;
        j();
    }

    public final void A(l<? super View, G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.onPreDrawInfoContainer = lVar;
    }

    public void a(ViewGroup container, int position, Object view) {
        C1346t.f(container, "container");
        C1346t.f(view, "view");
        container.removeView((View) view);
    }

    public int d() {
        List<P7.b> listA;
        FastPassInfoPagerData fastPassInfoPagerData = this.fastPassInfoPagerData;
        if (fastPassInfoPagerData == null || (listA = fastPassInfoPagerData.a()) == null) {
            return 0;
        }
        return listA.size();
    }

    public int e(Object object) {
        C1346t.f(object, "object");
        return -2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.View, f9.C, java.lang.Object] */
    public Object h(ViewGroup container, int position) {
        C1346t.f(container, "container");
        ?? c2 = new C(this.context, null, 0, 6, null);
        CardView infoContainer = c2.getInfoContainer();
        J.a(infoContainer, new b(this.onPreDrawInfoContainer, infoContainer));
        c2.setOnClickMultiAssignListener(this.onClickMultiAssignListener);
        FastPassInfoPagerData fastPassInfoPagerData = this.fastPassInfoPagerData;
        if (fastPassInfoPagerData != null) {
            c2.K(fastPassInfoPagerData.getFastPassInfo(), fastPassInfoPagerData.a().get(position), this.isInPark);
        }
        container.addView(c2);
        return c2;
    }

    public boolean i(View view, Object object) {
        C1346t.f(view, "view");
        C1346t.f(object, "object");
        return C1346t.a(view, object);
    }

    public final void x(U7.c fastPassInfo) {
        C1346t.f(fastPassInfo, "fastPassInfo");
        List listT0 = C1321q.T0(C1959z.b(fastPassInfo), new c());
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listT0) {
            if (hashSet.add(((P7.b) obj).eh())) {
                arrayList.add(obj);
            }
        }
        y(new FastPassInfoPagerData(fastPassInfo, arrayList));
    }

    public final void z(p<? super String, ? super Date, G> pVar) {
        C1346t.f(pVar, "<set-?>");
        this.onClickMultiAssignListener = pVar;
    }
}

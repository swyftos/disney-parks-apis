package p063e9;

import Ka.l;
import Ka.p;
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
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p159m0.J;
import p311xa.A;
import p337za.G;

/* JADX INFO: compiled from: FastPassInfoPagerAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001\u0017B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010#\u001a\u0004\b\u0005\u0010$R(\u0010*\u001a\u0004\u0018\u00010%2\b\u0010&\u001a\u0004\u0018\u00010%8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\u0019\u0010'\"\u0004\b(\u0010)R.\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00160+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R4\u0010<\u001a\u0014\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020\u0016038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;¨\u0006="}, d2 = {"Le9/y;", "Landroidx/viewpager/widget/a;", "Landroid/content/Context;", "context", "", "isInPark", "<init>", "(Landroid/content/Context;Z)V", "Landroid/view/ViewGroup;", "container", "", "position", "", "h", "(Landroid/view/ViewGroup;I)Ljava/lang/Object;", "Landroid/view/View;", "view", "object", "i", "(Landroid/view/View;Ljava/lang/Object;)Z", "d", "()I", "Lza/G;", "a", "(Landroid/view/ViewGroup;ILjava/lang/Object;)V", "e", "(Ljava/lang/Object;)I", "LR7/c;", "fastPassInfo", "x", "(LR7/c;)V", "c", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Z", "()Z", "Le9/y$a;", "value", "Le9/y$a;", "y", "(Le9/y$a;)V", "fastPassInfoPagerData", "Lkotlin/Function1;", "f", "LKa/l;", "getOnPreDrawInfoContainer", "()LKa/l;", "A", "(LKa/l;)V", "onPreDrawInfoContainer", "Lkotlin/Function2;", "", "Ljava/util/Date;", "g", "LKa/p;", "getOnClickMultiAssignListener", "()LKa/p;", "z", "(LKa/p;)V", "onClickMultiAssignListener", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class y extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final boolean isInPark;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private FastPassInfoPagerData fastPassInfoPagerData;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private l<? super View, G> onPreDrawInfoContainer;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private p<? super String, ? super Date, G> onClickMultiAssignListener;

    /* JADX INFO: renamed from: e9.y$a, reason: from toString */
    /* JADX INFO: compiled from: FastPassInfoPagerAdapter.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, d2 = {"Le9/y$a;", "", "LR7/c;", "fastPassInfo", "", "LM7/b;", "entitlements", "<init>", "(LR7/c;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LR7/c;", "b", "()LR7/c;", "Ljava/util/List;", "()Ljava/util/List;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class FastPassInfoPagerData {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final R7.c fastPassInfo;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final List<M7.b> entitlements;

        /* JADX WARN: Multi-variable type inference failed */
        public FastPassInfoPagerData(R7.c fastPassInfo, List<? extends M7.b> entitlements) {
            C4448t.f(fastPassInfo, "fastPassInfo");
            C4448t.f(entitlements, "entitlements");
            this.fastPassInfo = fastPassInfo;
            this.entitlements = entitlements;
        }

        public final List<M7.b> a() {
            return this.entitlements;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final R7.c getFastPassInfo() {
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
            return C4448t.a(this.fastPassInfo, fastPassInfoPagerData.fastPassInfo) && C4448t.a(this.entitlements, fastPassInfoPagerData.entitlements);
        }

        public int hashCode() {
            return (this.fastPassInfo.hashCode() * 31) + this.entitlements.hashCode();
        }

        public String toString() {
            return "FastPassInfoPagerData(fastPassInfo=" + this.fastPassInfo + ", entitlements=" + this.entitlements + ")";
        }
    }

    /* JADX INFO: compiled from: View.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lza/G;", "run", "()V", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    public static final class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ l f33147a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f33148b;

        public b(l lVar, View view) {
            this.f33147a = lVar;
            this.f33148b = view;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f33147a.invoke(this.f33148b);
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return Ba.a.d(((M7.b) t10).getTicketNo(), ((M7.b) t11).getTicketNo());
        }
    }

    public y(Context context, boolean z10) {
        C4448t.f(context, "context");
        this.context = context;
        this.isInPark = z10;
        this.onPreDrawInfoContainer = new l() { // from class: e9.w
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return y.w((View) obj);
            }
        };
        this.onClickMultiAssignListener = new p() { // from class: e9.x
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return y.v((String) obj, (Date) obj2);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G v(String str, Date date) {
        C4448t.f(str, "<unused var>");
        C4448t.f(date, "<unused var>");
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G w(View it) {
        C4448t.f(it, "it");
        return G.f62060a;
    }

    private final void y(FastPassInfoPagerData fastPassInfoPagerData) {
        if (C4448t.a(this.fastPassInfoPagerData, fastPassInfoPagerData)) {
            return;
        }
        this.fastPassInfoPagerData = fastPassInfoPagerData;
        j();
    }

    public final void A(l<? super View, G> lVar) {
        C4448t.f(lVar, "<set-?>");
        this.onPreDrawInfoContainer = lVar;
    }

    @Override // androidx.viewpager.widget.a
    public void a(ViewGroup container, int position, Object view) {
        C4448t.f(container, "container");
        C4448t.f(view, "view");
        container.removeView((View) view);
    }

    @Override // androidx.viewpager.widget.a
    public int d() {
        List<M7.b> listA;
        FastPassInfoPagerData fastPassInfoPagerData = this.fastPassInfoPagerData;
        if (fastPassInfoPagerData == null || (listA = fastPassInfoPagerData.a()) == null) {
            return 0;
        }
        return listA.size();
    }

    @Override // androidx.viewpager.widget.a
    public int e(Object object) {
        C4448t.f(object, "object");
        return -2;
    }

    @Override // androidx.viewpager.widget.a
    public Object h(ViewGroup container, int position) {
        C4448t.f(container, "container");
        C c10 = new C(this.context, null, 0, 6, null);
        CardView infoContainer = c10.getInfoContainer();
        J.a(infoContainer, new b(this.onPreDrawInfoContainer, infoContainer));
        c10.setOnClickMultiAssignListener(this.onClickMultiAssignListener);
        FastPassInfoPagerData fastPassInfoPagerData = this.fastPassInfoPagerData;
        if (fastPassInfoPagerData != null) {
            c10.L(fastPassInfoPagerData.getFastPassInfo(), fastPassInfoPagerData.a().get(position), this.isInPark);
        }
        container.addView(c10);
        return c10;
    }

    @Override // androidx.viewpager.widget.a
    public boolean i(View view, Object object) {
        C4448t.f(view, "view");
        C4448t.f(object, "object");
        return C4448t.a(view, object);
    }

    public final void x(R7.c fastPassInfo) {
        C4448t.f(fastPassInfo, "fastPassInfo");
        List listT0 = C4423q.T0(A.b(fastPassInfo), new c());
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listT0) {
            if (hashSet.add(((M7.b) obj).getTicketNo())) {
                arrayList.add(obj);
            }
        }
        y(new FastPassInfoPagerData(fastPassInfo, arrayList));
    }

    public final void z(p<? super String, ? super Date, G> pVar) {
        C4448t.f(pVar, "<set-?>");
        this.onClickMultiAssignListener = pVar;
    }
}

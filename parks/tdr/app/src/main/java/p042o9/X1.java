package p042o9;

import Ka.l;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Map;
import jp.tokyodisneyresort.portalapp.ui.main.my.MyTabContentView;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.NoWhenBranchMatchedException;
import p032kotlin.jvm.internal.C1346t;
import p045p9.t;
import p045p9.u;
import p048q9.C1557h;
import p058ta.h;
import p063v9.p;
import p063v9.q;
import p079za.G;

/* JADX INFO: compiled from: TabContentPagerAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001e\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010#\u001a\u0004\b$\u0010%R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R(\u0010-\u001a\u0004\u0018\u00010\u00132\b\u0010(\u001a\u0004\u0018\u00010\u00138\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0016\u00100\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R0\u00107\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0012\u0004\u0012\u00020\u001b018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106¨\u00068"}, d2 = {"Lo9/X1;", "Landroidx/viewpager/widget/a;", "Landroid/content/Context;", "context", "Lo9/a;", "listener", "", "Lta/h;", "Lo9/Y1;", "tabScreenDelegateMap", "<init>", "(Landroid/content/Context;Lo9/a;Ljava/util/Map;)V", "Landroid/view/ViewGroup;", "container", "", "position", "", "h", "(Landroid/view/ViewGroup;I)Ljava/lang/Object;", "Landroid/view/View;", "view", "object", "", "i", "(Landroid/view/View;Ljava/lang/Object;)Z", "d", "()I", "Lza/G;", "a", "(Landroid/view/ViewGroup;ILjava/lang/Object;)V", "o", "c", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lo9/a;", "getListener", "()Lo9/a;", "e", "Ljava/util/Map;", "value", "f", "Landroid/view/View;", "u", "()Landroid/view/View;", "primaryView", "g", "I", "lastActionedPrimaryItemPosition", "Lkotlin/Function1;", "LKa/l;", "getOnSetPrimaryItem", "()LKa/l;", "w", "(LKa/l;)V", "onSetPrimaryItem", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class X1 extends androidx.viewpager.widget.a {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final InterfaceC1457a listener;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Map<h, Y1> tabScreenDelegateMap;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private View primaryView;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private int lastActionedPrimaryItemPosition;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private l<? super View, G> onSetPrimaryItem;

    /* JADX INFO: compiled from: TabContentPagerAdapter.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[h.values().length];
            try {
                iArr[h.c.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[h.d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[h.e.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[h.f.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[h.g.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X1(Context context, InterfaceC1457a listener, Map<h, ? extends Y1> tabScreenDelegateMap) {
        C1346t.f(context, "context");
        C1346t.f(listener, "listener");
        C1346t.f(tabScreenDelegateMap, "tabScreenDelegateMap");
        this.context = context;
        this.listener = listener;
        this.tabScreenDelegateMap = tabScreenDelegateMap;
        this.lastActionedPrimaryItemPosition = -1;
        this.onSetPrimaryItem = new l() { // from class: o9.W1
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return X1.v((View) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G v(View view) {
        return G.a;
    }

    public void a(ViewGroup container, int position, Object view) {
        C1346t.f(container, "container");
        C1346t.f(view, "view");
        container.removeView((View) view);
    }

    public int d() {
        return h.values().length;
    }

    public Object h(ViewGroup container, int position) {
        RecyclerView myTabContentView;
        C1346t.f(container, "container");
        int i = a.a[h.values()[position].ordinal()];
        if (i == 1) {
            myTabContentView = new MyTabContentView(this.context, null, 0, this.listener, 6, null);
        } else if (i == 2) {
            Context context = this.context;
            InterfaceC1457a interfaceC1457a = this.listener;
            Y1 y1 = this.tabScreenDelegateMap.get(h.d);
            myTabContentView = new p(context, null, 0, interfaceC1457a, y1 instanceof q ? (q) y1 : null, 6, null);
        } else if (i == 3) {
            Context context2 = this.context;
            InterfaceC1457a interfaceC1457a2 = this.listener;
            Y1 y2 = this.tabScreenDelegateMap.get(h.e);
            myTabContentView = new C1557h(context2, null, 0, interfaceC1457a2, y2 instanceof p048q9.q ? (p048q9.q) y2 : null, 6, null);
        } else if (i == 4) {
            Context context3 = this.context;
            InterfaceC1457a interfaceC1457a3 = this.listener;
            Y1 y3 = this.tabScreenDelegateMap.get(h.f);
            myTabContentView = new t(context3, null, 0, interfaceC1457a3, y3 instanceof u ? (u) y3 : null, 6, null);
        } else {
            if (i != 5) {
                throw new NoWhenBranchMatchedException();
            }
            myTabContentView = new p060u9.q(this.context, null, 0, 6, null);
        }
        container.addView(myTabContentView);
        return myTabContentView;
    }

    public boolean i(View view, Object object) {
        C1346t.f(view, "view");
        C1346t.f(object, "object");
        return C1346t.a(view, object);
    }

    public void o(ViewGroup container, int position, Object object) {
        C1346t.f(container, "container");
        C1346t.f(object, "object");
        View view = this.primaryView;
        this.primaryView = (View) object;
        if (this.lastActionedPrimaryItemPosition != position) {
            this.onSetPrimaryItem.invoke(view);
        }
        this.lastActionedPrimaryItemPosition = position;
        super.o(container, position, object);
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final View getPrimaryView() {
        return this.primaryView;
    }

    public final void w(l<? super View, G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.onSetPrimaryItem = lVar;
    }
}

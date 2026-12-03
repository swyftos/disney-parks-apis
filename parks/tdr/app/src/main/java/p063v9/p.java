package p063v9;

import Ka.a;
import Ka.l;
import L8.i0;
import O7.N;
import Tb.c;
import U7.M;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.Entertainment;
import jp.tokyodisneyresort.portalapp.domain.data.Greeting;
import jp.tokyodisneyresort.portalapp.ui.common.LocationTabLayoutView;
import jp.tokyodisneyresort.portalapp.utils.A0;
import jp.tokyodisneyresort.portalapp.utils.C0;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p042o9.InterfaceC1457a;
import p042o9.V1;
import p049qa.d;
import p066w8.RequestStatus;
import p066w8.s;
import p066w8.u;
import p079za.G;
import p079za.q;
import v7.f;
import w7.b;

/* JADX INFO: compiled from: PlayTabContentView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u0000 x2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001yB;\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0018\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0019\u0010\u0017J\u0017\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010 \u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u001f\u0010&\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J\u001f\u0010)\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\"2\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b)\u0010'R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R(\u00103\u001a\b\u0012\u0004\u0012\u00020\u00130,8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R(\u00107\u001a\b\u0012\u0004\u0012\u00020\u00130,8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b4\u0010.\u001a\u0004\b5\u00100\"\u0004\b6\u00102R6\u0010?\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130,\u0012\u0004\u0012\u00020\u0013\u0018\u0001088\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R6\u0010C\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130,\u0012\u0004\u0012\u00020\u0013\u0018\u0001088\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b@\u0010:\u001a\u0004\bA\u0010<\"\u0004\bB\u0010>R\u0014\u0010G\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR(\u0010M\u001a\u0016\u0012\b\u0012\u00060IR\u00020D\u0012\b\u0012\u00060JR\u00020D0H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR.\u0010V\u001a\u0004\u0018\u00010N2\b\u0010O\u001a\u0004\u0018\u00010N8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010URZ\u0010a\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020Y0X\u0012\n\u0012\b\u0012\u0004\u0012\u00020Z0X0W2\u001e\u0010O\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020Y0X\u0012\n\u0012\b\u0012\u0004\u0012\u00020Z0X0W8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R.\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010O\u001a\u0004\u0018\u00010\u001e8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010!R.\u0010n\u001a\u0004\u0018\u00010g2\b\u0010O\u001a\u0004\u0018\u00010g8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bh\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR.\u0010q\u001a\u0004\u0018\u00010\u001a2\b\u0010O\u001a\u0004\u0018\u00010\u001a8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bo\u0010p\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR.\u0010v\u001a\u0004\u0018\u00010\u001a2\b\u0010O\u001a\u0004\u0018\u00010\u001a8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bu\u0010p\u001a\u0004\bv\u0010r\"\u0004\bw\u0010t¨\u0006z"}, d2 = {"Lv9/p;", "Landroidx/recyclerview/widget/RecyclerView;", "LL8/i0$a;", "Ljp/tokyodisneyresort/portalapp/utils/A0;", "Lo9/V1;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "Lo9/a;", "contentSelectListener", "Lv9/q;", "screenDelegate", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;ILo9/a;Lv9/q;)V", "Lw8/u;", "displayType", "Lza/G;", "d2", "(Lw8/u;)V", "onAttachedToWindow", "()V", "onDetachedFromWindow", "e", "", "isNeedsForceRefresh", "d", "(Z)V", "LO7/N;", "parkType", "Y1", "(LO7/N;)V", "Landroid/view/View;", "header", "", "x", "b", "(Landroid/view/View;F)V", "subHeader", "f", "h1", "Lv9/q;", "Lkotlin/Function0;", "i1", "LKa/a;", "getOnFinishRefresh", "()LKa/a;", "setOnFinishRefresh", "(LKa/a;)V", "onFinishRefresh", "j1", "getOnRetryRefresh", "setOnRetryRefresh", "onRetryRefresh", "Lkotlin/Function1;", "k1", "LKa/l;", "getOnScheduleRefreshCompletion", "()LKa/l;", "setOnScheduleRefreshCompletion", "(LKa/l;)V", "onScheduleRefreshCompletion", "l1", "getOnRefreshScreenCompleted", "setOnRefreshScreenCompleted", "onRefreshScreenCompleted", "Lv9/k;", "m1", "Lv9/k;", "playAdapter", "Lqa/d;", "Lv9/k$e;", "Lv9/k$g;", "n1", "Lqa/d;", "decoration", "Lw8/t;", "value", "o1", "Lw8/t;", "getRequestStatus", "()Lw8/t;", "setRequestStatus", "(Lw8/t;)V", "requestStatus", "Lza/q;", "", "Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;", "Ljp/tokyodisneyresort/portalapp/domain/data/Greeting;", "p1", "Lza/q;", "getContents", "()Lza/q;", "setContents", "(Lza/q;)V", "contents", "q1", "LO7/N;", "getParkType", "()LO7/N;", "setParkType", "Lg8/a;", "r1", "Lg8/a;", "getOpenState", "()Lg8/a;", "setOpenState", "(Lg8/a;)V", "openState", "s1", "Ljava/lang/Boolean;", "isInPark", "()Ljava/lang/Boolean;", "setInPark", "(Ljava/lang/Boolean;)V", "t1", "isLoggedIn", "setLoggedIn", "u1", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class p extends RecyclerView implements i0.a, A0, V1 {

    /* JADX INFO: renamed from: h1, reason: from kotlin metadata */
    private final q screenDelegate;

    /* JADX INFO: renamed from: i1, reason: from kotlin metadata */
    private a<G> onFinishRefresh;

    /* JADX INFO: renamed from: j1, reason: from kotlin metadata */
    private a<G> onRetryRefresh;

    /* JADX INFO: renamed from: k1, reason: from kotlin metadata */
    private l<? super a<G>, G> onScheduleRefreshCompletion;

    /* JADX INFO: renamed from: l1, reason: from kotlin metadata */
    private l<? super a<G>, G> onRefreshScreenCompleted;

    /* JADX INFO: renamed from: m1, reason: from kotlin metadata */
    private final k playAdapter;

    /* JADX INFO: renamed from: n1, reason: from kotlin metadata */
    private final d<k.e, k.g> decoration;

    /* JADX INFO: renamed from: o1, reason: from kotlin metadata */
    private RequestStatus requestStatus;

    /* JADX INFO: renamed from: p1, reason: from kotlin metadata */
    private q<? extends List<? extends Entertainment>, ? extends List<? extends Greeting>> contents;

    /* JADX INFO: renamed from: q1, reason: from kotlin metadata */
    private N parkType;

    /* JADX INFO: renamed from: r1, reason: from kotlin metadata */
    private g8.a openState;

    /* JADX INFO: renamed from: s1, reason: from kotlin metadata */
    private Boolean isInPark;

    /* JADX INFO: renamed from: t1, reason: from kotlin metadata */
    private Boolean isLoggedIn;

    public /* synthetic */ p(Context context, AttributeSet attributeSet, int i, InterfaceC1457a interfaceC1457a, q qVar, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i, interfaceC1457a, (i2 & 16) != 0 ? null : qVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Z1() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G a2() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G b2(p pVar, Long l) {
        pVar.d2(u.FLOATING_BUTTON);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c2(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    private final void d2(u displayType) {
        q qVar = this.screenDelegate;
        if (qVar != null) {
            q.a.a(qVar, null, null, displayType, 3, null);
        }
    }

    static /* synthetic */ void e2(p pVar, u uVar, int i, Object obj) {
        if ((i & 1) != 0) {
            uVar = u.NONE;
        }
        pVar.d2(uVar);
    }

    public final void Y1(N parkType) {
        C1346t.f(parkType, "parkType");
        f.a.Z0(parkType);
        q qVar = this.screenDelegate;
        if (qVar != null) {
            qVar.n(parkType);
        }
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [android.view.View, jp.tokyodisneyresort.portalapp.ui.common.LocationTabLayoutView] */
    @Override // L8.i0.a
    public void b(View header, float x) {
        C1346t.f(header, "header");
        ?? r2 = (LocationTabLayoutView) header.findViewById(R.id.tab_location);
        int width = r2.getWidth() / 2;
        int i = (int) x;
        if (i < 0 || i > width) {
            r2.S(1);
            q qVar = this.screenDelegate;
            if (qVar != null) {
                qVar.n(N.c);
                return;
            }
            return;
        }
        r2.S(0);
        q qVar2 = this.screenDelegate;
        if (qVar2 != null) {
            qVar2.n(N.b);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p042o9.V1
    public void d(boolean isNeedsForceRefresh) {
        e2(this, null, 1, null);
        q qVar = this.screenDelegate;
        if (qVar != null) {
            qVar.g("Tab_Play");
        }
        w7.d dVar = w7.d.a;
        Context context = getContext();
        C1346t.e(context, "getContext(...)");
        dVar.k(context, b.v);
    }

    @Override // jp.tokyodisneyresort.portalapp.utils.A0
    public void e() {
        c<R> cVarF = c.y(1000L, TimeUnit.MILLISECONDS).f(new C0());
        final l lVar = new l() { // from class: v9.l
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return p.b2(this.a, (Long) obj);
            }
        };
        cVarF.v(new Xb.b() { // from class: v9.m
            @Override // Xb.b
            public final void a(Object obj) {
                p.c2(lVar, obj);
            }
        });
    }

    @Override // L8.i0.a
    public void f(View subHeader, float x) {
        C1346t.f(subHeader, "subHeader");
    }

    public final q<List<Entertainment>, List<Greeting>> getContents() {
        return this.contents;
    }

    public a<G> getOnFinishRefresh() {
        return this.onFinishRefresh;
    }

    public l<a<G>, G> getOnRefreshScreenCompleted() {
        return this.onRefreshScreenCompleted;
    }

    public a<G> getOnRetryRefresh() {
        return this.onRetryRefresh;
    }

    public l<a<G>, G> getOnScheduleRefreshCompletion() {
        return this.onScheduleRefreshCompletion;
    }

    public final g8.a getOpenState() {
        return this.openState;
    }

    public final N getParkType() {
        return this.parkType;
    }

    public final RequestStatus getRequestStatus() {
        return this.requestStatus;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        M.i(this, false, 1, null);
        N nF = f.a.F();
        q qVar = this.screenDelegate;
        if (qVar != null) {
            qVar.i(this);
            qVar.n(nF);
        }
    }

    protected void onDetachedFromWindow() {
        q qVar = this.screenDelegate;
        if (qVar != null) {
            qVar.i(null);
        }
        super.onDetachedFromWindow();
    }

    public final void setContents(q<? extends List<? extends Entertainment>, ? extends List<? extends Greeting>> value) {
        C1346t.f(value, "value");
        if (C1346t.a(this.contents, value)) {
            return;
        }
        this.contents = value;
        this.playAdapter.n(value.c(), value.d());
    }

    public final void setInPark(Boolean bool) {
        if (C1346t.a(this.isInPark, bool)) {
            return;
        }
        this.isInPark = bool;
        if (bool != null) {
            this.playAdapter.E(bool.booleanValue());
        }
    }

    public final void setLoggedIn(Boolean bool) {
        if (C1346t.a(this.isLoggedIn, bool)) {
            return;
        }
        this.isLoggedIn = bool;
        if (bool != null) {
            this.playAdapter.F(bool.booleanValue());
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.utils.A0
    public void setOnFinishRefresh(a<G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onFinishRefresh = aVar;
    }

    public void setOnRefreshScreenCompleted(l<? super a<G>, G> lVar) {
        this.onRefreshScreenCompleted = lVar;
    }

    @Override // jp.tokyodisneyresort.portalapp.utils.A0
    public void setOnRetryRefresh(a<G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onRetryRefresh = aVar;
    }

    public void setOnScheduleRefreshCompletion(l<? super a<G>, G> lVar) {
        this.onScheduleRefreshCompletion = lVar;
    }

    public final void setOpenState(g8.a aVar) {
        if (C1346t.a(this.openState, aVar)) {
            return;
        }
        this.openState = aVar;
        if (aVar != null) {
            this.playAdapter.G(aVar);
        }
    }

    public final void setParkType(N n) {
        if (this.parkType == n) {
            return;
        }
        this.parkType = n;
        if (n != null) {
            f.a.Z0(n);
            this.decoration.i();
            this.playAdapter.H(n);
            this.playAdapter.notifyDataSetChanged();
            q qVar = this.screenDelegate;
            if (qVar != null) {
                q.a.a(qVar, this.parkType, null, null, 6, null);
            }
        }
    }

    public final void setRequestStatus(RequestStatus requestStatus) {
        if (C1346t.a(this.requestStatus, requestStatus)) {
            return;
        }
        this.requestStatus = requestStatus;
        if ((requestStatus != null ? requestStatus.d() : null) == s.SUCCEEDED && requestStatus.c() == u.FLOATING_BUTTON) {
            C1(0);
            getOnFinishRefresh().invoke();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(Context context, AttributeSet attributeSet, int i, InterfaceC1457a contentSelectListener, q qVar) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        C1346t.f(contentSelectListener, "contentSelectListener");
        this.screenDelegate = qVar;
        this.onFinishRefresh = new a() { // from class: v9.n
            @Override // Ka.a
            public final Object invoke() {
                return p.Z1();
            }
        };
        this.onRetryRefresh = new a() { // from class: v9.o
            @Override // Ka.a
            public final Object invoke() {
                return p.a2();
            }
        };
        this.contents = new q<>(C1321q.k(), C1321q.k());
        setHasFixedSize(true);
        k kVar = new k(context, contentSelectListener);
        this.playAdapter = kVar;
        d<k.e, k.g> dVar = new d<>(kVar, false);
        this.decoration = dVar;
        i0 i0Var = new i0(context, dVar);
        i0Var.f(this);
        q(i0Var);
        n(dVar);
        setLayoutManager(new LinearLayoutManager(context, 1, false));
        setAdapter(kVar);
        kVar.n(C1321q.k(), C1321q.k());
    }
}

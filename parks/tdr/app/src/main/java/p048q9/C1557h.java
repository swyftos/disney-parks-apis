package p048q9;

import Ka.a;
import Ka.l;
import O7.N;
import Tb.c;
import U7.M;
import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsInfo;
import jp.tokyodisneyresort.portalapp.domain.data.Restaurant;
import jp.tokyodisneyresort.portalapp.utils.A0;
import jp.tokyodisneyresort.portalapp.utils.C0;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p042o9.InterfaceC1457a;
import p042o9.V1;
import p066w8.RequestStatus;
import p066w8.s;
import p066w8.u;
import p079za.G;
import w7.b;
import w7.d;

/* JADX INFO: renamed from: q9.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EatTabContentView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 k2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001lB;\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0015\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0017\u0010\u0012J\u000f\u0010\u0018\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0018\u0010\u0012J\u000f\u0010\u0019\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0019\u0010\u0012J\u0017\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001b\u0010!\u001a\u00020\u00102\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0016\u0010\r\u001a\u0004\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R(\u00100\u001a\b\u0012\u0004\u0012\u00020\u00100)8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R(\u00104\u001a\b\u0012\u0004\u0012\u00020\u00100)8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b1\u0010+\u001a\u0004\b2\u0010-\"\u0004\b3\u0010/R6\u0010<\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100)\u0012\u0004\u0012\u00020\u0010\u0018\u0001058\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R6\u0010@\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100)\u0012\u0004\u0012\u00020\u0010\u0018\u0001058\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b=\u00107\u001a\u0004\b>\u00109\"\u0004\b?\u0010;R\u0016\u0010D\u001a\u00020A8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bB\u0010CR.\u0010M\u001a\u0004\u0018\u00010E2\b\u0010F\u001a\u0004\u0018\u00010E8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR6\u0010T\u001a\b\u0012\u0004\u0012\u00020N0\u001e2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020N0\u001e8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010\"R.\u0010\\\u001a\u0004\u0018\u00010U2\b\u0010F\u001a\u0004\u0018\u00010U8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R.\u0010_\u001a\u0004\u0018\u00010\u001a2\b\u0010F\u001a\u0004\u0018\u00010\u001a8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR.\u0010j\u001a\u0004\u0018\u00010c2\b\u0010F\u001a\u0004\u0018\u00010c8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bd\u0010e\u001a\u0004\bf\u0010g\"\u0004\bh\u0010i¨\u0006m"}, d2 = {"Lq9/h;", "Landroidx/recyclerview/widget/RecyclerView;", "Ljp/tokyodisneyresort/portalapp/utils/A0;", "Lo9/V1;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "Lo9/a;", "contentSelectListener", "Lq9/q;", "screenDelegate", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;ILo9/a;Lq9/q;)V", "Lza/G;", "b2", "()V", "Lw8/u;", "displayType", "f2", "(Lw8/u;)Lza/G;", "onAttachedToWindow", "onDetachedFromWindow", "e", "", "isNeedsForceRefresh", "d", "(Z)V", "", "Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsInfo;", "recommendFoodsInfoList", "setRecommendFoodsInfoList", "(Ljava/util/List;)V", "h1", "Lo9/a;", "getContentSelectListener", "()Lo9/a;", "i1", "Lq9/q;", "Lkotlin/Function0;", "j1", "LKa/a;", "getOnFinishRefresh", "()LKa/a;", "setOnFinishRefresh", "(LKa/a;)V", "onFinishRefresh", "k1", "getOnRetryRefresh", "setOnRetryRefresh", "onRetryRefresh", "Lkotlin/Function1;", "l1", "LKa/l;", "getOnScheduleRefreshCompletion", "()LKa/l;", "setOnScheduleRefreshCompletion", "(LKa/l;)V", "onScheduleRefreshCompletion", "m1", "getOnRefreshScreenCompleted", "setOnRefreshScreenCompleted", "onRefreshScreenCompleted", "Lq9/p;", "n1", "Lq9/p;", "eatTabRecyclerAdapter", "Lw8/t;", "value", "o1", "Lw8/t;", "getRequestStatus", "()Lw8/t;", "setRequestStatus", "(Lw8/t;)V", "requestStatus", "Ljp/tokyodisneyresort/portalapp/domain/data/Restaurant;", "p1", "Ljava/util/List;", "getRestaurants", "()Ljava/util/List;", "setRestaurants", "restaurants", "Lg8/a;", "q1", "Lg8/a;", "getOpenState", "()Lg8/a;", "setOpenState", "(Lg8/a;)V", "openState", "r1", "Ljava/lang/Boolean;", "isInPark", "()Ljava/lang/Boolean;", "setInPark", "(Ljava/lang/Boolean;)V", "LO7/N;", "s1", "LO7/N;", "getParkType", "()LO7/N;", "setParkType", "(LO7/N;)V", "parkType", "t1", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1557h extends RecyclerView implements A0, V1 {

    /* JADX INFO: renamed from: h1, reason: from kotlin metadata */
    private final InterfaceC1457a contentSelectListener;

    /* JADX INFO: renamed from: i1, reason: from kotlin metadata */
    private final q screenDelegate;

    /* JADX INFO: renamed from: j1, reason: from kotlin metadata */
    private a<G> onFinishRefresh;

    /* JADX INFO: renamed from: k1, reason: from kotlin metadata */
    private a<G> onRetryRefresh;

    /* JADX INFO: renamed from: l1, reason: from kotlin metadata */
    private l<? super a<G>, G> onScheduleRefreshCompletion;

    /* JADX INFO: renamed from: m1, reason: from kotlin metadata */
    private l<? super a<G>, G> onRefreshScreenCompleted;

    /* JADX INFO: renamed from: n1, reason: from kotlin metadata */
    private p eatTabRecyclerAdapter;

    /* JADX INFO: renamed from: o1, reason: from kotlin metadata */
    private RequestStatus requestStatus;

    /* JADX INFO: renamed from: p1, reason: from kotlin metadata */
    private List<? extends Restaurant> restaurants;

    /* JADX INFO: renamed from: q1, reason: from kotlin metadata */
    private g8.a openState;

    /* JADX INFO: renamed from: r1, reason: from kotlin metadata */
    private Boolean isInPark;

    /* JADX INFO: renamed from: s1, reason: from kotlin metadata */
    private N parkType;

    public /* synthetic */ C1557h(Context context, AttributeSet attributeSet, int i, InterfaceC1457a interfaceC1457a, q qVar, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i, interfaceC1457a, (i2 & 16) != 0 ? null : qVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void b2() {
        Context context = getContext();
        C1346t.e(context, "getContext(...)");
        p pVar = new p(context, this.contentSelectListener);
        pVar.N(new a() { // from class: q9.e
            @Override // Ka.a
            public final Object invoke() {
                return C1557h.c2(this.a);
            }
        });
        pVar.O(new a() { // from class: q9.f
            @Override // Ka.a
            public final Object invoke() {
                return C1557h.d2(this.a);
            }
        });
        pVar.M(new l() { // from class: q9.g
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C1557h.e2(this.a, (RecommendFoodsInfo) obj);
            }
        });
        this.eatTabRecyclerAdapter = pVar;
        setAdapter(pVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G c2(C1557h c1557h) {
        a<G> aVarA;
        q qVar = c1557h.screenDelegate;
        if (qVar != null && (aVarA = qVar.a()) != null) {
            aVarA.invoke();
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G d2(C1557h c1557h) {
        a<G> aVarE;
        q qVar = c1557h.screenDelegate;
        if (qVar != null && (aVarE = qVar.e()) != null) {
            aVarE.invoke();
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G e2(C1557h c1557h, RecommendFoodsInfo it) {
        l<RecommendFoodsInfo, G> lVarL;
        C1346t.f(it, "it");
        q qVar = c1557h.screenDelegate;
        if (qVar != null && (lVarL = qVar.l()) != null) {
            lVarL.invoke(it);
        }
        return G.a;
    }

    private final G f2(u displayType) {
        q qVar = this.screenDelegate;
        if (qVar == null) {
            return null;
        }
        qVar.d(displayType);
        return G.a;
    }

    static /* synthetic */ G g2(C1557h c1557h, u uVar, int i, Object obj) {
        if ((i & 1) != 0) {
            uVar = u.NONE;
        }
        return c1557h.f2(uVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G h2() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G i2() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G j2(C1557h c1557h, Long l) {
        c1557h.f2(u.FLOATING_BUTTON);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k2(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p042o9.V1
    public void d(boolean isNeedsForceRefresh) {
        g2(this, null, 1, null);
        q qVar = this.screenDelegate;
        if (qVar != null) {
            qVar.g("Tab_Eat");
        }
        d dVar = d.a;
        Context context = getContext();
        C1346t.e(context, "getContext(...)");
        dVar.k(context, b.B);
    }

    @Override // jp.tokyodisneyresort.portalapp.utils.A0
    public void e() {
        c<R> cVarF = c.y(1000L, TimeUnit.MILLISECONDS).f(new C0());
        final l lVar = new l() { // from class: q9.a
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C1557h.j2(this.a, (Long) obj);
            }
        };
        cVarF.v(new Xb.b() { // from class: q9.b
            @Override // Xb.b
            public final void a(Object obj) {
                C1557h.k2(lVar, obj);
            }
        });
    }

    public final InterfaceC1457a getContentSelectListener() {
        return this.contentSelectListener;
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

    public final List<Restaurant> getRestaurants() {
        return this.restaurants;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        M.i(this, false, 1, null);
        b2();
        g2(this, null, 1, null);
        q qVar = this.screenDelegate;
        if (qVar != null) {
            qVar.i(this);
        }
    }

    protected void onDetachedFromWindow() {
        q qVar = this.screenDelegate;
        if (qVar != null) {
            qVar.i(null);
        }
        super.onDetachedFromWindow();
    }

    public final void setInPark(Boolean bool) {
        if (C1346t.a(this.isInPark, bool)) {
            return;
        }
        this.isInPark = bool;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            p pVar = this.eatTabRecyclerAdapter;
            if (pVar == null) {
                C1346t.w("eatTabRecyclerAdapter");
                pVar = null;
            }
            pVar.K(zBooleanValue);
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
            p pVar = this.eatTabRecyclerAdapter;
            if (pVar == null) {
                C1346t.w("eatTabRecyclerAdapter");
                pVar = null;
            }
            pVar.P(aVar);
        }
    }

    public final void setParkType(N n) {
        if (this.parkType == n) {
            return;
        }
        this.parkType = n;
        if (n != null) {
            p pVar = this.eatTabRecyclerAdapter;
            if (pVar == null) {
                C1346t.w("eatTabRecyclerAdapter");
                pVar = null;
            }
            pVar.Q(n);
        }
    }

    public final void setRecommendFoodsInfoList(List<? extends RecommendFoodsInfo> recommendFoodsInfoList) {
        C1346t.f(recommendFoodsInfoList, "recommendFoodsInfoList");
        p pVar = this.eatTabRecyclerAdapter;
        if (pVar == null) {
            C1346t.w("eatTabRecyclerAdapter");
            pVar = null;
        }
        pVar.R(recommendFoodsInfoList);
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

    public final void setRestaurants(List<? extends Restaurant> value) {
        C1346t.f(value, "value");
        if (C1346t.a(this.restaurants, value)) {
            return;
        }
        this.restaurants = value;
        p pVar = this.eatTabRecyclerAdapter;
        if (pVar == null) {
            C1346t.w("eatTabRecyclerAdapter");
            pVar = null;
        }
        pVar.L(value);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1557h(Context context, AttributeSet attributeSet, int i, InterfaceC1457a contentSelectListener, q qVar) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        C1346t.f(contentSelectListener, "contentSelectListener");
        this.contentSelectListener = contentSelectListener;
        this.screenDelegate = qVar;
        this.onFinishRefresh = new a() { // from class: q9.c
            @Override // Ka.a
            public final Object invoke() {
                return C1557h.h2();
            }
        };
        this.onRetryRefresh = new a() { // from class: q9.d
            @Override // Ka.a
            public final Object invoke() {
                return C1557h.i2();
            }
        };
        this.restaurants = C1321q.k();
        setLayoutManager(new LinearLayoutManager(context, 1, false));
        setHasFixedSize(true);
    }
}

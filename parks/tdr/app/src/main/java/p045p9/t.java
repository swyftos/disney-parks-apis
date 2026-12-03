package p045p9;

import G7.I;
import Ka.a;
import Ka.l;
import Ka.p;
import L8.Y;
import O7.n0;
import O7.o0;
import Tb.c;
import U7.C1946s;
import U7.M;
import U7.q1;
import X4.e;
import X4.j;
import Y8.ShowDialogEvent;
import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.Shop;
import jp.tokyodisneyresort.portalapp.ui.webview.TpsWebViewActivity;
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
import w7.d;

/* JADX INFO: compiled from: BuyTabContentView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 x2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001yB;\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\u00102\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0017\u0010\u0012J\u000f\u0010\u0018\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0018\u0010\u0012J\u0017\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001d\u0010\u0012J\u0015\u0010 \u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u0010¢\u0006\u0004\b\"\u0010\u0012J\u0015\u0010%\u001a\u00020\u00102\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\u0015\u0010)\u001a\u00020\u00102\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0016\u0010\r\u001a\u0004\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R(\u00108\u001a\b\u0012\u0004\u0012\u00020\u0010018\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R(\u0010<\u001a\b\u0012\u0004\u0012\u00020\u0010018\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b9\u00103\u001a\u0004\b:\u00105\"\u0004\b;\u00107R6\u0010D\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001001\u0012\u0004\u0012\u00020\u0010\u0018\u00010=8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR6\u0010H\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001001\u0012\u0004\u0012\u00020\u0010\u0018\u00010=8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bE\u0010?\u001a\u0004\bF\u0010A\"\u0004\bG\u0010CR\u0016\u0010L\u001a\u00020I8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bJ\u0010KR.\u0010U\u001a\u0004\u0018\u00010M2\b\u0010N\u001a\u0004\u0018\u00010M8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR6\u0010^\u001a\b\u0012\u0004\u0012\u00020W0V2\f\u0010N\u001a\b\u0012\u0004\u0012\u00020W0V8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R.\u0010f\u001a\u0004\u0018\u00010_2\b\u0010N\u001a\u0004\u0018\u00010_8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR.\u0010i\u001a\u0004\u0018\u00010\u00192\b\u0010N\u001a\u0004\u0018\u00010\u00198\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bg\u0010h\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR.\u0010n\u001a\u0004\u0018\u00010\u00192\b\u0010N\u001a\u0004\u0018\u00010\u00198\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bm\u0010h\u001a\u0004\bn\u0010j\"\u0004\bo\u0010lR\u0018\u0010s\u001a\u0004\u0018\u00010p8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010rR\u0018\u0010w\u001a\u0004\u0018\u00010t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010v¨\u0006z"}, d2 = {"Lp9/t;", "Landroidx/recyclerview/widget/RecyclerView;", "Ljp/tokyodisneyresort/portalapp/utils/A0;", "Lo9/V1;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "Lo9/a;", "contentSelectListener", "Lp9/u;", "screenDelegate", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;ILo9/a;Lp9/u;)V", "Lza/G;", "c2", "()V", "Lw8/u;", "displayType", "f2", "(Lw8/u;)V", "onAttachedToWindow", "onDetachedFromWindow", "", "isNeedsForceRefresh", "d", "(Z)V", "e", "LG7/I;", "recommendGoodsResponse", "setRecommendGoodsInformation", "(LG7/I;)V", "l2", "", "tpsToken", "p2", "(Ljava/lang/String;)V", "LB8/b;", "actionError", "m2", "(LB8/b;)V", "h1", "Lo9/a;", "getContentSelectListener", "()Lo9/a;", "i1", "Lp9/u;", "Lkotlin/Function0;", "j1", "LKa/a;", "getOnFinishRefresh", "()LKa/a;", "setOnFinishRefresh", "(LKa/a;)V", "onFinishRefresh", "k1", "getOnRetryRefresh", "setOnRetryRefresh", "onRetryRefresh", "Lkotlin/Function1;", "l1", "LKa/l;", "getOnScheduleRefreshCompletion", "()LKa/l;", "setOnScheduleRefreshCompletion", "(LKa/l;)V", "onScheduleRefreshCompletion", "m1", "getOnRefreshScreenCompleted", "setOnRefreshScreenCompleted", "onRefreshScreenCompleted", "Ljp/tokyodisneyresort/portalapp/ui/main/buy/a;", "n1", "Ljp/tokyodisneyresort/portalapp/ui/main/buy/a;", "buyAdapter", "Lw8/t;", "value", "o1", "Lw8/t;", "getRequestStatus", "()Lw8/t;", "setRequestStatus", "(Lw8/t;)V", "requestStatus", "", "Ljp/tokyodisneyresort/portalapp/domain/data/Shop;", "p1", "Ljava/util/List;", "getShops", "()Ljava/util/List;", "setShops", "(Ljava/util/List;)V", "shops", "Lg8/a;", "q1", "Lg8/a;", "getOpenState", "()Lg8/a;", "setOpenState", "(Lg8/a;)V", "openState", "r1", "Ljava/lang/Boolean;", "isInPark", "()Ljava/lang/Boolean;", "setInPark", "(Ljava/lang/Boolean;)V", "s1", "isShowFooter", "setShowFooter", "LO7/o0;", "t1", "LO7/o0;", "selectedRecommendGoodsInfo", "LO7/n0;", "u1", "LO7/n0;", "recommendGoodsAuthentication", "v1", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class t extends RecyclerView implements A0, V1 {

    /* JADX INFO: renamed from: h1, reason: from kotlin metadata */
    private final InterfaceC1457a contentSelectListener;

    /* JADX INFO: renamed from: i1, reason: from kotlin metadata */
    private final u screenDelegate;

    /* JADX INFO: renamed from: j1, reason: from kotlin metadata */
    private a<G> onFinishRefresh;

    /* JADX INFO: renamed from: k1, reason: from kotlin metadata */
    private a<G> onRetryRefresh;

    /* JADX INFO: renamed from: l1, reason: from kotlin metadata */
    private l<? super a<G>, G> onScheduleRefreshCompletion;

    /* JADX INFO: renamed from: m1, reason: from kotlin metadata */
    private l<? super a<G>, G> onRefreshScreenCompleted;

    /* JADX INFO: renamed from: n1, reason: from kotlin metadata */
    private jp.tokyodisneyresort.portalapp.ui.main.buy.a buyAdapter;

    /* JADX INFO: renamed from: o1, reason: from kotlin metadata */
    private RequestStatus requestStatus;

    /* JADX INFO: renamed from: p1, reason: from kotlin metadata */
    private List<? extends Shop> shops;

    /* JADX INFO: renamed from: q1, reason: from kotlin metadata */
    private g8.a openState;

    /* JADX INFO: renamed from: r1, reason: from kotlin metadata */
    private Boolean isInPark;

    /* JADX INFO: renamed from: s1, reason: from kotlin metadata */
    private Boolean isShowFooter;

    /* JADX INFO: renamed from: t1, reason: from kotlin metadata */
    private o0 selectedRecommendGoodsInfo;

    /* JADX INFO: renamed from: u1, reason: from kotlin metadata */
    private n0 recommendGoodsAuthentication;

    /* JADX INFO: compiled from: RemoteConfigWrapper.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b<TResult> implements e {
        public final void a(j<Boolean> it) {
            C1346t.f(it, "it");
        }
    }

    public /* synthetic */ t(Context context, AttributeSet attributeSet, int i, InterfaceC1457a interfaceC1457a, u uVar, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i, interfaceC1457a, (i2 & 16) != 0 ? null : uVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void c2() {
        Context context = getContext();
        C1346t.e(context, "getContext(...)");
        jp.tokyodisneyresort.portalapp.ui.main.buy.a aVar = new jp.tokyodisneyresort.portalapp.ui.main.buy.a(context, this.contentSelectListener);
        aVar.C(new a() { // from class: p9.l
            @Override // Ka.a
            public final Object invoke() {
                return t.d2(this.a);
            }
        });
        aVar.D(new p() { // from class: p9.m
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return t.e2(this.a, (o0) obj, (n0) obj2);
            }
        });
        this.buyAdapter = aVar;
        setAdapter(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G d2(t tVar) {
        int size = tVar.shops.size() + 5;
        u uVar = tVar.screenDelegate;
        if (uVar != null) {
            uVar.h(size);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G e2(t tVar, o0 recommendGoodsInfo, n0 recommendGoodsAuthentication) {
        C1346t.f(recommendGoodsInfo, "recommendGoodsInfo");
        C1346t.f(recommendGoodsAuthentication, "recommendGoodsAuthentication");
        tVar.selectedRecommendGoodsInfo = recommendGoodsInfo;
        tVar.recommendGoodsAuthentication = recommendGoodsAuthentication;
        u uVar = tVar.screenDelegate;
        if (uVar != null) {
            uVar.b();
        }
        return G.a;
    }

    private final void f2(u displayType) {
        u uVar = this.screenDelegate;
        if (uVar != null) {
            uVar.f(5, displayType);
        }
    }

    static /* synthetic */ void g2(t tVar, u uVar, int i, Object obj) {
        if ((i & 1) != 0) {
            uVar = u.NONE;
        }
        tVar.f2(uVar);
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
    public static final G j2(t tVar, Long l) {
        tVar.f2(u.FLOATING_BUTTON);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k2(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G n2(t tVar, B8.b bVar, Y.a build) {
        C1346t.f(build, "$this$build");
        build.i(tVar.getContext().getString(R.string.label_dialog_title_error));
        Throwable error = bVar.getError();
        Context context = tVar.getContext();
        C1346t.e(context, "getContext(...)");
        build.f(C1946s.h(error, context, false, null, 6, null));
        String string = tVar.getContext().getString(R.string.label_reload);
        C1346t.e(string, "getString(...)");
        build.a(string, Y.b.PRIMARY);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G o2(t tVar, String it) {
        C1346t.f(it, "it");
        u uVar = tVar.screenDelegate;
        if (uVar != null) {
            uVar.b();
        }
        return G.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p042o9.V1
    public void d(boolean isNeedsForceRefresh) {
        g2(this, null, 1, null);
        v8.b bVar = v8.b.a;
        com.google.firebase.remoteconfig.a.k().i().b(new b());
        u uVar = this.screenDelegate;
        if (uVar != null) {
            uVar.g("Tab_Buy");
        }
        jp.tokyodisneyresort.portalapp.ui.main.buy.a aVar = this.buyAdapter;
        if (aVar == null) {
            C1346t.w("buyAdapter");
            aVar = null;
        }
        aVar.F(null);
        d dVar = d.a;
        Context context = getContext();
        C1346t.e(context, "getContext(...)");
        dVar.k(context, w7.b.G);
    }

    @Override // jp.tokyodisneyresort.portalapp.utils.A0
    public void e() {
        c<R> cVarF = c.y(1000L, TimeUnit.MILLISECONDS).f(new C0());
        final l lVar = new l() { // from class: p9.n
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return t.j2(this.a, (Long) obj);
            }
        };
        cVarF.v(new Xb.b() { // from class: p9.o
            @Override // Xb.b
            public final void a(Object obj) {
                t.k2(lVar, obj);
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

    public final RequestStatus getRequestStatus() {
        return this.requestStatus;
    }

    public final List<Shop> getShops() {
        return this.shops;
    }

    public final void l2() {
        jp.tokyodisneyresort.portalapp.ui.main.buy.a aVar = this.buyAdapter;
        if (aVar == null) {
            C1346t.w("buyAdapter");
            aVar = null;
        }
        aVar.F(new I((List) null, (n0) null, 3, (C1338k) null));
    }

    public final void m2(final B8.b actionError) {
        C1346t.f(actionError, "actionError");
        Y yB = Y.INSTANCE.b(new l() { // from class: p9.r
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return t.n2(this.a, actionError, (Y.a) obj);
            }
        });
        yB.o(new l() { // from class: p9.s
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return t.o2(this.a, (String) obj);
            }
        });
        X8.a.a.b(new ShowDialogEvent(yB, "OlcBlurDialogFragment"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        M.i(this, false, 1, null);
        c2();
        g2(this, null, 1, null);
        u uVar = this.screenDelegate;
        if (uVar != null) {
            uVar.i(this);
        }
    }

    protected void onDetachedFromWindow() {
        u uVar = this.screenDelegate;
        if (uVar != null) {
            uVar.i(null);
        }
        super.onDetachedFromWindow();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void p2(String tpsToken) {
        String strB;
        n0 n0Var;
        C1346t.f(tpsToken, "tpsToken");
        TpsWebViewActivity.Companion companion = TpsWebViewActivity.INSTANCE;
        Context context = getContext();
        C1346t.e(context, "getContext(...)");
        o0 o0Var = this.selectedRecommendGoodsInfo;
        if (o0Var == null || (strB = o0Var.b()) == null || (n0Var = this.recommendGoodsAuthentication) == null) {
            return;
        }
        q1.v(this, companion.f(context, tpsToken, strB, n0Var));
        u uVar = this.screenDelegate;
        if (uVar != null) {
            o0 o0Var2 = this.selectedRecommendGoodsInfo;
            uVar.g("ParkShopping_Feature_" + (o0Var2 != null ? o0Var2.a() : null));
        }
    }

    public final void setInPark(Boolean bool) {
        if (C1346t.a(this.isInPark, bool)) {
            return;
        }
        this.isInPark = bool;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            jp.tokyodisneyresort.portalapp.ui.main.buy.a aVar = this.buyAdapter;
            if (aVar == null) {
                C1346t.w("buyAdapter");
                aVar = null;
            }
            aVar.A(zBooleanValue);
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
            jp.tokyodisneyresort.portalapp.ui.main.buy.a aVar2 = this.buyAdapter;
            if (aVar2 == null) {
                C1346t.w("buyAdapter");
                aVar2 = null;
            }
            aVar2.E(aVar);
        }
    }

    public final void setRecommendGoodsInformation(I recommendGoodsResponse) {
        C1346t.f(recommendGoodsResponse, "recommendGoodsResponse");
        jp.tokyodisneyresort.portalapp.ui.main.buy.a aVar = this.buyAdapter;
        if (aVar == null) {
            C1346t.w("buyAdapter");
            aVar = null;
        }
        aVar.F(recommendGoodsResponse);
    }

    public final void setRequestStatus(RequestStatus requestStatus) {
        if (C1346t.a(this.requestStatus, requestStatus)) {
            return;
        }
        this.requestStatus = requestStatus;
        if ((requestStatus != null ? requestStatus.c() : null) == u.FLOATING_BUTTON && requestStatus.d() == s.SUCCEEDED) {
            getOnFinishRefresh().invoke();
        }
    }

    public final void setShops(List<? extends Shop> value) {
        C1346t.f(value, "value");
        if (C1346t.a(this.shops, value)) {
            return;
        }
        this.shops = value;
        jp.tokyodisneyresort.portalapp.ui.main.buy.a aVar = this.buyAdapter;
        if (aVar == null) {
            C1346t.w("buyAdapter");
            aVar = null;
        }
        aVar.B(this.shops);
    }

    public final void setShowFooter(Boolean bool) {
        if (C1346t.a(this.isShowFooter, bool)) {
            return;
        }
        this.isShowFooter = bool;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            jp.tokyodisneyresort.portalapp.ui.main.buy.a aVar = this.buyAdapter;
            if (aVar == null) {
                C1346t.w("buyAdapter");
                aVar = null;
            }
            aVar.G(zBooleanValue);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(Context context, AttributeSet attributeSet, int i, InterfaceC1457a contentSelectListener, u uVar) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        C1346t.f(contentSelectListener, "contentSelectListener");
        this.contentSelectListener = contentSelectListener;
        this.screenDelegate = uVar;
        this.onFinishRefresh = new a() { // from class: p9.p
            @Override // Ka.a
            public final Object invoke() {
                return t.h2();
            }
        };
        this.onRetryRefresh = new a() { // from class: p9.q
            @Override // Ka.a
            public final Object invoke() {
                return t.i2();
            }
        };
        this.shops = C1321q.k();
        setLayoutManager(new LinearLayoutManager(context, 1, false));
        setHasFixedSize(true);
    }
}

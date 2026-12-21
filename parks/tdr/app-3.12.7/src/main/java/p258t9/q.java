package p258t9;

import C8.OtherTabContent;
import Ka.a;
import Ka.l;
import L7.y0;
import Tb.c;
import Tb.h;
import X8.ActivityResultEvent;
import X8.ShowBeforeLoginDialogEvent;
import Y7.LoginSession;
import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import ic.b;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.di.modules.C3830s4;
import jp.tokyodisneyresort.portalapp.flux.stores.LocationStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.OtherTabContentStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.UserStoreWrapper;
import jp.tokyodisneyresort.portalapp.ui.webview.Tvc2WebViewActivity;
import jp.tokyodisneyresort.portalapp.utils.C0;
import jp.tokyodisneyresort.portalapp.utils.E0;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p180n9.W1;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p243s7.U;
import p283v8.RequestStatus;
import p283v8.r;
import p283v8.t;
import p283v8.v;
import p296w8.D3;
import p311xa.N;
import p311xa.s1;
import p337za.G;

/* JADX INFO: compiled from: OthersTabContentView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 l2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001mB'\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u000eJ\u000f\u0010\u0015\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0015\u0010\u000eJ\u0019\u0010\u0018\u001a\u00020\f2\b\b\u0002\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R(\u0010!\u001a\b\u0012\u0004\u0012\u00020\f0\u001a8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R(\u0010%\u001a\b\u0012\u0004\u0012\u00020\f0\u001a8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001c\u001a\u0004\b#\u0010\u001e\"\u0004\b$\u0010 R6\u0010-\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u001a\u0012\u0004\u0012\u00020\f\u0018\u00010&8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R6\u00101\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u001a\u0012\u0004\u0012\u00020\f\u0018\u00010&8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b.\u0010(\u001a\u0004\b/\u0010*\"\u0004\b0\u0010,R\u0016\u00105\u001a\u0002028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00109\u001a\u0002068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b7\u00108R\"\u0010A\u001a\u00020:8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\"\u0010I\u001a\u00020B8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR.\u0010S\u001a\b\u0012\u0004\u0012\u00020K0J8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\bL\u0010M\u0012\u0004\bR\u0010\u000e\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\"\u0010[\u001a\u00020T8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\"\u0010c\u001a\u00020\\8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR\"\u0010k\u001a\u00020d8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010j¨\u0006n"}, d2 = {"Lt9/q;", "Landroidx/recyclerview/widget/RecyclerView;", "Ljp/tokyodisneyresort/portalapp/utils/C0;", "Ln9/W1;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lza/G;", "onAttachedToWindow", "()V", "onDetachedFromWindow", "", "isNeedsForceRefresh", "d", "(Z)V", "e", "g2", "Lv8/v;", "displayType", "j2", "(Lv8/v;)V", "Lkotlin/Function0;", "h1", "LKa/a;", "getOnFinishRefresh", "()LKa/a;", "setOnFinishRefresh", "(LKa/a;)V", "onFinishRefresh", "i1", "getOnRetryRefresh", "setOnRetryRefresh", "onRetryRefresh", "Lkotlin/Function1;", "j1", "LKa/l;", "getOnScheduleRefreshCompletion", "()LKa/l;", "setOnScheduleRefreshCompletion", "(LKa/l;)V", "onScheduleRefreshCompletion", "k1", "getOnRefreshScreenCompleted", "setOnRefreshScreenCompleted", "onRefreshScreenCompleted", "Lt9/d;", "l1", "Lt9/d;", "otherTabAdapter", "Lic/b;", "m1", "Lic/b;", "compositeSubscription", "Ljp/tokyodisneyresort/portalapp/flux/stores/OtherTabContentStoreWrapper;", "n1", "Ljp/tokyodisneyresort/portalapp/flux/stores/OtherTabContentStoreWrapper;", "getStoreWrapper", "()Ljp/tokyodisneyresort/portalapp/flux/stores/OtherTabContentStoreWrapper;", "setStoreWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/OtherTabContentStoreWrapper;)V", "storeWrapper", "Lw8/D3;", "o1", "Lw8/D3;", "getActionCreator", "()Lw8/D3;", "setActionCreator", "(Lw8/D3;)V", "actionCreator", "Lv8/r;", "LC8/F;", "p1", "Lv8/r;", "getAsyncDispatcher", "()Lv8/r;", "setAsyncDispatcher", "(Lv8/r;)V", "getAsyncDispatcher$annotations", "asyncDispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "q1", "Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "getLocationWrapper", "()Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "setLocationWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;)V", "locationWrapper", "Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;", "r1", "Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;", "getUserStoreWrapper", "()Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;", "setUserStoreWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;)V", "userStoreWrapper", "Ls7/U;", "s1", "Ls7/U;", "getGaTracker", "()Ls7/U;", "setGaTracker", "(Ls7/U;)V", "gaTracker", "t1", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class q extends RecyclerView implements C0, W1 {

    /* JADX INFO: renamed from: h1, reason: collision with root package name and from kotlin metadata */
    private a<G> onFinishRefresh;

    /* JADX INFO: renamed from: i1, reason: collision with root package name and from kotlin metadata */
    private a<G> onRetryRefresh;

    /* JADX INFO: renamed from: j1, reason: collision with root package name and from kotlin metadata */
    private l<? super a<G>, G> onScheduleRefreshCompletion;

    /* JADX INFO: renamed from: k1, reason: collision with root package name and from kotlin metadata */
    private l<? super a<G>, G> onRefreshScreenCompleted;

    /* JADX INFO: renamed from: l1, reason: collision with root package name and from kotlin metadata */
    private d otherTabAdapter;

    /* JADX INFO: renamed from: m1, reason: collision with root package name and from kotlin metadata */
    private b compositeSubscription;

    /* JADX INFO: renamed from: n1, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public OtherTabContentStoreWrapper storeWrapper;

    /* JADX INFO: renamed from: o1, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public D3 actionCreator;

    /* JADX INFO: renamed from: p1, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public r<OtherTabContent> asyncDispatcher;

    /* JADX INFO: renamed from: q1, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public LocationStoreWrapper locationWrapper;

    /* JADX INFO: renamed from: r1, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public UserStoreWrapper userStoreWrapper;

    /* JADX INFO: renamed from: s1, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public U gaTracker;

    public /* synthetic */ q(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    private final void g2() {
        Context context = getContext();
        C4448t.e(context, "getContext(...)");
        final d dVar = new d(context);
        dVar.t(new a() { // from class: t9.f
            @Override // Ka.a
            public final Object invoke() {
                return q.h2(this.f54477a, dVar);
            }
        });
        dVar.s(new a() { // from class: t9.g
            @Override // Ka.a
            public final Object invoke() {
                return q.i2(this.f54479a);
            }
        });
        this.otherTabAdapter = dVar;
        dVar.q(getLocationWrapper().getStore().b().getIsInPark());
        d dVar2 = this.otherTabAdapter;
        if (dVar2 == null) {
            C4448t.w("otherTabAdapter");
            dVar2 = null;
        }
        setAdapter(dVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G h2(q qVar, d dVar) {
        LoginSession loginSession = qVar.getUserStoreWrapper().getUserStore().b().getLoginSession();
        if (loginSession == null || !loginSession.f()) {
            W8.a.f12775a.b(new ShowBeforeLoginDialogEvent(1033));
        } else {
            s1.w(qVar, Tvc2WebViewActivity.Companion.b(Tvc2WebViewActivity.INSTANCE, dVar.getContext(), y0.TVC2_RES_BBQ, null, null, 12, null), 1006);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G i2(q qVar) {
        r.g(qVar.getAsyncDispatcher(), new a[]{qVar.getActionCreator().e(qVar.getStoreWrapper().getStore().b().f().size() + 5)}, null, null, 6, null);
        return G.f62060a;
    }

    private final void j2(v displayType) {
        boolean isInPark = getLocationWrapper().getStore().b().getIsInPark();
        d dVar = this.otherTabAdapter;
        if (dVar == null) {
            C4448t.w("otherTabAdapter");
            dVar = null;
        }
        dVar.q(isInPark);
        r.g(getAsyncDispatcher(), new a[]{getActionCreator().c(isInPark, getLocationWrapper().getStore().b().getParkType(), getLocationWrapper().getStore().b().getLatlng(), 5)}, displayType, null, 4, null);
    }

    static /* synthetic */ void k2(q qVar, v vVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            vVar = v.NONE;
        }
        qVar.j2(vVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G l2(q qVar, RequestStatus requestStatus) {
        t progress = requestStatus.getProgress();
        if (requestStatus.getDisplayType() == v.FLOATING_BUTTON && progress == t.SUCCEEDED) {
            qVar.getOnFinishRefresh().invoke();
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m2(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G n2(q qVar, List list) {
        d dVar = qVar.otherTabAdapter;
        d dVar2 = null;
        if (dVar == null) {
            C4448t.w("otherTabAdapter");
            dVar = null;
        }
        dVar.u(qVar.getStoreWrapper().getStore().b().getIsShowFooter());
        d dVar3 = qVar.otherTabAdapter;
        if (dVar3 == null) {
            C4448t.w("otherTabAdapter");
        } else {
            dVar2 = dVar3;
        }
        dVar2.r(list);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o2(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G p2(q qVar, ActivityResultEvent activityResultEvent) {
        int requestCode = activityResultEvent.getRequestCode();
        if (activityResultEvent.getResultCode() != -1) {
            return G.f62060a;
        }
        if (requestCode == 1033) {
            Tvc2WebViewActivity.Companion companion = Tvc2WebViewActivity.INSTANCE;
            Context context = qVar.getContext();
            C4448t.e(context, "getContext(...)");
            s1.w(qVar, Tvc2WebViewActivity.Companion.b(companion, context, y0.TVC2_RES_BBQ, null, null, 12, null), 1006);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q2(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G r2() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G s2() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G t2(q qVar, Long l10) {
        qVar.j2(v.FLOATING_BUTTON);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u2(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    @Override // p180n9.W1
    public void d(boolean isNeedsForceRefresh) {
        k2(this, null, 1, null);
        U.x1(getGaTracker(), "Tab_GuestService", null, 2, null);
        C4877d c4877d = C4877d.f51552a;
        Context context = getContext();
        C4448t.e(context, "getContext(...)");
        c4877d.k(context, EnumC4875b.OTHER_TOP);
    }

    @Override // jp.tokyodisneyresort.portalapp.utils.C0
    public void e() {
        c<R> cVarF = c.y(1000L, TimeUnit.MILLISECONDS).f(new E0());
        final l lVar = new l() { // from class: t9.o
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return q.t2(this.f54485a, (Long) obj);
            }
        };
        cVarF.v(new Xb.b() { // from class: t9.p
            @Override // Xb.b
            public final void a(Object obj) {
                q.u2(lVar, obj);
            }
        });
    }

    public final D3 getActionCreator() {
        D3 d10 = this.actionCreator;
        if (d10 != null) {
            return d10;
        }
        C4448t.w("actionCreator");
        return null;
    }

    public final r<OtherTabContent> getAsyncDispatcher() {
        r<OtherTabContent> rVar = this.asyncDispatcher;
        if (rVar != null) {
            return rVar;
        }
        C4448t.w("asyncDispatcher");
        return null;
    }

    public final U getGaTracker() {
        U u10 = this.gaTracker;
        if (u10 != null) {
            return u10;
        }
        C4448t.w("gaTracker");
        return null;
    }

    public final LocationStoreWrapper getLocationWrapper() {
        LocationStoreWrapper locationStoreWrapper = this.locationWrapper;
        if (locationStoreWrapper != null) {
            return locationStoreWrapper;
        }
        C4448t.w("locationWrapper");
        return null;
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

    public final OtherTabContentStoreWrapper getStoreWrapper() {
        OtherTabContentStoreWrapper otherTabContentStoreWrapper = this.storeWrapper;
        if (otherTabContentStoreWrapper != null) {
            return otherTabContentStoreWrapper;
        }
        C4448t.w("storeWrapper");
        return null;
    }

    public final UserStoreWrapper getUserStoreWrapper() {
        UserStoreWrapper userStoreWrapper = this.userStoreWrapper;
        if (userStoreWrapper != null) {
            return userStoreWrapper;
        }
        C4448t.w("userStoreWrapper");
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        N.i(this, false, 1, null);
        b bVar = new b();
        this.compositeSubscription = bVar;
        c<R> cVarF = getStoreWrapper().getStore().f1167b.f(new E0());
        final l lVar = new l() { // from class: t9.e
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return q.l2(this.f54476a, (RequestStatus) obj);
            }
        };
        h hVarV = cVarF.v(new Xb.b() { // from class: t9.h
            @Override // Xb.b
            public final void a(Object obj) {
                q.m2(lVar, obj);
            }
        });
        C4448t.e(hVarV, "subscribe(...)");
        dc.b.a(bVar, hVarV);
        b bVar2 = this.compositeSubscription;
        if (bVar2 == null) {
            C4448t.w("compositeSubscription");
            bVar2 = null;
        }
        c<R> cVarF2 = getStoreWrapper().getStore().f1170e.f(new E0());
        final l lVar2 = new l() { // from class: t9.i
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return q.n2(this.f54481a, (List) obj);
            }
        };
        h hVarV2 = cVarF2.v(new Xb.b() { // from class: t9.j
            @Override // Xb.b
            public final void a(Object obj) {
                q.o2(lVar2, obj);
            }
        });
        C4448t.e(hVarV2, "subscribe(...)");
        dc.b.a(bVar2, hVarV2);
        b bVar3 = this.compositeSubscription;
        if (bVar3 == null) {
            C4448t.w("compositeSubscription");
            bVar3 = null;
        }
        c cVarF3 = W8.a.f12775a.a(ActivityResultEvent.class).f(new E0());
        final l lVar3 = new l() { // from class: t9.k
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return q.p2(this.f54483a, (ActivityResultEvent) obj);
            }
        };
        h hVarV3 = cVarF3.v(new Xb.b() { // from class: t9.l
            @Override // Xb.b
            public final void a(Object obj) {
                q.q2(lVar3, obj);
            }
        });
        C4448t.e(hVarV3, "subscribe(...)");
        dc.b.a(bVar3, hVarV3);
        g2();
        k2(this, null, 1, null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b bVar = this.compositeSubscription;
        if (bVar == null) {
            C4448t.w("compositeSubscription");
            bVar = null;
        }
        bVar.d();
    }

    public final void setActionCreator(D3 d10) {
        C4448t.f(d10, "<set-?>");
        this.actionCreator = d10;
    }

    public final void setAsyncDispatcher(r<OtherTabContent> rVar) {
        C4448t.f(rVar, "<set-?>");
        this.asyncDispatcher = rVar;
    }

    public final void setGaTracker(U u10) {
        C4448t.f(u10, "<set-?>");
        this.gaTracker = u10;
    }

    public final void setLocationWrapper(LocationStoreWrapper locationStoreWrapper) {
        C4448t.f(locationStoreWrapper, "<set-?>");
        this.locationWrapper = locationStoreWrapper;
    }

    @Override // jp.tokyodisneyresort.portalapp.utils.C0
    public void setOnFinishRefresh(a<G> aVar) {
        C4448t.f(aVar, "<set-?>");
        this.onFinishRefresh = aVar;
    }

    public void setOnRefreshScreenCompleted(l<? super a<G>, G> lVar) {
        this.onRefreshScreenCompleted = lVar;
    }

    @Override // jp.tokyodisneyresort.portalapp.utils.C0
    public void setOnRetryRefresh(a<G> aVar) {
        C4448t.f(aVar, "<set-?>");
        this.onRetryRefresh = aVar;
    }

    public void setOnScheduleRefreshCompletion(l<? super a<G>, G> lVar) {
        this.onScheduleRefreshCompletion = lVar;
    }

    public final void setStoreWrapper(OtherTabContentStoreWrapper otherTabContentStoreWrapper) {
        C4448t.f(otherTabContentStoreWrapper, "<set-?>");
        this.storeWrapper = otherTabContentStoreWrapper;
    }

    public final void setUserStoreWrapper(UserStoreWrapper userStoreWrapper) {
        C4448t.f(userStoreWrapper, "<set-?>");
        this.userStoreWrapper = userStoreWrapper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C4448t.f(context, "context");
        this.onFinishRefresh = new a() { // from class: t9.m
            @Override // Ka.a
            public final Object invoke() {
                return q.r2();
            }
        };
        this.onRetryRefresh = new a() { // from class: t9.n
            @Override // Ka.a
            public final Object invoke() {
                return q.s2();
            }
        };
        p269u7.a.INSTANCE.a(context).f(new C3830s4()).a(this);
        setLayoutManager(new LinearLayoutManager(context, 1, false));
        setHasFixedSize(true);
    }

    public static /* synthetic */ void getAsyncDispatcher$annotations() {
    }
}

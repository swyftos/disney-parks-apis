package p271u9;

import Ka.l;
import L7.N;
import Tb.c;
import Tb.h;
import Y7.LoginSession;
import android.view.View;
import androidx.p013lifecycle.InterfaceC2340m;
import androidx.p013lifecycle.u;
import ic.b;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.Entertainment;
import jp.tokyodisneyresort.portalapp.domain.data.Greeting;
import jp.tokyodisneyresort.portalapp.flux.stores.LocationStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.PlayTabScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.UserStoreWrapper;
import jp.tokyodisneyresort.portalapp.utils.E0;
import p075f8.OpenState;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.InterfaceC4443n;
import p243s7.U;
import p283v8.ActionCreate;
import p283v8.RequestStatus;
import p283v8.d;
import p283v8.v;
import p296w8.L3;
import p311xa.A0;
import p337za.G;
import p337za.InterfaceC5828g;
import p337za.q;

/* JADX INFO: compiled from: PlayTabScreenDelegateImp.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001b\u0010\u0003J\u000f\u0010\u001c\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001c\u0010\u0003R\"\u0010$\u001a\u00020\u001d8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010,\u001a\u00020%8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u00103\u001a\u00020-8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u000b\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u0010:\u001a\u0002048\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001b\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010B\u001a\u00020;8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\"\u0010I\u001a\u00020C8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\r\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\u0016\u0010L\u001a\u00020J8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010KR.\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010M\u001a\u0004\u0018\u00010\u00138\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010\u0016¨\u0006S"}, d2 = {"Lu9/A;", "Lu9/q;", "<init>", "()V", "LL7/N;", "parkType", "Lf8/a;", "openState", "Lv8/v;", "displayType", "Lza/G;", "c", "(LL7/N;Lf8/a;Lv8/v;)V", "f", "(LL7/N;)V", "", "screenName", "g", "(Ljava/lang/String;)V", "Landroid/view/View;", "tabContentView", "N", "(Landroid/view/View;)V", "Landroidx/lifecycle/m;", "owner", "l", "(Landroidx/lifecycle/m;)V", "d", "k", "Ljp/tokyodisneyresort/portalapp/flux/stores/PlayTabScreenStore;", "a", "Ljp/tokyodisneyresort/portalapp/flux/stores/PlayTabScreenStore;", "B", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PlayTabScreenStore;", "setStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PlayTabScreenStore;)V", "store", "Lw8/L3;", "b", "Lw8/L3;", "x", "()Lw8/L3;", "setActionCreator", "(Lw8/L3;)V", "actionCreator", "Lv8/d;", "Lv8/d;", "y", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "A", "()Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "setLocationWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;)V", "locationWrapper", "Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;", "e", "Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;", "D", "()Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;", "setUserStoreWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;)V", "userStoreWrapper", "Ls7/U;", "Ls7/U;", "z", "()Ls7/U;", "setGaTracker", "(Ls7/U;)V", "gaTracker", "Lic/b;", "Lic/b;", "subscriptions", "value", "h", "Landroid/view/View;", "C", "()Landroid/view/View;", "j", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class A implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public PlayTabScreenStore store;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public L3 actionCreator;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public d dispatcher;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public LocationStoreWrapper locationWrapper;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public UserStoreWrapper userStoreWrapper;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public U gaTracker;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private b subscriptions;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private View tabContentView;

    /* JADX INFO: compiled from: PlayTabScreenDelegateImp.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class a implements u, InterfaceC4443n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ l f56636a;

        a(l function) {
            C4448t.f(function, "function");
            this.f56636a = function;
        }

        @Override // p144kotlin.jvm.internal.InterfaceC4443n
        public final InterfaceC5828g<?> a() {
            return this.f56636a;
        }

        @Override // androidx.p013lifecycle.u
        public final /* synthetic */ void b(Object obj) {
            this.f56636a.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof u) && (obj instanceof InterfaceC4443n)) {
                return C4448t.a(a(), ((InterfaceC4443n) obj).a());
            }
            return false;
        }

        public final int hashCode() {
            return a().hashCode();
        }
    }

    @p139k7.a
    public A() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G E(A a10, q qVar) {
        View tabContentView = a10.getTabContentView();
        p pVar = tabContentView instanceof p ? (p) tabContentView : null;
        if (pVar != null) {
            pVar.setContents(qVar);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G F(A a10, N n10) {
        View tabContentView = a10.getTabContentView();
        p pVar = tabContentView instanceof p ? (p) tabContentView : null;
        if (pVar != null) {
            pVar.setParkType(n10);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G G(A a10, RequestStatus requestStatus) {
        View tabContentView = a10.getTabContentView();
        p pVar = tabContentView instanceof p ? (p) tabContentView : null;
        if (pVar != null) {
            pVar.setRequestStatus(requestStatus);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G H(A a10, Boolean bool) {
        View tabContentView = a10.getTabContentView();
        p pVar = tabContentView instanceof p ? (p) tabContentView : null;
        if (pVar != null) {
            pVar.setInPark(bool);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G J(A a10, OpenState openState) {
        View tabContentView = a10.getTabContentView();
        p pVar = tabContentView instanceof p ? (p) tabContentView : null;
        if (pVar != null) {
            pVar.setOpenState(openState);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L(A a10, LoginSession loginSession) {
        View tabContentView = a10.getTabContentView();
        p pVar = tabContentView instanceof p ? (p) tabContentView : null;
        if (pVar != null) {
            pVar.setLoggedIn(Boolean.valueOf(loginSession.f()));
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    public final LocationStoreWrapper A() {
        LocationStoreWrapper locationStoreWrapper = this.locationWrapper;
        if (locationStoreWrapper != null) {
            return locationStoreWrapper;
        }
        C4448t.w("locationWrapper");
        return null;
    }

    public final PlayTabScreenStore B() {
        PlayTabScreenStore playTabScreenStore = this.store;
        if (playTabScreenStore != null) {
            return playTabScreenStore;
        }
        C4448t.w("store");
        return null;
    }

    /* JADX INFO: renamed from: C, reason: from getter */
    public View getTabContentView() {
        return this.tabContentView;
    }

    public final UserStoreWrapper D() {
        UserStoreWrapper userStoreWrapper = this.userStoreWrapper;
        if (userStoreWrapper != null) {
            return userStoreWrapper;
        }
        C4448t.w("userStoreWrapper");
        return null;
    }

    public void N(View tabContentView) {
        p pVar = tabContentView instanceof p ? (p) tabContentView : null;
        if (pVar != null) {
            pVar.setInPark(Boolean.valueOf(A().getStore().b().getIsInPark()));
            pVar.setOpenState(A().getStore().b().getOpenState());
            LoginSession loginSession = D().getUserStore().b().getLoginSession();
            pVar.setLoggedIn(loginSession != null ? Boolean.valueOf(loginSession.f()) : null);
            List<Entertainment> listE = B().F().e();
            if (listE == null) {
                listE = C4423q.k();
            }
            List<Greeting> listE2 = B().G().e();
            if (listE2 == null) {
                listE2 = C4423q.k();
            }
            pVar.setContents(new q<>(listE, listE2));
            pVar.setParkType(B().H().e());
            pVar.setRequestStatus(B().f().e());
        }
    }

    @Override // p271u9.q
    public void c(N parkType, OpenState openState, v displayType) {
        C4448t.f(displayType, "displayType");
        if (parkType == null && (parkType = B().H().e()) == null) {
            parkType = N.TDL;
        }
        if (openState == null) {
            openState = A().getStore().b().getOpenState();
        }
        d.c(y(), new ActionCreate[]{x().b(parkType, openState)}, displayType, null, 4, null);
    }

    @Override // p180n9.Z1
    public void d() {
        b bVar = new b();
        this.subscriptions = bVar;
        c<R> cVarF = A().getStore().f1361c.f(new E0());
        final l lVar = new l() { // from class: u9.r
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return A.H(this.f56713a, (Boolean) obj);
            }
        };
        h hVarV = cVarF.v(new Xb.b() { // from class: u9.s
            @Override // Xb.b
            public final void a(Object obj) {
                A.I(lVar, obj);
            }
        });
        C4448t.e(hVarV, "subscribe(...)");
        dc.b.a(bVar, hVarV);
        b bVar2 = this.subscriptions;
        b bVar3 = null;
        if (bVar2 == null) {
            C4448t.w("subscriptions");
            bVar2 = null;
        }
        c<R> cVarF2 = A().getStore().f1365g.f(new E0());
        final l lVar2 = new l() { // from class: u9.t
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return A.J(this.f56715a, (OpenState) obj);
            }
        };
        h hVarV2 = cVarF2.v(new Xb.b() { // from class: u9.u
            @Override // Xb.b
            public final void a(Object obj) {
                A.K(lVar2, obj);
            }
        });
        C4448t.e(hVarV2, "subscribe(...)");
        dc.b.a(bVar2, hVarV2);
        b bVar4 = this.subscriptions;
        if (bVar4 == null) {
            C4448t.w("subscriptions");
        } else {
            bVar3 = bVar4;
        }
        c<R> cVarF3 = D().getUserStore().f1217c.f(new E0());
        final l lVar3 = new l() { // from class: u9.v
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return A.L(this.f56717a, (LoginSession) obj);
            }
        };
        h hVarV3 = cVarF3.v(new Xb.b() { // from class: u9.w
            @Override // Xb.b
            public final void a(Object obj) {
                A.M(lVar3, obj);
            }
        });
        C4448t.e(hVarV3, "subscribe(...)");
        dc.b.a(bVar3, hVarV3);
    }

    @Override // p271u9.q
    public void f(N parkType) {
        C4448t.f(parkType, "parkType");
        d.c(y(), new ActionCreate[]{x().c(parkType)}, null, null, 6, null);
    }

    @Override // p180n9.Z1
    public void g(String screenName) {
        C4448t.f(screenName, "screenName");
        U.x1(z(), screenName, null, 2, null);
    }

    @Override // p180n9.Z1
    public void j(View view) {
        if (C4448t.a(this.tabContentView, view)) {
            return;
        }
        this.tabContentView = view;
        N(view);
    }

    @Override // p180n9.Z1
    public void k() {
        b bVar = this.subscriptions;
        if (bVar == null) {
            C4448t.w("subscriptions");
            bVar = null;
        }
        bVar.c();
    }

    @Override // p180n9.Z1
    public void l(InterfaceC2340m owner) {
        C4448t.f(owner, "owner");
        A0.j(B().F(), B().G()).i(owner, new a(new l() { // from class: u9.x
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return A.E(this.f56719a, (q) obj);
            }
        }));
        B().H().i(owner, new a(new l() { // from class: u9.y
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return A.F(this.f56720a, (N) obj);
            }
        }));
        B().f().i(owner, new a(new l() { // from class: u9.z
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return A.G(this.f56721a, (RequestStatus) obj);
            }
        }));
    }

    public final L3 x() {
        L3 l10 = this.actionCreator;
        if (l10 != null) {
            return l10;
        }
        C4448t.w("actionCreator");
        return null;
    }

    public final d y() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final U z() {
        U u10 = this.gaTracker;
        if (u10 != null) {
            return u10;
        }
        C4448t.w("gaTracker");
        return null;
    }
}

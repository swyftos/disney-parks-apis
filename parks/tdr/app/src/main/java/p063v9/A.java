package p063v9;

import D8.LocationState;
import D8.User;
import Ka.l;
import O7.N;
import Tb.c;
import Tb.h;
import U7.C1960z0;
import Z7.g;
import android.view.View;
import androidx.lifecycle.m;
import androidx.lifecycle.u;
import g8.a;
import ic.b;
import java.util.List;
import jp.tokyodisneyresort.portalapp.flux.stores.LocationStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.PlayTabScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.UserStoreWrapper;
import jp.tokyodisneyresort.portalapp.utils.C0;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.jvm.internal.InterfaceC1341n;
import p066w8.ActionCreate;
import p066w8.RequestStatus;
import p066w8.d;
import p070x8.C1787l3;
import p079za.G;
import p079za.InterfaceC1967g;
import p079za.q;
import w7.U;

/* JADX INFO: compiled from: PlayTabScreenDelegateImp.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001b\u0010\u0003J\u000f\u0010\u001c\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001c\u0010\u0003R\"\u0010$\u001a\u00020\u001d8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010,\u001a\u00020%8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u00103\u001a\u00020-8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001b\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u0010;\u001a\u0002048\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\"\u0010C\u001a\u00020<8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\"\u0010K\u001a\u00020D8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u0016\u0010N\u001a\u00020L8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010MR.\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010O\u001a\u0004\u0018\u00010\u00138\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010\u0016¨\u0006U"}, d2 = {"Lv9/A;", "Lv9/q;", "<init>", "()V", "LO7/N;", "parkType", "Lg8/a;", "openState", "Lw8/u;", "displayType", "Lza/G;", "m", "(LO7/N;Lg8/a;Lw8/u;)V", "n", "(LO7/N;)V", "", "screenName", "g", "(Ljava/lang/String;)V", "Landroid/view/View;", "tabContentView", "N", "(Landroid/view/View;)V", "Landroidx/lifecycle/m;", "owner", "k", "(Landroidx/lifecycle/m;)V", "c", "j", "Ljp/tokyodisneyresort/portalapp/flux/stores/PlayTabScreenStore;", "a", "Ljp/tokyodisneyresort/portalapp/flux/stores/PlayTabScreenStore;", "B", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PlayTabScreenStore;", "setStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PlayTabScreenStore;)V", "store", "Lx8/l3;", "b", "Lx8/l3;", "x", "()Lx8/l3;", "setActionCreator", "(Lx8/l3;)V", "actionCreator", "Lw8/d;", "Lw8/d;", "y", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "d", "Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "A", "()Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "setLocationWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;)V", "locationWrapper", "Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;", "e", "Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;", "D", "()Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;", "setUserStoreWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;)V", "userStoreWrapper", "Lw7/U;", "f", "Lw7/U;", "z", "()Lw7/U;", "setGaTracker", "(Lw7/U;)V", "gaTracker", "Lic/b;", "Lic/b;", "subscriptions", "value", "h", "Landroid/view/View;", "C", "()Landroid/view/View;", "i", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class A implements q {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @o7.a
    public PlayTabScreenStore store;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @o7.a
    public C1787l3 actionCreator;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @o7.a
    public d dispatcher;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @o7.a
    public LocationStoreWrapper locationWrapper;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @o7.a
    public UserStoreWrapper userStoreWrapper;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @o7.a
    public U gaTracker;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private b subscriptions;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private View tabContentView;

    /* JADX INFO: compiled from: PlayTabScreenDelegateImp.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    static final class a implements u, InterfaceC1341n {
        private final /* synthetic */ l a;

        a(l function) {
            C1346t.f(function, "function");
            this.a = function;
        }

        @Override // p032kotlin.jvm.internal.InterfaceC1341n
        public final InterfaceC1967g<?> a() {
            return this.a;
        }

        public final /* synthetic */ void b(Object obj) {
            this.a.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof u) && (obj instanceof InterfaceC1341n)) {
                return C1346t.a(a(), ((InterfaceC1341n) obj).a());
            }
            return false;
        }

        public final int hashCode() {
            return a().hashCode();
        }
    }

    @o7.a
    public A() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G E(A a2, q qVar) {
        Object tabContentView = a2.getTabContentView();
        p pVar = tabContentView instanceof p ? (p) tabContentView : null;
        if (pVar != null) {
            pVar.setContents(qVar);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G F(A a2, N n) {
        Object tabContentView = a2.getTabContentView();
        p pVar = tabContentView instanceof p ? (p) tabContentView : null;
        if (pVar != null) {
            pVar.setParkType(n);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G G(A a2, RequestStatus requestStatus) {
        Object tabContentView = a2.getTabContentView();
        p pVar = tabContentView instanceof p ? (p) tabContentView : null;
        if (pVar != null) {
            pVar.setRequestStatus(requestStatus);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G H(A a2, Boolean bool) {
        Object tabContentView = a2.getTabContentView();
        p pVar = tabContentView instanceof p ? (p) tabContentView : null;
        if (pVar != null) {
            pVar.setInPark(bool);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G J(A a2, g8.a aVar) {
        Object tabContentView = a2.getTabContentView();
        p pVar = tabContentView instanceof p ? (p) tabContentView : null;
        if (pVar != null) {
            pVar.setOpenState(aVar);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L(A a2, g gVar) {
        Object tabContentView = a2.getTabContentView();
        p pVar = tabContentView instanceof p ? (p) tabContentView : null;
        if (pVar != null) {
            pVar.setLoggedIn(Boolean.valueOf(gVar.f()));
        }
        return G.a;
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
        C1346t.w("locationWrapper");
        return null;
    }

    public final PlayTabScreenStore B() {
        PlayTabScreenStore playTabScreenStore = this.store;
        if (playTabScreenStore != null) {
            return playTabScreenStore;
        }
        C1346t.w("store");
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
        C1346t.w("userStoreWrapper");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void N(View tabContentView) {
        p pVar = tabContentView instanceof p ? (p) tabContentView : null;
        if (pVar != null) {
            pVar.setInPark(Boolean.valueOf(((LocationState) A().getStore().b()).getIsInPark()));
            pVar.setOpenState(((LocationState) A().getStore().b()).getOpenState());
            g loginSession = ((User) D().getUserStore().b()).getLoginSession();
            pVar.setLoggedIn(loginSession != null ? Boolean.valueOf(loginSession.f()) : null);
            List listK = (List) B().F().e();
            if (listK == null) {
                listK = C1321q.k();
            }
            List listK2 = (List) B().G().e();
            if (listK2 == null) {
                listK2 = C1321q.k();
            }
            pVar.setContents(new q<>(listK, listK2));
            pVar.setParkType((N) B().H().e());
            pVar.setRequestStatus((RequestStatus) B().f().e());
        }
    }

    @Override // p042o9.Y1
    public void c() {
        b bVar = new b();
        this.subscriptions = bVar;
        c<R> cVarF = A().getStore().c.f(new C0());
        final l lVar = new l() { // from class: v9.r
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return A.H(this.a, (Boolean) obj);
            }
        };
        h hVarV = cVarF.v(new Xb.b() { // from class: v9.s
            @Override // Xb.b
            public final void a(Object obj) {
                A.I(lVar, obj);
            }
        });
        C1346t.e(hVarV, "subscribe(...)");
        dc.b.a(bVar, hVarV);
        b bVar2 = this.subscriptions;
        b bVar3 = null;
        if (bVar2 == null) {
            C1346t.w("subscriptions");
            bVar2 = null;
        }
        c<R> cVarF2 = A().getStore().g.f(new C0());
        final l lVar2 = new l() { // from class: v9.t
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return A.J(this.a, (a) obj);
            }
        };
        h hVarV2 = cVarF2.v(new Xb.b() { // from class: v9.u
            @Override // Xb.b
            public final void a(Object obj) {
                A.K(lVar2, obj);
            }
        });
        C1346t.e(hVarV2, "subscribe(...)");
        dc.b.a(bVar2, hVarV2);
        b bVar4 = this.subscriptions;
        if (bVar4 == null) {
            C1346t.w("subscriptions");
        } else {
            bVar3 = bVar4;
        }
        c<R> cVarF3 = D().getUserStore().c.f(new C0());
        final l lVar3 = new l() { // from class: v9.v
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return A.L(this.a, (g) obj);
            }
        };
        h hVarV3 = cVarF3.v(new Xb.b() { // from class: v9.w
            @Override // Xb.b
            public final void a(Object obj) {
                A.M(lVar3, obj);
            }
        });
        C1346t.e(hVarV3, "subscribe(...)");
        dc.b.a(bVar3, hVarV3);
    }

    @Override // p042o9.Y1
    public void g(String screenName) {
        C1346t.f(screenName, "screenName");
        z().w1(screenName);
    }

    @Override // p042o9.Y1
    public void i(View view) {
        if (C1346t.a(this.tabContentView, view)) {
            return;
        }
        this.tabContentView = view;
        N(view);
    }

    @Override // p042o9.Y1
    public void j() {
        b bVar = this.subscriptions;
        if (bVar == null) {
            C1346t.w("subscriptions");
            bVar = null;
        }
        bVar.c();
    }

    @Override // p042o9.Y1
    public void k(m owner) {
        C1346t.f(owner, "owner");
        C1960z0.j(B().F(), B().G()).i(owner, new a(new l() { // from class: v9.x
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return A.E(this.a, (q) obj);
            }
        }));
        B().H().i(owner, new a(new l() { // from class: v9.y
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return A.F(this.a, (N) obj);
            }
        }));
        B().f().i(owner, new a(new l() { // from class: v9.z
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return A.G(this.a, (RequestStatus) obj);
            }
        }));
    }

    @Override // p063v9.q
    public void m(N parkType, g8.a openState, p066w8.u displayType) {
        C1346t.f(displayType, "displayType");
        if (parkType == null && (parkType = (N) B().H().e()) == null) {
            parkType = N.b;
        }
        if (openState == null) {
            openState = ((LocationState) A().getStore().b()).getOpenState();
        }
        d.c(y(), new ActionCreate[]{x().b(parkType, openState)}, displayType, null, 4, null);
    }

    @Override // p063v9.q
    public void n(N parkType) {
        C1346t.f(parkType, "parkType");
        d.c(y(), new ActionCreate[]{x().c(parkType)}, null, null, 6, null);
    }

    public final C1787l3 x() {
        C1787l3 c1787l3 = this.actionCreator;
        if (c1787l3 != null) {
            return c1787l3;
        }
        C1346t.w("actionCreator");
        return null;
    }

    public final d y() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final U z() {
        U u = this.gaTracker;
        if (u != null) {
            return u;
        }
        C1346t.w("gaTracker");
        return null;
    }
}

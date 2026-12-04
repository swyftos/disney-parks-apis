package p045p9;

import B8.b;
import D8.LocationState;
import G7.I;
import Ka.l;
import Tb.c;
import Tb.h;
import android.view.View;
import androidx.lifecycle.m;
import androidx.lifecycle.u;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.Shop;
import jp.tokyodisneyresort.portalapp.flux.stores.BuyTabScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.LocationStoreWrapper;
import jp.tokyodisneyresort.portalapp.utils.C0;
import jp.tokyodisneyresort.portalapp.utils.C1274c0;
import o7.a;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.jvm.internal.InterfaceC1341n;
import p066w8.ActionCreate;
import p066w8.RequestStatus;
import p066w8.d;
import p070x8.C1814p;
import p079za.G;
import p079za.InterfaceC1967g;
import w7.U;

/* JADX INFO: compiled from: BuyTabScreenDelegateImp.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 M2\u00020\u0001:\u0001\u001eB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u0003J\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001c\u0010\u0003R\"\u0010$\u001a\u00020\u001d8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010+\u001a\u00020%8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u00102\u001a\u00020,8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\r\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u0010:\u001a\u0002038\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010B\u001a\u00020;8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u0016\u0010E\u001a\u00020C8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010DR\u0018\u0010H\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010GR.\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010I\u001a\u0004\u0018\u00010\u00048\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010\b¨\u0006N"}, d2 = {"Lp9/F;", "Lp9/u;", "<init>", "()V", "Landroid/view/View;", "tabContentView", "Lza/G;", "N", "(Landroid/view/View;)V", "Landroidx/lifecycle/m;", "owner", "k", "(Landroidx/lifecycle/m;)V", "c", "j", "", "screenName", "g", "(Ljava/lang/String;)V", "", "displayCount", "Lw8/u;", "displayType", "f", "(ILw8/u;)V", "requestDisplayCount", "h", "(I)V", "b", "Ljp/tokyodisneyresort/portalapp/flux/stores/BuyTabScreenStore;", "a", "Ljp/tokyodisneyresort/portalapp/flux/stores/BuyTabScreenStore;", "C", "()Ljp/tokyodisneyresort/portalapp/flux/stores/BuyTabScreenStore;", "setStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/BuyTabScreenStore;)V", "store", "Lx8/p;", "Lx8/p;", "y", "()Lx8/p;", "setActionCreator", "(Lx8/p;)V", "actionCreator", "Lw8/d;", "Lw8/d;", "z", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "d", "Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "B", "()Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "setLocationWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;)V", "locationWrapper", "Lw7/U;", "e", "Lw7/U;", "A", "()Lw7/U;", "setGaTracker", "(Lw7/U;)V", "gaTracker", "Lic/b;", "Lic/b;", "subscriptions", "Lp9/t;", "Lp9/t;", "buyTabContentView", "value", "Landroid/view/View;", "getTabContentView", "()Landroid/view/View;", "i", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class F implements u {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @a
    public BuyTabScreenStore store;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @a
    public C1814p actionCreator;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @a
    public d dispatcher;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @a
    public LocationStoreWrapper locationWrapper;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @a
    public U gaTracker;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private ic.b subscriptions;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private t buyTabContentView;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private View tabContentView;

    /* JADX INFO: compiled from: BuyTabScreenDelegateImp.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    static final class b implements u, InterfaceC1341n {
        private final /* synthetic */ l a;

        b(l function) {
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

    @a
    public F() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G D(F f, List list) {
        t tVar = f.buyTabContentView;
        if (tVar != null) {
            tVar.setShops(list);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G E(F f, Boolean bool) {
        t tVar = f.buyTabContentView;
        if (tVar != null) {
            tVar.setShowFooter(bool);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G F(F f, RequestStatus requestStatus) {
        t tVar = f.buyTabContentView;
        if (tVar != null) {
            tVar.setRequestStatus(requestStatus);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G G(F f, I i) {
        t tVar = f.buyTabContentView;
        if (tVar != null) {
            C1346t.c(i);
            tVar.setRecommendGoodsInformation(i);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G H(F f, String str) {
        t tVar = f.buyTabContentView;
        if (tVar != null) {
            C1346t.c(str);
            tVar.p2(str);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G I(F f, B8.b bVar) {
        t tVar;
        String errorTag = bVar.getErrorTag();
        if (C1346t.a(errorTag, "error_tag_tps_token")) {
            t tVar2 = f.buyTabContentView;
            if (tVar2 != null) {
                C1346t.c(bVar);
                tVar2.m2(bVar);
            }
        } else if (C1346t.a(errorTag, "error_tag_recommend_goods_none") && (tVar = f.buyTabContentView) != null) {
            tVar.l2();
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K(F f, Boolean bool) {
        t tVar = f.buyTabContentView;
        if (tVar != null) {
            tVar.setInPark(bool);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G M(F f, g8.a aVar) {
        t tVar = f.buyTabContentView;
        if (tVar != null) {
            tVar.setOpenState(aVar);
        }
        return G.a;
    }

    public final U A() {
        U u = this.gaTracker;
        if (u != null) {
            return u;
        }
        C1346t.w("gaTracker");
        return null;
    }

    public final LocationStoreWrapper B() {
        LocationStoreWrapper locationStoreWrapper = this.locationWrapper;
        if (locationStoreWrapper != null) {
            return locationStoreWrapper;
        }
        C1346t.w("locationWrapper");
        return null;
    }

    public final BuyTabScreenStore C() {
        BuyTabScreenStore buyTabScreenStore = this.store;
        if (buyTabScreenStore != null) {
            return buyTabScreenStore;
        }
        C1346t.w("store");
        return null;
    }

    public void N(View tabContentView) {
        t tVar = this.buyTabContentView;
        if (tVar != null) {
            tVar.setInPark(Boolean.valueOf(((LocationState) B().getStore().b()).getIsInPark()));
            tVar.setOpenState(((LocationState) B().getStore().b()).getOpenState());
            List<? extends Shop> listK = (List) C().K().e();
            if (listK == null) {
                listK = C1321q.k();
            }
            tVar.setShops(listK);
            tVar.setShowFooter((Boolean) C().M().e());
            tVar.setRequestStatus((RequestStatus) C().f().e());
        }
    }

    @Override // p045p9.u
    public void b() {
        d.c(z(), new ActionCreate[]{y().g()}, null, "error_tag_tps_token", 2, null);
    }

    @Override // p042o9.Y1
    public void c() {
        ic.b bVar = new ic.b();
        this.subscriptions = bVar;
        c<R> cVarF = B().getStore().c.f(new C0());
        final l lVar = new l() { // from class: p9.B
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return F.K(this.a, (Boolean) obj);
            }
        };
        h hVarV = cVarF.v(new Xb.b() { // from class: p9.C
            @Override // Xb.b
            public final void a(Object obj) {
                F.L(lVar, obj);
            }
        });
        C1346t.e(hVarV, "subscribe(...)");
        dc.b.a(bVar, hVarV);
        ic.b bVar2 = this.subscriptions;
        if (bVar2 == null) {
            C1346t.w("subscriptions");
            bVar2 = null;
        }
        c<R> cVarF2 = B().getStore().g.f(new C0());
        final l lVar2 = new l() { // from class: p9.D
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return F.M(this.a, (g8.a) obj);
            }
        };
        h hVarV2 = cVarF2.v(new Xb.b() { // from class: p9.E
            @Override // Xb.b
            public final void a(Object obj) {
                F.J(lVar2, obj);
            }
        });
        C1346t.e(hVarV2, "subscribe(...)");
        dc.b.a(bVar2, hVarV2);
    }

    @Override // p045p9.u
    public void f(int displayCount, p066w8.u displayType) {
        C1346t.f(displayType, "displayType");
        d.c(z(), new ActionCreate[]{y().d(((LocationState) B().getStore().b()).getIsInPark(), ((LocationState) B().getStore().b()).getParkType(), ((LocationState) B().getStore().b()).getLatlng(), displayCount)}, displayType, null, 4, null);
        if (C1274c0.a.c()) {
            d.c(z(), new ActionCreate[]{y().f()}, null, displayType == p066w8.u.NONE ? "error_tag_recommend_goods_none" : "error_tag_recommend_goods_floating_button", 2, null);
        }
    }

    @Override // p042o9.Y1
    public void g(String screenName) {
        C1346t.f(screenName, "screenName");
        A().w1(screenName);
    }

    @Override // p045p9.u
    public void h(int requestDisplayCount) {
        d.c(z(), new ActionCreate[]{y().e(requestDisplayCount)}, null, null, 6, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p042o9.Y1
    public void i(View view) {
        if (C1346t.a(this.tabContentView, view)) {
            return;
        }
        this.tabContentView = view;
        this.buyTabContentView = view instanceof t ? (t) view : null;
        N(view);
    }

    @Override // p042o9.Y1
    public void j() {
        ic.b bVar = this.subscriptions;
        if (bVar == null) {
            C1346t.w("subscriptions");
            bVar = null;
        }
        bVar.c();
    }

    @Override // p042o9.Y1
    public void k(m owner) {
        C1346t.f(owner, "owner");
        C().K().i(owner, new b(new l() { // from class: p9.v
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return F.D(this.a, (List) obj);
            }
        }));
        C().M().i(owner, new b(new l() { // from class: p9.w
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return F.E(this.a, (Boolean) obj);
            }
        }));
        C().f().i(owner, new b(new l() { // from class: p9.x
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return F.F(this.a, (RequestStatus) obj);
            }
        }));
        C().J().i(owner, new b(new l() { // from class: p9.y
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return F.G(this.a, (I) obj);
            }
        }));
        C().L().i(owner, new b(new l() { // from class: p9.z
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return F.H(this.a, (String) obj);
            }
        }));
        C().a().i(owner, new b(new l() { // from class: p9.A
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return F.I(this.a, (b) obj);
            }
        }));
    }

    public final C1814p y() {
        C1814p c1814p = this.actionCreator;
        if (c1814p != null) {
            return c1814p;
        }
        C1346t.w("actionCreator");
        return null;
    }

    public final d z() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }
}

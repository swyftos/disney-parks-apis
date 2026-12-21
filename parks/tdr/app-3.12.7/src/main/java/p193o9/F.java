package p193o9;

import A8.b;
import D7.RecommendGoodsResponse;
import Ka.l;
import Tb.c;
import Tb.h;
import android.view.View;
import androidx.p013lifecycle.InterfaceC2340m;
import androidx.p013lifecycle.u;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.Shop;
import jp.tokyodisneyresort.portalapp.flux.stores.BuyTabScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.LocationStoreWrapper;
import jp.tokyodisneyresort.portalapp.utils.C4369e0;
import jp.tokyodisneyresort.portalapp.utils.E0;
import p075f8.OpenState;
import p139k7.a;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.InterfaceC4443n;
import p243s7.U;
import p283v8.ActionCreate;
import p283v8.RequestStatus;
import p283v8.d;
import p283v8.v;
import p296w8.C5569p;
import p337za.G;
import p337za.InterfaceC5828g;

/* JADX INFO: compiled from: BuyTabScreenDelegateImp.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001eB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u0003J\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001c\u0010\u0003R\"\u0010$\u001a\u00020\u001d8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010+\u001a\u00020%8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u00103\u001a\u00020,8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u0010:\u001a\u0002048\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\r\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010B\u001a\u00020;8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u0016\u0010F\u001a\u00020C8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010I\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010HR.\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010J\u001a\u0004\u0018\u00010\u00048\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010\b¨\u0006P"}, d2 = {"Lo9/F;", "Lo9/u;", "<init>", "()V", "Landroid/view/View;", "tabContentView", "Lza/G;", "N", "(Landroid/view/View;)V", "Landroidx/lifecycle/m;", "owner", "l", "(Landroidx/lifecycle/m;)V", "d", "k", "", "screenName", "g", "(Ljava/lang/String;)V", "", "displayCount", "Lv8/v;", "displayType", "n", "(ILv8/v;)V", "requestDisplayCount", "i", "(I)V", "b", "Ljp/tokyodisneyresort/portalapp/flux/stores/BuyTabScreenStore;", "a", "Ljp/tokyodisneyresort/portalapp/flux/stores/BuyTabScreenStore;", "C", "()Ljp/tokyodisneyresort/portalapp/flux/stores/BuyTabScreenStore;", "setStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/BuyTabScreenStore;)V", "store", "Lw8/p;", "Lw8/p;", "y", "()Lw8/p;", "setActionCreator", "(Lw8/p;)V", "actionCreator", "Lv8/d;", "c", "Lv8/d;", "z", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "B", "()Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "setLocationWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;)V", "locationWrapper", "Ls7/U;", "e", "Ls7/U;", "A", "()Ls7/U;", "setGaTracker", "(Ls7/U;)V", "gaTracker", "Lic/b;", "f", "Lic/b;", "subscriptions", "Lo9/t;", "Lo9/t;", "buyTabContentView", "value", "h", "Landroid/view/View;", "getTabContentView", "()Landroid/view/View;", "j", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class F implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @a
    public BuyTabScreenStore store;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @a
    public C5569p actionCreator;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @a
    public d dispatcher;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @a
    public LocationStoreWrapper locationWrapper;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @a
    public U gaTracker;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private ic.b subscriptions;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private t buyTabContentView;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private View tabContentView;

    /* JADX INFO: compiled from: BuyTabScreenDelegateImp.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class b implements u, InterfaceC4443n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ l f49540a;

        b(l function) {
            C4448t.f(function, "function");
            this.f49540a = function;
        }

        @Override // p144kotlin.jvm.internal.InterfaceC4443n
        public final InterfaceC5828g<?> a() {
            return this.f49540a;
        }

        @Override // androidx.p013lifecycle.u
        public final /* synthetic */ void b(Object obj) {
            this.f49540a.invoke(obj);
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

    @a
    public F() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G D(F f10, List list) {
        t tVar = f10.buyTabContentView;
        if (tVar != null) {
            tVar.setShops(list);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G E(F f10, Boolean bool) {
        t tVar = f10.buyTabContentView;
        if (tVar != null) {
            tVar.setShowFooter(bool);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G F(F f10, RequestStatus requestStatus) {
        t tVar = f10.buyTabContentView;
        if (tVar != null) {
            tVar.setRequestStatus(requestStatus);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G G(F f10, RecommendGoodsResponse recommendGoodsResponse) {
        t tVar = f10.buyTabContentView;
        if (tVar != null) {
            C4448t.c(recommendGoodsResponse);
            tVar.setRecommendGoodsInformation(recommendGoodsResponse);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G H(F f10, String str) {
        t tVar = f10.buyTabContentView;
        if (tVar != null) {
            C4448t.c(str);
            tVar.p2(str);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G I(F f10, A8.b bVar) {
        t tVar;
        String errorTag = bVar.getErrorTag();
        if (C4448t.a(errorTag, "error_tag_tps_token")) {
            t tVar2 = f10.buyTabContentView;
            if (tVar2 != null) {
                C4448t.c(bVar);
                tVar2.m2(bVar);
            }
        } else if (C4448t.a(errorTag, "error_tag_recommend_goods_none") && (tVar = f10.buyTabContentView) != null) {
            tVar.l2();
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K(F f10, Boolean bool) {
        t tVar = f10.buyTabContentView;
        if (tVar != null) {
            tVar.setInPark(bool);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G M(F f10, OpenState openState) {
        t tVar = f10.buyTabContentView;
        if (tVar != null) {
            tVar.setOpenState(openState);
        }
        return G.f62060a;
    }

    public final U A() {
        U u10 = this.gaTracker;
        if (u10 != null) {
            return u10;
        }
        C4448t.w("gaTracker");
        return null;
    }

    public final LocationStoreWrapper B() {
        LocationStoreWrapper locationStoreWrapper = this.locationWrapper;
        if (locationStoreWrapper != null) {
            return locationStoreWrapper;
        }
        C4448t.w("locationWrapper");
        return null;
    }

    public final BuyTabScreenStore C() {
        BuyTabScreenStore buyTabScreenStore = this.store;
        if (buyTabScreenStore != null) {
            return buyTabScreenStore;
        }
        C4448t.w("store");
        return null;
    }

    public void N(View tabContentView) {
        t tVar = this.buyTabContentView;
        if (tVar != null) {
            tVar.setInPark(Boolean.valueOf(B().getStore().b().getIsInPark()));
            tVar.setOpenState(B().getStore().b().getOpenState());
            List<Shop> listE = C().K().e();
            if (listE == null) {
                listE = C4423q.k();
            }
            tVar.setShops(listE);
            tVar.setShowFooter(C().M().e());
            tVar.setRequestStatus(C().f().e());
        }
    }

    @Override // p193o9.u
    public void b() {
        d.c(z(), new ActionCreate[]{y().g()}, null, "error_tag_tps_token", 2, null);
    }

    @Override // p180n9.Z1
    public void d() {
        ic.b bVar = new ic.b();
        this.subscriptions = bVar;
        c<R> cVarF = B().getStore().f1361c.f(new E0());
        final l lVar = new l() { // from class: o9.B
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return F.K(this.f49527a, (Boolean) obj);
            }
        };
        h hVarV = cVarF.v(new Xb.b() { // from class: o9.C
            @Override // Xb.b
            public final void a(Object obj) {
                F.L(lVar, obj);
            }
        });
        C4448t.e(hVarV, "subscribe(...)");
        dc.b.a(bVar, hVarV);
        ic.b bVar2 = this.subscriptions;
        if (bVar2 == null) {
            C4448t.w("subscriptions");
            bVar2 = null;
        }
        c<R> cVarF2 = B().getStore().f1365g.f(new E0());
        final l lVar2 = new l() { // from class: o9.D
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return F.M(this.f49529a, (OpenState) obj);
            }
        };
        h hVarV2 = cVarF2.v(new Xb.b() { // from class: o9.E
            @Override // Xb.b
            public final void a(Object obj) {
                F.J(lVar2, obj);
            }
        });
        C4448t.e(hVarV2, "subscribe(...)");
        dc.b.a(bVar2, hVarV2);
    }

    @Override // p180n9.Z1
    public void g(String screenName) {
        C4448t.f(screenName, "screenName");
        U.x1(A(), screenName, null, 2, null);
    }

    @Override // p193o9.u
    public void i(int requestDisplayCount) {
        d.c(z(), new ActionCreate[]{y().e(requestDisplayCount)}, null, null, 6, null);
    }

    @Override // p180n9.Z1
    public void j(View view) {
        if (C4448t.a(this.tabContentView, view)) {
            return;
        }
        this.tabContentView = view;
        this.buyTabContentView = view instanceof t ? (t) view : null;
        N(view);
    }

    @Override // p180n9.Z1
    public void k() {
        ic.b bVar = this.subscriptions;
        if (bVar == null) {
            C4448t.w("subscriptions");
            bVar = null;
        }
        bVar.c();
    }

    @Override // p180n9.Z1
    public void l(InterfaceC2340m owner) {
        C4448t.f(owner, "owner");
        C().K().i(owner, new b(new l() { // from class: o9.v
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return F.D(this.f49602a, (List) obj);
            }
        }));
        C().M().i(owner, new b(new l() { // from class: o9.w
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return F.E(this.f49603a, (Boolean) obj);
            }
        }));
        C().f().i(owner, new b(new l() { // from class: o9.x
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return F.F(this.f49604a, (RequestStatus) obj);
            }
        }));
        C().J().i(owner, new b(new l() { // from class: o9.y
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return F.G(this.f49605a, (RecommendGoodsResponse) obj);
            }
        }));
        C().L().i(owner, new b(new l() { // from class: o9.z
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return F.H(this.f49606a, (String) obj);
            }
        }));
        C().a().i(owner, new b(new l() { // from class: o9.A
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return F.I(this.f49526a, (b) obj);
            }
        }));
    }

    @Override // p193o9.u
    public void n(int displayCount, v displayType) {
        C4448t.f(displayType, "displayType");
        d.c(z(), new ActionCreate[]{y().d(B().getStore().b().getIsInPark(), B().getStore().b().getParkType(), B().getStore().b().getLatlng(), displayCount)}, displayType, null, 4, null);
        if (C4369e0.f46862a.c()) {
            d.c(z(), new ActionCreate[]{y().f()}, null, displayType == v.NONE ? "error_tag_recommend_goods_none" : "error_tag_recommend_goods_floating_button", 2, null);
        }
    }

    public final C5569p y() {
        C5569p c5569p = this.actionCreator;
        if (c5569p != null) {
            return c5569p;
        }
        C4448t.w("actionCreator");
        return null;
    }

    public final d z() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }
}

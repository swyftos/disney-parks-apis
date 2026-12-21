package p206p9;

import Ka.l;
import L7.N;
import L7.y0;
import Tb.h;
import X8.ActivityResultEvent;
import X8.C;
import X8.ShowBeforeLoginDialogEvent;
import Y7.LoginSession;
import android.content.Context;
import android.view.View;
import androidx.appcompat.app.c;
import androidx.p013lifecycle.InterfaceC2340m;
import androidx.p013lifecycle.u;
import com.google.android.gms.maps.model.LatLng;
import ic.b;
import io.realm.W;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsInfo;
import jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsSalesFacility;
import jp.tokyodisneyresort.portalapp.domain.data.Restaurant;
import jp.tokyodisneyresort.portalapp.flux.stores.EatTabScreenStore;
import jp.tokyodisneyresort.portalapp.flux.stores.LocationStoreWrapper;
import jp.tokyodisneyresort.portalapp.flux.stores.UserStoreWrapper;
import jp.tokyodisneyresort.portalapp.ui.recommendfoodsdetail.RecommendFoodsDetailActivity;
import jp.tokyodisneyresort.portalapp.ui.webview.Tvc2WebViewActivity;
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
import p296w8.E;
import p311xa.A0;
import p311xa.E0;
import p337za.G;
import p337za.InterfaceC5828g;

/* JADX INFO: compiled from: EatTabScreenDelegateImp.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u0003J\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u001e\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010&\u001a\u00020\u001f8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010.\u001a\u00020'8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u00105\u001a\u00020/8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\r\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u0010=\u001a\u0002068\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010E\u001a\u00020>8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u0016\u0010H\u001a\u00020F8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010GR.\u0010N\u001a\u0004\u0018\u00010\u00042\b\u0010I\u001a\u0004\u0018\u00010\u00048\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010\bR(\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00060O8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\b\u0018\u0010R\"\u0004\bS\u0010TR(\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00060O8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bM\u0010Q\u001a\u0004\b7\u0010R\"\u0004\bV\u0010TR.\u0010_\u001a\u000e\u0012\u0004\u0012\u00020Y\u0012\u0004\u0012\u00020\u00060X8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^¨\u0006`"}, d2 = {"Lp9/H;", "Lp9/q;", "<init>", "()V", "Landroid/view/View;", "contentView", "Lza/G;", "b0", "(Landroid/view/View;)V", "Landroidx/lifecycle/m;", "owner", "l", "(Landroidx/lifecycle/m;)V", "d", "k", "", "screenName", "g", "(Ljava/lang/String;)V", "Lv8/v;", "displayType", "h", "(Lv8/v;)V", "Ljp/tokyodisneyresort/portalapp/flux/stores/EatTabScreenStore;", "a", "Ljp/tokyodisneyresort/portalapp/flux/stores/EatTabScreenStore;", "I", "()Ljp/tokyodisneyresort/portalapp/flux/stores/EatTabScreenStore;", "setStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/EatTabScreenStore;)V", "store", "Lw8/E;", "b", "Lw8/E;", "E", "()Lw8/E;", "setActionCreator", "(Lw8/E;)V", "actionCreator", "Lv8/d;", "c", "Lv8/d;", "F", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "H", "()Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "setLocationWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;)V", "locationWrapper", "Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;", "e", "Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;", "K", "()Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;", "setUserStoreWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;)V", "userStoreWrapper", "Ls7/U;", "f", "Ls7/U;", "G", "()Ls7/U;", "setGaTracker", "(Ls7/U;)V", "gaTracker", "Lic/b;", "Lic/b;", "subscriptions", "value", "Landroid/view/View;", "J", "()Landroid/view/View;", "j", "tabContentView", "Lkotlin/Function0;", "i", "LKa/a;", "()LKa/a;", "setOnRestaurantReservationSelectListener", "(LKa/a;)V", "onRestaurantReservationSelectListener", "setOnShowRestaurantReservationSelectListener", "onShowRestaurantReservationSelectListener", "Lkotlin/Function1;", "Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsInfo;", "LKa/l;", "m", "()LKa/l;", "setOnClickRecommendFoodsListener", "(LKa/l;)V", "onClickRecommendFoodsListener", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class H implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public EatTabScreenStore store;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public E actionCreator;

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

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private Ka.a<G> onRestaurantReservationSelectListener = new Ka.a() { // from class: p9.r
        @Override // Ka.a
        public final Object invoke() {
            return H.P(this.f50235a);
        }
    };

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private Ka.a<G> onShowRestaurantReservationSelectListener = new Ka.a() { // from class: p9.y
        @Override // Ka.a
        public final Object invoke() {
            return H.Q(this.f50242a);
        }
    };

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private l<? super RecommendFoodsInfo, G> onClickRecommendFoodsListener = new l() { // from class: p9.z
        @Override // Ka.l
        public final Object invoke(Object obj) {
            return H.O(this.f50243a, (RecommendFoodsInfo) obj);
        }
    };

    /* JADX INFO: compiled from: EatTabScreenDelegateImp.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class a implements u, InterfaceC4443n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ l f50159a;

        a(l function) {
            C4448t.f(function, "function");
            this.f50159a = function;
        }

        @Override // p144kotlin.jvm.internal.InterfaceC4443n
        public final InterfaceC5828g<?> a() {
            return this.f50159a;
        }

        @Override // androidx.p013lifecycle.u
        public final /* synthetic */ void b(Object obj) {
            this.f50159a.invoke(obj);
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
    public H() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L(H h10, List list) {
        View tabContentView = h10.getTabContentView();
        C4818h c4818h = tabContentView instanceof C4818h ? (C4818h) tabContentView : null;
        if (c4818h != null) {
            C4448t.c(list);
            c4818h.setRecommendFoodsInfoList(list);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G M(H h10, List it) {
        C4448t.f(it, "it");
        View tabContentView = h10.getTabContentView();
        C4818h c4818h = tabContentView instanceof C4818h ? (C4818h) tabContentView : null;
        if (c4818h != null) {
            c4818h.setRestaurants(it);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G N(H h10, RequestStatus it) {
        C4448t.f(it, "it");
        View tabContentView = h10.getTabContentView();
        C4818h c4818h = tabContentView instanceof C4818h ? (C4818h) tabContentView : null;
        if (c4818h != null) {
            c4818h.setRequestStatus(it);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G O(H h10, RecommendFoodsInfo recommendFoodsInfo) {
        C4448t.f(recommendFoodsInfo, "recommendFoodsInfo");
        View tabContentView = h10.getTabContentView();
        Context context = tabContentView != null ? tabContentView.getContext() : null;
        c cVar = context instanceof c ? (c) context : null;
        if (cVar != null) {
            W<RecommendFoodsSalesFacility> wMn = recommendFoodsInfo.Mn();
            ArrayList arrayList = new ArrayList(C4423q.v(wMn, 10));
            Iterator<RecommendFoodsSalesFacility> it = wMn.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().a4());
            }
            cVar.startActivityForResult(RecommendFoodsDetailActivity.INSTANCE.a(cVar, recommendFoodsInfo.In(), (String[]) arrayList.toArray(new String[0])), 1042);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G P(H h10) {
        View tabContentView = h10.getTabContentView();
        Context context = tabContentView != null ? tabContentView.getContext() : null;
        c cVar = context instanceof c ? (c) context : null;
        if (cVar != null) {
            LoginSession loginSession = h10.K().getUserStore().b().getLoginSession();
            if (loginSession == null || !loginSession.f()) {
                W8.a.f12775a.b(new ShowBeforeLoginDialogEvent(1028));
            } else {
                cVar.startActivityForResult(Tvc2WebViewActivity.Companion.b(Tvc2WebViewActivity.INSTANCE, cVar, y0.TVC2_RES_RESTAURANT, new Date(), null, 8, null), 1005);
            }
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Q(H h10) {
        View tabContentView = h10.getTabContentView();
        Context context = tabContentView != null ? tabContentView.getContext() : null;
        c cVar = context instanceof c ? (c) context : null;
        if (cVar != null) {
            LoginSession loginSession = h10.K().getUserStore().b().getLoginSession();
            if (loginSession == null || !loginSession.f()) {
                W8.a.f12775a.b(new ShowBeforeLoginDialogEvent(1029));
            } else {
                cVar.startActivityForResult(Tvc2WebViewActivity.Companion.b(Tvc2WebViewActivity.INSTANCE, cVar, y0.TVC2_RES_SHOWRESTAURANT, new Date(), null, 8, null), 1005);
            }
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G R(H h10, Boolean bool) {
        View tabContentView = h10.getTabContentView();
        C4818h c4818h = tabContentView instanceof C4818h ? (C4818h) tabContentView : null;
        if (c4818h != null) {
            c4818h.setInPark(bool);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G T(H h10, OpenState openState) {
        View tabContentView = h10.getTabContentView();
        C4818h c4818h = tabContentView instanceof C4818h ? (C4818h) tabContentView : null;
        if (c4818h != null) {
            c4818h.setOpenState(openState);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G V(H h10, N n10) {
        View tabContentView = h10.getTabContentView();
        C4818h c4818h = tabContentView instanceof C4818h ? (C4818h) tabContentView : null;
        if (c4818h != null) {
            c4818h.setParkType(n10);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G X(H h10, C c10) {
        LatLng latLngE = h10.I().F().e();
        if (latLngE != null) {
            N nK = E0.k(latLngE);
            d.c(h10.F(), new ActionCreate[]{h10.E().d(nK != null, nK, latLngE)}, null, null, 6, null);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Z(H h10, ActivityResultEvent activityResultEvent) {
        int requestCode = activityResultEvent.getRequestCode();
        if (activityResultEvent.getResultCode() != -1) {
            return G.f62060a;
        }
        if (requestCode == 1028) {
            View tabContentView = h10.getTabContentView();
            Context context = tabContentView != null ? tabContentView.getContext() : null;
            c cVar = context instanceof c ? (c) context : null;
            if (cVar != null) {
                cVar.startActivityForResult(Tvc2WebViewActivity.Companion.b(Tvc2WebViewActivity.INSTANCE, cVar, y0.TVC2_RES_RESTAURANT, new Date(), null, 8, null), 1005);
            }
        } else if (requestCode == 1029) {
            View tabContentView2 = h10.getTabContentView();
            Context context2 = tabContentView2 != null ? tabContentView2.getContext() : null;
            c cVar2 = context2 instanceof c ? (c) context2 : null;
            if (cVar2 != null) {
                cVar2.startActivityForResult(Tvc2WebViewActivity.Companion.b(Tvc2WebViewActivity.INSTANCE, cVar2, y0.TVC2_RES_SHOWRESTAURANT, new Date(), null, 8, null), 1005);
            }
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a0(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    public final E E() {
        E e10 = this.actionCreator;
        if (e10 != null) {
            return e10;
        }
        C4448t.w("actionCreator");
        return null;
    }

    public final d F() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final U G() {
        U u10 = this.gaTracker;
        if (u10 != null) {
            return u10;
        }
        C4448t.w("gaTracker");
        return null;
    }

    public final LocationStoreWrapper H() {
        LocationStoreWrapper locationStoreWrapper = this.locationWrapper;
        if (locationStoreWrapper != null) {
            return locationStoreWrapper;
        }
        C4448t.w("locationWrapper");
        return null;
    }

    public final EatTabScreenStore I() {
        EatTabScreenStore eatTabScreenStore = this.store;
        if (eatTabScreenStore != null) {
            return eatTabScreenStore;
        }
        C4448t.w("store");
        return null;
    }

    /* JADX INFO: renamed from: J, reason: from getter */
    public View getTabContentView() {
        return this.tabContentView;
    }

    public final UserStoreWrapper K() {
        UserStoreWrapper userStoreWrapper = this.userStoreWrapper;
        if (userStoreWrapper != null) {
            return userStoreWrapper;
        }
        C4448t.w("userStoreWrapper");
        return null;
    }

    @Override // p206p9.q
    public Ka.a<G> a() {
        return this.onRestaurantReservationSelectListener;
    }

    public void b0(View contentView) {
        C4818h c4818h = contentView instanceof C4818h ? (C4818h) contentView : null;
        if (c4818h != null) {
            List<Restaurant> listE = I().H().e();
            if (listE == null) {
                listE = C4423q.k();
            }
            c4818h.setRestaurants(listE);
            c4818h.setRequestStatus(I().f().e());
            c4818h.setInPark(Boolean.valueOf(H().getStore().b().getIsInPark()));
            c4818h.setOpenState(H().getStore().b().getOpenState());
            c4818h.setParkType(H().getStore().b().getParkType());
        }
    }

    @Override // p180n9.Z1
    public void d() {
        b bVar = new b();
        this.subscriptions = bVar;
        Tb.c<R> cVarF = H().getStore().f1361c.f(new jp.tokyodisneyresort.portalapp.utils.E0());
        final l lVar = new l() { // from class: p9.D
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return H.R(this.f50144a, (Boolean) obj);
            }
        };
        h hVarV = cVarF.v(new Xb.b() { // from class: p9.E
            @Override // Xb.b
            public final void a(Object obj) {
                H.S(lVar, obj);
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
        Tb.c<R> cVarF2 = H().getStore().f1365g.f(new jp.tokyodisneyresort.portalapp.utils.E0());
        final l lVar2 = new l() { // from class: p9.F
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return H.T(this.f50146a, (OpenState) obj);
            }
        };
        h hVarV2 = cVarF2.v(new Xb.b() { // from class: p9.G
            @Override // Xb.b
            public final void a(Object obj) {
                H.U(lVar2, obj);
            }
        });
        C4448t.e(hVarV2, "subscribe(...)");
        dc.b.a(bVar2, hVarV2);
        b bVar4 = this.subscriptions;
        if (bVar4 == null) {
            C4448t.w("subscriptions");
            bVar4 = null;
        }
        Tb.c<R> cVarF3 = H().getStore().f1363e.f(new jp.tokyodisneyresort.portalapp.utils.E0());
        final l lVar3 = new l() { // from class: p9.s
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return H.V(this.f50236a, (N) obj);
            }
        };
        h hVarV3 = cVarF3.v(new Xb.b() { // from class: p9.t
            @Override // Xb.b
            public final void a(Object obj) {
                H.W(lVar3, obj);
            }
        });
        C4448t.e(hVarV3, "subscribe(...)");
        dc.b.a(bVar4, hVarV3);
        b bVar5 = this.subscriptions;
        if (bVar5 == null) {
            C4448t.w("subscriptions");
            bVar5 = null;
        }
        W8.a aVar = W8.a.f12775a;
        Tb.c cVarF4 = aVar.a(C.class).f(new jp.tokyodisneyresort.portalapp.utils.E0());
        final l lVar4 = new l() { // from class: p9.u
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return H.X(this.f50238a, (C) obj);
            }
        };
        h hVarV4 = cVarF4.v(new Xb.b() { // from class: p9.v
            @Override // Xb.b
            public final void a(Object obj) {
                H.Y(lVar4, obj);
            }
        });
        C4448t.e(hVarV4, "subscribe(...)");
        dc.b.a(bVar5, hVarV4);
        b bVar6 = this.subscriptions;
        if (bVar6 == null) {
            C4448t.w("subscriptions");
        } else {
            bVar3 = bVar6;
        }
        Tb.c cVarF5 = aVar.a(ActivityResultEvent.class).f(new jp.tokyodisneyresort.portalapp.utils.E0());
        final l lVar5 = new l() { // from class: p9.w
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return H.Z(this.f50240a, (ActivityResultEvent) obj);
            }
        };
        h hVarV5 = cVarF5.v(new Xb.b() { // from class: p9.x
            @Override // Xb.b
            public final void a(Object obj) {
                H.a0(lVar5, obj);
            }
        });
        C4448t.e(hVarV5, "subscribe(...)");
        dc.b.a(bVar3, hVarV5);
    }

    @Override // p206p9.q
    public Ka.a<G> e() {
        return this.onShowRestaurantReservationSelectListener;
    }

    @Override // p180n9.Z1
    public void g(String screenName) {
        C4448t.f(screenName, "screenName");
        U.x1(G(), screenName, null, 2, null);
    }

    @Override // p206p9.q
    public void h(v displayType) {
        C4448t.f(displayType, "displayType");
        boolean isInPark = H().getStore().b().getIsInPark();
        N parkType = H().getStore().b().getParkType();
        if (parkType == null) {
            parkType = N.TDL;
        }
        LatLng latlng = H().getStore().b().getLatlng();
        d.c(F(), new ActionCreate[]{E().c(), E().e(isInPark, parkType, latlng), E().d(isInPark, parkType, latlng)}, displayType, null, 4, null);
    }

    @Override // p180n9.Z1
    public void j(View view) {
        if (C4448t.a(this.tabContentView, view)) {
            return;
        }
        this.tabContentView = view;
        b0(view);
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
        A0.z(I().H(), owner, new l() { // from class: p9.A
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return H.M(this.f50141a, (List) obj);
            }
        });
        A0.z(I().f(), owner, new l() { // from class: p9.B
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return H.N(this.f50142a, (RequestStatus) obj);
            }
        });
        I().G().i(owner, new a(new l() { // from class: p9.C
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return H.L(this.f50143a, (List) obj);
            }
        }));
    }

    @Override // p206p9.q
    public l<RecommendFoodsInfo, G> m() {
        return this.onClickRecommendFoodsListener;
    }
}

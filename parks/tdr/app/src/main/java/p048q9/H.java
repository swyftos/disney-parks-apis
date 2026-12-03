package p048q9;

import D8.LocationState;
import D8.User;
import Ka.l;
import O7.N;
import O7.y0;
import Tb.h;
import U7.C1960z0;
import U7.D0;
import Y8.ActivityResultEvent;
import Y8.C;
import Y8.ShowBeforeLoginDialogEvent;
import Z7.g;
import android.content.Context;
import android.view.View;
import androidx.appcompat.app.c;
import androidx.lifecycle.m;
import androidx.lifecycle.u;
import com.google.android.gms.maps.model.LatLng;
import g8.a;
import ic.b;
import io.realm.W;
import java.io.IOException;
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
import jp.tokyodisneyresort.portalapp.utils.C0;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.jvm.internal.InterfaceC1341n;
import p066w8.ActionCreate;
import p066w8.RequestStatus;
import p066w8.d;
import p070x8.E;
import p079za.G;
import p079za.InterfaceC1967g;
import w7.U;

/* JADX INFO: compiled from: EatTabScreenDelegateImp.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u0003J\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u001e\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010&\u001a\u00020\u001f8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010-\u001a\u00020'8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\r\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u00104\u001a\u00020.8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0015\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\"\u0010<\u001a\u0002058\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\"\u0010D\u001a\u00020=8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u0016\u0010G\u001a\u00020E8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010FR.\u0010N\u001a\u0004\u0018\u00010\u00042\b\u0010H\u001a\u0004\u0018\u00010\u00048\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010\bR(\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00060O8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bM\u0010P\u001a\u0004\b\u0018\u0010Q\"\u0004\bR\u0010SR(\u0010V\u001a\b\u0012\u0004\u0012\u00020\u00060O8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010P\u001a\u0004\b6\u0010Q\"\u0004\bU\u0010SR.\u0010^\u001a\u000e\u0012\u0004\u0012\u00020X\u0012\u0004\u0012\u00020\u00060W8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]¨\u0006_"}, d2 = {"Lq9/H;", "Lq9/q;", "<init>", "()V", "Landroid/view/View;", "contentView", "Lza/G;", "b0", "(Landroid/view/View;)V", "Landroidx/lifecycle/m;", "owner", "k", "(Landroidx/lifecycle/m;)V", "c", "j", "", "screenName", "g", "(Ljava/lang/String;)V", "Lw8/u;", "displayType", "d", "(Lw8/u;)V", "Ljp/tokyodisneyresort/portalapp/flux/stores/EatTabScreenStore;", "a", "Ljp/tokyodisneyresort/portalapp/flux/stores/EatTabScreenStore;", "I", "()Ljp/tokyodisneyresort/portalapp/flux/stores/EatTabScreenStore;", "setStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/EatTabScreenStore;)V", "store", "Lx8/E;", "b", "Lx8/E;", "E", "()Lx8/E;", "setActionCreator", "(Lx8/E;)V", "actionCreator", "Lw8/d;", "Lw8/d;", "F", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "H", "()Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "setLocationWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;)V", "locationWrapper", "Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;", "e", "Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;", "K", "()Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;", "setUserStoreWrapper", "(Ljp/tokyodisneyresort/portalapp/flux/stores/UserStoreWrapper;)V", "userStoreWrapper", "Lw7/U;", "f", "Lw7/U;", "G", "()Lw7/U;", "setGaTracker", "(Lw7/U;)V", "gaTracker", "Lic/b;", "Lic/b;", "subscriptions", "value", "h", "Landroid/view/View;", "J", "()Landroid/view/View;", "i", "tabContentView", "Lkotlin/Function0;", "LKa/a;", "()LKa/a;", "setOnRestaurantReservationSelectListener", "(LKa/a;)V", "onRestaurantReservationSelectListener", "setOnShowRestaurantReservationSelectListener", "onShowRestaurantReservationSelectListener", "Lkotlin/Function1;", "Ljp/tokyodisneyresort/portalapp/domain/data/RecommendFoodsInfo;", "LKa/l;", "l", "()LKa/l;", "setOnClickRecommendFoodsListener", "(LKa/l;)V", "onClickRecommendFoodsListener", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class H implements q {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @o7.a
    public EatTabScreenStore store;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @o7.a
    public E actionCreator;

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

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private Ka.a<G> onRestaurantReservationSelectListener = new Ka.a() { // from class: q9.r
        @Override // Ka.a
        public final Object invoke() {
            return H.P(this.a);
        }
    };

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private Ka.a<G> onShowRestaurantReservationSelectListener = new Ka.a() { // from class: q9.y
        @Override // Ka.a
        public final Object invoke() {
            return H.Q(this.a);
        }
    };

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private l<? super RecommendFoodsInfo, G> onClickRecommendFoodsListener = new l() { // from class: q9.z
        @Override // Ka.l
        public final Object invoke(Object obj) {
            return H.O(this.a, (RecommendFoodsInfo) obj);
        }
    };

    /* JADX INFO: compiled from: EatTabScreenDelegateImp.kt */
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
    public H() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L(H h, List list) {
        Object tabContentView = h.getTabContentView();
        C1557h c1557h = tabContentView instanceof C1557h ? (C1557h) tabContentView : null;
        if (c1557h != null) {
            C1346t.c(list);
            c1557h.setRecommendFoodsInfoList(list);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G M(H h, List it) {
        C1346t.f(it, "it");
        Object tabContentView = h.getTabContentView();
        C1557h c1557h = tabContentView instanceof C1557h ? (C1557h) tabContentView : null;
        if (c1557h != null) {
            c1557h.setRestaurants(it);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G N(H h, RequestStatus it) {
        C1346t.f(it, "it");
        Object tabContentView = h.getTabContentView();
        C1557h c1557h = tabContentView instanceof C1557h ? (C1557h) tabContentView : null;
        if (c1557h != null) {
            c1557h.setRequestStatus(it);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G O(H h, RecommendFoodsInfo recommendFoodsInfo) {
        C1346t.f(recommendFoodsInfo, "recommendFoodsInfo");
        View tabContentView = h.getTabContentView();
        Context context = tabContentView != null ? tabContentView.getContext() : null;
        c cVar = context instanceof c ? (c) context : null;
        if (cVar != null) {
            W wGn = recommendFoodsInfo.gn();
            ArrayList arrayList = new ArrayList(C1321q.v(wGn, 10));
            Iterator it = wGn.iterator();
            while (it.hasNext()) {
                arrayList.add(((RecommendFoodsSalesFacility) it.next()).a4());
            }
            cVar.startActivityForResult(RecommendFoodsDetailActivity.INSTANCE.a(cVar, recommendFoodsInfo.cn(), (String[]) arrayList.toArray(new String[0])), 1042);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G P(H h) {
        View tabContentView = h.getTabContentView();
        Context context = tabContentView != null ? tabContentView.getContext() : null;
        c cVar = context instanceof c ? (c) context : null;
        if (cVar != null) {
            g loginSession = ((User) h.K().getUserStore().b()).getLoginSession();
            if (loginSession == null || !loginSession.f()) {
                X8.a.a.b(new ShowBeforeLoginDialogEvent(1028));
            } else {
                cVar.startActivityForResult(Tvc2WebViewActivity.Companion.b(Tvc2WebViewActivity.INSTANCE, cVar, y0.c, new Date(), null, 8, null), 1005);
            }
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Q(H h) {
        View tabContentView = h.getTabContentView();
        Context context = tabContentView != null ? tabContentView.getContext() : null;
        c cVar = context instanceof c ? (c) context : null;
        if (cVar != null) {
            g loginSession = ((User) h.K().getUserStore().b()).getLoginSession();
            if (loginSession == null || !loginSession.f()) {
                X8.a.a.b(new ShowBeforeLoginDialogEvent(1029));
            } else {
                cVar.startActivityForResult(Tvc2WebViewActivity.Companion.b(Tvc2WebViewActivity.INSTANCE, cVar, y0.d, new Date(), null, 8, null), 1005);
            }
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G R(H h, Boolean bool) {
        Object tabContentView = h.getTabContentView();
        C1557h c1557h = tabContentView instanceof C1557h ? (C1557h) tabContentView : null;
        if (c1557h != null) {
            c1557h.setInPark(bool);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G T(H h, g8.a aVar) {
        Object tabContentView = h.getTabContentView();
        C1557h c1557h = tabContentView instanceof C1557h ? (C1557h) tabContentView : null;
        if (c1557h != null) {
            c1557h.setOpenState(aVar);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G V(H h, N n) {
        Object tabContentView = h.getTabContentView();
        C1557h c1557h = tabContentView instanceof C1557h ? (C1557h) tabContentView : null;
        if (c1557h != null) {
            c1557h.setParkType(n);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G X(H h, C c) throws IOException {
        LatLng latLng = (LatLng) h.I().F().e();
        if (latLng != null) {
            N nK = D0.k(latLng);
            d.c(h.F(), new ActionCreate[]{h.E().d(nK != null, nK, latLng)}, null, null, 6, null);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G Z(H h, ActivityResultEvent activityResultEvent) {
        int requestCode = activityResultEvent.getRequestCode();
        if (activityResultEvent.getResultCode() != -1) {
            return G.a;
        }
        if (requestCode == 1028) {
            View tabContentView = h.getTabContentView();
            c context = tabContentView != null ? tabContentView.getContext() : null;
            c cVar = context instanceof c ? context : null;
            if (cVar != null) {
                cVar.startActivityForResult(Tvc2WebViewActivity.Companion.b(Tvc2WebViewActivity.INSTANCE, cVar, y0.c, new Date(), null, 8, null), 1005);
            }
        } else if (requestCode == 1029) {
            View tabContentView2 = h.getTabContentView();
            Context context2 = tabContentView2 != null ? tabContentView2.getContext() : null;
            c cVar2 = context2 instanceof c ? (c) context2 : null;
            if (cVar2 != null) {
                cVar2.startActivityForResult(Tvc2WebViewActivity.Companion.b(Tvc2WebViewActivity.INSTANCE, cVar2, y0.d, new Date(), null, 8, null), 1005);
            }
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a0(l lVar, Object obj) {
        lVar.invoke(obj);
    }

    public final E E() {
        E e = this.actionCreator;
        if (e != null) {
            return e;
        }
        C1346t.w("actionCreator");
        return null;
    }

    public final d F() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final U G() {
        U u = this.gaTracker;
        if (u != null) {
            return u;
        }
        C1346t.w("gaTracker");
        return null;
    }

    public final LocationStoreWrapper H() {
        LocationStoreWrapper locationStoreWrapper = this.locationWrapper;
        if (locationStoreWrapper != null) {
            return locationStoreWrapper;
        }
        C1346t.w("locationWrapper");
        return null;
    }

    public final EatTabScreenStore I() {
        EatTabScreenStore eatTabScreenStore = this.store;
        if (eatTabScreenStore != null) {
            return eatTabScreenStore;
        }
        C1346t.w("store");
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
        C1346t.w("userStoreWrapper");
        return null;
    }

    @Override // p048q9.q
    public Ka.a<G> a() {
        return this.onRestaurantReservationSelectListener;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void b0(View contentView) {
        C1557h c1557h = contentView instanceof C1557h ? (C1557h) contentView : null;
        if (c1557h != null) {
            List<? extends Restaurant> listK = (List) I().H().e();
            if (listK == null) {
                listK = C1321q.k();
            }
            c1557h.setRestaurants(listK);
            c1557h.setRequestStatus((RequestStatus) I().f().e());
            c1557h.setInPark(Boolean.valueOf(((LocationState) H().getStore().b()).getIsInPark()));
            c1557h.setOpenState(((LocationState) H().getStore().b()).getOpenState());
            c1557h.setParkType(((LocationState) H().getStore().b()).getParkType());
        }
    }

    @Override // p042o9.Y1
    public void c() {
        b bVar = new b();
        this.subscriptions = bVar;
        Tb.c<R> cVarF = H().getStore().c.f(new C0());
        final l lVar = new l() { // from class: q9.D
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return H.R(this.a, (Boolean) obj);
            }
        };
        h hVarV = cVarF.v(new Xb.b() { // from class: q9.E
            @Override // Xb.b
            public final void a(Object obj) {
                H.S(lVar, obj);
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
        Tb.c<R> cVarF2 = H().getStore().g.f(new C0());
        final l lVar2 = new l() { // from class: q9.F
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return H.T(this.a, (a) obj);
            }
        };
        h hVarV2 = cVarF2.v(new Xb.b() { // from class: q9.G
            @Override // Xb.b
            public final void a(Object obj) {
                H.U(lVar2, obj);
            }
        });
        C1346t.e(hVarV2, "subscribe(...)");
        dc.b.a(bVar2, hVarV2);
        b bVar4 = this.subscriptions;
        if (bVar4 == null) {
            C1346t.w("subscriptions");
            bVar4 = null;
        }
        Tb.c<R> cVarF3 = H().getStore().e.f(new C0());
        final l lVar3 = new l() { // from class: q9.s
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return H.V(this.a, (N) obj);
            }
        };
        h hVarV3 = cVarF3.v(new Xb.b() { // from class: q9.t
            @Override // Xb.b
            public final void a(Object obj) {
                H.W(lVar3, obj);
            }
        });
        C1346t.e(hVarV3, "subscribe(...)");
        dc.b.a(bVar4, hVarV3);
        b bVar5 = this.subscriptions;
        if (bVar5 == null) {
            C1346t.w("subscriptions");
            bVar5 = null;
        }
        X8.a aVar = X8.a.a;
        Tb.c cVarF4 = aVar.a(C.class).f(new C0());
        final l lVar4 = new l() { // from class: q9.u
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return H.X(this.a, (C) obj);
            }
        };
        h hVarV4 = cVarF4.v(new Xb.b() { // from class: q9.v
            @Override // Xb.b
            public final void a(Object obj) {
                H.Y(lVar4, obj);
            }
        });
        C1346t.e(hVarV4, "subscribe(...)");
        dc.b.a(bVar5, hVarV4);
        b bVar6 = this.subscriptions;
        if (bVar6 == null) {
            C1346t.w("subscriptions");
        } else {
            bVar3 = bVar6;
        }
        Tb.c cVarF5 = aVar.a(ActivityResultEvent.class).f(new C0());
        final l lVar5 = new l() { // from class: q9.w
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return H.Z(this.a, (ActivityResultEvent) obj);
            }
        };
        h hVarV5 = cVarF5.v(new Xb.b() { // from class: q9.x
            @Override // Xb.b
            public final void a(Object obj) {
                H.a0(lVar5, obj);
            }
        });
        C1346t.e(hVarV5, "subscribe(...)");
        dc.b.a(bVar3, hVarV5);
    }

    @Override // p048q9.q
    public void d(p066w8.u displayType) {
        C1346t.f(displayType, "displayType");
        boolean isInPark = ((LocationState) H().getStore().b()).getIsInPark();
        N parkType = ((LocationState) H().getStore().b()).getParkType();
        if (parkType == null) {
            parkType = N.b;
        }
        LatLng latlng = ((LocationState) H().getStore().b()).getLatlng();
        d.c(F(), new ActionCreate[]{E().c(), E().e(isInPark, parkType, latlng), E().d(isInPark, parkType, latlng)}, displayType, null, 4, null);
    }

    @Override // p048q9.q
    public Ka.a<G> e() {
        return this.onShowRestaurantReservationSelectListener;
    }

    @Override // p042o9.Y1
    public void g(String screenName) {
        C1346t.f(screenName, "screenName");
        G().w1(screenName);
    }

    @Override // p042o9.Y1
    public void i(View view) {
        if (C1346t.a(this.tabContentView, view)) {
            return;
        }
        this.tabContentView = view;
        b0(view);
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
        C1960z0.z(I().H(), owner, new l() { // from class: q9.A
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return H.M(this.a, (List) obj);
            }
        });
        C1960z0.z(I().f(), owner, new l() { // from class: q9.B
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return H.N(this.a, (RequestStatus) obj);
            }
        });
        I().G().i(owner, new a(new l() { // from class: q9.C
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return H.L(this.a, (List) obj);
            }
        }));
    }

    @Override // p048q9.q
    public l<RecommendFoodsInfo, G> l() {
        return this.onClickRecommendFoodsListener;
    }
}

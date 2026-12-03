package p070x8;

import A8.AbstractC0274i;
import Ca.e;
import O7.N;
import T7.f;
import U7.C1939o0;
import com.google.android.gms.maps.model.LatLng;
import io.realm.W;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsInfo;
import jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsSalesFacility;
import jp.tokyodisneyresort.portalapp.domain.data.Restaurant;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.coroutines.jvm.internal.l;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p066w8.a;
import p079za.G;
import p079za.s;

/* JADX INFO: compiled from: EatTabScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00112\u00020\u0001:\u0001\u0014B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lx8/E;", "", "LT7/f;", "facilityLogic", "Ll8/b;", "recommendFoodsLogic", "<init>", "(LT7/f;Ll8/b;)V", "", "isInPark", "LO7/N;", "parkType", "Lcom/google/android/gms/maps/model/LatLng;", "latLng", "Lw8/b;", "e", "(ZLO7/N;Lcom/google/android/gms/maps/model/LatLng;)Lw8/b;", "c", "()Lw8/b;", "d", "a", "LT7/f;", "b", "Ll8/b;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class E {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final f facilityLogic;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final l8.b recommendFoodsLogic;

    /* JADX INFO: compiled from: EatTabScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.EatTabScreenActionCreator$clearSortedRestaurants$1", f = "EatTabScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class b extends l implements Ka.l<e<? super a>, Object> {
        int j;

        b(e<? super b> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<G> create(e<?> eVar) {
            return new b(eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super a> eVar) {
            return ((b) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return AbstractC0274i.b.a;
        }
    }

    /* JADX INFO: compiled from: EatTabScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.EatTabScreenActionCreator$getRecommendFoodsInfoList$1", f = "EatTabScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class c extends l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ boolean k;
        final /* synthetic */ N l;
        final /* synthetic */ E m;
        final /* synthetic */ LatLng n;

        /* JADX INFO: compiled from: Comparisons.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a<T> implements Comparator {
            final /* synthetic */ HashMap a;

            public a(HashMap map) {
                this.a = map;
            }

            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                HashMap map = this.a;
                RecommendFoodsSalesFacility recommendFoodsSalesFacility = (RecommendFoodsSalesFacility) ((RecommendFoodsInfo) t).gn().first();
                Integer num = (Integer) map.get(recommendFoodsSalesFacility != null ? recommendFoodsSalesFacility.a4() : null);
                HashMap map2 = this.a;
                RecommendFoodsSalesFacility recommendFoodsSalesFacility2 = (RecommendFoodsSalesFacility) ((RecommendFoodsInfo) t2).gn().first();
                return Ba.a.d(num, (Integer) map2.get(recommendFoodsSalesFacility2 != null ? recommendFoodsSalesFacility2.a4() : null));
            }
        }

        /* JADX INFO: compiled from: Comparisons.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class b<T> implements Comparator {
            final /* synthetic */ HashMap a;

            public b(HashMap map) {
                this.a = map;
            }

            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return Ba.a.d((Integer) this.a.get(((RecommendFoodsSalesFacility) t).a4()), (Integer) this.a.get(((RecommendFoodsSalesFacility) t2).a4()));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(boolean z, N n, E e, LatLng latLng, e<? super c> eVar) {
            super(1, eVar);
            this.k = z;
            this.l = n;
            this.m = e;
            this.n = latLng;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean f(N n, RecommendFoodsSalesFacility recommendFoodsSalesFacility) {
            return recommendFoodsSalesFacility.K6() != n;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<G> create(e<?> eVar) {
            return new c(this.k, this.l, this.m, this.n, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((c) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            List listK;
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            if (!this.k || this.l == null) {
                listK = C1321q.k();
            } else {
                List listC = this.m.recommendFoodsLogic.c();
                N n = this.l;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : listC) {
                    W wGn = ((RecommendFoodsInfo) obj2).gn();
                    if (wGn == null || !wGn.isEmpty()) {
                        Iterator it = wGn.iterator();
                        while (it.hasNext()) {
                            if (((RecommendFoodsSalesFacility) it.next()).K6() == n) {
                                arrayList.add(obj2);
                                break;
                            }
                        }
                    }
                }
                final N n2 = this.l;
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    C1321q.I(((RecommendFoodsInfo) it2.next()).gn(), new Ka.l() { // from class: x8.F
                        @Override // Ka.l
                        public final Object invoke(Object obj3) {
                            return Boolean.valueOf(E.c.f(n2, (RecommendFoodsSalesFacility) obj3));
                        }
                    });
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    C1321q.B(arrayList2, ((RecommendFoodsInfo) it3.next()).gn());
                }
                ArrayList arrayList3 = new ArrayList(C1321q.v(arrayList2, 10));
                Iterator it4 = arrayList2.iterator();
                while (it4.hasNext()) {
                    arrayList3.add(((RecommendFoodsSalesFacility) it4.next()).a4());
                }
                HashMap map = new HashMap();
                E e = this.m;
                ArrayList arrayList4 = new ArrayList();
                Iterator it5 = arrayList3.iterator();
                while (it5.hasNext()) {
                    Restaurant restaurantC = e.facilityLogic.C((String) it5.next());
                    if (restaurantC != null) {
                        arrayList4.add(restaurantC);
                    }
                }
                LatLng latLng = this.n;
                int i = 0;
                for (Object obj3 : C1939o0.Q(arrayList4, latLng.a, latLng.b)) {
                    int i2 = i + 1;
                    if (i < 0) {
                        C1321q.u();
                    }
                    map.put(((Restaurant) obj3).a4(), p032kotlin.coroutines.jvm.internal.b.b(i));
                    i = i2;
                }
                Iterator it6 = arrayList.iterator();
                while (it6.hasNext()) {
                    W wGn2 = ((RecommendFoodsInfo) it6.next()).gn();
                    if (wGn2.size() > 1) {
                        C1321q.A(wGn2, new b(map));
                    }
                }
                listK = C1321q.T0(arrayList, new a(map));
                if (listK.size() > 20) {
                    listK = listK.subList(0, 20);
                }
            }
            return new AbstractC0274i.RecommendFoodsGot(listK);
        }
    }

    /* JADX INFO: compiled from: EatTabScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.EatTabScreenActionCreator$loadSortedRestaurants$1", f = "EatTabScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class d extends l implements Ka.l<e<? super a>, Object> {
        int j;
        final /* synthetic */ boolean k;
        final /* synthetic */ N l;
        final /* synthetic */ E m;
        final /* synthetic */ LatLng n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(boolean z, N n, E e, LatLng latLng, e<? super d> eVar) {
            super(1, eVar);
            this.k = z;
            this.l = n;
            this.m = e;
            this.n = latLng;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<G> create(e<?> eVar) {
            return new d(this.k, this.l, this.m, this.n, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super a> eVar) {
            return ((d) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            List listK;
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            if (!this.k || this.l == null) {
                listK = C1321q.k();
            } else {
                List listD = this.m.facilityLogic.D(this.l);
                LatLng latLng = this.n;
                listK = C1939o0.Q(listD, latLng.a, latLng.b);
            }
            return new AbstractC0274i.SortedRestaurantsLoaded(listK, this.n);
        }
    }

    public E(f facilityLogic, l8.b recommendFoodsLogic) {
        C1346t.f(facilityLogic, "facilityLogic");
        C1346t.f(recommendFoodsLogic, "recommendFoodsLogic");
        this.facilityLogic = facilityLogic;
        this.recommendFoodsLogic = recommendFoodsLogic;
    }

    public final ActionCreate c() {
        return new ActionCreate(new b(null));
    }

    public final ActionCreate d(boolean isInPark, N parkType, LatLng latLng) {
        C1346t.f(latLng, "latLng");
        return new ActionCreate(new c(isInPark, parkType, this, latLng, null));
    }

    public final ActionCreate e(boolean isInPark, N parkType, LatLng latLng) {
        C1346t.f(latLng, "latLng");
        return new ActionCreate(new d(isInPark, parkType, this, latLng, null));
    }
}

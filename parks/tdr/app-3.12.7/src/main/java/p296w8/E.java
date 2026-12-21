package p296w8;

import Ca.e;
import L7.N;
import Q7.f;
import com.google.android.gms.maps.model.LatLng;
import io.realm.W;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsInfo;
import jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsSalesFacility;
import jp.tokyodisneyresort.portalapp.domain.data.Restaurant;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.coroutines.jvm.internal.l;
import p144kotlin.jvm.internal.C4448t;
import p283v8.ActionCreate;
import p283v8.a;
import p311xa.C5738p0;
import p335z8.AbstractC5802i;
import p337za.G;
import p337za.s;

/* JADX INFO: compiled from: EatTabScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00112\u00020\u0001:\u0001\u0014B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lw8/E;", "", "LQ7/f;", "facilityLogic", "Lk8/b;", "recommendFoodsLogic", "<init>", "(LQ7/f;Lk8/b;)V", "", "isInPark", "LL7/N;", "parkType", "Lcom/google/android/gms/maps/model/LatLng;", "latLng", "Lv8/b;", "e", "(ZLL7/N;Lcom/google/android/gms/maps/model/LatLng;)Lv8/b;", "c", "()Lv8/b;", "d", "a", "LQ7/f;", "b", "Lk8/b;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final f facilityLogic;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final p140k8.b recommendFoodsLogic;

    /* JADX INFO: compiled from: EatTabScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.EatTabScreenActionCreator$clearSortedRestaurants$1", f = "EatTabScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class b extends l implements Ka.l<e<? super a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58055j;

        b(e<? super b> eVar) {
            super(1, eVar);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final e<G> create(e<?> eVar) {
            return new b(eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super a> eVar) {
            return ((b) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f58055j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return AbstractC5802i.b.f61702a;
        }
    }

    /* JADX INFO: compiled from: EatTabScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.EatTabScreenActionCreator$getRecommendFoodsInfoList$1", f = "EatTabScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class c extends l implements Ka.l<e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58056j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ boolean f58057k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ N f58058l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ E f58059m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ LatLng f58060n;

        /* JADX INFO: compiled from: Comparisons.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a<T> implements Comparator {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ HashMap f58061a;

            public a(HashMap map) {
                this.f58061a = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t10, T t11) {
                HashMap map = this.f58061a;
                RecommendFoodsSalesFacility recommendFoodsSalesFacilityFirst = ((RecommendFoodsInfo) t10).Mn().first();
                Integer num = (Integer) map.get(recommendFoodsSalesFacilityFirst != null ? recommendFoodsSalesFacilityFirst.a4() : null);
                HashMap map2 = this.f58061a;
                RecommendFoodsSalesFacility recommendFoodsSalesFacilityFirst2 = ((RecommendFoodsInfo) t11).Mn().first();
                return Ba.a.d(num, (Integer) map2.get(recommendFoodsSalesFacilityFirst2 != null ? recommendFoodsSalesFacilityFirst2.a4() : null));
            }
        }

        /* JADX INFO: compiled from: Comparisons.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class b<T> implements Comparator {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ HashMap f58062a;

            public b(HashMap map) {
                this.f58062a = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t10, T t11) {
                return Ba.a.d((Integer) this.f58062a.get(((RecommendFoodsSalesFacility) t10).a4()), (Integer) this.f58062a.get(((RecommendFoodsSalesFacility) t11).a4()));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(boolean z10, N n10, E e10, LatLng latLng, e<? super c> eVar) {
            super(1, eVar);
            this.f58057k = z10;
            this.f58058l = n10;
            this.f58059m = e10;
            this.f58060n = latLng;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean d(N n10, RecommendFoodsSalesFacility recommendFoodsSalesFacility) {
            return recommendFoodsSalesFacility.K6() != n10;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final e<G> create(e<?> eVar) {
            return new c(this.f58057k, this.f58058l, this.f58059m, this.f58060n, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p283v8.a> eVar) {
            return ((c) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws IOException {
            List listK;
            Da.b.f();
            if (this.f58056j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            if (!this.f58057k || this.f58058l == null) {
                listK = C4423q.k();
            } else {
                List<RecommendFoodsInfo> listC = this.f58059m.recommendFoodsLogic.c();
                N n10 = this.f58058l;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : listC) {
                    W<RecommendFoodsSalesFacility> wMn = ((RecommendFoodsInfo) obj2).Mn();
                    if (wMn == null || !wMn.isEmpty()) {
                        Iterator<RecommendFoodsSalesFacility> it = wMn.iterator();
                        while (it.hasNext()) {
                            if (it.next().K6() == n10) {
                                arrayList.add(obj2);
                                break;
                            }
                        }
                    }
                }
                final N n11 = this.f58058l;
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    C4423q.I(((RecommendFoodsInfo) it2.next()).Mn(), new Ka.l() { // from class: w8.F
                        @Override // Ka.l
                        public final Object invoke(Object obj3) {
                            return Boolean.valueOf(E.c.d(n11, (RecommendFoodsSalesFacility) obj3));
                        }
                    });
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    C4423q.B(arrayList2, ((RecommendFoodsInfo) it3.next()).Mn());
                }
                ArrayList arrayList3 = new ArrayList(C4423q.v(arrayList2, 10));
                Iterator it4 = arrayList2.iterator();
                while (it4.hasNext()) {
                    arrayList3.add(((RecommendFoodsSalesFacility) it4.next()).a4());
                }
                HashMap map = new HashMap();
                E e10 = this.f58059m;
                ArrayList arrayList4 = new ArrayList();
                Iterator it5 = arrayList3.iterator();
                while (it5.hasNext()) {
                    Restaurant restaurantE = e10.facilityLogic.E((String) it5.next());
                    if (restaurantE != null) {
                        arrayList4.add(restaurantE);
                    }
                }
                LatLng latLng = this.f58060n;
                int i10 = 0;
                for (Object obj3 : C5738p0.Q(arrayList4, latLng.f29389a, latLng.f29390b)) {
                    int i11 = i10 + 1;
                    if (i10 < 0) {
                        C4423q.u();
                    }
                    map.put(((Restaurant) obj3).a4(), p144kotlin.coroutines.jvm.internal.b.b(i10));
                    i10 = i11;
                }
                Iterator it6 = arrayList.iterator();
                while (it6.hasNext()) {
                    W<RecommendFoodsSalesFacility> wMn2 = ((RecommendFoodsInfo) it6.next()).Mn();
                    if (wMn2.size() > 1) {
                        C4423q.A(wMn2, new b(map));
                    }
                }
                listK = C4423q.T0(arrayList, new a(map));
                if (listK.size() > 20) {
                    listK = listK.subList(0, 20);
                }
            }
            return new AbstractC5802i.RecommendFoodsGot(listK);
        }
    }

    /* JADX INFO: compiled from: EatTabScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.EatTabScreenActionCreator$loadSortedRestaurants$1", f = "EatTabScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class d extends l implements Ka.l<e<? super a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58063j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ boolean f58064k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ N f58065l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ E f58066m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ LatLng f58067n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(boolean z10, N n10, E e10, LatLng latLng, e<? super d> eVar) {
            super(1, eVar);
            this.f58064k = z10;
            this.f58065l = n10;
            this.f58066m = e10;
            this.f58067n = latLng;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final e<G> create(e<?> eVar) {
            return new d(this.f58064k, this.f58065l, this.f58066m, this.f58067n, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super a> eVar) {
            return ((d) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws IOException {
            List listK;
            Da.b.f();
            if (this.f58063j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            if (!this.f58064k || this.f58065l == null) {
                listK = C4423q.k();
            } else {
                List<Restaurant> listF = this.f58066m.facilityLogic.F(this.f58065l);
                LatLng latLng = this.f58067n;
                listK = C5738p0.Q(listF, latLng.f29389a, latLng.f29390b);
            }
            return new AbstractC5802i.SortedRestaurantsLoaded(listK, this.f58067n);
        }
    }

    public E(f facilityLogic, p140k8.b recommendFoodsLogic) {
        C4448t.f(facilityLogic, "facilityLogic");
        C4448t.f(recommendFoodsLogic, "recommendFoodsLogic");
        this.facilityLogic = facilityLogic;
        this.recommendFoodsLogic = recommendFoodsLogic;
    }

    public final ActionCreate c() {
        return new ActionCreate(new b(null));
    }

    public final ActionCreate d(boolean isInPark, N parkType, LatLng latLng) {
        C4448t.f(latLng, "latLng");
        return new ActionCreate(new c(isInPark, parkType, this, latLng, null));
    }

    public final ActionCreate e(boolean isInPark, N parkType, LatLng latLng) {
        C4448t.f(latLng, "latLng");
        return new ActionCreate(new d(isInPark, parkType, this, latLng, null));
    }
}

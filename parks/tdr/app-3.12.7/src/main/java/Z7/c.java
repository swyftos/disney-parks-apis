package Z7;

import Ka.l;
import L7.N;
import com.google.android.gms.maps.model.LatLng;
import io.realm.AbstractC3465c0;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionV2;
import jp.tokyodisneyresort.portalapp.domain.data.Entertainment;
import jp.tokyodisneyresort.portalapp.domain.data.EntertainmentConditionV7;
import jp.tokyodisneyresort.portalapp.domain.data.Greeting;
import jp.tokyodisneyresort.portalapp.domain.data.GreetingConditionV5;
import jp.tokyodisneyresort.portalapp.domain.data.Restaurant;
import jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto;
import jp.tokyodisneyresort.portalapp.flux.stores.LocationStoreWrapper;
import jp.tokyodisneyresort.portalapp.ui.common.map.TdrClusterItem;
import p075f8.OpenState;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p311xa.C5711c;
import p311xa.C5750w;
import p311xa.J;
import p311xa.Q0;
import p311xa.T0;
import p311xa.c1;
import p311xa.r;
import p337za.q;

/* JADX INFO: compiled from: ClusterItemCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0007\u0018\u0000 '2\u00020\u0001:\u0004'\u0012\r B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J=\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00060\u00172\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0016\u0010&\u001a\u0004\u0018\u00010\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006("}, d2 = {"LZ7/c;", "", "Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "locationStoreWrapper", "<init>", "(Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;)V", "Ljp/tokyodisneyresort/portalapp/ui/common/map/m;", "item", "Lcom/google/android/gms/maps/model/LatLng;", "leftMarkerPosition", "LZ7/c$c;", "diffLatLng", "Lza/G;", "c", "(Ljp/tokyodisneyresort/portalapp/ui/common/map/m;Lcom/google/android/gms/maps/model/LatLng;LZ7/c$c;)V", "leftMarker", "LL7/N;", "parkDisplayed", "d", "(Ljp/tokyodisneyresort/portalapp/ui/common/map/m;Ljp/tokyodisneyresort/portalapp/ui/common/map/m;LL7/N;)LZ7/c$c;", "LZ7/c$a;", "i", "(Ljp/tokyodisneyresort/portalapp/ui/common/map/m;)LZ7/c$a;", "", "LM7/c;", "mapItems", "Lf8/a;", "openState", "", "isSnapPhoto", "e", "(Ljava/util/List;Lf8/a;LL7/N;Z)Ljava/util/List;", "a", "Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "getLocationStoreWrapper", "()Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "j", "()LL7/N;", "currentPark", "b", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final LocationStoreWrapper locationStoreWrapper;

    /* JADX INFO: compiled from: ClusterItemCreator.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"LZ7/c$a;", "", "<init>", "(Ljava/lang/String;I)V", "a", "b", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum a {
        LARGE,
        SMALL;


        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final /* synthetic */ Ea.a f14125d = Ea.b.a(a());
    }

    /* JADX INFO: renamed from: Z7.c$c, reason: collision with other inner class name and from toString */
    /* JADX INFO: compiled from: ClusterItemCreator.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, d2 = {"LZ7/c$c;", "", "", "diffLat", "diffLng", "<init>", "(DD)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "D", "()D", "b", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class DiffLatLng {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final double diffLat;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final double diffLng;

        public DiffLatLng(double d10, double d11) {
            this.diffLat = d10;
            this.diffLng = d11;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final double getDiffLat() {
            return this.diffLat;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final double getDiffLng() {
            return this.diffLng;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DiffLatLng)) {
                return false;
            }
            DiffLatLng diffLatLng = (DiffLatLng) other;
            return Double.compare(this.diffLat, diffLatLng.diffLat) == 0 && Double.compare(this.diffLng, diffLatLng.diffLng) == 0;
        }

        public int hashCode() {
            return (Double.hashCode(this.diffLat) * 31) + Double.hashCode(this.diffLng);
        }

        public String toString() {
            return "DiffLatLng(diffLat=" + this.diffLat + ", diffLng=" + this.diffLng + ")";
        }
    }

    /* JADX INFO: compiled from: ClusterItemCreator.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"LZ7/c$d;", "", "LZ7/c$c;", "landDiffLatLng", "seaDiffLatLng", "<init>", "(Ljava/lang/String;ILZ7/c$c;LZ7/c$c;)V", "LL7/N;", "parkType", "b", "(LL7/N;)LZ7/c$c;", "a", "LZ7/c$c;", "c", "d", "e", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum d {
        LARGE_AND_LARGE(new DiffLatLng(-3.12E-5d, -8.4E-5d), new DiffLatLng(7.2E-5d, -2.4E-5d)),
        LARGE_AND_SMALL(new DiffLatLng(-2.6099999999999997E-5d, -6.9E-5d), new DiffLatLng(6.0E-5d, -1.95E-5d)),
        SMALL_AND_SMALL(new DiffLatLng(-2.1E-5d, -5.4E-5d), new DiffLatLng(4.8E-5d, -1.5E-5d));


        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final /* synthetic */ Ea.a f14132g = Ea.b.a(a());

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final DiffLatLng landDiffLatLng;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final DiffLatLng seaDiffLatLng;

        d(DiffLatLng diffLatLng, DiffLatLng diffLatLng2) {
            this.landDiffLatLng = diffLatLng;
            this.seaDiffLatLng = diffLatLng2;
        }

        public final DiffLatLng b(N parkType) {
            C4448t.f(parkType, "parkType");
            return parkType == N.TDL ? this.landDiffLatLng : this.seaDiffLatLng;
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class e<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return Ba.a.d(Integer.valueOf(((TdrClusterItem) t10).getMapItem() instanceof M7.e ? 1 : 0), Integer.valueOf(((TdrClusterItem) t11).getMapItem() instanceof M7.e ? 1 : 0));
        }
    }

    @p139k7.a
    public c(LocationStoreWrapper locationStoreWrapper) {
        C4448t.f(locationStoreWrapper, "locationStoreWrapper");
        this.locationStoreWrapper = locationStoreWrapper;
    }

    private final void c(TdrClusterItem item, LatLng leftMarkerPosition, DiffLatLng diffLatLng) {
        item.o(item.getAdjustedLat() + leftMarkerPosition.f29389a + diffLatLng.getDiffLat());
        item.p(item.getAdjustedLng() + leftMarkerPosition.f29390b + diffLatLng.getDiffLng());
    }

    private final DiffLatLng d(TdrClusterItem item, TdrClusterItem leftMarker, N parkDisplayed) {
        a aVarI = i(item);
        a aVarI2 = i(leftMarker);
        if (item.getParkType() != N.TDR) {
            parkDisplayed = item.getParkType();
        }
        a aVar = a.LARGE;
        if (aVarI == aVar && aVarI2 == aVar) {
            return d.LARGE_AND_LARGE.b(parkDisplayed);
        }
        a aVar2 = a.SMALL;
        return (aVarI == aVar2 && aVarI2 == aVar2) ? d.SMALL_AND_SMALL.b(parkDisplayed) : d.LARGE_AND_SMALL.b(parkDisplayed);
    }

    public static /* synthetic */ List f(c cVar, List list, OpenState openState, N n10, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            n10 = N.TDL;
        }
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        return cVar.e(list, openState, n10, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable g(TdrClusterItem it) {
        C4448t.f(it, "it");
        return Integer.valueOf(it.getMapItem() instanceof M7.e ? 0 : 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable h(OpenState openState, TdrClusterItem it) {
        C4448t.f(it, "it");
        M7.c mapItem = it.getMapItem();
        if (mapItem instanceof M7.e) {
            Date dateQ = Q0.Q((M7.e) it.getMapItem());
            return dateQ == null ? new Date(Long.MAX_VALUE) : dateQ;
        }
        if (mapItem instanceof Entertainment) {
            Date dateA = r.a((Entertainment) it.getMapItem(), openState);
            return dateA == null ? new Date(Long.MAX_VALUE) : dateA;
        }
        if (!(mapItem instanceof Greeting)) {
            return new Date(Long.MAX_VALUE);
        }
        Date dateA2 = J.a((Greeting) it.getMapItem(), openState);
        return dateA2 == null ? new Date(Long.MAX_VALUE) : dateA2;
    }

    private final a i(TdrClusterItem item) {
        M7.c mapItem = item.getMapItem();
        if (mapItem instanceof AttractionV2) {
            boolean zM = C5750w.m((M7.a) mapItem, item.getOpenState());
            AttractionV2 attractionV2 = (AttractionV2) mapItem;
            return (C5711c.A(attractionV2, zM, null, 2, null) == null || C5711c.n(attractionV2)) ? a.SMALL : a.LARGE;
        }
        if (mapItem instanceof Entertainment) {
            boolean zM2 = C5750w.m((M7.a) mapItem, item.getOpenState());
            Entertainment entertainment = (Entertainment) mapItem;
            EntertainmentConditionV7 entertainmentConditionV7Gn = entertainment.Gn();
            return ((entertainmentConditionV7Gn != null ? r.p(entertainmentConditionV7Gn, zM2, null, 2, null) : null) == null || r.j(entertainment)) ? a.SMALL : a.LARGE;
        }
        if (mapItem instanceof Greeting) {
            boolean zM3 = C5750w.m((M7.a) mapItem, item.getOpenState());
            Greeting greeting = (Greeting) mapItem;
            Integer numV = J.v(greeting, zM3, null, 2, null);
            GreetingConditionV5 greetingConditionV5Hn = greeting.Hn();
            AbstractC3465c0 abstractC3465c0O = greetingConditionV5Hn != null ? J.o(greetingConditionV5Hn, zM3, null, 2, null) : null;
            if (J.m(greeting)) {
                return a.SMALL;
            }
            return (numV == null && abstractC3465c0O == null) ? a.SMALL : a.LARGE;
        }
        if (!(mapItem instanceof Restaurant)) {
            if (!(mapItem instanceof SnapPhoto)) {
                return mapItem instanceof M7.e ? a.LARGE : a.SMALL;
            }
            boolean zM4 = C5750w.m((M7.a) mapItem, item.getOpenState());
            SnapPhoto snapPhoto = (SnapPhoto) mapItem;
            return (c1.n(snapPhoto, zM4, null, 2, null) == null || c1.i(snapPhoto)) ? a.SMALL : a.LARGE;
        }
        boolean zM5 = C5750w.m((M7.a) mapItem, item.getOpenState());
        Restaurant restaurant = (Restaurant) mapItem;
        q qVarA = T0.A(restaurant, zM5, null, 2, null);
        Integer num = (Integer) qVarA.a();
        Integer num2 = (Integer) qVarA.b();
        if (restaurant.Vn() || restaurant.Wn() || T0.k(restaurant)) {
            return a.SMALL;
        }
        return (num == null && num2 == null) ? a.SMALL : a.LARGE;
    }

    private final N j() {
        return this.locationStoreWrapper.getStore().b().getParkType();
    }

    public final List<TdrClusterItem> e(List<? extends M7.c> mapItems, final OpenState openState, N parkDisplayed, boolean isSnapPhoto) {
        C4448t.f(mapItems, "mapItems");
        C4448t.f(openState, "openState");
        C4448t.f(parkDisplayed, "parkDisplayed");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = mapItems.iterator();
        while (it.hasNext()) {
            arrayList.add(new TdrClusterItem((M7.c) it.next(), j(), isSnapPhoto, openState));
        }
        ArrayList<TdrClusterItem> arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (!((TdrClusterItem) obj).getIsPositionAdjusted()) {
                arrayList2.add(obj);
            }
        }
        for (TdrClusterItem tdrClusterItem : arrayList2) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : arrayList) {
                TdrClusterItem tdrClusterItem2 = (TdrClusterItem) obj2;
                if (!tdrClusterItem2.getIsPositionAdjusted() && C4448t.a(tdrClusterItem2.getLatLng(), tdrClusterItem.getLatLng())) {
                    arrayList3.add(obj2);
                }
            }
            if (arrayList3.size() >= 2) {
                C4423q.A(arrayList3, Ba.a.b(new l() { // from class: Z7.a
                    @Override // Ka.l
                    public final Object invoke(Object obj3) {
                        return c.g((TdrClusterItem) obj3);
                    }
                }, new l() { // from class: Z7.b
                    @Override // Ka.l
                    public final Object invoke(Object obj3) {
                        return c.h(openState, (TdrClusterItem) obj3);
                    }
                }));
                int i10 = 0;
                for (Object obj3 : arrayList3) {
                    int i11 = i10 + 1;
                    if (i10 < 0) {
                        C4423q.u();
                    }
                    TdrClusterItem tdrClusterItem3 = (TdrClusterItem) obj3;
                    if (i10 >= 1) {
                        TdrClusterItem tdrClusterItem4 = (TdrClusterItem) arrayList3.get(i10 - 1);
                        c(tdrClusterItem3, tdrClusterItem4.getLatLng(), d(tdrClusterItem3, tdrClusterItem4, parkDisplayed));
                        tdrClusterItem3.q(true);
                        int iIndexOf = arrayList.indexOf(tdrClusterItem3);
                        arrayList.remove(iIndexOf);
                        arrayList.add(iIndexOf, tdrClusterItem3);
                    }
                    i10 = i11;
                }
                int i12 = 0;
                for (Object obj4 : C4423q.T0(arrayList3, new e())) {
                    int i13 = i12 + 1;
                    if (i12 < 0) {
                        C4423q.u();
                    }
                    ((TdrClusterItem) obj4).r(i12);
                    i12 = i13;
                }
            }
        }
        return arrayList;
    }
}

package p311xa;

import L7.EnumC1451l;
import L7.EnumC1454n;
import L7.N;
import L7.u0;
import Q7.h;
import Ua.s;
import android.content.Context;
import io.realm.W;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilitySuspensionResponse;
import jp.tokyodisneyresort.portalapp.domain.data.Area;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionV2;
import jp.tokyodisneyresort.portalapp.domain.data.Entertainment;
import jp.tokyodisneyresort.portalapp.domain.data.FacilityFilterGroup;
import jp.tokyodisneyresort.portalapp.domain.data.Greeting;
import jp.tokyodisneyresort.portalapp.domain.data.HotelSpot;
import jp.tokyodisneyresort.portalapp.domain.data.ParkOutArea;
import jp.tokyodisneyresort.portalapp.domain.data.Restaurant;
import jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot;
import jp.tokyodisneyresort.portalapp.domain.data.ServiceSpotType;
import jp.tokyodisneyresort.portalapp.domain.data.Shop;
import jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto;
import jp.tokyodisneyresort.portalapp.domain.data.Suspension;
import jp.tokyodisneyresort.portalapp.domain.data.Tag;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import p075f8.OpenState;
import p144kotlin.Metadata;
import p144kotlin.NoWhenBranchMatchedException;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p314y0.e;

/* JADX INFO: renamed from: xa.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FacilityExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\u0007\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u0019\u0010\t\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\t\u0010\u0005\u001a\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\n*\u00020\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u0019\u0010\u0011\u001a\u00020\u0010*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0019\u0010\u0016\u001a\u00020\u0015*\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0019\u0010\u001a\u001a\u00020\u0010*\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001b\"\u0015\u0010\u001f\u001a\u00020\u001c*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e\"\u0015\u0010\"\u001a\u00020\u0006*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b \u0010!\"\u0017\u0010%\u001a\u0004\u0018\u00010\u0003*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b#\u0010$\"\u0015\u0010(\u001a\u00020\u0015*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b&\u0010'\"\u0015\u0010*\u001a\u00020\u0015*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b)\u0010'\"\u0017\u0010-\u001a\u0004\u0018\u00010\u0015*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b+\u0010,\"\u0017\u0010/\u001a\u0004\u0018\u00010\u0003*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b.\u0010$\"\u0015\u00101\u001a\u00020\u0015*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b0\u0010'¨\u00062"}, d2 = {"LM7/a;", "Landroid/content/Context;", "context", "", "o", "(LM7/a;Landroid/content/Context;)Ljava/lang/String;", "LL7/l;", "n", "(LL7/l;Landroid/content/Context;)Ljava/lang/String;", "h", "", "d", "(LM7/a;)Ljava/util/List;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FacilitySuspensionResponse;", "LL7/N;", "parkType", "", "l", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FacilitySuspensionResponse;LL7/N;)Z", "Ljp/tokyodisneyresort/portalapp/domain/data/FacilityFilterGroup;", "facilityCategory", "", "k", "(Ljp/tokyodisneyresort/portalapp/domain/data/FacilityFilterGroup;LL7/l;)I", "Lf8/a;", "openStatus", "m", "(LM7/a;Lf8/a;)Z", "LQ7/h;", "e", "(LM7/a;)LQ7/h;", "facilityType", "c", "(LM7/a;)LL7/l;", "category", "g", "(LM7/a;)Ljava/lang/String;", "largeImage", "f", "(LM7/a;)I", "iconRes", "i", "noImageRes", "b", "(LM7/a;)Ljava/lang/Integer;", "areaWeight", "a", "areaName", "j", "sponsorFormatLabelRes", "portalapp_v3.12.7_20261207_prdRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class C5750w {

    /* JADX INFO: renamed from: xa.w$a */
    /* JADX INFO: compiled from: FacilityExt.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f60678a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f60679b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f60680c;

        static {
            int[] iArr = new int[EnumC1451l.values().length];
            try {
                iArr[EnumC1451l.ATTRACTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC1451l.ENTERTAINMENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC1451l.GREETING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC1451l.RESTAURANT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC1451l.SHOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC1451l.SERVICE_SPOT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f60678a = iArr;
            int[] iArr2 = new int[u0.values().length];
            try {
                iArr2[u0.HAND_WASHING_AREA.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            f60679b = iArr2;
            int[] iArr3 = new int[EnumC1454n.values().length];
            try {
                iArr3[EnumC1454n.FEATURE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[EnumC1454n.ATTRACTION_TYPE.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[EnumC1454n.HEIGHT_RESTRICTION.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[EnumC1454n.HEALTH_CONDITION.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[EnumC1454n.ACCESSIBILITY.ordinal()] = 5;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[EnumC1454n.ENTERTAINMENT_TYPE.ordinal()] = 6;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[EnumC1454n.CHARACTER.ordinal()] = 7;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr3[EnumC1454n.RESTAURANT_CATEGORY.ordinal()] = 8;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr3[EnumC1454n.RESTAURANT_PRICE.ordinal()] = 9;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr3[EnumC1454n.RESTAURANT_TYPE.ordinal()] = 10;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr3[EnumC1454n.SHOP_CATEGORY.ordinal()] = 11;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr3[EnumC1454n.SHOP_PRODUCT.ordinal()] = 12;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr3[EnumC1454n.SERVICE_SPOT_CATEGORY.ordinal()] = 13;
            } catch (NoSuchFieldError unused20) {
            }
            f60680c = iArr3;
        }
    }

    /* JADX INFO: renamed from: xa.w$b */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return Ba.a.d(Long.valueOf(((Tag) t10).U9()), Long.valueOf(((Tag) t11).U9()));
        }
    }

    public static final String a(M7.a aVar) {
        C4448t.f(aVar, "<this>");
        if (aVar instanceof Shop) {
            Shop shop = (Shop) aVar;
            if (shop.getParkType() == N.TDR) {
                ParkOutArea parkOutAreaOn = shop.On();
                if (parkOutAreaOn != null) {
                    return parkOutAreaOn.getName();
                }
                return null;
            }
            Area areaAn = shop.an();
            if (areaAn != null) {
                return areaAn.getName();
            }
            return null;
        }
        if (aVar instanceof Restaurant) {
            Restaurant restaurant = (Restaurant) aVar;
            if (restaurant.getParkType() == N.TDR) {
                ParkOutArea parkOutAreaQn = restaurant.Qn();
                if (parkOutAreaQn != null) {
                    return parkOutAreaQn.getName();
                }
                return null;
            }
            Area areaAn2 = restaurant.an();
            if (areaAn2 != null) {
                return areaAn2.getName();
            }
            return null;
        }
        if (!(aVar instanceof ServiceSpot)) {
            Area areaAn3 = aVar.an();
            if (areaAn3 != null) {
                return areaAn3.getName();
            }
            return null;
        }
        ServiceSpot serviceSpot = (ServiceSpot) aVar;
        if (serviceSpot.getParkType() == N.TDR) {
            ParkOutArea parkOutAreaLn = serviceSpot.Ln();
            if (parkOutAreaLn != null) {
                return parkOutAreaLn.getName();
            }
            return null;
        }
        Area areaAn4 = serviceSpot.an();
        if (areaAn4 != null) {
            return areaAn4.getName();
        }
        return null;
    }

    public static final Integer b(M7.a aVar) {
        C4448t.f(aVar, "<this>");
        if (aVar instanceof Shop) {
            Shop shop = (Shop) aVar;
            if (shop.getParkType() == N.TDR) {
                ParkOutArea parkOutAreaOn = shop.On();
                if (parkOutAreaOn != null) {
                    return Integer.valueOf(parkOutAreaOn.Fn());
                }
                return null;
            }
            Area areaAn = shop.an();
            if (areaAn != null) {
                return Integer.valueOf(areaAn.Fn());
            }
            return null;
        }
        if (aVar instanceof Restaurant) {
            Restaurant restaurant = (Restaurant) aVar;
            if (restaurant.getParkType() == N.TDR) {
                ParkOutArea parkOutAreaQn = restaurant.Qn();
                if (parkOutAreaQn != null) {
                    return Integer.valueOf(parkOutAreaQn.Fn());
                }
                return null;
            }
            Area areaAn2 = restaurant.an();
            if (areaAn2 != null) {
                return Integer.valueOf(areaAn2.Fn());
            }
            return null;
        }
        if (!(aVar instanceof ServiceSpot)) {
            Area areaAn3 = aVar.an();
            if (areaAn3 != null) {
                return Integer.valueOf(areaAn3.Fn());
            }
            return null;
        }
        ServiceSpot serviceSpot = (ServiceSpot) aVar;
        if (serviceSpot.getParkType() == N.TDR) {
            ParkOutArea parkOutAreaLn = serviceSpot.Ln();
            if (parkOutAreaLn != null) {
                return Integer.valueOf(parkOutAreaLn.Fn());
            }
            return null;
        }
        Area areaAn4 = serviceSpot.an();
        if (areaAn4 != null) {
            return Integer.valueOf(areaAn4.Fn());
        }
        return null;
    }

    public static final EnumC1451l c(M7.a aVar) {
        C4448t.f(aVar, "<this>");
        if (aVar instanceof AttractionV2) {
            return EnumC1451l.ATTRACTION;
        }
        if (aVar instanceof Entertainment) {
            return EnumC1451l.ENTERTAINMENT;
        }
        if (aVar instanceof Greeting) {
            return EnumC1451l.GREETING;
        }
        if (aVar instanceof HotelSpot) {
            return EnumC1451l.SERVICE_SPOT;
        }
        if (aVar instanceof Restaurant) {
            return EnumC1451l.RESTAURANT;
        }
        if (aVar instanceof ServiceSpot) {
            return EnumC1451l.SERVICE_SPOT;
        }
        if (aVar instanceof Shop) {
            return EnumC1451l.SHOP;
        }
        throw new IllegalStateException("Unknown facility.");
    }

    public static final List<String> d(M7.a aVar) {
        C4448t.f(aVar, "<this>");
        List listT0 = C4423q.T0(aVar.Ta(), new b());
        ArrayList arrayList = new ArrayList(C4423q.v(listT0, 10));
        Iterator it = listT0.iterator();
        while (it.hasNext()) {
            arrayList.add(((Tag) it.next()).getName());
        }
        return arrayList;
    }

    public static final h e(M7.a aVar) {
        C4448t.f(aVar, "<this>");
        if (aVar instanceof AttractionV2) {
            return h.ATTRACTION;
        }
        if (aVar instanceof Entertainment) {
            return h.ENTERTAINMENT;
        }
        if (aVar instanceof Greeting) {
            return h.GREETING;
        }
        if (aVar instanceof HotelSpot) {
            return h.HOTEL_SPOT;
        }
        if (aVar instanceof Restaurant) {
            return h.RESTAURANT;
        }
        if (aVar instanceof Shop) {
            return h.SHOP;
        }
        if (aVar instanceof ServiceSpot) {
            return h.SERVICE_SPOT;
        }
        if (aVar instanceof SnapPhoto) {
            return h.SNAP_PHOTO;
        }
        throw new IllegalStateException("Unknown facility: " + aVar);
    }

    public static final int f(M7.a aVar) {
        C4448t.f(aVar, "<this>");
        if (aVar instanceof AttractionV2) {
            return ((AttractionV2) aVar).getIconRes();
        }
        if (aVar instanceof Entertainment) {
            return ((Entertainment) aVar).getIconRes();
        }
        if (aVar instanceof Greeting) {
            return ((Greeting) aVar).getIconRes();
        }
        if (aVar instanceof Restaurant) {
            return ((Restaurant) aVar).getIconRes();
        }
        if (aVar instanceof Shop) {
            return ((Shop) aVar).getIconRes();
        }
        if (aVar instanceof ServiceSpot) {
            return ((ServiceSpot) aVar).getIconRes();
        }
        if (aVar instanceof SnapPhoto) {
            return ((SnapPhoto) aVar).getIconRes();
        }
        return -1;
    }

    public static final String g(M7.a aVar) {
        C4448t.f(aVar, "<this>");
        RealmString realmString = (RealmString) C4423q.n0(aVar.mn());
        if (realmString != null) {
            return realmString.Fn();
        }
        return null;
    }

    public static final String h(M7.a aVar, Context context) {
        C4448t.f(aVar, "<this>");
        C4448t.f(context, "context");
        String strJ = G0.j(aVar.getParkType(), context);
        String strA = a(aVar);
        if (strA == null) {
            strA = context.getString(R$string.label_area_other);
            C4448t.e(strA, "getString(...)");
        }
        ArrayList arrayListG = C4423q.g(strJ, strA);
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListG) {
            if (!s.i0((String) obj)) {
                arrayList.add(obj);
            }
        }
        return C4423q.v0(arrayList, "\u3000", null, null, 0, null, null, 62, null);
    }

    public static final int i(M7.a aVar) {
        C4448t.f(aVar, "<this>");
        if (aVar instanceof AttractionV2) {
            return ((AttractionV2) aVar).getSelectedIconRes();
        }
        if (aVar instanceof Entertainment) {
            return ((Entertainment) aVar).getSelectedIconRes();
        }
        if (aVar instanceof Greeting) {
            return ((Greeting) aVar).getSelectedIconRes();
        }
        if (aVar instanceof Restaurant) {
            return ((Restaurant) aVar).getSelectedIconRes();
        }
        if (aVar instanceof Shop) {
            return ((Shop) aVar).getSelectedIconRes();
        }
        if (aVar instanceof ServiceSpot) {
            return ((ServiceSpot) aVar).getSelectedIconRes();
        }
        if (aVar instanceof SnapPhoto) {
            return ((SnapPhoto) aVar).getSelectedIconRes();
        }
        return -1;
    }

    public static final int j(M7.a aVar) {
        C4448t.f(aVar, "<this>");
        if ((aVar instanceof Greeting) || (aVar instanceof Restaurant) || (aVar instanceof Shop)) {
            return R$string.label_sponsor_hosted_by;
        }
        if (!(aVar instanceof ServiceSpot)) {
            return R$string.label_sponsor_presented_by;
        }
        ServiceSpotType serviceSpotTypeQn = ((ServiceSpot) aVar).Qn();
        u0 u0VarGn = serviceSpotTypeQn != null ? serviceSpotTypeQn.Gn() : null;
        return (u0VarGn == null ? -1 : a.f60679b[u0VarGn.ordinal()]) == 1 ? R$string.label_sponsor_presented_by : R$string.label_sponsor_hosted_by;
    }

    public static final int k(FacilityFilterGroup facilityFilterGroup, EnumC1451l facilityCategory) {
        int i10;
        C4448t.f(facilityFilterGroup, "<this>");
        C4448t.f(facilityCategory, "facilityCategory");
        switch (a.f60678a[facilityCategory.ordinal()]) {
            case 1:
                EnumC1454n enumC1454nJn = facilityFilterGroup.Jn();
                i10 = enumC1454nJn != null ? a.f60680c[enumC1454nJn.ordinal()] : -1;
                if (i10 == 1) {
                    return 1;
                }
                if (i10 == 2) {
                    return 2;
                }
                if (i10 == 3) {
                    return 3;
                }
                if (i10 != 4) {
                    return i10 != 5 ? 6 : 5;
                }
                return 4;
            case 2:
                EnumC1454n enumC1454nJn2 = facilityFilterGroup.Jn();
                i10 = enumC1454nJn2 != null ? a.f60680c[enumC1454nJn2.ordinal()] : -1;
                if (i10 == 1) {
                    return 1;
                }
                if (i10 != 5) {
                    return i10 != 6 ? 4 : 2;
                }
                return 3;
            case 3:
                EnumC1454n enumC1454nJn3 = facilityFilterGroup.Jn();
                i10 = enumC1454nJn3 != null ? a.f60680c[enumC1454nJn3.ordinal()] : -1;
                if (i10 == 1) {
                    return 1;
                }
                if (i10 != 5) {
                    return i10 != 7 ? 4 : 2;
                }
                return 3;
            case 4:
                EnumC1454n enumC1454nJn4 = facilityFilterGroup.Jn();
                i10 = enumC1454nJn4 != null ? a.f60680c[enumC1454nJn4.ordinal()] : -1;
                if (i10 == 1) {
                    return 1;
                }
                if (i10 == 5) {
                    return 6;
                }
                switch (i10) {
                    case e.BYTES_FIELD_NUMBER /* 8 */:
                        return 2;
                    case 9:
                        return 4;
                    case 10:
                        return 5;
                    default:
                        return 7;
                }
            case 5:
                EnumC1454n enumC1454nJn5 = facilityFilterGroup.Jn();
                i10 = enumC1454nJn5 != null ? a.f60680c[enumC1454nJn5.ordinal()] : -1;
                if (i10 == 1) {
                    return 1;
                }
                if (i10 == 5) {
                    return 4;
                }
                if (i10 != 11) {
                    return i10 != 12 ? 5 : 3;
                }
                return 2;
            case e.STRING_SET_FIELD_NUMBER /* 6 */:
                EnumC1454n enumC1454nJn6 = facilityFilterGroup.Jn();
                i10 = enumC1454nJn6 != null ? a.f60680c[enumC1454nJn6.ordinal()] : -1;
                if (i10 == 1) {
                    return 1;
                }
                if (i10 != 5) {
                    return i10 != 13 ? 4 : 2;
                }
                return 3;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final boolean l(FacilitySuspensionResponse facilitySuspensionResponse, N parkType) {
        C4448t.f(facilitySuspensionResponse, "<this>");
        C4448t.f(parkType, "parkType");
        W<Suspension> wFn = facilitySuspensionResponse.Fn();
        if (wFn == null || !wFn.isEmpty()) {
            Iterator<Suspension> it = wFn.iterator();
            while (it.hasNext()) {
                if (it.next().K6() == parkType) {
                    return false;
                }
            }
        }
        W<Suspension> wGn = facilitySuspensionResponse.Gn();
        if (wGn == null || !wGn.isEmpty()) {
            Iterator<Suspension> it2 = wGn.iterator();
            while (it2.hasNext()) {
                if (it2.next().K6() == parkType) {
                    return false;
                }
            }
        }
        W<Suspension> wHn = facilitySuspensionResponse.Hn();
        if (wHn == null || !wHn.isEmpty()) {
            Iterator<Suspension> it3 = wHn.iterator();
            while (it3.hasNext()) {
                if (it3.next().K6() == parkType) {
                    return false;
                }
            }
        }
        W<Suspension> wKn = facilitySuspensionResponse.Kn();
        if (wKn == null || !wKn.isEmpty()) {
            Iterator<Suspension> it4 = wKn.iterator();
            while (it4.hasNext()) {
                if (it4.next().K6() == parkType) {
                    return false;
                }
            }
        }
        W<Suspension> wIn = facilitySuspensionResponse.In();
        if (wIn == null || !wIn.isEmpty()) {
            Iterator<Suspension> it5 = wIn.iterator();
            while (it5.hasNext()) {
                if (it5.next().K6() == parkType) {
                    return false;
                }
            }
        }
        W<Suspension> wJn = facilitySuspensionResponse.Jn();
        if (wJn != null && wJn.isEmpty()) {
            return true;
        }
        Iterator<Suspension> it6 = wJn.iterator();
        while (it6.hasNext()) {
            if (it6.next().K6() == parkType) {
                return false;
            }
        }
        return true;
    }

    public static final boolean m(M7.a aVar, OpenState openStatus) {
        C4448t.f(aVar, "<this>");
        C4448t.f(openStatus, "openStatus");
        N parkType = N.TDR;
        Area areaAn = aVar.an();
        if (!(areaAn != null ? C4448t.a(areaAn.Gn(), Boolean.TRUE) : false)) {
            parkType = null;
        }
        if (parkType == null) {
            parkType = aVar.getParkType();
        }
        return openStatus.d(parkType);
    }

    public static final String n(EnumC1451l enumC1451l, Context context) {
        C4448t.f(enumC1451l, "<this>");
        C4448t.f(context, "context");
        switch (a.f60678a[enumC1451l.ordinal()]) {
            case 1:
                String string = context.getString(R$string.label_category_attraction);
                C4448t.e(string, "getString(...)");
                return string;
            case 2:
                String string2 = context.getString(R$string.label_category_entertainment);
                C4448t.e(string2, "getString(...)");
                return string2;
            case 3:
                String string3 = context.getString(R$string.label_category_greeting);
                C4448t.e(string3, "getString(...)");
                return string3;
            case 4:
                String string4 = context.getString(R$string.label_category_restaurant);
                C4448t.e(string4, "getString(...)");
                return string4;
            case 5:
                String string5 = context.getString(R$string.label_category_shop);
                C4448t.e(string5, "getString(...)");
                return string5;
            case e.STRING_SET_FIELD_NUMBER /* 6 */:
                String string6 = context.getString(R$string.label_category_service_spot);
                C4448t.e(string6, "getString(...)");
                return string6;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final String o(M7.a aVar, Context context) {
        C4448t.f(aVar, "<this>");
        C4448t.f(context, "context");
        return e(aVar).b(context);
    }
}

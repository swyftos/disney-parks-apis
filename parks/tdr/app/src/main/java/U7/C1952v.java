package U7;

import Ba.a;
import O7.N;
import O7.l;
import O7.n;
import O7.u0;
import T7.h;
import Ua.s;
import android.content.Context;
import io.realm.W;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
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
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.NoWhenBranchMatchedException;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: ya.v, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: compiled from: FacilityExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\u0007\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u0019\u0010\t\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\t\u0010\u0005\u001a\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\n*\u00020\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u0019\u0010\u0011\u001a\u00020\u0010*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0019\u0010\u0016\u001a\u00020\u0015*\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0019\u0010\u001a\u001a\u00020\u0010*\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001b\"\u0015\u0010\u001f\u001a\u00020\u001c*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e\"\u0015\u0010\"\u001a\u00020\u0006*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b \u0010!\"\u0017\u0010%\u001a\u0004\u0018\u00010\u0003*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b#\u0010$\"\u0015\u0010(\u001a\u00020\u0015*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b&\u0010'\"\u0015\u0010*\u001a\u00020\u0015*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b)\u0010'\"\u0017\u0010-\u001a\u0004\u0018\u00010\u0015*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b+\u0010,\"\u0017\u0010/\u001a\u0004\u0018\u00010\u0003*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b.\u0010$\"\u0015\u00101\u001a\u00020\u0015*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b0\u0010'¨\u00062"}, d2 = {"LP7/a;", "Landroid/content/Context;", "context", "", "o", "(LP7/a;Landroid/content/Context;)Ljava/lang/String;", "LO7/l;", "n", "(LO7/l;Landroid/content/Context;)Ljava/lang/String;", "h", "", "d", "(LP7/a;)Ljava/util/List;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FacilitySuspensionResponse;", "LO7/N;", "parkType", "", "l", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FacilitySuspensionResponse;LO7/N;)Z", "Ljp/tokyodisneyresort/portalapp/domain/data/FacilityFilterGroup;", "facilityCategory", "", "k", "(Ljp/tokyodisneyresort/portalapp/domain/data/FacilityFilterGroup;LO7/l;)I", "Lg8/a;", "openStatus", "m", "(LP7/a;Lg8/a;)Z", "LT7/h;", "e", "(LP7/a;)LT7/h;", "facilityType", "c", "(LP7/a;)LO7/l;", "category", "g", "(LP7/a;)Ljava/lang/String;", "largeImage", "f", "(LP7/a;)I", "iconRes", "i", "noImageRes", "b", "(LP7/a;)Ljava/lang/Integer;", "areaWeight", "a", "areaName", "j", "sponsorFormatLabelRes", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1952v {

    /* JADX INFO: renamed from: ya.v$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FacilityExt.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class C0220a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;

        static {
            int[] iArr = new int[l.values().length];
            try {
                iArr[l.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[l.c.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[l.d.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[l.f.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[l.e.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[l.g.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            a = iArr;
            int[] iArr2 = new int[u0.values().length];
            try {
                iArr2[u0.c.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            b = iArr2;
            int[] iArr3 = new int[n.values().length];
            try {
                iArr3[n.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[n.c.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[n.d.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[n.e.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[n.f.ordinal()] = 5;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[n.g.ordinal()] = 6;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[n.h.ordinal()] = 7;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr3[n.k.ordinal()] = 8;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr3[n.l.ordinal()] = 9;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr3[n.m.ordinal()] = 10;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr3[n.i.ordinal()] = 11;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr3[n.j.ordinal()] = 12;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr3[n.n.ordinal()] = 13;
            } catch (NoSuchFieldError unused20) {
            }
            c = iArr3;
        }
    }

    /* JADX INFO: renamed from: ya.v$b */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return a.d(Long.valueOf(((Tag) t).N9()), Long.valueOf(((Tag) t2).N9()));
        }
    }

    public static final String a(P7.a aVar) {
        C1346t.f(aVar, "<this>");
        if (aVar instanceof Shop) {
            Shop shop = (Shop) aVar;
            if (shop.K6() == N.d) {
                ParkOutArea parkOutAreaIn = shop.in();
                if (parkOutAreaIn != null) {
                    return parkOutAreaIn.getName();
                }
                return null;
            }
            Area areaWm = shop.wm();
            if (areaWm != null) {
                return areaWm.getName();
            }
            return null;
        }
        if (aVar instanceof Restaurant) {
            Restaurant restaurant = (Restaurant) aVar;
            if (restaurant.K6() == N.d) {
                ParkOutArea parkOutAreaKn = restaurant.kn();
                if (parkOutAreaKn != null) {
                    return parkOutAreaKn.getName();
                }
                return null;
            }
            Area areaWm2 = restaurant.wm();
            if (areaWm2 != null) {
                return areaWm2.getName();
            }
            return null;
        }
        if (!(aVar instanceof ServiceSpot)) {
            Area areaWm3 = aVar.wm();
            if (areaWm3 != null) {
                return areaWm3.getName();
            }
            return null;
        }
        ServiceSpot serviceSpot = (ServiceSpot) aVar;
        if (serviceSpot.K6() == N.d) {
            ParkOutArea parkOutAreaFn = serviceSpot.fn();
            if (parkOutAreaFn != null) {
                return parkOutAreaFn.getName();
            }
            return null;
        }
        Area areaWm4 = serviceSpot.wm();
        if (areaWm4 != null) {
            return areaWm4.getName();
        }
        return null;
    }

    public static final Integer b(P7.a aVar) {
        C1346t.f(aVar, "<this>");
        if (aVar instanceof Shop) {
            Shop shop = (Shop) aVar;
            if (shop.K6() == N.d) {
                ParkOutArea parkOutAreaIn = shop.in();
                if (parkOutAreaIn != null) {
                    return Integer.valueOf(parkOutAreaIn.Zm());
                }
                return null;
            }
            Area areaWm = shop.wm();
            if (areaWm != null) {
                return Integer.valueOf(areaWm.Zm());
            }
            return null;
        }
        if (aVar instanceof Restaurant) {
            Restaurant restaurant = (Restaurant) aVar;
            if (restaurant.K6() == N.d) {
                ParkOutArea parkOutAreaKn = restaurant.kn();
                if (parkOutAreaKn != null) {
                    return Integer.valueOf(parkOutAreaKn.Zm());
                }
                return null;
            }
            Area areaWm2 = restaurant.wm();
            if (areaWm2 != null) {
                return Integer.valueOf(areaWm2.Zm());
            }
            return null;
        }
        if (!(aVar instanceof ServiceSpot)) {
            Area areaWm3 = aVar.wm();
            if (areaWm3 != null) {
                return Integer.valueOf(areaWm3.Zm());
            }
            return null;
        }
        ServiceSpot serviceSpot = (ServiceSpot) aVar;
        if (serviceSpot.K6() == N.d) {
            ParkOutArea parkOutAreaFn = serviceSpot.fn();
            if (parkOutAreaFn != null) {
                return Integer.valueOf(parkOutAreaFn.Zm());
            }
            return null;
        }
        Area areaWm4 = serviceSpot.wm();
        if (areaWm4 != null) {
            return Integer.valueOf(areaWm4.Zm());
        }
        return null;
    }

    public static final l c(P7.a aVar) {
        C1346t.f(aVar, "<this>");
        if (aVar instanceof AttractionV2) {
            return l.b;
        }
        if (aVar instanceof Entertainment) {
            return l.c;
        }
        if (aVar instanceof Greeting) {
            return l.d;
        }
        if (aVar instanceof HotelSpot) {
            return l.g;
        }
        if (aVar instanceof Restaurant) {
            return l.f;
        }
        if (aVar instanceof ServiceSpot) {
            return l.g;
        }
        if (aVar instanceof Shop) {
            return l.e;
        }
        throw new IllegalStateException("Unknown facility.");
    }

    public static final List<String> d(P7.a aVar) {
        C1346t.f(aVar, "<this>");
        List listT0 = C1321q.T0(aVar.Ja(), new b());
        ArrayList arrayList = new ArrayList(C1321q.v(listT0, 10));
        Iterator it = listT0.iterator();
        while (it.hasNext()) {
            arrayList.add(((Tag) it.next()).getName());
        }
        return arrayList;
    }

    public static final h e(P7.a aVar) {
        C1346t.f(aVar, "<this>");
        if (aVar instanceof AttractionV2) {
            return h.b;
        }
        if (aVar instanceof Entertainment) {
            return h.c;
        }
        if (aVar instanceof Greeting) {
            return h.d;
        }
        if (aVar instanceof HotelSpot) {
            return h.i;
        }
        if (aVar instanceof Restaurant) {
            return h.e;
        }
        if (aVar instanceof Shop) {
            return h.f;
        }
        if (aVar instanceof ServiceSpot) {
            return h.g;
        }
        if (aVar instanceof SnapPhoto) {
            return h.h;
        }
        throw new IllegalStateException("Unknown facility: " + aVar);
    }

    public static final int f(P7.a aVar) {
        C1346t.f(aVar, "<this>");
        if (aVar instanceof AttractionV2) {
            return ((AttractionV2) aVar).ne();
        }
        if (aVar instanceof Entertainment) {
            return ((Entertainment) aVar).ne();
        }
        if (aVar instanceof Greeting) {
            return ((Greeting) aVar).ne();
        }
        if (aVar instanceof Restaurant) {
            return ((Restaurant) aVar).ne();
        }
        if (aVar instanceof Shop) {
            return ((Shop) aVar).ne();
        }
        if (aVar instanceof ServiceSpot) {
            return ((ServiceSpot) aVar).ne();
        }
        if (aVar instanceof SnapPhoto) {
            return ((SnapPhoto) aVar).ne();
        }
        return -1;
    }

    public static final String g(P7.a aVar) {
        C1346t.f(aVar, "<this>");
        RealmString realmString = (RealmString) C1321q.n0(aVar.Hm());
        if (realmString != null) {
            return realmString.Zm();
        }
        return null;
    }

    public static final String h(P7.a aVar, Context context) {
        C1346t.f(aVar, "<this>");
        C1346t.f(context, "context");
        String strK = N.k(aVar.K6(), context);
        String strA = a(aVar);
        if (strA == null) {
            strA = context.getString(R.string.label_area_other);
            C1346t.e(strA, "getString(...)");
        }
        ArrayList arrayListG = C1321q.g(strK, strA);
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListG) {
            if (!s.i0((String) obj)) {
                arrayList.add(obj);
            }
        }
        return C1321q.v0(arrayList, "\u3000", null, null, 0, null, null, 62, null);
    }

    public static final int i(P7.a aVar) {
        C1346t.f(aVar, "<this>");
        if (aVar instanceof AttractionV2) {
            return ((AttractionV2) aVar).id();
        }
        if (aVar instanceof Entertainment) {
            return ((Entertainment) aVar).id();
        }
        if (aVar instanceof Greeting) {
            return ((Greeting) aVar).id();
        }
        if (aVar instanceof Restaurant) {
            return ((Restaurant) aVar).id();
        }
        if (aVar instanceof Shop) {
            return ((Shop) aVar).id();
        }
        if (aVar instanceof ServiceSpot) {
            return ((ServiceSpot) aVar).id();
        }
        if (aVar instanceof SnapPhoto) {
            return ((SnapPhoto) aVar).id();
        }
        return -1;
    }

    public static final int j(P7.a aVar) {
        C1346t.f(aVar, "<this>");
        if ((aVar instanceof Greeting) || (aVar instanceof Restaurant) || (aVar instanceof Shop)) {
            return R.string.label_sponsor_hosted_by;
        }
        if (!(aVar instanceof ServiceSpot)) {
            return R.string.label_sponsor_presented_by;
        }
        ServiceSpotType serviceSpotTypeKn = ((ServiceSpot) aVar).kn();
        u0 u0VarAn = serviceSpotTypeKn != null ? serviceSpotTypeKn.an() : null;
        return (u0VarAn == null ? -1 : C0220a.b[u0VarAn.ordinal()]) == 1 ? R.string.label_sponsor_presented_by : R.string.label_sponsor_hosted_by;
    }

    public static final int k(FacilityFilterGroup facilityFilterGroup, l facilityCategory) {
        int i;
        C1346t.f(facilityFilterGroup, "<this>");
        C1346t.f(facilityCategory, "facilityCategory");
        switch (C0220a.a[facilityCategory.ordinal()]) {
            case WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY /* 1 */:
                n nVarDn = facilityFilterGroup.dn();
                i = nVarDn != null ? C0220a.c[nVarDn.ordinal()] : -1;
                if (i == 1) {
                    return 1;
                }
                if (i == 2) {
                    return 2;
                }
                if (i == 3) {
                    return 3;
                }
                if (i != 4) {
                    return i != 5 ? 6 : 5;
                }
                return 4;
            case WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK /* 2 */:
                n nVarDn2 = facilityFilterGroup.dn();
                i = nVarDn2 != null ? C0220a.c[nVarDn2.ordinal()] : -1;
                if (i == 1) {
                    return 1;
                }
                if (i != 5) {
                    return i != 6 ? 4 : 2;
                }
                return 3;
            case 3:
                n nVarDn3 = facilityFilterGroup.dn();
                i = nVarDn3 != null ? C0220a.c[nVarDn3.ordinal()] : -1;
                if (i == 1) {
                    return 1;
                }
                if (i != 5) {
                    return i != 7 ? 4 : 2;
                }
                return 3;
            case 4:
                n nVarDn4 = facilityFilterGroup.dn();
                i = nVarDn4 != null ? C0220a.c[nVarDn4.ordinal()] : -1;
                if (i == 1) {
                    return 1;
                }
                if (i == 5) {
                    return 6;
                }
                switch (i) {
                    case 8:
                        return 2;
                    case 9:
                        return 4;
                    case 10:
                        return 5;
                    default:
                        return 7;
                }
            case 5:
                n nVarDn5 = facilityFilterGroup.dn();
                i = nVarDn5 != null ? C0220a.c[nVarDn5.ordinal()] : -1;
                if (i == 1) {
                    return 1;
                }
                if (i == 5) {
                    return 4;
                }
                if (i != 11) {
                    return i != 12 ? 5 : 3;
                }
                return 2;
            case 6:
                n nVarDn6 = facilityFilterGroup.dn();
                i = nVarDn6 != null ? C0220a.c[nVarDn6.ordinal()] : -1;
                if (i == 1) {
                    return 1;
                }
                if (i != 5) {
                    return i != 13 ? 4 : 2;
                }
                return 3;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final boolean l(FacilitySuspensionResponse facilitySuspensionResponse, N parkType) {
        C1346t.f(facilitySuspensionResponse, "<this>");
        C1346t.f(parkType, "parkType");
        W wZm = facilitySuspensionResponse.Zm();
        if (wZm == null || !wZm.isEmpty()) {
            Iterator it = wZm.iterator();
            while (it.hasNext()) {
                if (((Suspension) it.next()).K6() == parkType) {
                    return false;
                }
            }
        }
        W wAn = facilitySuspensionResponse.an();
        if (wAn == null || !wAn.isEmpty()) {
            Iterator it2 = wAn.iterator();
            while (it2.hasNext()) {
                if (((Suspension) it2.next()).K6() == parkType) {
                    return false;
                }
            }
        }
        W wBn = facilitySuspensionResponse.bn();
        if (wBn == null || !wBn.isEmpty()) {
            Iterator it3 = wBn.iterator();
            while (it3.hasNext()) {
                if (((Suspension) it3.next()).K6() == parkType) {
                    return false;
                }
            }
        }
        W wEn = facilitySuspensionResponse.en();
        if (wEn == null || !wEn.isEmpty()) {
            Iterator it4 = wEn.iterator();
            while (it4.hasNext()) {
                if (((Suspension) it4.next()).K6() == parkType) {
                    return false;
                }
            }
        }
        W wCn = facilitySuspensionResponse.cn();
        if (wCn == null || !wCn.isEmpty()) {
            Iterator it5 = wCn.iterator();
            while (it5.hasNext()) {
                if (((Suspension) it5.next()).K6() == parkType) {
                    return false;
                }
            }
        }
        W wDn = facilitySuspensionResponse.dn();
        if (wDn != null && wDn.isEmpty()) {
            return true;
        }
        Iterator it6 = wDn.iterator();
        while (it6.hasNext()) {
            if (((Suspension) it6.next()).K6() == parkType) {
                return false;
            }
        }
        return true;
    }

    public static final boolean m(P7.a aVar, g8.a openStatus) {
        C1346t.f(aVar, "<this>");
        C1346t.f(openStatus, "openStatus");
        N nK6 = N.d;
        Area areaWm = aVar.wm();
        if (!(areaWm != null ? C1346t.a(areaWm.an(), Boolean.TRUE) : false)) {
            nK6 = null;
        }
        if (nK6 == null) {
            nK6 = aVar.K6();
        }
        return openStatus.d(nK6);
    }

    public static final String n(l lVar, Context context) {
        C1346t.f(lVar, "<this>");
        C1346t.f(context, "context");
        switch (C0220a.a[lVar.ordinal()]) {
            case WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY /* 1 */:
                String string = context.getString(R.string.label_category_attraction);
                C1346t.e(string, "getString(...)");
                return string;
            case WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK /* 2 */:
                String string2 = context.getString(R.string.label_category_entertainment);
                C1346t.e(string2, "getString(...)");
                return string2;
            case 3:
                String string3 = context.getString(R.string.label_category_greeting);
                C1346t.e(string3, "getString(...)");
                return string3;
            case 4:
                String string4 = context.getString(R.string.label_category_restaurant);
                C1346t.e(string4, "getString(...)");
                return string4;
            case 5:
                String string5 = context.getString(R.string.label_category_shop);
                C1346t.e(string5, "getString(...)");
                return string5;
            case 6:
                String string6 = context.getString(R.string.label_category_service_spot);
                C1346t.e(string6, "getString(...)");
                return string6;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final String o(P7.a aVar, Context context) {
        C1346t.f(aVar, "<this>");
        C1346t.f(context, "context");
        return e(aVar).b(context);
    }
}

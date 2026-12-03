package U7;

import Ba.a;
import Ka.l;
import Ka.p;
import P7.c;
import T7.h;
import Ua.s;
import android.location.Location;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.maps.model.LatLng;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionV2;
import jp.tokyodisneyresort.portalapp.domain.data.Entertainment;
import jp.tokyodisneyresort.portalapp.domain.data.Greeting;
import jp.tokyodisneyresort.portalapp.domain.data.Restaurant;
import jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot;
import jp.tokyodisneyresort.portalapp.domain.data.ServiceSpotType;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p079za.q;
import w6.b;

/* JADX INFO: renamed from: ya.o0, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: compiled from: ListExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\u001a7\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a1\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b\u001a'\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\f\u0010\r\u001a'\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0001*\u00020\u000e*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u000f\u0010\r\u001a'\u0010\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0001\u0010\r\u001a%\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u0002*\b\u0012\u0004\u0012\u00020\u00100\u00022\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014\u001a%\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0002*\b\u0012\u0004\u0012\u00020\u00150\u00022\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0016\u0010\u0014\u001aM\u0010\u001f\u001a\u00028\u0002\"\u0004\b\u0000\u0010\u0001\"\b\b\u0001\u0010\u0018*\u00020\u0017\"\b\b\u0002\u0010\u001a*\u00020\u0019*\b\u0012\u0004\u0012\u00028\u00000\u001b2\u0006\u0010\u001c\u001a\u00028\u00022\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001d¢\u0006\u0004\b\u001f\u0010 \u001a+\u0010$\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0001*\u00020!*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%\u001a\u001f\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010\u0002*\b\u0012\u0004\u0012\u00020&0\u0002¢\u0006\u0004\b\u001a\u0010\r¨\u0006'"}, d2 = {"LP7/a;", "T", "", "", "latitude", "longitude", "Q", "(Ljava/util/List;DD)Ljava/util/List;", "Ljava/util/Date;", "targetDate", "W", "(Ljava/util/List;Ljava/util/Date;)Ljava/util/List;", "F", "(Ljava/util/List;)Ljava/util/List;", "LP7/c;", "K", "Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;", "Lg8/a;", "openState", "a0", "(Ljava/util/List;Lg8/a;)Ljava/util/List;", "Ljp/tokyodisneyresort/portalapp/domain/data/Greeting;", "g0", "Landroid/view/View;", "R", "Landroid/view/ViewGroup;", "C", "", "destination", "Lkotlin/Function1;", "transform", "A", "(Ljava/lang/Iterable;Landroid/view/ViewGroup;LKa/l;)Landroid/view/ViewGroup;", "Lw6/b;", "Lcom/google/android/gms/maps/model/LatLng;", "latLng", "B", "(Ljava/util/List;Lcom/google/android/gms/maps/model/LatLng;)Lw6/b;", "", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1939o0 {

    /* JADX INFO: renamed from: ya.o0$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class C0219a<T> implements Comparator {
        final /* synthetic */ LatLng a;

        public C0219a(LatLng latLng) {
            this.a = latLng;
        }

        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            b bVar = (b) t;
            float[] fArr = new float[3];
            LatLng latLng = this.a;
            Location.distanceBetween(latLng.a, latLng.b, bVar.getPosition().a, bVar.getPosition().b, fArr);
            Float fValueOf = Float.valueOf(fArr[0]);
            b bVar2 = (b) t2;
            float[] fArr2 = new float[3];
            LatLng latLng2 = this.a;
            Location.distanceBetween(latLng2.a, latLng2.b, bVar2.getPosition().a, bVar2.getPosition().b, fArr2);
            return a.d(fValueOf, Float.valueOf(fArr2[0]));
        }
    }

    public static final <T, R extends View, C extends ViewGroup> C A(Iterable<? extends T> iterable, C destination, l<? super T, ? extends R> transform) {
        C1346t.f(iterable, "<this>");
        C1346t.f(destination, "destination");
        C1346t.f(transform, "transform");
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            destination.addView(transform.invoke(it.next()));
        }
        return destination;
    }

    public static final <T extends b> T B(List<? extends T> list, LatLng latLng) {
        C1346t.f(list, "<this>");
        C1346t.f(latLng, "latLng");
        return (T) C1321q.n0(C1321q.T0(list, new C0219a(latLng)));
    }

    public static final List<String> C(List<String> list) {
        C1346t.f(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        final p pVar = new p() { // from class: ya.N
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(C1939o0.D((String) obj, (String) obj2));
            }
        };
        return C1321q.T0(list, new Comparator() { // from class: ya.Z
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C1939o0.E(pVar, obj, obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int D(String str, String str2) {
        C1346t.c(str);
        List listI0 = s.I0(str, new String[]{"-"}, false, 0, 6, null);
        C1346t.c(str2);
        List listI1 = s.I0(str2, new String[]{"-"}, false, 0, 6, null);
        q qVar = listI0.size() < listI1.size() ? new q(listI0, listI1) : new q(listI1, listI0);
        List list = (List) qVar.a();
        int size = ((List) qVar.b()).size();
        for (int i = 0; i < size; i++) {
            if (C1321q.m(list) < i) {
                return listI0.size() < listI1.size() ? -1 : 1;
            }
            String str3 = (String) listI0.get(i);
            String str4 = (String) listI1.get(i);
            if (!C1346t.a(str3, str4)) {
                if (str3.length() == str4.length()) {
                    return str3.compareTo(str4) < 0 ? -1 : 1;
                }
                return str3.length() < str4.length() ? -1 : 1;
            }
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int E(p pVar, Object obj, Object obj2) {
        return ((Number) pVar.invoke(obj, obj2)).intValue();
    }

    public static final <T extends P7.a> List<T> F(List<? extends T> list) {
        C1346t.f(list, "<this>");
        return C1321q.T0(list, a.b(new l() { // from class: ya.i0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C1939o0.J((P7.a) obj);
            }
        }, new l() { // from class: ya.j0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C1939o0.G((P7.a) obj);
            }
        }, new l() { // from class: ya.k0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C1939o0.H((P7.a) obj);
            }
        }, new l() { // from class: ya.l0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C1939o0.I((P7.a) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable G(P7.a it) {
        C1346t.f(it, "it");
        return C1952v.e(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable H(P7.a it) {
        ServiceSpotType serviceSpotTypeKn;
        C1346t.f(it, "it");
        ServiceSpot serviceSpot = it instanceof ServiceSpot ? (ServiceSpot) it : null;
        return Long.valueOf((serviceSpot == null || (serviceSpotTypeKn = serviceSpot.kn()) == null) ? Long.MAX_VALUE : serviceSpotTypeKn.N9());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable I(P7.a it) {
        C1346t.f(it, "it");
        return Long.valueOf(it.N9());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable J(P7.a it) {
        C1346t.f(it, "it");
        Integer numB = C1952v.b(it);
        if (numB != null) {
            return numB;
        }
        return Integer.MAX_VALUE;
    }

    public static final <T extends c> List<T> K(List<? extends T> list) {
        C1346t.f(list, "<this>");
        return C1321q.T0(list, a.b(new l() { // from class: ya.b0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C1939o0.L((c) obj);
            }
        }, new l() { // from class: ya.c0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C1939o0.M((c) obj);
            }
        }, new l() { // from class: ya.d0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C1939o0.N((c) obj);
            }
        }, new l() { // from class: ya.e0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C1939o0.O((c) obj);
            }
        }, new l() { // from class: ya.f0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C1939o0.P((c) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable L(c it) {
        C1346t.f(it, "it");
        return Integer.valueOf(it.K6().ordinal());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable M(c it) {
        C1346t.f(it, "it");
        Integer numA = C1908E0.a(it);
        if (numA != null) {
            return numA;
        }
        return Integer.MAX_VALUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable N(c it) {
        C1346t.f(it, "it");
        h hVarD = C1908E0.d(it);
        return hVarD != null ? hVarD : h.g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable O(c it) {
        ServiceSpotType serviceSpotTypeKn;
        C1346t.f(it, "it");
        ServiceSpot serviceSpot = it instanceof ServiceSpot ? (ServiceSpot) it : null;
        return Long.valueOf((serviceSpot == null || (serviceSpotTypeKn = serviceSpot.kn()) == null) ? Long.MAX_VALUE : serviceSpotTypeKn.N9());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable P(c it) {
        C1346t.f(it, "it");
        Long lE = C1908E0.e(it);
        if (lE != null) {
            return lE;
        }
        return Long.MAX_VALUE;
    }

    public static final <T extends P7.a> List<T> Q(List<? extends T> list, final double d, final double d2) {
        C1346t.f(list, "<this>");
        return C1321q.T0(list, a.b(new l() { // from class: ya.g0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C1939o0.R(d, d2, (P7.a) obj);
            }
        }, new l() { // from class: ya.h0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C1939o0.S((P7.a) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:10:0x0021  */
    public static final Comparable R(double d, double d2, P7.a it) {
        double d3;
        C1346t.f(it, "it");
        float[] fArr = new float[3];
        String latitude = it.getLatitude();
        double d4 = 0.0d;
        if (latitude == null) {
            d3 = 0.0d;
        } else {
            if (latitude.length() <= 0) {
                latitude = null;
            }
            if (latitude != null) {
                d3 = Double.parseDouble(latitude);
            } else {
                d3 = 0.0d;
            }
        }
        String longitude = it.getLongitude();
        if (longitude != null) {
            String str = longitude.length() > 0 ? longitude : null;
            if (str != null) {
                d4 = Double.parseDouble(str);
            }
        }
        Location.distanceBetween(d, d2, d3, d4, fArr);
        return Float.valueOf(fArr[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable S(P7.a it) {
        C1346t.f(it, "it");
        return Long.valueOf(it.N9());
    }

    public static final <T extends P7.a> List<T> T(List<? extends T> list) {
        C1346t.f(list, "<this>");
        return C1321q.T0(list, a.b(new l() { // from class: ya.Y
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C1939o0.U((P7.a) obj);
            }
        }, new l() { // from class: ya.a0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C1939o0.V((P7.a) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable U(P7.a it) {
        C1346t.f(it, "it");
        return it.Zg();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable V(P7.a it) {
        C1346t.f(it, "it");
        return Long.valueOf(it.N9());
    }

    public static final <T extends P7.a> List<T> W(List<? extends T> list, final Date targetDate) {
        C1346t.f(list, "<this>");
        C1346t.f(targetDate, "targetDate");
        return C1321q.T0(list, a.b(new l() { // from class: ya.m0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C1939o0.Y(targetDate, (P7.a) obj);
            }
        }, new l() { // from class: ya.n0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C1939o0.Z((P7.a) obj);
            }
        }));
    }

    public static /* synthetic */ List X(List list, Date date, int i, Object obj) {
        if ((i & 1) != 0) {
            date = new Date();
        }
        return W(list, date);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable Y(Date date, P7.a it) {
        Integer numC;
        C1346t.f(it, "it");
        Integer numValueOf = null;
        if (it instanceof AttractionV2) {
            Integer numZ = C1917c.z((AttractionV2) it, true, date);
            if (numZ != null) {
                numValueOf = Integer.valueOf(numZ.intValue() * (-1));
            }
        } else if (it instanceof Greeting) {
            Integer numU = I.u((Greeting) it, true, date);
            if (numU != null) {
                numValueOf = Integer.valueOf(numU.intValue() * (-1));
            }
        } else if ((it instanceof Restaurant) && (numC = R0.z((Restaurant) it, true, date).c()) != null) {
            numValueOf = Integer.valueOf(numC.intValue() * (-1));
        }
        if (numValueOf == null) {
            return Integer.MAX_VALUE;
        }
        return numValueOf;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable Z(P7.a it) {
        C1346t.f(it, "it");
        return Long.valueOf(it.N9());
    }

    public static final List<Entertainment> a0(List<? extends Entertainment> list, final g8.a openState) {
        C1346t.f(list, "<this>");
        C1346t.f(openState, "openState");
        return C1321q.T0(list, a.b(new l() { // from class: ya.T
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C1939o0.b0((Entertainment) obj);
            }
        }, new l() { // from class: ya.U
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C1939o0.c0((Entertainment) obj);
            }
        }, new l() { // from class: ya.V
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C1939o0.d0(openState, (Entertainment) obj);
            }
        }, new l() { // from class: ya.W
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C1939o0.e0((Entertainment) obj);
            }
        }, new l() { // from class: ya.X
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C1939o0.f0((Entertainment) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable b0(Entertainment it) {
        C1346t.f(it, "it");
        return Boolean.valueOf(!it.pn());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable c0(Entertainment it) {
        C1346t.f(it, "it");
        return Integer.valueOf(C1944r.t(it));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable d0(g8.a aVar, Entertainment it) {
        C1346t.f(it, "it");
        Date dateA = C1944r.a(it, aVar);
        return dateA != null ? dateA : new Date(Long.MAX_VALUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable e0(Entertainment it) {
        C1346t.f(it, "it");
        return it.Zg();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable f0(Entertainment it) {
        C1346t.f(it, "it");
        return Long.valueOf(it.N9());
    }

    public static final List<Greeting> g0(List<? extends Greeting> list, final g8.a openState) {
        C1346t.f(list, "<this>");
        C1346t.f(openState, "openState");
        return C1321q.T0(list, a.b(new l() { // from class: ya.O
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C1939o0.h0((Greeting) obj);
            }
        }, new l() { // from class: ya.P
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C1939o0.i0(openState, (Greeting) obj);
            }
        }, new l() { // from class: ya.Q
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C1939o0.j0((Greeting) obj);
            }
        }, new l() { // from class: ya.S
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C1939o0.k0((Greeting) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable h0(Greeting it) {
        C1346t.f(it, "it");
        Integer numB = C1952v.b(it);
        if (numB != null) {
            return numB;
        }
        return Integer.MAX_VALUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable i0(g8.a aVar, Greeting it) {
        C1346t.f(it, "it");
        Date dateA = I.a(it, aVar);
        return dateA != null ? dateA : new Date(Long.MAX_VALUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable j0(Greeting it) {
        C1346t.f(it, "it");
        return it.Zg();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable k0(Greeting it) {
        C1346t.f(it, "it");
        return Long.valueOf(it.N9());
    }
}

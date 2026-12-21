package p311xa;

import Ka.l;
import Ka.p;
import M7.a;
import M7.c;
import Q7.h;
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
import p075f8.OpenState;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p242s6.b;
import p337za.q;

/* JADX INFO: renamed from: xa.p0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ListExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\u001a7\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a1\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b\u001a'\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\f\u0010\r\u001a'\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0001*\u00020\u000e*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u000f\u0010\r\u001a'\u0010\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0001\u0010\r\u001a%\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u0002*\b\u0012\u0004\u0012\u00020\u00100\u00022\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014\u001a%\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0002*\b\u0012\u0004\u0012\u00020\u00150\u00022\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0016\u0010\u0014\u001aM\u0010\u001f\u001a\u00028\u0002\"\u0004\b\u0000\u0010\u0001\"\b\b\u0001\u0010\u0018*\u00020\u0017\"\b\b\u0002\u0010\u001a*\u00020\u0019*\b\u0012\u0004\u0012\u00028\u00000\u001b2\u0006\u0010\u001c\u001a\u00028\u00022\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001d¢\u0006\u0004\b\u001f\u0010 \u001a+\u0010$\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0001*\u00020!*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%\u001a\u001f\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010\u0002*\b\u0012\u0004\u0012\u00020&0\u0002¢\u0006\u0004\b\u001a\u0010\r¨\u0006'"}, d2 = {"LM7/a;", "T", "", "", "latitude", "longitude", "Q", "(Ljava/util/List;DD)Ljava/util/List;", "Ljava/util/Date;", "targetDate", "W", "(Ljava/util/List;Ljava/util/Date;)Ljava/util/List;", "F", "(Ljava/util/List;)Ljava/util/List;", "LM7/c;", "K", "Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;", "Lf8/a;", "openState", "a0", "(Ljava/util/List;Lf8/a;)Ljava/util/List;", "Ljp/tokyodisneyresort/portalapp/domain/data/Greeting;", "g0", "Landroid/view/View;", "R", "Landroid/view/ViewGroup;", "C", "", "destination", "Lkotlin/Function1;", "transform", "A", "(Ljava/lang/Iterable;Landroid/view/ViewGroup;LKa/l;)Landroid/view/ViewGroup;", "Ls6/b;", "Lcom/google/android/gms/maps/model/LatLng;", "latLng", "B", "(Ljava/util/List;Lcom/google/android/gms/maps/model/LatLng;)Ls6/b;", "", "portalapp_v3.12.7_20261207_prdRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class C5738p0 {

    /* JADX INFO: renamed from: xa.p0$a */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a<T> implements Comparator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ LatLng f60644a;

        public a(LatLng latLng) {
            this.f60644a = latLng;
        }

        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            b bVar = (b) t10;
            float[] fArr = new float[3];
            LatLng latLng = this.f60644a;
            Location.distanceBetween(latLng.f29389a, latLng.f29390b, bVar.getLatLng().f29389a, bVar.getLatLng().f29390b, fArr);
            Float fValueOf = Float.valueOf(fArr[0]);
            b bVar2 = (b) t11;
            float[] fArr2 = new float[3];
            LatLng latLng2 = this.f60644a;
            Location.distanceBetween(latLng2.f29389a, latLng2.f29390b, bVar2.getLatLng().f29389a, bVar2.getLatLng().f29390b, fArr2);
            return Ba.a.d(fValueOf, Float.valueOf(fArr2[0]));
        }
    }

    public static final <T, R extends View, C extends ViewGroup> C A(Iterable<? extends T> iterable, C destination, l<? super T, ? extends R> transform) {
        C4448t.f(iterable, "<this>");
        C4448t.f(destination, "destination");
        C4448t.f(transform, "transform");
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            destination.addView(transform.invoke(it.next()));
        }
        return destination;
    }

    public static final <T extends b> T B(List<? extends T> list, LatLng latLng) {
        C4448t.f(list, "<this>");
        C4448t.f(latLng, "latLng");
        return (T) C4423q.n0(C4423q.T0(list, new a(latLng)));
    }

    public static final List<String> C(List<String> list) {
        C4448t.f(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        final p pVar = new p() { // from class: xa.O
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(C5738p0.D((String) obj, (String) obj2));
            }
        };
        return C4423q.T0(list, new Comparator() { // from class: xa.a0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C5738p0.E(pVar, obj, obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int D(String str, String str2) {
        C4448t.c(str);
        List listI0 = s.I0(str, new String[]{"-"}, false, 0, 6, null);
        C4448t.c(str2);
        List listI1 = s.I0(str2, new String[]{"-"}, false, 0, 6, null);
        q qVar = listI0.size() < listI1.size() ? new q(listI0, listI1) : new q(listI1, listI0);
        List list = (List) qVar.a();
        int size = ((List) qVar.b()).size();
        for (int i10 = 0; i10 < size; i10++) {
            if (C4423q.m(list) < i10) {
                return listI0.size() < listI1.size() ? -1 : 1;
            }
            String str3 = (String) listI0.get(i10);
            String str4 = (String) listI1.get(i10);
            if (!C4448t.a(str3, str4)) {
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

    public static final <T extends M7.a> List<T> F(List<? extends T> list) {
        C4448t.f(list, "<this>");
        return C4423q.T0(list, Ba.a.b(new l() { // from class: xa.j0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C5738p0.J((a) obj);
            }
        }, new l() { // from class: xa.k0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C5738p0.G((a) obj);
            }
        }, new l() { // from class: xa.l0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C5738p0.H((a) obj);
            }
        }, new l() { // from class: xa.m0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C5738p0.I((a) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable G(M7.a it) {
        C4448t.f(it, "it");
        return C5750w.e(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable H(M7.a it) {
        ServiceSpotType serviceSpotTypeQn;
        C4448t.f(it, "it");
        ServiceSpot serviceSpot = it instanceof ServiceSpot ? (ServiceSpot) it : null;
        return Long.valueOf((serviceSpot == null || (serviceSpotTypeQn = serviceSpot.Qn()) == null) ? Long.MAX_VALUE : serviceSpotTypeQn.U9());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable I(M7.a it) {
        C4448t.f(it, "it");
        return Long.valueOf(it.U9());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable J(M7.a it) {
        C4448t.f(it, "it");
        Integer numB = C5750w.b(it);
        if (numB != null) {
            return numB;
        }
        return Integer.MAX_VALUE;
    }

    public static final <T extends c> List<T> K(List<? extends T> list) {
        C4448t.f(list, "<this>");
        return C4423q.T0(list, Ba.a.b(new l() { // from class: xa.c0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C5738p0.L((c) obj);
            }
        }, new l() { // from class: xa.d0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C5738p0.M((c) obj);
            }
        }, new l() { // from class: xa.e0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C5738p0.N((c) obj);
            }
        }, new l() { // from class: xa.f0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C5738p0.O((c) obj);
            }
        }, new l() { // from class: xa.g0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C5738p0.P((c) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable L(c it) {
        C4448t.f(it, "it");
        return Integer.valueOf(it.getParkType().ordinal());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable M(c it) {
        C4448t.f(it, "it");
        Integer numA = F0.a(it);
        if (numA != null) {
            return numA;
        }
        return Integer.MAX_VALUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable N(c it) {
        C4448t.f(it, "it");
        h hVarD = F0.d(it);
        return hVarD != null ? hVarD : h.SERVICE_SPOT;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable O(c it) {
        ServiceSpotType serviceSpotTypeQn;
        C4448t.f(it, "it");
        ServiceSpot serviceSpot = it instanceof ServiceSpot ? (ServiceSpot) it : null;
        return Long.valueOf((serviceSpot == null || (serviceSpotTypeQn = serviceSpot.Qn()) == null) ? Long.MAX_VALUE : serviceSpotTypeQn.U9());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable P(c it) {
        C4448t.f(it, "it");
        Long lE = F0.e(it);
        if (lE != null) {
            return lE;
        }
        return Long.MAX_VALUE;
    }

    public static final <T extends M7.a> List<T> Q(List<? extends T> list, final double d10, final double d11) {
        C4448t.f(list, "<this>");
        return C4423q.T0(list, Ba.a.b(new l() { // from class: xa.h0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C5738p0.R(d10, d11, (a) obj);
            }
        }, new l() { // from class: xa.i0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C5738p0.S((a) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:10:0x0021  */
    public static final Comparable R(double d10, double d11, M7.a it) {
        double d12;
        C4448t.f(it, "it");
        float[] fArr = new float[3];
        String latitude = it.getLatitude();
        double d13 = 0.0d;
        if (latitude == null) {
            d12 = 0.0d;
        } else {
            if (latitude.length() <= 0) {
                latitude = null;
            }
            if (latitude != null) {
                d12 = Double.parseDouble(latitude);
            } else {
                d12 = 0.0d;
            }
        }
        String longitude = it.getLongitude();
        if (longitude != null) {
            String str = longitude.length() > 0 ? longitude : null;
            if (str != null) {
                d13 = Double.parseDouble(str);
            }
        }
        Location.distanceBetween(d10, d11, d12, d13, fArr);
        return Float.valueOf(fArr[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable S(M7.a it) {
        C4448t.f(it, "it");
        return Long.valueOf(it.U9());
    }

    public static final <T extends M7.a> List<T> T(List<? extends T> list) {
        C4448t.f(list, "<this>");
        return C4423q.T0(list, Ba.a.b(new l() { // from class: xa.Z
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C5738p0.U((a) obj);
            }
        }, new l() { // from class: xa.b0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C5738p0.V((a) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable U(M7.a it) {
        C4448t.f(it, "it");
        return it.th();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable V(M7.a it) {
        C4448t.f(it, "it");
        return Long.valueOf(it.U9());
    }

    public static final <T extends M7.a> List<T> W(List<? extends T> list, final Date targetDate) {
        C4448t.f(list, "<this>");
        C4448t.f(targetDate, "targetDate");
        return C4423q.T0(list, Ba.a.b(new l() { // from class: xa.n0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C5738p0.Y(targetDate, (a) obj);
            }
        }, new l() { // from class: xa.o0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C5738p0.Z((a) obj);
            }
        }));
    }

    public static /* synthetic */ List X(List list, Date date, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            date = new Date();
        }
        return W(list, date);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable Y(Date date, M7.a it) {
        Integer numC;
        C4448t.f(it, "it");
        Integer numValueOf = null;
        if (it instanceof AttractionV2) {
            Integer numZ = C5711c.z((AttractionV2) it, true, date);
            if (numZ != null) {
                numValueOf = Integer.valueOf(numZ.intValue() * (-1));
            }
        } else if (it instanceof Greeting) {
            Integer numU = J.u((Greeting) it, true, date);
            if (numU != null) {
                numValueOf = Integer.valueOf(numU.intValue() * (-1));
            }
        } else if ((it instanceof Restaurant) && (numC = T0.z((Restaurant) it, true, date).c()) != null) {
            numValueOf = Integer.valueOf(numC.intValue() * (-1));
        }
        if (numValueOf == null) {
            return Integer.MAX_VALUE;
        }
        return numValueOf;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable Z(M7.a it) {
        C4448t.f(it, "it");
        return Long.valueOf(it.U9());
    }

    public static final List<Entertainment> a0(List<? extends Entertainment> list, final OpenState openState) {
        C4448t.f(list, "<this>");
        C4448t.f(openState, "openState");
        return C4423q.T0(list, Ba.a.b(new l() { // from class: xa.U
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C5738p0.b0((Entertainment) obj);
            }
        }, new l() { // from class: xa.V
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C5738p0.c0((Entertainment) obj);
            }
        }, new l() { // from class: xa.W
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C5738p0.d0(openState, (Entertainment) obj);
            }
        }, new l() { // from class: xa.X
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C5738p0.e0((Entertainment) obj);
            }
        }, new l() { // from class: xa.Y
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C5738p0.f0((Entertainment) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable b0(Entertainment it) {
        C4448t.f(it, "it");
        return Boolean.valueOf(!it.Vn());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable c0(Entertainment it) {
        C4448t.f(it, "it");
        return Integer.valueOf(r.t(it));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable d0(OpenState openState, Entertainment it) {
        C4448t.f(it, "it");
        Date dateA = r.a(it, openState);
        return dateA != null ? dateA : new Date(Long.MAX_VALUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable e0(Entertainment it) {
        C4448t.f(it, "it");
        return it.th();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable f0(Entertainment it) {
        C4448t.f(it, "it");
        return Long.valueOf(it.U9());
    }

    public static final List<Greeting> g0(List<? extends Greeting> list, final OpenState openState) {
        C4448t.f(list, "<this>");
        C4448t.f(openState, "openState");
        return C4423q.T0(list, Ba.a.b(new l() { // from class: xa.P
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C5738p0.h0((Greeting) obj);
            }
        }, new l() { // from class: xa.Q
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C5738p0.i0(openState, (Greeting) obj);
            }
        }, new l() { // from class: xa.S
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C5738p0.j0((Greeting) obj);
            }
        }, new l() { // from class: xa.T
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C5738p0.k0((Greeting) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable h0(Greeting it) {
        C4448t.f(it, "it");
        Integer numB = C5750w.b(it);
        if (numB != null) {
            return numB;
        }
        return Integer.MAX_VALUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable i0(OpenState openState, Greeting it) {
        C4448t.f(it, "it");
        Date dateA = J.a(it, openState);
        return dateA != null ? dateA : new Date(Long.MAX_VALUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable j0(Greeting it) {
        C4448t.f(it, "it");
        return it.th();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable k0(Greeting it) {
        C4448t.f(it, "it");
        return Long.valueOf(it.U9());
    }
}

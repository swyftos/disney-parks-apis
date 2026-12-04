package io.realm;

import io.realm.internal.OsList;
import io.realm.internal.OsObject;
import io.realm.internal.OsObjectSchemaInfo;
import io.realm.internal.OsSchemaInfo;
import io.realm.internal.Table;
import io.realm.internal.objectstore.OsObjectBuilder;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import jp.tokyodisneyresort.portalapp.domain.data.HotelRoomGuideRoute;
import jp.tokyodisneyresort.portalapp.domain.data.HotelRoomGuideRouteStep;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_HotelRoomGuideRouteRealmProxy extends HotelRoomGuideRoute implements io.realm.internal.o, InterfaceC1623w2 {
    private static final OsObjectSchemaInfo g = gn();
    private a d;
    private J<HotelRoomGuideRoute> e;
    private W<HotelRoomGuideRouteStep> f;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;

        a(OsSchemaInfo osSchemaInfo) {
            super(3);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("HotelRoomGuideRoute");
            this.e = a("startPoint", "startPoint", osObjectSchemaInfoB);
            this.f = a("routeSteps", "routeSteps", osObjectSchemaInfoB);
            this.g = a("weight", "weight", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
            aVar2.g = aVar.g;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_HotelRoomGuideRouteRealmProxy() {
        this.e.k();
    }

    public static HotelRoomGuideRoute cn(M m, a aVar, HotelRoomGuideRoute hotelRoomGuideRoute, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        boolean z2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        Z z3 = (io.realm.internal.o) map.get(hotelRoomGuideRoute);
        if (z3 != null) {
            return (HotelRoomGuideRoute) z3;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(HotelRoomGuideRoute.class), set);
        osObjectBuilder.n1(aVar.e, hotelRoomGuideRoute.getStartPoint());
        osObjectBuilder.h1(aVar.g, Integer.valueOf(hotelRoomGuideRoute.getWeight()));
        jp_tokyodisneyresort_portalapp_domain_data_HotelRoomGuideRouteRealmProxy jp_tokyodisneyresort_portalapp_domain_data_hotelroomguiderouterealmproxyMn = mn(m, osObjectBuilder.o1());
        map.put(hotelRoomGuideRoute, jp_tokyodisneyresort_portalapp_domain_data_hotelroomguiderouterealmproxyMn);
        W<HotelRoomGuideRouteStep> routeSteps = hotelRoomGuideRoute.getRouteSteps();
        if (routeSteps != null) {
            W<HotelRoomGuideRouteStep> routeSteps2 = jp_tokyodisneyresort_portalapp_domain_data_hotelroomguiderouterealmproxyMn.getRouteSteps();
            routeSteps2.clear();
            int i = 0;
            while (i < routeSteps.size()) {
                HotelRoomGuideRouteStep hotelRoomGuideRouteStep = routeSteps.get(i);
                HotelRoomGuideRouteStep hotelRoomGuideRouteStep2 = (HotelRoomGuideRouteStep) map.get(hotelRoomGuideRouteStep);
                if (hotelRoomGuideRouteStep2 != null) {
                    routeSteps2.add(hotelRoomGuideRouteStep2);
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                } else {
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                    routeSteps2.add(jp_tokyodisneyresort_portalapp_domain_data_HotelRoomGuideRouteStepRealmProxy.hn(m2, (jp_tokyodisneyresort_portalapp_domain_data_HotelRoomGuideRouteStepRealmProxy.a) m.Y().h(HotelRoomGuideRouteStep.class), hotelRoomGuideRouteStep, z2, map2, set2));
                }
                i++;
                m = m2;
                z = z2;
                map = map2;
                set = set2;
            }
        }
        return jp_tokyodisneyresort_portalapp_domain_data_hotelroomguiderouterealmproxyMn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static HotelRoomGuideRoute dn(M m, a aVar, HotelRoomGuideRoute hotelRoomGuideRoute, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((hotelRoomGuideRoute instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(hotelRoomGuideRoute)) {
            io.realm.internal.o oVar = (io.realm.internal.o) hotelRoomGuideRoute;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return hotelRoomGuideRoute;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(hotelRoomGuideRoute);
        return z2 != null ? (HotelRoomGuideRoute) z2 : cn(m, aVar, hotelRoomGuideRoute, z, map, set);
    }

    public static a en(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static HotelRoomGuideRoute fn(HotelRoomGuideRoute hotelRoomGuideRoute, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        HotelRoomGuideRoute hotelRoomGuideRoute2;
        if (i > i2 || hotelRoomGuideRoute == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(hotelRoomGuideRoute);
        if (aVar == null) {
            hotelRoomGuideRoute2 = new HotelRoomGuideRoute();
            map.put(hotelRoomGuideRoute, new io.realm.internal.o.a<>(i, hotelRoomGuideRoute2));
        } else {
            if (i >= aVar.a) {
                return (HotelRoomGuideRoute) aVar.b;
            }
            HotelRoomGuideRoute hotelRoomGuideRoute3 = (HotelRoomGuideRoute) aVar.b;
            aVar.a = i;
            hotelRoomGuideRoute2 = hotelRoomGuideRoute3;
        }
        hotelRoomGuideRoute2.Bg(hotelRoomGuideRoute.getStartPoint());
        if (i == i2) {
            hotelRoomGuideRoute2.oh(null);
        } else {
            W<HotelRoomGuideRouteStep> routeSteps = hotelRoomGuideRoute.getRouteSteps();
            W<HotelRoomGuideRouteStep> w = new W<>();
            hotelRoomGuideRoute2.oh(w);
            int i3 = i + 1;
            int size = routeSteps.size();
            for (int i4 = 0; i4 < size; i4++) {
                w.add(jp_tokyodisneyresort_portalapp_domain_data_HotelRoomGuideRouteStepRealmProxy.jn(routeSteps.get(i4), i3, i2, map));
            }
        }
        hotelRoomGuideRoute2.s1(hotelRoomGuideRoute.getWeight());
        return hotelRoomGuideRoute2;
    }

    private static OsObjectSchemaInfo gn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "HotelRoomGuideRoute", false, 3, 0);
        bVar.b("", "startPoint", RealmFieldType.STRING, false, false, true);
        bVar.a("", "routeSteps", RealmFieldType.LIST, "HotelRoomGuideRouteStep");
        bVar.b("", "weight", RealmFieldType.INTEGER, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo hn() {
        return g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long in(M m, HotelRoomGuideRoute hotelRoomGuideRoute, Map<Z, Long> map) {
        if ((hotelRoomGuideRoute instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(hotelRoomGuideRoute)) {
            io.realm.internal.o oVar = (io.realm.internal.o) hotelRoomGuideRoute;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(HotelRoomGuideRoute.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(HotelRoomGuideRoute.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(hotelRoomGuideRoute, Long.valueOf(jCreateRow));
        String startPoint = hotelRoomGuideRoute.getStartPoint();
        if (startPoint != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, startPoint, false);
        }
        W<HotelRoomGuideRouteStep> routeSteps = hotelRoomGuideRoute.getRouteSteps();
        if (routeSteps != null) {
            OsList osList = new OsList(tableN1.v(jCreateRow), aVar.f);
            for (HotelRoomGuideRouteStep hotelRoomGuideRouteStep : routeSteps) {
                Long lValueOf = map.get(hotelRoomGuideRouteStep);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_HotelRoomGuideRouteStepRealmProxy.mn(m, hotelRoomGuideRouteStep, map));
                }
                osList.k(lValueOf.longValue());
            }
        }
        Table.nativeSetLong(nativePtr, aVar.g, jCreateRow, hotelRoomGuideRoute.getWeight(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void jn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(HotelRoomGuideRoute.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(HotelRoomGuideRoute.class);
        while (it.hasNext()) {
            HotelRoomGuideRoute hotelRoomGuideRoute = (HotelRoomGuideRoute) it.next();
            if (!map.containsKey(hotelRoomGuideRoute)) {
                if ((hotelRoomGuideRoute instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(hotelRoomGuideRoute)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) hotelRoomGuideRoute;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(hotelRoomGuideRoute, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(hotelRoomGuideRoute, Long.valueOf(jCreateRow));
                String startPoint = hotelRoomGuideRoute.getStartPoint();
                if (startPoint != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, startPoint, false);
                }
                W<HotelRoomGuideRouteStep> routeSteps = hotelRoomGuideRoute.getRouteSteps();
                if (routeSteps != null) {
                    OsList osList = new OsList(tableN1.v(jCreateRow), aVar.f);
                    for (HotelRoomGuideRouteStep hotelRoomGuideRouteStep : routeSteps) {
                        Long lValueOf = map.get(hotelRoomGuideRouteStep);
                        if (lValueOf == null) {
                            lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_HotelRoomGuideRouteStepRealmProxy.mn(m, hotelRoomGuideRouteStep, map));
                        }
                        osList.k(lValueOf.longValue());
                    }
                }
                Table.nativeSetLong(nativePtr, aVar.g, jCreateRow, hotelRoomGuideRoute.getWeight(), false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long kn(M m, HotelRoomGuideRoute hotelRoomGuideRoute, Map<Z, Long> map) {
        if ((hotelRoomGuideRoute instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(hotelRoomGuideRoute)) {
            io.realm.internal.o oVar = (io.realm.internal.o) hotelRoomGuideRoute;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(HotelRoomGuideRoute.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(HotelRoomGuideRoute.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(hotelRoomGuideRoute, Long.valueOf(jCreateRow));
        String startPoint = hotelRoomGuideRoute.getStartPoint();
        if (startPoint != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, startPoint, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        OsList osList = new OsList(tableN1.v(jCreateRow), aVar.f);
        W<HotelRoomGuideRouteStep> routeSteps = hotelRoomGuideRoute.getRouteSteps();
        if (routeSteps == null || routeSteps.size() != osList.Y()) {
            osList.K();
            if (routeSteps != null) {
                for (HotelRoomGuideRouteStep hotelRoomGuideRouteStep : routeSteps) {
                    Long lValueOf = map.get(hotelRoomGuideRouteStep);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_HotelRoomGuideRouteStepRealmProxy.on(m, hotelRoomGuideRouteStep, map));
                    }
                    osList.k(lValueOf.longValue());
                }
            }
        } else {
            int size = routeSteps.size();
            for (int i = 0; i < size; i++) {
                HotelRoomGuideRouteStep hotelRoomGuideRouteStep2 = routeSteps.get(i);
                Long lValueOf2 = map.get(hotelRoomGuideRouteStep2);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_HotelRoomGuideRouteStepRealmProxy.on(m, hotelRoomGuideRouteStep2, map));
                }
                osList.V(i, lValueOf2.longValue());
            }
        }
        Table.nativeSetLong(nativePtr, aVar.g, jCreateRow, hotelRoomGuideRoute.getWeight(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void ln(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table table;
        long j;
        long j2;
        Table tableN1 = m.n1(HotelRoomGuideRoute.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(HotelRoomGuideRoute.class);
        while (it.hasNext()) {
            HotelRoomGuideRoute hotelRoomGuideRoute = (HotelRoomGuideRoute) it.next();
            if (!map.containsKey(hotelRoomGuideRoute)) {
                if ((hotelRoomGuideRoute instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(hotelRoomGuideRoute)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) hotelRoomGuideRoute;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(hotelRoomGuideRoute, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(hotelRoomGuideRoute, Long.valueOf(jCreateRow));
                String startPoint = hotelRoomGuideRoute.getStartPoint();
                if (startPoint != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, startPoint, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                OsList osList = new OsList(tableN1.v(jCreateRow), aVar.f);
                W<HotelRoomGuideRouteStep> routeSteps = hotelRoomGuideRoute.getRouteSteps();
                if (routeSteps == null || routeSteps.size() != osList.Y()) {
                    table = tableN1;
                    j = nativePtr;
                    j2 = jCreateRow;
                    osList.K();
                    if (routeSteps != null) {
                        for (HotelRoomGuideRouteStep hotelRoomGuideRouteStep : routeSteps) {
                            Long lValueOf = map.get(hotelRoomGuideRouteStep);
                            if (lValueOf == null) {
                                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_HotelRoomGuideRouteStepRealmProxy.on(m, hotelRoomGuideRouteStep, map));
                            }
                            osList.k(lValueOf.longValue());
                        }
                    }
                } else {
                    int size = routeSteps.size();
                    int i = 0;
                    while (i < size) {
                        HotelRoomGuideRouteStep hotelRoomGuideRouteStep2 = routeSteps.get(i);
                        Long lValueOf2 = map.get(hotelRoomGuideRouteStep2);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_HotelRoomGuideRouteStepRealmProxy.on(m, hotelRoomGuideRouteStep2, map));
                        }
                        osList.V(i, lValueOf2.longValue());
                        i++;
                        routeSteps = routeSteps;
                        tableN1 = tableN1;
                        nativePtr = nativePtr;
                        jCreateRow = jCreateRow;
                    }
                    table = tableN1;
                    j = nativePtr;
                    j2 = jCreateRow;
                }
                nativePtr = j;
                Table.nativeSetLong(nativePtr, aVar.g, j2, hotelRoomGuideRoute.getWeight(), false);
                tableN1 = table;
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_HotelRoomGuideRouteRealmProxy mn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(HotelRoomGuideRoute.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_HotelRoomGuideRouteRealmProxy jp_tokyodisneyresort_portalapp_domain_data_hotelroomguiderouterealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_HotelRoomGuideRouteRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_hotelroomguiderouterealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelRoomGuideRoute, io.realm.InterfaceC1623w2
    public void Bg(String str) {
        if (!this.e.g()) {
            this.e.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'startPoint' to null.");
            }
            this.e.f().a(this.d.e, str);
            return;
        }
        if (this.e.c()) {
            io.realm.internal.q qVarF = this.e.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'startPoint' to null.");
            }
            qVarF.b().O(this.d.e, qVarF.T(), str, true);
        }
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.e != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.d = (a) dVar.c();
        J<HotelRoomGuideRoute> j = new J<>(this);
        this.e = j;
        j.m(dVar.e());
        this.e.n(dVar.f());
        this.e.j(dVar.b());
        this.e.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelRoomGuideRoute, io.realm.InterfaceC1623w2
    /* JADX INFO: renamed from: cg */
    public W<HotelRoomGuideRouteStep> getRouteSteps() {
        this.e.e().i();
        W<HotelRoomGuideRouteStep> w = this.f;
        if (w != null) {
            return w;
        }
        W<HotelRoomGuideRouteStep> w2 = new W<>(HotelRoomGuideRouteStep.class, this.e.f().G(this.d.f), this.e.e());
        this.f = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelRoomGuideRoute, io.realm.InterfaceC1623w2
    /* JADX INFO: renamed from: e */
    public int getWeight() {
        this.e.e().i();
        return (int) this.e.f().E(this.d.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelRoomGuideRoute, io.realm.InterfaceC1623w2
    public void oh(W<HotelRoomGuideRouteStep> w) {
        int i = 0;
        if (this.e.g()) {
            if (!this.e.c() || this.e.d().contains("routeSteps")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.e.e();
                W<HotelRoomGuideRouteStep> w2 = new W<>();
                for (HotelRoomGuideRouteStep hotelRoomGuideRouteStep : w) {
                    if (hotelRoomGuideRouteStep == null || AbstractC1490c0.Wm(hotelRoomGuideRouteStep)) {
                        w2.add(hotelRoomGuideRouteStep);
                    } else {
                        w2.add((HotelRoomGuideRouteStep) m.Z0(hotelRoomGuideRouteStep, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.e.e().i();
        OsList osListG = this.e.f().G(this.d.f);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (HotelRoomGuideRouteStep) w.get(i);
                this.e.b(z);
                osListG.V(i, ((io.realm.internal.o) z).wd().f().T());
                i++;
            }
            return;
        }
        osListG.K();
        if (w == null) {
            return;
        }
        int size2 = w.size();
        while (i < size2) {
            Z z2 = (HotelRoomGuideRouteStep) w.get(i);
            this.e.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelRoomGuideRoute, io.realm.InterfaceC1623w2
    public void s1(int i) {
        if (!this.e.g()) {
            this.e.e().i();
            this.e.f().j(this.d.g, i);
        } else if (this.e.c()) {
            io.realm.internal.q qVarF = this.e.f();
            qVarF.b().M(this.d.g, qVarF.T(), i, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.HotelRoomGuideRoute, io.realm.InterfaceC1623w2
    /* JADX INFO: renamed from: vh */
    public String getStartPoint() {
        this.e.e().i();
        return this.e.f().O(this.d.e);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.e;
    }
}

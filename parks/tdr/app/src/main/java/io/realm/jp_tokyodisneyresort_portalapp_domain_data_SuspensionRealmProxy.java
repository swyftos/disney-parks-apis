package io.realm;

import io.realm.internal.OsList;
import io.realm.internal.OsObject;
import io.realm.internal.OsObjectSchemaInfo;
import io.realm.internal.OsSchemaInfo;
import io.realm.internal.Table;
import io.realm.internal.objectstore.OsObjectBuilder;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import jp.tokyodisneyresort.portalapp.domain.data.Suspension;
import jp.tokyodisneyresort.portalapp.domain.data.SuspensionAnnotaion;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy extends Suspension implements io.realm.internal.o, InterfaceC1573m4 {
    private static final OsObjectSchemaInfo k = hn();
    private a h;
    private J<Suspension> i;
    private W<SuspensionAnnotaion> j;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;
        long i;
        long j;
        long k;

        a(OsSchemaInfo osSchemaInfo) {
            super(7);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("Suspension");
            this.e = a("id", "id", osObjectSchemaInfoB);
            this.f = a("name", "name", osObjectSchemaInfoB);
            this.g = a("nameKana", "nameKana", osObjectSchemaInfoB);
            this.h = a("parkTypeValue", "parkTypeValue", osObjectSchemaInfoB);
            this.i = a("area", "area", osObjectSchemaInfoB);
            this.j = a("startDate", "startDate", osObjectSchemaInfoB);
            this.k = a("annotations", "annotations", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
            aVar2.g = aVar.g;
            aVar2.h = aVar.h;
            aVar2.i = aVar.i;
            aVar2.j = aVar.j;
            aVar2.k = aVar.k;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy() {
        this.i.k();
    }

    public static Suspension dn(M m, a aVar, Suspension suspension, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        boolean z2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        Z z3 = (io.realm.internal.o) map.get(suspension);
        if (z3 != null) {
            return (Suspension) z3;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(Suspension.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(suspension.getId()));
        osObjectBuilder.n1(aVar.f, suspension.getName());
        osObjectBuilder.n1(aVar.g, suspension.getNameKana());
        osObjectBuilder.n1(aVar.h, suspension.getParkTypeValue());
        osObjectBuilder.n1(aVar.i, suspension.getArea());
        osObjectBuilder.d1(aVar.j, suspension.getStartDate());
        jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy jp_tokyodisneyresort_portalapp_domain_data_suspensionrealmproxyNn = nn(m, osObjectBuilder.o1());
        map.put(suspension, jp_tokyodisneyresort_portalapp_domain_data_suspensionrealmproxyNn);
        W<SuspensionAnnotaion> annotations = suspension.getAnnotations();
        if (annotations != null) {
            W<SuspensionAnnotaion> annotations2 = jp_tokyodisneyresort_portalapp_domain_data_suspensionrealmproxyNn.getAnnotations();
            annotations2.clear();
            int i = 0;
            while (i < annotations.size()) {
                SuspensionAnnotaion suspensionAnnotaion = annotations.get(i);
                SuspensionAnnotaion suspensionAnnotaion2 = (SuspensionAnnotaion) map.get(suspensionAnnotaion);
                if (suspensionAnnotaion2 != null) {
                    annotations2.add(suspensionAnnotaion2);
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                } else {
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                    annotations2.add(jp_tokyodisneyresort_portalapp_domain_data_SuspensionAnnotaionRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_data_SuspensionAnnotaionRealmProxy.a) m.Y().h(SuspensionAnnotaion.class), suspensionAnnotaion, z2, map2, set2));
                }
                i++;
                m = m2;
                z = z2;
                map = map2;
                set = set2;
            }
        }
        return jp_tokyodisneyresort_portalapp_domain_data_suspensionrealmproxyNn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Suspension en(M m, a aVar, Suspension suspension, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((suspension instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(suspension)) {
            io.realm.internal.o oVar = (io.realm.internal.o) suspension;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return suspension;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(suspension);
        return z2 != null ? (Suspension) z2 : dn(m, aVar, suspension, z, map, set);
    }

    public static a fn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Suspension gn(Suspension suspension, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        Suspension suspension2;
        if (i > i2 || suspension == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(suspension);
        if (aVar == null) {
            suspension2 = new Suspension();
            map.put(suspension, new io.realm.internal.o.a<>(i, suspension2));
        } else {
            if (i >= aVar.a) {
                return (Suspension) aVar.b;
            }
            Suspension suspension3 = (Suspension) aVar.b;
            aVar.a = i;
            suspension2 = suspension3;
        }
        suspension2.d(suspension.getId());
        suspension2.b(suspension.getName());
        suspension2.R(suspension.getNameKana());
        suspension2.l(suspension.getParkTypeValue());
        suspension2.zi(suspension.getArea());
        suspension2.aj(suspension.getStartDate());
        if (i == i2) {
            suspension2.h3(null);
            return suspension2;
        }
        W<SuspensionAnnotaion> annotations = suspension.getAnnotations();
        W<SuspensionAnnotaion> w = new W<>();
        suspension2.h3(w);
        int i3 = i + 1;
        int size = annotations.size();
        for (int i4 = 0; i4 < size; i4++) {
            w.add(jp_tokyodisneyresort_portalapp_domain_data_SuspensionAnnotaionRealmProxy.dn(annotations.get(i4), i3, i2, map));
        }
        return suspension2;
    }

    private static OsObjectSchemaInfo hn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "Suspension", false, 7, 0);
        bVar.b("", "id", RealmFieldType.INTEGER, false, false, true);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "name", realmFieldType, false, false, true);
        bVar.b("", "nameKana", realmFieldType, false, false, true);
        bVar.b("", "parkTypeValue", realmFieldType, false, false, true);
        bVar.b("", "area", realmFieldType, false, false, false);
        bVar.b("", "startDate", RealmFieldType.DATE, false, false, true);
        bVar.a("", "annotations", RealmFieldType.LIST, "SuspensionAnnotaion");
        return bVar.d();
    }

    public static OsObjectSchemaInfo in() {
        return k;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long jn(M m, Suspension suspension, Map<Z, Long> map) {
        if ((suspension instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(suspension)) {
            io.realm.internal.o oVar = (io.realm.internal.o) suspension;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(Suspension.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(Suspension.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(suspension, Long.valueOf(jCreateRow));
        Table.nativeSetLong(nativePtr, aVar.e, jCreateRow, suspension.getId(), false);
        String name = suspension.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, name, false);
        }
        String nameKana = suspension.getNameKana();
        if (nameKana != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, nameKana, false);
        }
        String parkTypeValue = suspension.getParkTypeValue();
        if (parkTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, parkTypeValue, false);
        }
        String area = suspension.getArea();
        if (area != null) {
            Table.nativeSetString(nativePtr, aVar.i, jCreateRow, area, false);
        }
        Date startDate = suspension.getStartDate();
        if (startDate != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.j, jCreateRow, startDate.getTime(), false);
        }
        W<SuspensionAnnotaion> annotations = suspension.getAnnotations();
        if (annotations != null) {
            OsList osList = new OsList(tableN1.v(jCreateRow), aVar.k);
            for (SuspensionAnnotaion suspensionAnnotaion : annotations) {
                Long lValueOf = map.get(suspensionAnnotaion);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SuspensionAnnotaionRealmProxy.gn(m, suspensionAnnotaion, map));
                }
                osList.k(lValueOf.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void kn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(Suspension.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(Suspension.class);
        while (it.hasNext()) {
            Suspension suspension = (Suspension) it.next();
            if (!map.containsKey(suspension)) {
                if ((suspension instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(suspension)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) suspension;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(suspension, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(suspension, Long.valueOf(jCreateRow));
                Table.nativeSetLong(nativePtr, aVar.e, jCreateRow, suspension.getId(), false);
                String name = suspension.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, name, false);
                }
                String nameKana = suspension.getNameKana();
                if (nameKana != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, nameKana, false);
                }
                String parkTypeValue = suspension.getParkTypeValue();
                if (parkTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, parkTypeValue, false);
                }
                String area = suspension.getArea();
                if (area != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jCreateRow, area, false);
                }
                Date startDate = suspension.getStartDate();
                if (startDate != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.j, jCreateRow, startDate.getTime(), false);
                }
                W<SuspensionAnnotaion> annotations = suspension.getAnnotations();
                if (annotations != null) {
                    OsList osList = new OsList(tableN1.v(jCreateRow), aVar.k);
                    for (SuspensionAnnotaion suspensionAnnotaion : annotations) {
                        Long lValueOf = map.get(suspensionAnnotaion);
                        if (lValueOf == null) {
                            lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SuspensionAnnotaionRealmProxy.gn(m, suspensionAnnotaion, map));
                        }
                        osList.k(lValueOf.longValue());
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long ln(M m, Suspension suspension, Map<Z, Long> map) {
        if ((suspension instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(suspension)) {
            io.realm.internal.o oVar = (io.realm.internal.o) suspension;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(Suspension.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(Suspension.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(suspension, Long.valueOf(jCreateRow));
        Table.nativeSetLong(nativePtr, aVar.e, jCreateRow, suspension.getId(), false);
        String name = suspension.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, name, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        String nameKana = suspension.getNameKana();
        if (nameKana != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, nameKana, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        }
        String parkTypeValue = suspension.getParkTypeValue();
        if (parkTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, parkTypeValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
        }
        String area = suspension.getArea();
        if (area != null) {
            Table.nativeSetString(nativePtr, aVar.i, jCreateRow, area, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
        }
        Date startDate = suspension.getStartDate();
        if (startDate != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.j, jCreateRow, startDate.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.j, jCreateRow, false);
        }
        OsList osList = new OsList(tableN1.v(jCreateRow), aVar.k);
        W<SuspensionAnnotaion> annotations = suspension.getAnnotations();
        if (annotations == null || annotations.size() != osList.Y()) {
            osList.K();
            if (annotations != null) {
                for (SuspensionAnnotaion suspensionAnnotaion : annotations) {
                    Long lValueOf = map.get(suspensionAnnotaion);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SuspensionAnnotaionRealmProxy.in(m, suspensionAnnotaion, map));
                    }
                    osList.k(lValueOf.longValue());
                }
            }
        } else {
            int size = annotations.size();
            for (int i = 0; i < size; i++) {
                SuspensionAnnotaion suspensionAnnotaion2 = annotations.get(i);
                Long lValueOf2 = map.get(suspensionAnnotaion2);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SuspensionAnnotaionRealmProxy.in(m, suspensionAnnotaion2, map));
                }
                osList.V(i, lValueOf2.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void mn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(Suspension.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(Suspension.class);
        while (it.hasNext()) {
            Suspension suspension = (Suspension) it.next();
            if (!map.containsKey(suspension)) {
                if ((suspension instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(suspension)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) suspension;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(suspension, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(suspension, Long.valueOf(jCreateRow));
                Table.nativeSetLong(nativePtr, aVar.e, jCreateRow, suspension.getId(), false);
                String name = suspension.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, name, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                String nameKana = suspension.getNameKana();
                if (nameKana != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, nameKana, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
                String parkTypeValue = suspension.getParkTypeValue();
                if (parkTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, parkTypeValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
                }
                String area = suspension.getArea();
                if (area != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jCreateRow, area, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
                }
                Date startDate = suspension.getStartDate();
                if (startDate != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.j, jCreateRow, startDate.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.j, jCreateRow, false);
                }
                OsList osList = new OsList(tableN1.v(jCreateRow), aVar.k);
                W<SuspensionAnnotaion> annotations = suspension.getAnnotations();
                if (annotations == null || annotations.size() != osList.Y()) {
                    osList.K();
                    if (annotations != null) {
                        for (SuspensionAnnotaion suspensionAnnotaion : annotations) {
                            Long lValueOf = map.get(suspensionAnnotaion);
                            if (lValueOf == null) {
                                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SuspensionAnnotaionRealmProxy.in(m, suspensionAnnotaion, map));
                            }
                            osList.k(lValueOf.longValue());
                        }
                    }
                } else {
                    int size = annotations.size();
                    for (int i = 0; i < size; i++) {
                        SuspensionAnnotaion suspensionAnnotaion2 = annotations.get(i);
                        Long lValueOf2 = map.get(suspensionAnnotaion2);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SuspensionAnnotaionRealmProxy.in(m, suspensionAnnotaion2, map));
                        }
                        osList.V(i, lValueOf2.longValue());
                    }
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy nn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(Suspension.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy jp_tokyodisneyresort_portalapp_domain_data_suspensionrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_SuspensionRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_suspensionrealmproxy;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.i != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.h = (a) dVar.c();
        J<Suspension> j = new J<>(this);
        this.i = j;
        j.m(dVar.e());
        this.i.n(dVar.f());
        this.i.j(dVar.b());
        this.i.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Suspension, io.realm.InterfaceC1573m4
    /* JADX INFO: renamed from: M */
    public String getArea() {
        this.i.e().i();
        return this.i.f().O(this.h.i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Suspension, io.realm.InterfaceC1573m4
    /* JADX INFO: renamed from: Q */
    public String getNameKana() {
        this.i.e().i();
        return this.i.f().O(this.h.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Suspension, io.realm.InterfaceC1573m4
    public void R(String str) {
        if (!this.i.g()) {
            this.i.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'nameKana' to null.");
            }
            this.i.f().a(this.h.g, str);
            return;
        }
        if (this.i.c()) {
            io.realm.internal.q qVarF = this.i.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'nameKana' to null.");
            }
            qVarF.b().O(this.h.g, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Suspension, io.realm.InterfaceC1573m4
    /* JADX INFO: renamed from: Z3 */
    public W<SuspensionAnnotaion> getAnnotations() {
        this.i.e().i();
        W<SuspensionAnnotaion> w = this.j;
        if (w != null) {
            return w;
        }
        W<SuspensionAnnotaion> w2 = new W<>(SuspensionAnnotaion.class, this.i.f().G(this.h.k), this.i.e());
        this.j = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Suspension, io.realm.InterfaceC1573m4
    /* JADX INFO: renamed from: a */
    public long getId() {
        this.i.e().i();
        return this.i.f().E(this.h.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Suspension, io.realm.InterfaceC1573m4
    public void aj(Date date) {
        if (!this.i.g()) {
            this.i.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'startDate' to null.");
            }
            this.i.f().t(this.h.j, date);
            return;
        }
        if (this.i.c()) {
            io.realm.internal.q qVarF = this.i.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'startDate' to null.");
            }
            qVarF.b().J(this.h.j, qVarF.T(), date, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Suspension, io.realm.InterfaceC1573m4
    public void b(String str) {
        if (!this.i.g()) {
            this.i.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'name' to null.");
            }
            this.i.f().a(this.h.f, str);
            return;
        }
        if (this.i.c()) {
            io.realm.internal.q qVarF = this.i.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'name' to null.");
            }
            qVarF.b().O(this.h.f, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Suspension, io.realm.InterfaceC1573m4
    /* JADX INFO: renamed from: c */
    public String getName() {
        this.i.e().i();
        return this.i.f().O(this.h.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Suspension, io.realm.InterfaceC1573m4
    public void d(long j) {
        if (!this.i.g()) {
            this.i.e().i();
            this.i.f().j(this.h.e, j);
        } else if (this.i.c()) {
            io.realm.internal.q qVarF = this.i.f();
            qVarF.b().M(this.h.e, qVarF.T(), j, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Suspension, io.realm.InterfaceC1573m4
    public void h3(W<SuspensionAnnotaion> w) {
        int i = 0;
        if (this.i.g()) {
            if (!this.i.c() || this.i.d().contains("annotations")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.i.e();
                W<SuspensionAnnotaion> w2 = new W<>();
                for (SuspensionAnnotaion suspensionAnnotaion : w) {
                    if (suspensionAnnotaion == null || AbstractC1490c0.Wm(suspensionAnnotaion)) {
                        w2.add(suspensionAnnotaion);
                    } else {
                        w2.add((SuspensionAnnotaion) m.Z0(suspensionAnnotaion, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.i.e().i();
        OsList osListG = this.i.f().G(this.h.k);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (SuspensionAnnotaion) w.get(i);
                this.i.b(z);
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
            Z z2 = (SuspensionAnnotaion) w.get(i);
            this.i.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Suspension, io.realm.InterfaceC1573m4
    /* JADX INFO: renamed from: k */
    public String getParkTypeValue() {
        this.i.e().i();
        return this.i.f().O(this.h.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Suspension, io.realm.InterfaceC1573m4
    public void l(String str) {
        if (!this.i.g()) {
            this.i.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'parkTypeValue' to null.");
            }
            this.i.f().a(this.h.h, str);
            return;
        }
        if (this.i.c()) {
            io.realm.internal.q qVarF = this.i.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'parkTypeValue' to null.");
            }
            qVarF.b().O(this.h.h, qVarF.T(), str, true);
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.i;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Suspension, io.realm.InterfaceC1573m4
    /* JADX INFO: renamed from: zg */
    public Date getStartDate() {
        this.i.e().i();
        return this.i.f().H(this.h.j);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Suspension, io.realm.InterfaceC1573m4
    public void zi(String str) {
        if (!this.i.g()) {
            this.i.e().i();
            if (str == null) {
                this.i.f().n(this.h.i);
                return;
            } else {
                this.i.f().a(this.h.i, str);
                return;
            }
        }
        if (this.i.c()) {
            io.realm.internal.q qVarF = this.i.f();
            if (str == null) {
                qVarF.b().N(this.h.i, qVarF.T(), true);
            } else {
                qVarF.b().O(this.h.i, qVarF.T(), str, true);
            }
        }
    }
}

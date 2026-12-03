package io.realm;

import io.realm.internal.OsObject;
import io.realm.internal.OsObjectSchemaInfo;
import io.realm.internal.OsSchemaInfo;
import io.realm.internal.Table;
import io.realm.internal.objectstore.OsObjectBuilder;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestAreaInfo;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_EntryRequestAreaInfoRealmProxy extends EntryRequestAreaInfo implements io.realm.internal.o, N1 {
    private static final OsObjectSchemaInfo g = gn();
    private a e;
    private J<EntryRequestAreaInfo> f;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;

        a(OsSchemaInfo osSchemaInfo) {
            super(4);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("EntryRequestAreaInfo");
            this.e = a("id", "id", osObjectSchemaInfoB);
            this.f = a("name", "name", osObjectSchemaInfoB);
            this.g = a("shortName", "shortName", osObjectSchemaInfoB);
            this.h = a("showSeatTypeValue", "showSeatTypeValue", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
            aVar2.g = aVar.g;
            aVar2.h = aVar.h;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_EntryRequestAreaInfoRealmProxy() {
        this.f.k();
    }

    public static EntryRequestAreaInfo cn(M m, a aVar, EntryRequestAreaInfo entryRequestAreaInfo, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(entryRequestAreaInfo);
        if (oVar != null) {
            return (EntryRequestAreaInfo) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(EntryRequestAreaInfo.class), set);
        osObjectBuilder.n1(aVar.e, entryRequestAreaInfo.getId());
        osObjectBuilder.n1(aVar.f, entryRequestAreaInfo.getName());
        osObjectBuilder.n1(aVar.g, entryRequestAreaInfo.getShortName());
        osObjectBuilder.n1(aVar.h, entryRequestAreaInfo.getShowSeatTypeValue());
        jp_tokyodisneyresort_portalapp_domain_data_EntryRequestAreaInfoRealmProxy jp_tokyodisneyresort_portalapp_domain_data_entryrequestareainforealmproxyMn = mn(m, osObjectBuilder.o1());
        map.put(entryRequestAreaInfo, jp_tokyodisneyresort_portalapp_domain_data_entryrequestareainforealmproxyMn);
        return jp_tokyodisneyresort_portalapp_domain_data_entryrequestareainforealmproxyMn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static EntryRequestAreaInfo dn(M m, a aVar, EntryRequestAreaInfo entryRequestAreaInfo, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((entryRequestAreaInfo instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entryRequestAreaInfo)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entryRequestAreaInfo;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return entryRequestAreaInfo;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(entryRequestAreaInfo);
        return z2 != null ? (EntryRequestAreaInfo) z2 : cn(m, aVar, entryRequestAreaInfo, z, map, set);
    }

    public static a en(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static EntryRequestAreaInfo fn(EntryRequestAreaInfo entryRequestAreaInfo, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        EntryRequestAreaInfo entryRequestAreaInfo2;
        if (i > i2 || entryRequestAreaInfo == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(entryRequestAreaInfo);
        if (aVar == null) {
            entryRequestAreaInfo2 = new EntryRequestAreaInfo();
            map.put(entryRequestAreaInfo, new io.realm.internal.o.a<>(i, entryRequestAreaInfo2));
        } else {
            if (i >= aVar.a) {
                return (EntryRequestAreaInfo) aVar.b;
            }
            EntryRequestAreaInfo entryRequestAreaInfo3 = (EntryRequestAreaInfo) aVar.b;
            aVar.a = i;
            entryRequestAreaInfo2 = entryRequestAreaInfo3;
        }
        entryRequestAreaInfo2.N(entryRequestAreaInfo.getId());
        entryRequestAreaInfo2.b(entryRequestAreaInfo.getName());
        entryRequestAreaInfo2.sd(entryRequestAreaInfo.getShortName());
        entryRequestAreaInfo2.K2(entryRequestAreaInfo.getShowSeatTypeValue());
        return entryRequestAreaInfo2;
    }

    private static OsObjectSchemaInfo gn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "EntryRequestAreaInfo", false, 4, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "id", realmFieldType, false, false, false);
        bVar.b("", "name", realmFieldType, false, false, false);
        bVar.b("", "shortName", realmFieldType, false, false, false);
        bVar.b("", "showSeatTypeValue", realmFieldType, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo hn() {
        return g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long in(M m, EntryRequestAreaInfo entryRequestAreaInfo, Map<Z, Long> map) {
        if ((entryRequestAreaInfo instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entryRequestAreaInfo)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entryRequestAreaInfo;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(EntryRequestAreaInfo.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntryRequestAreaInfo.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(entryRequestAreaInfo, Long.valueOf(jCreateRow));
        String id = entryRequestAreaInfo.getId();
        if (id != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, id, false);
        }
        String name = entryRequestAreaInfo.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, name, false);
        }
        String shortName = entryRequestAreaInfo.getShortName();
        if (shortName != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, shortName, false);
        }
        String showSeatTypeValue = entryRequestAreaInfo.getShowSeatTypeValue();
        if (showSeatTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, showSeatTypeValue, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void jn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(EntryRequestAreaInfo.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntryRequestAreaInfo.class);
        while (it.hasNext()) {
            EntryRequestAreaInfo entryRequestAreaInfo = (EntryRequestAreaInfo) it.next();
            if (!map.containsKey(entryRequestAreaInfo)) {
                if ((entryRequestAreaInfo instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entryRequestAreaInfo)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) entryRequestAreaInfo;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(entryRequestAreaInfo, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(entryRequestAreaInfo, Long.valueOf(jCreateRow));
                String id = entryRequestAreaInfo.getId();
                if (id != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, id, false);
                }
                String name = entryRequestAreaInfo.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, name, false);
                }
                String shortName = entryRequestAreaInfo.getShortName();
                if (shortName != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, shortName, false);
                }
                String showSeatTypeValue = entryRequestAreaInfo.getShowSeatTypeValue();
                if (showSeatTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, showSeatTypeValue, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long kn(M m, EntryRequestAreaInfo entryRequestAreaInfo, Map<Z, Long> map) {
        if ((entryRequestAreaInfo instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entryRequestAreaInfo)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entryRequestAreaInfo;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(EntryRequestAreaInfo.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntryRequestAreaInfo.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(entryRequestAreaInfo, Long.valueOf(jCreateRow));
        String id = entryRequestAreaInfo.getId();
        if (id != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, id, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        String name = entryRequestAreaInfo.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, name, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        String shortName = entryRequestAreaInfo.getShortName();
        if (shortName != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, shortName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        }
        String showSeatTypeValue = entryRequestAreaInfo.getShowSeatTypeValue();
        if (showSeatTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, showSeatTypeValue, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void ln(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(EntryRequestAreaInfo.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntryRequestAreaInfo.class);
        while (it.hasNext()) {
            EntryRequestAreaInfo entryRequestAreaInfo = (EntryRequestAreaInfo) it.next();
            if (!map.containsKey(entryRequestAreaInfo)) {
                if ((entryRequestAreaInfo instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entryRequestAreaInfo)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) entryRequestAreaInfo;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(entryRequestAreaInfo, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(entryRequestAreaInfo, Long.valueOf(jCreateRow));
                String id = entryRequestAreaInfo.getId();
                if (id != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, id, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                String name = entryRequestAreaInfo.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, name, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                String shortName = entryRequestAreaInfo.getShortName();
                if (shortName != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, shortName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
                String showSeatTypeValue = entryRequestAreaInfo.getShowSeatTypeValue();
                if (showSeatTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, showSeatTypeValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_EntryRequestAreaInfoRealmProxy mn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(EntryRequestAreaInfo.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_EntryRequestAreaInfoRealmProxy jp_tokyodisneyresort_portalapp_domain_data_entryrequestareainforealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_EntryRequestAreaInfoRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_entryrequestareainforealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestAreaInfo, io.realm.N1
    public void K2(String str) {
        if (!this.f.g()) {
            this.f.e().i();
            if (str == null) {
                this.f.f().n(this.e.h);
                return;
            } else {
                this.f.f().a(this.e.h, str);
                return;
            }
        }
        if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            if (str == null) {
                qVarF.b().N(this.e.h, qVarF.T(), true);
            } else {
                qVarF.b().O(this.e.h, qVarF.T(), str, true);
            }
        }
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.f != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.e = (a) dVar.c();
        J<EntryRequestAreaInfo> j = new J<>(this);
        this.f = j;
        j.m(dVar.e());
        this.f.n(dVar.f());
        this.f.j(dVar.b());
        this.f.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestAreaInfo, io.realm.N1
    public void N(String str) {
        if (!this.f.g()) {
            this.f.e().i();
            if (str == null) {
                this.f.f().n(this.e.e);
                return;
            } else {
                this.f.f().a(this.e.e, str);
                return;
            }
        }
        if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            if (str == null) {
                qVarF.b().N(this.e.e, qVarF.T(), true);
            } else {
                qVarF.b().O(this.e.e, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestAreaInfo, io.realm.N1
    /* JADX INFO: renamed from: T2 */
    public String getShowSeatTypeValue() {
        this.f.e().i();
        return this.f.f().O(this.e.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestAreaInfo, io.realm.N1
    /* JADX INFO: renamed from: Vl */
    public String getShortName() {
        this.f.e().i();
        return this.f.f().O(this.e.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestAreaInfo, io.realm.N1
    /* JADX INFO: renamed from: a */
    public String getId() {
        this.f.e().i();
        return this.f.f().O(this.e.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestAreaInfo, io.realm.N1
    public void b(String str) {
        if (!this.f.g()) {
            this.f.e().i();
            if (str == null) {
                this.f.f().n(this.e.f);
                return;
            } else {
                this.f.f().a(this.e.f, str);
                return;
            }
        }
        if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            if (str == null) {
                qVarF.b().N(this.e.f, qVarF.T(), true);
            } else {
                qVarF.b().O(this.e.f, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestAreaInfo, io.realm.N1
    /* JADX INFO: renamed from: c */
    public String getName() {
        this.f.e().i();
        return this.f.f().O(this.e.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestAreaInfo, io.realm.N1
    public void sd(String str) {
        if (!this.f.g()) {
            this.f.e().i();
            if (str == null) {
                this.f.f().n(this.e.g);
                return;
            } else {
                this.f.f().a(this.e.g, str);
                return;
            }
        }
        if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            if (str == null) {
                qVarF.b().N(this.e.g, qVarF.T(), true);
            } else {
                qVarF.b().O(this.e.g, qVarF.T(), str, true);
            }
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.f;
    }
}

package io.realm;

import io.realm.exceptions.RealmException;
import io.realm.internal.OsObject;
import io.realm.internal.OsObjectSchemaInfo;
import io.realm.internal.OsSchemaInfo;
import io.realm.internal.Table;
import io.realm.internal.objectstore.OsObjectBuilder;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionType;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_AttractionTypeRealmProxy extends AttractionType implements io.realm.internal.o, InterfaceC1627x1 {
    private static final OsObjectSchemaInfo e = dn();
    private a c;
    private J<AttractionType> d;

    static final class a extends io.realm.internal.c {
        long e;
        long f;

        a(OsSchemaInfo osSchemaInfo) {
            super(2);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("AttractionType");
            this.e = a("id", "id", osObjectSchemaInfoB);
            this.f = a("name", "name", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_AttractionTypeRealmProxy() {
        this.d.k();
    }

    public static AttractionType Zm(M m, a aVar, AttractionType attractionType, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(attractionType);
        if (oVar != null) {
            return (AttractionType) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(AttractionType.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(attractionType.getId()));
        osObjectBuilder.n1(aVar.f, attractionType.getName());
        jp_tokyodisneyresort_portalapp_domain_data_AttractionTypeRealmProxy jp_tokyodisneyresort_portalapp_domain_data_attractiontyperealmproxyJn = jn(m, osObjectBuilder.o1());
        map.put(attractionType, jp_tokyodisneyresort_portalapp_domain_data_attractiontyperealmproxyJn);
        return jp_tokyodisneyresort_portalapp_domain_data_attractiontyperealmproxyJn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static AttractionType an(M m, a aVar, AttractionType attractionType, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        boolean z2;
        if ((attractionType instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(attractionType)) {
            io.realm.internal.o oVar = (io.realm.internal.o) attractionType;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return attractionType;
                }
            }
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        io.realm.internal.o oVar2 = map.get(attractionType);
        if (oVar2 != null) {
            return (AttractionType) oVar2;
        }
        jp_tokyodisneyresort_portalapp_domain_data_AttractionTypeRealmProxy jp_tokyodisneyresort_portalapp_domain_data_attractiontyperealmproxy = null;
        if (z) {
            Table tableN1 = m.n1(AttractionType.class);
            long jG = tableN1.g(aVar.e, attractionType.getId());
            if (jG == -1) {
                z2 = false;
            } else {
                try {
                    dVar.g(m, tableN1.v(jG), aVar, false, Collections.EMPTY_LIST);
                    jp_tokyodisneyresort_portalapp_domain_data_attractiontyperealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_AttractionTypeRealmProxy();
                    map.put(attractionType, jp_tokyodisneyresort_portalapp_domain_data_attractiontyperealmproxy);
                    dVar.a();
                    z2 = z;
                } catch (Throwable th) {
                    dVar.a();
                    throw th;
                }
            }
        } else {
            z2 = z;
        }
        return z2 ? kn(m, aVar, jp_tokyodisneyresort_portalapp_domain_data_attractiontyperealmproxy, attractionType, map, set) : Zm(m, aVar, attractionType, z, map, set);
    }

    public static a bn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static AttractionType cn(AttractionType attractionType, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        AttractionType attractionType2;
        if (i > i2 || attractionType == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(attractionType);
        if (aVar == null) {
            attractionType2 = new AttractionType();
            map.put(attractionType, new io.realm.internal.o.a<>(i, attractionType2));
        } else {
            if (i >= aVar.a) {
                return (AttractionType) aVar.b;
            }
            AttractionType attractionType3 = (AttractionType) aVar.b;
            aVar.a = i;
            attractionType2 = attractionType3;
        }
        attractionType2.d(attractionType.getId());
        attractionType2.b(attractionType.getName());
        return attractionType2;
    }

    private static OsObjectSchemaInfo dn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "AttractionType", false, 2, 0);
        bVar.b("", "id", RealmFieldType.INTEGER, true, false, true);
        bVar.b("", "name", RealmFieldType.STRING, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo en() {
        return e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long fn(M m, AttractionType attractionType, Map<Z, Long> map) {
        if ((attractionType instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(attractionType)) {
            io.realm.internal.o oVar = (io.realm.internal.o) attractionType;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(AttractionType.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(AttractionType.class);
        long j = aVar.e;
        Long lValueOf = Long.valueOf(attractionType.getId());
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, attractionType.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j, Long.valueOf(attractionType.getId()));
        } else {
            Table.Q(lValueOf);
        }
        map.put(attractionType, Long.valueOf(jNativeFindFirstInt));
        String name = attractionType.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
        }
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void gn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(AttractionType.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(AttractionType.class);
        long j = aVar.e;
        while (it.hasNext()) {
            AttractionType attractionType = (AttractionType) it.next();
            if (!map.containsKey(attractionType)) {
                if ((attractionType instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(attractionType)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) attractionType;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(attractionType, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                Long lValueOf = Long.valueOf(attractionType.getId());
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, attractionType.getId());
                long j2 = j;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j2, Long.valueOf(attractionType.getId()));
                } else {
                    Table.Q(lValueOf);
                }
                map.put(attractionType, Long.valueOf(jNativeFindFirstInt));
                String name = attractionType.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
                }
                j = j2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long hn(M m, AttractionType attractionType, Map<Z, Long> map) {
        if ((attractionType instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(attractionType)) {
            io.realm.internal.o oVar = (io.realm.internal.o) attractionType;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(AttractionType.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(AttractionType.class);
        long j = aVar.e;
        attractionType.getId();
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, attractionType.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j, Long.valueOf(attractionType.getId()));
        }
        map.put(attractionType, Long.valueOf(jNativeFindFirstInt));
        String name = attractionType.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
            return jNativeFindFirstInt;
        }
        Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void in(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(AttractionType.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(AttractionType.class);
        long j = aVar.e;
        while (it.hasNext()) {
            AttractionType attractionType = (AttractionType) it.next();
            if (!map.containsKey(attractionType)) {
                if ((attractionType instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(attractionType)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) attractionType;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(attractionType, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                attractionType.getId();
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, attractionType.getId());
                long j2 = j;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j2, Long.valueOf(attractionType.getId()));
                }
                map.put(attractionType, Long.valueOf(jNativeFindFirstInt));
                String name = attractionType.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
                }
                j = j2;
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_AttractionTypeRealmProxy jn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(AttractionType.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_AttractionTypeRealmProxy jp_tokyodisneyresort_portalapp_domain_data_attractiontyperealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_AttractionTypeRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_attractiontyperealmproxy;
    }

    static AttractionType kn(M m, a aVar, AttractionType attractionType, AttractionType attractionType2, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(AttractionType.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(attractionType2.getId()));
        osObjectBuilder.n1(aVar.f, attractionType2.getName());
        osObjectBuilder.p1();
        return attractionType;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.d != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.c = (a) dVar.c();
        J<AttractionType> j = new J<>(this);
        this.d = j;
        j.m(dVar.e());
        this.d.n(dVar.f());
        this.d.j(dVar.b());
        this.d.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionType, io.realm.InterfaceC1627x1
    /* JADX INFO: renamed from: a */
    public long getId() {
        this.d.e().i();
        return this.d.f().E(this.c.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionType, io.realm.InterfaceC1627x1
    public void b(String str) {
        if (!this.d.g()) {
            this.d.e().i();
            if (str == null) {
                this.d.f().n(this.c.f);
                return;
            } else {
                this.d.f().a(this.c.f, str);
                return;
            }
        }
        if (this.d.c()) {
            io.realm.internal.q qVarF = this.d.f();
            if (str == null) {
                qVarF.b().N(this.c.f, qVarF.T(), true);
            } else {
                qVarF.b().O(this.c.f, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionType, io.realm.InterfaceC1627x1
    /* JADX INFO: renamed from: c */
    public String getName() {
        this.d.e().i();
        return this.d.f().O(this.c.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AttractionType, io.realm.InterfaceC1627x1
    public void d(long j) {
        if (this.d.g()) {
            return;
        }
        this.d.e().i();
        throw new RealmException("Primary key field 'id' cannot be changed after object was created.");
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.d;
    }
}

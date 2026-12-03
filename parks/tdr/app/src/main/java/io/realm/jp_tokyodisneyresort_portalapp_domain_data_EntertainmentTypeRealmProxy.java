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
import jp.tokyodisneyresort.portalapp.domain.data.EntertainmentType;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_EntertainmentTypeRealmProxy extends EntertainmentType implements io.realm.internal.o, M1 {
    private static final OsObjectSchemaInfo f = fn();
    private a d;
    private J<EntertainmentType> e;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;

        a(OsSchemaInfo osSchemaInfo) {
            super(3);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("EntertainmentType");
            this.e = a("id", "id", osObjectSchemaInfoB);
            this.f = a("name", "name", osObjectSchemaInfoB);
            this.g = a("entertainmentTypeValueValue", "entertainmentTypeValueValue", osObjectSchemaInfoB);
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

    jp_tokyodisneyresort_portalapp_domain_data_EntertainmentTypeRealmProxy() {
        this.e.k();
    }

    public static EntertainmentType bn(M m, a aVar, EntertainmentType entertainmentType, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(entertainmentType);
        if (oVar != null) {
            return (EntertainmentType) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(EntertainmentType.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(entertainmentType.getId()));
        osObjectBuilder.n1(aVar.f, entertainmentType.getName());
        osObjectBuilder.n1(aVar.g, entertainmentType.getEntertainmentTypeValueValue());
        jp_tokyodisneyresort_portalapp_domain_data_EntertainmentTypeRealmProxy jp_tokyodisneyresort_portalapp_domain_data_entertainmenttyperealmproxyLn = ln(m, osObjectBuilder.o1());
        map.put(entertainmentType, jp_tokyodisneyresort_portalapp_domain_data_entertainmenttyperealmproxyLn);
        return jp_tokyodisneyresort_portalapp_domain_data_entertainmenttyperealmproxyLn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static EntertainmentType cn(M m, a aVar, EntertainmentType entertainmentType, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        boolean z2;
        if ((entertainmentType instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entertainmentType)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entertainmentType;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return entertainmentType;
                }
            }
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        io.realm.internal.o oVar2 = map.get(entertainmentType);
        if (oVar2 != null) {
            return (EntertainmentType) oVar2;
        }
        jp_tokyodisneyresort_portalapp_domain_data_EntertainmentTypeRealmProxy jp_tokyodisneyresort_portalapp_domain_data_entertainmenttyperealmproxy = null;
        if (z) {
            Table tableN1 = m.n1(EntertainmentType.class);
            long jG = tableN1.g(aVar.e, entertainmentType.getId());
            if (jG == -1) {
                z2 = false;
            } else {
                try {
                    dVar.g(m, tableN1.v(jG), aVar, false, Collections.EMPTY_LIST);
                    jp_tokyodisneyresort_portalapp_domain_data_entertainmenttyperealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_EntertainmentTypeRealmProxy();
                    map.put(entertainmentType, jp_tokyodisneyresort_portalapp_domain_data_entertainmenttyperealmproxy);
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
        return z2 ? mn(m, aVar, jp_tokyodisneyresort_portalapp_domain_data_entertainmenttyperealmproxy, entertainmentType, map, set) : bn(m, aVar, entertainmentType, z, map, set);
    }

    public static a dn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static EntertainmentType en(EntertainmentType entertainmentType, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        EntertainmentType entertainmentType2;
        if (i > i2 || entertainmentType == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(entertainmentType);
        if (aVar == null) {
            entertainmentType2 = new EntertainmentType();
            map.put(entertainmentType, new io.realm.internal.o.a<>(i, entertainmentType2));
        } else {
            if (i >= aVar.a) {
                return (EntertainmentType) aVar.b;
            }
            EntertainmentType entertainmentType3 = (EntertainmentType) aVar.b;
            aVar.a = i;
            entertainmentType2 = entertainmentType3;
        }
        entertainmentType2.d(entertainmentType.getId());
        entertainmentType2.b(entertainmentType.getName());
        entertainmentType2.fi(entertainmentType.getEntertainmentTypeValueValue());
        return entertainmentType2;
    }

    private static OsObjectSchemaInfo fn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "EntertainmentType", false, 3, 0);
        bVar.b("", "id", RealmFieldType.INTEGER, true, false, true);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "name", realmFieldType, false, false, false);
        bVar.b("", "entertainmentTypeValueValue", realmFieldType, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo gn() {
        return f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long hn(M m, EntertainmentType entertainmentType, Map<Z, Long> map) {
        if ((entertainmentType instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entertainmentType)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entertainmentType;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(EntertainmentType.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntertainmentType.class);
        long j = aVar.e;
        Long lValueOf = Long.valueOf(entertainmentType.getId());
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, entertainmentType.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j, Long.valueOf(entertainmentType.getId()));
        } else {
            Table.Q(lValueOf);
        }
        map.put(entertainmentType, Long.valueOf(jNativeFindFirstInt));
        String name = entertainmentType.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
        }
        String entertainmentTypeValueValue = entertainmentType.getEntertainmentTypeValueValue();
        if (entertainmentTypeValueValue != null) {
            Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, entertainmentTypeValueValue, false);
        }
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void in(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(EntertainmentType.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntertainmentType.class);
        long j = aVar.e;
        while (it.hasNext()) {
            EntertainmentType entertainmentType = (EntertainmentType) it.next();
            if (!map.containsKey(entertainmentType)) {
                if ((entertainmentType instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entertainmentType)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) entertainmentType;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(entertainmentType, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                Long lValueOf = Long.valueOf(entertainmentType.getId());
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, entertainmentType.getId());
                long j2 = j;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j2, Long.valueOf(entertainmentType.getId()));
                } else {
                    Table.Q(lValueOf);
                }
                map.put(entertainmentType, Long.valueOf(jNativeFindFirstInt));
                String name = entertainmentType.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
                }
                String entertainmentTypeValueValue = entertainmentType.getEntertainmentTypeValueValue();
                if (entertainmentTypeValueValue != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, entertainmentTypeValueValue, false);
                }
                j = j2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long jn(M m, EntertainmentType entertainmentType, Map<Z, Long> map) {
        if ((entertainmentType instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entertainmentType)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entertainmentType;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(EntertainmentType.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntertainmentType.class);
        long j = aVar.e;
        entertainmentType.getId();
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, entertainmentType.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j, Long.valueOf(entertainmentType.getId()));
        }
        map.put(entertainmentType, Long.valueOf(jNativeFindFirstInt));
        String name = entertainmentType.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
        }
        String entertainmentTypeValueValue = entertainmentType.getEntertainmentTypeValueValue();
        if (entertainmentTypeValueValue != null) {
            Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, entertainmentTypeValueValue, false);
            return jNativeFindFirstInt;
        }
        Table.nativeSetNull(nativePtr, aVar.g, jNativeFindFirstInt, false);
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void kn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(EntertainmentType.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntertainmentType.class);
        long j = aVar.e;
        while (it.hasNext()) {
            EntertainmentType entertainmentType = (EntertainmentType) it.next();
            if (!map.containsKey(entertainmentType)) {
                if ((entertainmentType instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entertainmentType)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) entertainmentType;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(entertainmentType, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                entertainmentType.getId();
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, entertainmentType.getId());
                long j2 = j;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j2, Long.valueOf(entertainmentType.getId()));
                }
                map.put(entertainmentType, Long.valueOf(jNativeFindFirstInt));
                String name = entertainmentType.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
                }
                String entertainmentTypeValueValue = entertainmentType.getEntertainmentTypeValueValue();
                if (entertainmentTypeValueValue != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, entertainmentTypeValueValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jNativeFindFirstInt, false);
                }
                j = j2;
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_EntertainmentTypeRealmProxy ln(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(EntertainmentType.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_EntertainmentTypeRealmProxy jp_tokyodisneyresort_portalapp_domain_data_entertainmenttyperealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_EntertainmentTypeRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_entertainmenttyperealmproxy;
    }

    static EntertainmentType mn(M m, a aVar, EntertainmentType entertainmentType, EntertainmentType entertainmentType2, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(EntertainmentType.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(entertainmentType2.getId()));
        osObjectBuilder.n1(aVar.f, entertainmentType2.getName());
        osObjectBuilder.n1(aVar.g, entertainmentType2.getEntertainmentTypeValueValue());
        osObjectBuilder.p1();
        return entertainmentType;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.e != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.d = (a) dVar.c();
        J<EntertainmentType> j = new J<>(this);
        this.e = j;
        j.m(dVar.e());
        this.e.n(dVar.f());
        this.e.j(dVar.b());
        this.e.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentType, io.realm.M1
    /* JADX INFO: renamed from: a */
    public long getId() {
        this.e.e().i();
        return this.e.f().E(this.d.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentType, io.realm.M1
    public void b(String str) {
        if (!this.e.g()) {
            this.e.e().i();
            if (str == null) {
                this.e.f().n(this.d.f);
                return;
            } else {
                this.e.f().a(this.d.f, str);
                return;
            }
        }
        if (this.e.c()) {
            io.realm.internal.q qVarF = this.e.f();
            if (str == null) {
                qVarF.b().N(this.d.f, qVarF.T(), true);
            } else {
                qVarF.b().O(this.d.f, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentType, io.realm.M1
    /* JADX INFO: renamed from: c */
    public String getName() {
        this.e.e().i();
        return this.e.f().O(this.d.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentType, io.realm.M1
    public void d(long j) {
        if (this.e.g()) {
            return;
        }
        this.e.e().i();
        throw new RealmException("Primary key field 'id' cannot be changed after object was created.");
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentType, io.realm.M1
    public void fi(String str) {
        if (!this.e.g()) {
            this.e.e().i();
            if (str == null) {
                this.e.f().n(this.d.g);
                return;
            } else {
                this.e.f().a(this.d.g, str);
                return;
            }
        }
        if (this.e.c()) {
            io.realm.internal.q qVarF = this.e.f();
            if (str == null) {
                qVarF.b().N(this.d.g, qVarF.T(), true);
            } else {
                qVarF.b().O(this.d.g, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntertainmentType, io.realm.M1
    /* JADX INFO: renamed from: r9 */
    public String getEntertainmentTypeValueValue() {
        this.e.e().i();
        return this.e.f().O(this.d.g);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.e;
    }
}

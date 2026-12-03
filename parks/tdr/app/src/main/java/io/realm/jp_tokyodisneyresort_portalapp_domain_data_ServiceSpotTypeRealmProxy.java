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
import jp.tokyodisneyresort.portalapp.domain.data.ServiceSpotType;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotTypeRealmProxy extends ServiceSpotType implements io.realm.internal.o, O3 {
    private static final OsObjectSchemaInfo g = fn();
    private a e;
    private J<ServiceSpotType> f;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;

        a(OsSchemaInfo osSchemaInfo) {
            super(4);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("ServiceSpotType");
            this.e = a("id", "id", osObjectSchemaInfoB);
            this.f = a("name", "name", osObjectSchemaInfoB);
            this.g = a("serviceSpotTypeValueValue", "serviceSpotTypeValueValue", osObjectSchemaInfoB);
            this.h = a("weight", "weight", osObjectSchemaInfoB);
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

    jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotTypeRealmProxy() {
        this.f.k();
    }

    public static ServiceSpotType bn(M m, a aVar, ServiceSpotType serviceSpotType, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(serviceSpotType);
        if (oVar != null) {
            return (ServiceSpotType) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(ServiceSpotType.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(serviceSpotType.getId()));
        osObjectBuilder.n1(aVar.f, serviceSpotType.getName());
        osObjectBuilder.n1(aVar.g, serviceSpotType.getServiceSpotTypeValueValue());
        osObjectBuilder.i1(aVar.h, Long.valueOf(serviceSpotType.getWeight()));
        jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotTypeRealmProxy jp_tokyodisneyresort_portalapp_domain_data_servicespottyperealmproxyLn = ln(m, osObjectBuilder.o1());
        map.put(serviceSpotType, jp_tokyodisneyresort_portalapp_domain_data_servicespottyperealmproxyLn);
        return jp_tokyodisneyresort_portalapp_domain_data_servicespottyperealmproxyLn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ServiceSpotType cn(M m, a aVar, ServiceSpotType serviceSpotType, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        boolean z2;
        if ((serviceSpotType instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(serviceSpotType)) {
            io.realm.internal.o oVar = (io.realm.internal.o) serviceSpotType;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return serviceSpotType;
                }
            }
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        io.realm.internal.o oVar2 = map.get(serviceSpotType);
        if (oVar2 != null) {
            return (ServiceSpotType) oVar2;
        }
        jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotTypeRealmProxy jp_tokyodisneyresort_portalapp_domain_data_servicespottyperealmproxy = null;
        if (z) {
            Table tableN1 = m.n1(ServiceSpotType.class);
            long jG = tableN1.g(aVar.e, serviceSpotType.getId());
            if (jG == -1) {
                z2 = false;
            } else {
                try {
                    dVar.g(m, tableN1.v(jG), aVar, false, Collections.EMPTY_LIST);
                    jp_tokyodisneyresort_portalapp_domain_data_servicespottyperealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotTypeRealmProxy();
                    map.put(serviceSpotType, jp_tokyodisneyresort_portalapp_domain_data_servicespottyperealmproxy);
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
        return z2 ? mn(m, aVar, jp_tokyodisneyresort_portalapp_domain_data_servicespottyperealmproxy, serviceSpotType, map, set) : bn(m, aVar, serviceSpotType, z, map, set);
    }

    public static a dn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ServiceSpotType en(ServiceSpotType serviceSpotType, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        ServiceSpotType serviceSpotType2;
        if (i > i2 || serviceSpotType == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(serviceSpotType);
        if (aVar == null) {
            serviceSpotType2 = new ServiceSpotType();
            map.put(serviceSpotType, new io.realm.internal.o.a<>(i, serviceSpotType2));
        } else {
            if (i >= aVar.a) {
                return (ServiceSpotType) aVar.b;
            }
            ServiceSpotType serviceSpotType3 = (ServiceSpotType) aVar.b;
            aVar.a = i;
            serviceSpotType2 = serviceSpotType3;
        }
        serviceSpotType2.d(serviceSpotType.getId());
        serviceSpotType2.b(serviceSpotType.getName());
        serviceSpotType2.Ua(serviceSpotType.getServiceSpotTypeValueValue());
        serviceSpotType2.h(serviceSpotType.getWeight());
        return serviceSpotType2;
    }

    private static OsObjectSchemaInfo fn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "ServiceSpotType", false, 4, 0);
        RealmFieldType realmFieldType = RealmFieldType.INTEGER;
        bVar.b("", "id", realmFieldType, true, false, true);
        RealmFieldType realmFieldType2 = RealmFieldType.STRING;
        bVar.b("", "name", realmFieldType2, false, false, false);
        bVar.b("", "serviceSpotTypeValueValue", realmFieldType2, false, false, false);
        bVar.b("", "weight", realmFieldType, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo gn() {
        return g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long hn(M m, ServiceSpotType serviceSpotType, Map<Z, Long> map) {
        if ((serviceSpotType instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(serviceSpotType)) {
            io.realm.internal.o oVar = (io.realm.internal.o) serviceSpotType;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(ServiceSpotType.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ServiceSpotType.class);
        long j = aVar.e;
        Long lValueOf = Long.valueOf(serviceSpotType.getId());
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, serviceSpotType.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j, Long.valueOf(serviceSpotType.getId()));
        } else {
            Table.Q(lValueOf);
        }
        map.put(serviceSpotType, Long.valueOf(jNativeFindFirstInt));
        String name = serviceSpotType.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
        }
        String serviceSpotTypeValueValue = serviceSpotType.getServiceSpotTypeValueValue();
        if (serviceSpotTypeValueValue != null) {
            Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, serviceSpotTypeValueValue, false);
        }
        Table.nativeSetLong(nativePtr, aVar.h, jNativeFindFirstInt, serviceSpotType.getWeight(), false);
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void in(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(ServiceSpotType.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ServiceSpotType.class);
        long j = aVar.e;
        while (it.hasNext()) {
            ServiceSpotType serviceSpotType = (ServiceSpotType) it.next();
            if (!map.containsKey(serviceSpotType)) {
                if ((serviceSpotType instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(serviceSpotType)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) serviceSpotType;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(serviceSpotType, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                Long lValueOf = Long.valueOf(serviceSpotType.getId());
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, serviceSpotType.getId());
                long j2 = j;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j2, Long.valueOf(serviceSpotType.getId()));
                } else {
                    Table.Q(lValueOf);
                }
                map.put(serviceSpotType, Long.valueOf(jNativeFindFirstInt));
                String name = serviceSpotType.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
                }
                String serviceSpotTypeValueValue = serviceSpotType.getServiceSpotTypeValueValue();
                if (serviceSpotTypeValueValue != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, serviceSpotTypeValueValue, false);
                }
                Table.nativeSetLong(nativePtr, aVar.h, jNativeFindFirstInt, serviceSpotType.getWeight(), false);
                j = j2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long jn(M m, ServiceSpotType serviceSpotType, Map<Z, Long> map) {
        if ((serviceSpotType instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(serviceSpotType)) {
            io.realm.internal.o oVar = (io.realm.internal.o) serviceSpotType;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(ServiceSpotType.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ServiceSpotType.class);
        long j = aVar.e;
        serviceSpotType.getId();
        long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, serviceSpotType.getId());
        if (jNativeFindFirstInt == -1) {
            jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j, Long.valueOf(serviceSpotType.getId()));
        }
        map.put(serviceSpotType, Long.valueOf(jNativeFindFirstInt));
        String name = serviceSpotType.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
        }
        String serviceSpotTypeValueValue = serviceSpotType.getServiceSpotTypeValueValue();
        if (serviceSpotTypeValueValue != null) {
            Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, serviceSpotTypeValueValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jNativeFindFirstInt, false);
        }
        Table.nativeSetLong(nativePtr, aVar.h, jNativeFindFirstInt, serviceSpotType.getWeight(), false);
        return jNativeFindFirstInt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void kn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(ServiceSpotType.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ServiceSpotType.class);
        long j = aVar.e;
        while (it.hasNext()) {
            ServiceSpotType serviceSpotType = (ServiceSpotType) it.next();
            if (!map.containsKey(serviceSpotType)) {
                if ((serviceSpotType instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(serviceSpotType)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) serviceSpotType;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(serviceSpotType, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                serviceSpotType.getId();
                long jNativeFindFirstInt = Table.nativeFindFirstInt(nativePtr, j, serviceSpotType.getId());
                long j2 = j;
                if (jNativeFindFirstInt == -1) {
                    jNativeFindFirstInt = OsObject.createRowWithPrimaryKey(tableN1, j2, Long.valueOf(serviceSpotType.getId()));
                }
                map.put(serviceSpotType, Long.valueOf(jNativeFindFirstInt));
                String name = serviceSpotType.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jNativeFindFirstInt, name, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jNativeFindFirstInt, false);
                }
                String serviceSpotTypeValueValue = serviceSpotType.getServiceSpotTypeValueValue();
                if (serviceSpotTypeValueValue != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jNativeFindFirstInt, serviceSpotTypeValueValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jNativeFindFirstInt, false);
                }
                Table.nativeSetLong(nativePtr, aVar.h, jNativeFindFirstInt, serviceSpotType.getWeight(), false);
                j = j2;
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotTypeRealmProxy ln(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(ServiceSpotType.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotTypeRealmProxy jp_tokyodisneyresort_portalapp_domain_data_servicespottyperealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_ServiceSpotTypeRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_servicespottyperealmproxy;
    }

    static ServiceSpotType mn(M m, a aVar, ServiceSpotType serviceSpotType, ServiceSpotType serviceSpotType2, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(ServiceSpotType.class), set);
        osObjectBuilder.i1(aVar.e, Long.valueOf(serviceSpotType2.getId()));
        osObjectBuilder.n1(aVar.f, serviceSpotType2.getName());
        osObjectBuilder.n1(aVar.g, serviceSpotType2.getServiceSpotTypeValueValue());
        osObjectBuilder.i1(aVar.h, Long.valueOf(serviceSpotType2.getWeight()));
        osObjectBuilder.p1();
        return serviceSpotType;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.f != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.e = (a) dVar.c();
        J<ServiceSpotType> j = new J<>(this);
        this.f = j;
        j.m(dVar.e());
        this.f.n(dVar.f());
        this.f.j(dVar.b());
        this.f.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpotType, io.realm.O3
    public void Ua(String str) {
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpotType, io.realm.O3
    /* JADX INFO: renamed from: Xb */
    public String getServiceSpotTypeValueValue() {
        this.f.e().i();
        return this.f.f().O(this.e.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpotType, io.realm.O3
    /* JADX INFO: renamed from: a */
    public long getId() {
        this.f.e().i();
        return this.f.f().E(this.e.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpotType, io.realm.O3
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpotType, io.realm.O3
    /* JADX INFO: renamed from: c */
    public String getName() {
        this.f.e().i();
        return this.f.f().O(this.e.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpotType, io.realm.O3
    public void d(long j) {
        if (this.f.g()) {
            return;
        }
        this.f.e().i();
        throw new RealmException("Primary key field 'id' cannot be changed after object was created.");
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpotType, io.realm.O3
    /* JADX INFO: renamed from: e */
    public long getWeight() {
        this.f.e().i();
        return this.f.f().E(this.e.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.ServiceSpotType, io.realm.O3
    public void h(long j) {
        if (!this.f.g()) {
            this.f.e().i();
            this.f.f().j(this.e.h, j);
        } else if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            qVarF.b().M(this.e.h, qVarF.T(), j, true);
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.f;
    }
}

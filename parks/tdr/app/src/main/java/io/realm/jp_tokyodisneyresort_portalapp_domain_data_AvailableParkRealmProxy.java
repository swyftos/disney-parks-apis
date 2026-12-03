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
import jp.tokyodisneyresort.portalapp.domain.data.AvailablePark;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_AvailableParkRealmProxy extends AvailablePark implements io.realm.internal.o, InterfaceC1637z1 {
    private static final OsObjectSchemaInfo e = gn();
    private a c;
    private J<AvailablePark> d;

    static final class a extends io.realm.internal.c {
        long e;
        long f;

        a(OsSchemaInfo osSchemaInfo) {
            super(2);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("AvailablePark");
            this.e = a("day", "day", osObjectSchemaInfoB);
            this.f = a("availableParkTypeValue", "availableParkTypeValue", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_AvailableParkRealmProxy() {
        this.d.k();
    }

    public static AvailablePark cn(M m, a aVar, AvailablePark availablePark, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(availablePark);
        if (oVar != null) {
            return (AvailablePark) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(AvailablePark.class), set);
        osObjectBuilder.h1(aVar.e, Integer.valueOf(availablePark.getDay()));
        osObjectBuilder.n1(aVar.f, availablePark.getAvailableParkTypeValue());
        jp_tokyodisneyresort_portalapp_domain_data_AvailableParkRealmProxy jp_tokyodisneyresort_portalapp_domain_data_availableparkrealmproxyMn = mn(m, osObjectBuilder.o1());
        map.put(availablePark, jp_tokyodisneyresort_portalapp_domain_data_availableparkrealmproxyMn);
        return jp_tokyodisneyresort_portalapp_domain_data_availableparkrealmproxyMn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static AvailablePark dn(M m, a aVar, AvailablePark availablePark, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((availablePark instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(availablePark)) {
            io.realm.internal.o oVar = (io.realm.internal.o) availablePark;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return availablePark;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(availablePark);
        return z2 != null ? (AvailablePark) z2 : cn(m, aVar, availablePark, z, map, set);
    }

    public static a en(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static AvailablePark fn(AvailablePark availablePark, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        AvailablePark availablePark2;
        if (i > i2 || availablePark == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(availablePark);
        if (aVar == null) {
            availablePark2 = new AvailablePark();
            map.put(availablePark, new io.realm.internal.o.a<>(i, availablePark2));
        } else {
            if (i >= aVar.a) {
                return (AvailablePark) aVar.b;
            }
            AvailablePark availablePark3 = (AvailablePark) aVar.b;
            aVar.a = i;
            availablePark2 = availablePark3;
        }
        availablePark2.Bh(availablePark.getDay());
        availablePark2.Me(availablePark.getAvailableParkTypeValue());
        return availablePark2;
    }

    private static OsObjectSchemaInfo gn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "AvailablePark", false, 2, 0);
        bVar.b("", "day", RealmFieldType.INTEGER, false, false, true);
        bVar.b("", "availableParkTypeValue", RealmFieldType.STRING, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo hn() {
        return e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long in(M m, AvailablePark availablePark, Map<Z, Long> map) {
        if ((availablePark instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(availablePark)) {
            io.realm.internal.o oVar = (io.realm.internal.o) availablePark;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(AvailablePark.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(AvailablePark.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(availablePark, Long.valueOf(jCreateRow));
        Table.nativeSetLong(nativePtr, aVar.e, jCreateRow, availablePark.getDay(), false);
        String availableParkTypeValue = availablePark.getAvailableParkTypeValue();
        if (availableParkTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, availableParkTypeValue, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void jn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(AvailablePark.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(AvailablePark.class);
        while (it.hasNext()) {
            AvailablePark availablePark = (AvailablePark) it.next();
            if (!map.containsKey(availablePark)) {
                if ((availablePark instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(availablePark)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) availablePark;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(availablePark, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(availablePark, Long.valueOf(jCreateRow));
                Table.nativeSetLong(nativePtr, aVar.e, jCreateRow, availablePark.getDay(), false);
                String availableParkTypeValue = availablePark.getAvailableParkTypeValue();
                if (availableParkTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, availableParkTypeValue, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long kn(M m, AvailablePark availablePark, Map<Z, Long> map) {
        if ((availablePark instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(availablePark)) {
            io.realm.internal.o oVar = (io.realm.internal.o) availablePark;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(AvailablePark.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(AvailablePark.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(availablePark, Long.valueOf(jCreateRow));
        Table.nativeSetLong(nativePtr, aVar.e, jCreateRow, availablePark.getDay(), false);
        String availableParkTypeValue = availablePark.getAvailableParkTypeValue();
        if (availableParkTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, availableParkTypeValue, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void ln(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(AvailablePark.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(AvailablePark.class);
        while (it.hasNext()) {
            AvailablePark availablePark = (AvailablePark) it.next();
            if (!map.containsKey(availablePark)) {
                if ((availablePark instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(availablePark)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) availablePark;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(availablePark, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(availablePark, Long.valueOf(jCreateRow));
                Table.nativeSetLong(nativePtr, aVar.e, jCreateRow, availablePark.getDay(), false);
                String availableParkTypeValue = availablePark.getAvailableParkTypeValue();
                if (availableParkTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, availableParkTypeValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_AvailableParkRealmProxy mn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(AvailablePark.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_AvailableParkRealmProxy jp_tokyodisneyresort_portalapp_domain_data_availableparkrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_AvailableParkRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_availableparkrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AvailablePark, io.realm.InterfaceC1637z1
    public void Bh(int i) {
        if (!this.d.g()) {
            this.d.e().i();
            this.d.f().j(this.c.e, i);
        } else if (this.d.c()) {
            io.realm.internal.q qVarF = this.d.f();
            qVarF.b().M(this.c.e, qVarF.T(), i, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AvailablePark, io.realm.InterfaceC1637z1
    /* JADX INFO: renamed from: Eh */
    public String getAvailableParkTypeValue() {
        this.d.e().i();
        return this.d.f().O(this.c.f);
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.d != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.c = (a) dVar.c();
        J<AvailablePark> j = new J<>(this);
        this.d = j;
        j.m(dVar.e());
        this.d.n(dVar.f());
        this.d.j(dVar.b());
        this.d.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AvailablePark, io.realm.InterfaceC1637z1
    public void Me(String str) {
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.AvailablePark, io.realm.InterfaceC1637z1
    /* JADX INFO: renamed from: Yk */
    public int getDay() {
        this.d.e().i();
        return (int) this.d.f().E(this.c.e);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.d;
    }
}

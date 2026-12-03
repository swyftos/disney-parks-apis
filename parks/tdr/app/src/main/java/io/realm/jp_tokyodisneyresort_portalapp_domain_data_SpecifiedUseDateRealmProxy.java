package io.realm;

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
import jp.tokyodisneyresort.portalapp.domain.data.SpecifiedUseDate;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_SpecifiedUseDateRealmProxy extends SpecifiedUseDate implements io.realm.internal.o, Z3 {
    private static final OsObjectSchemaInfo e = fn();
    private a c;
    private J<SpecifiedUseDate> d;

    static final class a extends io.realm.internal.c {
        long e;
        long f;

        a(OsSchemaInfo osSchemaInfo) {
            super(2);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("SpecifiedUseDate");
            this.e = a("parkTypeValue", "parkTypeValue", osObjectSchemaInfoB);
            this.f = a("useDate", "useDate", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_SpecifiedUseDateRealmProxy() {
        this.d.k();
    }

    public static SpecifiedUseDate bn(M m, a aVar, SpecifiedUseDate specifiedUseDate, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(specifiedUseDate);
        if (oVar != null) {
            return (SpecifiedUseDate) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(SpecifiedUseDate.class), set);
        osObjectBuilder.n1(aVar.e, specifiedUseDate.getParkTypeValue());
        osObjectBuilder.d1(aVar.f, specifiedUseDate.getUseDate());
        jp_tokyodisneyresort_portalapp_domain_data_SpecifiedUseDateRealmProxy jp_tokyodisneyresort_portalapp_domain_data_specifiedusedaterealmproxyLn = ln(m, osObjectBuilder.o1());
        map.put(specifiedUseDate, jp_tokyodisneyresort_portalapp_domain_data_specifiedusedaterealmproxyLn);
        return jp_tokyodisneyresort_portalapp_domain_data_specifiedusedaterealmproxyLn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static SpecifiedUseDate cn(M m, a aVar, SpecifiedUseDate specifiedUseDate, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((specifiedUseDate instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(specifiedUseDate)) {
            io.realm.internal.o oVar = (io.realm.internal.o) specifiedUseDate;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return specifiedUseDate;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(specifiedUseDate);
        return z2 != null ? (SpecifiedUseDate) z2 : bn(m, aVar, specifiedUseDate, z, map, set);
    }

    public static a dn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static SpecifiedUseDate en(SpecifiedUseDate specifiedUseDate, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        SpecifiedUseDate specifiedUseDate2;
        if (i > i2 || specifiedUseDate == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(specifiedUseDate);
        if (aVar == null) {
            specifiedUseDate2 = new SpecifiedUseDate();
            map.put(specifiedUseDate, new io.realm.internal.o.a<>(i, specifiedUseDate2));
        } else {
            if (i >= aVar.a) {
                return (SpecifiedUseDate) aVar.b;
            }
            SpecifiedUseDate specifiedUseDate3 = (SpecifiedUseDate) aVar.b;
            aVar.a = i;
            specifiedUseDate2 = specifiedUseDate3;
        }
        specifiedUseDate2.l(specifiedUseDate.getParkTypeValue());
        specifiedUseDate2.a0(specifiedUseDate.getUseDate());
        return specifiedUseDate2;
    }

    private static OsObjectSchemaInfo fn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "SpecifiedUseDate", false, 2, 0);
        bVar.b("", "parkTypeValue", RealmFieldType.STRING, false, false, true);
        bVar.b("", "useDate", RealmFieldType.DATE, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo gn() {
        return e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long hn(M m, SpecifiedUseDate specifiedUseDate, Map<Z, Long> map) {
        if ((specifiedUseDate instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(specifiedUseDate)) {
            io.realm.internal.o oVar = (io.realm.internal.o) specifiedUseDate;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(SpecifiedUseDate.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(SpecifiedUseDate.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(specifiedUseDate, Long.valueOf(jCreateRow));
        String parkTypeValue = specifiedUseDate.getParkTypeValue();
        if (parkTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, parkTypeValue, false);
        }
        Date useDate = specifiedUseDate.getUseDate();
        if (useDate != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f, jCreateRow, useDate.getTime(), false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void in(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(SpecifiedUseDate.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(SpecifiedUseDate.class);
        while (it.hasNext()) {
            SpecifiedUseDate specifiedUseDate = (SpecifiedUseDate) it.next();
            if (!map.containsKey(specifiedUseDate)) {
                if ((specifiedUseDate instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(specifiedUseDate)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) specifiedUseDate;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(specifiedUseDate, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(specifiedUseDate, Long.valueOf(jCreateRow));
                String parkTypeValue = specifiedUseDate.getParkTypeValue();
                if (parkTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, parkTypeValue, false);
                }
                Date useDate = specifiedUseDate.getUseDate();
                if (useDate != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f, jCreateRow, useDate.getTime(), false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long jn(M m, SpecifiedUseDate specifiedUseDate, Map<Z, Long> map) {
        if ((specifiedUseDate instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(specifiedUseDate)) {
            io.realm.internal.o oVar = (io.realm.internal.o) specifiedUseDate;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(SpecifiedUseDate.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(SpecifiedUseDate.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(specifiedUseDate, Long.valueOf(jCreateRow));
        String parkTypeValue = specifiedUseDate.getParkTypeValue();
        if (parkTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, parkTypeValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        Date useDate = specifiedUseDate.getUseDate();
        if (useDate != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f, jCreateRow, useDate.getTime(), false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void kn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(SpecifiedUseDate.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(SpecifiedUseDate.class);
        while (it.hasNext()) {
            SpecifiedUseDate specifiedUseDate = (SpecifiedUseDate) it.next();
            if (!map.containsKey(specifiedUseDate)) {
                if ((specifiedUseDate instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(specifiedUseDate)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) specifiedUseDate;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(specifiedUseDate, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(specifiedUseDate, Long.valueOf(jCreateRow));
                String parkTypeValue = specifiedUseDate.getParkTypeValue();
                if (parkTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, parkTypeValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                Date useDate = specifiedUseDate.getUseDate();
                if (useDate != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f, jCreateRow, useDate.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_SpecifiedUseDateRealmProxy ln(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(SpecifiedUseDate.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_SpecifiedUseDateRealmProxy jp_tokyodisneyresort_portalapp_domain_data_specifiedusedaterealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_SpecifiedUseDateRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_specifiedusedaterealmproxy;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.d != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.c = (a) dVar.c();
        J<SpecifiedUseDate> j = new J<>(this);
        this.d = j;
        j.m(dVar.e());
        this.d.n(dVar.f());
        this.d.j(dVar.b());
        this.d.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SpecifiedUseDate, io.realm.Z3
    public void a0(Date date) {
        if (!this.d.g()) {
            this.d.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'useDate' to null.");
            }
            this.d.f().t(this.c.f, date);
            return;
        }
        if (this.d.c()) {
            io.realm.internal.q qVarF = this.d.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'useDate' to null.");
            }
            qVarF.b().J(this.c.f, qVarF.T(), date, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SpecifiedUseDate, io.realm.Z3
    /* JADX INFO: renamed from: i0 */
    public Date getUseDate() {
        this.d.e().i();
        return this.d.f().H(this.c.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SpecifiedUseDate, io.realm.Z3
    /* JADX INFO: renamed from: k */
    public String getParkTypeValue() {
        this.d.e().i();
        return this.d.f().O(this.c.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SpecifiedUseDate, io.realm.Z3
    public void l(String str) {
        if (!this.d.g()) {
            this.d.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'parkTypeValue' to null.");
            }
            this.d.f().a(this.c.e, str);
            return;
        }
        if (this.d.c()) {
            io.realm.internal.q qVarF = this.d.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'parkTypeValue' to null.");
            }
            qVarF.b().O(this.c.e, qVarF.T(), str, true);
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.d;
    }
}

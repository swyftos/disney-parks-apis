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
import jp.tokyodisneyresort.portalapp.domain.data.UpdateTicketGroupUseDate;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_UpdateTicketGroupUseDateRealmProxy extends UpdateTicketGroupUseDate implements io.realm.internal.o, w4 {
    private static final OsObjectSchemaInfo f = fn();
    private a c;
    private J<UpdateTicketGroupUseDate> d;
    private W<RealmString> e;

    static final class a extends io.realm.internal.c {
        long e;
        long f;

        a(OsSchemaInfo osSchemaInfo) {
            super(2);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("UpdateTicketGroupUseDate");
            this.e = a("encryptTicketNo", "encryptTicketNo", osObjectSchemaInfoB);
            this.f = a("targetDateList", "targetDateList", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_UpdateTicketGroupUseDateRealmProxy() {
        this.d.k();
    }

    public static UpdateTicketGroupUseDate bn(M m, a aVar, UpdateTicketGroupUseDate updateTicketGroupUseDate, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        boolean z2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        Z z3 = (io.realm.internal.o) map.get(updateTicketGroupUseDate);
        if (z3 != null) {
            return (UpdateTicketGroupUseDate) z3;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(UpdateTicketGroupUseDate.class), set);
        osObjectBuilder.n1(aVar.e, updateTicketGroupUseDate.getEncryptTicketNo());
        jp_tokyodisneyresort_portalapp_domain_data_UpdateTicketGroupUseDateRealmProxy jp_tokyodisneyresort_portalapp_domain_data_updateticketgroupusedaterealmproxyLn = ln(m, osObjectBuilder.o1());
        map.put(updateTicketGroupUseDate, jp_tokyodisneyresort_portalapp_domain_data_updateticketgroupusedaterealmproxyLn);
        W<RealmString> targetDateList = updateTicketGroupUseDate.getTargetDateList();
        if (targetDateList != null) {
            W<RealmString> targetDateList2 = jp_tokyodisneyresort_portalapp_domain_data_updateticketgroupusedaterealmproxyLn.getTargetDateList();
            targetDateList2.clear();
            int i = 0;
            while (i < targetDateList.size()) {
                RealmString realmString = targetDateList.get(i);
                RealmString realmString2 = (RealmString) map.get(realmString);
                if (realmString2 != null) {
                    targetDateList2.add(realmString2);
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                } else {
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                    targetDateList2.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.a) m.Y().h(RealmString.class), realmString, z2, map2, set2));
                }
                i++;
                m = m2;
                z = z2;
                map = map2;
                set = set2;
            }
        }
        return jp_tokyodisneyresort_portalapp_domain_data_updateticketgroupusedaterealmproxyLn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static UpdateTicketGroupUseDate cn(M m, a aVar, UpdateTicketGroupUseDate updateTicketGroupUseDate, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((updateTicketGroupUseDate instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(updateTicketGroupUseDate)) {
            io.realm.internal.o oVar = (io.realm.internal.o) updateTicketGroupUseDate;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return updateTicketGroupUseDate;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(updateTicketGroupUseDate);
        return z2 != null ? (UpdateTicketGroupUseDate) z2 : bn(m, aVar, updateTicketGroupUseDate, z, map, set);
    }

    public static a dn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static UpdateTicketGroupUseDate en(UpdateTicketGroupUseDate updateTicketGroupUseDate, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        UpdateTicketGroupUseDate updateTicketGroupUseDate2;
        if (i > i2 || updateTicketGroupUseDate == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(updateTicketGroupUseDate);
        if (aVar == null) {
            updateTicketGroupUseDate2 = new UpdateTicketGroupUseDate();
            map.put(updateTicketGroupUseDate, new io.realm.internal.o.a<>(i, updateTicketGroupUseDate2));
        } else {
            if (i >= aVar.a) {
                return (UpdateTicketGroupUseDate) aVar.b;
            }
            UpdateTicketGroupUseDate updateTicketGroupUseDate3 = (UpdateTicketGroupUseDate) aVar.b;
            aVar.a = i;
            updateTicketGroupUseDate2 = updateTicketGroupUseDate3;
        }
        updateTicketGroupUseDate2.c1(updateTicketGroupUseDate.getEncryptTicketNo());
        if (i == i2) {
            updateTicketGroupUseDate2.T9(null);
            return updateTicketGroupUseDate2;
        }
        W<RealmString> targetDateList = updateTicketGroupUseDate.getTargetDateList();
        W<RealmString> w = new W<>();
        updateTicketGroupUseDate2.T9(w);
        int i3 = i + 1;
        int size = targetDateList.size();
        for (int i4 = 0; i4 < size; i4++) {
            w.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.dn(targetDateList.get(i4), i3, i2, map));
        }
        return updateTicketGroupUseDate2;
    }

    private static OsObjectSchemaInfo fn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "UpdateTicketGroupUseDate", false, 2, 0);
        bVar.b("", "encryptTicketNo", RealmFieldType.STRING, false, false, true);
        bVar.a("", "targetDateList", RealmFieldType.LIST, "RealmString");
        return bVar.d();
    }

    public static OsObjectSchemaInfo gn() {
        return f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long hn(M m, UpdateTicketGroupUseDate updateTicketGroupUseDate, Map<Z, Long> map) {
        if ((updateTicketGroupUseDate instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(updateTicketGroupUseDate)) {
            io.realm.internal.o oVar = (io.realm.internal.o) updateTicketGroupUseDate;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(UpdateTicketGroupUseDate.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(UpdateTicketGroupUseDate.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(updateTicketGroupUseDate, Long.valueOf(jCreateRow));
        String encryptTicketNo = updateTicketGroupUseDate.getEncryptTicketNo();
        if (encryptTicketNo != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, encryptTicketNo, false);
        }
        W<RealmString> targetDateList = updateTicketGroupUseDate.getTargetDateList();
        if (targetDateList != null) {
            OsList osList = new OsList(tableN1.v(jCreateRow), aVar.f);
            for (RealmString realmString : targetDateList) {
                Long lValueOf = map.get(realmString);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.gn(m, realmString, map));
                }
                osList.k(lValueOf.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void in(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(UpdateTicketGroupUseDate.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(UpdateTicketGroupUseDate.class);
        while (it.hasNext()) {
            UpdateTicketGroupUseDate updateTicketGroupUseDate = (UpdateTicketGroupUseDate) it.next();
            if (!map.containsKey(updateTicketGroupUseDate)) {
                if ((updateTicketGroupUseDate instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(updateTicketGroupUseDate)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) updateTicketGroupUseDate;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(updateTicketGroupUseDate, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(updateTicketGroupUseDate, Long.valueOf(jCreateRow));
                String encryptTicketNo = updateTicketGroupUseDate.getEncryptTicketNo();
                if (encryptTicketNo != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, encryptTicketNo, false);
                }
                W<RealmString> targetDateList = updateTicketGroupUseDate.getTargetDateList();
                if (targetDateList != null) {
                    OsList osList = new OsList(tableN1.v(jCreateRow), aVar.f);
                    for (RealmString realmString : targetDateList) {
                        Long lValueOf = map.get(realmString);
                        if (lValueOf == null) {
                            lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.gn(m, realmString, map));
                        }
                        osList.k(lValueOf.longValue());
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long jn(M m, UpdateTicketGroupUseDate updateTicketGroupUseDate, Map<Z, Long> map) {
        if ((updateTicketGroupUseDate instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(updateTicketGroupUseDate)) {
            io.realm.internal.o oVar = (io.realm.internal.o) updateTicketGroupUseDate;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(UpdateTicketGroupUseDate.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(UpdateTicketGroupUseDate.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(updateTicketGroupUseDate, Long.valueOf(jCreateRow));
        String encryptTicketNo = updateTicketGroupUseDate.getEncryptTicketNo();
        if (encryptTicketNo != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, encryptTicketNo, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        OsList osList = new OsList(tableN1.v(jCreateRow), aVar.f);
        W<RealmString> targetDateList = updateTicketGroupUseDate.getTargetDateList();
        if (targetDateList == null || targetDateList.size() != osList.Y()) {
            osList.K();
            if (targetDateList != null) {
                for (RealmString realmString : targetDateList) {
                    Long lValueOf = map.get(realmString);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString, map));
                    }
                    osList.k(lValueOf.longValue());
                }
            }
        } else {
            int size = targetDateList.size();
            for (int i = 0; i < size; i++) {
                RealmString realmString2 = targetDateList.get(i);
                Long lValueOf2 = map.get(realmString2);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString2, map));
                }
                osList.V(i, lValueOf2.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void kn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(UpdateTicketGroupUseDate.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(UpdateTicketGroupUseDate.class);
        while (it.hasNext()) {
            UpdateTicketGroupUseDate updateTicketGroupUseDate = (UpdateTicketGroupUseDate) it.next();
            if (!map.containsKey(updateTicketGroupUseDate)) {
                if ((updateTicketGroupUseDate instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(updateTicketGroupUseDate)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) updateTicketGroupUseDate;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(updateTicketGroupUseDate, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(updateTicketGroupUseDate, Long.valueOf(jCreateRow));
                String encryptTicketNo = updateTicketGroupUseDate.getEncryptTicketNo();
                if (encryptTicketNo != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, encryptTicketNo, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                OsList osList = new OsList(tableN1.v(jCreateRow), aVar.f);
                W<RealmString> targetDateList = updateTicketGroupUseDate.getTargetDateList();
                if (targetDateList == null || targetDateList.size() != osList.Y()) {
                    osList.K();
                    if (targetDateList != null) {
                        for (RealmString realmString : targetDateList) {
                            Long lValueOf = map.get(realmString);
                            if (lValueOf == null) {
                                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString, map));
                            }
                            osList.k(lValueOf.longValue());
                        }
                    }
                } else {
                    int size = targetDateList.size();
                    for (int i = 0; i < size; i++) {
                        RealmString realmString2 = targetDateList.get(i);
                        Long lValueOf2 = map.get(realmString2);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString2, map));
                        }
                        osList.V(i, lValueOf2.longValue());
                    }
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_UpdateTicketGroupUseDateRealmProxy ln(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(UpdateTicketGroupUseDate.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_UpdateTicketGroupUseDateRealmProxy jp_tokyodisneyresort_portalapp_domain_data_updateticketgroupusedaterealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_UpdateTicketGroupUseDateRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_updateticketgroupusedaterealmproxy;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.d != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.c = (a) dVar.c();
        J<UpdateTicketGroupUseDate> j = new J<>(this);
        this.d = j;
        j.m(dVar.e());
        this.d.n(dVar.f());
        this.d.j(dVar.b());
        this.d.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.UpdateTicketGroupUseDate, io.realm.w4
    public void T9(W<RealmString> w) {
        int i = 0;
        if (this.d.g()) {
            if (!this.d.c() || this.d.d().contains("targetDateList")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.d.e();
                W<RealmString> w2 = new W<>();
                for (RealmString realmString : w) {
                    if (realmString == null || AbstractC1490c0.Wm(realmString)) {
                        w2.add(realmString);
                    } else {
                        w2.add((RealmString) m.Z0(realmString, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.d.e().i();
        OsList osListG = this.d.f().G(this.c.f);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (RealmString) w.get(i);
                this.d.b(z);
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
            Z z2 = (RealmString) w.get(i);
            this.d.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.UpdateTicketGroupUseDate, io.realm.w4
    public void c1(String str) {
        if (!this.d.g()) {
            this.d.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'encryptTicketNo' to null.");
            }
            this.d.f().a(this.c.e, str);
            return;
        }
        if (this.d.c()) {
            io.realm.internal.q qVarF = this.d.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'encryptTicketNo' to null.");
            }
            qVarF.b().O(this.c.e, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.UpdateTicketGroupUseDate, io.realm.w4
    /* JADX INFO: renamed from: l1 */
    public String getEncryptTicketNo() {
        this.d.e().i();
        return this.d.f().O(this.c.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.UpdateTicketGroupUseDate, io.realm.w4
    /* JADX INFO: renamed from: li */
    public W<RealmString> getTargetDateList() {
        this.d.e().i();
        W<RealmString> w = this.e;
        if (w != null) {
            return w;
        }
        W<RealmString> w2 = new W<>(RealmString.class, this.d.f().G(this.c.f), this.d.e());
        this.e = w2;
        return w2;
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.d;
    }
}

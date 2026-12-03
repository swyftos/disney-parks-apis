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
import jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsSalesFacility;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsSalesFacilityRealmProxy extends RecommendFoodsSalesFacility implements io.realm.internal.o, A3 {
    private static final OsObjectSchemaInfo e = en();
    private a c;
    private J<RecommendFoodsSalesFacility> d;

    static final class a extends io.realm.internal.c {
        long e;
        long f;

        a(OsSchemaInfo osSchemaInfo) {
            super(2);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("RecommendFoodsSalesFacility");
            this.e = a("facilityCode", "facilityCode", osObjectSchemaInfoB);
            this.f = a("parkTypeValue", "parkTypeValue", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsSalesFacilityRealmProxy() {
        this.d.k();
    }

    public static RecommendFoodsSalesFacility an(M m, a aVar, RecommendFoodsSalesFacility recommendFoodsSalesFacility, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(recommendFoodsSalesFacility);
        if (oVar != null) {
            return (RecommendFoodsSalesFacility) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(RecommendFoodsSalesFacility.class), set);
        osObjectBuilder.n1(aVar.e, recommendFoodsSalesFacility.getFacilityCode());
        osObjectBuilder.n1(aVar.f, recommendFoodsSalesFacility.getParkTypeValue());
        jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsSalesFacilityRealmProxy jp_tokyodisneyresort_portalapp_domain_data_recommendfoodssalesfacilityrealmproxyKn = kn(m, osObjectBuilder.o1());
        map.put(recommendFoodsSalesFacility, jp_tokyodisneyresort_portalapp_domain_data_recommendfoodssalesfacilityrealmproxyKn);
        return jp_tokyodisneyresort_portalapp_domain_data_recommendfoodssalesfacilityrealmproxyKn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static RecommendFoodsSalesFacility bn(M m, a aVar, RecommendFoodsSalesFacility recommendFoodsSalesFacility, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((recommendFoodsSalesFacility instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(recommendFoodsSalesFacility)) {
            io.realm.internal.o oVar = (io.realm.internal.o) recommendFoodsSalesFacility;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return recommendFoodsSalesFacility;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(recommendFoodsSalesFacility);
        return z2 != null ? (RecommendFoodsSalesFacility) z2 : an(m, aVar, recommendFoodsSalesFacility, z, map, set);
    }

    public static a cn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static RecommendFoodsSalesFacility dn(RecommendFoodsSalesFacility recommendFoodsSalesFacility, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        RecommendFoodsSalesFacility recommendFoodsSalesFacility2;
        if (i > i2 || recommendFoodsSalesFacility == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(recommendFoodsSalesFacility);
        if (aVar == null) {
            recommendFoodsSalesFacility2 = new RecommendFoodsSalesFacility();
            map.put(recommendFoodsSalesFacility, new io.realm.internal.o.a<>(i, recommendFoodsSalesFacility2));
        } else {
            if (i >= aVar.a) {
                return (RecommendFoodsSalesFacility) aVar.b;
            }
            RecommendFoodsSalesFacility recommendFoodsSalesFacility3 = (RecommendFoodsSalesFacility) aVar.b;
            aVar.a = i;
            recommendFoodsSalesFacility2 = recommendFoodsSalesFacility3;
        }
        recommendFoodsSalesFacility2.g(recommendFoodsSalesFacility.getFacilityCode());
        recommendFoodsSalesFacility2.l(recommendFoodsSalesFacility.getParkTypeValue());
        return recommendFoodsSalesFacility2;
    }

    private static OsObjectSchemaInfo en() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "RecommendFoodsSalesFacility", false, 2, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "facilityCode", realmFieldType, false, false, true);
        bVar.b("", "parkTypeValue", realmFieldType, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo fn() {
        return e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long gn(M m, RecommendFoodsSalesFacility recommendFoodsSalesFacility, Map<Z, Long> map) {
        if ((recommendFoodsSalesFacility instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(recommendFoodsSalesFacility)) {
            io.realm.internal.o oVar = (io.realm.internal.o) recommendFoodsSalesFacility;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(RecommendFoodsSalesFacility.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RecommendFoodsSalesFacility.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(recommendFoodsSalesFacility, Long.valueOf(jCreateRow));
        String facilityCode = recommendFoodsSalesFacility.getFacilityCode();
        if (facilityCode != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, facilityCode, false);
        }
        String parkTypeValue = recommendFoodsSalesFacility.getParkTypeValue();
        if (parkTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, parkTypeValue, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void hn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(RecommendFoodsSalesFacility.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RecommendFoodsSalesFacility.class);
        while (it.hasNext()) {
            RecommendFoodsSalesFacility recommendFoodsSalesFacility = (RecommendFoodsSalesFacility) it.next();
            if (!map.containsKey(recommendFoodsSalesFacility)) {
                if ((recommendFoodsSalesFacility instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(recommendFoodsSalesFacility)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) recommendFoodsSalesFacility;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(recommendFoodsSalesFacility, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(recommendFoodsSalesFacility, Long.valueOf(jCreateRow));
                String facilityCode = recommendFoodsSalesFacility.getFacilityCode();
                if (facilityCode != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, facilityCode, false);
                }
                String parkTypeValue = recommendFoodsSalesFacility.getParkTypeValue();
                if (parkTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, parkTypeValue, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long in(M m, RecommendFoodsSalesFacility recommendFoodsSalesFacility, Map<Z, Long> map) {
        if ((recommendFoodsSalesFacility instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(recommendFoodsSalesFacility)) {
            io.realm.internal.o oVar = (io.realm.internal.o) recommendFoodsSalesFacility;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(RecommendFoodsSalesFacility.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RecommendFoodsSalesFacility.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(recommendFoodsSalesFacility, Long.valueOf(jCreateRow));
        String facilityCode = recommendFoodsSalesFacility.getFacilityCode();
        if (facilityCode != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, facilityCode, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        String parkTypeValue = recommendFoodsSalesFacility.getParkTypeValue();
        if (parkTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, parkTypeValue, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void jn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(RecommendFoodsSalesFacility.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RecommendFoodsSalesFacility.class);
        while (it.hasNext()) {
            RecommendFoodsSalesFacility recommendFoodsSalesFacility = (RecommendFoodsSalesFacility) it.next();
            if (!map.containsKey(recommendFoodsSalesFacility)) {
                if ((recommendFoodsSalesFacility instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(recommendFoodsSalesFacility)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) recommendFoodsSalesFacility;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(recommendFoodsSalesFacility, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(recommendFoodsSalesFacility, Long.valueOf(jCreateRow));
                String facilityCode = recommendFoodsSalesFacility.getFacilityCode();
                if (facilityCode != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, facilityCode, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                String parkTypeValue = recommendFoodsSalesFacility.getParkTypeValue();
                if (parkTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, parkTypeValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsSalesFacilityRealmProxy kn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(RecommendFoodsSalesFacility.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsSalesFacilityRealmProxy jp_tokyodisneyresort_portalapp_domain_data_recommendfoodssalesfacilityrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_RecommendFoodsSalesFacilityRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_recommendfoodssalesfacilityrealmproxy;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.d != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.c = (a) dVar.c();
        J<RecommendFoodsSalesFacility> j = new J<>(this);
        this.d = j;
        j.m(dVar.e());
        this.d.n(dVar.f());
        this.d.j(dVar.b());
        this.d.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsSalesFacility, io.realm.A3
    /* JADX INFO: renamed from: f */
    public String getFacilityCode() {
        this.d.e().i();
        return this.d.f().O(this.c.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsSalesFacility, io.realm.A3
    public void g(String str) {
        if (!this.d.g()) {
            this.d.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityCode' to null.");
            }
            this.d.f().a(this.c.e, str);
            return;
        }
        if (this.d.c()) {
            io.realm.internal.q qVarF = this.d.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityCode' to null.");
            }
            qVarF.b().O(this.c.e, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsSalesFacility, io.realm.A3
    /* JADX INFO: renamed from: k */
    public String getParkTypeValue() {
        this.d.e().i();
        return this.d.f().O(this.c.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RecommendFoodsSalesFacility, io.realm.A3
    public void l(String str) {
        if (!this.d.g()) {
            this.d.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'parkTypeValue' to null.");
            }
            this.d.f().a(this.c.f, str);
            return;
        }
        if (this.d.c()) {
            io.realm.internal.q qVarF = this.d.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'parkTypeValue' to null.");
            }
            qVarF.b().O(this.c.f, qVarF.T(), str, true);
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.d;
    }
}

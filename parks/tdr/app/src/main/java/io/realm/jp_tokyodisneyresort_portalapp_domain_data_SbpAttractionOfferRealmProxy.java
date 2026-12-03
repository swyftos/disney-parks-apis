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
import jp.tokyodisneyresort.portalapp.domain.data.SbpAttractionOffer;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_SbpAttractionOfferRealmProxy extends SbpAttractionOffer implements io.realm.internal.o, K3 {
    private static final OsObjectSchemaInfo j = hn();
    private a g;
    private J<SbpAttractionOffer> h;
    private W<RealmString> i;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;
        long i;
        long j;

        a(OsSchemaInfo osSchemaInfo) {
            super(6);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("SbpAttractionOffer");
            this.e = a("offerId", "offerId", osObjectSchemaInfoB);
            this.f = a("facilityCode", "facilityCode", osObjectSchemaInfoB);
            this.g = a("caution", "caution", osObjectSchemaInfoB);
            this.h = a("startAt", "startAt", osObjectSchemaInfoB);
            this.i = a("endAt", "endAt", osObjectSchemaInfoB);
            this.j = a("conflicts", "conflicts", osObjectSchemaInfoB);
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
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_SbpAttractionOfferRealmProxy() {
        this.h.k();
    }

    public static SbpAttractionOffer dn(M m, a aVar, SbpAttractionOffer sbpAttractionOffer, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        boolean z2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        Z z3 = (io.realm.internal.o) map.get(sbpAttractionOffer);
        if (z3 != null) {
            return (SbpAttractionOffer) z3;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(SbpAttractionOffer.class), set);
        osObjectBuilder.n1(aVar.e, sbpAttractionOffer.getOfferId());
        osObjectBuilder.n1(aVar.f, sbpAttractionOffer.getFacilityCode());
        osObjectBuilder.n1(aVar.g, sbpAttractionOffer.getCaution());
        osObjectBuilder.d1(aVar.h, sbpAttractionOffer.getStartAt());
        osObjectBuilder.d1(aVar.i, sbpAttractionOffer.getEndAt());
        jp_tokyodisneyresort_portalapp_domain_data_SbpAttractionOfferRealmProxy jp_tokyodisneyresort_portalapp_domain_data_sbpattractionofferrealmproxyNn = nn(m, osObjectBuilder.o1());
        map.put(sbpAttractionOffer, jp_tokyodisneyresort_portalapp_domain_data_sbpattractionofferrealmproxyNn);
        W<RealmString> conflicts = sbpAttractionOffer.getConflicts();
        if (conflicts != null) {
            W<RealmString> conflicts2 = jp_tokyodisneyresort_portalapp_domain_data_sbpattractionofferrealmproxyNn.getConflicts();
            conflicts2.clear();
            int i = 0;
            while (i < conflicts.size()) {
                RealmString realmString = conflicts.get(i);
                RealmString realmString2 = (RealmString) map.get(realmString);
                if (realmString2 != null) {
                    conflicts2.add(realmString2);
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                } else {
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                    conflicts2.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.a) m.Y().h(RealmString.class), realmString, z2, map2, set2));
                }
                i++;
                m = m2;
                z = z2;
                map = map2;
                set = set2;
            }
        }
        return jp_tokyodisneyresort_portalapp_domain_data_sbpattractionofferrealmproxyNn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static SbpAttractionOffer en(M m, a aVar, SbpAttractionOffer sbpAttractionOffer, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((sbpAttractionOffer instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(sbpAttractionOffer)) {
            io.realm.internal.o oVar = (io.realm.internal.o) sbpAttractionOffer;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return sbpAttractionOffer;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(sbpAttractionOffer);
        return z2 != null ? (SbpAttractionOffer) z2 : dn(m, aVar, sbpAttractionOffer, z, map, set);
    }

    public static a fn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static SbpAttractionOffer gn(SbpAttractionOffer sbpAttractionOffer, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        SbpAttractionOffer sbpAttractionOffer2;
        if (i > i2 || sbpAttractionOffer == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(sbpAttractionOffer);
        if (aVar == null) {
            sbpAttractionOffer2 = new SbpAttractionOffer();
            map.put(sbpAttractionOffer, new io.realm.internal.o.a<>(i, sbpAttractionOffer2));
        } else {
            if (i >= aVar.a) {
                return (SbpAttractionOffer) aVar.b;
            }
            SbpAttractionOffer sbpAttractionOffer3 = (SbpAttractionOffer) aVar.b;
            aVar.a = i;
            sbpAttractionOffer2 = sbpAttractionOffer3;
        }
        sbpAttractionOffer2.X0(sbpAttractionOffer.getOfferId());
        sbpAttractionOffer2.g(sbpAttractionOffer.getFacilityCode());
        sbpAttractionOffer2.G(sbpAttractionOffer.getCaution());
        sbpAttractionOffer2.B(sbpAttractionOffer.getStartAt());
        sbpAttractionOffer2.E(sbpAttractionOffer.getEndAt());
        if (i == i2) {
            sbpAttractionOffer2.t2(null);
            return sbpAttractionOffer2;
        }
        W<RealmString> conflicts = sbpAttractionOffer.getConflicts();
        W<RealmString> w = new W<>();
        sbpAttractionOffer2.t2(w);
        int i3 = i + 1;
        int size = conflicts.size();
        for (int i4 = 0; i4 < size; i4++) {
            w.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.dn(conflicts.get(i4), i3, i2, map));
        }
        return sbpAttractionOffer2;
    }

    private static OsObjectSchemaInfo hn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "SbpAttractionOffer", false, 6, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "offerId", realmFieldType, false, false, true);
        bVar.b("", "facilityCode", realmFieldType, false, false, true);
        bVar.b("", "caution", realmFieldType, false, false, false);
        RealmFieldType realmFieldType2 = RealmFieldType.DATE;
        bVar.b("", "startAt", realmFieldType2, false, false, true);
        bVar.b("", "endAt", realmFieldType2, false, false, true);
        bVar.a("", "conflicts", RealmFieldType.LIST, "RealmString");
        return bVar.d();
    }

    public static OsObjectSchemaInfo in() {
        return j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long jn(M m, SbpAttractionOffer sbpAttractionOffer, Map<Z, Long> map) {
        if ((sbpAttractionOffer instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(sbpAttractionOffer)) {
            io.realm.internal.o oVar = (io.realm.internal.o) sbpAttractionOffer;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(SbpAttractionOffer.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(SbpAttractionOffer.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(sbpAttractionOffer, Long.valueOf(jCreateRow));
        String offerId = sbpAttractionOffer.getOfferId();
        if (offerId != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, offerId, false);
        }
        String facilityCode = sbpAttractionOffer.getFacilityCode();
        if (facilityCode != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, facilityCode, false);
        }
        String caution = sbpAttractionOffer.getCaution();
        if (caution != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, caution, false);
        }
        Date startAt = sbpAttractionOffer.getStartAt();
        if (startAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.h, jCreateRow, startAt.getTime(), false);
        }
        Date endAt = sbpAttractionOffer.getEndAt();
        if (endAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.i, jCreateRow, endAt.getTime(), false);
        }
        W<RealmString> conflicts = sbpAttractionOffer.getConflicts();
        if (conflicts != null) {
            OsList osList = new OsList(tableN1.v(jCreateRow), aVar.j);
            for (RealmString realmString : conflicts) {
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
    public static void kn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(SbpAttractionOffer.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(SbpAttractionOffer.class);
        while (it.hasNext()) {
            SbpAttractionOffer sbpAttractionOffer = (SbpAttractionOffer) it.next();
            if (!map.containsKey(sbpAttractionOffer)) {
                if ((sbpAttractionOffer instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(sbpAttractionOffer)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) sbpAttractionOffer;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(sbpAttractionOffer, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(sbpAttractionOffer, Long.valueOf(jCreateRow));
                String offerId = sbpAttractionOffer.getOfferId();
                if (offerId != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, offerId, false);
                }
                String facilityCode = sbpAttractionOffer.getFacilityCode();
                if (facilityCode != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, facilityCode, false);
                }
                String caution = sbpAttractionOffer.getCaution();
                if (caution != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, caution, false);
                }
                Date startAt = sbpAttractionOffer.getStartAt();
                if (startAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.h, jCreateRow, startAt.getTime(), false);
                }
                Date endAt = sbpAttractionOffer.getEndAt();
                if (endAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.i, jCreateRow, endAt.getTime(), false);
                }
                W<RealmString> conflicts = sbpAttractionOffer.getConflicts();
                if (conflicts != null) {
                    OsList osList = new OsList(tableN1.v(jCreateRow), aVar.j);
                    for (RealmString realmString : conflicts) {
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
    public static long ln(M m, SbpAttractionOffer sbpAttractionOffer, Map<Z, Long> map) {
        if ((sbpAttractionOffer instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(sbpAttractionOffer)) {
            io.realm.internal.o oVar = (io.realm.internal.o) sbpAttractionOffer;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(SbpAttractionOffer.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(SbpAttractionOffer.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(sbpAttractionOffer, Long.valueOf(jCreateRow));
        String offerId = sbpAttractionOffer.getOfferId();
        if (offerId != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, offerId, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        String facilityCode = sbpAttractionOffer.getFacilityCode();
        if (facilityCode != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, facilityCode, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        String caution = sbpAttractionOffer.getCaution();
        if (caution != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, caution, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        }
        Date startAt = sbpAttractionOffer.getStartAt();
        if (startAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.h, jCreateRow, startAt.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
        }
        Date endAt = sbpAttractionOffer.getEndAt();
        if (endAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.i, jCreateRow, endAt.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
        }
        OsList osList = new OsList(tableN1.v(jCreateRow), aVar.j);
        W<RealmString> conflicts = sbpAttractionOffer.getConflicts();
        if (conflicts == null || conflicts.size() != osList.Y()) {
            osList.K();
            if (conflicts != null) {
                for (RealmString realmString : conflicts) {
                    Long lValueOf = map.get(realmString);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString, map));
                    }
                    osList.k(lValueOf.longValue());
                }
            }
        } else {
            int size = conflicts.size();
            for (int i = 0; i < size; i++) {
                RealmString realmString2 = conflicts.get(i);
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
    public static void mn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(SbpAttractionOffer.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(SbpAttractionOffer.class);
        while (it.hasNext()) {
            SbpAttractionOffer sbpAttractionOffer = (SbpAttractionOffer) it.next();
            if (!map.containsKey(sbpAttractionOffer)) {
                if ((sbpAttractionOffer instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(sbpAttractionOffer)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) sbpAttractionOffer;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(sbpAttractionOffer, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(sbpAttractionOffer, Long.valueOf(jCreateRow));
                String offerId = sbpAttractionOffer.getOfferId();
                if (offerId != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, offerId, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                String facilityCode = sbpAttractionOffer.getFacilityCode();
                if (facilityCode != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, facilityCode, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                String caution = sbpAttractionOffer.getCaution();
                if (caution != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, caution, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
                Date startAt = sbpAttractionOffer.getStartAt();
                if (startAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.h, jCreateRow, startAt.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
                }
                Date endAt = sbpAttractionOffer.getEndAt();
                if (endAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.i, jCreateRow, endAt.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
                }
                OsList osList = new OsList(tableN1.v(jCreateRow), aVar.j);
                W<RealmString> conflicts = sbpAttractionOffer.getConflicts();
                if (conflicts == null || conflicts.size() != osList.Y()) {
                    osList.K();
                    if (conflicts != null) {
                        for (RealmString realmString : conflicts) {
                            Long lValueOf = map.get(realmString);
                            if (lValueOf == null) {
                                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString, map));
                            }
                            osList.k(lValueOf.longValue());
                        }
                    }
                } else {
                    int size = conflicts.size();
                    for (int i = 0; i < size; i++) {
                        RealmString realmString2 = conflicts.get(i);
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

    static jp_tokyodisneyresort_portalapp_domain_data_SbpAttractionOfferRealmProxy nn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(SbpAttractionOffer.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_SbpAttractionOfferRealmProxy jp_tokyodisneyresort_portalapp_domain_data_sbpattractionofferrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_SbpAttractionOfferRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_sbpattractionofferrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SbpAttractionOffer, io.realm.K3
    public void B(Date date) {
        if (!this.h.g()) {
            this.h.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'startAt' to null.");
            }
            this.h.f().t(this.g.h, date);
            return;
        }
        if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'startAt' to null.");
            }
            qVarF.b().J(this.g.h, qVarF.T(), date, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SbpAttractionOffer, io.realm.K3
    public void E(Date date) {
        if (!this.h.g()) {
            this.h.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'endAt' to null.");
            }
            this.h.f().t(this.g.i, date);
            return;
        }
        if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'endAt' to null.");
            }
            qVarF.b().J(this.g.i, qVarF.T(), date, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SbpAttractionOffer, io.realm.K3
    /* JADX INFO: renamed from: F */
    public Date getEndAt() {
        this.h.e().i();
        return this.h.f().H(this.g.i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SbpAttractionOffer, io.realm.K3
    public void G(String str) {
        if (!this.h.g()) {
            this.h.e().i();
            if (str == null) {
                this.h.f().n(this.g.g);
                return;
            } else {
                this.h.f().a(this.g.g, str);
                return;
            }
        }
        if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            if (str == null) {
                qVarF.b().N(this.g.g, qVarF.T(), true);
            } else {
                qVarF.b().O(this.g.g, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SbpAttractionOffer, io.realm.K3
    /* JADX INFO: renamed from: J */
    public String getCaution() {
        this.h.e().i();
        return this.h.f().O(this.g.g);
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.h != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.g = (a) dVar.c();
        J<SbpAttractionOffer> j2 = new J<>(this);
        this.h = j2;
        j2.m(dVar.e());
        this.h.n(dVar.f());
        this.h.j(dVar.b());
        this.h.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SbpAttractionOffer, io.realm.K3
    public void X0(String str) {
        if (!this.h.g()) {
            this.h.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'offerId' to null.");
            }
            this.h.f().a(this.g.e, str);
            return;
        }
        if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'offerId' to null.");
            }
            qVarF.b().O(this.g.e, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SbpAttractionOffer, io.realm.K3
    /* JADX INFO: renamed from: f */
    public String getFacilityCode() {
        this.h.e().i();
        return this.h.f().O(this.g.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SbpAttractionOffer, io.realm.K3
    public void g(String str) {
        if (!this.h.g()) {
            this.h.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityCode' to null.");
            }
            this.h.f().a(this.g.f, str);
            return;
        }
        if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityCode' to null.");
            }
            qVarF.b().O(this.g.f, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SbpAttractionOffer, io.realm.K3
    /* JADX INFO: renamed from: p1 */
    public String getOfferId() {
        this.h.e().i();
        return this.h.f().O(this.g.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SbpAttractionOffer, io.realm.K3
    public void t2(W<RealmString> w) {
        int i = 0;
        if (this.h.g()) {
            if (!this.h.c() || this.h.d().contains("conflicts")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.h.e();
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
        this.h.e().i();
        OsList osListG = this.h.f().G(this.g.j);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (RealmString) w.get(i);
                this.h.b(z);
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
            this.h.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SbpAttractionOffer, io.realm.K3
    /* JADX INFO: renamed from: w */
    public Date getStartAt() {
        this.h.e().i();
        return this.h.f().H(this.g.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SbpAttractionOffer, io.realm.K3
    /* JADX INFO: renamed from: w2 */
    public W<RealmString> getConflicts() {
        this.h.e().i();
        W<RealmString> w = this.i;
        if (w != null) {
            return w;
        }
        W<RealmString> w2 = new W<>(RealmString.class, this.h.f().G(this.g.j), this.h.e());
        this.i = w2;
        return w2;
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.h;
    }
}

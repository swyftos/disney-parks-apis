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
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityMaster;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryTicketInfo;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryV2;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferHistoryV2RealmProxy extends EntryRequestOfferHistoryV2 implements io.realm.internal.o, U1 {
    private static final OsObjectSchemaInfo C = Tn();
    private W<RealmString> A;
    private W<EntryRequestOfferHistoryTicketInfo> B;
    private a v;
    private J<EntryRequestOfferHistoryV2> w;
    private W<RealmString> x;
    private W<RealmString> y;
    private W<RealmString> z;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;
        long i;
        long j;
        long k;
        long l;
        long m;
        long n;
        long o;
        long p;
        long q;
        long r;
        long s;
        long t;
        long u;
        long v;
        long w;
        long x;
        long y;

        a(OsSchemaInfo osSchemaInfo) {
            super(21);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("EntryRequestOfferHistoryV2");
            this.e = a("showId", "showId", osObjectSchemaInfoB);
            this.f = a("parkTypeValue", "parkTypeValue", osObjectSchemaInfoB);
            this.g = a("stageId", "stageId", osObjectSchemaInfoB);
            this.h = a("stageNumber", "stageNumber", osObjectSchemaInfoB);
            this.i = a("areaId", "areaId", osObjectSchemaInfoB);
            this.j = a("offerId", "offerId", osObjectSchemaInfoB);
            this.k = a("result", "result", osObjectSchemaInfoB);
            this.l = a("seatBlockName", "seatBlockName", osObjectSchemaInfoB);
            this.m = a("seats", "seats", osObjectSchemaInfoB);
            this.n = a("entitlementIds", "entitlementIds", osObjectSchemaInfoB);
            this.o = a("openAt", "openAt", osObjectSchemaInfoB);
            this.p = a("curtainAt", "curtainAt", osObjectSchemaInfoB);
            this.q = a("ticketNos", "ticketNos", osObjectSchemaInfoB);
            this.r = a("encryptTicketNos", "encryptTicketNos", osObjectSchemaInfoB);
            this.s = a("ticketInfoList", "ticketInfoList", osObjectSchemaInfoB);
            this.t = a("imageUrl", "imageUrl", osObjectSchemaInfoB);
            this.u = a("showSeatTypeValue", "showSeatTypeValue", osObjectSchemaInfoB);
            this.v = a("seatAmount", "seatAmount", osObjectSchemaInfoB);
            this.w = a("ticketUseSeatAmount", "ticketUseSeatAmount", osObjectSchemaInfoB);
            this.x = a("additionalSeatAmount", "additionalSeatAmount", osObjectSchemaInfoB);
            this.y = a("entryRequestFacility", "entryRequestFacility", osObjectSchemaInfoB);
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
            aVar2.l = aVar.l;
            aVar2.m = aVar.m;
            aVar2.n = aVar.n;
            aVar2.o = aVar.o;
            aVar2.p = aVar.p;
            aVar2.q = aVar.q;
            aVar2.r = aVar.r;
            aVar2.s = aVar.s;
            aVar2.t = aVar.t;
            aVar2.u = aVar.u;
            aVar2.v = aVar.v;
            aVar2.w = aVar.w;
            aVar2.x = aVar.x;
            aVar2.y = aVar.y;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferHistoryV2RealmProxy() {
        this.w.k();
    }

    public static EntryRequestOfferHistoryV2 Pn(M m, a aVar, EntryRequestOfferHistoryV2 entryRequestOfferHistoryV2, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(entryRequestOfferHistoryV2);
        if (oVar != null) {
            return (EntryRequestOfferHistoryV2) oVar;
        }
        Set<EnumC1610u> set2 = set;
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(EntryRequestOfferHistoryV2.class), set2);
        osObjectBuilder.i1(aVar.e, Long.valueOf(entryRequestOfferHistoryV2.getShowId()));
        osObjectBuilder.n1(aVar.f, entryRequestOfferHistoryV2.getParkTypeValue());
        osObjectBuilder.n1(aVar.g, entryRequestOfferHistoryV2.getStageId());
        osObjectBuilder.n1(aVar.h, entryRequestOfferHistoryV2.getStageNumber());
        osObjectBuilder.n1(aVar.i, entryRequestOfferHistoryV2.getAreaId());
        osObjectBuilder.n1(aVar.j, entryRequestOfferHistoryV2.getOfferId());
        osObjectBuilder.n1(aVar.k, entryRequestOfferHistoryV2.getResult());
        osObjectBuilder.n1(aVar.l, entryRequestOfferHistoryV2.getSeatBlockName());
        osObjectBuilder.d1(aVar.o, entryRequestOfferHistoryV2.getOpenAt());
        osObjectBuilder.d1(aVar.p, entryRequestOfferHistoryV2.getCurtainAt());
        osObjectBuilder.n1(aVar.t, entryRequestOfferHistoryV2.getImageUrl());
        osObjectBuilder.n1(aVar.u, entryRequestOfferHistoryV2.getShowSeatTypeValue());
        osObjectBuilder.h1(aVar.v, entryRequestOfferHistoryV2.getSeatAmount());
        osObjectBuilder.h1(aVar.w, entryRequestOfferHistoryV2.getTicketUseSeatAmount());
        osObjectBuilder.h1(aVar.x, entryRequestOfferHistoryV2.getAdditionalSeatAmount());
        jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferHistoryV2RealmProxy jp_tokyodisneyresort_portalapp_domain_data_entryrequestofferhistoryv2realmproxyZn = Zn(m, osObjectBuilder.o1());
        map.put(entryRequestOfferHistoryV2, jp_tokyodisneyresort_portalapp_domain_data_entryrequestofferhistoryv2realmproxyZn);
        W<RealmString> seats = entryRequestOfferHistoryV2.getSeats();
        if (seats != null) {
            W<RealmString> seats2 = jp_tokyodisneyresort_portalapp_domain_data_entryrequestofferhistoryv2realmproxyZn.getSeats();
            seats2.clear();
            int i = 0;
            while (i < seats.size()) {
                RealmString realmString = seats.get(i);
                RealmString realmString2 = (RealmString) map.get(realmString);
                if (realmString2 != null) {
                    seats2.add(realmString2);
                } else {
                    seats2.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.a) m.Y().h(RealmString.class), realmString, z, map, set2));
                }
                i++;
                set2 = set;
            }
        }
        W<RealmString> entitlementIds = entryRequestOfferHistoryV2.getEntitlementIds();
        if (entitlementIds != null) {
            W<RealmString> entitlementIds2 = jp_tokyodisneyresort_portalapp_domain_data_entryrequestofferhistoryv2realmproxyZn.getEntitlementIds();
            entitlementIds2.clear();
            for (int i2 = 0; i2 < entitlementIds.size(); i2++) {
                RealmString realmString3 = entitlementIds.get(i2);
                RealmString realmString4 = (RealmString) map.get(realmString3);
                if (realmString4 != null) {
                    entitlementIds2.add(realmString4);
                } else {
                    entitlementIds2.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.a) m.Y().h(RealmString.class), realmString3, z, map, set));
                }
            }
        }
        W<RealmString> ticketNos = entryRequestOfferHistoryV2.getTicketNos();
        if (ticketNos != null) {
            W<RealmString> ticketNos2 = jp_tokyodisneyresort_portalapp_domain_data_entryrequestofferhistoryv2realmproxyZn.getTicketNos();
            ticketNos2.clear();
            for (int i3 = 0; i3 < ticketNos.size(); i3++) {
                RealmString realmString5 = ticketNos.get(i3);
                RealmString realmString6 = (RealmString) map.get(realmString5);
                if (realmString6 != null) {
                    ticketNos2.add(realmString6);
                } else {
                    ticketNos2.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.a) m.Y().h(RealmString.class), realmString5, z, map, set));
                }
            }
        }
        W<RealmString> encryptTicketNos = entryRequestOfferHistoryV2.getEncryptTicketNos();
        if (encryptTicketNos != null) {
            W<RealmString> encryptTicketNos2 = jp_tokyodisneyresort_portalapp_domain_data_entryrequestofferhistoryv2realmproxyZn.getEncryptTicketNos();
            encryptTicketNos2.clear();
            for (int i4 = 0; i4 < encryptTicketNos.size(); i4++) {
                RealmString realmString7 = encryptTicketNos.get(i4);
                RealmString realmString8 = (RealmString) map.get(realmString7);
                if (realmString8 != null) {
                    encryptTicketNos2.add(realmString8);
                } else {
                    encryptTicketNos2.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.a) m.Y().h(RealmString.class), realmString7, z, map, set));
                }
            }
        }
        W<EntryRequestOfferHistoryTicketInfo> ticketInfoList = entryRequestOfferHistoryV2.getTicketInfoList();
        if (ticketInfoList != null) {
            W<EntryRequestOfferHistoryTicketInfo> ticketInfoList2 = jp_tokyodisneyresort_portalapp_domain_data_entryrequestofferhistoryv2realmproxyZn.getTicketInfoList();
            ticketInfoList2.clear();
            for (int i9 = 0; i9 < ticketInfoList.size(); i9++) {
                EntryRequestOfferHistoryTicketInfo entryRequestOfferHistoryTicketInfo = ticketInfoList.get(i9);
                EntryRequestOfferHistoryTicketInfo entryRequestOfferHistoryTicketInfo2 = (EntryRequestOfferHistoryTicketInfo) map.get(entryRequestOfferHistoryTicketInfo);
                if (entryRequestOfferHistoryTicketInfo2 != null) {
                    ticketInfoList2.add(entryRequestOfferHistoryTicketInfo2);
                } else {
                    ticketInfoList2.add(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferHistoryTicketInfoRealmProxy.cn(m, (jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferHistoryTicketInfoRealmProxy.a) m.Y().h(EntryRequestOfferHistoryTicketInfo.class), entryRequestOfferHistoryTicketInfo, z, map, set));
                }
            }
        }
        EntryRequestFacilityMaster entryRequestFacility = entryRequestOfferHistoryV2.getEntryRequestFacility();
        if (entryRequestFacility == null) {
            jp_tokyodisneyresort_portalapp_domain_data_entryrequestofferhistoryv2realmproxyZn.A9(null);
            return jp_tokyodisneyresort_portalapp_domain_data_entryrequestofferhistoryv2realmproxyZn;
        }
        EntryRequestFacilityMaster entryRequestFacilityMaster = (EntryRequestFacilityMaster) map.get(entryRequestFacility);
        if (entryRequestFacilityMaster != null) {
            jp_tokyodisneyresort_portalapp_domain_data_entryrequestofferhistoryv2realmproxyZn.A9(entryRequestFacilityMaster);
            return jp_tokyodisneyresort_portalapp_domain_data_entryrequestofferhistoryv2realmproxyZn;
        }
        jp_tokyodisneyresort_portalapp_domain_data_entryrequestofferhistoryv2realmproxyZn.A9(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityMasterRealmProxy.En(m, (jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityMasterRealmProxy.a) m.Y().h(EntryRequestFacilityMaster.class), entryRequestFacility, z, map, set));
        return jp_tokyodisneyresort_portalapp_domain_data_entryrequestofferhistoryv2realmproxyZn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static EntryRequestOfferHistoryV2 Qn(M m, a aVar, EntryRequestOfferHistoryV2 entryRequestOfferHistoryV2, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((entryRequestOfferHistoryV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entryRequestOfferHistoryV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entryRequestOfferHistoryV2;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return entryRequestOfferHistoryV2;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(entryRequestOfferHistoryV2);
        return z2 != null ? (EntryRequestOfferHistoryV2) z2 : Pn(m, aVar, entryRequestOfferHistoryV2, z, map, set);
    }

    public static a Rn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static EntryRequestOfferHistoryV2 Sn(EntryRequestOfferHistoryV2 entryRequestOfferHistoryV2, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        EntryRequestOfferHistoryV2 entryRequestOfferHistoryV3;
        if (i > i2 || entryRequestOfferHistoryV2 == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(entryRequestOfferHistoryV2);
        if (aVar == null) {
            entryRequestOfferHistoryV3 = new EntryRequestOfferHistoryV2();
            map.put(entryRequestOfferHistoryV2, new io.realm.internal.o.a<>(i, entryRequestOfferHistoryV3));
        } else {
            if (i >= aVar.a) {
                return (EntryRequestOfferHistoryV2) aVar.b;
            }
            EntryRequestOfferHistoryV2 entryRequestOfferHistoryV4 = (EntryRequestOfferHistoryV2) aVar.b;
            aVar.a = i;
            entryRequestOfferHistoryV3 = entryRequestOfferHistoryV4;
        }
        entryRequestOfferHistoryV3.Y3(entryRequestOfferHistoryV2.getShowId());
        entryRequestOfferHistoryV3.l(entryRequestOfferHistoryV2.getParkTypeValue());
        entryRequestOfferHistoryV3.N4(entryRequestOfferHistoryV2.getStageId());
        entryRequestOfferHistoryV3.ci(entryRequestOfferHistoryV2.getStageNumber());
        entryRequestOfferHistoryV3.cj(entryRequestOfferHistoryV2.getAreaId());
        entryRequestOfferHistoryV3.X0(entryRequestOfferHistoryV2.getOfferId());
        entryRequestOfferHistoryV3.j3(entryRequestOfferHistoryV2.getResult());
        entryRequestOfferHistoryV3.C3(entryRequestOfferHistoryV2.getSeatBlockName());
        if (i == i2) {
            entryRequestOfferHistoryV3.v3(null);
        } else {
            W<RealmString> seats = entryRequestOfferHistoryV2.getSeats();
            W<RealmString> w = new W<>();
            entryRequestOfferHistoryV3.v3(w);
            int i3 = i + 1;
            int size = seats.size();
            for (int i4 = 0; i4 < size; i4++) {
                w.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.dn(seats.get(i4), i3, i2, map));
            }
        }
        if (i == i2) {
            entryRequestOfferHistoryV3.Al(null);
        } else {
            W<RealmString> entitlementIds = entryRequestOfferHistoryV2.getEntitlementIds();
            W<RealmString> w2 = new W<>();
            entryRequestOfferHistoryV3.Al(w2);
            int i9 = i + 1;
            int size2 = entitlementIds.size();
            for (int i10 = 0; i10 < size2; i10++) {
                w2.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.dn(entitlementIds.get(i10), i9, i2, map));
            }
        }
        entryRequestOfferHistoryV3.u5(entryRequestOfferHistoryV2.getOpenAt());
        entryRequestOfferHistoryV3.i6(entryRequestOfferHistoryV2.getCurtainAt());
        if (i == i2) {
            entryRequestOfferHistoryV3.rb(null);
        } else {
            W<RealmString> ticketNos = entryRequestOfferHistoryV2.getTicketNos();
            W<RealmString> w3 = new W<>();
            entryRequestOfferHistoryV3.rb(w3);
            int i11 = i + 1;
            int size3 = ticketNos.size();
            for (int i12 = 0; i12 < size3; i12++) {
                w3.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.dn(ticketNos.get(i12), i11, i2, map));
            }
        }
        if (i == i2) {
            entryRequestOfferHistoryV3.Y7(null);
        } else {
            W<RealmString> encryptTicketNos = entryRequestOfferHistoryV2.getEncryptTicketNos();
            W<RealmString> w8 = new W<>();
            entryRequestOfferHistoryV3.Y7(w8);
            int i13 = i + 1;
            int size4 = encryptTicketNos.size();
            for (int i14 = 0; i14 < size4; i14++) {
                w8.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.dn(encryptTicketNos.get(i14), i13, i2, map));
            }
        }
        if (i == i2) {
            entryRequestOfferHistoryV3.bd(null);
        } else {
            W<EntryRequestOfferHistoryTicketInfo> ticketInfoList = entryRequestOfferHistoryV2.getTicketInfoList();
            W<EntryRequestOfferHistoryTicketInfo> w9 = new W<>();
            entryRequestOfferHistoryV3.bd(w9);
            int i15 = i + 1;
            int size5 = ticketInfoList.size();
            for (int i16 = 0; i16 < size5; i16++) {
                w9.add(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferHistoryTicketInfoRealmProxy.en(ticketInfoList.get(i16), i15, i2, map));
            }
        }
        entryRequestOfferHistoryV3.K0(entryRequestOfferHistoryV2.getImageUrl());
        entryRequestOfferHistoryV3.K2(entryRequestOfferHistoryV2.getShowSeatTypeValue());
        entryRequestOfferHistoryV3.g3(entryRequestOfferHistoryV2.getSeatAmount());
        entryRequestOfferHistoryV3.u3(entryRequestOfferHistoryV2.getTicketUseSeatAmount());
        entryRequestOfferHistoryV3.G3(entryRequestOfferHistoryV2.getAdditionalSeatAmount());
        entryRequestOfferHistoryV3.A9(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityMasterRealmProxy.Gn(entryRequestOfferHistoryV2.getEntryRequestFacility(), i + 1, i2, map));
        return entryRequestOfferHistoryV3;
    }

    private static OsObjectSchemaInfo Tn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "EntryRequestOfferHistoryV2", false, 21, 0);
        RealmFieldType realmFieldType = RealmFieldType.INTEGER;
        bVar.b("", "showId", realmFieldType, false, false, true);
        RealmFieldType realmFieldType2 = RealmFieldType.STRING;
        bVar.b("", "parkTypeValue", realmFieldType2, false, false, false);
        bVar.b("", "stageId", realmFieldType2, false, false, false);
        bVar.b("", "stageNumber", realmFieldType2, false, false, false);
        bVar.b("", "areaId", realmFieldType2, false, false, false);
        bVar.b("", "offerId", realmFieldType2, false, false, false);
        bVar.b("", "result", realmFieldType2, false, false, false);
        bVar.b("", "seatBlockName", realmFieldType2, false, false, false);
        RealmFieldType realmFieldType3 = RealmFieldType.LIST;
        bVar.a("", "seats", realmFieldType3, "RealmString");
        bVar.a("", "entitlementIds", realmFieldType3, "RealmString");
        RealmFieldType realmFieldType4 = RealmFieldType.DATE;
        bVar.b("", "openAt", realmFieldType4, false, false, false);
        bVar.b("", "curtainAt", realmFieldType4, false, false, false);
        bVar.a("", "ticketNos", realmFieldType3, "RealmString");
        bVar.a("", "encryptTicketNos", realmFieldType3, "RealmString");
        bVar.a("", "ticketInfoList", realmFieldType3, "EntryRequestOfferHistoryTicketInfo");
        bVar.b("", "imageUrl", realmFieldType2, false, false, false);
        bVar.b("", "showSeatTypeValue", realmFieldType2, false, false, false);
        bVar.b("", "seatAmount", realmFieldType, false, false, false);
        bVar.b("", "ticketUseSeatAmount", realmFieldType, false, false, false);
        bVar.b("", "additionalSeatAmount", realmFieldType, false, false, false);
        bVar.a("", "entryRequestFacility", RealmFieldType.OBJECT, "EntryRequestFacilityMaster");
        return bVar.d();
    }

    public static OsObjectSchemaInfo Un() {
        return C;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Vn(M m, EntryRequestOfferHistoryV2 entryRequestOfferHistoryV2, Map<Z, Long> map) {
        if ((entryRequestOfferHistoryV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entryRequestOfferHistoryV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entryRequestOfferHistoryV2;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(EntryRequestOfferHistoryV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntryRequestOfferHistoryV2.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(entryRequestOfferHistoryV2, Long.valueOf(jCreateRow));
        Table.nativeSetLong(nativePtr, aVar.e, jCreateRow, entryRequestOfferHistoryV2.getShowId(), false);
        String parkTypeValue = entryRequestOfferHistoryV2.getParkTypeValue();
        if (parkTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, parkTypeValue, false);
        }
        String stageId = entryRequestOfferHistoryV2.getStageId();
        if (stageId != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, stageId, false);
        }
        String stageNumber = entryRequestOfferHistoryV2.getStageNumber();
        if (stageNumber != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, stageNumber, false);
        }
        String areaId = entryRequestOfferHistoryV2.getAreaId();
        if (areaId != null) {
            Table.nativeSetString(nativePtr, aVar.i, jCreateRow, areaId, false);
        }
        String offerId = entryRequestOfferHistoryV2.getOfferId();
        if (offerId != null) {
            Table.nativeSetString(nativePtr, aVar.j, jCreateRow, offerId, false);
        }
        String result = entryRequestOfferHistoryV2.getResult();
        if (result != null) {
            Table.nativeSetString(nativePtr, aVar.k, jCreateRow, result, false);
        }
        String seatBlockName = entryRequestOfferHistoryV2.getSeatBlockName();
        if (seatBlockName != null) {
            Table.nativeSetString(nativePtr, aVar.l, jCreateRow, seatBlockName, false);
        }
        W<RealmString> seats = entryRequestOfferHistoryV2.getSeats();
        if (seats != null) {
            OsList osList = new OsList(tableN1.v(jCreateRow), aVar.m);
            for (RealmString realmString : seats) {
                Long lValueOf = map.get(realmString);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.gn(m, realmString, map));
                }
                osList.k(lValueOf.longValue());
            }
        }
        W<RealmString> entitlementIds = entryRequestOfferHistoryV2.getEntitlementIds();
        if (entitlementIds != null) {
            OsList osList2 = new OsList(tableN1.v(jCreateRow), aVar.n);
            for (RealmString realmString2 : entitlementIds) {
                Long lValueOf2 = map.get(realmString2);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.gn(m, realmString2, map));
                }
                osList2.k(lValueOf2.longValue());
            }
        }
        Date openAt = entryRequestOfferHistoryV2.getOpenAt();
        if (openAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.o, jCreateRow, openAt.getTime(), false);
        }
        Date curtainAt = entryRequestOfferHistoryV2.getCurtainAt();
        if (curtainAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.p, jCreateRow, curtainAt.getTime(), false);
        }
        W<RealmString> ticketNos = entryRequestOfferHistoryV2.getTicketNos();
        if (ticketNos != null) {
            OsList osList3 = new OsList(tableN1.v(jCreateRow), aVar.q);
            for (RealmString realmString3 : ticketNos) {
                Long lValueOf3 = map.get(realmString3);
                if (lValueOf3 == null) {
                    lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.gn(m, realmString3, map));
                }
                osList3.k(lValueOf3.longValue());
            }
        }
        W<RealmString> encryptTicketNos = entryRequestOfferHistoryV2.getEncryptTicketNos();
        if (encryptTicketNos != null) {
            OsList osList4 = new OsList(tableN1.v(jCreateRow), aVar.r);
            for (RealmString realmString4 : encryptTicketNos) {
                Long lValueOf4 = map.get(realmString4);
                if (lValueOf4 == null) {
                    lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.gn(m, realmString4, map));
                }
                osList4.k(lValueOf4.longValue());
            }
        }
        W<EntryRequestOfferHistoryTicketInfo> ticketInfoList = entryRequestOfferHistoryV2.getTicketInfoList();
        if (ticketInfoList != null) {
            OsList osList5 = new OsList(tableN1.v(jCreateRow), aVar.s);
            for (EntryRequestOfferHistoryTicketInfo entryRequestOfferHistoryTicketInfo : ticketInfoList) {
                Long lValueOf5 = map.get(entryRequestOfferHistoryTicketInfo);
                if (lValueOf5 == null) {
                    lValueOf5 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferHistoryTicketInfoRealmProxy.hn(m, entryRequestOfferHistoryTicketInfo, map));
                }
                osList5.k(lValueOf5.longValue());
            }
        }
        String imageUrl = entryRequestOfferHistoryV2.getImageUrl();
        if (imageUrl != null) {
            Table.nativeSetString(nativePtr, aVar.t, jCreateRow, imageUrl, false);
        }
        String showSeatTypeValue = entryRequestOfferHistoryV2.getShowSeatTypeValue();
        if (showSeatTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.u, jCreateRow, showSeatTypeValue, false);
        }
        Integer seatAmount = entryRequestOfferHistoryV2.getSeatAmount();
        if (seatAmount != null) {
            Table.nativeSetLong(nativePtr, aVar.v, jCreateRow, seatAmount.longValue(), false);
        }
        Integer ticketUseSeatAmount = entryRequestOfferHistoryV2.getTicketUseSeatAmount();
        if (ticketUseSeatAmount != null) {
            Table.nativeSetLong(nativePtr, aVar.w, jCreateRow, ticketUseSeatAmount.longValue(), false);
        }
        Integer additionalSeatAmount = entryRequestOfferHistoryV2.getAdditionalSeatAmount();
        if (additionalSeatAmount != null) {
            Table.nativeSetLong(nativePtr, aVar.x, jCreateRow, additionalSeatAmount.longValue(), false);
        }
        EntryRequestFacilityMaster entryRequestFacility = entryRequestOfferHistoryV2.getEntryRequestFacility();
        if (entryRequestFacility != null) {
            Long lValueOf6 = map.get(entryRequestFacility);
            if (lValueOf6 == null) {
                lValueOf6 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityMasterRealmProxy.Jn(m, entryRequestFacility, map));
            }
            Table.nativeSetLink(nativePtr, aVar.y, jCreateRow, lValueOf6.longValue(), false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Wn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(EntryRequestOfferHistoryV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntryRequestOfferHistoryV2.class);
        while (it.hasNext()) {
            EntryRequestOfferHistoryV2 entryRequestOfferHistoryV2 = (EntryRequestOfferHistoryV2) it.next();
            if (!map.containsKey(entryRequestOfferHistoryV2)) {
                if ((entryRequestOfferHistoryV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entryRequestOfferHistoryV2)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) entryRequestOfferHistoryV2;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(entryRequestOfferHistoryV2, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(entryRequestOfferHistoryV2, Long.valueOf(jCreateRow));
                Table.nativeSetLong(nativePtr, aVar.e, jCreateRow, entryRequestOfferHistoryV2.getShowId(), false);
                String parkTypeValue = entryRequestOfferHistoryV2.getParkTypeValue();
                if (parkTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, parkTypeValue, false);
                }
                String stageId = entryRequestOfferHistoryV2.getStageId();
                if (stageId != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, stageId, false);
                }
                String stageNumber = entryRequestOfferHistoryV2.getStageNumber();
                if (stageNumber != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, stageNumber, false);
                }
                String areaId = entryRequestOfferHistoryV2.getAreaId();
                if (areaId != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jCreateRow, areaId, false);
                }
                String offerId = entryRequestOfferHistoryV2.getOfferId();
                if (offerId != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jCreateRow, offerId, false);
                }
                String result = entryRequestOfferHistoryV2.getResult();
                if (result != null) {
                    Table.nativeSetString(nativePtr, aVar.k, jCreateRow, result, false);
                }
                String seatBlockName = entryRequestOfferHistoryV2.getSeatBlockName();
                if (seatBlockName != null) {
                    Table.nativeSetString(nativePtr, aVar.l, jCreateRow, seatBlockName, false);
                }
                W<RealmString> seats = entryRequestOfferHistoryV2.getSeats();
                if (seats != null) {
                    OsList osList = new OsList(tableN1.v(jCreateRow), aVar.m);
                    for (RealmString realmString : seats) {
                        Long lValueOf = map.get(realmString);
                        if (lValueOf == null) {
                            lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.gn(m, realmString, map));
                        }
                        osList.k(lValueOf.longValue());
                    }
                }
                W<RealmString> entitlementIds = entryRequestOfferHistoryV2.getEntitlementIds();
                if (entitlementIds != null) {
                    OsList osList2 = new OsList(tableN1.v(jCreateRow), aVar.n);
                    for (RealmString realmString2 : entitlementIds) {
                        Long lValueOf2 = map.get(realmString2);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.gn(m, realmString2, map));
                        }
                        osList2.k(lValueOf2.longValue());
                    }
                }
                Date openAt = entryRequestOfferHistoryV2.getOpenAt();
                if (openAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.o, jCreateRow, openAt.getTime(), false);
                }
                Date curtainAt = entryRequestOfferHistoryV2.getCurtainAt();
                if (curtainAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.p, jCreateRow, curtainAt.getTime(), false);
                }
                W<RealmString> ticketNos = entryRequestOfferHistoryV2.getTicketNos();
                if (ticketNos != null) {
                    OsList osList3 = new OsList(tableN1.v(jCreateRow), aVar.q);
                    for (RealmString realmString3 : ticketNos) {
                        Long lValueOf3 = map.get(realmString3);
                        if (lValueOf3 == null) {
                            lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.gn(m, realmString3, map));
                        }
                        osList3.k(lValueOf3.longValue());
                    }
                }
                W<RealmString> encryptTicketNos = entryRequestOfferHistoryV2.getEncryptTicketNos();
                if (encryptTicketNos != null) {
                    OsList osList4 = new OsList(tableN1.v(jCreateRow), aVar.r);
                    for (RealmString realmString4 : encryptTicketNos) {
                        Long lValueOf4 = map.get(realmString4);
                        if (lValueOf4 == null) {
                            lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.gn(m, realmString4, map));
                        }
                        osList4.k(lValueOf4.longValue());
                    }
                }
                W<EntryRequestOfferHistoryTicketInfo> ticketInfoList = entryRequestOfferHistoryV2.getTicketInfoList();
                if (ticketInfoList != null) {
                    OsList osList5 = new OsList(tableN1.v(jCreateRow), aVar.s);
                    for (EntryRequestOfferHistoryTicketInfo entryRequestOfferHistoryTicketInfo : ticketInfoList) {
                        Long lValueOf5 = map.get(entryRequestOfferHistoryTicketInfo);
                        if (lValueOf5 == null) {
                            lValueOf5 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferHistoryTicketInfoRealmProxy.hn(m, entryRequestOfferHistoryTicketInfo, map));
                        }
                        osList5.k(lValueOf5.longValue());
                    }
                }
                String imageUrl = entryRequestOfferHistoryV2.getImageUrl();
                if (imageUrl != null) {
                    Table.nativeSetString(nativePtr, aVar.t, jCreateRow, imageUrl, false);
                }
                String showSeatTypeValue = entryRequestOfferHistoryV2.getShowSeatTypeValue();
                if (showSeatTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.u, jCreateRow, showSeatTypeValue, false);
                }
                Integer seatAmount = entryRequestOfferHistoryV2.getSeatAmount();
                if (seatAmount != null) {
                    Table.nativeSetLong(nativePtr, aVar.v, jCreateRow, seatAmount.longValue(), false);
                }
                Integer ticketUseSeatAmount = entryRequestOfferHistoryV2.getTicketUseSeatAmount();
                if (ticketUseSeatAmount != null) {
                    Table.nativeSetLong(nativePtr, aVar.w, jCreateRow, ticketUseSeatAmount.longValue(), false);
                }
                Integer additionalSeatAmount = entryRequestOfferHistoryV2.getAdditionalSeatAmount();
                if (additionalSeatAmount != null) {
                    Table.nativeSetLong(nativePtr, aVar.x, jCreateRow, additionalSeatAmount.longValue(), false);
                }
                EntryRequestFacilityMaster entryRequestFacility = entryRequestOfferHistoryV2.getEntryRequestFacility();
                if (entryRequestFacility != null) {
                    Long lValueOf6 = map.get(entryRequestFacility);
                    if (lValueOf6 == null) {
                        lValueOf6 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityMasterRealmProxy.Jn(m, entryRequestFacility, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.y, jCreateRow, lValueOf6.longValue(), false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Xn(M m, EntryRequestOfferHistoryV2 entryRequestOfferHistoryV2, Map<Z, Long> map) {
        long j;
        long j2;
        long j3;
        long j4;
        if ((entryRequestOfferHistoryV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entryRequestOfferHistoryV2)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entryRequestOfferHistoryV2;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(EntryRequestOfferHistoryV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntryRequestOfferHistoryV2.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(entryRequestOfferHistoryV2, Long.valueOf(jCreateRow));
        Table.nativeSetLong(nativePtr, aVar.e, jCreateRow, entryRequestOfferHistoryV2.getShowId(), false);
        String parkTypeValue = entryRequestOfferHistoryV2.getParkTypeValue();
        if (parkTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, parkTypeValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        String stageId = entryRequestOfferHistoryV2.getStageId();
        if (stageId != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, stageId, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        }
        String stageNumber = entryRequestOfferHistoryV2.getStageNumber();
        if (stageNumber != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, stageNumber, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
        }
        String areaId = entryRequestOfferHistoryV2.getAreaId();
        if (areaId != null) {
            Table.nativeSetString(nativePtr, aVar.i, jCreateRow, areaId, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
        }
        String offerId = entryRequestOfferHistoryV2.getOfferId();
        if (offerId != null) {
            Table.nativeSetString(nativePtr, aVar.j, jCreateRow, offerId, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.j, jCreateRow, false);
        }
        String result = entryRequestOfferHistoryV2.getResult();
        if (result != null) {
            Table.nativeSetString(nativePtr, aVar.k, jCreateRow, result, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.k, jCreateRow, false);
        }
        String seatBlockName = entryRequestOfferHistoryV2.getSeatBlockName();
        if (seatBlockName != null) {
            Table.nativeSetString(nativePtr, aVar.l, jCreateRow, seatBlockName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.l, jCreateRow, false);
        }
        OsList osList = new OsList(tableN1.v(jCreateRow), aVar.m);
        W<RealmString> seats = entryRequestOfferHistoryV2.getSeats();
        if (seats == null || seats.size() != osList.Y()) {
            j = nativePtr;
            osList.K();
            if (seats != null) {
                for (RealmString realmString : seats) {
                    Long lValueOf = map.get(realmString);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString, map));
                    }
                    osList.k(lValueOf.longValue());
                }
            }
        } else {
            int size = seats.size();
            int i = 0;
            while (i < size) {
                RealmString realmString2 = seats.get(i);
                Long lValueOf2 = map.get(realmString2);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString2, map));
                }
                osList.V(i, lValueOf2.longValue());
                i++;
                nativePtr = nativePtr;
            }
            j = nativePtr;
        }
        OsList osList2 = new OsList(tableN1.v(jCreateRow), aVar.n);
        W<RealmString> entitlementIds = entryRequestOfferHistoryV2.getEntitlementIds();
        if (entitlementIds == null || entitlementIds.size() != osList2.Y()) {
            osList2.K();
            if (entitlementIds != null) {
                for (RealmString realmString3 : entitlementIds) {
                    Long lValueOf3 = map.get(realmString3);
                    if (lValueOf3 == null) {
                        lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString3, map));
                    }
                    osList2.k(lValueOf3.longValue());
                }
            }
        } else {
            int size2 = entitlementIds.size();
            for (int i2 = 0; i2 < size2; i2++) {
                RealmString realmString4 = entitlementIds.get(i2);
                Long lValueOf4 = map.get(realmString4);
                if (lValueOf4 == null) {
                    lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString4, map));
                }
                osList2.V(i2, lValueOf4.longValue());
            }
        }
        Date openAt = entryRequestOfferHistoryV2.getOpenAt();
        if (openAt != null) {
            long j9 = aVar.o;
            long time = openAt.getTime();
            j2 = j;
            Table.nativeSetTimestamp(j2, j9, jCreateRow, time, false);
        } else {
            j2 = j;
            Table.nativeSetNull(j2, aVar.o, jCreateRow, false);
        }
        Date curtainAt = entryRequestOfferHistoryV2.getCurtainAt();
        if (curtainAt != null) {
            Table.nativeSetTimestamp(j2, aVar.p, jCreateRow, curtainAt.getTime(), false);
        } else {
            Table.nativeSetNull(j2, aVar.p, jCreateRow, false);
        }
        OsList osList3 = new OsList(tableN1.v(jCreateRow), aVar.q);
        W<RealmString> ticketNos = entryRequestOfferHistoryV2.getTicketNos();
        if (ticketNos == null || ticketNos.size() != osList3.Y()) {
            j3 = j2;
            osList3.K();
            if (ticketNos != null) {
                for (RealmString realmString5 : ticketNos) {
                    Long lValueOf5 = map.get(realmString5);
                    if (lValueOf5 == null) {
                        lValueOf5 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString5, map));
                    }
                    osList3.k(lValueOf5.longValue());
                }
            }
        } else {
            int size3 = ticketNos.size();
            int i3 = 0;
            while (i3 < size3) {
                RealmString realmString6 = ticketNos.get(i3);
                Long lValueOf6 = map.get(realmString6);
                if (lValueOf6 == null) {
                    lValueOf6 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString6, map));
                }
                osList3.V(i3, lValueOf6.longValue());
                i3++;
                j2 = j2;
            }
            j3 = j2;
        }
        OsList osList4 = new OsList(tableN1.v(jCreateRow), aVar.r);
        W<RealmString> encryptTicketNos = entryRequestOfferHistoryV2.getEncryptTicketNos();
        if (encryptTicketNos == null || encryptTicketNos.size() != osList4.Y()) {
            osList4.K();
            if (encryptTicketNos != null) {
                for (RealmString realmString7 : encryptTicketNos) {
                    Long lValueOf7 = map.get(realmString7);
                    if (lValueOf7 == null) {
                        lValueOf7 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString7, map));
                    }
                    osList4.k(lValueOf7.longValue());
                }
            }
        } else {
            int size4 = encryptTicketNos.size();
            for (int i4 = 0; i4 < size4; i4++) {
                RealmString realmString8 = encryptTicketNos.get(i4);
                Long lValueOf8 = map.get(realmString8);
                if (lValueOf8 == null) {
                    lValueOf8 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString8, map));
                }
                osList4.V(i4, lValueOf8.longValue());
            }
        }
        OsList osList5 = new OsList(tableN1.v(jCreateRow), aVar.s);
        W<EntryRequestOfferHistoryTicketInfo> ticketInfoList = entryRequestOfferHistoryV2.getTicketInfoList();
        if (ticketInfoList == null || ticketInfoList.size() != osList5.Y()) {
            osList5.K();
            if (ticketInfoList != null) {
                for (EntryRequestOfferHistoryTicketInfo entryRequestOfferHistoryTicketInfo : ticketInfoList) {
                    Long lValueOf9 = map.get(entryRequestOfferHistoryTicketInfo);
                    if (lValueOf9 == null) {
                        lValueOf9 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferHistoryTicketInfoRealmProxy.jn(m, entryRequestOfferHistoryTicketInfo, map));
                    }
                    osList5.k(lValueOf9.longValue());
                }
            }
        } else {
            int size5 = ticketInfoList.size();
            for (int i9 = 0; i9 < size5; i9++) {
                EntryRequestOfferHistoryTicketInfo entryRequestOfferHistoryTicketInfo2 = ticketInfoList.get(i9);
                Long lValueOf10 = map.get(entryRequestOfferHistoryTicketInfo2);
                if (lValueOf10 == null) {
                    lValueOf10 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferHistoryTicketInfoRealmProxy.jn(m, entryRequestOfferHistoryTicketInfo2, map));
                }
                osList5.V(i9, lValueOf10.longValue());
            }
        }
        String imageUrl = entryRequestOfferHistoryV2.getImageUrl();
        if (imageUrl != null) {
            j4 = j3;
            Table.nativeSetString(j4, aVar.t, jCreateRow, imageUrl, false);
        } else {
            j4 = j3;
            Table.nativeSetNull(j4, aVar.t, jCreateRow, false);
        }
        String showSeatTypeValue = entryRequestOfferHistoryV2.getShowSeatTypeValue();
        if (showSeatTypeValue != null) {
            Table.nativeSetString(j4, aVar.u, jCreateRow, showSeatTypeValue, false);
        } else {
            Table.nativeSetNull(j4, aVar.u, jCreateRow, false);
        }
        Integer seatAmount = entryRequestOfferHistoryV2.getSeatAmount();
        if (seatAmount != null) {
            Table.nativeSetLong(j4, aVar.v, jCreateRow, seatAmount.longValue(), false);
        } else {
            Table.nativeSetNull(j4, aVar.v, jCreateRow, false);
        }
        Integer ticketUseSeatAmount = entryRequestOfferHistoryV2.getTicketUseSeatAmount();
        if (ticketUseSeatAmount != null) {
            Table.nativeSetLong(j4, aVar.w, jCreateRow, ticketUseSeatAmount.longValue(), false);
        } else {
            Table.nativeSetNull(j4, aVar.w, jCreateRow, false);
        }
        Integer additionalSeatAmount = entryRequestOfferHistoryV2.getAdditionalSeatAmount();
        if (additionalSeatAmount != null) {
            Table.nativeSetLong(j4, aVar.x, jCreateRow, additionalSeatAmount.longValue(), false);
        } else {
            Table.nativeSetNull(j4, aVar.x, jCreateRow, false);
        }
        EntryRequestFacilityMaster entryRequestFacility = entryRequestOfferHistoryV2.getEntryRequestFacility();
        if (entryRequestFacility == null) {
            Table.nativeNullifyLink(j4, aVar.y, jCreateRow);
            return jCreateRow;
        }
        Long lValueOf11 = map.get(entryRequestFacility);
        if (lValueOf11 == null) {
            lValueOf11 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityMasterRealmProxy.Ln(m, entryRequestFacility, map));
        }
        Table.nativeSetLink(j4, aVar.y, jCreateRow, lValueOf11.longValue(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Yn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        long j;
        long j2;
        long j3;
        Table tableN1 = m.n1(EntryRequestOfferHistoryV2.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntryRequestOfferHistoryV2.class);
        while (it.hasNext()) {
            EntryRequestOfferHistoryV2 entryRequestOfferHistoryV2 = (EntryRequestOfferHistoryV2) it.next();
            if (!map.containsKey(entryRequestOfferHistoryV2)) {
                if ((entryRequestOfferHistoryV2 instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entryRequestOfferHistoryV2)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) entryRequestOfferHistoryV2;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(entryRequestOfferHistoryV2, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(entryRequestOfferHistoryV2, Long.valueOf(jCreateRow));
                Table.nativeSetLong(nativePtr, aVar.e, jCreateRow, entryRequestOfferHistoryV2.getShowId(), false);
                String parkTypeValue = entryRequestOfferHistoryV2.getParkTypeValue();
                if (parkTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, parkTypeValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                String stageId = entryRequestOfferHistoryV2.getStageId();
                if (stageId != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, stageId, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
                String stageNumber = entryRequestOfferHistoryV2.getStageNumber();
                if (stageNumber != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, stageNumber, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
                }
                String areaId = entryRequestOfferHistoryV2.getAreaId();
                if (areaId != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jCreateRow, areaId, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
                }
                String offerId = entryRequestOfferHistoryV2.getOfferId();
                if (offerId != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jCreateRow, offerId, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.j, jCreateRow, false);
                }
                String result = entryRequestOfferHistoryV2.getResult();
                if (result != null) {
                    Table.nativeSetString(nativePtr, aVar.k, jCreateRow, result, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.k, jCreateRow, false);
                }
                String seatBlockName = entryRequestOfferHistoryV2.getSeatBlockName();
                if (seatBlockName != null) {
                    Table.nativeSetString(nativePtr, aVar.l, jCreateRow, seatBlockName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.l, jCreateRow, false);
                }
                OsList osList = new OsList(tableN1.v(jCreateRow), aVar.m);
                W<RealmString> seats = entryRequestOfferHistoryV2.getSeats();
                if (seats == null || seats.size() != osList.Y()) {
                    j = nativePtr;
                    osList.K();
                    if (seats != null) {
                        for (RealmString realmString : seats) {
                            Long lValueOf = map.get(realmString);
                            if (lValueOf == null) {
                                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString, map));
                            }
                            osList.k(lValueOf.longValue());
                        }
                    }
                } else {
                    int size = seats.size();
                    int i = 0;
                    while (i < size) {
                        RealmString realmString2 = seats.get(i);
                        Long lValueOf2 = map.get(realmString2);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString2, map));
                        }
                        osList.V(i, lValueOf2.longValue());
                        i++;
                        nativePtr = nativePtr;
                    }
                    j = nativePtr;
                }
                OsList osList2 = new OsList(tableN1.v(jCreateRow), aVar.n);
                W<RealmString> entitlementIds = entryRequestOfferHistoryV2.getEntitlementIds();
                if (entitlementIds == null || entitlementIds.size() != osList2.Y()) {
                    osList2.K();
                    if (entitlementIds != null) {
                        for (RealmString realmString3 : entitlementIds) {
                            Long lValueOf3 = map.get(realmString3);
                            if (lValueOf3 == null) {
                                lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString3, map));
                            }
                            osList2.k(lValueOf3.longValue());
                        }
                    }
                } else {
                    int size2 = entitlementIds.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        RealmString realmString4 = entitlementIds.get(i2);
                        Long lValueOf4 = map.get(realmString4);
                        if (lValueOf4 == null) {
                            lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString4, map));
                        }
                        osList2.V(i2, lValueOf4.longValue());
                    }
                }
                Date openAt = entryRequestOfferHistoryV2.getOpenAt();
                if (openAt != null) {
                    long j4 = aVar.o;
                    long time = openAt.getTime();
                    j2 = j;
                    Table.nativeSetTimestamp(j2, j4, jCreateRow, time, false);
                } else {
                    j2 = j;
                    Table.nativeSetNull(j2, aVar.o, jCreateRow, false);
                }
                Date curtainAt = entryRequestOfferHistoryV2.getCurtainAt();
                if (curtainAt != null) {
                    Table.nativeSetTimestamp(j2, aVar.p, jCreateRow, curtainAt.getTime(), false);
                } else {
                    Table.nativeSetNull(j2, aVar.p, jCreateRow, false);
                }
                OsList osList3 = new OsList(tableN1.v(jCreateRow), aVar.q);
                W<RealmString> ticketNos = entryRequestOfferHistoryV2.getTicketNos();
                if (ticketNos == null || ticketNos.size() != osList3.Y()) {
                    j3 = j2;
                    osList3.K();
                    if (ticketNos != null) {
                        for (RealmString realmString5 : ticketNos) {
                            Long lValueOf5 = map.get(realmString5);
                            if (lValueOf5 == null) {
                                lValueOf5 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString5, map));
                            }
                            osList3.k(lValueOf5.longValue());
                        }
                    }
                } else {
                    int size3 = ticketNos.size();
                    int i3 = 0;
                    while (i3 < size3) {
                        RealmString realmString6 = ticketNos.get(i3);
                        Long lValueOf6 = map.get(realmString6);
                        if (lValueOf6 == null) {
                            lValueOf6 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString6, map));
                        }
                        osList3.V(i3, lValueOf6.longValue());
                        i3++;
                        j2 = j2;
                    }
                    j3 = j2;
                }
                OsList osList4 = new OsList(tableN1.v(jCreateRow), aVar.r);
                W<RealmString> encryptTicketNos = entryRequestOfferHistoryV2.getEncryptTicketNos();
                if (encryptTicketNos == null || encryptTicketNos.size() != osList4.Y()) {
                    osList4.K();
                    if (encryptTicketNos != null) {
                        for (RealmString realmString7 : encryptTicketNos) {
                            Long lValueOf7 = map.get(realmString7);
                            if (lValueOf7 == null) {
                                lValueOf7 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString7, map));
                            }
                            osList4.k(lValueOf7.longValue());
                        }
                    }
                } else {
                    int size4 = encryptTicketNos.size();
                    for (int i4 = 0; i4 < size4; i4++) {
                        RealmString realmString8 = encryptTicketNos.get(i4);
                        Long lValueOf8 = map.get(realmString8);
                        if (lValueOf8 == null) {
                            lValueOf8 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString8, map));
                        }
                        osList4.V(i4, lValueOf8.longValue());
                    }
                }
                OsList osList5 = new OsList(tableN1.v(jCreateRow), aVar.s);
                W<EntryRequestOfferHistoryTicketInfo> ticketInfoList = entryRequestOfferHistoryV2.getTicketInfoList();
                if (ticketInfoList == null || ticketInfoList.size() != osList5.Y()) {
                    osList5.K();
                    if (ticketInfoList != null) {
                        for (EntryRequestOfferHistoryTicketInfo entryRequestOfferHistoryTicketInfo : ticketInfoList) {
                            Long lValueOf9 = map.get(entryRequestOfferHistoryTicketInfo);
                            if (lValueOf9 == null) {
                                lValueOf9 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferHistoryTicketInfoRealmProxy.jn(m, entryRequestOfferHistoryTicketInfo, map));
                            }
                            osList5.k(lValueOf9.longValue());
                        }
                    }
                } else {
                    int i9 = 0;
                    for (int size5 = ticketInfoList.size(); i9 < size5; size5 = size5) {
                        EntryRequestOfferHistoryTicketInfo entryRequestOfferHistoryTicketInfo2 = ticketInfoList.get(i9);
                        Long lValueOf10 = map.get(entryRequestOfferHistoryTicketInfo2);
                        if (lValueOf10 == null) {
                            lValueOf10 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferHistoryTicketInfoRealmProxy.jn(m, entryRequestOfferHistoryTicketInfo2, map));
                        }
                        osList5.V(i9, lValueOf10.longValue());
                        i9++;
                        ticketInfoList = ticketInfoList;
                    }
                }
                String imageUrl = entryRequestOfferHistoryV2.getImageUrl();
                if (imageUrl != null) {
                    nativePtr = j3;
                    Table.nativeSetString(nativePtr, aVar.t, jCreateRow, imageUrl, false);
                } else {
                    nativePtr = j3;
                    Table.nativeSetNull(nativePtr, aVar.t, jCreateRow, false);
                }
                String showSeatTypeValue = entryRequestOfferHistoryV2.getShowSeatTypeValue();
                if (showSeatTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.u, jCreateRow, showSeatTypeValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.u, jCreateRow, false);
                }
                Integer seatAmount = entryRequestOfferHistoryV2.getSeatAmount();
                if (seatAmount != null) {
                    Table.nativeSetLong(nativePtr, aVar.v, jCreateRow, seatAmount.longValue(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.v, jCreateRow, false);
                }
                Integer ticketUseSeatAmount = entryRequestOfferHistoryV2.getTicketUseSeatAmount();
                if (ticketUseSeatAmount != null) {
                    Table.nativeSetLong(nativePtr, aVar.w, jCreateRow, ticketUseSeatAmount.longValue(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.w, jCreateRow, false);
                }
                Integer additionalSeatAmount = entryRequestOfferHistoryV2.getAdditionalSeatAmount();
                if (additionalSeatAmount != null) {
                    Table.nativeSetLong(nativePtr, aVar.x, jCreateRow, additionalSeatAmount.longValue(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.x, jCreateRow, false);
                }
                EntryRequestFacilityMaster entryRequestFacility = entryRequestOfferHistoryV2.getEntryRequestFacility();
                if (entryRequestFacility != null) {
                    Long lValueOf11 = map.get(entryRequestFacility);
                    if (lValueOf11 == null) {
                        lValueOf11 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_EntryRequestFacilityMasterRealmProxy.Ln(m, entryRequestFacility, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.y, jCreateRow, lValueOf11.longValue(), false);
                } else {
                    Table.nativeNullifyLink(nativePtr, aVar.y, jCreateRow);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferHistoryV2RealmProxy Zn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(EntryRequestOfferHistoryV2.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferHistoryV2RealmProxy jp_tokyodisneyresort_portalapp_domain_data_entryrequestofferhistoryv2realmproxy = new jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferHistoryV2RealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_entryrequestofferhistoryv2realmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryV2, io.realm.U1
    /* JADX INFO: renamed from: A0 */
    public String getImageUrl() {
        this.w.e().i();
        return this.w.f().O(this.v.t);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryV2, io.realm.U1
    public void A9(EntryRequestFacilityMaster entryRequestFacilityMaster) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.w.e();
        if (!this.w.g()) {
            this.w.e().i();
            if (entryRequestFacilityMaster == 0) {
                this.w.f().J(this.v.y);
                return;
            } else {
                this.w.b(entryRequestFacilityMaster);
                this.w.f().i(this.v.y, ((io.realm.internal.o) entryRequestFacilityMaster).wd().f().T());
                return;
            }
        }
        if (this.w.c()) {
            if (this.w.d().contains("entryRequestFacility")) {
                abstractC1490c0 = entryRequestFacilityMaster;
                return;
            }
            if (entryRequestFacilityMaster != 0) {
                boolean zWm = AbstractC1490c0.Wm(entryRequestFacilityMaster);
                abstractC1490c0 = entryRequestFacilityMaster;
                if (!zWm) {
                    abstractC1490c0 = (EntryRequestFacilityMaster) m.Z0(entryRequestFacilityMaster, new EnumC1610u[0]);
                }
            }
            io.realm.internal.q qVarF = this.w.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.v.y);
            } else {
                this.w.b(abstractC1490c0);
                qVarF.b().L(this.v.y, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryV2, io.realm.U1
    /* JADX INFO: renamed from: Ac */
    public W<RealmString> getTicketNos() {
        this.w.e().i();
        W<RealmString> w = this.z;
        if (w != null) {
            return w;
        }
        W<RealmString> w2 = new W<>(RealmString.class, this.w.f().G(this.v.q), this.w.e());
        this.z = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryV2, io.realm.U1
    public void Al(W<RealmString> w) {
        int i = 0;
        if (this.w.g()) {
            if (!this.w.c() || this.w.d().contains("entitlementIds")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.w.e();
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
        this.w.e().i();
        OsList osListG = this.w.f().G(this.v.n);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (RealmString) w.get(i);
                this.w.b(z);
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
            this.w.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryV2, io.realm.U1
    public void C3(String str) {
        if (!this.w.g()) {
            this.w.e().i();
            if (str == null) {
                this.w.f().n(this.v.l);
                return;
            } else {
                this.w.f().a(this.v.l, str);
                return;
            }
        }
        if (this.w.c()) {
            io.realm.internal.q qVarF = this.w.f();
            if (str == null) {
                qVarF.b().N(this.v.l, qVarF.T(), true);
            } else {
                qVarF.b().O(this.v.l, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryV2, io.realm.U1
    public void G3(Integer num) {
        if (!this.w.g()) {
            this.w.e().i();
            if (num == null) {
                this.w.f().n(this.v.x);
                return;
            } else {
                this.w.f().j(this.v.x, num.intValue());
                return;
            }
        }
        if (this.w.c()) {
            io.realm.internal.q qVarF = this.w.f();
            if (num == null) {
                qVarF.b().N(this.v.x, qVarF.T(), true);
            } else {
                qVarF.b().M(this.v.x, qVarF.T(), num.intValue(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryV2, io.realm.U1
    /* JADX INFO: renamed from: H3 */
    public String getSeatBlockName() {
        this.w.e().i();
        return this.w.f().O(this.v.l);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryV2, io.realm.U1
    /* JADX INFO: renamed from: H5 */
    public Date getCurtainAt() {
        this.w.e().i();
        if (this.w.f().k(this.v.p)) {
            return null;
        }
        return this.w.f().H(this.v.p);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryV2, io.realm.U1
    /* JADX INFO: renamed from: Ie */
    public W<RealmString> getEntitlementIds() {
        this.w.e().i();
        W<RealmString> w = this.y;
        if (w != null) {
            return w;
        }
        W<RealmString> w2 = new W<>(RealmString.class, this.w.f().G(this.v.n), this.w.e());
        this.y = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryV2, io.realm.U1
    /* JADX INFO: renamed from: J3 */
    public Integer getSeatAmount() {
        this.w.e().i();
        if (this.w.f().k(this.v.v)) {
            return null;
        }
        return Integer.valueOf((int) this.w.f().E(this.v.v));
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryV2, io.realm.U1
    public void K0(String str) {
        if (!this.w.g()) {
            this.w.e().i();
            if (str == null) {
                this.w.f().n(this.v.t);
                return;
            } else {
                this.w.f().a(this.v.t, str);
                return;
            }
        }
        if (this.w.c()) {
            io.realm.internal.q qVarF = this.w.f();
            if (str == null) {
                qVarF.b().N(this.v.t, qVarF.T(), true);
            } else {
                qVarF.b().O(this.v.t, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryV2, io.realm.U1
    public void K2(String str) {
        if (!this.w.g()) {
            this.w.e().i();
            if (str == null) {
                this.w.f().n(this.v.u);
                return;
            } else {
                this.w.f().a(this.v.u, str);
                return;
            }
        }
        if (this.w.c()) {
            io.realm.internal.q qVarF = this.w.f();
            if (str == null) {
                qVarF.b().N(this.v.u, qVarF.T(), true);
            } else {
                qVarF.b().O(this.v.u, qVarF.T(), str, true);
            }
        }
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.w != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.v = (a) dVar.c();
        J<EntryRequestOfferHistoryV2> j = new J<>(this);
        this.w = j;
        j.m(dVar.e());
        this.w.n(dVar.f());
        this.w.j(dVar.b());
        this.w.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryV2, io.realm.U1
    public void N4(String str) {
        if (!this.w.g()) {
            this.w.e().i();
            if (str == null) {
                this.w.f().n(this.v.g);
                return;
            } else {
                this.w.f().a(this.v.g, str);
                return;
            }
        }
        if (this.w.c()) {
            io.realm.internal.q qVarF = this.w.f();
            if (str == null) {
                qVarF.b().N(this.v.g, qVarF.T(), true);
            } else {
                qVarF.b().O(this.v.g, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryV2, io.realm.U1
    /* JADX INFO: renamed from: Oa */
    public String getAreaId() {
        this.w.e().i();
        return this.w.f().O(this.v.i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryV2, io.realm.U1
    /* JADX INFO: renamed from: T2 */
    public String getShowSeatTypeValue() {
        this.w.e().i();
        return this.w.f().O(this.v.u);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryV2, io.realm.U1
    /* JADX INFO: renamed from: T3 */
    public Integer getTicketUseSeatAmount() {
        this.w.e().i();
        if (this.w.f().k(this.v.w)) {
            return null;
        }
        return Integer.valueOf((int) this.w.f().E(this.v.w));
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryV2, io.realm.U1
    public void X0(String str) {
        if (!this.w.g()) {
            this.w.e().i();
            if (str == null) {
                this.w.f().n(this.v.j);
                return;
            } else {
                this.w.f().a(this.v.j, str);
                return;
            }
        }
        if (this.w.c()) {
            io.realm.internal.q qVarF = this.w.f();
            if (str == null) {
                qVarF.b().N(this.v.j, qVarF.T(), true);
            } else {
                qVarF.b().O(this.v.j, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryV2, io.realm.U1
    public void Y3(long j) {
        if (!this.w.g()) {
            this.w.e().i();
            this.w.f().j(this.v.e, j);
        } else if (this.w.c()) {
            io.realm.internal.q qVarF = this.w.f();
            qVarF.b().M(this.v.e, qVarF.T(), j, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryV2, io.realm.U1
    public void Y7(W<RealmString> w) {
        int i = 0;
        if (this.w.g()) {
            if (!this.w.c() || this.w.d().contains("encryptTicketNos")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.w.e();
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
        this.w.e().i();
        OsList osListG = this.w.f().G(this.v.r);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (RealmString) w.get(i);
                this.w.b(z);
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
            this.w.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryV2, io.realm.U1
    /* JADX INFO: renamed from: Yb */
    public String getStageNumber() {
        this.w.e().i();
        return this.w.f().O(this.v.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryV2, io.realm.U1
    /* JADX INFO: renamed from: b4 */
    public W<RealmString> getSeats() {
        this.w.e().i();
        W<RealmString> w = this.x;
        if (w != null) {
            return w;
        }
        W<RealmString> w2 = new W<>(RealmString.class, this.w.f().G(this.v.m), this.w.e());
        this.x = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryV2, io.realm.U1
    public void bd(W<EntryRequestOfferHistoryTicketInfo> w) {
        int i = 0;
        if (this.w.g()) {
            if (!this.w.c() || this.w.d().contains("ticketInfoList")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.w.e();
                W<EntryRequestOfferHistoryTicketInfo> w2 = new W<>();
                for (EntryRequestOfferHistoryTicketInfo entryRequestOfferHistoryTicketInfo : w) {
                    if (entryRequestOfferHistoryTicketInfo == null || AbstractC1490c0.Wm(entryRequestOfferHistoryTicketInfo)) {
                        w2.add(entryRequestOfferHistoryTicketInfo);
                    } else {
                        w2.add((EntryRequestOfferHistoryTicketInfo) m.Z0(entryRequestOfferHistoryTicketInfo, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.w.e().i();
        OsList osListG = this.w.f().G(this.v.s);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (EntryRequestOfferHistoryTicketInfo) w.get(i);
                this.w.b(z);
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
            Z z2 = (EntryRequestOfferHistoryTicketInfo) w.get(i);
            this.w.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryV2, io.realm.U1
    public void ci(String str) {
        if (!this.w.g()) {
            this.w.e().i();
            if (str == null) {
                this.w.f().n(this.v.h);
                return;
            } else {
                this.w.f().a(this.v.h, str);
                return;
            }
        }
        if (this.w.c()) {
            io.realm.internal.q qVarF = this.w.f();
            if (str == null) {
                qVarF.b().N(this.v.h, qVarF.T(), true);
            } else {
                qVarF.b().O(this.v.h, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryV2, io.realm.U1
    public void cj(String str) {
        if (!this.w.g()) {
            this.w.e().i();
            if (str == null) {
                this.w.f().n(this.v.i);
                return;
            } else {
                this.w.f().a(this.v.i, str);
                return;
            }
        }
        if (this.w.c()) {
            io.realm.internal.q qVarF = this.w.f();
            if (str == null) {
                qVarF.b().N(this.v.i, qVarF.T(), true);
            } else {
                qVarF.b().O(this.v.i, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryV2, io.realm.U1
    /* JADX INFO: renamed from: d3 */
    public String getResult() {
        this.w.e().i();
        return this.w.f().O(this.v.k);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryV2, io.realm.U1
    /* JADX INFO: renamed from: e4 */
    public Integer getAdditionalSeatAmount() {
        this.w.e().i();
        if (this.w.f().k(this.v.x)) {
            return null;
        }
        return Integer.valueOf((int) this.w.f().E(this.v.x));
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryV2, io.realm.U1
    public void g3(Integer num) {
        if (!this.w.g()) {
            this.w.e().i();
            if (num == null) {
                this.w.f().n(this.v.v);
                return;
            } else {
                this.w.f().j(this.v.v, num.intValue());
                return;
            }
        }
        if (this.w.c()) {
            io.realm.internal.q qVarF = this.w.f();
            if (num == null) {
                qVarF.b().N(this.v.v, qVarF.T(), true);
            } else {
                qVarF.b().M(this.v.v, qVarF.T(), num.intValue(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryV2, io.realm.U1
    /* JADX INFO: renamed from: gl */
    public EntryRequestFacilityMaster getEntryRequestFacility() {
        this.w.e().i();
        if (this.w.f().N(this.v.y)) {
            return null;
        }
        return (EntryRequestFacilityMaster) this.w.e().Q(EntryRequestFacilityMaster.class, this.w.f().q(this.v.y), false, Collections.EMPTY_LIST);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryV2, io.realm.U1
    /* JADX INFO: renamed from: hi */
    public W<RealmString> getEncryptTicketNos() {
        this.w.e().i();
        W<RealmString> w = this.A;
        if (w != null) {
            return w;
        }
        W<RealmString> w2 = new W<>(RealmString.class, this.w.f().G(this.v.r), this.w.e());
        this.A = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryV2, io.realm.U1
    /* JADX INFO: renamed from: hj */
    public W<EntryRequestOfferHistoryTicketInfo> getTicketInfoList() {
        this.w.e().i();
        W<EntryRequestOfferHistoryTicketInfo> w = this.B;
        if (w != null) {
            return w;
        }
        W<EntryRequestOfferHistoryTicketInfo> w2 = new W<>(EntryRequestOfferHistoryTicketInfo.class, this.w.f().G(this.v.s), this.w.e());
        this.B = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryV2, io.realm.U1
    public void i6(Date date) {
        if (!this.w.g()) {
            this.w.e().i();
            if (date == null) {
                this.w.f().n(this.v.p);
                return;
            } else {
                this.w.f().t(this.v.p, date);
                return;
            }
        }
        if (this.w.c()) {
            io.realm.internal.q qVarF = this.w.f();
            if (date == null) {
                qVarF.b().N(this.v.p, qVarF.T(), true);
            } else {
                qVarF.b().J(this.v.p, qVarF.T(), date, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryV2, io.realm.U1
    public void j3(String str) {
        if (!this.w.g()) {
            this.w.e().i();
            if (str == null) {
                this.w.f().n(this.v.k);
                return;
            } else {
                this.w.f().a(this.v.k, str);
                return;
            }
        }
        if (this.w.c()) {
            io.realm.internal.q qVarF = this.w.f();
            if (str == null) {
                qVarF.b().N(this.v.k, qVarF.T(), true);
            } else {
                qVarF.b().O(this.v.k, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryV2, io.realm.U1
    /* JADX INFO: renamed from: k */
    public String getParkTypeValue() {
        this.w.e().i();
        return this.w.f().O(this.v.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryV2, io.realm.U1
    /* JADX INFO: renamed from: k4 */
    public Date getOpenAt() {
        this.w.e().i();
        if (this.w.f().k(this.v.o)) {
            return null;
        }
        return this.w.f().H(this.v.o);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryV2, io.realm.U1
    public void l(String str) {
        if (!this.w.g()) {
            this.w.e().i();
            if (str == null) {
                this.w.f().n(this.v.f);
                return;
            } else {
                this.w.f().a(this.v.f, str);
                return;
            }
        }
        if (this.w.c()) {
            io.realm.internal.q qVarF = this.w.f();
            if (str == null) {
                qVarF.b().N(this.v.f, qVarF.T(), true);
            } else {
                qVarF.b().O(this.v.f, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryV2, io.realm.U1
    /* JADX INFO: renamed from: n3 */
    public long getShowId() {
        this.w.e().i();
        return this.w.f().E(this.v.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryV2, io.realm.U1
    /* JADX INFO: renamed from: n4 */
    public String getStageId() {
        this.w.e().i();
        return this.w.f().O(this.v.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryV2, io.realm.U1
    /* JADX INFO: renamed from: p1 */
    public String getOfferId() {
        this.w.e().i();
        return this.w.f().O(this.v.j);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryV2, io.realm.U1
    public void rb(W<RealmString> w) {
        int i = 0;
        if (this.w.g()) {
            if (!this.w.c() || this.w.d().contains("ticketNos")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.w.e();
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
        this.w.e().i();
        OsList osListG = this.w.f().G(this.v.q);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (RealmString) w.get(i);
                this.w.b(z);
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
            this.w.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryV2, io.realm.U1
    public void u3(Integer num) {
        if (!this.w.g()) {
            this.w.e().i();
            if (num == null) {
                this.w.f().n(this.v.w);
                return;
            } else {
                this.w.f().j(this.v.w, num.intValue());
                return;
            }
        }
        if (this.w.c()) {
            io.realm.internal.q qVarF = this.w.f();
            if (num == null) {
                qVarF.b().N(this.v.w, qVarF.T(), true);
            } else {
                qVarF.b().M(this.v.w, qVarF.T(), num.intValue(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryV2, io.realm.U1
    public void u5(Date date) {
        if (!this.w.g()) {
            this.w.e().i();
            if (date == null) {
                this.w.f().n(this.v.o);
                return;
            } else {
                this.w.f().t(this.v.o, date);
                return;
            }
        }
        if (this.w.c()) {
            io.realm.internal.q qVarF = this.w.f();
            if (date == null) {
                qVarF.b().N(this.v.o, qVarF.T(), true);
            } else {
                qVarF.b().J(this.v.o, qVarF.T(), date, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryV2, io.realm.U1
    public void v3(W<RealmString> w) {
        int i = 0;
        if (this.w.g()) {
            if (!this.w.c() || this.w.d().contains("seats")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.w.e();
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
        this.w.e().i();
        OsList osListG = this.w.f().G(this.v.m);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (RealmString) w.get(i);
                this.w.b(z);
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
            this.w.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.w;
    }
}

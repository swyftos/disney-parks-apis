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
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryTicketInfo;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferHistoryTicketInfoRealmProxy extends EntryRequestOfferHistoryTicketInfo implements io.realm.internal.o, U1 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final OsObjectSchemaInfo f35700j = Ln();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private a f35701h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private J<EntryRequestOfferHistoryTicketInfo> f35702i;

    static final class a extends io.realm.internal.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f35703e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f35704f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        long f35705g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        long f35706h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        long f35707i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        long f35708j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        long f35709k;

        a(OsSchemaInfo osSchemaInfo) {
            super(7);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("EntryRequestOfferHistoryTicketInfo");
            this.f35703e = a("ticketNo", "ticketNo", osObjectSchemaInfoB);
            this.f35704f = a("encryptTicketNo", "encryptTicketNo", osObjectSchemaInfoB);
            this.f35705g = a("ticketName", "ticketName", osObjectSchemaInfoB);
            this.f35706h = a("ticketAgeTypeValue", "ticketAgeTypeValue", osObjectSchemaInfoB);
            this.f35707i = a("ageDivName", "ageDivName", osObjectSchemaInfoB);
            this.f35708j = a("nickname", "nickname", osObjectSchemaInfoB);
            this.f35709k = a("qrCode", "qrCode", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.f35703e = aVar.f35703e;
            aVar2.f35704f = aVar.f35704f;
            aVar2.f35705g = aVar.f35705g;
            aVar2.f35706h = aVar.f35706h;
            aVar2.f35707i = aVar.f35707i;
            aVar2.f35708j = aVar.f35708j;
            aVar2.f35709k = aVar.f35709k;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferHistoryTicketInfoRealmProxy() {
        this.f35702i.k();
    }

    public static EntryRequestOfferHistoryTicketInfo Hn(M m10, a aVar, EntryRequestOfferHistoryTicketInfo entryRequestOfferHistoryTicketInfo, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        io.realm.internal.o oVar = map.get(entryRequestOfferHistoryTicketInfo);
        if (oVar != null) {
            return (EntryRequestOfferHistoryTicketInfo) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m10.n1(EntryRequestOfferHistoryTicketInfo.class), set);
        osObjectBuilder.n1(aVar.f35703e, entryRequestOfferHistoryTicketInfo.getTicketNo());
        osObjectBuilder.n1(aVar.f35704f, entryRequestOfferHistoryTicketInfo.getEncryptTicketNo());
        osObjectBuilder.n1(aVar.f35705g, entryRequestOfferHistoryTicketInfo.getTicketName());
        osObjectBuilder.n1(aVar.f35706h, entryRequestOfferHistoryTicketInfo.getTicketAgeTypeValue());
        osObjectBuilder.n1(aVar.f35707i, entryRequestOfferHistoryTicketInfo.getAgeDivName());
        osObjectBuilder.n1(aVar.f35708j, entryRequestOfferHistoryTicketInfo.getNickname());
        osObjectBuilder.n1(aVar.f35709k, entryRequestOfferHistoryTicketInfo.getQrCode());
        jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferHistoryTicketInfoRealmProxy jp_tokyodisneyresort_portalapp_domain_data_entryrequestofferhistoryticketinforealmproxyRn = Rn(m10, osObjectBuilder.o1());
        map.put(entryRequestOfferHistoryTicketInfo, jp_tokyodisneyresort_portalapp_domain_data_entryrequestofferhistoryticketinforealmproxyRn);
        return jp_tokyodisneyresort_portalapp_domain_data_entryrequestofferhistoryticketinforealmproxyRn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static EntryRequestOfferHistoryTicketInfo In(M m10, a aVar, EntryRequestOfferHistoryTicketInfo entryRequestOfferHistoryTicketInfo, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        if ((entryRequestOfferHistoryTicketInfo instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(entryRequestOfferHistoryTicketInfo)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entryRequestOfferHistoryTicketInfo;
            if (oVar.Kd().e() != null) {
                AbstractC3452a abstractC3452aE = oVar.Kd().e();
                if (abstractC3452aE.f34658b != m10.f34658b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC3452aE.getPath().equals(m10.getPath())) {
                    return entryRequestOfferHistoryTicketInfo;
                }
            }
        }
        AbstractC3452a.f34656k.get();
        Z z11 = (io.realm.internal.o) map.get(entryRequestOfferHistoryTicketInfo);
        return z11 != null ? (EntryRequestOfferHistoryTicketInfo) z11 : Hn(m10, aVar, entryRequestOfferHistoryTicketInfo, z10, map, set);
    }

    public static a Jn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static EntryRequestOfferHistoryTicketInfo Kn(EntryRequestOfferHistoryTicketInfo entryRequestOfferHistoryTicketInfo, int i10, int i11, Map<Z, io.realm.internal.o.a<Z>> map) {
        EntryRequestOfferHistoryTicketInfo entryRequestOfferHistoryTicketInfo2;
        if (i10 > i11 || entryRequestOfferHistoryTicketInfo == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(entryRequestOfferHistoryTicketInfo);
        if (aVar == null) {
            entryRequestOfferHistoryTicketInfo2 = new EntryRequestOfferHistoryTicketInfo();
            map.put(entryRequestOfferHistoryTicketInfo, new io.realm.internal.o.a<>(i10, entryRequestOfferHistoryTicketInfo2));
        } else {
            if (i10 >= aVar.f34852a) {
                return (EntryRequestOfferHistoryTicketInfo) aVar.f34853b;
            }
            EntryRequestOfferHistoryTicketInfo entryRequestOfferHistoryTicketInfo3 = (EntryRequestOfferHistoryTicketInfo) aVar.f34853b;
            aVar.f34852a = i10;
            entryRequestOfferHistoryTicketInfo2 = entryRequestOfferHistoryTicketInfo3;
        }
        entryRequestOfferHistoryTicketInfo2.H(entryRequestOfferHistoryTicketInfo.getTicketNo());
        entryRequestOfferHistoryTicketInfo2.c1(entryRequestOfferHistoryTicketInfo.getEncryptTicketNo());
        entryRequestOfferHistoryTicketInfo2.K1(entryRequestOfferHistoryTicketInfo.getTicketName());
        entryRequestOfferHistoryTicketInfo2.Q1(entryRequestOfferHistoryTicketInfo.getTicketAgeTypeValue());
        entryRequestOfferHistoryTicketInfo2.N1(entryRequestOfferHistoryTicketInfo.getAgeDivName());
        entryRequestOfferHistoryTicketInfo2.U1(entryRequestOfferHistoryTicketInfo.getNickname());
        entryRequestOfferHistoryTicketInfo2.Z1(entryRequestOfferHistoryTicketInfo.getQrCode());
        return entryRequestOfferHistoryTicketInfo2;
    }

    private static OsObjectSchemaInfo Ln() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "EntryRequestOfferHistoryTicketInfo", false, 7, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "ticketNo", realmFieldType, false, false, true);
        bVar.b("", "encryptTicketNo", realmFieldType, false, false, true);
        bVar.b("", "ticketName", realmFieldType, false, false, false);
        bVar.b("", "ticketAgeTypeValue", realmFieldType, false, false, false);
        bVar.b("", "ageDivName", realmFieldType, false, false, false);
        bVar.b("", "nickname", realmFieldType, false, false, false);
        bVar.b("", "qrCode", realmFieldType, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo Mn() {
        return f35700j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Nn(M m10, EntryRequestOfferHistoryTicketInfo entryRequestOfferHistoryTicketInfo, Map<Z, Long> map) {
        if ((entryRequestOfferHistoryTicketInfo instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(entryRequestOfferHistoryTicketInfo)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entryRequestOfferHistoryTicketInfo;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(EntryRequestOfferHistoryTicketInfo.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(EntryRequestOfferHistoryTicketInfo.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(entryRequestOfferHistoryTicketInfo, Long.valueOf(jCreateRow));
        String ticketNo = entryRequestOfferHistoryTicketInfo.getTicketNo();
        if (ticketNo != null) {
            Table.nativeSetString(nativePtr, aVar.f35703e, jCreateRow, ticketNo, false);
        }
        String encryptTicketNo = entryRequestOfferHistoryTicketInfo.getEncryptTicketNo();
        if (encryptTicketNo != null) {
            Table.nativeSetString(nativePtr, aVar.f35704f, jCreateRow, encryptTicketNo, false);
        }
        String ticketName = entryRequestOfferHistoryTicketInfo.getTicketName();
        if (ticketName != null) {
            Table.nativeSetString(nativePtr, aVar.f35705g, jCreateRow, ticketName, false);
        }
        String ticketAgeTypeValue = entryRequestOfferHistoryTicketInfo.getTicketAgeTypeValue();
        if (ticketAgeTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.f35706h, jCreateRow, ticketAgeTypeValue, false);
        }
        String ageDivName = entryRequestOfferHistoryTicketInfo.getAgeDivName();
        if (ageDivName != null) {
            Table.nativeSetString(nativePtr, aVar.f35707i, jCreateRow, ageDivName, false);
        }
        String nickname = entryRequestOfferHistoryTicketInfo.getNickname();
        if (nickname != null) {
            Table.nativeSetString(nativePtr, aVar.f35708j, jCreateRow, nickname, false);
        }
        String qrCode = entryRequestOfferHistoryTicketInfo.getQrCode();
        if (qrCode != null) {
            Table.nativeSetString(nativePtr, aVar.f35709k, jCreateRow, qrCode, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void On(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(EntryRequestOfferHistoryTicketInfo.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(EntryRequestOfferHistoryTicketInfo.class);
        while (it.hasNext()) {
            EntryRequestOfferHistoryTicketInfo entryRequestOfferHistoryTicketInfo = (EntryRequestOfferHistoryTicketInfo) it.next();
            if (!map.containsKey(entryRequestOfferHistoryTicketInfo)) {
                if ((entryRequestOfferHistoryTicketInfo instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(entryRequestOfferHistoryTicketInfo)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) entryRequestOfferHistoryTicketInfo;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(entryRequestOfferHistoryTicketInfo, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(entryRequestOfferHistoryTicketInfo, Long.valueOf(jCreateRow));
                String ticketNo = entryRequestOfferHistoryTicketInfo.getTicketNo();
                if (ticketNo != null) {
                    Table.nativeSetString(nativePtr, aVar.f35703e, jCreateRow, ticketNo, false);
                }
                String encryptTicketNo = entryRequestOfferHistoryTicketInfo.getEncryptTicketNo();
                if (encryptTicketNo != null) {
                    Table.nativeSetString(nativePtr, aVar.f35704f, jCreateRow, encryptTicketNo, false);
                }
                String ticketName = entryRequestOfferHistoryTicketInfo.getTicketName();
                if (ticketName != null) {
                    Table.nativeSetString(nativePtr, aVar.f35705g, jCreateRow, ticketName, false);
                }
                String ticketAgeTypeValue = entryRequestOfferHistoryTicketInfo.getTicketAgeTypeValue();
                if (ticketAgeTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.f35706h, jCreateRow, ticketAgeTypeValue, false);
                }
                String ageDivName = entryRequestOfferHistoryTicketInfo.getAgeDivName();
                if (ageDivName != null) {
                    Table.nativeSetString(nativePtr, aVar.f35707i, jCreateRow, ageDivName, false);
                }
                String nickname = entryRequestOfferHistoryTicketInfo.getNickname();
                if (nickname != null) {
                    Table.nativeSetString(nativePtr, aVar.f35708j, jCreateRow, nickname, false);
                }
                String qrCode = entryRequestOfferHistoryTicketInfo.getQrCode();
                if (qrCode != null) {
                    Table.nativeSetString(nativePtr, aVar.f35709k, jCreateRow, qrCode, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Pn(M m10, EntryRequestOfferHistoryTicketInfo entryRequestOfferHistoryTicketInfo, Map<Z, Long> map) {
        if ((entryRequestOfferHistoryTicketInfo instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(entryRequestOfferHistoryTicketInfo)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entryRequestOfferHistoryTicketInfo;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(EntryRequestOfferHistoryTicketInfo.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(EntryRequestOfferHistoryTicketInfo.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(entryRequestOfferHistoryTicketInfo, Long.valueOf(jCreateRow));
        String ticketNo = entryRequestOfferHistoryTicketInfo.getTicketNo();
        if (ticketNo != null) {
            Table.nativeSetString(nativePtr, aVar.f35703e, jCreateRow, ticketNo, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35703e, jCreateRow, false);
        }
        String encryptTicketNo = entryRequestOfferHistoryTicketInfo.getEncryptTicketNo();
        if (encryptTicketNo != null) {
            Table.nativeSetString(nativePtr, aVar.f35704f, jCreateRow, encryptTicketNo, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35704f, jCreateRow, false);
        }
        String ticketName = entryRequestOfferHistoryTicketInfo.getTicketName();
        if (ticketName != null) {
            Table.nativeSetString(nativePtr, aVar.f35705g, jCreateRow, ticketName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35705g, jCreateRow, false);
        }
        String ticketAgeTypeValue = entryRequestOfferHistoryTicketInfo.getTicketAgeTypeValue();
        if (ticketAgeTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.f35706h, jCreateRow, ticketAgeTypeValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35706h, jCreateRow, false);
        }
        String ageDivName = entryRequestOfferHistoryTicketInfo.getAgeDivName();
        if (ageDivName != null) {
            Table.nativeSetString(nativePtr, aVar.f35707i, jCreateRow, ageDivName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35707i, jCreateRow, false);
        }
        String nickname = entryRequestOfferHistoryTicketInfo.getNickname();
        if (nickname != null) {
            Table.nativeSetString(nativePtr, aVar.f35708j, jCreateRow, nickname, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35708j, jCreateRow, false);
        }
        String qrCode = entryRequestOfferHistoryTicketInfo.getQrCode();
        if (qrCode != null) {
            Table.nativeSetString(nativePtr, aVar.f35709k, jCreateRow, qrCode, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.f35709k, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Qn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(EntryRequestOfferHistoryTicketInfo.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(EntryRequestOfferHistoryTicketInfo.class);
        while (it.hasNext()) {
            EntryRequestOfferHistoryTicketInfo entryRequestOfferHistoryTicketInfo = (EntryRequestOfferHistoryTicketInfo) it.next();
            if (!map.containsKey(entryRequestOfferHistoryTicketInfo)) {
                if ((entryRequestOfferHistoryTicketInfo instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(entryRequestOfferHistoryTicketInfo)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) entryRequestOfferHistoryTicketInfo;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(entryRequestOfferHistoryTicketInfo, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(entryRequestOfferHistoryTicketInfo, Long.valueOf(jCreateRow));
                String ticketNo = entryRequestOfferHistoryTicketInfo.getTicketNo();
                if (ticketNo != null) {
                    Table.nativeSetString(nativePtr, aVar.f35703e, jCreateRow, ticketNo, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35703e, jCreateRow, false);
                }
                String encryptTicketNo = entryRequestOfferHistoryTicketInfo.getEncryptTicketNo();
                if (encryptTicketNo != null) {
                    Table.nativeSetString(nativePtr, aVar.f35704f, jCreateRow, encryptTicketNo, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35704f, jCreateRow, false);
                }
                String ticketName = entryRequestOfferHistoryTicketInfo.getTicketName();
                if (ticketName != null) {
                    Table.nativeSetString(nativePtr, aVar.f35705g, jCreateRow, ticketName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35705g, jCreateRow, false);
                }
                String ticketAgeTypeValue = entryRequestOfferHistoryTicketInfo.getTicketAgeTypeValue();
                if (ticketAgeTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.f35706h, jCreateRow, ticketAgeTypeValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35706h, jCreateRow, false);
                }
                String ageDivName = entryRequestOfferHistoryTicketInfo.getAgeDivName();
                if (ageDivName != null) {
                    Table.nativeSetString(nativePtr, aVar.f35707i, jCreateRow, ageDivName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35707i, jCreateRow, false);
                }
                String nickname = entryRequestOfferHistoryTicketInfo.getNickname();
                if (nickname != null) {
                    Table.nativeSetString(nativePtr, aVar.f35708j, jCreateRow, nickname, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35708j, jCreateRow, false);
                }
                String qrCode = entryRequestOfferHistoryTicketInfo.getQrCode();
                if (qrCode != null) {
                    Table.nativeSetString(nativePtr, aVar.f35709k, jCreateRow, qrCode, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35709k, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferHistoryTicketInfoRealmProxy Rn(AbstractC3452a abstractC3452a, io.realm.internal.q qVar) {
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        dVar.g(abstractC3452a, qVar, abstractC3452a.W().h(EntryRequestOfferHistoryTicketInfo.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferHistoryTicketInfoRealmProxy jp_tokyodisneyresort_portalapp_domain_data_entryrequestofferhistoryticketinforealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferHistoryTicketInfoRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_entryrequestofferhistoryticketinforealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryTicketInfo, io.realm.U1
    public void H(String str) {
        if (!this.f35702i.g()) {
            this.f35702i.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'ticketNo' to null.");
            }
            this.f35702i.f().a(this.f35701h.f35703e, str);
            return;
        }
        if (this.f35702i.c()) {
            io.realm.internal.q qVarF = this.f35702i.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'ticketNo' to null.");
            }
            qVarF.b().O(this.f35701h.f35703e, qVarF.S(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryTicketInfo, io.realm.U1
    /* JADX INFO: renamed from: K */
    public String getTicketNo() {
        this.f35702i.e().i();
        return this.f35702i.f().O(this.f35701h.f35703e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryTicketInfo, io.realm.U1
    public void K1(String str) {
        if (!this.f35702i.g()) {
            this.f35702i.e().i();
            if (str == null) {
                this.f35702i.f().n(this.f35701h.f35705g);
                return;
            } else {
                this.f35702i.f().a(this.f35701h.f35705g, str);
                return;
            }
        }
        if (this.f35702i.c()) {
            io.realm.internal.q qVarF = this.f35702i.f();
            if (str == null) {
                qVarF.b().N(this.f35701h.f35705g, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f35701h.f35705g, qVarF.S(), str, true);
            }
        }
    }

    @Override // io.realm.internal.o
    public J<?> Kd() {
        return this.f35702i;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryTicketInfo, io.realm.U1
    public void N1(String str) {
        if (!this.f35702i.g()) {
            this.f35702i.e().i();
            if (str == null) {
                this.f35702i.f().n(this.f35701h.f35707i);
                return;
            } else {
                this.f35702i.f().a(this.f35701h.f35707i, str);
                return;
            }
        }
        if (this.f35702i.c()) {
            io.realm.internal.q qVarF = this.f35702i.f();
            if (str == null) {
                qVarF.b().N(this.f35701h.f35707i, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f35701h.f35707i, qVarF.S(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryTicketInfo, io.realm.U1
    /* JADX INFO: renamed from: O1 */
    public String getAgeDivName() {
        this.f35702i.e().i();
        return this.f35702i.f().O(this.f35701h.f35707i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryTicketInfo, io.realm.U1
    public void Q1(String str) {
        if (!this.f35702i.g()) {
            this.f35702i.e().i();
            if (str == null) {
                this.f35702i.f().n(this.f35701h.f35706h);
                return;
            } else {
                this.f35702i.f().a(this.f35701h.f35706h, str);
                return;
            }
        }
        if (this.f35702i.c()) {
            io.realm.internal.q qVarF = this.f35702i.f();
            if (str == null) {
                qVarF.b().N(this.f35701h.f35706h, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f35701h.f35706h, qVarF.S(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryTicketInfo, io.realm.U1
    public void U1(String str) {
        if (!this.f35702i.g()) {
            this.f35702i.e().i();
            if (str == null) {
                this.f35702i.f().n(this.f35701h.f35708j);
                return;
            } else {
                this.f35702i.f().a(this.f35701h.f35708j, str);
                return;
            }
        }
        if (this.f35702i.c()) {
            io.realm.internal.q qVarF = this.f35702i.f();
            if (str == null) {
                qVarF.b().N(this.f35701h.f35708j, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f35701h.f35708j, qVarF.S(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryTicketInfo, io.realm.U1
    public void Z1(String str) {
        if (!this.f35702i.g()) {
            this.f35702i.e().i();
            if (str == null) {
                this.f35702i.f().n(this.f35701h.f35709k);
                return;
            } else {
                this.f35702i.f().a(this.f35701h.f35709k, str);
                return;
            }
        }
        if (this.f35702i.c()) {
            io.realm.internal.q qVarF = this.f35702i.f();
            if (str == null) {
                qVarF.b().N(this.f35701h.f35709k, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f35701h.f35709k, qVarF.S(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryTicketInfo, io.realm.U1
    public void c1(String str) {
        if (!this.f35702i.g()) {
            this.f35702i.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'encryptTicketNo' to null.");
            }
            this.f35702i.f().a(this.f35701h.f35704f, str);
            return;
        }
        if (this.f35702i.c()) {
            io.realm.internal.q qVarF = this.f35702i.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'encryptTicketNo' to null.");
            }
            qVarF.b().O(this.f35701h.f35704f, qVarF.S(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryTicketInfo, io.realm.U1
    /* JADX INFO: renamed from: f2 */
    public String getNickname() {
        this.f35702i.e().i();
        return this.f35702i.f().O(this.f35701h.f35708j);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryTicketInfo, io.realm.U1
    /* JADX INFO: renamed from: h2 */
    public String getQrCode() {
        this.f35702i.e().i();
        return this.f35702i.f().O(this.f35701h.f35709k);
    }

    @Override // io.realm.internal.o
    public void jj() {
        if (this.f35702i != null) {
            return;
        }
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        this.f35701h = (a) dVar.c();
        J<EntryRequestOfferHistoryTicketInfo> j10 = new J<>(this);
        this.f35702i = j10;
        j10.m(dVar.e());
        this.f35702i.n(dVar.f());
        this.f35702i.j(dVar.b());
        this.f35702i.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryTicketInfo, io.realm.U1
    /* JADX INFO: renamed from: l1 */
    public String getEncryptTicketNo() {
        this.f35702i.e().i();
        return this.f35702i.f().O(this.f35701h.f35704f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryTicketInfo, io.realm.U1
    /* JADX INFO: renamed from: l2 */
    public String getTicketAgeTypeValue() {
        this.f35702i.e().i();
        return this.f35702i.f().O(this.f35701h.f35706h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryTicketInfo, io.realm.U1
    /* JADX INFO: renamed from: v1 */
    public String getTicketName() {
        this.f35702i.e().i();
        return this.f35702i.f().O(this.f35701h.f35705g);
    }
}

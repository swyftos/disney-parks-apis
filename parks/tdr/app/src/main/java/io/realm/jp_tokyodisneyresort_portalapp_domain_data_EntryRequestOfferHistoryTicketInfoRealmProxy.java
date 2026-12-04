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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferHistoryTicketInfoRealmProxy extends EntryRequestOfferHistoryTicketInfo implements io.realm.internal.o, T1 {
    private static final OsObjectSchemaInfo j = fn();
    private a h;
    private J<EntryRequestOfferHistoryTicketInfo> i;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;
        long i;
        long j;
        long k;

        a(OsSchemaInfo osSchemaInfo) {
            super(7);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("EntryRequestOfferHistoryTicketInfo");
            this.e = a("ticketNo", "ticketNo", osObjectSchemaInfoB);
            this.f = a("encryptTicketNo", "encryptTicketNo", osObjectSchemaInfoB);
            this.g = a("ticketName", "ticketName", osObjectSchemaInfoB);
            this.h = a("ticketAgeTypeValue", "ticketAgeTypeValue", osObjectSchemaInfoB);
            this.i = a("ageDivName", "ageDivName", osObjectSchemaInfoB);
            this.j = a("nickname", "nickname", osObjectSchemaInfoB);
            this.k = a("qrCode", "qrCode", osObjectSchemaInfoB);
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
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferHistoryTicketInfoRealmProxy() {
        this.i.k();
    }

    public static EntryRequestOfferHistoryTicketInfo bn(M m, a aVar, EntryRequestOfferHistoryTicketInfo entryRequestOfferHistoryTicketInfo, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(entryRequestOfferHistoryTicketInfo);
        if (oVar != null) {
            return (EntryRequestOfferHistoryTicketInfo) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(EntryRequestOfferHistoryTicketInfo.class), set);
        osObjectBuilder.n1(aVar.e, entryRequestOfferHistoryTicketInfo.getTicketNo());
        osObjectBuilder.n1(aVar.f, entryRequestOfferHistoryTicketInfo.getEncryptTicketNo());
        osObjectBuilder.n1(aVar.g, entryRequestOfferHistoryTicketInfo.getTicketName());
        osObjectBuilder.n1(aVar.h, entryRequestOfferHistoryTicketInfo.getTicketAgeTypeValue());
        osObjectBuilder.n1(aVar.i, entryRequestOfferHistoryTicketInfo.getAgeDivName());
        osObjectBuilder.n1(aVar.j, entryRequestOfferHistoryTicketInfo.getNickname());
        osObjectBuilder.n1(aVar.k, entryRequestOfferHistoryTicketInfo.getQrCode());
        jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferHistoryTicketInfoRealmProxy jp_tokyodisneyresort_portalapp_domain_data_entryrequestofferhistoryticketinforealmproxyLn = ln(m, osObjectBuilder.o1());
        map.put(entryRequestOfferHistoryTicketInfo, jp_tokyodisneyresort_portalapp_domain_data_entryrequestofferhistoryticketinforealmproxyLn);
        return jp_tokyodisneyresort_portalapp_domain_data_entryrequestofferhistoryticketinforealmproxyLn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static EntryRequestOfferHistoryTicketInfo cn(M m, a aVar, EntryRequestOfferHistoryTicketInfo entryRequestOfferHistoryTicketInfo, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((entryRequestOfferHistoryTicketInfo instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entryRequestOfferHistoryTicketInfo)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entryRequestOfferHistoryTicketInfo;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return entryRequestOfferHistoryTicketInfo;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(entryRequestOfferHistoryTicketInfo);
        return z2 != null ? (EntryRequestOfferHistoryTicketInfo) z2 : bn(m, aVar, entryRequestOfferHistoryTicketInfo, z, map, set);
    }

    public static a dn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static EntryRequestOfferHistoryTicketInfo en(EntryRequestOfferHistoryTicketInfo entryRequestOfferHistoryTicketInfo, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        EntryRequestOfferHistoryTicketInfo entryRequestOfferHistoryTicketInfo2;
        if (i > i2 || entryRequestOfferHistoryTicketInfo == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(entryRequestOfferHistoryTicketInfo);
        if (aVar == null) {
            entryRequestOfferHistoryTicketInfo2 = new EntryRequestOfferHistoryTicketInfo();
            map.put(entryRequestOfferHistoryTicketInfo, new io.realm.internal.o.a<>(i, entryRequestOfferHistoryTicketInfo2));
        } else {
            if (i >= aVar.a) {
                return (EntryRequestOfferHistoryTicketInfo) aVar.b;
            }
            EntryRequestOfferHistoryTicketInfo entryRequestOfferHistoryTicketInfo3 = (EntryRequestOfferHistoryTicketInfo) aVar.b;
            aVar.a = i;
            entryRequestOfferHistoryTicketInfo2 = entryRequestOfferHistoryTicketInfo3;
        }
        entryRequestOfferHistoryTicketInfo2.H(entryRequestOfferHistoryTicketInfo.getTicketNo());
        entryRequestOfferHistoryTicketInfo2.c1(entryRequestOfferHistoryTicketInfo.getEncryptTicketNo());
        entryRequestOfferHistoryTicketInfo2.I1(entryRequestOfferHistoryTicketInfo.getTicketName());
        entryRequestOfferHistoryTicketInfo2.O1(entryRequestOfferHistoryTicketInfo.getTicketAgeTypeValue());
        entryRequestOfferHistoryTicketInfo2.L1(entryRequestOfferHistoryTicketInfo.getAgeDivName());
        entryRequestOfferHistoryTicketInfo2.S1(entryRequestOfferHistoryTicketInfo.getNickname());
        entryRequestOfferHistoryTicketInfo2.Y1(entryRequestOfferHistoryTicketInfo.getQrCode());
        return entryRequestOfferHistoryTicketInfo2;
    }

    private static OsObjectSchemaInfo fn() {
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

    public static OsObjectSchemaInfo gn() {
        return j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long hn(M m, EntryRequestOfferHistoryTicketInfo entryRequestOfferHistoryTicketInfo, Map<Z, Long> map) {
        if ((entryRequestOfferHistoryTicketInfo instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entryRequestOfferHistoryTicketInfo)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entryRequestOfferHistoryTicketInfo;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(EntryRequestOfferHistoryTicketInfo.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntryRequestOfferHistoryTicketInfo.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(entryRequestOfferHistoryTicketInfo, Long.valueOf(jCreateRow));
        String ticketNo = entryRequestOfferHistoryTicketInfo.getTicketNo();
        if (ticketNo != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, ticketNo, false);
        }
        String encryptTicketNo = entryRequestOfferHistoryTicketInfo.getEncryptTicketNo();
        if (encryptTicketNo != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, encryptTicketNo, false);
        }
        String ticketName = entryRequestOfferHistoryTicketInfo.getTicketName();
        if (ticketName != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, ticketName, false);
        }
        String ticketAgeTypeValue = entryRequestOfferHistoryTicketInfo.getTicketAgeTypeValue();
        if (ticketAgeTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, ticketAgeTypeValue, false);
        }
        String ageDivName = entryRequestOfferHistoryTicketInfo.getAgeDivName();
        if (ageDivName != null) {
            Table.nativeSetString(nativePtr, aVar.i, jCreateRow, ageDivName, false);
        }
        String nickname = entryRequestOfferHistoryTicketInfo.getNickname();
        if (nickname != null) {
            Table.nativeSetString(nativePtr, aVar.j, jCreateRow, nickname, false);
        }
        String qrCode = entryRequestOfferHistoryTicketInfo.getQrCode();
        if (qrCode != null) {
            Table.nativeSetString(nativePtr, aVar.k, jCreateRow, qrCode, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void in(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(EntryRequestOfferHistoryTicketInfo.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntryRequestOfferHistoryTicketInfo.class);
        while (it.hasNext()) {
            EntryRequestOfferHistoryTicketInfo entryRequestOfferHistoryTicketInfo = (EntryRequestOfferHistoryTicketInfo) it.next();
            if (!map.containsKey(entryRequestOfferHistoryTicketInfo)) {
                if ((entryRequestOfferHistoryTicketInfo instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entryRequestOfferHistoryTicketInfo)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) entryRequestOfferHistoryTicketInfo;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(entryRequestOfferHistoryTicketInfo, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(entryRequestOfferHistoryTicketInfo, Long.valueOf(jCreateRow));
                String ticketNo = entryRequestOfferHistoryTicketInfo.getTicketNo();
                if (ticketNo != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, ticketNo, false);
                }
                String encryptTicketNo = entryRequestOfferHistoryTicketInfo.getEncryptTicketNo();
                if (encryptTicketNo != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, encryptTicketNo, false);
                }
                String ticketName = entryRequestOfferHistoryTicketInfo.getTicketName();
                if (ticketName != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, ticketName, false);
                }
                String ticketAgeTypeValue = entryRequestOfferHistoryTicketInfo.getTicketAgeTypeValue();
                if (ticketAgeTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, ticketAgeTypeValue, false);
                }
                String ageDivName = entryRequestOfferHistoryTicketInfo.getAgeDivName();
                if (ageDivName != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jCreateRow, ageDivName, false);
                }
                String nickname = entryRequestOfferHistoryTicketInfo.getNickname();
                if (nickname != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jCreateRow, nickname, false);
                }
                String qrCode = entryRequestOfferHistoryTicketInfo.getQrCode();
                if (qrCode != null) {
                    Table.nativeSetString(nativePtr, aVar.k, jCreateRow, qrCode, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long jn(M m, EntryRequestOfferHistoryTicketInfo entryRequestOfferHistoryTicketInfo, Map<Z, Long> map) {
        if ((entryRequestOfferHistoryTicketInfo instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entryRequestOfferHistoryTicketInfo)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entryRequestOfferHistoryTicketInfo;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(EntryRequestOfferHistoryTicketInfo.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntryRequestOfferHistoryTicketInfo.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(entryRequestOfferHistoryTicketInfo, Long.valueOf(jCreateRow));
        String ticketNo = entryRequestOfferHistoryTicketInfo.getTicketNo();
        if (ticketNo != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, ticketNo, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        String encryptTicketNo = entryRequestOfferHistoryTicketInfo.getEncryptTicketNo();
        if (encryptTicketNo != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, encryptTicketNo, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        String ticketName = entryRequestOfferHistoryTicketInfo.getTicketName();
        if (ticketName != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, ticketName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        }
        String ticketAgeTypeValue = entryRequestOfferHistoryTicketInfo.getTicketAgeTypeValue();
        if (ticketAgeTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, ticketAgeTypeValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
        }
        String ageDivName = entryRequestOfferHistoryTicketInfo.getAgeDivName();
        if (ageDivName != null) {
            Table.nativeSetString(nativePtr, aVar.i, jCreateRow, ageDivName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
        }
        String nickname = entryRequestOfferHistoryTicketInfo.getNickname();
        if (nickname != null) {
            Table.nativeSetString(nativePtr, aVar.j, jCreateRow, nickname, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.j, jCreateRow, false);
        }
        String qrCode = entryRequestOfferHistoryTicketInfo.getQrCode();
        if (qrCode != null) {
            Table.nativeSetString(nativePtr, aVar.k, jCreateRow, qrCode, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.k, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void kn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(EntryRequestOfferHistoryTicketInfo.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntryRequestOfferHistoryTicketInfo.class);
        while (it.hasNext()) {
            EntryRequestOfferHistoryTicketInfo entryRequestOfferHistoryTicketInfo = (EntryRequestOfferHistoryTicketInfo) it.next();
            if (!map.containsKey(entryRequestOfferHistoryTicketInfo)) {
                if ((entryRequestOfferHistoryTicketInfo instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entryRequestOfferHistoryTicketInfo)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) entryRequestOfferHistoryTicketInfo;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(entryRequestOfferHistoryTicketInfo, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(entryRequestOfferHistoryTicketInfo, Long.valueOf(jCreateRow));
                String ticketNo = entryRequestOfferHistoryTicketInfo.getTicketNo();
                if (ticketNo != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, ticketNo, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                String encryptTicketNo = entryRequestOfferHistoryTicketInfo.getEncryptTicketNo();
                if (encryptTicketNo != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, encryptTicketNo, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                String ticketName = entryRequestOfferHistoryTicketInfo.getTicketName();
                if (ticketName != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, ticketName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
                String ticketAgeTypeValue = entryRequestOfferHistoryTicketInfo.getTicketAgeTypeValue();
                if (ticketAgeTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, ticketAgeTypeValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
                }
                String ageDivName = entryRequestOfferHistoryTicketInfo.getAgeDivName();
                if (ageDivName != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jCreateRow, ageDivName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
                }
                String nickname = entryRequestOfferHistoryTicketInfo.getNickname();
                if (nickname != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jCreateRow, nickname, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.j, jCreateRow, false);
                }
                String qrCode = entryRequestOfferHistoryTicketInfo.getQrCode();
                if (qrCode != null) {
                    Table.nativeSetString(nativePtr, aVar.k, jCreateRow, qrCode, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.k, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferHistoryTicketInfoRealmProxy ln(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(EntryRequestOfferHistoryTicketInfo.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferHistoryTicketInfoRealmProxy jp_tokyodisneyresort_portalapp_domain_data_entryrequestofferhistoryticketinforealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferHistoryTicketInfoRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_entryrequestofferhistoryticketinforealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryTicketInfo, io.realm.T1
    public void H(String str) {
        if (!this.i.g()) {
            this.i.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'ticketNo' to null.");
            }
            this.i.f().a(this.h.e, str);
            return;
        }
        if (this.i.c()) {
            io.realm.internal.q qVarF = this.i.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'ticketNo' to null.");
            }
            qVarF.b().O(this.h.e, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryTicketInfo, io.realm.T1
    public void I1(String str) {
        if (!this.i.g()) {
            this.i.e().i();
            if (str == null) {
                this.i.f().n(this.h.g);
                return;
            } else {
                this.i.f().a(this.h.g, str);
                return;
            }
        }
        if (this.i.c()) {
            io.realm.internal.q qVarF = this.i.f();
            if (str == null) {
                qVarF.b().N(this.h.g, qVarF.T(), true);
            } else {
                qVarF.b().O(this.h.g, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryTicketInfo, io.realm.T1
    /* JADX INFO: renamed from: K */
    public String getTicketNo() {
        this.i.e().i();
        return this.i.f().O(this.h.e);
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.i != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.h = (a) dVar.c();
        J<EntryRequestOfferHistoryTicketInfo> j2 = new J<>(this);
        this.i = j2;
        j2.m(dVar.e());
        this.i.n(dVar.f());
        this.i.j(dVar.b());
        this.i.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryTicketInfo, io.realm.T1
    public void L1(String str) {
        if (!this.i.g()) {
            this.i.e().i();
            if (str == null) {
                this.i.f().n(this.h.i);
                return;
            } else {
                this.i.f().a(this.h.i, str);
                return;
            }
        }
        if (this.i.c()) {
            io.realm.internal.q qVarF = this.i.f();
            if (str == null) {
                qVarF.b().N(this.h.i, qVarF.T(), true);
            } else {
                qVarF.b().O(this.h.i, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryTicketInfo, io.realm.T1
    /* JADX INFO: renamed from: M1 */
    public String getAgeDivName() {
        this.i.e().i();
        return this.i.f().O(this.h.i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryTicketInfo, io.realm.T1
    public void O1(String str) {
        if (!this.i.g()) {
            this.i.e().i();
            if (str == null) {
                this.i.f().n(this.h.h);
                return;
            } else {
                this.i.f().a(this.h.h, str);
                return;
            }
        }
        if (this.i.c()) {
            io.realm.internal.q qVarF = this.i.f();
            if (str == null) {
                qVarF.b().N(this.h.h, qVarF.T(), true);
            } else {
                qVarF.b().O(this.h.h, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryTicketInfo, io.realm.T1
    public void S1(String str) {
        if (!this.i.g()) {
            this.i.e().i();
            if (str == null) {
                this.i.f().n(this.h.j);
                return;
            } else {
                this.i.f().a(this.h.j, str);
                return;
            }
        }
        if (this.i.c()) {
            io.realm.internal.q qVarF = this.i.f();
            if (str == null) {
                qVarF.b().N(this.h.j, qVarF.T(), true);
            } else {
                qVarF.b().O(this.h.j, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryTicketInfo, io.realm.T1
    public void Y1(String str) {
        if (!this.i.g()) {
            this.i.e().i();
            if (str == null) {
                this.i.f().n(this.h.k);
                return;
            } else {
                this.i.f().a(this.h.k, str);
                return;
            }
        }
        if (this.i.c()) {
            io.realm.internal.q qVarF = this.i.f();
            if (str == null) {
                qVarF.b().N(this.h.k, qVarF.T(), true);
            } else {
                qVarF.b().O(this.h.k, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryTicketInfo, io.realm.T1
    public void c1(String str) {
        if (!this.i.g()) {
            this.i.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'encryptTicketNo' to null.");
            }
            this.i.f().a(this.h.f, str);
            return;
        }
        if (this.i.c()) {
            io.realm.internal.q qVarF = this.i.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'encryptTicketNo' to null.");
            }
            qVarF.b().O(this.h.f, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryTicketInfo, io.realm.T1
    /* JADX INFO: renamed from: e2 */
    public String getNickname() {
        this.i.e().i();
        return this.i.f().O(this.h.j);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryTicketInfo, io.realm.T1
    /* JADX INFO: renamed from: g2 */
    public String getQrCode() {
        this.i.e().i();
        return this.i.f().O(this.h.k);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryTicketInfo, io.realm.T1
    /* JADX INFO: renamed from: l1 */
    public String getEncryptTicketNo() {
        this.i.e().i();
        return this.i.f().O(this.h.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryTicketInfo, io.realm.T1
    /* JADX INFO: renamed from: l2 */
    public String getTicketAgeTypeValue() {
        this.i.e().i();
        return this.i.f().O(this.h.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferHistoryTicketInfo, io.realm.T1
    /* JADX INFO: renamed from: v1 */
    public String getTicketName() {
        this.i.e().i();
        return this.i.f().O(this.h.g);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.i;
    }
}

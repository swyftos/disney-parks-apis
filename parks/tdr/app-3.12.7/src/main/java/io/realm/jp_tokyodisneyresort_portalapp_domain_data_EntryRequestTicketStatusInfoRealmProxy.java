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
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestTicketStatusInfo;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_EntryRequestTicketStatusInfoRealmProxy extends EntryRequestTicketStatusInfo implements io.realm.internal.o, Y1 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final OsObjectSchemaInfo f35756g = Nn();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f35757e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private J<EntryRequestTicketStatusInfo> f35758f;

    static final class a extends io.realm.internal.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f35759e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f35760f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        long f35761g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        long f35762h;

        a(OsSchemaInfo osSchemaInfo) {
            super(4);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("EntryRequestTicketStatusInfo");
            this.f35759e = a("encryptTicketNo", "encryptTicketNo", osObjectSchemaInfoB);
            this.f35760f = a("ticketStatus", "ticketStatus", osObjectSchemaInfoB);
            this.f35761g = a("entryRequestTicketStatusValue", "entryRequestTicketStatusValue", osObjectSchemaInfoB);
            this.f35762h = a("ticketMessage", "ticketMessage", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.f35759e = aVar.f35759e;
            aVar2.f35760f = aVar.f35760f;
            aVar2.f35761g = aVar.f35761g;
            aVar2.f35762h = aVar.f35762h;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_EntryRequestTicketStatusInfoRealmProxy() {
        this.f35758f.k();
    }

    public static EntryRequestTicketStatusInfo Jn(M m10, a aVar, EntryRequestTicketStatusInfo entryRequestTicketStatusInfo, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        io.realm.internal.o oVar = map.get(entryRequestTicketStatusInfo);
        if (oVar != null) {
            return (EntryRequestTicketStatusInfo) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m10.n1(EntryRequestTicketStatusInfo.class), set);
        osObjectBuilder.n1(aVar.f35759e, entryRequestTicketStatusInfo.getEncryptTicketNo());
        osObjectBuilder.n1(aVar.f35760f, entryRequestTicketStatusInfo.getTicketStatus());
        osObjectBuilder.n1(aVar.f35761g, entryRequestTicketStatusInfo.getEntryRequestTicketStatusValue());
        osObjectBuilder.n1(aVar.f35762h, entryRequestTicketStatusInfo.getTicketMessage());
        jp_tokyodisneyresort_portalapp_domain_data_EntryRequestTicketStatusInfoRealmProxy jp_tokyodisneyresort_portalapp_domain_data_entryrequestticketstatusinforealmproxyTn = Tn(m10, osObjectBuilder.o1());
        map.put(entryRequestTicketStatusInfo, jp_tokyodisneyresort_portalapp_domain_data_entryrequestticketstatusinforealmproxyTn);
        return jp_tokyodisneyresort_portalapp_domain_data_entryrequestticketstatusinforealmproxyTn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static EntryRequestTicketStatusInfo Kn(M m10, a aVar, EntryRequestTicketStatusInfo entryRequestTicketStatusInfo, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        if ((entryRequestTicketStatusInfo instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(entryRequestTicketStatusInfo)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entryRequestTicketStatusInfo;
            if (oVar.Kd().e() != null) {
                AbstractC3452a abstractC3452aE = oVar.Kd().e();
                if (abstractC3452aE.f34658b != m10.f34658b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC3452aE.getPath().equals(m10.getPath())) {
                    return entryRequestTicketStatusInfo;
                }
            }
        }
        AbstractC3452a.f34656k.get();
        Z z11 = (io.realm.internal.o) map.get(entryRequestTicketStatusInfo);
        return z11 != null ? (EntryRequestTicketStatusInfo) z11 : Jn(m10, aVar, entryRequestTicketStatusInfo, z10, map, set);
    }

    public static a Ln(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static EntryRequestTicketStatusInfo Mn(EntryRequestTicketStatusInfo entryRequestTicketStatusInfo, int i10, int i11, Map<Z, io.realm.internal.o.a<Z>> map) {
        EntryRequestTicketStatusInfo entryRequestTicketStatusInfo2;
        if (i10 > i11 || entryRequestTicketStatusInfo == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(entryRequestTicketStatusInfo);
        if (aVar == null) {
            entryRequestTicketStatusInfo2 = new EntryRequestTicketStatusInfo();
            map.put(entryRequestTicketStatusInfo, new io.realm.internal.o.a<>(i10, entryRequestTicketStatusInfo2));
        } else {
            if (i10 >= aVar.f34852a) {
                return (EntryRequestTicketStatusInfo) aVar.f34853b;
            }
            EntryRequestTicketStatusInfo entryRequestTicketStatusInfo3 = (EntryRequestTicketStatusInfo) aVar.f34853b;
            aVar.f34852a = i10;
            entryRequestTicketStatusInfo2 = entryRequestTicketStatusInfo3;
        }
        entryRequestTicketStatusInfo2.c1(entryRequestTicketStatusInfo.getEncryptTicketNo());
        entryRequestTicketStatusInfo2.P4(entryRequestTicketStatusInfo.getTicketStatus());
        entryRequestTicketStatusInfo2.Df(entryRequestTicketStatusInfo.getEntryRequestTicketStatusValue());
        entryRequestTicketStatusInfo2.nh(entryRequestTicketStatusInfo.getTicketMessage());
        return entryRequestTicketStatusInfo2;
    }

    private static OsObjectSchemaInfo Nn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "EntryRequestTicketStatusInfo", false, 4, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "encryptTicketNo", realmFieldType, false, false, true);
        bVar.b("", "ticketStatus", realmFieldType, false, false, false);
        bVar.b("", "entryRequestTicketStatusValue", realmFieldType, false, false, false);
        bVar.b("", "ticketMessage", realmFieldType, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo On() {
        return f35756g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Pn(M m10, EntryRequestTicketStatusInfo entryRequestTicketStatusInfo, Map<Z, Long> map) {
        if ((entryRequestTicketStatusInfo instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(entryRequestTicketStatusInfo)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entryRequestTicketStatusInfo;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(EntryRequestTicketStatusInfo.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(EntryRequestTicketStatusInfo.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(entryRequestTicketStatusInfo, Long.valueOf(jCreateRow));
        String encryptTicketNo = entryRequestTicketStatusInfo.getEncryptTicketNo();
        if (encryptTicketNo != null) {
            Table.nativeSetString(nativePtr, aVar.f35759e, jCreateRow, encryptTicketNo, false);
        }
        String ticketStatus = entryRequestTicketStatusInfo.getTicketStatus();
        if (ticketStatus != null) {
            Table.nativeSetString(nativePtr, aVar.f35760f, jCreateRow, ticketStatus, false);
        }
        String entryRequestTicketStatusValue = entryRequestTicketStatusInfo.getEntryRequestTicketStatusValue();
        if (entryRequestTicketStatusValue != null) {
            Table.nativeSetString(nativePtr, aVar.f35761g, jCreateRow, entryRequestTicketStatusValue, false);
        }
        String ticketMessage = entryRequestTicketStatusInfo.getTicketMessage();
        if (ticketMessage != null) {
            Table.nativeSetString(nativePtr, aVar.f35762h, jCreateRow, ticketMessage, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Qn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(EntryRequestTicketStatusInfo.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(EntryRequestTicketStatusInfo.class);
        while (it.hasNext()) {
            EntryRequestTicketStatusInfo entryRequestTicketStatusInfo = (EntryRequestTicketStatusInfo) it.next();
            if (!map.containsKey(entryRequestTicketStatusInfo)) {
                if ((entryRequestTicketStatusInfo instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(entryRequestTicketStatusInfo)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) entryRequestTicketStatusInfo;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(entryRequestTicketStatusInfo, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(entryRequestTicketStatusInfo, Long.valueOf(jCreateRow));
                String encryptTicketNo = entryRequestTicketStatusInfo.getEncryptTicketNo();
                if (encryptTicketNo != null) {
                    Table.nativeSetString(nativePtr, aVar.f35759e, jCreateRow, encryptTicketNo, false);
                }
                String ticketStatus = entryRequestTicketStatusInfo.getTicketStatus();
                if (ticketStatus != null) {
                    Table.nativeSetString(nativePtr, aVar.f35760f, jCreateRow, ticketStatus, false);
                }
                String entryRequestTicketStatusValue = entryRequestTicketStatusInfo.getEntryRequestTicketStatusValue();
                if (entryRequestTicketStatusValue != null) {
                    Table.nativeSetString(nativePtr, aVar.f35761g, jCreateRow, entryRequestTicketStatusValue, false);
                }
                String ticketMessage = entryRequestTicketStatusInfo.getTicketMessage();
                if (ticketMessage != null) {
                    Table.nativeSetString(nativePtr, aVar.f35762h, jCreateRow, ticketMessage, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Rn(M m10, EntryRequestTicketStatusInfo entryRequestTicketStatusInfo, Map<Z, Long> map) {
        if ((entryRequestTicketStatusInfo instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(entryRequestTicketStatusInfo)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entryRequestTicketStatusInfo;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(EntryRequestTicketStatusInfo.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(EntryRequestTicketStatusInfo.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(entryRequestTicketStatusInfo, Long.valueOf(jCreateRow));
        String encryptTicketNo = entryRequestTicketStatusInfo.getEncryptTicketNo();
        if (encryptTicketNo != null) {
            Table.nativeSetString(nativePtr, aVar.f35759e, jCreateRow, encryptTicketNo, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35759e, jCreateRow, false);
        }
        String ticketStatus = entryRequestTicketStatusInfo.getTicketStatus();
        if (ticketStatus != null) {
            Table.nativeSetString(nativePtr, aVar.f35760f, jCreateRow, ticketStatus, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35760f, jCreateRow, false);
        }
        String entryRequestTicketStatusValue = entryRequestTicketStatusInfo.getEntryRequestTicketStatusValue();
        if (entryRequestTicketStatusValue != null) {
            Table.nativeSetString(nativePtr, aVar.f35761g, jCreateRow, entryRequestTicketStatusValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35761g, jCreateRow, false);
        }
        String ticketMessage = entryRequestTicketStatusInfo.getTicketMessage();
        if (ticketMessage != null) {
            Table.nativeSetString(nativePtr, aVar.f35762h, jCreateRow, ticketMessage, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.f35762h, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Sn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(EntryRequestTicketStatusInfo.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(EntryRequestTicketStatusInfo.class);
        while (it.hasNext()) {
            EntryRequestTicketStatusInfo entryRequestTicketStatusInfo = (EntryRequestTicketStatusInfo) it.next();
            if (!map.containsKey(entryRequestTicketStatusInfo)) {
                if ((entryRequestTicketStatusInfo instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(entryRequestTicketStatusInfo)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) entryRequestTicketStatusInfo;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(entryRequestTicketStatusInfo, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(entryRequestTicketStatusInfo, Long.valueOf(jCreateRow));
                String encryptTicketNo = entryRequestTicketStatusInfo.getEncryptTicketNo();
                if (encryptTicketNo != null) {
                    Table.nativeSetString(nativePtr, aVar.f35759e, jCreateRow, encryptTicketNo, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35759e, jCreateRow, false);
                }
                String ticketStatus = entryRequestTicketStatusInfo.getTicketStatus();
                if (ticketStatus != null) {
                    Table.nativeSetString(nativePtr, aVar.f35760f, jCreateRow, ticketStatus, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35760f, jCreateRow, false);
                }
                String entryRequestTicketStatusValue = entryRequestTicketStatusInfo.getEntryRequestTicketStatusValue();
                if (entryRequestTicketStatusValue != null) {
                    Table.nativeSetString(nativePtr, aVar.f35761g, jCreateRow, entryRequestTicketStatusValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35761g, jCreateRow, false);
                }
                String ticketMessage = entryRequestTicketStatusInfo.getTicketMessage();
                if (ticketMessage != null) {
                    Table.nativeSetString(nativePtr, aVar.f35762h, jCreateRow, ticketMessage, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35762h, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_EntryRequestTicketStatusInfoRealmProxy Tn(AbstractC3452a abstractC3452a, io.realm.internal.q qVar) {
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        dVar.g(abstractC3452a, qVar, abstractC3452a.W().h(EntryRequestTicketStatusInfo.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_EntryRequestTicketStatusInfoRealmProxy jp_tokyodisneyresort_portalapp_domain_data_entryrequestticketstatusinforealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_EntryRequestTicketStatusInfoRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_entryrequestticketstatusinforealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestTicketStatusInfo, io.realm.Y1
    public void Df(String str) {
        if (!this.f35758f.g()) {
            this.f35758f.e().i();
            if (str == null) {
                this.f35758f.f().n(this.f35757e.f35761g);
                return;
            } else {
                this.f35758f.f().a(this.f35757e.f35761g, str);
                return;
            }
        }
        if (this.f35758f.c()) {
            io.realm.internal.q qVarF = this.f35758f.f();
            if (str == null) {
                qVarF.b().N(this.f35757e.f35761g, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f35757e.f35761g, qVarF.S(), str, true);
            }
        }
    }

    @Override // io.realm.internal.o
    public J<?> Kd() {
        return this.f35758f;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestTicketStatusInfo, io.realm.Y1
    /* JADX INFO: renamed from: L5 */
    public String getTicketStatus() {
        this.f35758f.e().i();
        return this.f35758f.f().O(this.f35757e.f35760f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestTicketStatusInfo, io.realm.Y1
    public void P4(String str) {
        if (!this.f35758f.g()) {
            this.f35758f.e().i();
            if (str == null) {
                this.f35758f.f().n(this.f35757e.f35760f);
                return;
            } else {
                this.f35758f.f().a(this.f35757e.f35760f, str);
                return;
            }
        }
        if (this.f35758f.c()) {
            io.realm.internal.q qVarF = this.f35758f.f();
            if (str == null) {
                qVarF.b().N(this.f35757e.f35760f, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f35757e.f35760f, qVarF.S(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestTicketStatusInfo, io.realm.Y1
    /* JADX INFO: renamed from: Zk */
    public String getTicketMessage() {
        this.f35758f.e().i();
        return this.f35758f.f().O(this.f35757e.f35762h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestTicketStatusInfo, io.realm.Y1
    public void c1(String str) {
        if (!this.f35758f.g()) {
            this.f35758f.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'encryptTicketNo' to null.");
            }
            this.f35758f.f().a(this.f35757e.f35759e, str);
            return;
        }
        if (this.f35758f.c()) {
            io.realm.internal.q qVarF = this.f35758f.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'encryptTicketNo' to null.");
            }
            qVarF.b().O(this.f35757e.f35759e, qVarF.S(), str, true);
        }
    }

    @Override // io.realm.internal.o
    public void jj() {
        if (this.f35758f != null) {
            return;
        }
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        this.f35757e = (a) dVar.c();
        J<EntryRequestTicketStatusInfo> j10 = new J<>(this);
        this.f35758f = j10;
        j10.m(dVar.e());
        this.f35758f.n(dVar.f());
        this.f35758f.j(dVar.b());
        this.f35758f.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestTicketStatusInfo, io.realm.Y1
    /* JADX INFO: renamed from: l1 */
    public String getEncryptTicketNo() {
        this.f35758f.e().i();
        return this.f35758f.f().O(this.f35757e.f35759e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestTicketStatusInfo, io.realm.Y1
    public void nh(String str) {
        if (!this.f35758f.g()) {
            this.f35758f.e().i();
            if (str == null) {
                this.f35758f.f().n(this.f35757e.f35762h);
                return;
            } else {
                this.f35758f.f().a(this.f35757e.f35762h, str);
                return;
            }
        }
        if (this.f35758f.c()) {
            io.realm.internal.q qVarF = this.f35758f.f();
            if (str == null) {
                qVarF.b().N(this.f35757e.f35762h, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f35757e.f35762h, qVarF.S(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestTicketStatusInfo, io.realm.Y1
    /* JADX INFO: renamed from: t9 */
    public String getEntryRequestTicketStatusValue() {
        this.f35758f.e().i();
        return this.f35758f.f().O(this.f35757e.f35761g);
    }
}

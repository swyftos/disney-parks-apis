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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_EntryRequestTicketStatusInfoRealmProxy extends EntryRequestTicketStatusInfo implements io.realm.internal.o, X1 {
    private static final OsObjectSchemaInfo g = hn();
    private a e;
    private J<EntryRequestTicketStatusInfo> f;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;

        a(OsSchemaInfo osSchemaInfo) {
            super(4);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("EntryRequestTicketStatusInfo");
            this.e = a("encryptTicketNo", "encryptTicketNo", osObjectSchemaInfoB);
            this.f = a("ticketStatus", "ticketStatus", osObjectSchemaInfoB);
            this.g = a("entryRequestTicketStatusValue", "entryRequestTicketStatusValue", osObjectSchemaInfoB);
            this.h = a("ticketMessage", "ticketMessage", osObjectSchemaInfoB);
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

    jp_tokyodisneyresort_portalapp_domain_data_EntryRequestTicketStatusInfoRealmProxy() {
        this.f.k();
    }

    public static EntryRequestTicketStatusInfo dn(M m, a aVar, EntryRequestTicketStatusInfo entryRequestTicketStatusInfo, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(entryRequestTicketStatusInfo);
        if (oVar != null) {
            return (EntryRequestTicketStatusInfo) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(EntryRequestTicketStatusInfo.class), set);
        osObjectBuilder.n1(aVar.e, entryRequestTicketStatusInfo.getEncryptTicketNo());
        osObjectBuilder.n1(aVar.f, entryRequestTicketStatusInfo.getTicketStatus());
        osObjectBuilder.n1(aVar.g, entryRequestTicketStatusInfo.getEntryRequestTicketStatusValue());
        osObjectBuilder.n1(aVar.h, entryRequestTicketStatusInfo.getTicketMessage());
        jp_tokyodisneyresort_portalapp_domain_data_EntryRequestTicketStatusInfoRealmProxy jp_tokyodisneyresort_portalapp_domain_data_entryrequestticketstatusinforealmproxyNn = nn(m, osObjectBuilder.o1());
        map.put(entryRequestTicketStatusInfo, jp_tokyodisneyresort_portalapp_domain_data_entryrequestticketstatusinforealmproxyNn);
        return jp_tokyodisneyresort_portalapp_domain_data_entryrequestticketstatusinforealmproxyNn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static EntryRequestTicketStatusInfo en(M m, a aVar, EntryRequestTicketStatusInfo entryRequestTicketStatusInfo, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((entryRequestTicketStatusInfo instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entryRequestTicketStatusInfo)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entryRequestTicketStatusInfo;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return entryRequestTicketStatusInfo;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(entryRequestTicketStatusInfo);
        return z2 != null ? (EntryRequestTicketStatusInfo) z2 : dn(m, aVar, entryRequestTicketStatusInfo, z, map, set);
    }

    public static a fn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static EntryRequestTicketStatusInfo gn(EntryRequestTicketStatusInfo entryRequestTicketStatusInfo, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        EntryRequestTicketStatusInfo entryRequestTicketStatusInfo2;
        if (i > i2 || entryRequestTicketStatusInfo == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(entryRequestTicketStatusInfo);
        if (aVar == null) {
            entryRequestTicketStatusInfo2 = new EntryRequestTicketStatusInfo();
            map.put(entryRequestTicketStatusInfo, new io.realm.internal.o.a<>(i, entryRequestTicketStatusInfo2));
        } else {
            if (i >= aVar.a) {
                return (EntryRequestTicketStatusInfo) aVar.b;
            }
            EntryRequestTicketStatusInfo entryRequestTicketStatusInfo3 = (EntryRequestTicketStatusInfo) aVar.b;
            aVar.a = i;
            entryRequestTicketStatusInfo2 = entryRequestTicketStatusInfo3;
        }
        entryRequestTicketStatusInfo2.c1(entryRequestTicketStatusInfo.getEncryptTicketNo());
        entryRequestTicketStatusInfo2.P4(entryRequestTicketStatusInfo.getTicketStatus());
        entryRequestTicketStatusInfo2.nf(entryRequestTicketStatusInfo.getEntryRequestTicketStatusValue());
        entryRequestTicketStatusInfo2.Ug(entryRequestTicketStatusInfo.getTicketMessage());
        return entryRequestTicketStatusInfo2;
    }

    private static OsObjectSchemaInfo hn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "EntryRequestTicketStatusInfo", false, 4, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "encryptTicketNo", realmFieldType, false, false, true);
        bVar.b("", "ticketStatus", realmFieldType, false, false, false);
        bVar.b("", "entryRequestTicketStatusValue", realmFieldType, false, false, false);
        bVar.b("", "ticketMessage", realmFieldType, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo in() {
        return g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long jn(M m, EntryRequestTicketStatusInfo entryRequestTicketStatusInfo, Map<Z, Long> map) {
        if ((entryRequestTicketStatusInfo instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entryRequestTicketStatusInfo)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entryRequestTicketStatusInfo;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(EntryRequestTicketStatusInfo.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntryRequestTicketStatusInfo.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(entryRequestTicketStatusInfo, Long.valueOf(jCreateRow));
        String encryptTicketNo = entryRequestTicketStatusInfo.getEncryptTicketNo();
        if (encryptTicketNo != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, encryptTicketNo, false);
        }
        String ticketStatus = entryRequestTicketStatusInfo.getTicketStatus();
        if (ticketStatus != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, ticketStatus, false);
        }
        String entryRequestTicketStatusValue = entryRequestTicketStatusInfo.getEntryRequestTicketStatusValue();
        if (entryRequestTicketStatusValue != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, entryRequestTicketStatusValue, false);
        }
        String ticketMessage = entryRequestTicketStatusInfo.getTicketMessage();
        if (ticketMessage != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, ticketMessage, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void kn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(EntryRequestTicketStatusInfo.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntryRequestTicketStatusInfo.class);
        while (it.hasNext()) {
            EntryRequestTicketStatusInfo entryRequestTicketStatusInfo = (EntryRequestTicketStatusInfo) it.next();
            if (!map.containsKey(entryRequestTicketStatusInfo)) {
                if ((entryRequestTicketStatusInfo instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entryRequestTicketStatusInfo)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) entryRequestTicketStatusInfo;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(entryRequestTicketStatusInfo, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(entryRequestTicketStatusInfo, Long.valueOf(jCreateRow));
                String encryptTicketNo = entryRequestTicketStatusInfo.getEncryptTicketNo();
                if (encryptTicketNo != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, encryptTicketNo, false);
                }
                String ticketStatus = entryRequestTicketStatusInfo.getTicketStatus();
                if (ticketStatus != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, ticketStatus, false);
                }
                String entryRequestTicketStatusValue = entryRequestTicketStatusInfo.getEntryRequestTicketStatusValue();
                if (entryRequestTicketStatusValue != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, entryRequestTicketStatusValue, false);
                }
                String ticketMessage = entryRequestTicketStatusInfo.getTicketMessage();
                if (ticketMessage != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, ticketMessage, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long ln(M m, EntryRequestTicketStatusInfo entryRequestTicketStatusInfo, Map<Z, Long> map) {
        if ((entryRequestTicketStatusInfo instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entryRequestTicketStatusInfo)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entryRequestTicketStatusInfo;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(EntryRequestTicketStatusInfo.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntryRequestTicketStatusInfo.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(entryRequestTicketStatusInfo, Long.valueOf(jCreateRow));
        String encryptTicketNo = entryRequestTicketStatusInfo.getEncryptTicketNo();
        if (encryptTicketNo != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, encryptTicketNo, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        String ticketStatus = entryRequestTicketStatusInfo.getTicketStatus();
        if (ticketStatus != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, ticketStatus, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        String entryRequestTicketStatusValue = entryRequestTicketStatusInfo.getEntryRequestTicketStatusValue();
        if (entryRequestTicketStatusValue != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, entryRequestTicketStatusValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        }
        String ticketMessage = entryRequestTicketStatusInfo.getTicketMessage();
        if (ticketMessage != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, ticketMessage, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void mn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(EntryRequestTicketStatusInfo.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntryRequestTicketStatusInfo.class);
        while (it.hasNext()) {
            EntryRequestTicketStatusInfo entryRequestTicketStatusInfo = (EntryRequestTicketStatusInfo) it.next();
            if (!map.containsKey(entryRequestTicketStatusInfo)) {
                if ((entryRequestTicketStatusInfo instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entryRequestTicketStatusInfo)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) entryRequestTicketStatusInfo;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(entryRequestTicketStatusInfo, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(entryRequestTicketStatusInfo, Long.valueOf(jCreateRow));
                String encryptTicketNo = entryRequestTicketStatusInfo.getEncryptTicketNo();
                if (encryptTicketNo != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, encryptTicketNo, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                String ticketStatus = entryRequestTicketStatusInfo.getTicketStatus();
                if (ticketStatus != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, ticketStatus, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                String entryRequestTicketStatusValue = entryRequestTicketStatusInfo.getEntryRequestTicketStatusValue();
                if (entryRequestTicketStatusValue != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, entryRequestTicketStatusValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
                String ticketMessage = entryRequestTicketStatusInfo.getTicketMessage();
                if (ticketMessage != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, ticketMessage, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_EntryRequestTicketStatusInfoRealmProxy nn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(EntryRequestTicketStatusInfo.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_EntryRequestTicketStatusInfoRealmProxy jp_tokyodisneyresort_portalapp_domain_data_entryrequestticketstatusinforealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_EntryRequestTicketStatusInfoRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_entryrequestticketstatusinforealmproxy;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.f != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.e = (a) dVar.c();
        J<EntryRequestTicketStatusInfo> j = new J<>(this);
        this.f = j;
        j.m(dVar.e());
        this.f.n(dVar.f());
        this.f.j(dVar.b());
        this.f.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestTicketStatusInfo, io.realm.X1
    /* JADX INFO: renamed from: L5 */
    public String getTicketStatus() {
        this.f.e().i();
        return this.f.f().O(this.e.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestTicketStatusInfo, io.realm.X1
    public void P4(String str) {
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestTicketStatusInfo, io.realm.X1
    public void Ug(String str) {
        if (!this.f.g()) {
            this.f.e().i();
            if (str == null) {
                this.f.f().n(this.e.h);
                return;
            } else {
                this.f.f().a(this.e.h, str);
                return;
            }
        }
        if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            if (str == null) {
                qVarF.b().N(this.e.h, qVarF.T(), true);
            } else {
                qVarF.b().O(this.e.h, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestTicketStatusInfo, io.realm.X1
    public void c1(String str) {
        if (!this.f.g()) {
            this.f.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'encryptTicketNo' to null.");
            }
            this.f.f().a(this.e.e, str);
            return;
        }
        if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'encryptTicketNo' to null.");
            }
            qVarF.b().O(this.e.e, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestTicketStatusInfo, io.realm.X1
    /* JADX INFO: renamed from: l1 */
    public String getEncryptTicketNo() {
        this.f.e().i();
        return this.f.f().O(this.e.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestTicketStatusInfo, io.realm.X1
    public void nf(String str) {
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestTicketStatusInfo, io.realm.X1
    /* JADX INFO: renamed from: p9 */
    public String getEntryRequestTicketStatusValue() {
        this.f.e().i();
        return this.f.f().O(this.e.g);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.f;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestTicketStatusInfo, io.realm.X1
    /* JADX INFO: renamed from: yk */
    public String getTicketMessage() {
        this.f.e().i();
        return this.f.f().O(this.e.h);
    }
}

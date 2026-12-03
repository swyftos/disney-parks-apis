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
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PartyGroupInvitationResponse;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_apis_responses_PartyGroupInvitationResponseRealmProxy extends PartyGroupInvitationResponse implements io.realm.internal.o, J0 {
    private static final OsObjectSchemaInfo d = en();
    private a b;
    private J<PartyGroupInvitationResponse> c;

    static final class a extends io.realm.internal.c {
        long e;

        a(OsSchemaInfo osSchemaInfo) {
            super(1);
            this.e = a("invitationCode", "invitationCode", osSchemaInfo.b("PartyGroupInvitationResponse"));
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            ((a) cVar2).e = ((a) cVar).e;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_apis_responses_PartyGroupInvitationResponseRealmProxy() {
        this.c.k();
    }

    public static PartyGroupInvitationResponse an(M m, a aVar, PartyGroupInvitationResponse partyGroupInvitationResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(partyGroupInvitationResponse);
        if (oVar != null) {
            return (PartyGroupInvitationResponse) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(PartyGroupInvitationResponse.class), set);
        osObjectBuilder.n1(aVar.e, partyGroupInvitationResponse.getInvitationCode());
        jp_tokyodisneyresort_portalapp_domain_apis_responses_PartyGroupInvitationResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_partygroupinvitationresponserealmproxyKn = kn(m, osObjectBuilder.o1());
        map.put(partyGroupInvitationResponse, jp_tokyodisneyresort_portalapp_domain_apis_responses_partygroupinvitationresponserealmproxyKn);
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_partygroupinvitationresponserealmproxyKn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PartyGroupInvitationResponse bn(M m, a aVar, PartyGroupInvitationResponse partyGroupInvitationResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((partyGroupInvitationResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(partyGroupInvitationResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) partyGroupInvitationResponse;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return partyGroupInvitationResponse;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(partyGroupInvitationResponse);
        return z2 != null ? (PartyGroupInvitationResponse) z2 : an(m, aVar, partyGroupInvitationResponse, z, map, set);
    }

    public static a cn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PartyGroupInvitationResponse dn(PartyGroupInvitationResponse partyGroupInvitationResponse, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        PartyGroupInvitationResponse partyGroupInvitationResponse2;
        if (i > i2 || partyGroupInvitationResponse == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(partyGroupInvitationResponse);
        if (aVar == null) {
            partyGroupInvitationResponse2 = new PartyGroupInvitationResponse();
            map.put(partyGroupInvitationResponse, new io.realm.internal.o.a<>(i, partyGroupInvitationResponse2));
        } else {
            if (i >= aVar.a) {
                return (PartyGroupInvitationResponse) aVar.b;
            }
            PartyGroupInvitationResponse partyGroupInvitationResponse3 = (PartyGroupInvitationResponse) aVar.b;
            aVar.a = i;
            partyGroupInvitationResponse2 = partyGroupInvitationResponse3;
        }
        partyGroupInvitationResponse2.ng(partyGroupInvitationResponse.getInvitationCode());
        return partyGroupInvitationResponse2;
    }

    private static OsObjectSchemaInfo en() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "PartyGroupInvitationResponse", false, 1, 0);
        bVar.b("", "invitationCode", RealmFieldType.STRING, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo fn() {
        return d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long gn(M m, PartyGroupInvitationResponse partyGroupInvitationResponse, Map<Z, Long> map) {
        if ((partyGroupInvitationResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(partyGroupInvitationResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) partyGroupInvitationResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PartyGroupInvitationResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PartyGroupInvitationResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(partyGroupInvitationResponse, Long.valueOf(jCreateRow));
        String invitationCode = partyGroupInvitationResponse.getInvitationCode();
        if (invitationCode != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, invitationCode, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void hn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PartyGroupInvitationResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PartyGroupInvitationResponse.class);
        while (it.hasNext()) {
            PartyGroupInvitationResponse partyGroupInvitationResponse = (PartyGroupInvitationResponse) it.next();
            if (!map.containsKey(partyGroupInvitationResponse)) {
                if ((partyGroupInvitationResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(partyGroupInvitationResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) partyGroupInvitationResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(partyGroupInvitationResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(partyGroupInvitationResponse, Long.valueOf(jCreateRow));
                String invitationCode = partyGroupInvitationResponse.getInvitationCode();
                if (invitationCode != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, invitationCode, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long in(M m, PartyGroupInvitationResponse partyGroupInvitationResponse, Map<Z, Long> map) {
        if ((partyGroupInvitationResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(partyGroupInvitationResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) partyGroupInvitationResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PartyGroupInvitationResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PartyGroupInvitationResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(partyGroupInvitationResponse, Long.valueOf(jCreateRow));
        String invitationCode = partyGroupInvitationResponse.getInvitationCode();
        if (invitationCode != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, invitationCode, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void jn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PartyGroupInvitationResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PartyGroupInvitationResponse.class);
        while (it.hasNext()) {
            PartyGroupInvitationResponse partyGroupInvitationResponse = (PartyGroupInvitationResponse) it.next();
            if (!map.containsKey(partyGroupInvitationResponse)) {
                if ((partyGroupInvitationResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(partyGroupInvitationResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) partyGroupInvitationResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(partyGroupInvitationResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(partyGroupInvitationResponse, Long.valueOf(jCreateRow));
                String invitationCode = partyGroupInvitationResponse.getInvitationCode();
                if (invitationCode != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, invitationCode, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_apis_responses_PartyGroupInvitationResponseRealmProxy kn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(PartyGroupInvitationResponse.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_apis_responses_PartyGroupInvitationResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_partygroupinvitationresponserealmproxy = new jp_tokyodisneyresort_portalapp_domain_apis_responses_PartyGroupInvitationResponseRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_partygroupinvitationresponserealmproxy;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.c != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.b = (a) dVar.c();
        J<PartyGroupInvitationResponse> j = new J<>(this);
        this.c = j;
        j.m(dVar.e());
        this.c.n(dVar.f());
        this.c.j(dVar.b());
        this.c.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PartyGroupInvitationResponse, io.realm.J0
    /* JADX INFO: renamed from: b7 */
    public String getInvitationCode() {
        this.c.e().i();
        return this.c.f().O(this.b.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PartyGroupInvitationResponse, io.realm.J0
    public void ng(String str) {
        if (!this.c.g()) {
            this.c.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'invitationCode' to null.");
            }
            this.c.f().a(this.b.e, str);
            return;
        }
        if (this.c.c()) {
            io.realm.internal.q qVarF = this.c.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'invitationCode' to null.");
            }
            qVarF.b().O(this.b.e, qVarF.T(), str, true);
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.c;
    }
}

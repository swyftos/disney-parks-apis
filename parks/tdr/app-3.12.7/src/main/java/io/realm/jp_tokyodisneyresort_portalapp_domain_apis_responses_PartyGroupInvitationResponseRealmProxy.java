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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_apis_responses_PartyGroupInvitationResponseRealmProxy extends PartyGroupInvitationResponse implements io.realm.internal.o, J0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final OsObjectSchemaInfo f35095d = Kn();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f35096b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private J<PartyGroupInvitationResponse> f35097c;

    static final class a extends io.realm.internal.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f35098e;

        a(OsSchemaInfo osSchemaInfo) {
            super(1);
            this.f35098e = a("invitationCode", "invitationCode", osSchemaInfo.b("PartyGroupInvitationResponse"));
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            ((a) cVar2).f35098e = ((a) cVar).f35098e;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_apis_responses_PartyGroupInvitationResponseRealmProxy() {
        this.f35097c.k();
    }

    public static PartyGroupInvitationResponse Gn(M m10, a aVar, PartyGroupInvitationResponse partyGroupInvitationResponse, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        io.realm.internal.o oVar = map.get(partyGroupInvitationResponse);
        if (oVar != null) {
            return (PartyGroupInvitationResponse) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m10.n1(PartyGroupInvitationResponse.class), set);
        osObjectBuilder.n1(aVar.f35098e, partyGroupInvitationResponse.getInvitationCode());
        jp_tokyodisneyresort_portalapp_domain_apis_responses_PartyGroupInvitationResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_partygroupinvitationresponserealmproxyQn = Qn(m10, osObjectBuilder.o1());
        map.put(partyGroupInvitationResponse, jp_tokyodisneyresort_portalapp_domain_apis_responses_partygroupinvitationresponserealmproxyQn);
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_partygroupinvitationresponserealmproxyQn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PartyGroupInvitationResponse Hn(M m10, a aVar, PartyGroupInvitationResponse partyGroupInvitationResponse, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        if ((partyGroupInvitationResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(partyGroupInvitationResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) partyGroupInvitationResponse;
            if (oVar.Kd().e() != null) {
                AbstractC3452a abstractC3452aE = oVar.Kd().e();
                if (abstractC3452aE.f34658b != m10.f34658b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC3452aE.getPath().equals(m10.getPath())) {
                    return partyGroupInvitationResponse;
                }
            }
        }
        AbstractC3452a.f34656k.get();
        Z z11 = (io.realm.internal.o) map.get(partyGroupInvitationResponse);
        return z11 != null ? (PartyGroupInvitationResponse) z11 : Gn(m10, aVar, partyGroupInvitationResponse, z10, map, set);
    }

    public static a In(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PartyGroupInvitationResponse Jn(PartyGroupInvitationResponse partyGroupInvitationResponse, int i10, int i11, Map<Z, io.realm.internal.o.a<Z>> map) {
        PartyGroupInvitationResponse partyGroupInvitationResponse2;
        if (i10 > i11 || partyGroupInvitationResponse == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(partyGroupInvitationResponse);
        if (aVar == null) {
            partyGroupInvitationResponse2 = new PartyGroupInvitationResponse();
            map.put(partyGroupInvitationResponse, new io.realm.internal.o.a<>(i10, partyGroupInvitationResponse2));
        } else {
            if (i10 >= aVar.f34852a) {
                return (PartyGroupInvitationResponse) aVar.f34853b;
            }
            PartyGroupInvitationResponse partyGroupInvitationResponse3 = (PartyGroupInvitationResponse) aVar.f34853b;
            aVar.f34852a = i10;
            partyGroupInvitationResponse2 = partyGroupInvitationResponse3;
        }
        partyGroupInvitationResponse2.Eg(partyGroupInvitationResponse.getInvitationCode());
        return partyGroupInvitationResponse2;
    }

    private static OsObjectSchemaInfo Kn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "PartyGroupInvitationResponse", false, 1, 0);
        bVar.b("", "invitationCode", RealmFieldType.STRING, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo Ln() {
        return f35095d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Mn(M m10, PartyGroupInvitationResponse partyGroupInvitationResponse, Map<Z, Long> map) {
        if ((partyGroupInvitationResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(partyGroupInvitationResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) partyGroupInvitationResponse;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(PartyGroupInvitationResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(PartyGroupInvitationResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(partyGroupInvitationResponse, Long.valueOf(jCreateRow));
        String invitationCode = partyGroupInvitationResponse.getInvitationCode();
        if (invitationCode != null) {
            Table.nativeSetString(nativePtr, aVar.f35098e, jCreateRow, invitationCode, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Nn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(PartyGroupInvitationResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(PartyGroupInvitationResponse.class);
        while (it.hasNext()) {
            PartyGroupInvitationResponse partyGroupInvitationResponse = (PartyGroupInvitationResponse) it.next();
            if (!map.containsKey(partyGroupInvitationResponse)) {
                if ((partyGroupInvitationResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(partyGroupInvitationResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) partyGroupInvitationResponse;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(partyGroupInvitationResponse, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(partyGroupInvitationResponse, Long.valueOf(jCreateRow));
                String invitationCode = partyGroupInvitationResponse.getInvitationCode();
                if (invitationCode != null) {
                    Table.nativeSetString(nativePtr, aVar.f35098e, jCreateRow, invitationCode, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long On(M m10, PartyGroupInvitationResponse partyGroupInvitationResponse, Map<Z, Long> map) {
        if ((partyGroupInvitationResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(partyGroupInvitationResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) partyGroupInvitationResponse;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(PartyGroupInvitationResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(PartyGroupInvitationResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(partyGroupInvitationResponse, Long.valueOf(jCreateRow));
        String invitationCode = partyGroupInvitationResponse.getInvitationCode();
        if (invitationCode != null) {
            Table.nativeSetString(nativePtr, aVar.f35098e, jCreateRow, invitationCode, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.f35098e, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Pn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(PartyGroupInvitationResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(PartyGroupInvitationResponse.class);
        while (it.hasNext()) {
            PartyGroupInvitationResponse partyGroupInvitationResponse = (PartyGroupInvitationResponse) it.next();
            if (!map.containsKey(partyGroupInvitationResponse)) {
                if ((partyGroupInvitationResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(partyGroupInvitationResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) partyGroupInvitationResponse;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(partyGroupInvitationResponse, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(partyGroupInvitationResponse, Long.valueOf(jCreateRow));
                String invitationCode = partyGroupInvitationResponse.getInvitationCode();
                if (invitationCode != null) {
                    Table.nativeSetString(nativePtr, aVar.f35098e, jCreateRow, invitationCode, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35098e, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_apis_responses_PartyGroupInvitationResponseRealmProxy Qn(AbstractC3452a abstractC3452a, io.realm.internal.q qVar) {
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        dVar.g(abstractC3452a, qVar, abstractC3452a.W().h(PartyGroupInvitationResponse.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_apis_responses_PartyGroupInvitationResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_partygroupinvitationresponserealmproxy = new jp_tokyodisneyresort_portalapp_domain_apis_responses_PartyGroupInvitationResponseRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_partygroupinvitationresponserealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PartyGroupInvitationResponse, io.realm.J0
    public void Eg(String str) {
        if (!this.f35097c.g()) {
            this.f35097c.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'invitationCode' to null.");
            }
            this.f35097c.f().a(this.f35096b.f35098e, str);
            return;
        }
        if (this.f35097c.c()) {
            io.realm.internal.q qVarF = this.f35097c.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'invitationCode' to null.");
            }
            qVarF.b().O(this.f35096b.f35098e, qVarF.S(), str, true);
        }
    }

    @Override // io.realm.internal.o
    public J<?> Kd() {
        return this.f35097c;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PartyGroupInvitationResponse, io.realm.J0
    /* JADX INFO: renamed from: c7 */
    public String getInvitationCode() {
        this.f35097c.e().i();
        return this.f35097c.f().O(this.f35096b.f35098e);
    }

    @Override // io.realm.internal.o
    public void jj() {
        if (this.f35097c != null) {
            return;
        }
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        this.f35096b = (a) dVar.c();
        J<PartyGroupInvitationResponse> j10 = new J<>(this);
        this.f35097c = j10;
        j10.m(dVar.e());
        this.f35097c.n(dVar.f());
        this.f35097c.j(dVar.b());
        this.f35097c.l(dVar.d());
    }
}

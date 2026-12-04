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
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PartyGroupResponse;
import jp.tokyodisneyresort.portalapp.domain.data.PartyGroup;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_apis_responses_PartyGroupResponseRealmProxy extends PartyGroupResponse implements io.realm.internal.o, L0 {
    private static final OsObjectSchemaInfo d = en();
    private a b;
    private J<PartyGroupResponse> c;

    static final class a extends io.realm.internal.c {
        long e;

        a(OsSchemaInfo osSchemaInfo) {
            super(1);
            this.e = a("partyGroup", "partyGroup", osSchemaInfo.b("PartyGroupResponse"));
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            ((a) cVar2).e = ((a) cVar).e;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_apis_responses_PartyGroupResponseRealmProxy() {
        this.c.k();
    }

    public static PartyGroupResponse an(M m, a aVar, PartyGroupResponse partyGroupResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(partyGroupResponse);
        if (oVar != null) {
            return (PartyGroupResponse) oVar;
        }
        jp_tokyodisneyresort_portalapp_domain_apis_responses_PartyGroupResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_partygroupresponserealmproxyKn = kn(m, new OsObjectBuilder(m.n1(PartyGroupResponse.class), set).o1());
        map.put(partyGroupResponse, jp_tokyodisneyresort_portalapp_domain_apis_responses_partygroupresponserealmproxyKn);
        PartyGroup partyGroup = partyGroupResponse.getPartyGroup();
        if (partyGroup == null) {
            jp_tokyodisneyresort_portalapp_domain_apis_responses_partygroupresponserealmproxyKn.Kk(null);
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_partygroupresponserealmproxyKn;
        }
        PartyGroup partyGroup2 = (PartyGroup) map.get(partyGroup);
        if (partyGroup2 != null) {
            jp_tokyodisneyresort_portalapp_domain_apis_responses_partygroupresponserealmproxyKn.Kk(partyGroup2);
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_partygroupresponserealmproxyKn;
        }
        jp_tokyodisneyresort_portalapp_domain_apis_responses_partygroupresponserealmproxyKn.Kk(jp_tokyodisneyresort_portalapp_domain_data_PartyGroupRealmProxy.dn(m, (jp_tokyodisneyresort_portalapp_domain_data_PartyGroupRealmProxy.a) m.Y().h(PartyGroup.class), partyGroup, z, map, set));
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_partygroupresponserealmproxyKn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PartyGroupResponse bn(M m, a aVar, PartyGroupResponse partyGroupResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((partyGroupResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(partyGroupResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) partyGroupResponse;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return partyGroupResponse;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(partyGroupResponse);
        return z2 != null ? (PartyGroupResponse) z2 : an(m, aVar, partyGroupResponse, z, map, set);
    }

    public static a cn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PartyGroupResponse dn(PartyGroupResponse partyGroupResponse, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        PartyGroupResponse partyGroupResponse2;
        if (i > i2 || partyGroupResponse == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(partyGroupResponse);
        if (aVar == null) {
            partyGroupResponse2 = new PartyGroupResponse();
            map.put(partyGroupResponse, new io.realm.internal.o.a<>(i, partyGroupResponse2));
        } else {
            if (i >= aVar.a) {
                return (PartyGroupResponse) aVar.b;
            }
            PartyGroupResponse partyGroupResponse3 = (PartyGroupResponse) aVar.b;
            aVar.a = i;
            partyGroupResponse2 = partyGroupResponse3;
        }
        partyGroupResponse2.Kk(jp_tokyodisneyresort_portalapp_domain_data_PartyGroupRealmProxy.fn(partyGroupResponse.getPartyGroup(), i + 1, i2, map));
        return partyGroupResponse2;
    }

    private static OsObjectSchemaInfo en() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "PartyGroupResponse", false, 1, 0);
        bVar.a("", "partyGroup", RealmFieldType.OBJECT, "PartyGroup");
        return bVar.d();
    }

    public static OsObjectSchemaInfo fn() {
        return d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long gn(M m, PartyGroupResponse partyGroupResponse, Map<Z, Long> map) {
        if ((partyGroupResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(partyGroupResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) partyGroupResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PartyGroupResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PartyGroupResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(partyGroupResponse, Long.valueOf(jCreateRow));
        PartyGroup partyGroup = partyGroupResponse.getPartyGroup();
        if (partyGroup != null) {
            Long lValueOf = map.get(partyGroup);
            if (lValueOf == null) {
                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PartyGroupRealmProxy.in(m, partyGroup, map));
            }
            Table.nativeSetLink(nativePtr, aVar.e, jCreateRow, lValueOf.longValue(), false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void hn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PartyGroupResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PartyGroupResponse.class);
        while (it.hasNext()) {
            PartyGroupResponse partyGroupResponse = (PartyGroupResponse) it.next();
            if (!map.containsKey(partyGroupResponse)) {
                if ((partyGroupResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(partyGroupResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) partyGroupResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(partyGroupResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(partyGroupResponse, Long.valueOf(jCreateRow));
                PartyGroup partyGroup = partyGroupResponse.getPartyGroup();
                if (partyGroup != null) {
                    Long lValueOf = map.get(partyGroup);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PartyGroupRealmProxy.in(m, partyGroup, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.e, jCreateRow, lValueOf.longValue(), false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long in(M m, PartyGroupResponse partyGroupResponse, Map<Z, Long> map) {
        if ((partyGroupResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(partyGroupResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) partyGroupResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PartyGroupResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PartyGroupResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(partyGroupResponse, Long.valueOf(jCreateRow));
        PartyGroup partyGroup = partyGroupResponse.getPartyGroup();
        if (partyGroup == null) {
            Table.nativeNullifyLink(nativePtr, aVar.e, jCreateRow);
            return jCreateRow;
        }
        Long lValueOf = map.get(partyGroup);
        if (lValueOf == null) {
            lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PartyGroupRealmProxy.kn(m, partyGroup, map));
        }
        Table.nativeSetLink(nativePtr, aVar.e, jCreateRow, lValueOf.longValue(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void jn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PartyGroupResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PartyGroupResponse.class);
        while (it.hasNext()) {
            PartyGroupResponse partyGroupResponse = (PartyGroupResponse) it.next();
            if (!map.containsKey(partyGroupResponse)) {
                if ((partyGroupResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(partyGroupResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) partyGroupResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(partyGroupResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(partyGroupResponse, Long.valueOf(jCreateRow));
                PartyGroup partyGroup = partyGroupResponse.getPartyGroup();
                if (partyGroup != null) {
                    Long lValueOf = map.get(partyGroup);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PartyGroupRealmProxy.kn(m, partyGroup, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.e, jCreateRow, lValueOf.longValue(), false);
                } else {
                    Table.nativeNullifyLink(nativePtr, aVar.e, jCreateRow);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_apis_responses_PartyGroupResponseRealmProxy kn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(PartyGroupResponse.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_apis_responses_PartyGroupResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_partygroupresponserealmproxy = new jp_tokyodisneyresort_portalapp_domain_apis_responses_PartyGroupResponseRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_partygroupresponserealmproxy;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.c != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.b = (a) dVar.c();
        J<PartyGroupResponse> j = new J<>(this);
        this.c = j;
        j.m(dVar.e());
        this.c.n(dVar.f());
        this.c.j(dVar.b());
        this.c.l(dVar.d());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PartyGroupResponse, io.realm.L0
    public void Kk(PartyGroup partyGroup) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.c.e();
        if (!this.c.g()) {
            this.c.e().i();
            if (partyGroup == 0) {
                this.c.f().J(this.b.e);
                return;
            } else {
                this.c.b(partyGroup);
                this.c.f().i(this.b.e, ((io.realm.internal.o) partyGroup).wd().f().T());
                return;
            }
        }
        if (this.c.c()) {
            if (this.c.d().contains("partyGroup")) {
                abstractC1490c0 = partyGroup;
                return;
            }
            if (partyGroup != 0) {
                boolean zWm = AbstractC1490c0.Wm(partyGroup);
                abstractC1490c0 = partyGroup;
                if (!zWm) {
                    abstractC1490c0 = (PartyGroup) m.Z0(partyGroup, new EnumC1610u[0]);
                }
            }
            io.realm.internal.q qVarF = this.c.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.b.e);
            } else {
                this.c.b(abstractC1490c0);
                qVarF.b().L(this.b.e, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.PartyGroupResponse, io.realm.L0
    /* JADX INFO: renamed from: Ri */
    public PartyGroup getPartyGroup() {
        this.c.e().i();
        if (this.c.f().N(this.b.e)) {
            return null;
        }
        return (PartyGroup) this.c.e().Q(PartyGroup.class, this.c.f().q(this.b.e), false, Collections.EMPTY_LIST);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.c;
    }
}

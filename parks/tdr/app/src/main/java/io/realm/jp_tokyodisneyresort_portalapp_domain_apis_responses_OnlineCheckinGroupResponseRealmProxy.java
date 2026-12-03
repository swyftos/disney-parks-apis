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
import jp.tokyodisneyresort.portalapp.domain.apis.responses.OnlineCheckinGroupResponse;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGroup;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_apis_responses_OnlineCheckinGroupResponseRealmProxy extends OnlineCheckinGroupResponse implements io.realm.internal.o, H0 {
    private static final OsObjectSchemaInfo d = en();
    private a b;
    private J<OnlineCheckinGroupResponse> c;

    static final class a extends io.realm.internal.c {
        long e;

        a(OsSchemaInfo osSchemaInfo) {
            super(1);
            this.e = a("onlineCheckinGroup", "onlineCheckinGroup", osSchemaInfo.b("OnlineCheckinGroupResponse"));
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            ((a) cVar2).e = ((a) cVar).e;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_apis_responses_OnlineCheckinGroupResponseRealmProxy() {
        this.c.k();
    }

    public static OnlineCheckinGroupResponse an(M m, a aVar, OnlineCheckinGroupResponse onlineCheckinGroupResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(onlineCheckinGroupResponse);
        if (oVar != null) {
            return (OnlineCheckinGroupResponse) oVar;
        }
        jp_tokyodisneyresort_portalapp_domain_apis_responses_OnlineCheckinGroupResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_onlinecheckingroupresponserealmproxyKn = kn(m, new OsObjectBuilder(m.n1(OnlineCheckinGroupResponse.class), set).o1());
        map.put(onlineCheckinGroupResponse, jp_tokyodisneyresort_portalapp_domain_apis_responses_onlinecheckingroupresponserealmproxyKn);
        OnlineCheckinGroup onlineCheckinGroup = onlineCheckinGroupResponse.getOnlineCheckinGroup();
        if (onlineCheckinGroup == null) {
            jp_tokyodisneyresort_portalapp_domain_apis_responses_onlinecheckingroupresponserealmproxyKn.j5(null);
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_onlinecheckingroupresponserealmproxyKn;
        }
        OnlineCheckinGroup onlineCheckinGroup2 = (OnlineCheckinGroup) map.get(onlineCheckinGroup);
        if (onlineCheckinGroup2 != null) {
            jp_tokyodisneyresort_portalapp_domain_apis_responses_onlinecheckingroupresponserealmproxyKn.j5(onlineCheckinGroup2);
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_onlinecheckingroupresponserealmproxyKn;
        }
        jp_tokyodisneyresort_portalapp_domain_apis_responses_onlinecheckingroupresponserealmproxyKn.j5(jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinGroupRealmProxy.fn(m, (jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinGroupRealmProxy.a) m.Y().h(OnlineCheckinGroup.class), onlineCheckinGroup, z, map, set));
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_onlinecheckingroupresponserealmproxyKn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static OnlineCheckinGroupResponse bn(M m, a aVar, OnlineCheckinGroupResponse onlineCheckinGroupResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((onlineCheckinGroupResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(onlineCheckinGroupResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) onlineCheckinGroupResponse;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return onlineCheckinGroupResponse;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(onlineCheckinGroupResponse);
        return z2 != null ? (OnlineCheckinGroupResponse) z2 : an(m, aVar, onlineCheckinGroupResponse, z, map, set);
    }

    public static a cn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static OnlineCheckinGroupResponse dn(OnlineCheckinGroupResponse onlineCheckinGroupResponse, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        OnlineCheckinGroupResponse onlineCheckinGroupResponse2;
        if (i > i2 || onlineCheckinGroupResponse == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(onlineCheckinGroupResponse);
        if (aVar == null) {
            onlineCheckinGroupResponse2 = new OnlineCheckinGroupResponse();
            map.put(onlineCheckinGroupResponse, new io.realm.internal.o.a<>(i, onlineCheckinGroupResponse2));
        } else {
            if (i >= aVar.a) {
                return (OnlineCheckinGroupResponse) aVar.b;
            }
            OnlineCheckinGroupResponse onlineCheckinGroupResponse3 = (OnlineCheckinGroupResponse) aVar.b;
            aVar.a = i;
            onlineCheckinGroupResponse2 = onlineCheckinGroupResponse3;
        }
        onlineCheckinGroupResponse2.j5(jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinGroupRealmProxy.hn(onlineCheckinGroupResponse.getOnlineCheckinGroup(), i + 1, i2, map));
        return onlineCheckinGroupResponse2;
    }

    private static OsObjectSchemaInfo en() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "OnlineCheckinGroupResponse", false, 1, 0);
        bVar.a("", "onlineCheckinGroup", RealmFieldType.OBJECT, "OnlineCheckinGroup");
        return bVar.d();
    }

    public static OsObjectSchemaInfo fn() {
        return d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long gn(M m, OnlineCheckinGroupResponse onlineCheckinGroupResponse, Map<Z, Long> map) {
        if ((onlineCheckinGroupResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(onlineCheckinGroupResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) onlineCheckinGroupResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(OnlineCheckinGroupResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(OnlineCheckinGroupResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(onlineCheckinGroupResponse, Long.valueOf(jCreateRow));
        OnlineCheckinGroup onlineCheckinGroup = onlineCheckinGroupResponse.getOnlineCheckinGroup();
        if (onlineCheckinGroup != null) {
            Long lValueOf = map.get(onlineCheckinGroup);
            if (lValueOf == null) {
                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinGroupRealmProxy.kn(m, onlineCheckinGroup, map));
            }
            Table.nativeSetLink(nativePtr, aVar.e, jCreateRow, lValueOf.longValue(), false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void hn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(OnlineCheckinGroupResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(OnlineCheckinGroupResponse.class);
        while (it.hasNext()) {
            OnlineCheckinGroupResponse onlineCheckinGroupResponse = (OnlineCheckinGroupResponse) it.next();
            if (!map.containsKey(onlineCheckinGroupResponse)) {
                if ((onlineCheckinGroupResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(onlineCheckinGroupResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) onlineCheckinGroupResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(onlineCheckinGroupResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(onlineCheckinGroupResponse, Long.valueOf(jCreateRow));
                OnlineCheckinGroup onlineCheckinGroup = onlineCheckinGroupResponse.getOnlineCheckinGroup();
                if (onlineCheckinGroup != null) {
                    Long lValueOf = map.get(onlineCheckinGroup);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinGroupRealmProxy.kn(m, onlineCheckinGroup, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.e, jCreateRow, lValueOf.longValue(), false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long in(M m, OnlineCheckinGroupResponse onlineCheckinGroupResponse, Map<Z, Long> map) {
        if ((onlineCheckinGroupResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(onlineCheckinGroupResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) onlineCheckinGroupResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(OnlineCheckinGroupResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(OnlineCheckinGroupResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(onlineCheckinGroupResponse, Long.valueOf(jCreateRow));
        OnlineCheckinGroup onlineCheckinGroup = onlineCheckinGroupResponse.getOnlineCheckinGroup();
        if (onlineCheckinGroup == null) {
            Table.nativeNullifyLink(nativePtr, aVar.e, jCreateRow);
            return jCreateRow;
        }
        Long lValueOf = map.get(onlineCheckinGroup);
        if (lValueOf == null) {
            lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinGroupRealmProxy.mn(m, onlineCheckinGroup, map));
        }
        Table.nativeSetLink(nativePtr, aVar.e, jCreateRow, lValueOf.longValue(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void jn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(OnlineCheckinGroupResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(OnlineCheckinGroupResponse.class);
        while (it.hasNext()) {
            OnlineCheckinGroupResponse onlineCheckinGroupResponse = (OnlineCheckinGroupResponse) it.next();
            if (!map.containsKey(onlineCheckinGroupResponse)) {
                if ((onlineCheckinGroupResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(onlineCheckinGroupResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) onlineCheckinGroupResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(onlineCheckinGroupResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(onlineCheckinGroupResponse, Long.valueOf(jCreateRow));
                OnlineCheckinGroup onlineCheckinGroup = onlineCheckinGroupResponse.getOnlineCheckinGroup();
                if (onlineCheckinGroup != null) {
                    Long lValueOf = map.get(onlineCheckinGroup);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinGroupRealmProxy.mn(m, onlineCheckinGroup, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.e, jCreateRow, lValueOf.longValue(), false);
                } else {
                    Table.nativeNullifyLink(nativePtr, aVar.e, jCreateRow);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_apis_responses_OnlineCheckinGroupResponseRealmProxy kn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(OnlineCheckinGroupResponse.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_apis_responses_OnlineCheckinGroupResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_onlinecheckingroupresponserealmproxy = new jp_tokyodisneyresort_portalapp_domain_apis_responses_OnlineCheckinGroupResponseRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_onlinecheckingroupresponserealmproxy;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.c != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.b = (a) dVar.c();
        J<OnlineCheckinGroupResponse> j = new J<>(this);
        this.c = j;
        j.m(dVar.e());
        this.c.n(dVar.f());
        this.c.j(dVar.b());
        this.c.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.OnlineCheckinGroupResponse, io.realm.H0
    /* JADX INFO: renamed from: f5 */
    public OnlineCheckinGroup getOnlineCheckinGroup() {
        this.c.e().i();
        if (this.c.f().N(this.b.e)) {
            return null;
        }
        return (OnlineCheckinGroup) this.c.e().Q(OnlineCheckinGroup.class, this.c.f().q(this.b.e), false, Collections.EMPTY_LIST);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.OnlineCheckinGroupResponse, io.realm.H0
    public void j5(OnlineCheckinGroup onlineCheckinGroup) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.c.e();
        if (!this.c.g()) {
            this.c.e().i();
            if (onlineCheckinGroup == 0) {
                this.c.f().J(this.b.e);
                return;
            } else {
                this.c.b(onlineCheckinGroup);
                this.c.f().i(this.b.e, ((io.realm.internal.o) onlineCheckinGroup).wd().f().T());
                return;
            }
        }
        if (this.c.c()) {
            if (this.c.d().contains("onlineCheckinGroup")) {
                abstractC1490c0 = onlineCheckinGroup;
                return;
            }
            if (onlineCheckinGroup != 0) {
                boolean zWm = AbstractC1490c0.Wm(onlineCheckinGroup);
                abstractC1490c0 = onlineCheckinGroup;
                if (!zWm) {
                    abstractC1490c0 = (OnlineCheckinGroup) m.b1(onlineCheckinGroup, new EnumC1610u[0]);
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

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.c;
    }
}

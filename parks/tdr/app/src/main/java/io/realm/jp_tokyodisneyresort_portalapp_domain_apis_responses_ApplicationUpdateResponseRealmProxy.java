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
import jp.tokyodisneyresort.portalapp.domain.apis.responses.ApplicationUpdateResponse;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_apis_responses_ApplicationUpdateResponseRealmProxy extends ApplicationUpdateResponse implements io.realm.internal.o, InterfaceC1587p0 {
    private static final OsObjectSchemaInfo d = en();
    private a b;
    private J<ApplicationUpdateResponse> c;

    static final class a extends io.realm.internal.c {
        long e;

        a(OsSchemaInfo osSchemaInfo) {
            super(1);
            this.e = a("latest", "latest", osSchemaInfo.b("ApplicationUpdateResponse"));
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            ((a) cVar2).e = ((a) cVar).e;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_apis_responses_ApplicationUpdateResponseRealmProxy() {
        this.c.k();
    }

    public static ApplicationUpdateResponse an(M m, a aVar, ApplicationUpdateResponse applicationUpdateResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(applicationUpdateResponse);
        if (oVar != null) {
            return (ApplicationUpdateResponse) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(ApplicationUpdateResponse.class), set);
        osObjectBuilder.b1(aVar.e, Boolean.valueOf(applicationUpdateResponse.getLatest()));
        jp_tokyodisneyresort_portalapp_domain_apis_responses_ApplicationUpdateResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_applicationupdateresponserealmproxyKn = kn(m, osObjectBuilder.o1());
        map.put(applicationUpdateResponse, jp_tokyodisneyresort_portalapp_domain_apis_responses_applicationupdateresponserealmproxyKn);
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_applicationupdateresponserealmproxyKn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ApplicationUpdateResponse bn(M m, a aVar, ApplicationUpdateResponse applicationUpdateResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((applicationUpdateResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(applicationUpdateResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) applicationUpdateResponse;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return applicationUpdateResponse;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(applicationUpdateResponse);
        return z2 != null ? (ApplicationUpdateResponse) z2 : an(m, aVar, applicationUpdateResponse, z, map, set);
    }

    public static a cn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ApplicationUpdateResponse dn(ApplicationUpdateResponse applicationUpdateResponse, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        ApplicationUpdateResponse applicationUpdateResponse2;
        if (i > i2 || applicationUpdateResponse == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(applicationUpdateResponse);
        if (aVar == null) {
            applicationUpdateResponse2 = new ApplicationUpdateResponse();
            map.put(applicationUpdateResponse, new io.realm.internal.o.a<>(i, applicationUpdateResponse2));
        } else {
            if (i >= aVar.a) {
                return (ApplicationUpdateResponse) aVar.b;
            }
            ApplicationUpdateResponse applicationUpdateResponse3 = (ApplicationUpdateResponse) aVar.b;
            aVar.a = i;
            applicationUpdateResponse2 = applicationUpdateResponse3;
        }
        applicationUpdateResponse2.v8(applicationUpdateResponse.getLatest());
        return applicationUpdateResponse2;
    }

    private static OsObjectSchemaInfo en() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "ApplicationUpdateResponse", false, 1, 0);
        bVar.b("", "latest", RealmFieldType.BOOLEAN, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo fn() {
        return d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long gn(M m, ApplicationUpdateResponse applicationUpdateResponse, Map<Z, Long> map) {
        if ((applicationUpdateResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(applicationUpdateResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) applicationUpdateResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(ApplicationUpdateResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ApplicationUpdateResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(applicationUpdateResponse, Long.valueOf(jCreateRow));
        Table.nativeSetBoolean(nativePtr, aVar.e, jCreateRow, applicationUpdateResponse.getLatest(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void hn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(ApplicationUpdateResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ApplicationUpdateResponse.class);
        while (it.hasNext()) {
            ApplicationUpdateResponse applicationUpdateResponse = (ApplicationUpdateResponse) it.next();
            if (!map.containsKey(applicationUpdateResponse)) {
                if ((applicationUpdateResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(applicationUpdateResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) applicationUpdateResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(applicationUpdateResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(applicationUpdateResponse, Long.valueOf(jCreateRow));
                Table.nativeSetBoolean(nativePtr, aVar.e, jCreateRow, applicationUpdateResponse.getLatest(), false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long in(M m, ApplicationUpdateResponse applicationUpdateResponse, Map<Z, Long> map) {
        if ((applicationUpdateResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(applicationUpdateResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) applicationUpdateResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(ApplicationUpdateResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ApplicationUpdateResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(applicationUpdateResponse, Long.valueOf(jCreateRow));
        Table.nativeSetBoolean(nativePtr, aVar.e, jCreateRow, applicationUpdateResponse.getLatest(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void jn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(ApplicationUpdateResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ApplicationUpdateResponse.class);
        while (it.hasNext()) {
            ApplicationUpdateResponse applicationUpdateResponse = (ApplicationUpdateResponse) it.next();
            if (!map.containsKey(applicationUpdateResponse)) {
                if ((applicationUpdateResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(applicationUpdateResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) applicationUpdateResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(applicationUpdateResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(applicationUpdateResponse, Long.valueOf(jCreateRow));
                Table.nativeSetBoolean(nativePtr, aVar.e, jCreateRow, applicationUpdateResponse.getLatest(), false);
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_apis_responses_ApplicationUpdateResponseRealmProxy kn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(ApplicationUpdateResponse.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_apis_responses_ApplicationUpdateResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_applicationupdateresponserealmproxy = new jp_tokyodisneyresort_portalapp_domain_apis_responses_ApplicationUpdateResponseRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_applicationupdateresponserealmproxy;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.c != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.b = (a) dVar.c();
        J<ApplicationUpdateResponse> j = new J<>(this);
        this.c = j;
        j.m(dVar.e());
        this.c.n(dVar.f());
        this.c.j(dVar.b());
        this.c.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.ApplicationUpdateResponse, io.realm.InterfaceC1587p0
    public void v8(boolean z) {
        if (!this.c.g()) {
            this.c.e().i();
            this.c.f().x(this.b.e, z);
        } else if (this.c.c()) {
            io.realm.internal.q qVarF = this.c.f();
            qVarF.b().I(this.b.e, qVarF.T(), z, true);
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.c;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.ApplicationUpdateResponse, io.realm.InterfaceC1587p0
    /* JADX INFO: renamed from: xb */
    public boolean getLatest() {
        this.c.e().i();
        return this.c.f().D(this.b.e);
    }
}

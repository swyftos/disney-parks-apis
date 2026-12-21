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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_apis_responses_ApplicationUpdateResponseRealmProxy extends ApplicationUpdateResponse implements io.realm.internal.o, InterfaceC3562p0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final OsObjectSchemaInfo f34934d = Kn();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f34935b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private J<ApplicationUpdateResponse> f34936c;

    static final class a extends io.realm.internal.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f34937e;

        a(OsSchemaInfo osSchemaInfo) {
            super(1);
            this.f34937e = a("latest", "latest", osSchemaInfo.b("ApplicationUpdateResponse"));
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            ((a) cVar2).f34937e = ((a) cVar).f34937e;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_apis_responses_ApplicationUpdateResponseRealmProxy() {
        this.f34936c.k();
    }

    public static ApplicationUpdateResponse Gn(M m10, a aVar, ApplicationUpdateResponse applicationUpdateResponse, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        io.realm.internal.o oVar = map.get(applicationUpdateResponse);
        if (oVar != null) {
            return (ApplicationUpdateResponse) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m10.n1(ApplicationUpdateResponse.class), set);
        osObjectBuilder.b1(aVar.f34937e, Boolean.valueOf(applicationUpdateResponse.getLatest()));
        jp_tokyodisneyresort_portalapp_domain_apis_responses_ApplicationUpdateResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_applicationupdateresponserealmproxyQn = Qn(m10, osObjectBuilder.o1());
        map.put(applicationUpdateResponse, jp_tokyodisneyresort_portalapp_domain_apis_responses_applicationupdateresponserealmproxyQn);
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_applicationupdateresponserealmproxyQn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ApplicationUpdateResponse Hn(M m10, a aVar, ApplicationUpdateResponse applicationUpdateResponse, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        if ((applicationUpdateResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(applicationUpdateResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) applicationUpdateResponse;
            if (oVar.Kd().e() != null) {
                AbstractC3452a abstractC3452aE = oVar.Kd().e();
                if (abstractC3452aE.f34658b != m10.f34658b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC3452aE.getPath().equals(m10.getPath())) {
                    return applicationUpdateResponse;
                }
            }
        }
        AbstractC3452a.f34656k.get();
        Z z11 = (io.realm.internal.o) map.get(applicationUpdateResponse);
        return z11 != null ? (ApplicationUpdateResponse) z11 : Gn(m10, aVar, applicationUpdateResponse, z10, map, set);
    }

    public static a In(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ApplicationUpdateResponse Jn(ApplicationUpdateResponse applicationUpdateResponse, int i10, int i11, Map<Z, io.realm.internal.o.a<Z>> map) {
        ApplicationUpdateResponse applicationUpdateResponse2;
        if (i10 > i11 || applicationUpdateResponse == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(applicationUpdateResponse);
        if (aVar == null) {
            applicationUpdateResponse2 = new ApplicationUpdateResponse();
            map.put(applicationUpdateResponse, new io.realm.internal.o.a<>(i10, applicationUpdateResponse2));
        } else {
            if (i10 >= aVar.f34852a) {
                return (ApplicationUpdateResponse) aVar.f34853b;
            }
            ApplicationUpdateResponse applicationUpdateResponse3 = (ApplicationUpdateResponse) aVar.f34853b;
            aVar.f34852a = i10;
            applicationUpdateResponse2 = applicationUpdateResponse3;
        }
        applicationUpdateResponse2.z8(applicationUpdateResponse.getLatest());
        return applicationUpdateResponse2;
    }

    private static OsObjectSchemaInfo Kn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "ApplicationUpdateResponse", false, 1, 0);
        bVar.b("", "latest", RealmFieldType.BOOLEAN, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo Ln() {
        return f34934d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Mn(M m10, ApplicationUpdateResponse applicationUpdateResponse, Map<Z, Long> map) {
        if ((applicationUpdateResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(applicationUpdateResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) applicationUpdateResponse;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(ApplicationUpdateResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(ApplicationUpdateResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(applicationUpdateResponse, Long.valueOf(jCreateRow));
        Table.nativeSetBoolean(nativePtr, aVar.f34937e, jCreateRow, applicationUpdateResponse.getLatest(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Nn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(ApplicationUpdateResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(ApplicationUpdateResponse.class);
        while (it.hasNext()) {
            ApplicationUpdateResponse applicationUpdateResponse = (ApplicationUpdateResponse) it.next();
            if (!map.containsKey(applicationUpdateResponse)) {
                if ((applicationUpdateResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(applicationUpdateResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) applicationUpdateResponse;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(applicationUpdateResponse, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(applicationUpdateResponse, Long.valueOf(jCreateRow));
                Table.nativeSetBoolean(nativePtr, aVar.f34937e, jCreateRow, applicationUpdateResponse.getLatest(), false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long On(M m10, ApplicationUpdateResponse applicationUpdateResponse, Map<Z, Long> map) {
        if ((applicationUpdateResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(applicationUpdateResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) applicationUpdateResponse;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(ApplicationUpdateResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(ApplicationUpdateResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(applicationUpdateResponse, Long.valueOf(jCreateRow));
        Table.nativeSetBoolean(nativePtr, aVar.f34937e, jCreateRow, applicationUpdateResponse.getLatest(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Pn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(ApplicationUpdateResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(ApplicationUpdateResponse.class);
        while (it.hasNext()) {
            ApplicationUpdateResponse applicationUpdateResponse = (ApplicationUpdateResponse) it.next();
            if (!map.containsKey(applicationUpdateResponse)) {
                if ((applicationUpdateResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(applicationUpdateResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) applicationUpdateResponse;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(applicationUpdateResponse, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(applicationUpdateResponse, Long.valueOf(jCreateRow));
                Table.nativeSetBoolean(nativePtr, aVar.f34937e, jCreateRow, applicationUpdateResponse.getLatest(), false);
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_apis_responses_ApplicationUpdateResponseRealmProxy Qn(AbstractC3452a abstractC3452a, io.realm.internal.q qVar) {
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        dVar.g(abstractC3452a, qVar, abstractC3452a.W().h(ApplicationUpdateResponse.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_apis_responses_ApplicationUpdateResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_applicationupdateresponserealmproxy = new jp_tokyodisneyresort_portalapp_domain_apis_responses_ApplicationUpdateResponseRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_applicationupdateresponserealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.ApplicationUpdateResponse, io.realm.InterfaceC3562p0
    /* JADX INFO: renamed from: Hb */
    public boolean getLatest() {
        this.f34936c.e().i();
        return this.f34936c.f().D(this.f34935b.f34937e);
    }

    @Override // io.realm.internal.o
    public J<?> Kd() {
        return this.f34936c;
    }

    @Override // io.realm.internal.o
    public void jj() {
        if (this.f34936c != null) {
            return;
        }
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        this.f34935b = (a) dVar.c();
        J<ApplicationUpdateResponse> j10 = new J<>(this);
        this.f34936c = j10;
        j10.m(dVar.e());
        this.f34936c.n(dVar.f());
        this.f34936c.j(dVar.b());
        this.f34936c.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.ApplicationUpdateResponse, io.realm.InterfaceC3562p0
    public void z8(boolean z10) {
        if (!this.f34936c.g()) {
            this.f34936c.e().i();
            this.f34936c.f().x(this.f34935b.f34937e, z10);
        } else if (this.f34936c.c()) {
            io.realm.internal.q qVarF = this.f34936c.f();
            qVarF.b().I(this.f34935b.f34937e, qVarF.S(), z10, true);
        }
    }
}

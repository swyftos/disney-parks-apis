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
import jp.tokyodisneyresort.portalapp.domain.apis.responses.RegisterDeviceResponse;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_apis_responses_RegisterDeviceResponseRealmProxy extends RegisterDeviceResponse implements io.realm.internal.o, InterfaceC3478e1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final OsObjectSchemaInfo f35229d = Kn();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f35230b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private J<RegisterDeviceResponse> f35231c;

    static final class a extends io.realm.internal.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f35232e;

        a(OsSchemaInfo osSchemaInfo) {
            super(1);
            this.f35232e = a("deviceId", "deviceId", osSchemaInfo.b("RegisterDeviceResponse"));
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            ((a) cVar2).f35232e = ((a) cVar).f35232e;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_apis_responses_RegisterDeviceResponseRealmProxy() {
        this.f35231c.k();
    }

    public static RegisterDeviceResponse Gn(M m10, a aVar, RegisterDeviceResponse registerDeviceResponse, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        io.realm.internal.o oVar = map.get(registerDeviceResponse);
        if (oVar != null) {
            return (RegisterDeviceResponse) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m10.n1(RegisterDeviceResponse.class), set);
        osObjectBuilder.n1(aVar.f35232e, registerDeviceResponse.getDeviceId());
        jp_tokyodisneyresort_portalapp_domain_apis_responses_RegisterDeviceResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_registerdeviceresponserealmproxyQn = Qn(m10, osObjectBuilder.o1());
        map.put(registerDeviceResponse, jp_tokyodisneyresort_portalapp_domain_apis_responses_registerdeviceresponserealmproxyQn);
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_registerdeviceresponserealmproxyQn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static RegisterDeviceResponse Hn(M m10, a aVar, RegisterDeviceResponse registerDeviceResponse, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        if ((registerDeviceResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(registerDeviceResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) registerDeviceResponse;
            if (oVar.Kd().e() != null) {
                AbstractC3452a abstractC3452aE = oVar.Kd().e();
                if (abstractC3452aE.f34658b != m10.f34658b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC3452aE.getPath().equals(m10.getPath())) {
                    return registerDeviceResponse;
                }
            }
        }
        AbstractC3452a.f34656k.get();
        Z z11 = (io.realm.internal.o) map.get(registerDeviceResponse);
        return z11 != null ? (RegisterDeviceResponse) z11 : Gn(m10, aVar, registerDeviceResponse, z10, map, set);
    }

    public static a In(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static RegisterDeviceResponse Jn(RegisterDeviceResponse registerDeviceResponse, int i10, int i11, Map<Z, io.realm.internal.o.a<Z>> map) {
        RegisterDeviceResponse registerDeviceResponse2;
        if (i10 > i11 || registerDeviceResponse == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(registerDeviceResponse);
        if (aVar == null) {
            registerDeviceResponse2 = new RegisterDeviceResponse();
            map.put(registerDeviceResponse, new io.realm.internal.o.a<>(i10, registerDeviceResponse2));
        } else {
            if (i10 >= aVar.f34852a) {
                return (RegisterDeviceResponse) aVar.f34853b;
            }
            RegisterDeviceResponse registerDeviceResponse3 = (RegisterDeviceResponse) aVar.f34853b;
            aVar.f34852a = i10;
            registerDeviceResponse2 = registerDeviceResponse3;
        }
        registerDeviceResponse2.p8(registerDeviceResponse.getDeviceId());
        return registerDeviceResponse2;
    }

    private static OsObjectSchemaInfo Kn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "RegisterDeviceResponse", false, 1, 0);
        bVar.b("", "deviceId", RealmFieldType.STRING, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo Ln() {
        return f35229d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Mn(M m10, RegisterDeviceResponse registerDeviceResponse, Map<Z, Long> map) {
        if ((registerDeviceResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(registerDeviceResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) registerDeviceResponse;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(RegisterDeviceResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(RegisterDeviceResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(registerDeviceResponse, Long.valueOf(jCreateRow));
        String deviceId = registerDeviceResponse.getDeviceId();
        if (deviceId != null) {
            Table.nativeSetString(nativePtr, aVar.f35232e, jCreateRow, deviceId, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Nn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(RegisterDeviceResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(RegisterDeviceResponse.class);
        while (it.hasNext()) {
            RegisterDeviceResponse registerDeviceResponse = (RegisterDeviceResponse) it.next();
            if (!map.containsKey(registerDeviceResponse)) {
                if ((registerDeviceResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(registerDeviceResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) registerDeviceResponse;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(registerDeviceResponse, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(registerDeviceResponse, Long.valueOf(jCreateRow));
                String deviceId = registerDeviceResponse.getDeviceId();
                if (deviceId != null) {
                    Table.nativeSetString(nativePtr, aVar.f35232e, jCreateRow, deviceId, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long On(M m10, RegisterDeviceResponse registerDeviceResponse, Map<Z, Long> map) {
        if ((registerDeviceResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(registerDeviceResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) registerDeviceResponse;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(RegisterDeviceResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(RegisterDeviceResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(registerDeviceResponse, Long.valueOf(jCreateRow));
        String deviceId = registerDeviceResponse.getDeviceId();
        if (deviceId != null) {
            Table.nativeSetString(nativePtr, aVar.f35232e, jCreateRow, deviceId, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.f35232e, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Pn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(RegisterDeviceResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(RegisterDeviceResponse.class);
        while (it.hasNext()) {
            RegisterDeviceResponse registerDeviceResponse = (RegisterDeviceResponse) it.next();
            if (!map.containsKey(registerDeviceResponse)) {
                if ((registerDeviceResponse instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(registerDeviceResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) registerDeviceResponse;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(registerDeviceResponse, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(registerDeviceResponse, Long.valueOf(jCreateRow));
                String deviceId = registerDeviceResponse.getDeviceId();
                if (deviceId != null) {
                    Table.nativeSetString(nativePtr, aVar.f35232e, jCreateRow, deviceId, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35232e, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_apis_responses_RegisterDeviceResponseRealmProxy Qn(AbstractC3452a abstractC3452a, io.realm.internal.q qVar) {
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        dVar.g(abstractC3452a, qVar, abstractC3452a.W().h(RegisterDeviceResponse.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_apis_responses_RegisterDeviceResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_registerdeviceresponserealmproxy = new jp_tokyodisneyresort_portalapp_domain_apis_responses_RegisterDeviceResponseRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_registerdeviceresponserealmproxy;
    }

    @Override // io.realm.internal.o
    public J<?> Kd() {
        return this.f35231c;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.RegisterDeviceResponse, io.realm.InterfaceC3478e1
    /* JADX INFO: renamed from: Mj */
    public String getDeviceId() {
        this.f35231c.e().i();
        return this.f35231c.f().O(this.f35230b.f35232e);
    }

    @Override // io.realm.internal.o
    public void jj() {
        if (this.f35231c != null) {
            return;
        }
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        this.f35230b = (a) dVar.c();
        J<RegisterDeviceResponse> j10 = new J<>(this);
        this.f35231c = j10;
        j10.m(dVar.e());
        this.f35231c.n(dVar.f());
        this.f35231c.j(dVar.b());
        this.f35231c.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.RegisterDeviceResponse, io.realm.InterfaceC3478e1
    public void p8(String str) {
        if (!this.f35231c.g()) {
            this.f35231c.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'deviceId' to null.");
            }
            this.f35231c.f().a(this.f35230b.f35232e, str);
            return;
        }
        if (this.f35231c.c()) {
            io.realm.internal.q qVarF = this.f35231c.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'deviceId' to null.");
            }
            qVarF.b().O(this.f35230b.f35232e, qVarF.S(), str, true);
        }
    }
}

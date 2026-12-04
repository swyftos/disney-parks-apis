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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_apis_responses_RegisterDeviceResponseRealmProxy extends RegisterDeviceResponse implements io.realm.internal.o, InterfaceC1503e1 {
    private static final OsObjectSchemaInfo d = en();
    private a b;
    private J<RegisterDeviceResponse> c;

    static final class a extends io.realm.internal.c {
        long e;

        a(OsSchemaInfo osSchemaInfo) {
            super(1);
            this.e = a("deviceId", "deviceId", osSchemaInfo.b("RegisterDeviceResponse"));
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            ((a) cVar2).e = ((a) cVar).e;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_apis_responses_RegisterDeviceResponseRealmProxy() {
        this.c.k();
    }

    public static RegisterDeviceResponse an(M m, a aVar, RegisterDeviceResponse registerDeviceResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(registerDeviceResponse);
        if (oVar != null) {
            return (RegisterDeviceResponse) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(RegisterDeviceResponse.class), set);
        osObjectBuilder.n1(aVar.e, registerDeviceResponse.getDeviceId());
        jp_tokyodisneyresort_portalapp_domain_apis_responses_RegisterDeviceResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_registerdeviceresponserealmproxyKn = kn(m, osObjectBuilder.o1());
        map.put(registerDeviceResponse, jp_tokyodisneyresort_portalapp_domain_apis_responses_registerdeviceresponserealmproxyKn);
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_registerdeviceresponserealmproxyKn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static RegisterDeviceResponse bn(M m, a aVar, RegisterDeviceResponse registerDeviceResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((registerDeviceResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(registerDeviceResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) registerDeviceResponse;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return registerDeviceResponse;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(registerDeviceResponse);
        return z2 != null ? (RegisterDeviceResponse) z2 : an(m, aVar, registerDeviceResponse, z, map, set);
    }

    public static a cn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static RegisterDeviceResponse dn(RegisterDeviceResponse registerDeviceResponse, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        RegisterDeviceResponse registerDeviceResponse2;
        if (i > i2 || registerDeviceResponse == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(registerDeviceResponse);
        if (aVar == null) {
            registerDeviceResponse2 = new RegisterDeviceResponse();
            map.put(registerDeviceResponse, new io.realm.internal.o.a<>(i, registerDeviceResponse2));
        } else {
            if (i >= aVar.a) {
                return (RegisterDeviceResponse) aVar.b;
            }
            RegisterDeviceResponse registerDeviceResponse3 = (RegisterDeviceResponse) aVar.b;
            aVar.a = i;
            registerDeviceResponse2 = registerDeviceResponse3;
        }
        registerDeviceResponse2.l8(registerDeviceResponse.getDeviceId());
        return registerDeviceResponse2;
    }

    private static OsObjectSchemaInfo en() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "RegisterDeviceResponse", false, 1, 0);
        bVar.b("", "deviceId", RealmFieldType.STRING, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo fn() {
        return d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long gn(M m, RegisterDeviceResponse registerDeviceResponse, Map<Z, Long> map) {
        if ((registerDeviceResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(registerDeviceResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) registerDeviceResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(RegisterDeviceResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RegisterDeviceResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(registerDeviceResponse, Long.valueOf(jCreateRow));
        String deviceId = registerDeviceResponse.getDeviceId();
        if (deviceId != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, deviceId, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void hn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(RegisterDeviceResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RegisterDeviceResponse.class);
        while (it.hasNext()) {
            RegisterDeviceResponse registerDeviceResponse = (RegisterDeviceResponse) it.next();
            if (!map.containsKey(registerDeviceResponse)) {
                if ((registerDeviceResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(registerDeviceResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) registerDeviceResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(registerDeviceResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(registerDeviceResponse, Long.valueOf(jCreateRow));
                String deviceId = registerDeviceResponse.getDeviceId();
                if (deviceId != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, deviceId, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long in(M m, RegisterDeviceResponse registerDeviceResponse, Map<Z, Long> map) {
        if ((registerDeviceResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(registerDeviceResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) registerDeviceResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(RegisterDeviceResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RegisterDeviceResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(registerDeviceResponse, Long.valueOf(jCreateRow));
        String deviceId = registerDeviceResponse.getDeviceId();
        if (deviceId != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, deviceId, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void jn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(RegisterDeviceResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RegisterDeviceResponse.class);
        while (it.hasNext()) {
            RegisterDeviceResponse registerDeviceResponse = (RegisterDeviceResponse) it.next();
            if (!map.containsKey(registerDeviceResponse)) {
                if ((registerDeviceResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(registerDeviceResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) registerDeviceResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(registerDeviceResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(registerDeviceResponse, Long.valueOf(jCreateRow));
                String deviceId = registerDeviceResponse.getDeviceId();
                if (deviceId != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, deviceId, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_apis_responses_RegisterDeviceResponseRealmProxy kn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(RegisterDeviceResponse.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_apis_responses_RegisterDeviceResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_registerdeviceresponserealmproxy = new jp_tokyodisneyresort_portalapp_domain_apis_responses_RegisterDeviceResponseRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_registerdeviceresponserealmproxy;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.c != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.b = (a) dVar.c();
        J<RegisterDeviceResponse> j = new J<>(this);
        this.c = j;
        j.m(dVar.e());
        this.c.n(dVar.f());
        this.c.j(dVar.b());
        this.c.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.RegisterDeviceResponse, io.realm.InterfaceC1503e1
    public void l8(String str) {
        if (!this.c.g()) {
            this.c.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'deviceId' to null.");
            }
            this.c.f().a(this.b.e, str);
            return;
        }
        if (this.c.c()) {
            io.realm.internal.q qVarF = this.c.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'deviceId' to null.");
            }
            qVarF.b().O(this.b.e, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.RegisterDeviceResponse, io.realm.InterfaceC1503e1
    /* JADX INFO: renamed from: mj */
    public String getDeviceId() {
        this.c.e().i();
        return this.c.f().O(this.b.e);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.c;
    }
}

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
import jp.tokyodisneyresort.portalapp.domain.realm.AuthRealmObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_realm_AuthRealmObjectRealmProxy extends AuthRealmObject implements io.realm.internal.o, G4 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final OsObjectSchemaInfo f37377h = Rn();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f37378f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private J<AuthRealmObject> f37379g;

    static final class a extends io.realm.internal.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f37380e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f37381f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        long f37382g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        long f37383h;

        a(OsSchemaInfo osSchemaInfo) {
            super(4);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("AuthRealmObject");
            this.f37380e = a("cognitoId", "cognitoId", osObjectSchemaInfoB);
            this.f37381f = a("token", "token", osObjectSchemaInfoB);
            this.f37382g = a("refreshToken", "refreshToken", osObjectSchemaInfoB);
            this.f37383h = a("disneyIdAccessToken", "disneyIdAccessToken", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.f37380e = aVar.f37380e;
            aVar2.f37381f = aVar.f37381f;
            aVar2.f37382g = aVar.f37382g;
            aVar2.f37383h = aVar.f37383h;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_realm_AuthRealmObjectRealmProxy() {
        this.f37379g.k();
    }

    public static AuthRealmObject Nn(M m10, a aVar, AuthRealmObject authRealmObject, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        io.realm.internal.o oVar = map.get(authRealmObject);
        if (oVar != null) {
            return (AuthRealmObject) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m10.n1(AuthRealmObject.class), set);
        osObjectBuilder.n1(aVar.f37380e, authRealmObject.getCognitoId());
        osObjectBuilder.n1(aVar.f37381f, authRealmObject.getToken());
        osObjectBuilder.n1(aVar.f37382g, authRealmObject.getRefreshToken());
        osObjectBuilder.n1(aVar.f37383h, authRealmObject.getDisneyIdAccessToken());
        jp_tokyodisneyresort_portalapp_domain_realm_AuthRealmObjectRealmProxy jp_tokyodisneyresort_portalapp_domain_realm_authrealmobjectrealmproxyXn = Xn(m10, osObjectBuilder.o1());
        map.put(authRealmObject, jp_tokyodisneyresort_portalapp_domain_realm_authrealmobjectrealmproxyXn);
        return jp_tokyodisneyresort_portalapp_domain_realm_authrealmobjectrealmproxyXn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static AuthRealmObject On(M m10, a aVar, AuthRealmObject authRealmObject, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        if ((authRealmObject instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(authRealmObject)) {
            io.realm.internal.o oVar = (io.realm.internal.o) authRealmObject;
            if (oVar.Kd().e() != null) {
                AbstractC3452a abstractC3452aE = oVar.Kd().e();
                if (abstractC3452aE.f34658b != m10.f34658b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC3452aE.getPath().equals(m10.getPath())) {
                    return authRealmObject;
                }
            }
        }
        AbstractC3452a.f34656k.get();
        Z z11 = (io.realm.internal.o) map.get(authRealmObject);
        return z11 != null ? (AuthRealmObject) z11 : Nn(m10, aVar, authRealmObject, z10, map, set);
    }

    public static a Pn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static AuthRealmObject Qn(AuthRealmObject authRealmObject, int i10, int i11, Map<Z, io.realm.internal.o.a<Z>> map) {
        AuthRealmObject authRealmObject2;
        if (i10 > i11 || authRealmObject == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(authRealmObject);
        if (aVar == null) {
            authRealmObject2 = new AuthRealmObject();
            map.put(authRealmObject, new io.realm.internal.o.a<>(i10, authRealmObject2));
        } else {
            if (i10 >= aVar.f34852a) {
                return (AuthRealmObject) aVar.f34853b;
            }
            AuthRealmObject authRealmObject3 = (AuthRealmObject) aVar.f34853b;
            aVar.f34852a = i10;
            authRealmObject2 = authRealmObject3;
        }
        authRealmObject2.nl(authRealmObject.getCognitoId());
        authRealmObject2.dk(authRealmObject.getToken());
        authRealmObject2.N7(authRealmObject.getRefreshToken());
        authRealmObject2.x7(authRealmObject.getDisneyIdAccessToken());
        return authRealmObject2;
    }

    private static OsObjectSchemaInfo Rn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "AuthRealmObject", false, 4, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "cognitoId", realmFieldType, false, false, true);
        bVar.b("", "token", realmFieldType, false, false, true);
        bVar.b("", "refreshToken", realmFieldType, false, false, true);
        bVar.b("", "disneyIdAccessToken", realmFieldType, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo Sn() {
        return f37377h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Tn(M m10, AuthRealmObject authRealmObject, Map<Z, Long> map) {
        if ((authRealmObject instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(authRealmObject)) {
            io.realm.internal.o oVar = (io.realm.internal.o) authRealmObject;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(AuthRealmObject.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(AuthRealmObject.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(authRealmObject, Long.valueOf(jCreateRow));
        String cognitoId = authRealmObject.getCognitoId();
        if (cognitoId != null) {
            Table.nativeSetString(nativePtr, aVar.f37380e, jCreateRow, cognitoId, false);
        }
        String token = authRealmObject.getToken();
        if (token != null) {
            Table.nativeSetString(nativePtr, aVar.f37381f, jCreateRow, token, false);
        }
        String refreshToken = authRealmObject.getRefreshToken();
        if (refreshToken != null) {
            Table.nativeSetString(nativePtr, aVar.f37382g, jCreateRow, refreshToken, false);
        }
        String disneyIdAccessToken = authRealmObject.getDisneyIdAccessToken();
        if (disneyIdAccessToken != null) {
            Table.nativeSetString(nativePtr, aVar.f37383h, jCreateRow, disneyIdAccessToken, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Un(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(AuthRealmObject.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(AuthRealmObject.class);
        while (it.hasNext()) {
            AuthRealmObject authRealmObject = (AuthRealmObject) it.next();
            if (!map.containsKey(authRealmObject)) {
                if ((authRealmObject instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(authRealmObject)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) authRealmObject;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(authRealmObject, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(authRealmObject, Long.valueOf(jCreateRow));
                String cognitoId = authRealmObject.getCognitoId();
                if (cognitoId != null) {
                    Table.nativeSetString(nativePtr, aVar.f37380e, jCreateRow, cognitoId, false);
                }
                String token = authRealmObject.getToken();
                if (token != null) {
                    Table.nativeSetString(nativePtr, aVar.f37381f, jCreateRow, token, false);
                }
                String refreshToken = authRealmObject.getRefreshToken();
                if (refreshToken != null) {
                    Table.nativeSetString(nativePtr, aVar.f37382g, jCreateRow, refreshToken, false);
                }
                String disneyIdAccessToken = authRealmObject.getDisneyIdAccessToken();
                if (disneyIdAccessToken != null) {
                    Table.nativeSetString(nativePtr, aVar.f37383h, jCreateRow, disneyIdAccessToken, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Vn(M m10, AuthRealmObject authRealmObject, Map<Z, Long> map) {
        if ((authRealmObject instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(authRealmObject)) {
            io.realm.internal.o oVar = (io.realm.internal.o) authRealmObject;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(AuthRealmObject.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(AuthRealmObject.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(authRealmObject, Long.valueOf(jCreateRow));
        String cognitoId = authRealmObject.getCognitoId();
        if (cognitoId != null) {
            Table.nativeSetString(nativePtr, aVar.f37380e, jCreateRow, cognitoId, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f37380e, jCreateRow, false);
        }
        String token = authRealmObject.getToken();
        if (token != null) {
            Table.nativeSetString(nativePtr, aVar.f37381f, jCreateRow, token, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f37381f, jCreateRow, false);
        }
        String refreshToken = authRealmObject.getRefreshToken();
        if (refreshToken != null) {
            Table.nativeSetString(nativePtr, aVar.f37382g, jCreateRow, refreshToken, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f37382g, jCreateRow, false);
        }
        String disneyIdAccessToken = authRealmObject.getDisneyIdAccessToken();
        if (disneyIdAccessToken != null) {
            Table.nativeSetString(nativePtr, aVar.f37383h, jCreateRow, disneyIdAccessToken, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.f37383h, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Wn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(AuthRealmObject.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(AuthRealmObject.class);
        while (it.hasNext()) {
            AuthRealmObject authRealmObject = (AuthRealmObject) it.next();
            if (!map.containsKey(authRealmObject)) {
                if ((authRealmObject instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(authRealmObject)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) authRealmObject;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(authRealmObject, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(authRealmObject, Long.valueOf(jCreateRow));
                String cognitoId = authRealmObject.getCognitoId();
                if (cognitoId != null) {
                    Table.nativeSetString(nativePtr, aVar.f37380e, jCreateRow, cognitoId, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f37380e, jCreateRow, false);
                }
                String token = authRealmObject.getToken();
                if (token != null) {
                    Table.nativeSetString(nativePtr, aVar.f37381f, jCreateRow, token, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f37381f, jCreateRow, false);
                }
                String refreshToken = authRealmObject.getRefreshToken();
                if (refreshToken != null) {
                    Table.nativeSetString(nativePtr, aVar.f37382g, jCreateRow, refreshToken, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f37382g, jCreateRow, false);
                }
                String disneyIdAccessToken = authRealmObject.getDisneyIdAccessToken();
                if (disneyIdAccessToken != null) {
                    Table.nativeSetString(nativePtr, aVar.f37383h, jCreateRow, disneyIdAccessToken, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f37383h, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_realm_AuthRealmObjectRealmProxy Xn(AbstractC3452a abstractC3452a, io.realm.internal.q qVar) {
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        dVar.g(abstractC3452a, qVar, abstractC3452a.W().h(AuthRealmObject.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_realm_AuthRealmObjectRealmProxy jp_tokyodisneyresort_portalapp_domain_realm_authrealmobjectrealmproxy = new jp_tokyodisneyresort_portalapp_domain_realm_AuthRealmObjectRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_realm_authrealmobjectrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.AuthRealmObject, io.realm.G4
    /* JADX INFO: renamed from: Cb */
    public String getRefreshToken() {
        this.f37379g.e().i();
        return this.f37379g.f().O(this.f37378f.f37382g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.AuthRealmObject, io.realm.G4
    /* JADX INFO: renamed from: Dd */
    public String getDisneyIdAccessToken() {
        this.f37379g.e().i();
        return this.f37379g.f().O(this.f37378f.f37383h);
    }

    @Override // io.realm.internal.o
    public J<?> Kd() {
        return this.f37379g;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.AuthRealmObject, io.realm.G4
    public void N7(String str) {
        if (!this.f37379g.g()) {
            this.f37379g.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'refreshToken' to null.");
            }
            this.f37379g.f().a(this.f37378f.f37382g, str);
            return;
        }
        if (this.f37379g.c()) {
            io.realm.internal.q qVarF = this.f37379g.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'refreshToken' to null.");
            }
            qVarF.b().O(this.f37378f.f37382g, qVarF.S(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.AuthRealmObject, io.realm.G4
    /* JADX INFO: renamed from: cg */
    public String getCognitoId() {
        this.f37379g.e().i();
        return this.f37379g.f().O(this.f37378f.f37380e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.AuthRealmObject, io.realm.G4
    public void dk(String str) {
        if (!this.f37379g.g()) {
            this.f37379g.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'token' to null.");
            }
            this.f37379g.f().a(this.f37378f.f37381f, str);
            return;
        }
        if (this.f37379g.c()) {
            io.realm.internal.q qVarF = this.f37379g.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'token' to null.");
            }
            qVarF.b().O(this.f37378f.f37381f, qVarF.S(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.AuthRealmObject, io.realm.G4
    /* JADX INFO: renamed from: h8 */
    public String getToken() {
        this.f37379g.e().i();
        return this.f37379g.f().O(this.f37378f.f37381f);
    }

    @Override // io.realm.internal.o
    public void jj() {
        if (this.f37379g != null) {
            return;
        }
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        this.f37378f = (a) dVar.c();
        J<AuthRealmObject> j10 = new J<>(this);
        this.f37379g = j10;
        j10.m(dVar.e());
        this.f37379g.n(dVar.f());
        this.f37379g.j(dVar.b());
        this.f37379g.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.AuthRealmObject, io.realm.G4
    public void nl(String str) {
        if (!this.f37379g.g()) {
            this.f37379g.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'cognitoId' to null.");
            }
            this.f37379g.f().a(this.f37378f.f37380e, str);
            return;
        }
        if (this.f37379g.c()) {
            io.realm.internal.q qVarF = this.f37379g.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'cognitoId' to null.");
            }
            qVarF.b().O(this.f37378f.f37380e, qVarF.S(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.AuthRealmObject, io.realm.G4
    public void x7(String str) {
        if (!this.f37379g.g()) {
            this.f37379g.e().i();
            if (str == null) {
                this.f37379g.f().n(this.f37378f.f37383h);
                return;
            } else {
                this.f37379g.f().a(this.f37378f.f37383h, str);
                return;
            }
        }
        if (this.f37379g.c()) {
            io.realm.internal.q qVarF = this.f37379g.f();
            if (str == null) {
                qVarF.b().N(this.f37378f.f37383h, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f37378f.f37383h, qVarF.S(), str, true);
            }
        }
    }
}

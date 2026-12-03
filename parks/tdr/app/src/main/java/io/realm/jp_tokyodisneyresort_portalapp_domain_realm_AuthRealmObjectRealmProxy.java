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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_realm_AuthRealmObjectRealmProxy extends AuthRealmObject implements io.realm.internal.o, A4 {
    private static final OsObjectSchemaInfo h = ln();
    private a f;
    private J<AuthRealmObject> g;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;

        a(OsSchemaInfo osSchemaInfo) {
            super(4);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("AuthRealmObject");
            this.e = a("cognitoId", "cognitoId", osObjectSchemaInfoB);
            this.f = a("token", "token", osObjectSchemaInfoB);
            this.g = a("refreshToken", "refreshToken", osObjectSchemaInfoB);
            this.h = a("disneyIdAccessToken", "disneyIdAccessToken", osObjectSchemaInfoB);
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

    jp_tokyodisneyresort_portalapp_domain_realm_AuthRealmObjectRealmProxy() {
        this.g.k();
    }

    public static AuthRealmObject hn(M m, a aVar, AuthRealmObject authRealmObject, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(authRealmObject);
        if (oVar != null) {
            return (AuthRealmObject) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(AuthRealmObject.class), set);
        osObjectBuilder.n1(aVar.e, authRealmObject.getCognitoId());
        osObjectBuilder.n1(aVar.f, authRealmObject.getToken());
        osObjectBuilder.n1(aVar.g, authRealmObject.getRefreshToken());
        osObjectBuilder.n1(aVar.h, authRealmObject.getDisneyIdAccessToken());
        jp_tokyodisneyresort_portalapp_domain_realm_AuthRealmObjectRealmProxy jp_tokyodisneyresort_portalapp_domain_realm_authrealmobjectrealmproxyRn = rn(m, osObjectBuilder.o1());
        map.put(authRealmObject, jp_tokyodisneyresort_portalapp_domain_realm_authrealmobjectrealmproxyRn);
        return jp_tokyodisneyresort_portalapp_domain_realm_authrealmobjectrealmproxyRn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static AuthRealmObject in(M m, a aVar, AuthRealmObject authRealmObject, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((authRealmObject instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(authRealmObject)) {
            io.realm.internal.o oVar = (io.realm.internal.o) authRealmObject;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return authRealmObject;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(authRealmObject);
        return z2 != null ? (AuthRealmObject) z2 : hn(m, aVar, authRealmObject, z, map, set);
    }

    public static a jn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static AuthRealmObject kn(AuthRealmObject authRealmObject, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        AuthRealmObject authRealmObject2;
        if (i > i2 || authRealmObject == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(authRealmObject);
        if (aVar == null) {
            authRealmObject2 = new AuthRealmObject();
            map.put(authRealmObject, new io.realm.internal.o.a<>(i, authRealmObject2));
        } else {
            if (i >= aVar.a) {
                return (AuthRealmObject) aVar.b;
            }
            AuthRealmObject authRealmObject3 = (AuthRealmObject) aVar.b;
            aVar.a = i;
            authRealmObject2 = authRealmObject3;
        }
        authRealmObject2.Mk(authRealmObject.getCognitoId());
        authRealmObject2.Dj(authRealmObject.getToken());
        authRealmObject2.L7(authRealmObject.getRefreshToken());
        authRealmObject2.w7(authRealmObject.getDisneyIdAccessToken());
        return authRealmObject2;
    }

    private static OsObjectSchemaInfo ln() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "AuthRealmObject", false, 4, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "cognitoId", realmFieldType, false, false, true);
        bVar.b("", "token", realmFieldType, false, false, true);
        bVar.b("", "refreshToken", realmFieldType, false, false, true);
        bVar.b("", "disneyIdAccessToken", realmFieldType, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo mn() {
        return h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long nn(M m, AuthRealmObject authRealmObject, Map<Z, Long> map) {
        if ((authRealmObject instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(authRealmObject)) {
            io.realm.internal.o oVar = (io.realm.internal.o) authRealmObject;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(AuthRealmObject.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(AuthRealmObject.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(authRealmObject, Long.valueOf(jCreateRow));
        String cognitoId = authRealmObject.getCognitoId();
        if (cognitoId != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, cognitoId, false);
        }
        String token = authRealmObject.getToken();
        if (token != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, token, false);
        }
        String refreshToken = authRealmObject.getRefreshToken();
        if (refreshToken != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, refreshToken, false);
        }
        String disneyIdAccessToken = authRealmObject.getDisneyIdAccessToken();
        if (disneyIdAccessToken != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, disneyIdAccessToken, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void on(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(AuthRealmObject.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(AuthRealmObject.class);
        while (it.hasNext()) {
            AuthRealmObject authRealmObject = (AuthRealmObject) it.next();
            if (!map.containsKey(authRealmObject)) {
                if ((authRealmObject instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(authRealmObject)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) authRealmObject;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(authRealmObject, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(authRealmObject, Long.valueOf(jCreateRow));
                String cognitoId = authRealmObject.getCognitoId();
                if (cognitoId != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, cognitoId, false);
                }
                String token = authRealmObject.getToken();
                if (token != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, token, false);
                }
                String refreshToken = authRealmObject.getRefreshToken();
                if (refreshToken != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, refreshToken, false);
                }
                String disneyIdAccessToken = authRealmObject.getDisneyIdAccessToken();
                if (disneyIdAccessToken != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, disneyIdAccessToken, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long pn(M m, AuthRealmObject authRealmObject, Map<Z, Long> map) {
        if ((authRealmObject instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(authRealmObject)) {
            io.realm.internal.o oVar = (io.realm.internal.o) authRealmObject;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(AuthRealmObject.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(AuthRealmObject.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(authRealmObject, Long.valueOf(jCreateRow));
        String cognitoId = authRealmObject.getCognitoId();
        if (cognitoId != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, cognitoId, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        String token = authRealmObject.getToken();
        if (token != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, token, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        String refreshToken = authRealmObject.getRefreshToken();
        if (refreshToken != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, refreshToken, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        }
        String disneyIdAccessToken = authRealmObject.getDisneyIdAccessToken();
        if (disneyIdAccessToken != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, disneyIdAccessToken, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void qn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(AuthRealmObject.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(AuthRealmObject.class);
        while (it.hasNext()) {
            AuthRealmObject authRealmObject = (AuthRealmObject) it.next();
            if (!map.containsKey(authRealmObject)) {
                if ((authRealmObject instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(authRealmObject)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) authRealmObject;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(authRealmObject, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(authRealmObject, Long.valueOf(jCreateRow));
                String cognitoId = authRealmObject.getCognitoId();
                if (cognitoId != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, cognitoId, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                String token = authRealmObject.getToken();
                if (token != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, token, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                String refreshToken = authRealmObject.getRefreshToken();
                if (refreshToken != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, refreshToken, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
                String disneyIdAccessToken = authRealmObject.getDisneyIdAccessToken();
                if (disneyIdAccessToken != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, disneyIdAccessToken, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_realm_AuthRealmObjectRealmProxy rn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(AuthRealmObject.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_realm_AuthRealmObjectRealmProxy jp_tokyodisneyresort_portalapp_domain_realm_authrealmobjectrealmproxy = new jp_tokyodisneyresort_portalapp_domain_realm_AuthRealmObjectRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_realm_authrealmobjectrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.AuthRealmObject, io.realm.A4
    public void Dj(String str) {
        if (!this.g.g()) {
            this.g.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'token' to null.");
            }
            this.g.f().a(this.f.f, str);
            return;
        }
        if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'token' to null.");
            }
            qVarF.b().O(this.f.f, qVarF.T(), str, true);
        }
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.g != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.f = (a) dVar.c();
        J<AuthRealmObject> j = new J<>(this);
        this.g = j;
        j.m(dVar.e());
        this.g.n(dVar.f());
        this.g.j(dVar.b());
        this.g.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.AuthRealmObject, io.realm.A4
    public void L7(String str) {
        if (!this.g.g()) {
            this.g.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'refreshToken' to null.");
            }
            this.g.f().a(this.f.g, str);
            return;
        }
        if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'refreshToken' to null.");
            }
            qVarF.b().O(this.f.g, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.AuthRealmObject, io.realm.A4
    /* JADX INFO: renamed from: Lf */
    public String getCognitoId() {
        this.g.e().i();
        return this.g.f().O(this.f.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.AuthRealmObject, io.realm.A4
    public void Mk(String str) {
        if (!this.g.g()) {
            this.g.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'cognitoId' to null.");
            }
            this.g.f().a(this.f.e, str);
            return;
        }
        if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'cognitoId' to null.");
            }
            qVarF.b().O(this.f.e, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.AuthRealmObject, io.realm.A4
    /* JADX INFO: renamed from: d8 */
    public String getToken() {
        this.g.e().i();
        return this.g.f().O(this.f.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.AuthRealmObject, io.realm.A4
    /* JADX INFO: renamed from: pd */
    public String getDisneyIdAccessToken() {
        this.g.e().i();
        return this.g.f().O(this.f.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.AuthRealmObject, io.realm.A4
    /* JADX INFO: renamed from: sb */
    public String getRefreshToken() {
        this.g.e().i();
        return this.g.f().O(this.f.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.AuthRealmObject, io.realm.A4
    public void w7(String str) {
        if (!this.g.g()) {
            this.g.e().i();
            if (str == null) {
                this.g.f().n(this.f.h);
                return;
            } else {
                this.g.f().a(this.f.h, str);
                return;
            }
        }
        if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            if (str == null) {
                qVarF.b().N(this.f.h, qVarF.T(), true);
            } else {
                qVarF.b().O(this.f.h, qVarF.T(), str, true);
            }
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.g;
    }
}

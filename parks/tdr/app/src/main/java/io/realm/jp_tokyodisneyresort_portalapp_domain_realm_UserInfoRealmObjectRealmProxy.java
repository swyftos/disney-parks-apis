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
import jp.tokyodisneyresort.portalapp.domain.realm.UserInfoRealmObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_realm_UserInfoRealmObjectRealmProxy extends UserInfoRealmObject implements io.realm.internal.o, K4 {
    private static final OsObjectSchemaInfo h = pn();
    private a f;
    private J<UserInfoRealmObject> g;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;
        long i;

        a(OsSchemaInfo osSchemaInfo) {
            super(5);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("UserInfoRealmObject");
            this.e = a("firstName", "firstName", osObjectSchemaInfoB);
            this.f = a("avatarId", "avatarId", osObjectSchemaInfoB);
            this.g = a("avatarUrl", "avatarUrl", osObjectSchemaInfoB);
            this.h = a("avatarAnimationUrl", "avatarAnimationUrl", osObjectSchemaInfoB);
            this.i = a("swid", "swid", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
            aVar2.g = aVar.g;
            aVar2.h = aVar.h;
            aVar2.i = aVar.i;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_realm_UserInfoRealmObjectRealmProxy() {
        this.g.k();
    }

    public static UserInfoRealmObject ln(M m, a aVar, UserInfoRealmObject userInfoRealmObject, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(userInfoRealmObject);
        if (oVar != null) {
            return (UserInfoRealmObject) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(UserInfoRealmObject.class), set);
        osObjectBuilder.n1(aVar.e, userInfoRealmObject.getFirstName());
        osObjectBuilder.i1(aVar.f, Long.valueOf(userInfoRealmObject.getAvatarId()));
        osObjectBuilder.n1(aVar.g, userInfoRealmObject.getAvatarUrl());
        osObjectBuilder.n1(aVar.h, userInfoRealmObject.getAvatarAnimationUrl());
        osObjectBuilder.n1(aVar.i, userInfoRealmObject.getSwid());
        jp_tokyodisneyresort_portalapp_domain_realm_UserInfoRealmObjectRealmProxy jp_tokyodisneyresort_portalapp_domain_realm_userinforealmobjectrealmproxyVn = vn(m, osObjectBuilder.o1());
        map.put(userInfoRealmObject, jp_tokyodisneyresort_portalapp_domain_realm_userinforealmobjectrealmproxyVn);
        return jp_tokyodisneyresort_portalapp_domain_realm_userinforealmobjectrealmproxyVn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static UserInfoRealmObject mn(M m, a aVar, UserInfoRealmObject userInfoRealmObject, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((userInfoRealmObject instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(userInfoRealmObject)) {
            io.realm.internal.o oVar = (io.realm.internal.o) userInfoRealmObject;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return userInfoRealmObject;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(userInfoRealmObject);
        return z2 != null ? (UserInfoRealmObject) z2 : ln(m, aVar, userInfoRealmObject, z, map, set);
    }

    public static a nn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static UserInfoRealmObject on(UserInfoRealmObject userInfoRealmObject, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        UserInfoRealmObject userInfoRealmObject2;
        if (i > i2 || userInfoRealmObject == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(userInfoRealmObject);
        if (aVar == null) {
            userInfoRealmObject2 = new UserInfoRealmObject();
            map.put(userInfoRealmObject, new io.realm.internal.o.a<>(i, userInfoRealmObject2));
        } else {
            if (i >= aVar.a) {
                return (UserInfoRealmObject) aVar.b;
            }
            UserInfoRealmObject userInfoRealmObject3 = (UserInfoRealmObject) aVar.b;
            aVar.a = i;
            userInfoRealmObject2 = userInfoRealmObject3;
        }
        userInfoRealmObject2.Y(userInfoRealmObject.getFirstName());
        userInfoRealmObject2.m9(userInfoRealmObject.getAvatarId());
        userInfoRealmObject2.n7(userInfoRealmObject.getAvatarUrl());
        userInfoRealmObject2.Ej(userInfoRealmObject.getAvatarAnimationUrl());
        userInfoRealmObject2.h5(userInfoRealmObject.getSwid());
        return userInfoRealmObject2;
    }

    private static OsObjectSchemaInfo pn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "UserInfoRealmObject", false, 5, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "firstName", realmFieldType, false, false, true);
        bVar.b("", "avatarId", RealmFieldType.INTEGER, false, false, true);
        bVar.b("", "avatarUrl", realmFieldType, false, false, true);
        bVar.b("", "avatarAnimationUrl", realmFieldType, false, false, false);
        bVar.b("", "swid", realmFieldType, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo qn() {
        return h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long rn(M m, UserInfoRealmObject userInfoRealmObject, Map<Z, Long> map) {
        if ((userInfoRealmObject instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(userInfoRealmObject)) {
            io.realm.internal.o oVar = (io.realm.internal.o) userInfoRealmObject;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(UserInfoRealmObject.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(UserInfoRealmObject.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(userInfoRealmObject, Long.valueOf(jCreateRow));
        String firstName = userInfoRealmObject.getFirstName();
        if (firstName != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, firstName, false);
        }
        Table.nativeSetLong(nativePtr, aVar.f, jCreateRow, userInfoRealmObject.getAvatarId(), false);
        String avatarUrl = userInfoRealmObject.getAvatarUrl();
        if (avatarUrl != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, avatarUrl, false);
        }
        String avatarAnimationUrl = userInfoRealmObject.getAvatarAnimationUrl();
        if (avatarAnimationUrl != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, avatarAnimationUrl, false);
        }
        String swid = userInfoRealmObject.getSwid();
        if (swid != null) {
            Table.nativeSetString(nativePtr, aVar.i, jCreateRow, swid, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void sn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(UserInfoRealmObject.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(UserInfoRealmObject.class);
        while (it.hasNext()) {
            UserInfoRealmObject userInfoRealmObject = (UserInfoRealmObject) it.next();
            if (!map.containsKey(userInfoRealmObject)) {
                if ((userInfoRealmObject instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(userInfoRealmObject)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) userInfoRealmObject;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(userInfoRealmObject, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(userInfoRealmObject, Long.valueOf(jCreateRow));
                String firstName = userInfoRealmObject.getFirstName();
                if (firstName != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, firstName, false);
                }
                Table.nativeSetLong(nativePtr, aVar.f, jCreateRow, userInfoRealmObject.getAvatarId(), false);
                String avatarUrl = userInfoRealmObject.getAvatarUrl();
                if (avatarUrl != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, avatarUrl, false);
                }
                String avatarAnimationUrl = userInfoRealmObject.getAvatarAnimationUrl();
                if (avatarAnimationUrl != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, avatarAnimationUrl, false);
                }
                String swid = userInfoRealmObject.getSwid();
                if (swid != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jCreateRow, swid, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long tn(M m, UserInfoRealmObject userInfoRealmObject, Map<Z, Long> map) {
        if ((userInfoRealmObject instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(userInfoRealmObject)) {
            io.realm.internal.o oVar = (io.realm.internal.o) userInfoRealmObject;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(UserInfoRealmObject.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(UserInfoRealmObject.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(userInfoRealmObject, Long.valueOf(jCreateRow));
        String firstName = userInfoRealmObject.getFirstName();
        if (firstName != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, firstName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        Table.nativeSetLong(nativePtr, aVar.f, jCreateRow, userInfoRealmObject.getAvatarId(), false);
        String avatarUrl = userInfoRealmObject.getAvatarUrl();
        if (avatarUrl != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, avatarUrl, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        }
        String avatarAnimationUrl = userInfoRealmObject.getAvatarAnimationUrl();
        if (avatarAnimationUrl != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, avatarAnimationUrl, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
        }
        String swid = userInfoRealmObject.getSwid();
        if (swid != null) {
            Table.nativeSetString(nativePtr, aVar.i, jCreateRow, swid, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void un(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(UserInfoRealmObject.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(UserInfoRealmObject.class);
        while (it.hasNext()) {
            UserInfoRealmObject userInfoRealmObject = (UserInfoRealmObject) it.next();
            if (!map.containsKey(userInfoRealmObject)) {
                if ((userInfoRealmObject instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(userInfoRealmObject)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) userInfoRealmObject;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(userInfoRealmObject, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(userInfoRealmObject, Long.valueOf(jCreateRow));
                String firstName = userInfoRealmObject.getFirstName();
                if (firstName != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, firstName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                Table.nativeSetLong(nativePtr, aVar.f, jCreateRow, userInfoRealmObject.getAvatarId(), false);
                String avatarUrl = userInfoRealmObject.getAvatarUrl();
                if (avatarUrl != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, avatarUrl, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
                String avatarAnimationUrl = userInfoRealmObject.getAvatarAnimationUrl();
                if (avatarAnimationUrl != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, avatarAnimationUrl, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
                }
                String swid = userInfoRealmObject.getSwid();
                if (swid != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jCreateRow, swid, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_realm_UserInfoRealmObjectRealmProxy vn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(UserInfoRealmObject.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_realm_UserInfoRealmObjectRealmProxy jp_tokyodisneyresort_portalapp_domain_realm_userinforealmobjectrealmproxy = new jp_tokyodisneyresort_portalapp_domain_realm_UserInfoRealmObjectRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_realm_userinforealmobjectrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.UserInfoRealmObject, io.realm.K4
    public void Ej(String str) {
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
    public void Ki() {
        if (this.g != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.f = (a) dVar.c();
        J<UserInfoRealmObject> j = new J<>(this);
        this.g = j;
        j.m(dVar.e());
        this.g.n(dVar.f());
        this.g.j(dVar.b());
        this.g.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.UserInfoRealmObject, io.realm.K4
    /* JADX INFO: renamed from: Ue */
    public String getAvatarAnimationUrl() {
        this.g.e().i();
        return this.g.f().O(this.f.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.UserInfoRealmObject, io.realm.K4
    /* JADX INFO: renamed from: V */
    public String getFirstName() {
        this.g.e().i();
        return this.g.f().O(this.f.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.UserInfoRealmObject, io.realm.K4
    public void Y(String str) {
        if (!this.g.g()) {
            this.g.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'firstName' to null.");
            }
            this.g.f().a(this.f.e, str);
            return;
        }
        if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'firstName' to null.");
            }
            qVarF.b().O(this.f.e, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.UserInfoRealmObject, io.realm.K4
    /* JADX INFO: renamed from: Ze */
    public long getAvatarId() {
        this.g.e().i();
        return this.g.f().E(this.f.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.UserInfoRealmObject, io.realm.K4
    public void h5(String str) {
        if (!this.g.g()) {
            this.g.e().i();
            if (str == null) {
                this.g.f().n(this.f.i);
                return;
            } else {
                this.g.f().a(this.f.i, str);
                return;
            }
        }
        if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            if (str == null) {
                qVarF.b().N(this.f.i, qVarF.T(), true);
            } else {
                qVarF.b().O(this.f.i, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.UserInfoRealmObject, io.realm.K4
    public void m9(long j) {
        if (!this.g.g()) {
            this.g.e().i();
            this.g.f().j(this.f.f, j);
        } else if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            qVarF.b().M(this.f.f, qVarF.T(), j, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.UserInfoRealmObject, io.realm.K4
    /* JADX INFO: renamed from: n6 */
    public String getSwid() {
        this.g.e().i();
        return this.g.f().O(this.f.i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.UserInfoRealmObject, io.realm.K4
    public void n7(String str) {
        if (!this.g.g()) {
            this.g.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'avatarUrl' to null.");
            }
            this.g.f().a(this.f.g, str);
            return;
        }
        if (this.g.c()) {
            io.realm.internal.q qVarF = this.g.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'avatarUrl' to null.");
            }
            qVarF.b().O(this.f.g, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.UserInfoRealmObject, io.realm.K4
    /* JADX INFO: renamed from: nd */
    public String getAvatarUrl() {
        this.g.e().i();
        return this.g.f().O(this.f.g);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.g;
    }
}

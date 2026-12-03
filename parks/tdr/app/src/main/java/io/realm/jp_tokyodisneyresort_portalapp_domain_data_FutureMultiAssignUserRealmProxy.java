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
import jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignUser;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignUserRealmProxy extends FutureMultiAssignUser implements io.realm.internal.o, InterfaceC1559k2 {
    private static final OsObjectSchemaInfo i = jn();
    private a g;
    private J<FutureMultiAssignUser> h;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;
        long i;
        long j;

        a(OsSchemaInfo osSchemaInfo) {
            super(6);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("FutureMultiAssignUser");
            this.e = a("userUuid", "userUuid", osObjectSchemaInfoB);
            this.f = a("lastName", "lastName", osObjectSchemaInfoB);
            this.g = a("firstName", "firstName", osObjectSchemaInfoB);
            this.h = a("pronunciationName", "pronunciationName", osObjectSchemaInfoB);
            this.i = a("avatarImage", "avatarImage", osObjectSchemaInfoB);
            this.j = a("countryCode", "countryCode", osObjectSchemaInfoB);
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
            aVar2.j = aVar.j;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignUserRealmProxy() {
        this.h.k();
    }

    public static FutureMultiAssignUser fn(M m, a aVar, FutureMultiAssignUser futureMultiAssignUser, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(futureMultiAssignUser);
        if (oVar != null) {
            return (FutureMultiAssignUser) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(FutureMultiAssignUser.class), set);
        osObjectBuilder.n1(aVar.e, futureMultiAssignUser.getUserUuid());
        osObjectBuilder.n1(aVar.f, futureMultiAssignUser.getLastName());
        osObjectBuilder.n1(aVar.g, futureMultiAssignUser.getFirstName());
        osObjectBuilder.n1(aVar.h, futureMultiAssignUser.getPronunciationName());
        osObjectBuilder.n1(aVar.i, futureMultiAssignUser.getAvatarImage());
        osObjectBuilder.n1(aVar.j, futureMultiAssignUser.getCountryCode());
        jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignUserRealmProxy jp_tokyodisneyresort_portalapp_domain_data_futuremultiassignuserrealmproxyPn = pn(m, osObjectBuilder.o1());
        map.put(futureMultiAssignUser, jp_tokyodisneyresort_portalapp_domain_data_futuremultiassignuserrealmproxyPn);
        return jp_tokyodisneyresort_portalapp_domain_data_futuremultiassignuserrealmproxyPn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static FutureMultiAssignUser gn(M m, a aVar, FutureMultiAssignUser futureMultiAssignUser, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((futureMultiAssignUser instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(futureMultiAssignUser)) {
            io.realm.internal.o oVar = (io.realm.internal.o) futureMultiAssignUser;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return futureMultiAssignUser;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(futureMultiAssignUser);
        return z2 != null ? (FutureMultiAssignUser) z2 : fn(m, aVar, futureMultiAssignUser, z, map, set);
    }

    public static a hn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static FutureMultiAssignUser in(FutureMultiAssignUser futureMultiAssignUser, int i2, int i3, Map<Z, io.realm.internal.o.a<Z>> map) {
        FutureMultiAssignUser futureMultiAssignUser2;
        if (i2 > i3 || futureMultiAssignUser == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(futureMultiAssignUser);
        if (aVar == null) {
            futureMultiAssignUser2 = new FutureMultiAssignUser();
            map.put(futureMultiAssignUser, new io.realm.internal.o.a<>(i2, futureMultiAssignUser2));
        } else {
            if (i2 >= aVar.a) {
                return (FutureMultiAssignUser) aVar.b;
            }
            FutureMultiAssignUser futureMultiAssignUser3 = (FutureMultiAssignUser) aVar.b;
            aVar.a = i2;
            futureMultiAssignUser2 = futureMultiAssignUser3;
        }
        futureMultiAssignUser2.B1(futureMultiAssignUser.getUserUuid());
        futureMultiAssignUser2.j0(futureMultiAssignUser.getLastName());
        futureMultiAssignUser2.Y(futureMultiAssignUser.getFirstName());
        futureMultiAssignUser2.u1(futureMultiAssignUser.getPronunciationName());
        futureMultiAssignUser2.t1(futureMultiAssignUser.getAvatarImage());
        futureMultiAssignUser2.D1(futureMultiAssignUser.getCountryCode());
        return futureMultiAssignUser2;
    }

    private static OsObjectSchemaInfo jn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "FutureMultiAssignUser", false, 6, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "userUuid", realmFieldType, false, false, false);
        bVar.b("", "lastName", realmFieldType, false, false, false);
        bVar.b("", "firstName", realmFieldType, false, false, false);
        bVar.b("", "pronunciationName", realmFieldType, false, false, false);
        bVar.b("", "avatarImage", realmFieldType, false, false, false);
        bVar.b("", "countryCode", realmFieldType, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo kn() {
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long ln(M m, FutureMultiAssignUser futureMultiAssignUser, Map<Z, Long> map) {
        if ((futureMultiAssignUser instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(futureMultiAssignUser)) {
            io.realm.internal.o oVar = (io.realm.internal.o) futureMultiAssignUser;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(FutureMultiAssignUser.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FutureMultiAssignUser.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(futureMultiAssignUser, Long.valueOf(jCreateRow));
        String userUuid = futureMultiAssignUser.getUserUuid();
        if (userUuid != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, userUuid, false);
        }
        String lastName = futureMultiAssignUser.getLastName();
        if (lastName != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, lastName, false);
        }
        String firstName = futureMultiAssignUser.getFirstName();
        if (firstName != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, firstName, false);
        }
        String pronunciationName = futureMultiAssignUser.getPronunciationName();
        if (pronunciationName != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, pronunciationName, false);
        }
        String avatarImage = futureMultiAssignUser.getAvatarImage();
        if (avatarImage != null) {
            Table.nativeSetString(nativePtr, aVar.i, jCreateRow, avatarImage, false);
        }
        String countryCode = futureMultiAssignUser.getCountryCode();
        if (countryCode != null) {
            Table.nativeSetString(nativePtr, aVar.j, jCreateRow, countryCode, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void mn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(FutureMultiAssignUser.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FutureMultiAssignUser.class);
        while (it.hasNext()) {
            FutureMultiAssignUser futureMultiAssignUser = (FutureMultiAssignUser) it.next();
            if (!map.containsKey(futureMultiAssignUser)) {
                if ((futureMultiAssignUser instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(futureMultiAssignUser)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) futureMultiAssignUser;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(futureMultiAssignUser, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(futureMultiAssignUser, Long.valueOf(jCreateRow));
                String userUuid = futureMultiAssignUser.getUserUuid();
                if (userUuid != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, userUuid, false);
                }
                String lastName = futureMultiAssignUser.getLastName();
                if (lastName != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, lastName, false);
                }
                String firstName = futureMultiAssignUser.getFirstName();
                if (firstName != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, firstName, false);
                }
                String pronunciationName = futureMultiAssignUser.getPronunciationName();
                if (pronunciationName != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, pronunciationName, false);
                }
                String avatarImage = futureMultiAssignUser.getAvatarImage();
                if (avatarImage != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jCreateRow, avatarImage, false);
                }
                String countryCode = futureMultiAssignUser.getCountryCode();
                if (countryCode != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jCreateRow, countryCode, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long nn(M m, FutureMultiAssignUser futureMultiAssignUser, Map<Z, Long> map) {
        if ((futureMultiAssignUser instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(futureMultiAssignUser)) {
            io.realm.internal.o oVar = (io.realm.internal.o) futureMultiAssignUser;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(FutureMultiAssignUser.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FutureMultiAssignUser.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(futureMultiAssignUser, Long.valueOf(jCreateRow));
        String userUuid = futureMultiAssignUser.getUserUuid();
        if (userUuid != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, userUuid, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        String lastName = futureMultiAssignUser.getLastName();
        if (lastName != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, lastName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        String firstName = futureMultiAssignUser.getFirstName();
        if (firstName != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, firstName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        }
        String pronunciationName = futureMultiAssignUser.getPronunciationName();
        if (pronunciationName != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, pronunciationName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
        }
        String avatarImage = futureMultiAssignUser.getAvatarImage();
        if (avatarImage != null) {
            Table.nativeSetString(nativePtr, aVar.i, jCreateRow, avatarImage, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
        }
        String countryCode = futureMultiAssignUser.getCountryCode();
        if (countryCode != null) {
            Table.nativeSetString(nativePtr, aVar.j, jCreateRow, countryCode, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.j, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void on(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(FutureMultiAssignUser.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FutureMultiAssignUser.class);
        while (it.hasNext()) {
            FutureMultiAssignUser futureMultiAssignUser = (FutureMultiAssignUser) it.next();
            if (!map.containsKey(futureMultiAssignUser)) {
                if ((futureMultiAssignUser instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(futureMultiAssignUser)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) futureMultiAssignUser;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(futureMultiAssignUser, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(futureMultiAssignUser, Long.valueOf(jCreateRow));
                String userUuid = futureMultiAssignUser.getUserUuid();
                if (userUuid != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, userUuid, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                String lastName = futureMultiAssignUser.getLastName();
                if (lastName != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, lastName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                String firstName = futureMultiAssignUser.getFirstName();
                if (firstName != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, firstName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
                String pronunciationName = futureMultiAssignUser.getPronunciationName();
                if (pronunciationName != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, pronunciationName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
                }
                String avatarImage = futureMultiAssignUser.getAvatarImage();
                if (avatarImage != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jCreateRow, avatarImage, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
                }
                String countryCode = futureMultiAssignUser.getCountryCode();
                if (countryCode != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jCreateRow, countryCode, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.j, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignUserRealmProxy pn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(FutureMultiAssignUser.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignUserRealmProxy jp_tokyodisneyresort_portalapp_domain_data_futuremultiassignuserrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignUserRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_futuremultiassignuserrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignUser, io.realm.InterfaceC1559k2
    public void B1(String str) {
        if (!this.h.g()) {
            this.h.e().i();
            if (str == null) {
                this.h.f().n(this.g.e);
                return;
            } else {
                this.h.f().a(this.g.e, str);
                return;
            }
        }
        if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            if (str == null) {
                qVarF.b().N(this.g.e, qVarF.T(), true);
            } else {
                qVarF.b().O(this.g.e, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignUser, io.realm.InterfaceC1559k2
    public void D1(String str) {
        if (!this.h.g()) {
            this.h.e().i();
            if (str == null) {
                this.h.f().n(this.g.j);
                return;
            } else {
                this.h.f().a(this.g.j, str);
                return;
            }
        }
        if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            if (str == null) {
                qVarF.b().N(this.g.j, qVarF.T(), true);
            } else {
                qVarF.b().O(this.g.j, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignUser, io.realm.InterfaceC1559k2
    /* JADX INFO: renamed from: E1 */
    public String getPronunciationName() {
        this.h.e().i();
        return this.h.f().O(this.g.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignUser, io.realm.InterfaceC1559k2
    /* JADX INFO: renamed from: K1 */
    public String getUserUuid() {
        this.h.e().i();
        return this.h.f().O(this.g.e);
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.h != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.g = (a) dVar.c();
        J<FutureMultiAssignUser> j = new J<>(this);
        this.h = j;
        j.m(dVar.e());
        this.h.n(dVar.f());
        this.h.j(dVar.b());
        this.h.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignUser, io.realm.InterfaceC1559k2
    /* JADX INFO: renamed from: V */
    public String getFirstName() {
        this.h.e().i();
        return this.h.f().O(this.g.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignUser, io.realm.InterfaceC1559k2
    public void Y(String str) {
        if (!this.h.g()) {
            this.h.e().i();
            if (str == null) {
                this.h.f().n(this.g.g);
                return;
            } else {
                this.h.f().a(this.g.g, str);
                return;
            }
        }
        if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            if (str == null) {
                qVarF.b().N(this.g.g, qVarF.T(), true);
            } else {
                qVarF.b().O(this.g.g, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignUser, io.realm.InterfaceC1559k2
    public void j0(String str) {
        if (!this.h.g()) {
            this.h.e().i();
            if (str == null) {
                this.h.f().n(this.g.f);
                return;
            } else {
                this.h.f().a(this.g.f, str);
                return;
            }
        }
        if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            if (str == null) {
                qVarF.b().N(this.g.f, qVarF.T(), true);
            } else {
                qVarF.b().O(this.g.f, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignUser, io.realm.InterfaceC1559k2
    /* JADX INFO: renamed from: p0 */
    public String getLastName() {
        this.h.e().i();
        return this.h.f().O(this.g.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignUser, io.realm.InterfaceC1559k2
    /* JADX INFO: renamed from: r1 */
    public String getAvatarImage() {
        this.h.e().i();
        return this.h.f().O(this.g.i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignUser, io.realm.InterfaceC1559k2
    public void t1(String str) {
        if (!this.h.g()) {
            this.h.e().i();
            if (str == null) {
                this.h.f().n(this.g.i);
                return;
            } else {
                this.h.f().a(this.g.i, str);
                return;
            }
        }
        if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            if (str == null) {
                qVarF.b().N(this.g.i, qVarF.T(), true);
            } else {
                qVarF.b().O(this.g.i, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignUser, io.realm.InterfaceC1559k2
    public void u1(String str) {
        if (!this.h.g()) {
            this.h.e().i();
            if (str == null) {
                this.h.f().n(this.g.h);
                return;
            } else {
                this.h.f().a(this.g.h, str);
                return;
            }
        }
        if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            if (str == null) {
                qVarF.b().N(this.g.h, qVarF.T(), true);
            } else {
                qVarF.b().O(this.g.h, qVarF.T(), str, true);
            }
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.h;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignUser, io.realm.InterfaceC1559k2
    /* JADX INFO: renamed from: x1 */
    public String getCountryCode() {
        this.h.e().i();
        return this.h.f().O(this.g.j);
    }
}

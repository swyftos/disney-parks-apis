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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignUserRealmProxy extends FutureMultiAssignUser implements io.realm.internal.o, InterfaceC3552n2 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final OsObjectSchemaInfo f35901i = Pn();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private a f35902g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private J<FutureMultiAssignUser> f35903h;

    static final class a extends io.realm.internal.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f35904e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f35905f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        long f35906g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        long f35907h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        long f35908i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        long f35909j;

        a(OsSchemaInfo osSchemaInfo) {
            super(6);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("FutureMultiAssignUser");
            this.f35904e = a("userUuid", "userUuid", osObjectSchemaInfoB);
            this.f35905f = a("lastName", "lastName", osObjectSchemaInfoB);
            this.f35906g = a("firstName", "firstName", osObjectSchemaInfoB);
            this.f35907h = a("pronunciationName", "pronunciationName", osObjectSchemaInfoB);
            this.f35908i = a("avatarImage", "avatarImage", osObjectSchemaInfoB);
            this.f35909j = a("countryCode", "countryCode", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.f35904e = aVar.f35904e;
            aVar2.f35905f = aVar.f35905f;
            aVar2.f35906g = aVar.f35906g;
            aVar2.f35907h = aVar.f35907h;
            aVar2.f35908i = aVar.f35908i;
            aVar2.f35909j = aVar.f35909j;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignUserRealmProxy() {
        this.f35903h.k();
    }

    public static FutureMultiAssignUser Ln(M m10, a aVar, FutureMultiAssignUser futureMultiAssignUser, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        io.realm.internal.o oVar = map.get(futureMultiAssignUser);
        if (oVar != null) {
            return (FutureMultiAssignUser) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m10.n1(FutureMultiAssignUser.class), set);
        osObjectBuilder.n1(aVar.f35904e, futureMultiAssignUser.getUserUuid());
        osObjectBuilder.n1(aVar.f35905f, futureMultiAssignUser.getLastName());
        osObjectBuilder.n1(aVar.f35906g, futureMultiAssignUser.getFirstName());
        osObjectBuilder.n1(aVar.f35907h, futureMultiAssignUser.getPronunciationName());
        osObjectBuilder.n1(aVar.f35908i, futureMultiAssignUser.getAvatarImage());
        osObjectBuilder.n1(aVar.f35909j, futureMultiAssignUser.getCountryCode());
        jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignUserRealmProxy jp_tokyodisneyresort_portalapp_domain_data_futuremultiassignuserrealmproxyVn = Vn(m10, osObjectBuilder.o1());
        map.put(futureMultiAssignUser, jp_tokyodisneyresort_portalapp_domain_data_futuremultiassignuserrealmproxyVn);
        return jp_tokyodisneyresort_portalapp_domain_data_futuremultiassignuserrealmproxyVn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static FutureMultiAssignUser Mn(M m10, a aVar, FutureMultiAssignUser futureMultiAssignUser, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        if ((futureMultiAssignUser instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(futureMultiAssignUser)) {
            io.realm.internal.o oVar = (io.realm.internal.o) futureMultiAssignUser;
            if (oVar.Kd().e() != null) {
                AbstractC3452a abstractC3452aE = oVar.Kd().e();
                if (abstractC3452aE.f34658b != m10.f34658b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC3452aE.getPath().equals(m10.getPath())) {
                    return futureMultiAssignUser;
                }
            }
        }
        AbstractC3452a.f34656k.get();
        Z z11 = (io.realm.internal.o) map.get(futureMultiAssignUser);
        return z11 != null ? (FutureMultiAssignUser) z11 : Ln(m10, aVar, futureMultiAssignUser, z10, map, set);
    }

    public static a Nn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static FutureMultiAssignUser On(FutureMultiAssignUser futureMultiAssignUser, int i10, int i11, Map<Z, io.realm.internal.o.a<Z>> map) {
        FutureMultiAssignUser futureMultiAssignUser2;
        if (i10 > i11 || futureMultiAssignUser == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(futureMultiAssignUser);
        if (aVar == null) {
            futureMultiAssignUser2 = new FutureMultiAssignUser();
            map.put(futureMultiAssignUser, new io.realm.internal.o.a<>(i10, futureMultiAssignUser2));
        } else {
            if (i10 >= aVar.f34852a) {
                return (FutureMultiAssignUser) aVar.f34853b;
            }
            FutureMultiAssignUser futureMultiAssignUser3 = (FutureMultiAssignUser) aVar.f34853b;
            aVar.f34852a = i10;
            futureMultiAssignUser2 = futureMultiAssignUser3;
        }
        futureMultiAssignUser2.C1(futureMultiAssignUser.getUserUuid());
        futureMultiAssignUser2.j0(futureMultiAssignUser.getLastName());
        futureMultiAssignUser2.Y(futureMultiAssignUser.getFirstName());
        futureMultiAssignUser2.u1(futureMultiAssignUser.getPronunciationName());
        futureMultiAssignUser2.t1(futureMultiAssignUser.getAvatarImage());
        futureMultiAssignUser2.E1(futureMultiAssignUser.getCountryCode());
        return futureMultiAssignUser2;
    }

    private static OsObjectSchemaInfo Pn() {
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

    public static OsObjectSchemaInfo Qn() {
        return f35901i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Rn(M m10, FutureMultiAssignUser futureMultiAssignUser, Map<Z, Long> map) {
        if ((futureMultiAssignUser instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(futureMultiAssignUser)) {
            io.realm.internal.o oVar = (io.realm.internal.o) futureMultiAssignUser;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(FutureMultiAssignUser.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(FutureMultiAssignUser.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(futureMultiAssignUser, Long.valueOf(jCreateRow));
        String userUuid = futureMultiAssignUser.getUserUuid();
        if (userUuid != null) {
            Table.nativeSetString(nativePtr, aVar.f35904e, jCreateRow, userUuid, false);
        }
        String lastName = futureMultiAssignUser.getLastName();
        if (lastName != null) {
            Table.nativeSetString(nativePtr, aVar.f35905f, jCreateRow, lastName, false);
        }
        String firstName = futureMultiAssignUser.getFirstName();
        if (firstName != null) {
            Table.nativeSetString(nativePtr, aVar.f35906g, jCreateRow, firstName, false);
        }
        String pronunciationName = futureMultiAssignUser.getPronunciationName();
        if (pronunciationName != null) {
            Table.nativeSetString(nativePtr, aVar.f35907h, jCreateRow, pronunciationName, false);
        }
        String avatarImage = futureMultiAssignUser.getAvatarImage();
        if (avatarImage != null) {
            Table.nativeSetString(nativePtr, aVar.f35908i, jCreateRow, avatarImage, false);
        }
        String countryCode = futureMultiAssignUser.getCountryCode();
        if (countryCode != null) {
            Table.nativeSetString(nativePtr, aVar.f35909j, jCreateRow, countryCode, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Sn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(FutureMultiAssignUser.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(FutureMultiAssignUser.class);
        while (it.hasNext()) {
            FutureMultiAssignUser futureMultiAssignUser = (FutureMultiAssignUser) it.next();
            if (!map.containsKey(futureMultiAssignUser)) {
                if ((futureMultiAssignUser instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(futureMultiAssignUser)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) futureMultiAssignUser;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(futureMultiAssignUser, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(futureMultiAssignUser, Long.valueOf(jCreateRow));
                String userUuid = futureMultiAssignUser.getUserUuid();
                if (userUuid != null) {
                    Table.nativeSetString(nativePtr, aVar.f35904e, jCreateRow, userUuid, false);
                }
                String lastName = futureMultiAssignUser.getLastName();
                if (lastName != null) {
                    Table.nativeSetString(nativePtr, aVar.f35905f, jCreateRow, lastName, false);
                }
                String firstName = futureMultiAssignUser.getFirstName();
                if (firstName != null) {
                    Table.nativeSetString(nativePtr, aVar.f35906g, jCreateRow, firstName, false);
                }
                String pronunciationName = futureMultiAssignUser.getPronunciationName();
                if (pronunciationName != null) {
                    Table.nativeSetString(nativePtr, aVar.f35907h, jCreateRow, pronunciationName, false);
                }
                String avatarImage = futureMultiAssignUser.getAvatarImage();
                if (avatarImage != null) {
                    Table.nativeSetString(nativePtr, aVar.f35908i, jCreateRow, avatarImage, false);
                }
                String countryCode = futureMultiAssignUser.getCountryCode();
                if (countryCode != null) {
                    Table.nativeSetString(nativePtr, aVar.f35909j, jCreateRow, countryCode, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Tn(M m10, FutureMultiAssignUser futureMultiAssignUser, Map<Z, Long> map) {
        if ((futureMultiAssignUser instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(futureMultiAssignUser)) {
            io.realm.internal.o oVar = (io.realm.internal.o) futureMultiAssignUser;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(FutureMultiAssignUser.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(FutureMultiAssignUser.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(futureMultiAssignUser, Long.valueOf(jCreateRow));
        String userUuid = futureMultiAssignUser.getUserUuid();
        if (userUuid != null) {
            Table.nativeSetString(nativePtr, aVar.f35904e, jCreateRow, userUuid, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35904e, jCreateRow, false);
        }
        String lastName = futureMultiAssignUser.getLastName();
        if (lastName != null) {
            Table.nativeSetString(nativePtr, aVar.f35905f, jCreateRow, lastName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35905f, jCreateRow, false);
        }
        String firstName = futureMultiAssignUser.getFirstName();
        if (firstName != null) {
            Table.nativeSetString(nativePtr, aVar.f35906g, jCreateRow, firstName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35906g, jCreateRow, false);
        }
        String pronunciationName = futureMultiAssignUser.getPronunciationName();
        if (pronunciationName != null) {
            Table.nativeSetString(nativePtr, aVar.f35907h, jCreateRow, pronunciationName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35907h, jCreateRow, false);
        }
        String avatarImage = futureMultiAssignUser.getAvatarImage();
        if (avatarImage != null) {
            Table.nativeSetString(nativePtr, aVar.f35908i, jCreateRow, avatarImage, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35908i, jCreateRow, false);
        }
        String countryCode = futureMultiAssignUser.getCountryCode();
        if (countryCode != null) {
            Table.nativeSetString(nativePtr, aVar.f35909j, jCreateRow, countryCode, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.f35909j, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Un(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(FutureMultiAssignUser.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(FutureMultiAssignUser.class);
        while (it.hasNext()) {
            FutureMultiAssignUser futureMultiAssignUser = (FutureMultiAssignUser) it.next();
            if (!map.containsKey(futureMultiAssignUser)) {
                if ((futureMultiAssignUser instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(futureMultiAssignUser)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) futureMultiAssignUser;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(futureMultiAssignUser, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(futureMultiAssignUser, Long.valueOf(jCreateRow));
                String userUuid = futureMultiAssignUser.getUserUuid();
                if (userUuid != null) {
                    Table.nativeSetString(nativePtr, aVar.f35904e, jCreateRow, userUuid, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35904e, jCreateRow, false);
                }
                String lastName = futureMultiAssignUser.getLastName();
                if (lastName != null) {
                    Table.nativeSetString(nativePtr, aVar.f35905f, jCreateRow, lastName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35905f, jCreateRow, false);
                }
                String firstName = futureMultiAssignUser.getFirstName();
                if (firstName != null) {
                    Table.nativeSetString(nativePtr, aVar.f35906g, jCreateRow, firstName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35906g, jCreateRow, false);
                }
                String pronunciationName = futureMultiAssignUser.getPronunciationName();
                if (pronunciationName != null) {
                    Table.nativeSetString(nativePtr, aVar.f35907h, jCreateRow, pronunciationName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35907h, jCreateRow, false);
                }
                String avatarImage = futureMultiAssignUser.getAvatarImage();
                if (avatarImage != null) {
                    Table.nativeSetString(nativePtr, aVar.f35908i, jCreateRow, avatarImage, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35908i, jCreateRow, false);
                }
                String countryCode = futureMultiAssignUser.getCountryCode();
                if (countryCode != null) {
                    Table.nativeSetString(nativePtr, aVar.f35909j, jCreateRow, countryCode, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35909j, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignUserRealmProxy Vn(AbstractC3452a abstractC3452a, io.realm.internal.q qVar) {
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        dVar.g(abstractC3452a, qVar, abstractC3452a.W().h(FutureMultiAssignUser.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignUserRealmProxy jp_tokyodisneyresort_portalapp_domain_data_futuremultiassignuserrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignUserRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_futuremultiassignuserrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignUser, io.realm.InterfaceC3552n2
    public void C1(String str) {
        if (!this.f35903h.g()) {
            this.f35903h.e().i();
            if (str == null) {
                this.f35903h.f().n(this.f35902g.f35904e);
                return;
            } else {
                this.f35903h.f().a(this.f35902g.f35904e, str);
                return;
            }
        }
        if (this.f35903h.c()) {
            io.realm.internal.q qVarF = this.f35903h.f();
            if (str == null) {
                qVarF.b().N(this.f35902g.f35904e, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f35902g.f35904e, qVarF.S(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignUser, io.realm.InterfaceC3552n2
    public void E1(String str) {
        if (!this.f35903h.g()) {
            this.f35903h.e().i();
            if (str == null) {
                this.f35903h.f().n(this.f35902g.f35909j);
                return;
            } else {
                this.f35903h.f().a(this.f35902g.f35909j, str);
                return;
            }
        }
        if (this.f35903h.c()) {
            io.realm.internal.q qVarF = this.f35903h.f();
            if (str == null) {
                qVarF.b().N(this.f35902g.f35909j, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f35902g.f35909j, qVarF.S(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignUser, io.realm.InterfaceC3552n2
    /* JADX INFO: renamed from: G1 */
    public String getPronunciationName() {
        this.f35903h.e().i();
        return this.f35903h.f().O(this.f35902g.f35907h);
    }

    @Override // io.realm.internal.o
    public J<?> Kd() {
        return this.f35903h;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignUser, io.realm.InterfaceC3552n2
    /* JADX INFO: renamed from: M1 */
    public String getUserUuid() {
        this.f35903h.e().i();
        return this.f35903h.f().O(this.f35902g.f35904e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignUser, io.realm.InterfaceC3552n2
    /* JADX INFO: renamed from: V */
    public String getFirstName() {
        this.f35903h.e().i();
        return this.f35903h.f().O(this.f35902g.f35906g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignUser, io.realm.InterfaceC3552n2
    public void Y(String str) {
        if (!this.f35903h.g()) {
            this.f35903h.e().i();
            if (str == null) {
                this.f35903h.f().n(this.f35902g.f35906g);
                return;
            } else {
                this.f35903h.f().a(this.f35902g.f35906g, str);
                return;
            }
        }
        if (this.f35903h.c()) {
            io.realm.internal.q qVarF = this.f35903h.f();
            if (str == null) {
                qVarF.b().N(this.f35902g.f35906g, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f35902g.f35906g, qVarF.S(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignUser, io.realm.InterfaceC3552n2
    public void j0(String str) {
        if (!this.f35903h.g()) {
            this.f35903h.e().i();
            if (str == null) {
                this.f35903h.f().n(this.f35902g.f35905f);
                return;
            } else {
                this.f35903h.f().a(this.f35902g.f35905f, str);
                return;
            }
        }
        if (this.f35903h.c()) {
            io.realm.internal.q qVarF = this.f35903h.f();
            if (str == null) {
                qVarF.b().N(this.f35902g.f35905f, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f35902g.f35905f, qVarF.S(), str, true);
            }
        }
    }

    @Override // io.realm.internal.o
    public void jj() {
        if (this.f35903h != null) {
            return;
        }
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        this.f35902g = (a) dVar.c();
        J<FutureMultiAssignUser> j10 = new J<>(this);
        this.f35903h = j10;
        j10.m(dVar.e());
        this.f35903h.n(dVar.f());
        this.f35903h.j(dVar.b());
        this.f35903h.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignUser, io.realm.InterfaceC3552n2
    /* JADX INFO: renamed from: p0 */
    public String getLastName() {
        this.f35903h.e().i();
        return this.f35903h.f().O(this.f35902g.f35905f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignUser, io.realm.InterfaceC3552n2
    /* JADX INFO: renamed from: r1 */
    public String getAvatarImage() {
        this.f35903h.e().i();
        return this.f35903h.f().O(this.f35902g.f35908i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignUser, io.realm.InterfaceC3552n2
    public void t1(String str) {
        if (!this.f35903h.g()) {
            this.f35903h.e().i();
            if (str == null) {
                this.f35903h.f().n(this.f35902g.f35908i);
                return;
            } else {
                this.f35903h.f().a(this.f35902g.f35908i, str);
                return;
            }
        }
        if (this.f35903h.c()) {
            io.realm.internal.q qVarF = this.f35903h.f();
            if (str == null) {
                qVarF.b().N(this.f35902g.f35908i, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f35902g.f35908i, qVarF.S(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignUser, io.realm.InterfaceC3552n2
    public void u1(String str) {
        if (!this.f35903h.g()) {
            this.f35903h.e().i();
            if (str == null) {
                this.f35903h.f().n(this.f35902g.f35907h);
                return;
            } else {
                this.f35903h.f().a(this.f35902g.f35907h, str);
                return;
            }
        }
        if (this.f35903h.c()) {
            io.realm.internal.q qVarF = this.f35903h.f();
            if (str == null) {
                qVarF.b().N(this.f35902g.f35907h, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f35902g.f35907h, qVarF.S(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignUser, io.realm.InterfaceC3552n2
    /* JADX INFO: renamed from: y1 */
    public String getCountryCode() {
        this.f35903h.e().i();
        return this.f35903h.f().O(this.f35902g.f35909j);
    }
}

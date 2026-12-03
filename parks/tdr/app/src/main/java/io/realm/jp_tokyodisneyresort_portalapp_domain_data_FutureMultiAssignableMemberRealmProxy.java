package io.realm;

import io.realm.internal.OsObject;
import io.realm.internal.OsObjectSchemaInfo;
import io.realm.internal.OsSchemaInfo;
import io.realm.internal.Table;
import io.realm.internal.objectstore.OsObjectBuilder;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignableMember;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignableMemberRealmProxy extends FutureMultiAssignableMember implements io.realm.internal.o, InterfaceC1571m2 {
    private static final OsObjectSchemaInfo j = kn();
    private a h;
    private J<FutureMultiAssignableMember> i;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;
        long i;
        long j;
        long k;

        a(OsSchemaInfo osSchemaInfo) {
            super(7);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("FutureMultiAssignableMember");
            this.e = a("userUuid", "userUuid", osObjectSchemaInfoB);
            this.f = a("lastName", "lastName", osObjectSchemaInfoB);
            this.g = a("firstName", "firstName", osObjectSchemaInfoB);
            this.h = a("pronunciationName", "pronunciationName", osObjectSchemaInfoB);
            this.i = a("avatarImage", "avatarImage", osObjectSchemaInfoB);
            this.j = a("countryCode", "countryCode", osObjectSchemaInfoB);
            this.k = a("joinedAt", "joinedAt", osObjectSchemaInfoB);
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
            aVar2.k = aVar.k;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignableMemberRealmProxy() {
        this.i.k();
    }

    public static FutureMultiAssignableMember gn(M m, a aVar, FutureMultiAssignableMember futureMultiAssignableMember, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(futureMultiAssignableMember);
        if (oVar != null) {
            return (FutureMultiAssignableMember) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(FutureMultiAssignableMember.class), set);
        osObjectBuilder.n1(aVar.e, futureMultiAssignableMember.getUserUuid());
        osObjectBuilder.n1(aVar.f, futureMultiAssignableMember.getLastName());
        osObjectBuilder.n1(aVar.g, futureMultiAssignableMember.getFirstName());
        osObjectBuilder.n1(aVar.h, futureMultiAssignableMember.getPronunciationName());
        osObjectBuilder.n1(aVar.i, futureMultiAssignableMember.getAvatarImage());
        osObjectBuilder.n1(aVar.j, futureMultiAssignableMember.getCountryCode());
        osObjectBuilder.d1(aVar.k, futureMultiAssignableMember.getJoinedAt());
        jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignableMemberRealmProxy jp_tokyodisneyresort_portalapp_domain_data_futuremultiassignablememberrealmproxyQn = qn(m, osObjectBuilder.o1());
        map.put(futureMultiAssignableMember, jp_tokyodisneyresort_portalapp_domain_data_futuremultiassignablememberrealmproxyQn);
        return jp_tokyodisneyresort_portalapp_domain_data_futuremultiassignablememberrealmproxyQn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static FutureMultiAssignableMember hn(M m, a aVar, FutureMultiAssignableMember futureMultiAssignableMember, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((futureMultiAssignableMember instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(futureMultiAssignableMember)) {
            io.realm.internal.o oVar = (io.realm.internal.o) futureMultiAssignableMember;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return futureMultiAssignableMember;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(futureMultiAssignableMember);
        return z2 != null ? (FutureMultiAssignableMember) z2 : gn(m, aVar, futureMultiAssignableMember, z, map, set);
    }

    public static a in(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static FutureMultiAssignableMember jn(FutureMultiAssignableMember futureMultiAssignableMember, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        FutureMultiAssignableMember futureMultiAssignableMember2;
        if (i > i2 || futureMultiAssignableMember == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(futureMultiAssignableMember);
        if (aVar == null) {
            futureMultiAssignableMember2 = new FutureMultiAssignableMember();
            map.put(futureMultiAssignableMember, new io.realm.internal.o.a<>(i, futureMultiAssignableMember2));
        } else {
            if (i >= aVar.a) {
                return (FutureMultiAssignableMember) aVar.b;
            }
            FutureMultiAssignableMember futureMultiAssignableMember3 = (FutureMultiAssignableMember) aVar.b;
            aVar.a = i;
            futureMultiAssignableMember2 = futureMultiAssignableMember3;
        }
        futureMultiAssignableMember2.B1(futureMultiAssignableMember.getUserUuid());
        futureMultiAssignableMember2.j0(futureMultiAssignableMember.getLastName());
        futureMultiAssignableMember2.Y(futureMultiAssignableMember.getFirstName());
        futureMultiAssignableMember2.u1(futureMultiAssignableMember.getPronunciationName());
        futureMultiAssignableMember2.t1(futureMultiAssignableMember.getAvatarImage());
        futureMultiAssignableMember2.D1(futureMultiAssignableMember.getCountryCode());
        futureMultiAssignableMember2.w5(futureMultiAssignableMember.getJoinedAt());
        return futureMultiAssignableMember2;
    }

    private static OsObjectSchemaInfo kn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "FutureMultiAssignableMember", false, 7, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "userUuid", realmFieldType, false, false, true);
        bVar.b("", "lastName", realmFieldType, false, false, false);
        bVar.b("", "firstName", realmFieldType, false, false, false);
        bVar.b("", "pronunciationName", realmFieldType, false, false, false);
        bVar.b("", "avatarImage", realmFieldType, false, false, false);
        bVar.b("", "countryCode", realmFieldType, false, false, false);
        bVar.b("", "joinedAt", RealmFieldType.DATE, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo ln() {
        return j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long mn(M m, FutureMultiAssignableMember futureMultiAssignableMember, Map<Z, Long> map) {
        if ((futureMultiAssignableMember instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(futureMultiAssignableMember)) {
            io.realm.internal.o oVar = (io.realm.internal.o) futureMultiAssignableMember;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(FutureMultiAssignableMember.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FutureMultiAssignableMember.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(futureMultiAssignableMember, Long.valueOf(jCreateRow));
        String userUuid = futureMultiAssignableMember.getUserUuid();
        if (userUuid != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, userUuid, false);
        }
        String lastName = futureMultiAssignableMember.getLastName();
        if (lastName != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, lastName, false);
        }
        String firstName = futureMultiAssignableMember.getFirstName();
        if (firstName != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, firstName, false);
        }
        String pronunciationName = futureMultiAssignableMember.getPronunciationName();
        if (pronunciationName != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, pronunciationName, false);
        }
        String avatarImage = futureMultiAssignableMember.getAvatarImage();
        if (avatarImage != null) {
            Table.nativeSetString(nativePtr, aVar.i, jCreateRow, avatarImage, false);
        }
        String countryCode = futureMultiAssignableMember.getCountryCode();
        if (countryCode != null) {
            Table.nativeSetString(nativePtr, aVar.j, jCreateRow, countryCode, false);
        }
        Date joinedAt = futureMultiAssignableMember.getJoinedAt();
        if (joinedAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.k, jCreateRow, joinedAt.getTime(), false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void nn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(FutureMultiAssignableMember.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FutureMultiAssignableMember.class);
        while (it.hasNext()) {
            FutureMultiAssignableMember futureMultiAssignableMember = (FutureMultiAssignableMember) it.next();
            if (!map.containsKey(futureMultiAssignableMember)) {
                if ((futureMultiAssignableMember instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(futureMultiAssignableMember)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) futureMultiAssignableMember;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(futureMultiAssignableMember, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(futureMultiAssignableMember, Long.valueOf(jCreateRow));
                String userUuid = futureMultiAssignableMember.getUserUuid();
                if (userUuid != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, userUuid, false);
                }
                String lastName = futureMultiAssignableMember.getLastName();
                if (lastName != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, lastName, false);
                }
                String firstName = futureMultiAssignableMember.getFirstName();
                if (firstName != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, firstName, false);
                }
                String pronunciationName = futureMultiAssignableMember.getPronunciationName();
                if (pronunciationName != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, pronunciationName, false);
                }
                String avatarImage = futureMultiAssignableMember.getAvatarImage();
                if (avatarImage != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jCreateRow, avatarImage, false);
                }
                String countryCode = futureMultiAssignableMember.getCountryCode();
                if (countryCode != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jCreateRow, countryCode, false);
                }
                Date joinedAt = futureMultiAssignableMember.getJoinedAt();
                if (joinedAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.k, jCreateRow, joinedAt.getTime(), false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long on(M m, FutureMultiAssignableMember futureMultiAssignableMember, Map<Z, Long> map) {
        if ((futureMultiAssignableMember instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(futureMultiAssignableMember)) {
            io.realm.internal.o oVar = (io.realm.internal.o) futureMultiAssignableMember;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(FutureMultiAssignableMember.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FutureMultiAssignableMember.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(futureMultiAssignableMember, Long.valueOf(jCreateRow));
        String userUuid = futureMultiAssignableMember.getUserUuid();
        if (userUuid != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, userUuid, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        String lastName = futureMultiAssignableMember.getLastName();
        if (lastName != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, lastName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        String firstName = futureMultiAssignableMember.getFirstName();
        if (firstName != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, firstName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        }
        String pronunciationName = futureMultiAssignableMember.getPronunciationName();
        if (pronunciationName != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, pronunciationName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
        }
        String avatarImage = futureMultiAssignableMember.getAvatarImage();
        if (avatarImage != null) {
            Table.nativeSetString(nativePtr, aVar.i, jCreateRow, avatarImage, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
        }
        String countryCode = futureMultiAssignableMember.getCountryCode();
        if (countryCode != null) {
            Table.nativeSetString(nativePtr, aVar.j, jCreateRow, countryCode, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.j, jCreateRow, false);
        }
        Date joinedAt = futureMultiAssignableMember.getJoinedAt();
        if (joinedAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.k, jCreateRow, joinedAt.getTime(), false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.k, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void pn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(FutureMultiAssignableMember.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FutureMultiAssignableMember.class);
        while (it.hasNext()) {
            FutureMultiAssignableMember futureMultiAssignableMember = (FutureMultiAssignableMember) it.next();
            if (!map.containsKey(futureMultiAssignableMember)) {
                if ((futureMultiAssignableMember instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(futureMultiAssignableMember)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) futureMultiAssignableMember;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(futureMultiAssignableMember, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(futureMultiAssignableMember, Long.valueOf(jCreateRow));
                String userUuid = futureMultiAssignableMember.getUserUuid();
                if (userUuid != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, userUuid, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                String lastName = futureMultiAssignableMember.getLastName();
                if (lastName != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, lastName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                String firstName = futureMultiAssignableMember.getFirstName();
                if (firstName != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, firstName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
                String pronunciationName = futureMultiAssignableMember.getPronunciationName();
                if (pronunciationName != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, pronunciationName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
                }
                String avatarImage = futureMultiAssignableMember.getAvatarImage();
                if (avatarImage != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jCreateRow, avatarImage, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
                }
                String countryCode = futureMultiAssignableMember.getCountryCode();
                if (countryCode != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jCreateRow, countryCode, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.j, jCreateRow, false);
                }
                Date joinedAt = futureMultiAssignableMember.getJoinedAt();
                if (joinedAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.k, jCreateRow, joinedAt.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.k, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignableMemberRealmProxy qn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(FutureMultiAssignableMember.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignableMemberRealmProxy jp_tokyodisneyresort_portalapp_domain_data_futuremultiassignablememberrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignableMemberRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_futuremultiassignablememberrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignableMember, io.realm.InterfaceC1571m2
    public void B1(String str) {
        if (!this.i.g()) {
            this.i.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'userUuid' to null.");
            }
            this.i.f().a(this.h.e, str);
            return;
        }
        if (this.i.c()) {
            io.realm.internal.q qVarF = this.i.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'userUuid' to null.");
            }
            qVarF.b().O(this.h.e, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignableMember, io.realm.InterfaceC1571m2
    public void D1(String str) {
        if (!this.i.g()) {
            this.i.e().i();
            if (str == null) {
                this.i.f().n(this.h.j);
                return;
            } else {
                this.i.f().a(this.h.j, str);
                return;
            }
        }
        if (this.i.c()) {
            io.realm.internal.q qVarF = this.i.f();
            if (str == null) {
                qVarF.b().N(this.h.j, qVarF.T(), true);
            } else {
                qVarF.b().O(this.h.j, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignableMember, io.realm.InterfaceC1571m2
    /* JADX INFO: renamed from: E1 */
    public String getPronunciationName() {
        this.i.e().i();
        return this.i.f().O(this.h.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignableMember, io.realm.InterfaceC1571m2
    /* JADX INFO: renamed from: K1 */
    public String getUserUuid() {
        this.i.e().i();
        return this.i.f().O(this.h.e);
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.i != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.h = (a) dVar.c();
        J<FutureMultiAssignableMember> j2 = new J<>(this);
        this.i = j2;
        j2.m(dVar.e());
        this.i.n(dVar.f());
        this.i.j(dVar.b());
        this.i.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignableMember, io.realm.InterfaceC1571m2
    /* JADX INFO: renamed from: V */
    public String getFirstName() {
        this.i.e().i();
        return this.i.f().O(this.h.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignableMember, io.realm.InterfaceC1571m2
    public void Y(String str) {
        if (!this.i.g()) {
            this.i.e().i();
            if (str == null) {
                this.i.f().n(this.h.g);
                return;
            } else {
                this.i.f().a(this.h.g, str);
                return;
            }
        }
        if (this.i.c()) {
            io.realm.internal.q qVarF = this.i.f();
            if (str == null) {
                qVarF.b().N(this.h.g, qVarF.T(), true);
            } else {
                qVarF.b().O(this.h.g, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignableMember, io.realm.InterfaceC1571m2
    public void j0(String str) {
        if (!this.i.g()) {
            this.i.e().i();
            if (str == null) {
                this.i.f().n(this.h.f);
                return;
            } else {
                this.i.f().a(this.h.f, str);
                return;
            }
        }
        if (this.i.c()) {
            io.realm.internal.q qVarF = this.i.f();
            if (str == null) {
                qVarF.b().N(this.h.f, qVarF.T(), true);
            } else {
                qVarF.b().O(this.h.f, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignableMember, io.realm.InterfaceC1571m2
    /* JADX INFO: renamed from: p0 */
    public String getLastName() {
        this.i.e().i();
        return this.i.f().O(this.h.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignableMember, io.realm.InterfaceC1571m2
    /* JADX INFO: renamed from: r1 */
    public String getAvatarImage() {
        this.i.e().i();
        return this.i.f().O(this.h.i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignableMember, io.realm.InterfaceC1571m2
    public void t1(String str) {
        if (!this.i.g()) {
            this.i.e().i();
            if (str == null) {
                this.i.f().n(this.h.i);
                return;
            } else {
                this.i.f().a(this.h.i, str);
                return;
            }
        }
        if (this.i.c()) {
            io.realm.internal.q qVarF = this.i.f();
            if (str == null) {
                qVarF.b().N(this.h.i, qVarF.T(), true);
            } else {
                qVarF.b().O(this.h.i, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignableMember, io.realm.InterfaceC1571m2
    /* JADX INFO: renamed from: t4 */
    public Date getJoinedAt() {
        this.i.e().i();
        return this.i.f().H(this.h.k);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignableMember, io.realm.InterfaceC1571m2
    public void u1(String str) {
        if (!this.i.g()) {
            this.i.e().i();
            if (str == null) {
                this.i.f().n(this.h.h);
                return;
            } else {
                this.i.f().a(this.h.h, str);
                return;
            }
        }
        if (this.i.c()) {
            io.realm.internal.q qVarF = this.i.f();
            if (str == null) {
                qVarF.b().N(this.h.h, qVarF.T(), true);
            } else {
                qVarF.b().O(this.h.h, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignableMember, io.realm.InterfaceC1571m2
    public void w5(Date date) {
        if (!this.i.g()) {
            this.i.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'joinedAt' to null.");
            }
            this.i.f().t(this.h.k, date);
            return;
        }
        if (this.i.c()) {
            io.realm.internal.q qVarF = this.i.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'joinedAt' to null.");
            }
            qVarF.b().J(this.h.k, qVarF.T(), date, true);
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.i;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignableMember, io.realm.InterfaceC1571m2
    /* JADX INFO: renamed from: x1 */
    public String getCountryCode() {
        this.i.e().i();
        return this.i.f().O(this.h.j);
    }
}

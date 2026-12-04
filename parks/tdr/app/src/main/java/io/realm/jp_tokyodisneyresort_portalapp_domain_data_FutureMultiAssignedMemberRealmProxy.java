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
import jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignedMember;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignedMemberRealmProxy extends FutureMultiAssignedMember implements io.realm.internal.o, InterfaceC1577n2 {
    private static final OsObjectSchemaInfo i = jn();
    private a g;
    private J<FutureMultiAssignedMember> h;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;
        long i;
        long j;

        a(OsSchemaInfo osSchemaInfo) {
            super(6);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("FutureMultiAssignedMember");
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

    jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignedMemberRealmProxy() {
        this.h.k();
    }

    public static FutureMultiAssignedMember fn(M m, a aVar, FutureMultiAssignedMember futureMultiAssignedMember, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(futureMultiAssignedMember);
        if (oVar != null) {
            return (FutureMultiAssignedMember) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(FutureMultiAssignedMember.class), set);
        osObjectBuilder.n1(aVar.e, futureMultiAssignedMember.getUserUuid());
        osObjectBuilder.n1(aVar.f, futureMultiAssignedMember.getLastName());
        osObjectBuilder.n1(aVar.g, futureMultiAssignedMember.getFirstName());
        osObjectBuilder.n1(aVar.h, futureMultiAssignedMember.getPronunciationName());
        osObjectBuilder.n1(aVar.i, futureMultiAssignedMember.getAvatarImage());
        osObjectBuilder.n1(aVar.j, futureMultiAssignedMember.getCountryCode());
        jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignedMemberRealmProxy jp_tokyodisneyresort_portalapp_domain_data_futuremultiassignedmemberrealmproxyPn = pn(m, osObjectBuilder.o1());
        map.put(futureMultiAssignedMember, jp_tokyodisneyresort_portalapp_domain_data_futuremultiassignedmemberrealmproxyPn);
        return jp_tokyodisneyresort_portalapp_domain_data_futuremultiassignedmemberrealmproxyPn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static FutureMultiAssignedMember gn(M m, a aVar, FutureMultiAssignedMember futureMultiAssignedMember, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((futureMultiAssignedMember instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(futureMultiAssignedMember)) {
            io.realm.internal.o oVar = (io.realm.internal.o) futureMultiAssignedMember;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return futureMultiAssignedMember;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(futureMultiAssignedMember);
        return z2 != null ? (FutureMultiAssignedMember) z2 : fn(m, aVar, futureMultiAssignedMember, z, map, set);
    }

    public static a hn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static FutureMultiAssignedMember in(FutureMultiAssignedMember futureMultiAssignedMember, int i2, int i3, Map<Z, io.realm.internal.o.a<Z>> map) {
        FutureMultiAssignedMember futureMultiAssignedMember2;
        if (i2 > i3 || futureMultiAssignedMember == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(futureMultiAssignedMember);
        if (aVar == null) {
            futureMultiAssignedMember2 = new FutureMultiAssignedMember();
            map.put(futureMultiAssignedMember, new io.realm.internal.o.a<>(i2, futureMultiAssignedMember2));
        } else {
            if (i2 >= aVar.a) {
                return (FutureMultiAssignedMember) aVar.b;
            }
            FutureMultiAssignedMember futureMultiAssignedMember3 = (FutureMultiAssignedMember) aVar.b;
            aVar.a = i2;
            futureMultiAssignedMember2 = futureMultiAssignedMember3;
        }
        futureMultiAssignedMember2.B1(futureMultiAssignedMember.getUserUuid());
        futureMultiAssignedMember2.j0(futureMultiAssignedMember.getLastName());
        futureMultiAssignedMember2.Y(futureMultiAssignedMember.getFirstName());
        futureMultiAssignedMember2.u1(futureMultiAssignedMember.getPronunciationName());
        futureMultiAssignedMember2.t1(futureMultiAssignedMember.getAvatarImage());
        futureMultiAssignedMember2.D1(futureMultiAssignedMember.getCountryCode());
        return futureMultiAssignedMember2;
    }

    private static OsObjectSchemaInfo jn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "FutureMultiAssignedMember", false, 6, 0);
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
    public static long ln(M m, FutureMultiAssignedMember futureMultiAssignedMember, Map<Z, Long> map) {
        if ((futureMultiAssignedMember instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(futureMultiAssignedMember)) {
            io.realm.internal.o oVar = (io.realm.internal.o) futureMultiAssignedMember;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(FutureMultiAssignedMember.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FutureMultiAssignedMember.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(futureMultiAssignedMember, Long.valueOf(jCreateRow));
        String userUuid = futureMultiAssignedMember.getUserUuid();
        if (userUuid != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, userUuid, false);
        }
        String lastName = futureMultiAssignedMember.getLastName();
        if (lastName != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, lastName, false);
        }
        String firstName = futureMultiAssignedMember.getFirstName();
        if (firstName != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, firstName, false);
        }
        String pronunciationName = futureMultiAssignedMember.getPronunciationName();
        if (pronunciationName != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, pronunciationName, false);
        }
        String avatarImage = futureMultiAssignedMember.getAvatarImage();
        if (avatarImage != null) {
            Table.nativeSetString(nativePtr, aVar.i, jCreateRow, avatarImage, false);
        }
        String countryCode = futureMultiAssignedMember.getCountryCode();
        if (countryCode != null) {
            Table.nativeSetString(nativePtr, aVar.j, jCreateRow, countryCode, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void mn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(FutureMultiAssignedMember.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FutureMultiAssignedMember.class);
        while (it.hasNext()) {
            FutureMultiAssignedMember futureMultiAssignedMember = (FutureMultiAssignedMember) it.next();
            if (!map.containsKey(futureMultiAssignedMember)) {
                if ((futureMultiAssignedMember instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(futureMultiAssignedMember)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) futureMultiAssignedMember;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(futureMultiAssignedMember, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(futureMultiAssignedMember, Long.valueOf(jCreateRow));
                String userUuid = futureMultiAssignedMember.getUserUuid();
                if (userUuid != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, userUuid, false);
                }
                String lastName = futureMultiAssignedMember.getLastName();
                if (lastName != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, lastName, false);
                }
                String firstName = futureMultiAssignedMember.getFirstName();
                if (firstName != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, firstName, false);
                }
                String pronunciationName = futureMultiAssignedMember.getPronunciationName();
                if (pronunciationName != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, pronunciationName, false);
                }
                String avatarImage = futureMultiAssignedMember.getAvatarImage();
                if (avatarImage != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jCreateRow, avatarImage, false);
                }
                String countryCode = futureMultiAssignedMember.getCountryCode();
                if (countryCode != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jCreateRow, countryCode, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long nn(M m, FutureMultiAssignedMember futureMultiAssignedMember, Map<Z, Long> map) {
        if ((futureMultiAssignedMember instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(futureMultiAssignedMember)) {
            io.realm.internal.o oVar = (io.realm.internal.o) futureMultiAssignedMember;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(FutureMultiAssignedMember.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FutureMultiAssignedMember.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(futureMultiAssignedMember, Long.valueOf(jCreateRow));
        String userUuid = futureMultiAssignedMember.getUserUuid();
        if (userUuid != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, userUuid, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        String lastName = futureMultiAssignedMember.getLastName();
        if (lastName != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, lastName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        String firstName = futureMultiAssignedMember.getFirstName();
        if (firstName != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, firstName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        }
        String pronunciationName = futureMultiAssignedMember.getPronunciationName();
        if (pronunciationName != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, pronunciationName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
        }
        String avatarImage = futureMultiAssignedMember.getAvatarImage();
        if (avatarImage != null) {
            Table.nativeSetString(nativePtr, aVar.i, jCreateRow, avatarImage, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
        }
        String countryCode = futureMultiAssignedMember.getCountryCode();
        if (countryCode != null) {
            Table.nativeSetString(nativePtr, aVar.j, jCreateRow, countryCode, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.j, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void on(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(FutureMultiAssignedMember.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FutureMultiAssignedMember.class);
        while (it.hasNext()) {
            FutureMultiAssignedMember futureMultiAssignedMember = (FutureMultiAssignedMember) it.next();
            if (!map.containsKey(futureMultiAssignedMember)) {
                if ((futureMultiAssignedMember instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(futureMultiAssignedMember)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) futureMultiAssignedMember;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(futureMultiAssignedMember, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(futureMultiAssignedMember, Long.valueOf(jCreateRow));
                String userUuid = futureMultiAssignedMember.getUserUuid();
                if (userUuid != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, userUuid, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                String lastName = futureMultiAssignedMember.getLastName();
                if (lastName != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, lastName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                String firstName = futureMultiAssignedMember.getFirstName();
                if (firstName != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, firstName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
                String pronunciationName = futureMultiAssignedMember.getPronunciationName();
                if (pronunciationName != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, pronunciationName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
                }
                String avatarImage = futureMultiAssignedMember.getAvatarImage();
                if (avatarImage != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jCreateRow, avatarImage, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
                }
                String countryCode = futureMultiAssignedMember.getCountryCode();
                if (countryCode != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jCreateRow, countryCode, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.j, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignedMemberRealmProxy pn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(FutureMultiAssignedMember.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignedMemberRealmProxy jp_tokyodisneyresort_portalapp_domain_data_futuremultiassignedmemberrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignedMemberRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_futuremultiassignedmemberrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignedMember, io.realm.InterfaceC1577n2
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignedMember, io.realm.InterfaceC1577n2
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignedMember, io.realm.InterfaceC1577n2
    /* JADX INFO: renamed from: E1 */
    public String getPronunciationName() {
        this.h.e().i();
        return this.h.f().O(this.g.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignedMember, io.realm.InterfaceC1577n2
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
        J<FutureMultiAssignedMember> j = new J<>(this);
        this.h = j;
        j.m(dVar.e());
        this.h.n(dVar.f());
        this.h.j(dVar.b());
        this.h.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignedMember, io.realm.InterfaceC1577n2
    /* JADX INFO: renamed from: V */
    public String getFirstName() {
        this.h.e().i();
        return this.h.f().O(this.g.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignedMember, io.realm.InterfaceC1577n2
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignedMember, io.realm.InterfaceC1577n2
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignedMember, io.realm.InterfaceC1577n2
    /* JADX INFO: renamed from: p0 */
    public String getLastName() {
        this.h.e().i();
        return this.h.f().O(this.g.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignedMember, io.realm.InterfaceC1577n2
    /* JADX INFO: renamed from: r1 */
    public String getAvatarImage() {
        this.h.e().i();
        return this.h.f().O(this.g.i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignedMember, io.realm.InterfaceC1577n2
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignedMember, io.realm.InterfaceC1577n2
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

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignedMember, io.realm.InterfaceC1577n2
    /* JADX INFO: renamed from: x1 */
    public String getCountryCode() {
        this.h.e().i();
        return this.h.f().O(this.g.j);
    }
}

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
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinAssignedMember;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinAssignedMemberRealmProxy extends OnlineCheckinAssignedMember implements io.realm.internal.o, K2 {
    private static final OsObjectSchemaInfo k = ln();
    private a i;
    private J<OnlineCheckinAssignedMember> j;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;
        long i;
        long j;
        long k;
        long l;

        a(OsSchemaInfo osSchemaInfo) {
            super(8);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("OnlineCheckinAssignedMember");
            this.e = a("userUuid", "userUuid", osObjectSchemaInfoB);
            this.f = a("memberFixed", "memberFixed", osObjectSchemaInfoB);
            this.g = a("lastName", "lastName", osObjectSchemaInfoB);
            this.h = a("firstName", "firstName", osObjectSchemaInfoB);
            this.i = a("pronunciationName", "pronunciationName", osObjectSchemaInfoB);
            this.j = a("avatarImage", "avatarImage", osObjectSchemaInfoB);
            this.k = a("assignedAt", "assignedAt", osObjectSchemaInfoB);
            this.l = a("countryCode", "countryCode", osObjectSchemaInfoB);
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
            aVar2.l = aVar.l;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinAssignedMemberRealmProxy() {
        this.j.k();
    }

    public static OnlineCheckinAssignedMember hn(M m, a aVar, OnlineCheckinAssignedMember onlineCheckinAssignedMember, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(onlineCheckinAssignedMember);
        if (oVar != null) {
            return (OnlineCheckinAssignedMember) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(OnlineCheckinAssignedMember.class), set);
        osObjectBuilder.n1(aVar.e, onlineCheckinAssignedMember.getUserUuid());
        osObjectBuilder.b1(aVar.f, Boolean.valueOf(onlineCheckinAssignedMember.getMemberFixed()));
        osObjectBuilder.n1(aVar.g, onlineCheckinAssignedMember.getLastName());
        osObjectBuilder.n1(aVar.h, onlineCheckinAssignedMember.getFirstName());
        osObjectBuilder.n1(aVar.i, onlineCheckinAssignedMember.getPronunciationName());
        osObjectBuilder.n1(aVar.j, onlineCheckinAssignedMember.getAvatarImage());
        osObjectBuilder.d1(aVar.k, onlineCheckinAssignedMember.getAssignedAt());
        osObjectBuilder.n1(aVar.l, onlineCheckinAssignedMember.getCountryCode());
        jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinAssignedMemberRealmProxy jp_tokyodisneyresort_portalapp_domain_data_onlinecheckinassignedmemberrealmproxyRn = rn(m, osObjectBuilder.o1());
        map.put(onlineCheckinAssignedMember, jp_tokyodisneyresort_portalapp_domain_data_onlinecheckinassignedmemberrealmproxyRn);
        return jp_tokyodisneyresort_portalapp_domain_data_onlinecheckinassignedmemberrealmproxyRn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static OnlineCheckinAssignedMember in(M m, a aVar, OnlineCheckinAssignedMember onlineCheckinAssignedMember, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((onlineCheckinAssignedMember instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(onlineCheckinAssignedMember)) {
            io.realm.internal.o oVar = (io.realm.internal.o) onlineCheckinAssignedMember;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return onlineCheckinAssignedMember;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(onlineCheckinAssignedMember);
        return z2 != null ? (OnlineCheckinAssignedMember) z2 : hn(m, aVar, onlineCheckinAssignedMember, z, map, set);
    }

    public static a jn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static OnlineCheckinAssignedMember kn(OnlineCheckinAssignedMember onlineCheckinAssignedMember, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        OnlineCheckinAssignedMember onlineCheckinAssignedMember2;
        if (i > i2 || onlineCheckinAssignedMember == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(onlineCheckinAssignedMember);
        if (aVar == null) {
            onlineCheckinAssignedMember2 = new OnlineCheckinAssignedMember();
            map.put(onlineCheckinAssignedMember, new io.realm.internal.o.a<>(i, onlineCheckinAssignedMember2));
        } else {
            if (i >= aVar.a) {
                return (OnlineCheckinAssignedMember) aVar.b;
            }
            OnlineCheckinAssignedMember onlineCheckinAssignedMember3 = (OnlineCheckinAssignedMember) aVar.b;
            aVar.a = i;
            onlineCheckinAssignedMember2 = onlineCheckinAssignedMember3;
        }
        onlineCheckinAssignedMember2.B1(onlineCheckinAssignedMember.getUserUuid());
        onlineCheckinAssignedMember2.df(onlineCheckinAssignedMember.getMemberFixed());
        onlineCheckinAssignedMember2.j0(onlineCheckinAssignedMember.getLastName());
        onlineCheckinAssignedMember2.Y(onlineCheckinAssignedMember.getFirstName());
        onlineCheckinAssignedMember2.u1(onlineCheckinAssignedMember.getPronunciationName());
        onlineCheckinAssignedMember2.t1(onlineCheckinAssignedMember.getAvatarImage());
        onlineCheckinAssignedMember2.I7(onlineCheckinAssignedMember.getAssignedAt());
        onlineCheckinAssignedMember2.D1(onlineCheckinAssignedMember.getCountryCode());
        return onlineCheckinAssignedMember2;
    }

    private static OsObjectSchemaInfo ln() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "OnlineCheckinAssignedMember", false, 8, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "userUuid", realmFieldType, false, false, true);
        bVar.b("", "memberFixed", RealmFieldType.BOOLEAN, false, false, true);
        bVar.b("", "lastName", realmFieldType, false, false, false);
        bVar.b("", "firstName", realmFieldType, false, false, false);
        bVar.b("", "pronunciationName", realmFieldType, false, false, false);
        bVar.b("", "avatarImage", realmFieldType, false, false, false);
        bVar.b("", "assignedAt", RealmFieldType.DATE, false, false, true);
        bVar.b("", "countryCode", realmFieldType, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo mn() {
        return k;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long nn(M m, OnlineCheckinAssignedMember onlineCheckinAssignedMember, Map<Z, Long> map) {
        if ((onlineCheckinAssignedMember instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(onlineCheckinAssignedMember)) {
            io.realm.internal.o oVar = (io.realm.internal.o) onlineCheckinAssignedMember;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(OnlineCheckinAssignedMember.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(OnlineCheckinAssignedMember.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(onlineCheckinAssignedMember, Long.valueOf(jCreateRow));
        String userUuid = onlineCheckinAssignedMember.getUserUuid();
        if (userUuid != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, userUuid, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.f, jCreateRow, onlineCheckinAssignedMember.getMemberFixed(), false);
        String lastName = onlineCheckinAssignedMember.getLastName();
        if (lastName != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, lastName, false);
        }
        String firstName = onlineCheckinAssignedMember.getFirstName();
        if (firstName != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, firstName, false);
        }
        String pronunciationName = onlineCheckinAssignedMember.getPronunciationName();
        if (pronunciationName != null) {
            Table.nativeSetString(nativePtr, aVar.i, jCreateRow, pronunciationName, false);
        }
        String avatarImage = onlineCheckinAssignedMember.getAvatarImage();
        if (avatarImage != null) {
            Table.nativeSetString(nativePtr, aVar.j, jCreateRow, avatarImage, false);
        }
        Date assignedAt = onlineCheckinAssignedMember.getAssignedAt();
        if (assignedAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.k, jCreateRow, assignedAt.getTime(), false);
        }
        String countryCode = onlineCheckinAssignedMember.getCountryCode();
        if (countryCode != null) {
            Table.nativeSetString(nativePtr, aVar.l, jCreateRow, countryCode, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void on(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(OnlineCheckinAssignedMember.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(OnlineCheckinAssignedMember.class);
        while (it.hasNext()) {
            OnlineCheckinAssignedMember onlineCheckinAssignedMember = (OnlineCheckinAssignedMember) it.next();
            if (!map.containsKey(onlineCheckinAssignedMember)) {
                if ((onlineCheckinAssignedMember instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(onlineCheckinAssignedMember)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) onlineCheckinAssignedMember;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(onlineCheckinAssignedMember, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(onlineCheckinAssignedMember, Long.valueOf(jCreateRow));
                String userUuid = onlineCheckinAssignedMember.getUserUuid();
                if (userUuid != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, userUuid, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.f, jCreateRow, onlineCheckinAssignedMember.getMemberFixed(), false);
                String lastName = onlineCheckinAssignedMember.getLastName();
                if (lastName != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, lastName, false);
                }
                String firstName = onlineCheckinAssignedMember.getFirstName();
                if (firstName != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, firstName, false);
                }
                String pronunciationName = onlineCheckinAssignedMember.getPronunciationName();
                if (pronunciationName != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jCreateRow, pronunciationName, false);
                }
                String avatarImage = onlineCheckinAssignedMember.getAvatarImage();
                if (avatarImage != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jCreateRow, avatarImage, false);
                }
                Date assignedAt = onlineCheckinAssignedMember.getAssignedAt();
                if (assignedAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.k, jCreateRow, assignedAt.getTime(), false);
                }
                String countryCode = onlineCheckinAssignedMember.getCountryCode();
                if (countryCode != null) {
                    Table.nativeSetString(nativePtr, aVar.l, jCreateRow, countryCode, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long pn(M m, OnlineCheckinAssignedMember onlineCheckinAssignedMember, Map<Z, Long> map) {
        if ((onlineCheckinAssignedMember instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(onlineCheckinAssignedMember)) {
            io.realm.internal.o oVar = (io.realm.internal.o) onlineCheckinAssignedMember;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(OnlineCheckinAssignedMember.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(OnlineCheckinAssignedMember.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(onlineCheckinAssignedMember, Long.valueOf(jCreateRow));
        String userUuid = onlineCheckinAssignedMember.getUserUuid();
        if (userUuid != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, userUuid, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.f, jCreateRow, onlineCheckinAssignedMember.getMemberFixed(), false);
        String lastName = onlineCheckinAssignedMember.getLastName();
        if (lastName != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, lastName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        }
        String firstName = onlineCheckinAssignedMember.getFirstName();
        if (firstName != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, firstName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
        }
        String pronunciationName = onlineCheckinAssignedMember.getPronunciationName();
        if (pronunciationName != null) {
            Table.nativeSetString(nativePtr, aVar.i, jCreateRow, pronunciationName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
        }
        String avatarImage = onlineCheckinAssignedMember.getAvatarImage();
        if (avatarImage != null) {
            Table.nativeSetString(nativePtr, aVar.j, jCreateRow, avatarImage, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.j, jCreateRow, false);
        }
        Date assignedAt = onlineCheckinAssignedMember.getAssignedAt();
        if (assignedAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.k, jCreateRow, assignedAt.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.k, jCreateRow, false);
        }
        String countryCode = onlineCheckinAssignedMember.getCountryCode();
        if (countryCode != null) {
            Table.nativeSetString(nativePtr, aVar.l, jCreateRow, countryCode, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.l, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void qn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(OnlineCheckinAssignedMember.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(OnlineCheckinAssignedMember.class);
        while (it.hasNext()) {
            OnlineCheckinAssignedMember onlineCheckinAssignedMember = (OnlineCheckinAssignedMember) it.next();
            if (!map.containsKey(onlineCheckinAssignedMember)) {
                if ((onlineCheckinAssignedMember instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(onlineCheckinAssignedMember)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) onlineCheckinAssignedMember;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(onlineCheckinAssignedMember, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(onlineCheckinAssignedMember, Long.valueOf(jCreateRow));
                String userUuid = onlineCheckinAssignedMember.getUserUuid();
                if (userUuid != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, userUuid, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.f, jCreateRow, onlineCheckinAssignedMember.getMemberFixed(), false);
                String lastName = onlineCheckinAssignedMember.getLastName();
                if (lastName != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, lastName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
                String firstName = onlineCheckinAssignedMember.getFirstName();
                if (firstName != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, firstName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
                }
                String pronunciationName = onlineCheckinAssignedMember.getPronunciationName();
                if (pronunciationName != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jCreateRow, pronunciationName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
                }
                String avatarImage = onlineCheckinAssignedMember.getAvatarImage();
                if (avatarImage != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jCreateRow, avatarImage, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.j, jCreateRow, false);
                }
                Date assignedAt = onlineCheckinAssignedMember.getAssignedAt();
                if (assignedAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.k, jCreateRow, assignedAt.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.k, jCreateRow, false);
                }
                String countryCode = onlineCheckinAssignedMember.getCountryCode();
                if (countryCode != null) {
                    Table.nativeSetString(nativePtr, aVar.l, jCreateRow, countryCode, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.l, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinAssignedMemberRealmProxy rn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(OnlineCheckinAssignedMember.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinAssignedMemberRealmProxy jp_tokyodisneyresort_portalapp_domain_data_onlinecheckinassignedmemberrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinAssignedMemberRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_onlinecheckinassignedmemberrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinAssignedMember, io.realm.K2
    public void B1(String str) {
        if (!this.j.g()) {
            this.j.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'userUuid' to null.");
            }
            this.j.f().a(this.i.e, str);
            return;
        }
        if (this.j.c()) {
            io.realm.internal.q qVarF = this.j.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'userUuid' to null.");
            }
            qVarF.b().O(this.i.e, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinAssignedMember, io.realm.K2
    public void D1(String str) {
        if (!this.j.g()) {
            this.j.e().i();
            if (str == null) {
                this.j.f().n(this.i.l);
                return;
            } else {
                this.j.f().a(this.i.l, str);
                return;
            }
        }
        if (this.j.c()) {
            io.realm.internal.q qVarF = this.j.f();
            if (str == null) {
                qVarF.b().N(this.i.l, qVarF.T(), true);
            } else {
                qVarF.b().O(this.i.l, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinAssignedMember, io.realm.K2
    /* JADX INFO: renamed from: E1 */
    public String getPronunciationName() {
        this.j.e().i();
        return this.j.f().O(this.i.i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinAssignedMember, io.realm.K2
    public void I7(Date date) {
        if (!this.j.g()) {
            this.j.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'assignedAt' to null.");
            }
            this.j.f().t(this.i.k, date);
            return;
        }
        if (this.j.c()) {
            io.realm.internal.q qVarF = this.j.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'assignedAt' to null.");
            }
            qVarF.b().J(this.i.k, qVarF.T(), date, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinAssignedMember, io.realm.K2
    /* JADX INFO: renamed from: K1 */
    public String getUserUuid() {
        this.j.e().i();
        return this.j.f().O(this.i.e);
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.j != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.i = (a) dVar.c();
        J<OnlineCheckinAssignedMember> j = new J<>(this);
        this.j = j;
        j.m(dVar.e());
        this.j.n(dVar.f());
        this.j.j(dVar.b());
        this.j.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinAssignedMember, io.realm.K2
    /* JADX INFO: renamed from: V */
    public String getFirstName() {
        this.j.e().i();
        return this.j.f().O(this.i.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinAssignedMember, io.realm.K2
    public void Y(String str) {
        if (!this.j.g()) {
            this.j.e().i();
            if (str == null) {
                this.j.f().n(this.i.h);
                return;
            } else {
                this.j.f().a(this.i.h, str);
                return;
            }
        }
        if (this.j.c()) {
            io.realm.internal.q qVarF = this.j.f();
            if (str == null) {
                qVarF.b().N(this.i.h, qVarF.T(), true);
            } else {
                qVarF.b().O(this.i.h, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinAssignedMember, io.realm.K2
    public void df(boolean z) {
        if (!this.j.g()) {
            this.j.e().i();
            this.j.f().x(this.i.f, z);
        } else if (this.j.c()) {
            io.realm.internal.q qVarF = this.j.f();
            qVarF.b().I(this.i.f, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinAssignedMember, io.realm.K2
    /* JADX INFO: renamed from: dh */
    public Date getAssignedAt() {
        this.j.e().i();
        return this.j.f().H(this.i.k);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinAssignedMember, io.realm.K2
    public void j0(String str) {
        if (!this.j.g()) {
            this.j.e().i();
            if (str == null) {
                this.j.f().n(this.i.g);
                return;
            } else {
                this.j.f().a(this.i.g, str);
                return;
            }
        }
        if (this.j.c()) {
            io.realm.internal.q qVarF = this.j.f();
            if (str == null) {
                qVarF.b().N(this.i.g, qVarF.T(), true);
            } else {
                qVarF.b().O(this.i.g, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinAssignedMember, io.realm.K2
    /* JADX INFO: renamed from: oa */
    public boolean getMemberFixed() {
        this.j.e().i();
        return this.j.f().D(this.i.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinAssignedMember, io.realm.K2
    /* JADX INFO: renamed from: p0 */
    public String getLastName() {
        this.j.e().i();
        return this.j.f().O(this.i.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinAssignedMember, io.realm.K2
    /* JADX INFO: renamed from: r1 */
    public String getAvatarImage() {
        this.j.e().i();
        return this.j.f().O(this.i.j);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinAssignedMember, io.realm.K2
    public void t1(String str) {
        if (!this.j.g()) {
            this.j.e().i();
            if (str == null) {
                this.j.f().n(this.i.j);
                return;
            } else {
                this.j.f().a(this.i.j, str);
                return;
            }
        }
        if (this.j.c()) {
            io.realm.internal.q qVarF = this.j.f();
            if (str == null) {
                qVarF.b().N(this.i.j, qVarF.T(), true);
            } else {
                qVarF.b().O(this.i.j, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinAssignedMember, io.realm.K2
    public void u1(String str) {
        if (!this.j.g()) {
            this.j.e().i();
            if (str == null) {
                this.j.f().n(this.i.i);
                return;
            } else {
                this.j.f().a(this.i.i, str);
                return;
            }
        }
        if (this.j.c()) {
            io.realm.internal.q qVarF = this.j.f();
            if (str == null) {
                qVarF.b().N(this.i.i, qVarF.T(), true);
            } else {
                qVarF.b().O(this.i.i, qVarF.T(), str, true);
            }
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.j;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinAssignedMember, io.realm.K2
    /* JADX INFO: renamed from: x1 */
    public String getCountryCode() {
        this.j.e().i();
        return this.j.f().O(this.i.l);
    }
}

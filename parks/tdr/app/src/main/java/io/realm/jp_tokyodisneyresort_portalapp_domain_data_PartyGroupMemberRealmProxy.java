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
import jp.tokyodisneyresort.portalapp.domain.data.PartyGroupMember;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_PartyGroupMemberRealmProxy extends PartyGroupMember implements io.realm.internal.o, T2 {
    private static final OsObjectSchemaInfo l = mn();
    private a j;
    private J<PartyGroupMember> k;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;
        long i;
        long j;
        long k;
        long l;
        long m;

        a(OsSchemaInfo osSchemaInfo) {
            super(9);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("PartyGroupMember");
            this.e = a("userUuid", "userUuid", osObjectSchemaInfoB);
            this.f = a("lastName", "lastName", osObjectSchemaInfoB);
            this.g = a("firstName", "firstName", osObjectSchemaInfoB);
            this.h = a("pronunciationName", "pronunciationName", osObjectSchemaInfoB);
            this.i = a("avatarImage", "avatarImage", osObjectSchemaInfoB);
            this.j = a("countryCode", "countryCode", osObjectSchemaInfoB);
            this.k = a("joinedAt", "joinedAt", osObjectSchemaInfoB);
            this.l = a("operatesGroup", "operatesGroup", osObjectSchemaInfoB);
            this.m = a("assigned", "assigned", osObjectSchemaInfoB);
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
            aVar2.m = aVar.m;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_PartyGroupMemberRealmProxy() {
        this.k.k();
    }

    public static PartyGroupMember in(M m, a aVar, PartyGroupMember partyGroupMember, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(partyGroupMember);
        if (oVar != null) {
            return (PartyGroupMember) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(PartyGroupMember.class), set);
        osObjectBuilder.n1(aVar.e, partyGroupMember.getUserUuid());
        osObjectBuilder.n1(aVar.f, partyGroupMember.getLastName());
        osObjectBuilder.n1(aVar.g, partyGroupMember.getFirstName());
        osObjectBuilder.n1(aVar.h, partyGroupMember.getPronunciationName());
        osObjectBuilder.n1(aVar.i, partyGroupMember.getAvatarImage());
        osObjectBuilder.n1(aVar.j, partyGroupMember.getCountryCode());
        osObjectBuilder.d1(aVar.k, partyGroupMember.getJoinedAt());
        osObjectBuilder.b1(aVar.l, Boolean.valueOf(partyGroupMember.getOperatesGroup()));
        osObjectBuilder.b1(aVar.m, Boolean.valueOf(partyGroupMember.getAssigned()));
        jp_tokyodisneyresort_portalapp_domain_data_PartyGroupMemberRealmProxy jp_tokyodisneyresort_portalapp_domain_data_partygroupmemberrealmproxySn = sn(m, osObjectBuilder.o1());
        map.put(partyGroupMember, jp_tokyodisneyresort_portalapp_domain_data_partygroupmemberrealmproxySn);
        return jp_tokyodisneyresort_portalapp_domain_data_partygroupmemberrealmproxySn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PartyGroupMember jn(M m, a aVar, PartyGroupMember partyGroupMember, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((partyGroupMember instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(partyGroupMember)) {
            io.realm.internal.o oVar = (io.realm.internal.o) partyGroupMember;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return partyGroupMember;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(partyGroupMember);
        return z2 != null ? (PartyGroupMember) z2 : in(m, aVar, partyGroupMember, z, map, set);
    }

    public static a kn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PartyGroupMember ln(PartyGroupMember partyGroupMember, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        PartyGroupMember partyGroupMember2;
        if (i > i2 || partyGroupMember == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(partyGroupMember);
        if (aVar == null) {
            partyGroupMember2 = new PartyGroupMember();
            map.put(partyGroupMember, new io.realm.internal.o.a<>(i, partyGroupMember2));
        } else {
            if (i >= aVar.a) {
                return (PartyGroupMember) aVar.b;
            }
            PartyGroupMember partyGroupMember3 = (PartyGroupMember) aVar.b;
            aVar.a = i;
            partyGroupMember2 = partyGroupMember3;
        }
        partyGroupMember2.B1(partyGroupMember.getUserUuid());
        partyGroupMember2.j0(partyGroupMember.getLastName());
        partyGroupMember2.Y(partyGroupMember.getFirstName());
        partyGroupMember2.u1(partyGroupMember.getPronunciationName());
        partyGroupMember2.t1(partyGroupMember.getAvatarImage());
        partyGroupMember2.D1(partyGroupMember.getCountryCode());
        partyGroupMember2.w5(partyGroupMember.getJoinedAt());
        partyGroupMember2.Ph(partyGroupMember.getOperatesGroup());
        partyGroupMember2.xm(partyGroupMember.getAssigned());
        return partyGroupMember2;
    }

    private static OsObjectSchemaInfo mn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "PartyGroupMember", false, 9, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "userUuid", realmFieldType, false, false, true);
        bVar.b("", "lastName", realmFieldType, false, false, false);
        bVar.b("", "firstName", realmFieldType, false, false, false);
        bVar.b("", "pronunciationName", realmFieldType, false, false, false);
        bVar.b("", "avatarImage", realmFieldType, false, false, false);
        bVar.b("", "countryCode", realmFieldType, false, false, false);
        bVar.b("", "joinedAt", RealmFieldType.DATE, false, false, true);
        RealmFieldType realmFieldType2 = RealmFieldType.BOOLEAN;
        bVar.b("", "operatesGroup", realmFieldType2, false, false, true);
        bVar.b("", "assigned", realmFieldType2, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo nn() {
        return l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long on(M m, PartyGroupMember partyGroupMember, Map<Z, Long> map) {
        if ((partyGroupMember instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(partyGroupMember)) {
            io.realm.internal.o oVar = (io.realm.internal.o) partyGroupMember;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PartyGroupMember.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PartyGroupMember.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(partyGroupMember, Long.valueOf(jCreateRow));
        String userUuid = partyGroupMember.getUserUuid();
        if (userUuid != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, userUuid, false);
        }
        String lastName = partyGroupMember.getLastName();
        if (lastName != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, lastName, false);
        }
        String firstName = partyGroupMember.getFirstName();
        if (firstName != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, firstName, false);
        }
        String pronunciationName = partyGroupMember.getPronunciationName();
        if (pronunciationName != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, pronunciationName, false);
        }
        String avatarImage = partyGroupMember.getAvatarImage();
        if (avatarImage != null) {
            Table.nativeSetString(nativePtr, aVar.i, jCreateRow, avatarImage, false);
        }
        String countryCode = partyGroupMember.getCountryCode();
        if (countryCode != null) {
            Table.nativeSetString(nativePtr, aVar.j, jCreateRow, countryCode, false);
        }
        Date joinedAt = partyGroupMember.getJoinedAt();
        if (joinedAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.k, jCreateRow, joinedAt.getTime(), false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.l, jCreateRow, partyGroupMember.getOperatesGroup(), false);
        Table.nativeSetBoolean(nativePtr, aVar.m, jCreateRow, partyGroupMember.getAssigned(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void pn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PartyGroupMember.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PartyGroupMember.class);
        while (it.hasNext()) {
            PartyGroupMember partyGroupMember = (PartyGroupMember) it.next();
            if (!map.containsKey(partyGroupMember)) {
                if ((partyGroupMember instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(partyGroupMember)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) partyGroupMember;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(partyGroupMember, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(partyGroupMember, Long.valueOf(jCreateRow));
                String userUuid = partyGroupMember.getUserUuid();
                if (userUuid != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, userUuid, false);
                }
                String lastName = partyGroupMember.getLastName();
                if (lastName != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, lastName, false);
                }
                String firstName = partyGroupMember.getFirstName();
                if (firstName != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, firstName, false);
                }
                String pronunciationName = partyGroupMember.getPronunciationName();
                if (pronunciationName != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, pronunciationName, false);
                }
                String avatarImage = partyGroupMember.getAvatarImage();
                if (avatarImage != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jCreateRow, avatarImage, false);
                }
                String countryCode = partyGroupMember.getCountryCode();
                if (countryCode != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jCreateRow, countryCode, false);
                }
                Date joinedAt = partyGroupMember.getJoinedAt();
                if (joinedAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.k, jCreateRow, joinedAt.getTime(), false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.l, jCreateRow, partyGroupMember.getOperatesGroup(), false);
                Table.nativeSetBoolean(nativePtr, aVar.m, jCreateRow, partyGroupMember.getAssigned(), false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long qn(M m, PartyGroupMember partyGroupMember, Map<Z, Long> map) {
        if ((partyGroupMember instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(partyGroupMember)) {
            io.realm.internal.o oVar = (io.realm.internal.o) partyGroupMember;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PartyGroupMember.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PartyGroupMember.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(partyGroupMember, Long.valueOf(jCreateRow));
        String userUuid = partyGroupMember.getUserUuid();
        if (userUuid != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, userUuid, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        String lastName = partyGroupMember.getLastName();
        if (lastName != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, lastName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        String firstName = partyGroupMember.getFirstName();
        if (firstName != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, firstName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        }
        String pronunciationName = partyGroupMember.getPronunciationName();
        if (pronunciationName != null) {
            Table.nativeSetString(nativePtr, aVar.h, jCreateRow, pronunciationName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
        }
        String avatarImage = partyGroupMember.getAvatarImage();
        if (avatarImage != null) {
            Table.nativeSetString(nativePtr, aVar.i, jCreateRow, avatarImage, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
        }
        String countryCode = partyGroupMember.getCountryCode();
        if (countryCode != null) {
            Table.nativeSetString(nativePtr, aVar.j, jCreateRow, countryCode, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.j, jCreateRow, false);
        }
        Date joinedAt = partyGroupMember.getJoinedAt();
        if (joinedAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.k, jCreateRow, joinedAt.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.k, jCreateRow, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.l, jCreateRow, partyGroupMember.getOperatesGroup(), false);
        Table.nativeSetBoolean(nativePtr, aVar.m, jCreateRow, partyGroupMember.getAssigned(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void rn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PartyGroupMember.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PartyGroupMember.class);
        while (it.hasNext()) {
            PartyGroupMember partyGroupMember = (PartyGroupMember) it.next();
            if (!map.containsKey(partyGroupMember)) {
                if ((partyGroupMember instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(partyGroupMember)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) partyGroupMember;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(partyGroupMember, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(partyGroupMember, Long.valueOf(jCreateRow));
                String userUuid = partyGroupMember.getUserUuid();
                if (userUuid != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, userUuid, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                String lastName = partyGroupMember.getLastName();
                if (lastName != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, lastName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                String firstName = partyGroupMember.getFirstName();
                if (firstName != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, firstName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
                String pronunciationName = partyGroupMember.getPronunciationName();
                if (pronunciationName != null) {
                    Table.nativeSetString(nativePtr, aVar.h, jCreateRow, pronunciationName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.h, jCreateRow, false);
                }
                String avatarImage = partyGroupMember.getAvatarImage();
                if (avatarImage != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jCreateRow, avatarImage, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
                }
                String countryCode = partyGroupMember.getCountryCode();
                if (countryCode != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jCreateRow, countryCode, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.j, jCreateRow, false);
                }
                Date joinedAt = partyGroupMember.getJoinedAt();
                if (joinedAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.k, jCreateRow, joinedAt.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.k, jCreateRow, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.l, jCreateRow, partyGroupMember.getOperatesGroup(), false);
                Table.nativeSetBoolean(nativePtr, aVar.m, jCreateRow, partyGroupMember.getAssigned(), false);
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_PartyGroupMemberRealmProxy sn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(PartyGroupMember.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_PartyGroupMemberRealmProxy jp_tokyodisneyresort_portalapp_domain_data_partygroupmemberrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_PartyGroupMemberRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_partygroupmemberrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PartyGroupMember, io.realm.T2
    public void B1(String str) {
        if (!this.k.g()) {
            this.k.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'userUuid' to null.");
            }
            this.k.f().a(this.j.e, str);
            return;
        }
        if (this.k.c()) {
            io.realm.internal.q qVarF = this.k.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'userUuid' to null.");
            }
            qVarF.b().O(this.j.e, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PartyGroupMember, io.realm.T2
    /* JADX INFO: renamed from: Ch */
    public boolean getOperatesGroup() {
        this.k.e().i();
        return this.k.f().D(this.j.l);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PartyGroupMember, io.realm.T2
    public void D1(String str) {
        if (!this.k.g()) {
            this.k.e().i();
            if (str == null) {
                this.k.f().n(this.j.j);
                return;
            } else {
                this.k.f().a(this.j.j, str);
                return;
            }
        }
        if (this.k.c()) {
            io.realm.internal.q qVarF = this.k.f();
            if (str == null) {
                qVarF.b().N(this.j.j, qVarF.T(), true);
            } else {
                qVarF.b().O(this.j.j, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PartyGroupMember, io.realm.T2
    /* JADX INFO: renamed from: E1 */
    public String getPronunciationName() {
        this.k.e().i();
        return this.k.f().O(this.j.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PartyGroupMember, io.realm.T2
    /* JADX INFO: renamed from: K1 */
    public String getUserUuid() {
        this.k.e().i();
        return this.k.f().O(this.j.e);
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.k != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.j = (a) dVar.c();
        J<PartyGroupMember> j = new J<>(this);
        this.k = j;
        j.m(dVar.e());
        this.k.n(dVar.f());
        this.k.j(dVar.b());
        this.k.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PartyGroupMember, io.realm.T2
    public void Ph(boolean z) {
        if (!this.k.g()) {
            this.k.e().i();
            this.k.f().x(this.j.l, z);
        } else if (this.k.c()) {
            io.realm.internal.q qVarF = this.k.f();
            qVarF.b().I(this.j.l, qVarF.T(), z, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PartyGroupMember, io.realm.T2
    /* JADX INFO: renamed from: V */
    public String getFirstName() {
        this.k.e().i();
        return this.k.f().O(this.j.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PartyGroupMember, io.realm.T2
    public void Y(String str) {
        if (!this.k.g()) {
            this.k.e().i();
            if (str == null) {
                this.k.f().n(this.j.g);
                return;
            } else {
                this.k.f().a(this.j.g, str);
                return;
            }
        }
        if (this.k.c()) {
            io.realm.internal.q qVarF = this.k.f();
            if (str == null) {
                qVarF.b().N(this.j.g, qVarF.T(), true);
            } else {
                qVarF.b().O(this.j.g, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PartyGroupMember, io.realm.T2
    /* JADX INFO: renamed from: d5 */
    public boolean getAssigned() {
        this.k.e().i();
        return this.k.f().D(this.j.m);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PartyGroupMember, io.realm.T2
    public void j0(String str) {
        if (!this.k.g()) {
            this.k.e().i();
            if (str == null) {
                this.k.f().n(this.j.f);
                return;
            } else {
                this.k.f().a(this.j.f, str);
                return;
            }
        }
        if (this.k.c()) {
            io.realm.internal.q qVarF = this.k.f();
            if (str == null) {
                qVarF.b().N(this.j.f, qVarF.T(), true);
            } else {
                qVarF.b().O(this.j.f, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PartyGroupMember, io.realm.T2
    /* JADX INFO: renamed from: p0 */
    public String getLastName() {
        this.k.e().i();
        return this.k.f().O(this.j.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PartyGroupMember, io.realm.T2
    /* JADX INFO: renamed from: r1 */
    public String getAvatarImage() {
        this.k.e().i();
        return this.k.f().O(this.j.i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PartyGroupMember, io.realm.T2
    public void t1(String str) {
        if (!this.k.g()) {
            this.k.e().i();
            if (str == null) {
                this.k.f().n(this.j.i);
                return;
            } else {
                this.k.f().a(this.j.i, str);
                return;
            }
        }
        if (this.k.c()) {
            io.realm.internal.q qVarF = this.k.f();
            if (str == null) {
                qVarF.b().N(this.j.i, qVarF.T(), true);
            } else {
                qVarF.b().O(this.j.i, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PartyGroupMember, io.realm.T2
    /* JADX INFO: renamed from: t4 */
    public Date getJoinedAt() {
        this.k.e().i();
        return this.k.f().H(this.j.k);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PartyGroupMember, io.realm.T2
    public void u1(String str) {
        if (!this.k.g()) {
            this.k.e().i();
            if (str == null) {
                this.k.f().n(this.j.h);
                return;
            } else {
                this.k.f().a(this.j.h, str);
                return;
            }
        }
        if (this.k.c()) {
            io.realm.internal.q qVarF = this.k.f();
            if (str == null) {
                qVarF.b().N(this.j.h, qVarF.T(), true);
            } else {
                qVarF.b().O(this.j.h, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PartyGroupMember, io.realm.T2
    public void w5(Date date) {
        if (!this.k.g()) {
            this.k.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'joinedAt' to null.");
            }
            this.k.f().t(this.j.k, date);
            return;
        }
        if (this.k.c()) {
            io.realm.internal.q qVarF = this.k.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'joinedAt' to null.");
            }
            qVarF.b().J(this.j.k, qVarF.T(), date, true);
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.k;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PartyGroupMember, io.realm.T2
    /* JADX INFO: renamed from: x1 */
    public String getCountryCode() {
        this.k.e().i();
        return this.k.f().O(this.j.j);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PartyGroupMember, io.realm.T2
    public void xm(boolean z) {
        if (!this.k.g()) {
            this.k.e().i();
            this.k.f().x(this.j.m, z);
        } else if (this.k.c()) {
            io.realm.internal.q qVarF = this.k.f();
            qVarF.b().I(this.j.m, qVarF.T(), z, true);
        }
    }
}

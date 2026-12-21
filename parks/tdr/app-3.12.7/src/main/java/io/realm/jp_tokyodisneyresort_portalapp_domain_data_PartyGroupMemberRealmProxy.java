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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_PartyGroupMemberRealmProxy extends PartyGroupMember implements io.realm.internal.o, X2 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final OsObjectSchemaInfo f36351l = Sn();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private a f36352j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private J<PartyGroupMember> f36353k;

    static final class a extends io.realm.internal.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f36354e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f36355f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        long f36356g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        long f36357h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        long f36358i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        long f36359j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        long f36360k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        long f36361l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        long f36362m;

        a(OsSchemaInfo osSchemaInfo) {
            super(9);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("PartyGroupMember");
            this.f36354e = a("userUuid", "userUuid", osObjectSchemaInfoB);
            this.f36355f = a("lastName", "lastName", osObjectSchemaInfoB);
            this.f36356g = a("firstName", "firstName", osObjectSchemaInfoB);
            this.f36357h = a("pronunciationName", "pronunciationName", osObjectSchemaInfoB);
            this.f36358i = a("avatarImage", "avatarImage", osObjectSchemaInfoB);
            this.f36359j = a("countryCode", "countryCode", osObjectSchemaInfoB);
            this.f36360k = a("joinedAt", "joinedAt", osObjectSchemaInfoB);
            this.f36361l = a("operatesGroup", "operatesGroup", osObjectSchemaInfoB);
            this.f36362m = a("assigned", "assigned", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.f36354e = aVar.f36354e;
            aVar2.f36355f = aVar.f36355f;
            aVar2.f36356g = aVar.f36356g;
            aVar2.f36357h = aVar.f36357h;
            aVar2.f36358i = aVar.f36358i;
            aVar2.f36359j = aVar.f36359j;
            aVar2.f36360k = aVar.f36360k;
            aVar2.f36361l = aVar.f36361l;
            aVar2.f36362m = aVar.f36362m;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_PartyGroupMemberRealmProxy() {
        this.f36353k.k();
    }

    public static PartyGroupMember On(M m10, a aVar, PartyGroupMember partyGroupMember, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        io.realm.internal.o oVar = map.get(partyGroupMember);
        if (oVar != null) {
            return (PartyGroupMember) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m10.n1(PartyGroupMember.class), set);
        osObjectBuilder.n1(aVar.f36354e, partyGroupMember.getUserUuid());
        osObjectBuilder.n1(aVar.f36355f, partyGroupMember.getLastName());
        osObjectBuilder.n1(aVar.f36356g, partyGroupMember.getFirstName());
        osObjectBuilder.n1(aVar.f36357h, partyGroupMember.getPronunciationName());
        osObjectBuilder.n1(aVar.f36358i, partyGroupMember.getAvatarImage());
        osObjectBuilder.n1(aVar.f36359j, partyGroupMember.getCountryCode());
        osObjectBuilder.d1(aVar.f36360k, partyGroupMember.getJoinedAt());
        osObjectBuilder.b1(aVar.f36361l, Boolean.valueOf(partyGroupMember.getOperatesGroup()));
        osObjectBuilder.b1(aVar.f36362m, Boolean.valueOf(partyGroupMember.getAssigned()));
        jp_tokyodisneyresort_portalapp_domain_data_PartyGroupMemberRealmProxy jp_tokyodisneyresort_portalapp_domain_data_partygroupmemberrealmproxyYn = Yn(m10, osObjectBuilder.o1());
        map.put(partyGroupMember, jp_tokyodisneyresort_portalapp_domain_data_partygroupmemberrealmproxyYn);
        return jp_tokyodisneyresort_portalapp_domain_data_partygroupmemberrealmproxyYn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PartyGroupMember Pn(M m10, a aVar, PartyGroupMember partyGroupMember, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        if ((partyGroupMember instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(partyGroupMember)) {
            io.realm.internal.o oVar = (io.realm.internal.o) partyGroupMember;
            if (oVar.Kd().e() != null) {
                AbstractC3452a abstractC3452aE = oVar.Kd().e();
                if (abstractC3452aE.f34658b != m10.f34658b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC3452aE.getPath().equals(m10.getPath())) {
                    return partyGroupMember;
                }
            }
        }
        AbstractC3452a.f34656k.get();
        Z z11 = (io.realm.internal.o) map.get(partyGroupMember);
        return z11 != null ? (PartyGroupMember) z11 : On(m10, aVar, partyGroupMember, z10, map, set);
    }

    public static a Qn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PartyGroupMember Rn(PartyGroupMember partyGroupMember, int i10, int i11, Map<Z, io.realm.internal.o.a<Z>> map) {
        PartyGroupMember partyGroupMember2;
        if (i10 > i11 || partyGroupMember == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(partyGroupMember);
        if (aVar == null) {
            partyGroupMember2 = new PartyGroupMember();
            map.put(partyGroupMember, new io.realm.internal.o.a<>(i10, partyGroupMember2));
        } else {
            if (i10 >= aVar.f34852a) {
                return (PartyGroupMember) aVar.f34853b;
            }
            PartyGroupMember partyGroupMember3 = (PartyGroupMember) aVar.f34853b;
            aVar.f34852a = i10;
            partyGroupMember2 = partyGroupMember3;
        }
        partyGroupMember2.C1(partyGroupMember.getUserUuid());
        partyGroupMember2.j0(partyGroupMember.getLastName());
        partyGroupMember2.Y(partyGroupMember.getFirstName());
        partyGroupMember2.u1(partyGroupMember.getPronunciationName());
        partyGroupMember2.t1(partyGroupMember.getAvatarImage());
        partyGroupMember2.E1(partyGroupMember.getCountryCode());
        partyGroupMember2.w5(partyGroupMember.getJoinedAt());
        partyGroupMember2.li(partyGroupMember.getOperatesGroup());
        partyGroupMember2.bn(partyGroupMember.getAssigned());
        return partyGroupMember2;
    }

    private static OsObjectSchemaInfo Sn() {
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

    public static OsObjectSchemaInfo Tn() {
        return f36351l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Un(M m10, PartyGroupMember partyGroupMember, Map<Z, Long> map) {
        if ((partyGroupMember instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(partyGroupMember)) {
            io.realm.internal.o oVar = (io.realm.internal.o) partyGroupMember;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(PartyGroupMember.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(PartyGroupMember.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(partyGroupMember, Long.valueOf(jCreateRow));
        String userUuid = partyGroupMember.getUserUuid();
        if (userUuid != null) {
            Table.nativeSetString(nativePtr, aVar.f36354e, jCreateRow, userUuid, false);
        }
        String lastName = partyGroupMember.getLastName();
        if (lastName != null) {
            Table.nativeSetString(nativePtr, aVar.f36355f, jCreateRow, lastName, false);
        }
        String firstName = partyGroupMember.getFirstName();
        if (firstName != null) {
            Table.nativeSetString(nativePtr, aVar.f36356g, jCreateRow, firstName, false);
        }
        String pronunciationName = partyGroupMember.getPronunciationName();
        if (pronunciationName != null) {
            Table.nativeSetString(nativePtr, aVar.f36357h, jCreateRow, pronunciationName, false);
        }
        String avatarImage = partyGroupMember.getAvatarImage();
        if (avatarImage != null) {
            Table.nativeSetString(nativePtr, aVar.f36358i, jCreateRow, avatarImage, false);
        }
        String countryCode = partyGroupMember.getCountryCode();
        if (countryCode != null) {
            Table.nativeSetString(nativePtr, aVar.f36359j, jCreateRow, countryCode, false);
        }
        Date joinedAt = partyGroupMember.getJoinedAt();
        if (joinedAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f36360k, jCreateRow, joinedAt.getTime(), false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.f36361l, jCreateRow, partyGroupMember.getOperatesGroup(), false);
        Table.nativeSetBoolean(nativePtr, aVar.f36362m, jCreateRow, partyGroupMember.getAssigned(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Vn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(PartyGroupMember.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(PartyGroupMember.class);
        while (it.hasNext()) {
            PartyGroupMember partyGroupMember = (PartyGroupMember) it.next();
            if (!map.containsKey(partyGroupMember)) {
                if ((partyGroupMember instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(partyGroupMember)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) partyGroupMember;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(partyGroupMember, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(partyGroupMember, Long.valueOf(jCreateRow));
                String userUuid = partyGroupMember.getUserUuid();
                if (userUuid != null) {
                    Table.nativeSetString(nativePtr, aVar.f36354e, jCreateRow, userUuid, false);
                }
                String lastName = partyGroupMember.getLastName();
                if (lastName != null) {
                    Table.nativeSetString(nativePtr, aVar.f36355f, jCreateRow, lastName, false);
                }
                String firstName = partyGroupMember.getFirstName();
                if (firstName != null) {
                    Table.nativeSetString(nativePtr, aVar.f36356g, jCreateRow, firstName, false);
                }
                String pronunciationName = partyGroupMember.getPronunciationName();
                if (pronunciationName != null) {
                    Table.nativeSetString(nativePtr, aVar.f36357h, jCreateRow, pronunciationName, false);
                }
                String avatarImage = partyGroupMember.getAvatarImage();
                if (avatarImage != null) {
                    Table.nativeSetString(nativePtr, aVar.f36358i, jCreateRow, avatarImage, false);
                }
                String countryCode = partyGroupMember.getCountryCode();
                if (countryCode != null) {
                    Table.nativeSetString(nativePtr, aVar.f36359j, jCreateRow, countryCode, false);
                }
                Date joinedAt = partyGroupMember.getJoinedAt();
                if (joinedAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f36360k, jCreateRow, joinedAt.getTime(), false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.f36361l, jCreateRow, partyGroupMember.getOperatesGroup(), false);
                Table.nativeSetBoolean(nativePtr, aVar.f36362m, jCreateRow, partyGroupMember.getAssigned(), false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Wn(M m10, PartyGroupMember partyGroupMember, Map<Z, Long> map) {
        if ((partyGroupMember instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(partyGroupMember)) {
            io.realm.internal.o oVar = (io.realm.internal.o) partyGroupMember;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(PartyGroupMember.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(PartyGroupMember.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(partyGroupMember, Long.valueOf(jCreateRow));
        String userUuid = partyGroupMember.getUserUuid();
        if (userUuid != null) {
            Table.nativeSetString(nativePtr, aVar.f36354e, jCreateRow, userUuid, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f36354e, jCreateRow, false);
        }
        String lastName = partyGroupMember.getLastName();
        if (lastName != null) {
            Table.nativeSetString(nativePtr, aVar.f36355f, jCreateRow, lastName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f36355f, jCreateRow, false);
        }
        String firstName = partyGroupMember.getFirstName();
        if (firstName != null) {
            Table.nativeSetString(nativePtr, aVar.f36356g, jCreateRow, firstName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f36356g, jCreateRow, false);
        }
        String pronunciationName = partyGroupMember.getPronunciationName();
        if (pronunciationName != null) {
            Table.nativeSetString(nativePtr, aVar.f36357h, jCreateRow, pronunciationName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f36357h, jCreateRow, false);
        }
        String avatarImage = partyGroupMember.getAvatarImage();
        if (avatarImage != null) {
            Table.nativeSetString(nativePtr, aVar.f36358i, jCreateRow, avatarImage, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f36358i, jCreateRow, false);
        }
        String countryCode = partyGroupMember.getCountryCode();
        if (countryCode != null) {
            Table.nativeSetString(nativePtr, aVar.f36359j, jCreateRow, countryCode, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f36359j, jCreateRow, false);
        }
        Date joinedAt = partyGroupMember.getJoinedAt();
        if (joinedAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f36360k, jCreateRow, joinedAt.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f36360k, jCreateRow, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.f36361l, jCreateRow, partyGroupMember.getOperatesGroup(), false);
        Table.nativeSetBoolean(nativePtr, aVar.f36362m, jCreateRow, partyGroupMember.getAssigned(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Xn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(PartyGroupMember.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(PartyGroupMember.class);
        while (it.hasNext()) {
            PartyGroupMember partyGroupMember = (PartyGroupMember) it.next();
            if (!map.containsKey(partyGroupMember)) {
                if ((partyGroupMember instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(partyGroupMember)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) partyGroupMember;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(partyGroupMember, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(partyGroupMember, Long.valueOf(jCreateRow));
                String userUuid = partyGroupMember.getUserUuid();
                if (userUuid != null) {
                    Table.nativeSetString(nativePtr, aVar.f36354e, jCreateRow, userUuid, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f36354e, jCreateRow, false);
                }
                String lastName = partyGroupMember.getLastName();
                if (lastName != null) {
                    Table.nativeSetString(nativePtr, aVar.f36355f, jCreateRow, lastName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f36355f, jCreateRow, false);
                }
                String firstName = partyGroupMember.getFirstName();
                if (firstName != null) {
                    Table.nativeSetString(nativePtr, aVar.f36356g, jCreateRow, firstName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f36356g, jCreateRow, false);
                }
                String pronunciationName = partyGroupMember.getPronunciationName();
                if (pronunciationName != null) {
                    Table.nativeSetString(nativePtr, aVar.f36357h, jCreateRow, pronunciationName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f36357h, jCreateRow, false);
                }
                String avatarImage = partyGroupMember.getAvatarImage();
                if (avatarImage != null) {
                    Table.nativeSetString(nativePtr, aVar.f36358i, jCreateRow, avatarImage, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f36358i, jCreateRow, false);
                }
                String countryCode = partyGroupMember.getCountryCode();
                if (countryCode != null) {
                    Table.nativeSetString(nativePtr, aVar.f36359j, jCreateRow, countryCode, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f36359j, jCreateRow, false);
                }
                Date joinedAt = partyGroupMember.getJoinedAt();
                if (joinedAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f36360k, jCreateRow, joinedAt.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f36360k, jCreateRow, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.f36361l, jCreateRow, partyGroupMember.getOperatesGroup(), false);
                Table.nativeSetBoolean(nativePtr, aVar.f36362m, jCreateRow, partyGroupMember.getAssigned(), false);
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_PartyGroupMemberRealmProxy Yn(AbstractC3452a abstractC3452a, io.realm.internal.q qVar) {
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        dVar.g(abstractC3452a, qVar, abstractC3452a.W().h(PartyGroupMember.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_PartyGroupMemberRealmProxy jp_tokyodisneyresort_portalapp_domain_data_partygroupmemberrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_PartyGroupMemberRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_partygroupmemberrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PartyGroupMember, io.realm.X2
    public void C1(String str) {
        if (!this.f36353k.g()) {
            this.f36353k.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'userUuid' to null.");
            }
            this.f36353k.f().a(this.f36352j.f36354e, str);
            return;
        }
        if (this.f36353k.c()) {
            io.realm.internal.q qVarF = this.f36353k.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'userUuid' to null.");
            }
            qVarF.b().O(this.f36352j.f36354e, qVarF.S(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PartyGroupMember, io.realm.X2
    public void E1(String str) {
        if (!this.f36353k.g()) {
            this.f36353k.e().i();
            if (str == null) {
                this.f36353k.f().n(this.f36352j.f36359j);
                return;
            } else {
                this.f36353k.f().a(this.f36352j.f36359j, str);
                return;
            }
        }
        if (this.f36353k.c()) {
            io.realm.internal.q qVarF = this.f36353k.f();
            if (str == null) {
                qVarF.b().N(this.f36352j.f36359j, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f36352j.f36359j, qVarF.S(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PartyGroupMember, io.realm.X2
    /* JADX INFO: renamed from: G1 */
    public String getPronunciationName() {
        this.f36353k.e().i();
        return this.f36353k.f().O(this.f36352j.f36357h);
    }

    @Override // io.realm.internal.o
    public J<?> Kd() {
        return this.f36353k;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PartyGroupMember, io.realm.X2
    /* JADX INFO: renamed from: M1 */
    public String getUserUuid() {
        this.f36353k.e().i();
        return this.f36353k.f().O(this.f36352j.f36354e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PartyGroupMember, io.realm.X2
    /* JADX INFO: renamed from: V */
    public String getFirstName() {
        this.f36353k.e().i();
        return this.f36353k.f().O(this.f36352j.f36356g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PartyGroupMember, io.realm.X2
    public void Y(String str) {
        if (!this.f36353k.g()) {
            this.f36353k.e().i();
            if (str == null) {
                this.f36353k.f().n(this.f36352j.f36356g);
                return;
            } else {
                this.f36353k.f().a(this.f36352j.f36356g, str);
                return;
            }
        }
        if (this.f36353k.c()) {
            io.realm.internal.q qVarF = this.f36353k.f();
            if (str == null) {
                qVarF.b().N(this.f36352j.f36356g, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f36352j.f36356g, qVarF.S(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PartyGroupMember, io.realm.X2
    /* JADX INFO: renamed from: Yh */
    public boolean getOperatesGroup() {
        this.f36353k.e().i();
        return this.f36353k.f().D(this.f36352j.f36361l);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PartyGroupMember, io.realm.X2
    public void bn(boolean z10) {
        if (!this.f36353k.g()) {
            this.f36353k.e().i();
            this.f36353k.f().x(this.f36352j.f36362m, z10);
        } else if (this.f36353k.c()) {
            io.realm.internal.q qVarF = this.f36353k.f();
            qVarF.b().I(this.f36352j.f36362m, qVarF.S(), z10, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PartyGroupMember, io.realm.X2
    /* JADX INFO: renamed from: d5 */
    public boolean getAssigned() {
        this.f36353k.e().i();
        return this.f36353k.f().D(this.f36352j.f36362m);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PartyGroupMember, io.realm.X2
    public void j0(String str) {
        if (!this.f36353k.g()) {
            this.f36353k.e().i();
            if (str == null) {
                this.f36353k.f().n(this.f36352j.f36355f);
                return;
            } else {
                this.f36353k.f().a(this.f36352j.f36355f, str);
                return;
            }
        }
        if (this.f36353k.c()) {
            io.realm.internal.q qVarF = this.f36353k.f();
            if (str == null) {
                qVarF.b().N(this.f36352j.f36355f, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f36352j.f36355f, qVarF.S(), str, true);
            }
        }
    }

    @Override // io.realm.internal.o
    public void jj() {
        if (this.f36353k != null) {
            return;
        }
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        this.f36352j = (a) dVar.c();
        J<PartyGroupMember> j10 = new J<>(this);
        this.f36353k = j10;
        j10.m(dVar.e());
        this.f36353k.n(dVar.f());
        this.f36353k.j(dVar.b());
        this.f36353k.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PartyGroupMember, io.realm.X2
    public void li(boolean z10) {
        if (!this.f36353k.g()) {
            this.f36353k.e().i();
            this.f36353k.f().x(this.f36352j.f36361l, z10);
        } else if (this.f36353k.c()) {
            io.realm.internal.q qVarF = this.f36353k.f();
            qVarF.b().I(this.f36352j.f36361l, qVarF.S(), z10, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PartyGroupMember, io.realm.X2
    /* JADX INFO: renamed from: p0 */
    public String getLastName() {
        this.f36353k.e().i();
        return this.f36353k.f().O(this.f36352j.f36355f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PartyGroupMember, io.realm.X2
    /* JADX INFO: renamed from: r1 */
    public String getAvatarImage() {
        this.f36353k.e().i();
        return this.f36353k.f().O(this.f36352j.f36358i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PartyGroupMember, io.realm.X2
    public void t1(String str) {
        if (!this.f36353k.g()) {
            this.f36353k.e().i();
            if (str == null) {
                this.f36353k.f().n(this.f36352j.f36358i);
                return;
            } else {
                this.f36353k.f().a(this.f36352j.f36358i, str);
                return;
            }
        }
        if (this.f36353k.c()) {
            io.realm.internal.q qVarF = this.f36353k.f();
            if (str == null) {
                qVarF.b().N(this.f36352j.f36358i, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f36352j.f36358i, qVarF.S(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PartyGroupMember, io.realm.X2
    /* JADX INFO: renamed from: t4 */
    public Date getJoinedAt() {
        this.f36353k.e().i();
        return this.f36353k.f().H(this.f36352j.f36360k);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PartyGroupMember, io.realm.X2
    public void u1(String str) {
        if (!this.f36353k.g()) {
            this.f36353k.e().i();
            if (str == null) {
                this.f36353k.f().n(this.f36352j.f36357h);
                return;
            } else {
                this.f36353k.f().a(this.f36352j.f36357h, str);
                return;
            }
        }
        if (this.f36353k.c()) {
            io.realm.internal.q qVarF = this.f36353k.f();
            if (str == null) {
                qVarF.b().N(this.f36352j.f36357h, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f36352j.f36357h, qVarF.S(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PartyGroupMember, io.realm.X2
    public void w5(Date date) {
        if (!this.f36353k.g()) {
            this.f36353k.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'joinedAt' to null.");
            }
            this.f36353k.f().t(this.f36352j.f36360k, date);
            return;
        }
        if (this.f36353k.c()) {
            io.realm.internal.q qVarF = this.f36353k.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'joinedAt' to null.");
            }
            qVarF.b().J(this.f36352j.f36360k, qVarF.S(), date, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PartyGroupMember, io.realm.X2
    /* JADX INFO: renamed from: y1 */
    public String getCountryCode() {
        this.f36353k.e().i();
        return this.f36353k.f().O(this.f36352j.f36359j);
    }
}

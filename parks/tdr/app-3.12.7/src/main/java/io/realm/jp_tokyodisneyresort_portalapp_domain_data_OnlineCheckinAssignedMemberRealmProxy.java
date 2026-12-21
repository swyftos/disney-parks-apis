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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinAssignedMemberRealmProxy extends OnlineCheckinAssignedMember implements io.realm.internal.o, O2 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final OsObjectSchemaInfo f36270k = Rn();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private a f36271i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private J<OnlineCheckinAssignedMember> f36272j;

    static final class a extends io.realm.internal.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f36273e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f36274f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        long f36275g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        long f36276h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        long f36277i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        long f36278j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        long f36279k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        long f36280l;

        a(OsSchemaInfo osSchemaInfo) {
            super(8);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("OnlineCheckinAssignedMember");
            this.f36273e = a("userUuid", "userUuid", osObjectSchemaInfoB);
            this.f36274f = a("memberFixed", "memberFixed", osObjectSchemaInfoB);
            this.f36275g = a("lastName", "lastName", osObjectSchemaInfoB);
            this.f36276h = a("firstName", "firstName", osObjectSchemaInfoB);
            this.f36277i = a("pronunciationName", "pronunciationName", osObjectSchemaInfoB);
            this.f36278j = a("avatarImage", "avatarImage", osObjectSchemaInfoB);
            this.f36279k = a("assignedAt", "assignedAt", osObjectSchemaInfoB);
            this.f36280l = a("countryCode", "countryCode", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.f36273e = aVar.f36273e;
            aVar2.f36274f = aVar.f36274f;
            aVar2.f36275g = aVar.f36275g;
            aVar2.f36276h = aVar.f36276h;
            aVar2.f36277i = aVar.f36277i;
            aVar2.f36278j = aVar.f36278j;
            aVar2.f36279k = aVar.f36279k;
            aVar2.f36280l = aVar.f36280l;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinAssignedMemberRealmProxy() {
        this.f36272j.k();
    }

    public static OnlineCheckinAssignedMember Nn(M m10, a aVar, OnlineCheckinAssignedMember onlineCheckinAssignedMember, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        io.realm.internal.o oVar = map.get(onlineCheckinAssignedMember);
        if (oVar != null) {
            return (OnlineCheckinAssignedMember) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m10.n1(OnlineCheckinAssignedMember.class), set);
        osObjectBuilder.n1(aVar.f36273e, onlineCheckinAssignedMember.getUserUuid());
        osObjectBuilder.b1(aVar.f36274f, Boolean.valueOf(onlineCheckinAssignedMember.getMemberFixed()));
        osObjectBuilder.n1(aVar.f36275g, onlineCheckinAssignedMember.getLastName());
        osObjectBuilder.n1(aVar.f36276h, onlineCheckinAssignedMember.getFirstName());
        osObjectBuilder.n1(aVar.f36277i, onlineCheckinAssignedMember.getPronunciationName());
        osObjectBuilder.n1(aVar.f36278j, onlineCheckinAssignedMember.getAvatarImage());
        osObjectBuilder.d1(aVar.f36279k, onlineCheckinAssignedMember.getAssignedAt());
        osObjectBuilder.n1(aVar.f36280l, onlineCheckinAssignedMember.getCountryCode());
        jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinAssignedMemberRealmProxy jp_tokyodisneyresort_portalapp_domain_data_onlinecheckinassignedmemberrealmproxyXn = Xn(m10, osObjectBuilder.o1());
        map.put(onlineCheckinAssignedMember, jp_tokyodisneyresort_portalapp_domain_data_onlinecheckinassignedmemberrealmproxyXn);
        return jp_tokyodisneyresort_portalapp_domain_data_onlinecheckinassignedmemberrealmproxyXn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static OnlineCheckinAssignedMember On(M m10, a aVar, OnlineCheckinAssignedMember onlineCheckinAssignedMember, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        if ((onlineCheckinAssignedMember instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(onlineCheckinAssignedMember)) {
            io.realm.internal.o oVar = (io.realm.internal.o) onlineCheckinAssignedMember;
            if (oVar.Kd().e() != null) {
                AbstractC3452a abstractC3452aE = oVar.Kd().e();
                if (abstractC3452aE.f34658b != m10.f34658b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC3452aE.getPath().equals(m10.getPath())) {
                    return onlineCheckinAssignedMember;
                }
            }
        }
        AbstractC3452a.f34656k.get();
        Z z11 = (io.realm.internal.o) map.get(onlineCheckinAssignedMember);
        return z11 != null ? (OnlineCheckinAssignedMember) z11 : Nn(m10, aVar, onlineCheckinAssignedMember, z10, map, set);
    }

    public static a Pn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static OnlineCheckinAssignedMember Qn(OnlineCheckinAssignedMember onlineCheckinAssignedMember, int i10, int i11, Map<Z, io.realm.internal.o.a<Z>> map) {
        OnlineCheckinAssignedMember onlineCheckinAssignedMember2;
        if (i10 > i11 || onlineCheckinAssignedMember == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(onlineCheckinAssignedMember);
        if (aVar == null) {
            onlineCheckinAssignedMember2 = new OnlineCheckinAssignedMember();
            map.put(onlineCheckinAssignedMember, new io.realm.internal.o.a<>(i10, onlineCheckinAssignedMember2));
        } else {
            if (i10 >= aVar.f34852a) {
                return (OnlineCheckinAssignedMember) aVar.f34853b;
            }
            OnlineCheckinAssignedMember onlineCheckinAssignedMember3 = (OnlineCheckinAssignedMember) aVar.f34853b;
            aVar.f34852a = i10;
            onlineCheckinAssignedMember2 = onlineCheckinAssignedMember3;
        }
        onlineCheckinAssignedMember2.C1(onlineCheckinAssignedMember.getUserUuid());
        onlineCheckinAssignedMember2.tf(onlineCheckinAssignedMember.getMemberFixed());
        onlineCheckinAssignedMember2.j0(onlineCheckinAssignedMember.getLastName());
        onlineCheckinAssignedMember2.Y(onlineCheckinAssignedMember.getFirstName());
        onlineCheckinAssignedMember2.u1(onlineCheckinAssignedMember.getPronunciationName());
        onlineCheckinAssignedMember2.t1(onlineCheckinAssignedMember.getAvatarImage());
        onlineCheckinAssignedMember2.K7(onlineCheckinAssignedMember.getAssignedAt());
        onlineCheckinAssignedMember2.E1(onlineCheckinAssignedMember.getCountryCode());
        return onlineCheckinAssignedMember2;
    }

    private static OsObjectSchemaInfo Rn() {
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

    public static OsObjectSchemaInfo Sn() {
        return f36270k;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Tn(M m10, OnlineCheckinAssignedMember onlineCheckinAssignedMember, Map<Z, Long> map) {
        if ((onlineCheckinAssignedMember instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(onlineCheckinAssignedMember)) {
            io.realm.internal.o oVar = (io.realm.internal.o) onlineCheckinAssignedMember;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(OnlineCheckinAssignedMember.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(OnlineCheckinAssignedMember.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(onlineCheckinAssignedMember, Long.valueOf(jCreateRow));
        String userUuid = onlineCheckinAssignedMember.getUserUuid();
        if (userUuid != null) {
            Table.nativeSetString(nativePtr, aVar.f36273e, jCreateRow, userUuid, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.f36274f, jCreateRow, onlineCheckinAssignedMember.getMemberFixed(), false);
        String lastName = onlineCheckinAssignedMember.getLastName();
        if (lastName != null) {
            Table.nativeSetString(nativePtr, aVar.f36275g, jCreateRow, lastName, false);
        }
        String firstName = onlineCheckinAssignedMember.getFirstName();
        if (firstName != null) {
            Table.nativeSetString(nativePtr, aVar.f36276h, jCreateRow, firstName, false);
        }
        String pronunciationName = onlineCheckinAssignedMember.getPronunciationName();
        if (pronunciationName != null) {
            Table.nativeSetString(nativePtr, aVar.f36277i, jCreateRow, pronunciationName, false);
        }
        String avatarImage = onlineCheckinAssignedMember.getAvatarImage();
        if (avatarImage != null) {
            Table.nativeSetString(nativePtr, aVar.f36278j, jCreateRow, avatarImage, false);
        }
        Date assignedAt = onlineCheckinAssignedMember.getAssignedAt();
        if (assignedAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f36279k, jCreateRow, assignedAt.getTime(), false);
        }
        String countryCode = onlineCheckinAssignedMember.getCountryCode();
        if (countryCode != null) {
            Table.nativeSetString(nativePtr, aVar.f36280l, jCreateRow, countryCode, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Un(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(OnlineCheckinAssignedMember.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(OnlineCheckinAssignedMember.class);
        while (it.hasNext()) {
            OnlineCheckinAssignedMember onlineCheckinAssignedMember = (OnlineCheckinAssignedMember) it.next();
            if (!map.containsKey(onlineCheckinAssignedMember)) {
                if ((onlineCheckinAssignedMember instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(onlineCheckinAssignedMember)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) onlineCheckinAssignedMember;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(onlineCheckinAssignedMember, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(onlineCheckinAssignedMember, Long.valueOf(jCreateRow));
                String userUuid = onlineCheckinAssignedMember.getUserUuid();
                if (userUuid != null) {
                    Table.nativeSetString(nativePtr, aVar.f36273e, jCreateRow, userUuid, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.f36274f, jCreateRow, onlineCheckinAssignedMember.getMemberFixed(), false);
                String lastName = onlineCheckinAssignedMember.getLastName();
                if (lastName != null) {
                    Table.nativeSetString(nativePtr, aVar.f36275g, jCreateRow, lastName, false);
                }
                String firstName = onlineCheckinAssignedMember.getFirstName();
                if (firstName != null) {
                    Table.nativeSetString(nativePtr, aVar.f36276h, jCreateRow, firstName, false);
                }
                String pronunciationName = onlineCheckinAssignedMember.getPronunciationName();
                if (pronunciationName != null) {
                    Table.nativeSetString(nativePtr, aVar.f36277i, jCreateRow, pronunciationName, false);
                }
                String avatarImage = onlineCheckinAssignedMember.getAvatarImage();
                if (avatarImage != null) {
                    Table.nativeSetString(nativePtr, aVar.f36278j, jCreateRow, avatarImage, false);
                }
                Date assignedAt = onlineCheckinAssignedMember.getAssignedAt();
                if (assignedAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f36279k, jCreateRow, assignedAt.getTime(), false);
                }
                String countryCode = onlineCheckinAssignedMember.getCountryCode();
                if (countryCode != null) {
                    Table.nativeSetString(nativePtr, aVar.f36280l, jCreateRow, countryCode, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Vn(M m10, OnlineCheckinAssignedMember onlineCheckinAssignedMember, Map<Z, Long> map) {
        if ((onlineCheckinAssignedMember instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(onlineCheckinAssignedMember)) {
            io.realm.internal.o oVar = (io.realm.internal.o) onlineCheckinAssignedMember;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(OnlineCheckinAssignedMember.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(OnlineCheckinAssignedMember.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(onlineCheckinAssignedMember, Long.valueOf(jCreateRow));
        String userUuid = onlineCheckinAssignedMember.getUserUuid();
        if (userUuid != null) {
            Table.nativeSetString(nativePtr, aVar.f36273e, jCreateRow, userUuid, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f36273e, jCreateRow, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.f36274f, jCreateRow, onlineCheckinAssignedMember.getMemberFixed(), false);
        String lastName = onlineCheckinAssignedMember.getLastName();
        if (lastName != null) {
            Table.nativeSetString(nativePtr, aVar.f36275g, jCreateRow, lastName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f36275g, jCreateRow, false);
        }
        String firstName = onlineCheckinAssignedMember.getFirstName();
        if (firstName != null) {
            Table.nativeSetString(nativePtr, aVar.f36276h, jCreateRow, firstName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f36276h, jCreateRow, false);
        }
        String pronunciationName = onlineCheckinAssignedMember.getPronunciationName();
        if (pronunciationName != null) {
            Table.nativeSetString(nativePtr, aVar.f36277i, jCreateRow, pronunciationName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f36277i, jCreateRow, false);
        }
        String avatarImage = onlineCheckinAssignedMember.getAvatarImage();
        if (avatarImage != null) {
            Table.nativeSetString(nativePtr, aVar.f36278j, jCreateRow, avatarImage, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f36278j, jCreateRow, false);
        }
        Date assignedAt = onlineCheckinAssignedMember.getAssignedAt();
        if (assignedAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f36279k, jCreateRow, assignedAt.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f36279k, jCreateRow, false);
        }
        String countryCode = onlineCheckinAssignedMember.getCountryCode();
        if (countryCode != null) {
            Table.nativeSetString(nativePtr, aVar.f36280l, jCreateRow, countryCode, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.f36280l, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Wn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(OnlineCheckinAssignedMember.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(OnlineCheckinAssignedMember.class);
        while (it.hasNext()) {
            OnlineCheckinAssignedMember onlineCheckinAssignedMember = (OnlineCheckinAssignedMember) it.next();
            if (!map.containsKey(onlineCheckinAssignedMember)) {
                if ((onlineCheckinAssignedMember instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(onlineCheckinAssignedMember)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) onlineCheckinAssignedMember;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(onlineCheckinAssignedMember, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(onlineCheckinAssignedMember, Long.valueOf(jCreateRow));
                String userUuid = onlineCheckinAssignedMember.getUserUuid();
                if (userUuid != null) {
                    Table.nativeSetString(nativePtr, aVar.f36273e, jCreateRow, userUuid, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f36273e, jCreateRow, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.f36274f, jCreateRow, onlineCheckinAssignedMember.getMemberFixed(), false);
                String lastName = onlineCheckinAssignedMember.getLastName();
                if (lastName != null) {
                    Table.nativeSetString(nativePtr, aVar.f36275g, jCreateRow, lastName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f36275g, jCreateRow, false);
                }
                String firstName = onlineCheckinAssignedMember.getFirstName();
                if (firstName != null) {
                    Table.nativeSetString(nativePtr, aVar.f36276h, jCreateRow, firstName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f36276h, jCreateRow, false);
                }
                String pronunciationName = onlineCheckinAssignedMember.getPronunciationName();
                if (pronunciationName != null) {
                    Table.nativeSetString(nativePtr, aVar.f36277i, jCreateRow, pronunciationName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f36277i, jCreateRow, false);
                }
                String avatarImage = onlineCheckinAssignedMember.getAvatarImage();
                if (avatarImage != null) {
                    Table.nativeSetString(nativePtr, aVar.f36278j, jCreateRow, avatarImage, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f36278j, jCreateRow, false);
                }
                Date assignedAt = onlineCheckinAssignedMember.getAssignedAt();
                if (assignedAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f36279k, jCreateRow, assignedAt.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f36279k, jCreateRow, false);
                }
                String countryCode = onlineCheckinAssignedMember.getCountryCode();
                if (countryCode != null) {
                    Table.nativeSetString(nativePtr, aVar.f36280l, jCreateRow, countryCode, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f36280l, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinAssignedMemberRealmProxy Xn(AbstractC3452a abstractC3452a, io.realm.internal.q qVar) {
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        dVar.g(abstractC3452a, qVar, abstractC3452a.W().h(OnlineCheckinAssignedMember.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinAssignedMemberRealmProxy jp_tokyodisneyresort_portalapp_domain_data_onlinecheckinassignedmemberrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinAssignedMemberRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_onlinecheckinassignedmemberrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinAssignedMember, io.realm.O2
    public void C1(String str) {
        if (!this.f36272j.g()) {
            this.f36272j.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'userUuid' to null.");
            }
            this.f36272j.f().a(this.f36271i.f36273e, str);
            return;
        }
        if (this.f36272j.c()) {
            io.realm.internal.q qVarF = this.f36272j.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'userUuid' to null.");
            }
            qVarF.b().O(this.f36271i.f36273e, qVarF.S(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinAssignedMember, io.realm.O2
    public void E1(String str) {
        if (!this.f36272j.g()) {
            this.f36272j.e().i();
            if (str == null) {
                this.f36272j.f().n(this.f36271i.f36280l);
                return;
            } else {
                this.f36272j.f().a(this.f36271i.f36280l, str);
                return;
            }
        }
        if (this.f36272j.c()) {
            io.realm.internal.q qVarF = this.f36272j.f();
            if (str == null) {
                qVarF.b().N(this.f36271i.f36280l, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f36271i.f36280l, qVarF.S(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinAssignedMember, io.realm.O2
    /* JADX INFO: renamed from: G1 */
    public String getPronunciationName() {
        this.f36272j.e().i();
        return this.f36272j.f().O(this.f36271i.f36277i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinAssignedMember, io.realm.O2
    public void K7(Date date) {
        if (!this.f36272j.g()) {
            this.f36272j.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'assignedAt' to null.");
            }
            this.f36272j.f().t(this.f36271i.f36279k, date);
            return;
        }
        if (this.f36272j.c()) {
            io.realm.internal.q qVarF = this.f36272j.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'assignedAt' to null.");
            }
            qVarF.b().J(this.f36271i.f36279k, qVarF.S(), date, true);
        }
    }

    @Override // io.realm.internal.o
    public J<?> Kd() {
        return this.f36272j;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinAssignedMember, io.realm.O2
    /* JADX INFO: renamed from: M1 */
    public String getUserUuid() {
        this.f36272j.e().i();
        return this.f36272j.f().O(this.f36271i.f36273e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinAssignedMember, io.realm.O2
    /* JADX INFO: renamed from: V */
    public String getFirstName() {
        this.f36272j.e().i();
        return this.f36272j.f().O(this.f36271i.f36276h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinAssignedMember, io.realm.O2
    public void Y(String str) {
        if (!this.f36272j.g()) {
            this.f36272j.e().i();
            if (str == null) {
                this.f36272j.f().n(this.f36271i.f36276h);
                return;
            } else {
                this.f36272j.f().a(this.f36271i.f36276h, str);
                return;
            }
        }
        if (this.f36272j.c()) {
            io.realm.internal.q qVarF = this.f36272j.f();
            if (str == null) {
                qVarF.b().N(this.f36271i.f36276h, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f36271i.f36276h, qVarF.S(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinAssignedMember, io.realm.O2
    public void j0(String str) {
        if (!this.f36272j.g()) {
            this.f36272j.e().i();
            if (str == null) {
                this.f36272j.f().n(this.f36271i.f36275g);
                return;
            } else {
                this.f36272j.f().a(this.f36271i.f36275g, str);
                return;
            }
        }
        if (this.f36272j.c()) {
            io.realm.internal.q qVarF = this.f36272j.f();
            if (str == null) {
                qVarF.b().N(this.f36271i.f36275g, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f36271i.f36275g, qVarF.S(), str, true);
            }
        }
    }

    @Override // io.realm.internal.o
    public void jj() {
        if (this.f36272j != null) {
            return;
        }
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        this.f36271i = (a) dVar.c();
        J<OnlineCheckinAssignedMember> j10 = new J<>(this);
        this.f36272j = j10;
        j10.m(dVar.e());
        this.f36272j.n(dVar.f());
        this.f36272j.j(dVar.b());
        this.f36272j.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinAssignedMember, io.realm.O2
    /* JADX INFO: renamed from: p0 */
    public String getLastName() {
        this.f36272j.e().i();
        return this.f36272j.f().O(this.f36271i.f36275g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinAssignedMember, io.realm.O2
    /* JADX INFO: renamed from: r1 */
    public String getAvatarImage() {
        this.f36272j.e().i();
        return this.f36272j.f().O(this.f36271i.f36278j);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinAssignedMember, io.realm.O2
    public void t1(String str) {
        if (!this.f36272j.g()) {
            this.f36272j.e().i();
            if (str == null) {
                this.f36272j.f().n(this.f36271i.f36278j);
                return;
            } else {
                this.f36272j.f().a(this.f36271i.f36278j, str);
                return;
            }
        }
        if (this.f36272j.c()) {
            io.realm.internal.q qVarF = this.f36272j.f();
            if (str == null) {
                qVarF.b().N(this.f36271i.f36278j, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f36271i.f36278j, qVarF.S(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinAssignedMember, io.realm.O2
    public void tf(boolean z10) {
        if (!this.f36272j.g()) {
            this.f36272j.e().i();
            this.f36272j.f().x(this.f36271i.f36274f, z10);
        } else if (this.f36272j.c()) {
            io.realm.internal.q qVarF = this.f36272j.f();
            qVarF.b().I(this.f36271i.f36274f, qVarF.S(), z10, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinAssignedMember, io.realm.O2
    public void u1(String str) {
        if (!this.f36272j.g()) {
            this.f36272j.e().i();
            if (str == null) {
                this.f36272j.f().n(this.f36271i.f36277i);
                return;
            } else {
                this.f36272j.f().a(this.f36271i.f36277i, str);
                return;
            }
        }
        if (this.f36272j.c()) {
            io.realm.internal.q qVarF = this.f36272j.f();
            if (str == null) {
                qVarF.b().N(this.f36271i.f36277i, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f36271i.f36277i, qVarF.S(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinAssignedMember, io.realm.O2
    /* JADX INFO: renamed from: wa */
    public boolean getMemberFixed() {
        this.f36272j.e().i();
        return this.f36272j.f().D(this.f36271i.f36274f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinAssignedMember, io.realm.O2
    /* JADX INFO: renamed from: y1 */
    public String getCountryCode() {
        this.f36272j.e().i();
        return this.f36272j.f().O(this.f36271i.f36280l);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinAssignedMember, io.realm.O2
    /* JADX INFO: renamed from: yh */
    public Date getAssignedAt() {
        this.f36272j.e().i();
        return this.f36272j.f().H(this.f36271i.f36279k);
    }
}

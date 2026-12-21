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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignableMemberRealmProxy extends FutureMultiAssignableMember implements io.realm.internal.o, InterfaceC3564p2 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final OsObjectSchemaInfo f35916j = Qn();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private a f35917h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private J<FutureMultiAssignableMember> f35918i;

    static final class a extends io.realm.internal.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f35919e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f35920f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        long f35921g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        long f35922h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        long f35923i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        long f35924j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        long f35925k;

        a(OsSchemaInfo osSchemaInfo) {
            super(7);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("FutureMultiAssignableMember");
            this.f35919e = a("userUuid", "userUuid", osObjectSchemaInfoB);
            this.f35920f = a("lastName", "lastName", osObjectSchemaInfoB);
            this.f35921g = a("firstName", "firstName", osObjectSchemaInfoB);
            this.f35922h = a("pronunciationName", "pronunciationName", osObjectSchemaInfoB);
            this.f35923i = a("avatarImage", "avatarImage", osObjectSchemaInfoB);
            this.f35924j = a("countryCode", "countryCode", osObjectSchemaInfoB);
            this.f35925k = a("joinedAt", "joinedAt", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.f35919e = aVar.f35919e;
            aVar2.f35920f = aVar.f35920f;
            aVar2.f35921g = aVar.f35921g;
            aVar2.f35922h = aVar.f35922h;
            aVar2.f35923i = aVar.f35923i;
            aVar2.f35924j = aVar.f35924j;
            aVar2.f35925k = aVar.f35925k;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignableMemberRealmProxy() {
        this.f35918i.k();
    }

    public static FutureMultiAssignableMember Mn(M m10, a aVar, FutureMultiAssignableMember futureMultiAssignableMember, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        io.realm.internal.o oVar = map.get(futureMultiAssignableMember);
        if (oVar != null) {
            return (FutureMultiAssignableMember) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m10.n1(FutureMultiAssignableMember.class), set);
        osObjectBuilder.n1(aVar.f35919e, futureMultiAssignableMember.getUserUuid());
        osObjectBuilder.n1(aVar.f35920f, futureMultiAssignableMember.getLastName());
        osObjectBuilder.n1(aVar.f35921g, futureMultiAssignableMember.getFirstName());
        osObjectBuilder.n1(aVar.f35922h, futureMultiAssignableMember.getPronunciationName());
        osObjectBuilder.n1(aVar.f35923i, futureMultiAssignableMember.getAvatarImage());
        osObjectBuilder.n1(aVar.f35924j, futureMultiAssignableMember.getCountryCode());
        osObjectBuilder.d1(aVar.f35925k, futureMultiAssignableMember.getJoinedAt());
        jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignableMemberRealmProxy jp_tokyodisneyresort_portalapp_domain_data_futuremultiassignablememberrealmproxyWn = Wn(m10, osObjectBuilder.o1());
        map.put(futureMultiAssignableMember, jp_tokyodisneyresort_portalapp_domain_data_futuremultiassignablememberrealmproxyWn);
        return jp_tokyodisneyresort_portalapp_domain_data_futuremultiassignablememberrealmproxyWn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static FutureMultiAssignableMember Nn(M m10, a aVar, FutureMultiAssignableMember futureMultiAssignableMember, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        if ((futureMultiAssignableMember instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(futureMultiAssignableMember)) {
            io.realm.internal.o oVar = (io.realm.internal.o) futureMultiAssignableMember;
            if (oVar.Kd().e() != null) {
                AbstractC3452a abstractC3452aE = oVar.Kd().e();
                if (abstractC3452aE.f34658b != m10.f34658b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC3452aE.getPath().equals(m10.getPath())) {
                    return futureMultiAssignableMember;
                }
            }
        }
        AbstractC3452a.f34656k.get();
        Z z11 = (io.realm.internal.o) map.get(futureMultiAssignableMember);
        return z11 != null ? (FutureMultiAssignableMember) z11 : Mn(m10, aVar, futureMultiAssignableMember, z10, map, set);
    }

    public static a On(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static FutureMultiAssignableMember Pn(FutureMultiAssignableMember futureMultiAssignableMember, int i10, int i11, Map<Z, io.realm.internal.o.a<Z>> map) {
        FutureMultiAssignableMember futureMultiAssignableMember2;
        if (i10 > i11 || futureMultiAssignableMember == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(futureMultiAssignableMember);
        if (aVar == null) {
            futureMultiAssignableMember2 = new FutureMultiAssignableMember();
            map.put(futureMultiAssignableMember, new io.realm.internal.o.a<>(i10, futureMultiAssignableMember2));
        } else {
            if (i10 >= aVar.f34852a) {
                return (FutureMultiAssignableMember) aVar.f34853b;
            }
            FutureMultiAssignableMember futureMultiAssignableMember3 = (FutureMultiAssignableMember) aVar.f34853b;
            aVar.f34852a = i10;
            futureMultiAssignableMember2 = futureMultiAssignableMember3;
        }
        futureMultiAssignableMember2.C1(futureMultiAssignableMember.getUserUuid());
        futureMultiAssignableMember2.j0(futureMultiAssignableMember.getLastName());
        futureMultiAssignableMember2.Y(futureMultiAssignableMember.getFirstName());
        futureMultiAssignableMember2.u1(futureMultiAssignableMember.getPronunciationName());
        futureMultiAssignableMember2.t1(futureMultiAssignableMember.getAvatarImage());
        futureMultiAssignableMember2.E1(futureMultiAssignableMember.getCountryCode());
        futureMultiAssignableMember2.w5(futureMultiAssignableMember.getJoinedAt());
        return futureMultiAssignableMember2;
    }

    private static OsObjectSchemaInfo Qn() {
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

    public static OsObjectSchemaInfo Rn() {
        return f35916j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Sn(M m10, FutureMultiAssignableMember futureMultiAssignableMember, Map<Z, Long> map) {
        if ((futureMultiAssignableMember instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(futureMultiAssignableMember)) {
            io.realm.internal.o oVar = (io.realm.internal.o) futureMultiAssignableMember;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(FutureMultiAssignableMember.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(FutureMultiAssignableMember.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(futureMultiAssignableMember, Long.valueOf(jCreateRow));
        String userUuid = futureMultiAssignableMember.getUserUuid();
        if (userUuid != null) {
            Table.nativeSetString(nativePtr, aVar.f35919e, jCreateRow, userUuid, false);
        }
        String lastName = futureMultiAssignableMember.getLastName();
        if (lastName != null) {
            Table.nativeSetString(nativePtr, aVar.f35920f, jCreateRow, lastName, false);
        }
        String firstName = futureMultiAssignableMember.getFirstName();
        if (firstName != null) {
            Table.nativeSetString(nativePtr, aVar.f35921g, jCreateRow, firstName, false);
        }
        String pronunciationName = futureMultiAssignableMember.getPronunciationName();
        if (pronunciationName != null) {
            Table.nativeSetString(nativePtr, aVar.f35922h, jCreateRow, pronunciationName, false);
        }
        String avatarImage = futureMultiAssignableMember.getAvatarImage();
        if (avatarImage != null) {
            Table.nativeSetString(nativePtr, aVar.f35923i, jCreateRow, avatarImage, false);
        }
        String countryCode = futureMultiAssignableMember.getCountryCode();
        if (countryCode != null) {
            Table.nativeSetString(nativePtr, aVar.f35924j, jCreateRow, countryCode, false);
        }
        Date joinedAt = futureMultiAssignableMember.getJoinedAt();
        if (joinedAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f35925k, jCreateRow, joinedAt.getTime(), false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Tn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(FutureMultiAssignableMember.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(FutureMultiAssignableMember.class);
        while (it.hasNext()) {
            FutureMultiAssignableMember futureMultiAssignableMember = (FutureMultiAssignableMember) it.next();
            if (!map.containsKey(futureMultiAssignableMember)) {
                if ((futureMultiAssignableMember instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(futureMultiAssignableMember)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) futureMultiAssignableMember;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(futureMultiAssignableMember, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(futureMultiAssignableMember, Long.valueOf(jCreateRow));
                String userUuid = futureMultiAssignableMember.getUserUuid();
                if (userUuid != null) {
                    Table.nativeSetString(nativePtr, aVar.f35919e, jCreateRow, userUuid, false);
                }
                String lastName = futureMultiAssignableMember.getLastName();
                if (lastName != null) {
                    Table.nativeSetString(nativePtr, aVar.f35920f, jCreateRow, lastName, false);
                }
                String firstName = futureMultiAssignableMember.getFirstName();
                if (firstName != null) {
                    Table.nativeSetString(nativePtr, aVar.f35921g, jCreateRow, firstName, false);
                }
                String pronunciationName = futureMultiAssignableMember.getPronunciationName();
                if (pronunciationName != null) {
                    Table.nativeSetString(nativePtr, aVar.f35922h, jCreateRow, pronunciationName, false);
                }
                String avatarImage = futureMultiAssignableMember.getAvatarImage();
                if (avatarImage != null) {
                    Table.nativeSetString(nativePtr, aVar.f35923i, jCreateRow, avatarImage, false);
                }
                String countryCode = futureMultiAssignableMember.getCountryCode();
                if (countryCode != null) {
                    Table.nativeSetString(nativePtr, aVar.f35924j, jCreateRow, countryCode, false);
                }
                Date joinedAt = futureMultiAssignableMember.getJoinedAt();
                if (joinedAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f35925k, jCreateRow, joinedAt.getTime(), false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Un(M m10, FutureMultiAssignableMember futureMultiAssignableMember, Map<Z, Long> map) {
        if ((futureMultiAssignableMember instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(futureMultiAssignableMember)) {
            io.realm.internal.o oVar = (io.realm.internal.o) futureMultiAssignableMember;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(FutureMultiAssignableMember.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(FutureMultiAssignableMember.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(futureMultiAssignableMember, Long.valueOf(jCreateRow));
        String userUuid = futureMultiAssignableMember.getUserUuid();
        if (userUuid != null) {
            Table.nativeSetString(nativePtr, aVar.f35919e, jCreateRow, userUuid, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35919e, jCreateRow, false);
        }
        String lastName = futureMultiAssignableMember.getLastName();
        if (lastName != null) {
            Table.nativeSetString(nativePtr, aVar.f35920f, jCreateRow, lastName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35920f, jCreateRow, false);
        }
        String firstName = futureMultiAssignableMember.getFirstName();
        if (firstName != null) {
            Table.nativeSetString(nativePtr, aVar.f35921g, jCreateRow, firstName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35921g, jCreateRow, false);
        }
        String pronunciationName = futureMultiAssignableMember.getPronunciationName();
        if (pronunciationName != null) {
            Table.nativeSetString(nativePtr, aVar.f35922h, jCreateRow, pronunciationName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35922h, jCreateRow, false);
        }
        String avatarImage = futureMultiAssignableMember.getAvatarImage();
        if (avatarImage != null) {
            Table.nativeSetString(nativePtr, aVar.f35923i, jCreateRow, avatarImage, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35923i, jCreateRow, false);
        }
        String countryCode = futureMultiAssignableMember.getCountryCode();
        if (countryCode != null) {
            Table.nativeSetString(nativePtr, aVar.f35924j, jCreateRow, countryCode, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35924j, jCreateRow, false);
        }
        Date joinedAt = futureMultiAssignableMember.getJoinedAt();
        if (joinedAt != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f35925k, jCreateRow, joinedAt.getTime(), false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.f35925k, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Vn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(FutureMultiAssignableMember.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(FutureMultiAssignableMember.class);
        while (it.hasNext()) {
            FutureMultiAssignableMember futureMultiAssignableMember = (FutureMultiAssignableMember) it.next();
            if (!map.containsKey(futureMultiAssignableMember)) {
                if ((futureMultiAssignableMember instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(futureMultiAssignableMember)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) futureMultiAssignableMember;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(futureMultiAssignableMember, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(futureMultiAssignableMember, Long.valueOf(jCreateRow));
                String userUuid = futureMultiAssignableMember.getUserUuid();
                if (userUuid != null) {
                    Table.nativeSetString(nativePtr, aVar.f35919e, jCreateRow, userUuid, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35919e, jCreateRow, false);
                }
                String lastName = futureMultiAssignableMember.getLastName();
                if (lastName != null) {
                    Table.nativeSetString(nativePtr, aVar.f35920f, jCreateRow, lastName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35920f, jCreateRow, false);
                }
                String firstName = futureMultiAssignableMember.getFirstName();
                if (firstName != null) {
                    Table.nativeSetString(nativePtr, aVar.f35921g, jCreateRow, firstName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35921g, jCreateRow, false);
                }
                String pronunciationName = futureMultiAssignableMember.getPronunciationName();
                if (pronunciationName != null) {
                    Table.nativeSetString(nativePtr, aVar.f35922h, jCreateRow, pronunciationName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35922h, jCreateRow, false);
                }
                String avatarImage = futureMultiAssignableMember.getAvatarImage();
                if (avatarImage != null) {
                    Table.nativeSetString(nativePtr, aVar.f35923i, jCreateRow, avatarImage, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35923i, jCreateRow, false);
                }
                String countryCode = futureMultiAssignableMember.getCountryCode();
                if (countryCode != null) {
                    Table.nativeSetString(nativePtr, aVar.f35924j, jCreateRow, countryCode, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35924j, jCreateRow, false);
                }
                Date joinedAt = futureMultiAssignableMember.getJoinedAt();
                if (joinedAt != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f35925k, jCreateRow, joinedAt.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35925k, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignableMemberRealmProxy Wn(AbstractC3452a abstractC3452a, io.realm.internal.q qVar) {
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        dVar.g(abstractC3452a, qVar, abstractC3452a.W().h(FutureMultiAssignableMember.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignableMemberRealmProxy jp_tokyodisneyresort_portalapp_domain_data_futuremultiassignablememberrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignableMemberRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_futuremultiassignablememberrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignableMember, io.realm.InterfaceC3564p2
    public void C1(String str) {
        if (!this.f35918i.g()) {
            this.f35918i.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'userUuid' to null.");
            }
            this.f35918i.f().a(this.f35917h.f35919e, str);
            return;
        }
        if (this.f35918i.c()) {
            io.realm.internal.q qVarF = this.f35918i.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'userUuid' to null.");
            }
            qVarF.b().O(this.f35917h.f35919e, qVarF.S(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignableMember, io.realm.InterfaceC3564p2
    public void E1(String str) {
        if (!this.f35918i.g()) {
            this.f35918i.e().i();
            if (str == null) {
                this.f35918i.f().n(this.f35917h.f35924j);
                return;
            } else {
                this.f35918i.f().a(this.f35917h.f35924j, str);
                return;
            }
        }
        if (this.f35918i.c()) {
            io.realm.internal.q qVarF = this.f35918i.f();
            if (str == null) {
                qVarF.b().N(this.f35917h.f35924j, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f35917h.f35924j, qVarF.S(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignableMember, io.realm.InterfaceC3564p2
    /* JADX INFO: renamed from: G1 */
    public String getPronunciationName() {
        this.f35918i.e().i();
        return this.f35918i.f().O(this.f35917h.f35922h);
    }

    @Override // io.realm.internal.o
    public J<?> Kd() {
        return this.f35918i;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignableMember, io.realm.InterfaceC3564p2
    /* JADX INFO: renamed from: M1 */
    public String getUserUuid() {
        this.f35918i.e().i();
        return this.f35918i.f().O(this.f35917h.f35919e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignableMember, io.realm.InterfaceC3564p2
    /* JADX INFO: renamed from: V */
    public String getFirstName() {
        this.f35918i.e().i();
        return this.f35918i.f().O(this.f35917h.f35921g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignableMember, io.realm.InterfaceC3564p2
    public void Y(String str) {
        if (!this.f35918i.g()) {
            this.f35918i.e().i();
            if (str == null) {
                this.f35918i.f().n(this.f35917h.f35921g);
                return;
            } else {
                this.f35918i.f().a(this.f35917h.f35921g, str);
                return;
            }
        }
        if (this.f35918i.c()) {
            io.realm.internal.q qVarF = this.f35918i.f();
            if (str == null) {
                qVarF.b().N(this.f35917h.f35921g, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f35917h.f35921g, qVarF.S(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignableMember, io.realm.InterfaceC3564p2
    public void j0(String str) {
        if (!this.f35918i.g()) {
            this.f35918i.e().i();
            if (str == null) {
                this.f35918i.f().n(this.f35917h.f35920f);
                return;
            } else {
                this.f35918i.f().a(this.f35917h.f35920f, str);
                return;
            }
        }
        if (this.f35918i.c()) {
            io.realm.internal.q qVarF = this.f35918i.f();
            if (str == null) {
                qVarF.b().N(this.f35917h.f35920f, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f35917h.f35920f, qVarF.S(), str, true);
            }
        }
    }

    @Override // io.realm.internal.o
    public void jj() {
        if (this.f35918i != null) {
            return;
        }
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        this.f35917h = (a) dVar.c();
        J<FutureMultiAssignableMember> j10 = new J<>(this);
        this.f35918i = j10;
        j10.m(dVar.e());
        this.f35918i.n(dVar.f());
        this.f35918i.j(dVar.b());
        this.f35918i.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignableMember, io.realm.InterfaceC3564p2
    /* JADX INFO: renamed from: p0 */
    public String getLastName() {
        this.f35918i.e().i();
        return this.f35918i.f().O(this.f35917h.f35920f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignableMember, io.realm.InterfaceC3564p2
    /* JADX INFO: renamed from: r1 */
    public String getAvatarImage() {
        this.f35918i.e().i();
        return this.f35918i.f().O(this.f35917h.f35923i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignableMember, io.realm.InterfaceC3564p2
    public void t1(String str) {
        if (!this.f35918i.g()) {
            this.f35918i.e().i();
            if (str == null) {
                this.f35918i.f().n(this.f35917h.f35923i);
                return;
            } else {
                this.f35918i.f().a(this.f35917h.f35923i, str);
                return;
            }
        }
        if (this.f35918i.c()) {
            io.realm.internal.q qVarF = this.f35918i.f();
            if (str == null) {
                qVarF.b().N(this.f35917h.f35923i, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f35917h.f35923i, qVarF.S(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignableMember, io.realm.InterfaceC3564p2
    /* JADX INFO: renamed from: t4 */
    public Date getJoinedAt() {
        this.f35918i.e().i();
        return this.f35918i.f().H(this.f35917h.f35925k);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignableMember, io.realm.InterfaceC3564p2
    public void u1(String str) {
        if (!this.f35918i.g()) {
            this.f35918i.e().i();
            if (str == null) {
                this.f35918i.f().n(this.f35917h.f35922h);
                return;
            } else {
                this.f35918i.f().a(this.f35917h.f35922h, str);
                return;
            }
        }
        if (this.f35918i.c()) {
            io.realm.internal.q qVarF = this.f35918i.f();
            if (str == null) {
                qVarF.b().N(this.f35917h.f35922h, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f35917h.f35922h, qVarF.S(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignableMember, io.realm.InterfaceC3564p2
    public void w5(Date date) {
        if (!this.f35918i.g()) {
            this.f35918i.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'joinedAt' to null.");
            }
            this.f35918i.f().t(this.f35917h.f35925k, date);
            return;
        }
        if (this.f35918i.c()) {
            io.realm.internal.q qVarF = this.f35918i.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'joinedAt' to null.");
            }
            qVarF.b().J(this.f35917h.f35925k, qVarF.S(), date, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignableMember, io.realm.InterfaceC3564p2
    /* JADX INFO: renamed from: y1 */
    public String getCountryCode() {
        this.f35918i.e().i();
        return this.f35918i.f().O(this.f35917h.f35924j);
    }
}

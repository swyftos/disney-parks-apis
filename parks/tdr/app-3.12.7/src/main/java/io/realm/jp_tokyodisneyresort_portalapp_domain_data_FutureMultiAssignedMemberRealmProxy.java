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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignedMemberRealmProxy extends FutureMultiAssignedMember implements io.realm.internal.o, InterfaceC3570q2 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final OsObjectSchemaInfo f35926i = Pn();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private a f35927g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private J<FutureMultiAssignedMember> f35928h;

    static final class a extends io.realm.internal.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f35929e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f35930f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        long f35931g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        long f35932h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        long f35933i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        long f35934j;

        a(OsSchemaInfo osSchemaInfo) {
            super(6);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("FutureMultiAssignedMember");
            this.f35929e = a("userUuid", "userUuid", osObjectSchemaInfoB);
            this.f35930f = a("lastName", "lastName", osObjectSchemaInfoB);
            this.f35931g = a("firstName", "firstName", osObjectSchemaInfoB);
            this.f35932h = a("pronunciationName", "pronunciationName", osObjectSchemaInfoB);
            this.f35933i = a("avatarImage", "avatarImage", osObjectSchemaInfoB);
            this.f35934j = a("countryCode", "countryCode", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.f35929e = aVar.f35929e;
            aVar2.f35930f = aVar.f35930f;
            aVar2.f35931g = aVar.f35931g;
            aVar2.f35932h = aVar.f35932h;
            aVar2.f35933i = aVar.f35933i;
            aVar2.f35934j = aVar.f35934j;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignedMemberRealmProxy() {
        this.f35928h.k();
    }

    public static FutureMultiAssignedMember Ln(M m10, a aVar, FutureMultiAssignedMember futureMultiAssignedMember, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        io.realm.internal.o oVar = map.get(futureMultiAssignedMember);
        if (oVar != null) {
            return (FutureMultiAssignedMember) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m10.n1(FutureMultiAssignedMember.class), set);
        osObjectBuilder.n1(aVar.f35929e, futureMultiAssignedMember.getUserUuid());
        osObjectBuilder.n1(aVar.f35930f, futureMultiAssignedMember.getLastName());
        osObjectBuilder.n1(aVar.f35931g, futureMultiAssignedMember.getFirstName());
        osObjectBuilder.n1(aVar.f35932h, futureMultiAssignedMember.getPronunciationName());
        osObjectBuilder.n1(aVar.f35933i, futureMultiAssignedMember.getAvatarImage());
        osObjectBuilder.n1(aVar.f35934j, futureMultiAssignedMember.getCountryCode());
        jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignedMemberRealmProxy jp_tokyodisneyresort_portalapp_domain_data_futuremultiassignedmemberrealmproxyVn = Vn(m10, osObjectBuilder.o1());
        map.put(futureMultiAssignedMember, jp_tokyodisneyresort_portalapp_domain_data_futuremultiassignedmemberrealmproxyVn);
        return jp_tokyodisneyresort_portalapp_domain_data_futuremultiassignedmemberrealmproxyVn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static FutureMultiAssignedMember Mn(M m10, a aVar, FutureMultiAssignedMember futureMultiAssignedMember, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        if ((futureMultiAssignedMember instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(futureMultiAssignedMember)) {
            io.realm.internal.o oVar = (io.realm.internal.o) futureMultiAssignedMember;
            if (oVar.Kd().e() != null) {
                AbstractC3452a abstractC3452aE = oVar.Kd().e();
                if (abstractC3452aE.f34658b != m10.f34658b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC3452aE.getPath().equals(m10.getPath())) {
                    return futureMultiAssignedMember;
                }
            }
        }
        AbstractC3452a.f34656k.get();
        Z z11 = (io.realm.internal.o) map.get(futureMultiAssignedMember);
        return z11 != null ? (FutureMultiAssignedMember) z11 : Ln(m10, aVar, futureMultiAssignedMember, z10, map, set);
    }

    public static a Nn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static FutureMultiAssignedMember On(FutureMultiAssignedMember futureMultiAssignedMember, int i10, int i11, Map<Z, io.realm.internal.o.a<Z>> map) {
        FutureMultiAssignedMember futureMultiAssignedMember2;
        if (i10 > i11 || futureMultiAssignedMember == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(futureMultiAssignedMember);
        if (aVar == null) {
            futureMultiAssignedMember2 = new FutureMultiAssignedMember();
            map.put(futureMultiAssignedMember, new io.realm.internal.o.a<>(i10, futureMultiAssignedMember2));
        } else {
            if (i10 >= aVar.f34852a) {
                return (FutureMultiAssignedMember) aVar.f34853b;
            }
            FutureMultiAssignedMember futureMultiAssignedMember3 = (FutureMultiAssignedMember) aVar.f34853b;
            aVar.f34852a = i10;
            futureMultiAssignedMember2 = futureMultiAssignedMember3;
        }
        futureMultiAssignedMember2.C1(futureMultiAssignedMember.getUserUuid());
        futureMultiAssignedMember2.j0(futureMultiAssignedMember.getLastName());
        futureMultiAssignedMember2.Y(futureMultiAssignedMember.getFirstName());
        futureMultiAssignedMember2.u1(futureMultiAssignedMember.getPronunciationName());
        futureMultiAssignedMember2.t1(futureMultiAssignedMember.getAvatarImage());
        futureMultiAssignedMember2.E1(futureMultiAssignedMember.getCountryCode());
        return futureMultiAssignedMember2;
    }

    private static OsObjectSchemaInfo Pn() {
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

    public static OsObjectSchemaInfo Qn() {
        return f35926i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Rn(M m10, FutureMultiAssignedMember futureMultiAssignedMember, Map<Z, Long> map) {
        if ((futureMultiAssignedMember instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(futureMultiAssignedMember)) {
            io.realm.internal.o oVar = (io.realm.internal.o) futureMultiAssignedMember;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(FutureMultiAssignedMember.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(FutureMultiAssignedMember.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(futureMultiAssignedMember, Long.valueOf(jCreateRow));
        String userUuid = futureMultiAssignedMember.getUserUuid();
        if (userUuid != null) {
            Table.nativeSetString(nativePtr, aVar.f35929e, jCreateRow, userUuid, false);
        }
        String lastName = futureMultiAssignedMember.getLastName();
        if (lastName != null) {
            Table.nativeSetString(nativePtr, aVar.f35930f, jCreateRow, lastName, false);
        }
        String firstName = futureMultiAssignedMember.getFirstName();
        if (firstName != null) {
            Table.nativeSetString(nativePtr, aVar.f35931g, jCreateRow, firstName, false);
        }
        String pronunciationName = futureMultiAssignedMember.getPronunciationName();
        if (pronunciationName != null) {
            Table.nativeSetString(nativePtr, aVar.f35932h, jCreateRow, pronunciationName, false);
        }
        String avatarImage = futureMultiAssignedMember.getAvatarImage();
        if (avatarImage != null) {
            Table.nativeSetString(nativePtr, aVar.f35933i, jCreateRow, avatarImage, false);
        }
        String countryCode = futureMultiAssignedMember.getCountryCode();
        if (countryCode != null) {
            Table.nativeSetString(nativePtr, aVar.f35934j, jCreateRow, countryCode, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Sn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(FutureMultiAssignedMember.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(FutureMultiAssignedMember.class);
        while (it.hasNext()) {
            FutureMultiAssignedMember futureMultiAssignedMember = (FutureMultiAssignedMember) it.next();
            if (!map.containsKey(futureMultiAssignedMember)) {
                if ((futureMultiAssignedMember instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(futureMultiAssignedMember)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) futureMultiAssignedMember;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(futureMultiAssignedMember, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(futureMultiAssignedMember, Long.valueOf(jCreateRow));
                String userUuid = futureMultiAssignedMember.getUserUuid();
                if (userUuid != null) {
                    Table.nativeSetString(nativePtr, aVar.f35929e, jCreateRow, userUuid, false);
                }
                String lastName = futureMultiAssignedMember.getLastName();
                if (lastName != null) {
                    Table.nativeSetString(nativePtr, aVar.f35930f, jCreateRow, lastName, false);
                }
                String firstName = futureMultiAssignedMember.getFirstName();
                if (firstName != null) {
                    Table.nativeSetString(nativePtr, aVar.f35931g, jCreateRow, firstName, false);
                }
                String pronunciationName = futureMultiAssignedMember.getPronunciationName();
                if (pronunciationName != null) {
                    Table.nativeSetString(nativePtr, aVar.f35932h, jCreateRow, pronunciationName, false);
                }
                String avatarImage = futureMultiAssignedMember.getAvatarImage();
                if (avatarImage != null) {
                    Table.nativeSetString(nativePtr, aVar.f35933i, jCreateRow, avatarImage, false);
                }
                String countryCode = futureMultiAssignedMember.getCountryCode();
                if (countryCode != null) {
                    Table.nativeSetString(nativePtr, aVar.f35934j, jCreateRow, countryCode, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Tn(M m10, FutureMultiAssignedMember futureMultiAssignedMember, Map<Z, Long> map) {
        if ((futureMultiAssignedMember instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(futureMultiAssignedMember)) {
            io.realm.internal.o oVar = (io.realm.internal.o) futureMultiAssignedMember;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(FutureMultiAssignedMember.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(FutureMultiAssignedMember.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(futureMultiAssignedMember, Long.valueOf(jCreateRow));
        String userUuid = futureMultiAssignedMember.getUserUuid();
        if (userUuid != null) {
            Table.nativeSetString(nativePtr, aVar.f35929e, jCreateRow, userUuid, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35929e, jCreateRow, false);
        }
        String lastName = futureMultiAssignedMember.getLastName();
        if (lastName != null) {
            Table.nativeSetString(nativePtr, aVar.f35930f, jCreateRow, lastName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35930f, jCreateRow, false);
        }
        String firstName = futureMultiAssignedMember.getFirstName();
        if (firstName != null) {
            Table.nativeSetString(nativePtr, aVar.f35931g, jCreateRow, firstName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35931g, jCreateRow, false);
        }
        String pronunciationName = futureMultiAssignedMember.getPronunciationName();
        if (pronunciationName != null) {
            Table.nativeSetString(nativePtr, aVar.f35932h, jCreateRow, pronunciationName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35932h, jCreateRow, false);
        }
        String avatarImage = futureMultiAssignedMember.getAvatarImage();
        if (avatarImage != null) {
            Table.nativeSetString(nativePtr, aVar.f35933i, jCreateRow, avatarImage, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f35933i, jCreateRow, false);
        }
        String countryCode = futureMultiAssignedMember.getCountryCode();
        if (countryCode != null) {
            Table.nativeSetString(nativePtr, aVar.f35934j, jCreateRow, countryCode, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.f35934j, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Un(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(FutureMultiAssignedMember.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(FutureMultiAssignedMember.class);
        while (it.hasNext()) {
            FutureMultiAssignedMember futureMultiAssignedMember = (FutureMultiAssignedMember) it.next();
            if (!map.containsKey(futureMultiAssignedMember)) {
                if ((futureMultiAssignedMember instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(futureMultiAssignedMember)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) futureMultiAssignedMember;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(futureMultiAssignedMember, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(futureMultiAssignedMember, Long.valueOf(jCreateRow));
                String userUuid = futureMultiAssignedMember.getUserUuid();
                if (userUuid != null) {
                    Table.nativeSetString(nativePtr, aVar.f35929e, jCreateRow, userUuid, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35929e, jCreateRow, false);
                }
                String lastName = futureMultiAssignedMember.getLastName();
                if (lastName != null) {
                    Table.nativeSetString(nativePtr, aVar.f35930f, jCreateRow, lastName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35930f, jCreateRow, false);
                }
                String firstName = futureMultiAssignedMember.getFirstName();
                if (firstName != null) {
                    Table.nativeSetString(nativePtr, aVar.f35931g, jCreateRow, firstName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35931g, jCreateRow, false);
                }
                String pronunciationName = futureMultiAssignedMember.getPronunciationName();
                if (pronunciationName != null) {
                    Table.nativeSetString(nativePtr, aVar.f35932h, jCreateRow, pronunciationName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35932h, jCreateRow, false);
                }
                String avatarImage = futureMultiAssignedMember.getAvatarImage();
                if (avatarImage != null) {
                    Table.nativeSetString(nativePtr, aVar.f35933i, jCreateRow, avatarImage, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35933i, jCreateRow, false);
                }
                String countryCode = futureMultiAssignedMember.getCountryCode();
                if (countryCode != null) {
                    Table.nativeSetString(nativePtr, aVar.f35934j, jCreateRow, countryCode, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f35934j, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignedMemberRealmProxy Vn(AbstractC3452a abstractC3452a, io.realm.internal.q qVar) {
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        dVar.g(abstractC3452a, qVar, abstractC3452a.W().h(FutureMultiAssignedMember.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignedMemberRealmProxy jp_tokyodisneyresort_portalapp_domain_data_futuremultiassignedmemberrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignedMemberRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_futuremultiassignedmemberrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignedMember, io.realm.InterfaceC3570q2
    public void C1(String str) {
        if (!this.f35928h.g()) {
            this.f35928h.e().i();
            if (str == null) {
                this.f35928h.f().n(this.f35927g.f35929e);
                return;
            } else {
                this.f35928h.f().a(this.f35927g.f35929e, str);
                return;
            }
        }
        if (this.f35928h.c()) {
            io.realm.internal.q qVarF = this.f35928h.f();
            if (str == null) {
                qVarF.b().N(this.f35927g.f35929e, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f35927g.f35929e, qVarF.S(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignedMember, io.realm.InterfaceC3570q2
    public void E1(String str) {
        if (!this.f35928h.g()) {
            this.f35928h.e().i();
            if (str == null) {
                this.f35928h.f().n(this.f35927g.f35934j);
                return;
            } else {
                this.f35928h.f().a(this.f35927g.f35934j, str);
                return;
            }
        }
        if (this.f35928h.c()) {
            io.realm.internal.q qVarF = this.f35928h.f();
            if (str == null) {
                qVarF.b().N(this.f35927g.f35934j, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f35927g.f35934j, qVarF.S(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignedMember, io.realm.InterfaceC3570q2
    /* JADX INFO: renamed from: G1 */
    public String getPronunciationName() {
        this.f35928h.e().i();
        return this.f35928h.f().O(this.f35927g.f35932h);
    }

    @Override // io.realm.internal.o
    public J<?> Kd() {
        return this.f35928h;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignedMember, io.realm.InterfaceC3570q2
    /* JADX INFO: renamed from: M1 */
    public String getUserUuid() {
        this.f35928h.e().i();
        return this.f35928h.f().O(this.f35927g.f35929e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignedMember, io.realm.InterfaceC3570q2
    /* JADX INFO: renamed from: V */
    public String getFirstName() {
        this.f35928h.e().i();
        return this.f35928h.f().O(this.f35927g.f35931g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignedMember, io.realm.InterfaceC3570q2
    public void Y(String str) {
        if (!this.f35928h.g()) {
            this.f35928h.e().i();
            if (str == null) {
                this.f35928h.f().n(this.f35927g.f35931g);
                return;
            } else {
                this.f35928h.f().a(this.f35927g.f35931g, str);
                return;
            }
        }
        if (this.f35928h.c()) {
            io.realm.internal.q qVarF = this.f35928h.f();
            if (str == null) {
                qVarF.b().N(this.f35927g.f35931g, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f35927g.f35931g, qVarF.S(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignedMember, io.realm.InterfaceC3570q2
    public void j0(String str) {
        if (!this.f35928h.g()) {
            this.f35928h.e().i();
            if (str == null) {
                this.f35928h.f().n(this.f35927g.f35930f);
                return;
            } else {
                this.f35928h.f().a(this.f35927g.f35930f, str);
                return;
            }
        }
        if (this.f35928h.c()) {
            io.realm.internal.q qVarF = this.f35928h.f();
            if (str == null) {
                qVarF.b().N(this.f35927g.f35930f, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f35927g.f35930f, qVarF.S(), str, true);
            }
        }
    }

    @Override // io.realm.internal.o
    public void jj() {
        if (this.f35928h != null) {
            return;
        }
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        this.f35927g = (a) dVar.c();
        J<FutureMultiAssignedMember> j10 = new J<>(this);
        this.f35928h = j10;
        j10.m(dVar.e());
        this.f35928h.n(dVar.f());
        this.f35928h.j(dVar.b());
        this.f35928h.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignedMember, io.realm.InterfaceC3570q2
    /* JADX INFO: renamed from: p0 */
    public String getLastName() {
        this.f35928h.e().i();
        return this.f35928h.f().O(this.f35927g.f35930f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignedMember, io.realm.InterfaceC3570q2
    /* JADX INFO: renamed from: r1 */
    public String getAvatarImage() {
        this.f35928h.e().i();
        return this.f35928h.f().O(this.f35927g.f35933i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignedMember, io.realm.InterfaceC3570q2
    public void t1(String str) {
        if (!this.f35928h.g()) {
            this.f35928h.e().i();
            if (str == null) {
                this.f35928h.f().n(this.f35927g.f35933i);
                return;
            } else {
                this.f35928h.f().a(this.f35927g.f35933i, str);
                return;
            }
        }
        if (this.f35928h.c()) {
            io.realm.internal.q qVarF = this.f35928h.f();
            if (str == null) {
                qVarF.b().N(this.f35927g.f35933i, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f35927g.f35933i, qVarF.S(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignedMember, io.realm.InterfaceC3570q2
    public void u1(String str) {
        if (!this.f35928h.g()) {
            this.f35928h.e().i();
            if (str == null) {
                this.f35928h.f().n(this.f35927g.f35932h);
                return;
            } else {
                this.f35928h.f().a(this.f35927g.f35932h, str);
                return;
            }
        }
        if (this.f35928h.c()) {
            io.realm.internal.q qVarF = this.f35928h.f();
            if (str == null) {
                qVarF.b().N(this.f35927g.f35932h, qVarF.S(), true);
            } else {
                qVarF.b().O(this.f35927g.f35932h, qVarF.S(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignedMember, io.realm.InterfaceC3570q2
    /* JADX INFO: renamed from: y1 */
    public String getCountryCode() {
        this.f35928h.e().i();
        return this.f35928h.f().O(this.f35927g.f35934j);
    }
}

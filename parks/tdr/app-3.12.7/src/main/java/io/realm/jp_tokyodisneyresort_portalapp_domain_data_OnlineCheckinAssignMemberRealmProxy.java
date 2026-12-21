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
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinAssignMember;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinAssignMemberRealmProxy extends OnlineCheckinAssignMember implements io.realm.internal.o, N2 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final OsObjectSchemaInfo f36266d = Kn();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f36267b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private J<OnlineCheckinAssignMember> f36268c;

    static final class a extends io.realm.internal.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f36269e;

        a(OsSchemaInfo osSchemaInfo) {
            super(1);
            this.f36269e = a("userUuid", "userUuid", osSchemaInfo.b("OnlineCheckinAssignMember"));
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            ((a) cVar2).f36269e = ((a) cVar).f36269e;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinAssignMemberRealmProxy() {
        this.f36268c.k();
    }

    public static OnlineCheckinAssignMember Gn(M m10, a aVar, OnlineCheckinAssignMember onlineCheckinAssignMember, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        io.realm.internal.o oVar = map.get(onlineCheckinAssignMember);
        if (oVar != null) {
            return (OnlineCheckinAssignMember) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m10.n1(OnlineCheckinAssignMember.class), set);
        osObjectBuilder.n1(aVar.f36269e, onlineCheckinAssignMember.getUserUuid());
        jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinAssignMemberRealmProxy jp_tokyodisneyresort_portalapp_domain_data_onlinecheckinassignmemberrealmproxyQn = Qn(m10, osObjectBuilder.o1());
        map.put(onlineCheckinAssignMember, jp_tokyodisneyresort_portalapp_domain_data_onlinecheckinassignmemberrealmproxyQn);
        return jp_tokyodisneyresort_portalapp_domain_data_onlinecheckinassignmemberrealmproxyQn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static OnlineCheckinAssignMember Hn(M m10, a aVar, OnlineCheckinAssignMember onlineCheckinAssignMember, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        if ((onlineCheckinAssignMember instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(onlineCheckinAssignMember)) {
            io.realm.internal.o oVar = (io.realm.internal.o) onlineCheckinAssignMember;
            if (oVar.Kd().e() != null) {
                AbstractC3452a abstractC3452aE = oVar.Kd().e();
                if (abstractC3452aE.f34658b != m10.f34658b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC3452aE.getPath().equals(m10.getPath())) {
                    return onlineCheckinAssignMember;
                }
            }
        }
        AbstractC3452a.f34656k.get();
        Z z11 = (io.realm.internal.o) map.get(onlineCheckinAssignMember);
        return z11 != null ? (OnlineCheckinAssignMember) z11 : Gn(m10, aVar, onlineCheckinAssignMember, z10, map, set);
    }

    public static a In(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static OnlineCheckinAssignMember Jn(OnlineCheckinAssignMember onlineCheckinAssignMember, int i10, int i11, Map<Z, io.realm.internal.o.a<Z>> map) {
        OnlineCheckinAssignMember onlineCheckinAssignMember2;
        if (i10 > i11 || onlineCheckinAssignMember == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(onlineCheckinAssignMember);
        if (aVar == null) {
            onlineCheckinAssignMember2 = new OnlineCheckinAssignMember();
            map.put(onlineCheckinAssignMember, new io.realm.internal.o.a<>(i10, onlineCheckinAssignMember2));
        } else {
            if (i10 >= aVar.f34852a) {
                return (OnlineCheckinAssignMember) aVar.f34853b;
            }
            OnlineCheckinAssignMember onlineCheckinAssignMember3 = (OnlineCheckinAssignMember) aVar.f34853b;
            aVar.f34852a = i10;
            onlineCheckinAssignMember2 = onlineCheckinAssignMember3;
        }
        onlineCheckinAssignMember2.C1(onlineCheckinAssignMember.getUserUuid());
        return onlineCheckinAssignMember2;
    }

    private static OsObjectSchemaInfo Kn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "OnlineCheckinAssignMember", false, 1, 0);
        bVar.b("", "userUuid", RealmFieldType.STRING, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo Ln() {
        return f36266d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Mn(M m10, OnlineCheckinAssignMember onlineCheckinAssignMember, Map<Z, Long> map) {
        if ((onlineCheckinAssignMember instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(onlineCheckinAssignMember)) {
            io.realm.internal.o oVar = (io.realm.internal.o) onlineCheckinAssignMember;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(OnlineCheckinAssignMember.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(OnlineCheckinAssignMember.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(onlineCheckinAssignMember, Long.valueOf(jCreateRow));
        String userUuid = onlineCheckinAssignMember.getUserUuid();
        if (userUuid != null) {
            Table.nativeSetString(nativePtr, aVar.f36269e, jCreateRow, userUuid, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Nn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(OnlineCheckinAssignMember.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(OnlineCheckinAssignMember.class);
        while (it.hasNext()) {
            OnlineCheckinAssignMember onlineCheckinAssignMember = (OnlineCheckinAssignMember) it.next();
            if (!map.containsKey(onlineCheckinAssignMember)) {
                if ((onlineCheckinAssignMember instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(onlineCheckinAssignMember)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) onlineCheckinAssignMember;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(onlineCheckinAssignMember, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(onlineCheckinAssignMember, Long.valueOf(jCreateRow));
                String userUuid = onlineCheckinAssignMember.getUserUuid();
                if (userUuid != null) {
                    Table.nativeSetString(nativePtr, aVar.f36269e, jCreateRow, userUuid, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long On(M m10, OnlineCheckinAssignMember onlineCheckinAssignMember, Map<Z, Long> map) {
        if ((onlineCheckinAssignMember instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(onlineCheckinAssignMember)) {
            io.realm.internal.o oVar = (io.realm.internal.o) onlineCheckinAssignMember;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(OnlineCheckinAssignMember.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(OnlineCheckinAssignMember.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(onlineCheckinAssignMember, Long.valueOf(jCreateRow));
        String userUuid = onlineCheckinAssignMember.getUserUuid();
        if (userUuid != null) {
            Table.nativeSetString(nativePtr, aVar.f36269e, jCreateRow, userUuid, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.f36269e, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Pn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(OnlineCheckinAssignMember.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(OnlineCheckinAssignMember.class);
        while (it.hasNext()) {
            OnlineCheckinAssignMember onlineCheckinAssignMember = (OnlineCheckinAssignMember) it.next();
            if (!map.containsKey(onlineCheckinAssignMember)) {
                if ((onlineCheckinAssignMember instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(onlineCheckinAssignMember)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) onlineCheckinAssignMember;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(onlineCheckinAssignMember, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(onlineCheckinAssignMember, Long.valueOf(jCreateRow));
                String userUuid = onlineCheckinAssignMember.getUserUuid();
                if (userUuid != null) {
                    Table.nativeSetString(nativePtr, aVar.f36269e, jCreateRow, userUuid, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f36269e, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinAssignMemberRealmProxy Qn(AbstractC3452a abstractC3452a, io.realm.internal.q qVar) {
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        dVar.g(abstractC3452a, qVar, abstractC3452a.W().h(OnlineCheckinAssignMember.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinAssignMemberRealmProxy jp_tokyodisneyresort_portalapp_domain_data_onlinecheckinassignmemberrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinAssignMemberRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_onlinecheckinassignmemberrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinAssignMember, io.realm.N2
    public void C1(String str) {
        if (!this.f36268c.g()) {
            this.f36268c.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'userUuid' to null.");
            }
            this.f36268c.f().a(this.f36267b.f36269e, str);
            return;
        }
        if (this.f36268c.c()) {
            io.realm.internal.q qVarF = this.f36268c.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'userUuid' to null.");
            }
            qVarF.b().O(this.f36267b.f36269e, qVarF.S(), str, true);
        }
    }

    @Override // io.realm.internal.o
    public J<?> Kd() {
        return this.f36268c;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinAssignMember, io.realm.N2
    /* JADX INFO: renamed from: M1 */
    public String getUserUuid() {
        this.f36268c.e().i();
        return this.f36268c.f().O(this.f36267b.f36269e);
    }

    @Override // io.realm.internal.o
    public void jj() {
        if (this.f36268c != null) {
            return;
        }
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        this.f36267b = (a) dVar.c();
        J<OnlineCheckinAssignMember> j10 = new J<>(this);
        this.f36268c = j10;
        j10.m(dVar.e());
        this.f36268c.n(dVar.f());
        this.f36268c.j(dVar.b());
        this.f36268c.l(dVar.d());
    }
}

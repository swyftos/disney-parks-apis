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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinAssignMemberRealmProxy extends OnlineCheckinAssignMember implements io.realm.internal.o, J2 {
    private static final OsObjectSchemaInfo d = en();
    private a b;
    private J<OnlineCheckinAssignMember> c;

    static final class a extends io.realm.internal.c {
        long e;

        a(OsSchemaInfo osSchemaInfo) {
            super(1);
            this.e = a("userUuid", "userUuid", osSchemaInfo.b("OnlineCheckinAssignMember"));
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            ((a) cVar2).e = ((a) cVar).e;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinAssignMemberRealmProxy() {
        this.c.k();
    }

    public static OnlineCheckinAssignMember an(M m, a aVar, OnlineCheckinAssignMember onlineCheckinAssignMember, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(onlineCheckinAssignMember);
        if (oVar != null) {
            return (OnlineCheckinAssignMember) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(OnlineCheckinAssignMember.class), set);
        osObjectBuilder.n1(aVar.e, onlineCheckinAssignMember.getUserUuid());
        jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinAssignMemberRealmProxy jp_tokyodisneyresort_portalapp_domain_data_onlinecheckinassignmemberrealmproxyKn = kn(m, osObjectBuilder.o1());
        map.put(onlineCheckinAssignMember, jp_tokyodisneyresort_portalapp_domain_data_onlinecheckinassignmemberrealmproxyKn);
        return jp_tokyodisneyresort_portalapp_domain_data_onlinecheckinassignmemberrealmproxyKn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static OnlineCheckinAssignMember bn(M m, a aVar, OnlineCheckinAssignMember onlineCheckinAssignMember, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((onlineCheckinAssignMember instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(onlineCheckinAssignMember)) {
            io.realm.internal.o oVar = (io.realm.internal.o) onlineCheckinAssignMember;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return onlineCheckinAssignMember;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(onlineCheckinAssignMember);
        return z2 != null ? (OnlineCheckinAssignMember) z2 : an(m, aVar, onlineCheckinAssignMember, z, map, set);
    }

    public static a cn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static OnlineCheckinAssignMember dn(OnlineCheckinAssignMember onlineCheckinAssignMember, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        OnlineCheckinAssignMember onlineCheckinAssignMember2;
        if (i > i2 || onlineCheckinAssignMember == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(onlineCheckinAssignMember);
        if (aVar == null) {
            onlineCheckinAssignMember2 = new OnlineCheckinAssignMember();
            map.put(onlineCheckinAssignMember, new io.realm.internal.o.a<>(i, onlineCheckinAssignMember2));
        } else {
            if (i >= aVar.a) {
                return (OnlineCheckinAssignMember) aVar.b;
            }
            OnlineCheckinAssignMember onlineCheckinAssignMember3 = (OnlineCheckinAssignMember) aVar.b;
            aVar.a = i;
            onlineCheckinAssignMember2 = onlineCheckinAssignMember3;
        }
        onlineCheckinAssignMember2.B1(onlineCheckinAssignMember.getUserUuid());
        return onlineCheckinAssignMember2;
    }

    private static OsObjectSchemaInfo en() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "OnlineCheckinAssignMember", false, 1, 0);
        bVar.b("", "userUuid", RealmFieldType.STRING, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo fn() {
        return d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long gn(M m, OnlineCheckinAssignMember onlineCheckinAssignMember, Map<Z, Long> map) {
        if ((onlineCheckinAssignMember instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(onlineCheckinAssignMember)) {
            io.realm.internal.o oVar = (io.realm.internal.o) onlineCheckinAssignMember;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(OnlineCheckinAssignMember.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(OnlineCheckinAssignMember.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(onlineCheckinAssignMember, Long.valueOf(jCreateRow));
        String userUuid = onlineCheckinAssignMember.getUserUuid();
        if (userUuid != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, userUuid, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void hn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(OnlineCheckinAssignMember.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(OnlineCheckinAssignMember.class);
        while (it.hasNext()) {
            OnlineCheckinAssignMember onlineCheckinAssignMember = (OnlineCheckinAssignMember) it.next();
            if (!map.containsKey(onlineCheckinAssignMember)) {
                if ((onlineCheckinAssignMember instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(onlineCheckinAssignMember)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) onlineCheckinAssignMember;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(onlineCheckinAssignMember, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(onlineCheckinAssignMember, Long.valueOf(jCreateRow));
                String userUuid = onlineCheckinAssignMember.getUserUuid();
                if (userUuid != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, userUuid, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long in(M m, OnlineCheckinAssignMember onlineCheckinAssignMember, Map<Z, Long> map) {
        if ((onlineCheckinAssignMember instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(onlineCheckinAssignMember)) {
            io.realm.internal.o oVar = (io.realm.internal.o) onlineCheckinAssignMember;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(OnlineCheckinAssignMember.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(OnlineCheckinAssignMember.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(onlineCheckinAssignMember, Long.valueOf(jCreateRow));
        String userUuid = onlineCheckinAssignMember.getUserUuid();
        if (userUuid != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, userUuid, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void jn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(OnlineCheckinAssignMember.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(OnlineCheckinAssignMember.class);
        while (it.hasNext()) {
            OnlineCheckinAssignMember onlineCheckinAssignMember = (OnlineCheckinAssignMember) it.next();
            if (!map.containsKey(onlineCheckinAssignMember)) {
                if ((onlineCheckinAssignMember instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(onlineCheckinAssignMember)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) onlineCheckinAssignMember;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(onlineCheckinAssignMember, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(onlineCheckinAssignMember, Long.valueOf(jCreateRow));
                String userUuid = onlineCheckinAssignMember.getUserUuid();
                if (userUuid != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, userUuid, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinAssignMemberRealmProxy kn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(OnlineCheckinAssignMember.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinAssignMemberRealmProxy jp_tokyodisneyresort_portalapp_domain_data_onlinecheckinassignmemberrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_OnlineCheckinAssignMemberRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_onlinecheckinassignmemberrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinAssignMember, io.realm.J2
    public void B1(String str) {
        if (!this.c.g()) {
            this.c.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'userUuid' to null.");
            }
            this.c.f().a(this.b.e, str);
            return;
        }
        if (this.c.c()) {
            io.realm.internal.q qVarF = this.c.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'userUuid' to null.");
            }
            qVarF.b().O(this.b.e, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinAssignMember, io.realm.J2
    /* JADX INFO: renamed from: K1 */
    public String getUserUuid() {
        this.c.e().i();
        return this.c.f().O(this.b.e);
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.c != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.b = (a) dVar.c();
        J<OnlineCheckinAssignMember> j = new J<>(this);
        this.c = j;
        j.m(dVar.e());
        this.c.n(dVar.f());
        this.c.j(dVar.b());
        this.c.l(dVar.d());
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.c;
    }
}

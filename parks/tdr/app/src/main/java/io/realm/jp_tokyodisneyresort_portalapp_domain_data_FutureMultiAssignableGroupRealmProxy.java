package io.realm;

import io.realm.internal.OsList;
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
import jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignableGroup;
import jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignableMember;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignableGroupRealmProxy extends FutureMultiAssignableGroup implements io.realm.internal.o, InterfaceC1565l2 {
    private static final OsObjectSchemaInfo f = fn();
    private a c;
    private J<FutureMultiAssignableGroup> d;
    private W<FutureMultiAssignableMember> e;

    static final class a extends io.realm.internal.c {
        long e;
        long f;

        a(OsSchemaInfo osSchemaInfo) {
            super(2);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("FutureMultiAssignableGroup");
            this.e = a("date", "date", osObjectSchemaInfoB);
            this.f = a("members", "members", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignableGroupRealmProxy() {
        this.d.k();
    }

    public static FutureMultiAssignableGroup bn(M m, a aVar, FutureMultiAssignableGroup futureMultiAssignableGroup, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        boolean z2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        Z z3 = (io.realm.internal.o) map.get(futureMultiAssignableGroup);
        if (z3 != null) {
            return (FutureMultiAssignableGroup) z3;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(FutureMultiAssignableGroup.class), set);
        osObjectBuilder.d1(aVar.e, futureMultiAssignableGroup.getDate());
        jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignableGroupRealmProxy jp_tokyodisneyresort_portalapp_domain_data_futuremultiassignablegrouprealmproxyLn = ln(m, osObjectBuilder.o1());
        map.put(futureMultiAssignableGroup, jp_tokyodisneyresort_portalapp_domain_data_futuremultiassignablegrouprealmproxyLn);
        W<FutureMultiAssignableMember> members = futureMultiAssignableGroup.getMembers();
        if (members != null) {
            W<FutureMultiAssignableMember> members2 = jp_tokyodisneyresort_portalapp_domain_data_futuremultiassignablegrouprealmproxyLn.getMembers();
            members2.clear();
            int i = 0;
            while (i < members.size()) {
                FutureMultiAssignableMember futureMultiAssignableMember = members.get(i);
                FutureMultiAssignableMember futureMultiAssignableMember2 = (FutureMultiAssignableMember) map.get(futureMultiAssignableMember);
                if (futureMultiAssignableMember2 != null) {
                    members2.add(futureMultiAssignableMember2);
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                } else {
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                    members2.add(jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignableMemberRealmProxy.hn(m2, (jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignableMemberRealmProxy.a) m.Y().h(FutureMultiAssignableMember.class), futureMultiAssignableMember, z2, map2, set2));
                }
                i++;
                m = m2;
                z = z2;
                map = map2;
                set = set2;
            }
        }
        return jp_tokyodisneyresort_portalapp_domain_data_futuremultiassignablegrouprealmproxyLn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static FutureMultiAssignableGroup cn(M m, a aVar, FutureMultiAssignableGroup futureMultiAssignableGroup, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((futureMultiAssignableGroup instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(futureMultiAssignableGroup)) {
            io.realm.internal.o oVar = (io.realm.internal.o) futureMultiAssignableGroup;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return futureMultiAssignableGroup;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(futureMultiAssignableGroup);
        return z2 != null ? (FutureMultiAssignableGroup) z2 : bn(m, aVar, futureMultiAssignableGroup, z, map, set);
    }

    public static a dn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static FutureMultiAssignableGroup en(FutureMultiAssignableGroup futureMultiAssignableGroup, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        FutureMultiAssignableGroup futureMultiAssignableGroup2;
        if (i > i2 || futureMultiAssignableGroup == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(futureMultiAssignableGroup);
        if (aVar == null) {
            futureMultiAssignableGroup2 = new FutureMultiAssignableGroup();
            map.put(futureMultiAssignableGroup, new io.realm.internal.o.a<>(i, futureMultiAssignableGroup2));
        } else {
            if (i >= aVar.a) {
                return (FutureMultiAssignableGroup) aVar.b;
            }
            FutureMultiAssignableGroup futureMultiAssignableGroup3 = (FutureMultiAssignableGroup) aVar.b;
            aVar.a = i;
            futureMultiAssignableGroup2 = futureMultiAssignableGroup3;
        }
        futureMultiAssignableGroup2.d2(futureMultiAssignableGroup.getDate());
        if (i == i2) {
            futureMultiAssignableGroup2.lf(null);
            return futureMultiAssignableGroup2;
        }
        W<FutureMultiAssignableMember> members = futureMultiAssignableGroup.getMembers();
        W<FutureMultiAssignableMember> w = new W<>();
        futureMultiAssignableGroup2.lf(w);
        int i3 = i + 1;
        int size = members.size();
        for (int i4 = 0; i4 < size; i4++) {
            w.add(jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignableMemberRealmProxy.jn(members.get(i4), i3, i2, map));
        }
        return futureMultiAssignableGroup2;
    }

    private static OsObjectSchemaInfo fn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "FutureMultiAssignableGroup", false, 2, 0);
        bVar.b("", "date", RealmFieldType.DATE, false, false, true);
        bVar.a("", "members", RealmFieldType.LIST, "FutureMultiAssignableMember");
        return bVar.d();
    }

    public static OsObjectSchemaInfo gn() {
        return f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long hn(M m, FutureMultiAssignableGroup futureMultiAssignableGroup, Map<Z, Long> map) {
        if ((futureMultiAssignableGroup instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(futureMultiAssignableGroup)) {
            io.realm.internal.o oVar = (io.realm.internal.o) futureMultiAssignableGroup;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(FutureMultiAssignableGroup.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FutureMultiAssignableGroup.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(futureMultiAssignableGroup, Long.valueOf(jCreateRow));
        Date date = futureMultiAssignableGroup.getDate();
        if (date != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.e, jCreateRow, date.getTime(), false);
        }
        W<FutureMultiAssignableMember> members = futureMultiAssignableGroup.getMembers();
        if (members != null) {
            OsList osList = new OsList(tableN1.v(jCreateRow), aVar.f);
            for (FutureMultiAssignableMember futureMultiAssignableMember : members) {
                Long lValueOf = map.get(futureMultiAssignableMember);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignableMemberRealmProxy.mn(m, futureMultiAssignableMember, map));
                }
                osList.k(lValueOf.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void in(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(FutureMultiAssignableGroup.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FutureMultiAssignableGroup.class);
        while (it.hasNext()) {
            FutureMultiAssignableGroup futureMultiAssignableGroup = (FutureMultiAssignableGroup) it.next();
            if (!map.containsKey(futureMultiAssignableGroup)) {
                if ((futureMultiAssignableGroup instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(futureMultiAssignableGroup)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) futureMultiAssignableGroup;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(futureMultiAssignableGroup, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(futureMultiAssignableGroup, Long.valueOf(jCreateRow));
                Date date = futureMultiAssignableGroup.getDate();
                if (date != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.e, jCreateRow, date.getTime(), false);
                }
                W<FutureMultiAssignableMember> members = futureMultiAssignableGroup.getMembers();
                if (members != null) {
                    OsList osList = new OsList(tableN1.v(jCreateRow), aVar.f);
                    for (FutureMultiAssignableMember futureMultiAssignableMember : members) {
                        Long lValueOf = map.get(futureMultiAssignableMember);
                        if (lValueOf == null) {
                            lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignableMemberRealmProxy.mn(m, futureMultiAssignableMember, map));
                        }
                        osList.k(lValueOf.longValue());
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long jn(M m, FutureMultiAssignableGroup futureMultiAssignableGroup, Map<Z, Long> map) {
        if ((futureMultiAssignableGroup instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(futureMultiAssignableGroup)) {
            io.realm.internal.o oVar = (io.realm.internal.o) futureMultiAssignableGroup;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(FutureMultiAssignableGroup.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FutureMultiAssignableGroup.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(futureMultiAssignableGroup, Long.valueOf(jCreateRow));
        Date date = futureMultiAssignableGroup.getDate();
        if (date != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.e, jCreateRow, date.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        OsList osList = new OsList(tableN1.v(jCreateRow), aVar.f);
        W<FutureMultiAssignableMember> members = futureMultiAssignableGroup.getMembers();
        if (members == null || members.size() != osList.Y()) {
            osList.K();
            if (members != null) {
                for (FutureMultiAssignableMember futureMultiAssignableMember : members) {
                    Long lValueOf = map.get(futureMultiAssignableMember);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignableMemberRealmProxy.on(m, futureMultiAssignableMember, map));
                    }
                    osList.k(lValueOf.longValue());
                }
            }
        } else {
            int size = members.size();
            for (int i = 0; i < size; i++) {
                FutureMultiAssignableMember futureMultiAssignableMember2 = members.get(i);
                Long lValueOf2 = map.get(futureMultiAssignableMember2);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignableMemberRealmProxy.on(m, futureMultiAssignableMember2, map));
                }
                osList.V(i, lValueOf2.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void kn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(FutureMultiAssignableGroup.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FutureMultiAssignableGroup.class);
        while (it.hasNext()) {
            FutureMultiAssignableGroup futureMultiAssignableGroup = (FutureMultiAssignableGroup) it.next();
            if (!map.containsKey(futureMultiAssignableGroup)) {
                if ((futureMultiAssignableGroup instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(futureMultiAssignableGroup)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) futureMultiAssignableGroup;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(futureMultiAssignableGroup, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(futureMultiAssignableGroup, Long.valueOf(jCreateRow));
                Date date = futureMultiAssignableGroup.getDate();
                if (date != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.e, jCreateRow, date.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                OsList osList = new OsList(tableN1.v(jCreateRow), aVar.f);
                W<FutureMultiAssignableMember> members = futureMultiAssignableGroup.getMembers();
                if (members == null || members.size() != osList.Y()) {
                    osList.K();
                    if (members != null) {
                        for (FutureMultiAssignableMember futureMultiAssignableMember : members) {
                            Long lValueOf = map.get(futureMultiAssignableMember);
                            if (lValueOf == null) {
                                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignableMemberRealmProxy.on(m, futureMultiAssignableMember, map));
                            }
                            osList.k(lValueOf.longValue());
                        }
                    }
                } else {
                    int size = members.size();
                    for (int i = 0; i < size; i++) {
                        FutureMultiAssignableMember futureMultiAssignableMember2 = members.get(i);
                        Long lValueOf2 = map.get(futureMultiAssignableMember2);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignableMemberRealmProxy.on(m, futureMultiAssignableMember2, map));
                        }
                        osList.V(i, lValueOf2.longValue());
                    }
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignableGroupRealmProxy ln(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(FutureMultiAssignableGroup.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignableGroupRealmProxy jp_tokyodisneyresort_portalapp_domain_data_futuremultiassignablegrouprealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignableGroupRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_futuremultiassignablegrouprealmproxy;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.d != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.c = (a) dVar.c();
        J<FutureMultiAssignableGroup> j = new J<>(this);
        this.d = j;
        j.m(dVar.e());
        this.d.n(dVar.f());
        this.d.j(dVar.b());
        this.d.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignableGroup, io.realm.InterfaceC1565l2
    /* JADX INFO: renamed from: Lc */
    public W<FutureMultiAssignableMember> getMembers() {
        this.d.e().i();
        W<FutureMultiAssignableMember> w = this.e;
        if (w != null) {
            return w;
        }
        W<FutureMultiAssignableMember> w2 = new W<>(FutureMultiAssignableMember.class, this.d.f().G(this.c.f), this.d.e());
        this.e = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignableGroup, io.realm.InterfaceC1565l2
    /* JADX INFO: renamed from: R1 */
    public Date getDate() {
        this.d.e().i();
        return this.d.f().H(this.c.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignableGroup, io.realm.InterfaceC1565l2
    public void d2(Date date) {
        if (!this.d.g()) {
            this.d.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'date' to null.");
            }
            this.d.f().t(this.c.e, date);
            return;
        }
        if (this.d.c()) {
            io.realm.internal.q qVarF = this.d.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'date' to null.");
            }
            qVarF.b().J(this.c.e, qVarF.T(), date, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignableGroup, io.realm.InterfaceC1565l2
    public void lf(W<FutureMultiAssignableMember> w) {
        int i = 0;
        if (this.d.g()) {
            if (!this.d.c() || this.d.d().contains("members")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.d.e();
                W<FutureMultiAssignableMember> w2 = new W<>();
                for (FutureMultiAssignableMember futureMultiAssignableMember : w) {
                    if (futureMultiAssignableMember == null || AbstractC1490c0.Wm(futureMultiAssignableMember)) {
                        w2.add(futureMultiAssignableMember);
                    } else {
                        w2.add((FutureMultiAssignableMember) m.Z0(futureMultiAssignableMember, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.d.e().i();
        OsList osListG = this.d.f().G(this.c.f);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (FutureMultiAssignableMember) w.get(i);
                this.d.b(z);
                osListG.V(i, ((io.realm.internal.o) z).wd().f().T());
                i++;
            }
            return;
        }
        osListG.K();
        if (w == null) {
            return;
        }
        int size2 = w.size();
        while (i < size2) {
            Z z2 = (FutureMultiAssignableMember) w.get(i);
            this.d.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.d;
    }
}

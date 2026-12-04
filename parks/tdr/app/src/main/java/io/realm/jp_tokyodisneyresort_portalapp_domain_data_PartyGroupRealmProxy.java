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
import jp.tokyodisneyresort.portalapp.domain.data.PartyGroup;
import jp.tokyodisneyresort.portalapp.domain.data.PartyGroupMember;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_PartyGroupRealmProxy extends PartyGroup implements io.realm.internal.o, U2 {
    private static final OsObjectSchemaInfo g = gn();
    private a d;
    private J<PartyGroup> e;
    private W<PartyGroupMember> f;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;

        a(OsSchemaInfo osSchemaInfo) {
            super(3);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("PartyGroup");
            this.e = a("groupUuid", "groupUuid", osObjectSchemaInfoB);
            this.f = a("date", "date", osObjectSchemaInfoB);
            this.g = a("partyGroupMembers", "partyGroupMembers", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
            aVar2.g = aVar.g;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_PartyGroupRealmProxy() {
        this.e.k();
    }

    public static PartyGroup cn(M m, a aVar, PartyGroup partyGroup, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        boolean z2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        Z z3 = (io.realm.internal.o) map.get(partyGroup);
        if (z3 != null) {
            return (PartyGroup) z3;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(PartyGroup.class), set);
        osObjectBuilder.n1(aVar.e, partyGroup.getGroupUuid());
        osObjectBuilder.d1(aVar.f, partyGroup.getDate());
        jp_tokyodisneyresort_portalapp_domain_data_PartyGroupRealmProxy jp_tokyodisneyresort_portalapp_domain_data_partygrouprealmproxyMn = mn(m, osObjectBuilder.o1());
        map.put(partyGroup, jp_tokyodisneyresort_portalapp_domain_data_partygrouprealmproxyMn);
        W<PartyGroupMember> partyGroupMembers = partyGroup.getPartyGroupMembers();
        if (partyGroupMembers != null) {
            W<PartyGroupMember> partyGroupMembers2 = jp_tokyodisneyresort_portalapp_domain_data_partygrouprealmproxyMn.getPartyGroupMembers();
            partyGroupMembers2.clear();
            int i = 0;
            while (i < partyGroupMembers.size()) {
                PartyGroupMember partyGroupMember = partyGroupMembers.get(i);
                PartyGroupMember partyGroupMember2 = (PartyGroupMember) map.get(partyGroupMember);
                if (partyGroupMember2 != null) {
                    partyGroupMembers2.add(partyGroupMember2);
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                } else {
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                    partyGroupMembers2.add(jp_tokyodisneyresort_portalapp_domain_data_PartyGroupMemberRealmProxy.jn(m2, (jp_tokyodisneyresort_portalapp_domain_data_PartyGroupMemberRealmProxy.a) m.Y().h(PartyGroupMember.class), partyGroupMember, z2, map2, set2));
                }
                i++;
                m = m2;
                z = z2;
                map = map2;
                set = set2;
            }
        }
        return jp_tokyodisneyresort_portalapp_domain_data_partygrouprealmproxyMn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PartyGroup dn(M m, a aVar, PartyGroup partyGroup, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((partyGroup instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(partyGroup)) {
            io.realm.internal.o oVar = (io.realm.internal.o) partyGroup;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return partyGroup;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(partyGroup);
        return z2 != null ? (PartyGroup) z2 : cn(m, aVar, partyGroup, z, map, set);
    }

    public static a en(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PartyGroup fn(PartyGroup partyGroup, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        PartyGroup partyGroup2;
        if (i > i2 || partyGroup == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(partyGroup);
        if (aVar == null) {
            partyGroup2 = new PartyGroup();
            map.put(partyGroup, new io.realm.internal.o.a<>(i, partyGroup2));
        } else {
            if (i >= aVar.a) {
                return (PartyGroup) aVar.b;
            }
            PartyGroup partyGroup3 = (PartyGroup) aVar.b;
            aVar.a = i;
            partyGroup2 = partyGroup3;
        }
        partyGroup2.M9(partyGroup.getGroupUuid());
        partyGroup2.d2(partyGroup.getDate());
        if (i == i2) {
            partyGroup2.Pa(null);
            return partyGroup2;
        }
        W<PartyGroupMember> partyGroupMembers = partyGroup.getPartyGroupMembers();
        W<PartyGroupMember> w = new W<>();
        partyGroup2.Pa(w);
        int i3 = i + 1;
        int size = partyGroupMembers.size();
        for (int i4 = 0; i4 < size; i4++) {
            w.add(jp_tokyodisneyresort_portalapp_domain_data_PartyGroupMemberRealmProxy.ln(partyGroupMembers.get(i4), i3, i2, map));
        }
        return partyGroup2;
    }

    private static OsObjectSchemaInfo gn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "PartyGroup", false, 3, 0);
        bVar.b("", "groupUuid", RealmFieldType.STRING, false, false, true);
        bVar.b("", "date", RealmFieldType.DATE, false, false, true);
        bVar.a("", "partyGroupMembers", RealmFieldType.LIST, "PartyGroupMember");
        return bVar.d();
    }

    public static OsObjectSchemaInfo hn() {
        return g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long in(M m, PartyGroup partyGroup, Map<Z, Long> map) {
        if ((partyGroup instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(partyGroup)) {
            io.realm.internal.o oVar = (io.realm.internal.o) partyGroup;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PartyGroup.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PartyGroup.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(partyGroup, Long.valueOf(jCreateRow));
        String groupUuid = partyGroup.getGroupUuid();
        if (groupUuid != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, groupUuid, false);
        }
        Date date = partyGroup.getDate();
        if (date != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f, jCreateRow, date.getTime(), false);
        }
        W<PartyGroupMember> partyGroupMembers = partyGroup.getPartyGroupMembers();
        if (partyGroupMembers != null) {
            OsList osList = new OsList(tableN1.v(jCreateRow), aVar.g);
            for (PartyGroupMember partyGroupMember : partyGroupMembers) {
                Long lValueOf = map.get(partyGroupMember);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PartyGroupMemberRealmProxy.on(m, partyGroupMember, map));
                }
                osList.k(lValueOf.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void jn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PartyGroup.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PartyGroup.class);
        while (it.hasNext()) {
            PartyGroup partyGroup = (PartyGroup) it.next();
            if (!map.containsKey(partyGroup)) {
                if ((partyGroup instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(partyGroup)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) partyGroup;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(partyGroup, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(partyGroup, Long.valueOf(jCreateRow));
                String groupUuid = partyGroup.getGroupUuid();
                if (groupUuid != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, groupUuid, false);
                }
                Date date = partyGroup.getDate();
                if (date != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f, jCreateRow, date.getTime(), false);
                }
                W<PartyGroupMember> partyGroupMembers = partyGroup.getPartyGroupMembers();
                if (partyGroupMembers != null) {
                    OsList osList = new OsList(tableN1.v(jCreateRow), aVar.g);
                    for (PartyGroupMember partyGroupMember : partyGroupMembers) {
                        Long lValueOf = map.get(partyGroupMember);
                        if (lValueOf == null) {
                            lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PartyGroupMemberRealmProxy.on(m, partyGroupMember, map));
                        }
                        osList.k(lValueOf.longValue());
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long kn(M m, PartyGroup partyGroup, Map<Z, Long> map) {
        if ((partyGroup instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(partyGroup)) {
            io.realm.internal.o oVar = (io.realm.internal.o) partyGroup;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(PartyGroup.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PartyGroup.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(partyGroup, Long.valueOf(jCreateRow));
        String groupUuid = partyGroup.getGroupUuid();
        if (groupUuid != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, groupUuid, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        Date date = partyGroup.getDate();
        if (date != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f, jCreateRow, date.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        OsList osList = new OsList(tableN1.v(jCreateRow), aVar.g);
        W<PartyGroupMember> partyGroupMembers = partyGroup.getPartyGroupMembers();
        if (partyGroupMembers == null || partyGroupMembers.size() != osList.Y()) {
            osList.K();
            if (partyGroupMembers != null) {
                for (PartyGroupMember partyGroupMember : partyGroupMembers) {
                    Long lValueOf = map.get(partyGroupMember);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PartyGroupMemberRealmProxy.qn(m, partyGroupMember, map));
                    }
                    osList.k(lValueOf.longValue());
                }
            }
        } else {
            int size = partyGroupMembers.size();
            for (int i = 0; i < size; i++) {
                PartyGroupMember partyGroupMember2 = partyGroupMembers.get(i);
                Long lValueOf2 = map.get(partyGroupMember2);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PartyGroupMemberRealmProxy.qn(m, partyGroupMember2, map));
                }
                osList.V(i, lValueOf2.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void ln(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(PartyGroup.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(PartyGroup.class);
        while (it.hasNext()) {
            PartyGroup partyGroup = (PartyGroup) it.next();
            if (!map.containsKey(partyGroup)) {
                if ((partyGroup instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(partyGroup)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) partyGroup;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(partyGroup, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(partyGroup, Long.valueOf(jCreateRow));
                String groupUuid = partyGroup.getGroupUuid();
                if (groupUuid != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, groupUuid, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                Date date = partyGroup.getDate();
                if (date != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f, jCreateRow, date.getTime(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                OsList osList = new OsList(tableN1.v(jCreateRow), aVar.g);
                W<PartyGroupMember> partyGroupMembers = partyGroup.getPartyGroupMembers();
                if (partyGroupMembers == null || partyGroupMembers.size() != osList.Y()) {
                    osList.K();
                    if (partyGroupMembers != null) {
                        for (PartyGroupMember partyGroupMember : partyGroupMembers) {
                            Long lValueOf = map.get(partyGroupMember);
                            if (lValueOf == null) {
                                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PartyGroupMemberRealmProxy.qn(m, partyGroupMember, map));
                            }
                            osList.k(lValueOf.longValue());
                        }
                    }
                } else {
                    int size = partyGroupMembers.size();
                    for (int i = 0; i < size; i++) {
                        PartyGroupMember partyGroupMember2 = partyGroupMembers.get(i);
                        Long lValueOf2 = map.get(partyGroupMember2);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_PartyGroupMemberRealmProxy.qn(m, partyGroupMember2, map));
                        }
                        osList.V(i, lValueOf2.longValue());
                    }
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_PartyGroupRealmProxy mn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(PartyGroup.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_PartyGroupRealmProxy jp_tokyodisneyresort_portalapp_domain_data_partygrouprealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_PartyGroupRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_partygrouprealmproxy;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.e != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.d = (a) dVar.c();
        J<PartyGroup> j = new J<>(this);
        this.e = j;
        j.m(dVar.e());
        this.e.n(dVar.f());
        this.e.j(dVar.b());
        this.e.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PartyGroup, io.realm.U2
    public void M9(String str) {
        if (!this.e.g()) {
            this.e.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'groupUuid' to null.");
            }
            this.e.f().a(this.d.e, str);
            return;
        }
        if (this.e.c()) {
            io.realm.internal.q qVarF = this.e.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'groupUuid' to null.");
            }
            qVarF.b().O(this.d.e, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PartyGroup, io.realm.U2
    /* JADX INFO: renamed from: Mh */
    public W<PartyGroupMember> getPartyGroupMembers() {
        this.e.e().i();
        W<PartyGroupMember> w = this.f;
        if (w != null) {
            return w;
        }
        W<PartyGroupMember> w2 = new W<>(PartyGroupMember.class, this.e.f().G(this.d.g), this.e.e());
        this.f = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PartyGroup, io.realm.U2
    public void Pa(W<PartyGroupMember> w) {
        int i = 0;
        if (this.e.g()) {
            if (!this.e.c() || this.e.d().contains("partyGroupMembers")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.e.e();
                W<PartyGroupMember> w2 = new W<>();
                for (PartyGroupMember partyGroupMember : w) {
                    if (partyGroupMember == null || AbstractC1490c0.Wm(partyGroupMember)) {
                        w2.add(partyGroupMember);
                    } else {
                        w2.add((PartyGroupMember) m.Z0(partyGroupMember, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.e.e().i();
        OsList osListG = this.e.f().G(this.d.g);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (PartyGroupMember) w.get(i);
                this.e.b(z);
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
            Z z2 = (PartyGroupMember) w.get(i);
            this.e.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PartyGroup, io.realm.U2
    /* JADX INFO: renamed from: R1 */
    public Date getDate() {
        this.e.e().i();
        return this.e.f().H(this.d.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PartyGroup, io.realm.U2
    /* JADX INFO: renamed from: R9 */
    public String getGroupUuid() {
        this.e.e().i();
        return this.e.f().O(this.d.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.PartyGroup, io.realm.U2
    public void d2(Date date) {
        if (!this.e.g()) {
            this.e.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'date' to null.");
            }
            this.e.f().t(this.d.f, date);
            return;
        }
        if (this.e.c()) {
            io.realm.internal.q qVarF = this.e.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'date' to null.");
            }
            qVarF.b().J(this.d.f, qVarF.T(), date, true);
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.e;
    }
}

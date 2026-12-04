package io.realm;

import io.realm.internal.OsList;
import io.realm.internal.OsObject;
import io.realm.internal.OsObjectSchemaInfo;
import io.realm.internal.OsSchemaInfo;
import io.realm.internal.Table;
import io.realm.internal.objectstore.OsObjectBuilder;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FutureMultiAssignResponse;
import jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignUser;
import jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignableGroup;
import jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignedMember;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_apis_responses_FutureMultiAssignResponseRealmProxy extends FutureMultiAssignResponse implements io.realm.internal.o, A0 {
    private static final OsObjectSchemaInfo h = gn();
    private a e;
    private J<FutureMultiAssignResponse> f;
    private W<FutureMultiAssignableGroup> g;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;

        a(OsSchemaInfo osSchemaInfo) {
            super(4);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("FutureMultiAssignResponse");
            this.e = a("ticketNo", "ticketNo", osObjectSchemaInfoB);
            this.f = a("user", "user", osObjectSchemaInfoB);
            this.g = a("assignedMember", "assignedMember", osObjectSchemaInfoB);
            this.h = a("groups", "groups", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
            aVar2.g = aVar.g;
            aVar2.h = aVar.h;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_apis_responses_FutureMultiAssignResponseRealmProxy() {
        this.f.k();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0063  */
    /* JADX WARN: Code duplicated, block: B:17:0x0067  */
    /* JADX WARN: Code duplicated, block: B:19:0x006f  */
    /* JADX WARN: Code duplicated, block: B:20:0x0073  */
    /* JADX WARN: Code duplicated, block: B:23:0x008d  */
    /* JADX WARN: Code duplicated, block: B:26:0x009b  */
    /* JADX WARN: Code duplicated, block: B:28:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:29:0x00ae  */
    public static FutureMultiAssignResponse cn(M m, a aVar, FutureMultiAssignResponse futureMultiAssignResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        boolean z2;
        Set<EnumC1610u> set2;
        Map map2;
        FutureMultiAssignedMember assignedMember;
        FutureMultiAssignedMember futureMultiAssignedMember;
        W<FutureMultiAssignableGroup> groups;
        W<FutureMultiAssignableGroup> groups2;
        int i;
        FutureMultiAssignableGroup futureMultiAssignableGroup;
        FutureMultiAssignableGroup futureMultiAssignableGroup2;
        io.realm.internal.o oVar = map.get(futureMultiAssignResponse);
        if (oVar != null) {
            return (FutureMultiAssignResponse) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(FutureMultiAssignResponse.class), set);
        osObjectBuilder.n1(aVar.e, futureMultiAssignResponse.getTicketNo());
        jp_tokyodisneyresort_portalapp_domain_apis_responses_FutureMultiAssignResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_futuremultiassignresponserealmproxyMn = mn(m, osObjectBuilder.o1());
        map.put(futureMultiAssignResponse, jp_tokyodisneyresort_portalapp_domain_apis_responses_futuremultiassignresponserealmproxyMn);
        FutureMultiAssignUser user = futureMultiAssignResponse.getUser();
        if (user != null) {
            FutureMultiAssignUser futureMultiAssignUser = (FutureMultiAssignUser) map.get(user);
            if (futureMultiAssignUser != null) {
                jp_tokyodisneyresort_portalapp_domain_apis_responses_futuremultiassignresponserealmproxyMn.Dg(futureMultiAssignUser);
            } else {
                m2 = m;
                z2 = z;
                Map map3 = map;
                set2 = set;
                jp_tokyodisneyresort_portalapp_domain_apis_responses_futuremultiassignresponserealmproxyMn.Dg(jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignUserRealmProxy.gn(m2, (jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignUserRealmProxy.a) m.Y().h(FutureMultiAssignUser.class), user, z2, map3, set2));
                map2 = map3;
            }
            assignedMember = futureMultiAssignResponse.getAssignedMember();
            if (assignedMember == null) {
                jp_tokyodisneyresort_portalapp_domain_apis_responses_futuremultiassignresponserealmproxyMn.fg(null);
            } else {
                futureMultiAssignedMember = (FutureMultiAssignedMember) map2.get(assignedMember);
                if (futureMultiAssignedMember != null) {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_futuremultiassignresponserealmproxyMn.fg(futureMultiAssignedMember);
                } else {
                    jp_tokyodisneyresort_portalapp_domain_apis_responses_futuremultiassignresponserealmproxyMn.fg(jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignedMemberRealmProxy.gn(m2, (jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignedMemberRealmProxy.a) m2.Y().h(FutureMultiAssignedMember.class), assignedMember, z2, map2, set2));
                }
            }
            groups = futureMultiAssignResponse.getGroups();
            if (groups != null) {
                groups2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_futuremultiassignresponserealmproxyMn.getGroups();
                groups2.clear();
                for (i = 0; i < groups.size(); i++) {
                    futureMultiAssignableGroup = groups.get(i);
                    futureMultiAssignableGroup2 = (FutureMultiAssignableGroup) map2.get(futureMultiAssignableGroup);
                    if (futureMultiAssignableGroup2 != null) {
                        groups2.add(futureMultiAssignableGroup2);
                    } else {
                        groups2.add(jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignableGroupRealmProxy.cn(m2, (jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignableGroupRealmProxy.a) m2.Y().h(FutureMultiAssignableGroup.class), futureMultiAssignableGroup, z2, map2, set2));
                    }
                }
            }
            return jp_tokyodisneyresort_portalapp_domain_apis_responses_futuremultiassignresponserealmproxyMn;
        }
        jp_tokyodisneyresort_portalapp_domain_apis_responses_futuremultiassignresponserealmproxyMn.Dg(null);
        m2 = m;
        z2 = z;
        map2 = map;
        set2 = set;
        assignedMember = futureMultiAssignResponse.getAssignedMember();
        if (assignedMember == null) {
            jp_tokyodisneyresort_portalapp_domain_apis_responses_futuremultiassignresponserealmproxyMn.fg(null);
        } else {
            futureMultiAssignedMember = (FutureMultiAssignedMember) map2.get(assignedMember);
            if (futureMultiAssignedMember != null) {
                jp_tokyodisneyresort_portalapp_domain_apis_responses_futuremultiassignresponserealmproxyMn.fg(futureMultiAssignedMember);
            } else {
                jp_tokyodisneyresort_portalapp_domain_apis_responses_futuremultiassignresponserealmproxyMn.fg(jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignedMemberRealmProxy.gn(m2, (jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignedMemberRealmProxy.a) m2.Y().h(FutureMultiAssignedMember.class), assignedMember, z2, map2, set2));
            }
        }
        groups = futureMultiAssignResponse.getGroups();
        if (groups != null) {
            groups2 = jp_tokyodisneyresort_portalapp_domain_apis_responses_futuremultiassignresponserealmproxyMn.getGroups();
            groups2.clear();
            while (i < groups.size()) {
                futureMultiAssignableGroup = groups.get(i);
                futureMultiAssignableGroup2 = (FutureMultiAssignableGroup) map2.get(futureMultiAssignableGroup);
                if (futureMultiAssignableGroup2 != null) {
                    groups2.add(futureMultiAssignableGroup2);
                } else {
                    groups2.add(jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignableGroupRealmProxy.cn(m2, (jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignableGroupRealmProxy.a) m2.Y().h(FutureMultiAssignableGroup.class), futureMultiAssignableGroup, z2, map2, set2));
                }
            }
        }
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_futuremultiassignresponserealmproxyMn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static FutureMultiAssignResponse dn(M m, a aVar, FutureMultiAssignResponse futureMultiAssignResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((futureMultiAssignResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(futureMultiAssignResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) futureMultiAssignResponse;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return futureMultiAssignResponse;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(futureMultiAssignResponse);
        return z2 != null ? (FutureMultiAssignResponse) z2 : cn(m, aVar, futureMultiAssignResponse, z, map, set);
    }

    public static a en(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static FutureMultiAssignResponse fn(FutureMultiAssignResponse futureMultiAssignResponse, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        FutureMultiAssignResponse futureMultiAssignResponse2;
        if (i > i2 || futureMultiAssignResponse == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(futureMultiAssignResponse);
        if (aVar == null) {
            futureMultiAssignResponse2 = new FutureMultiAssignResponse();
            map.put(futureMultiAssignResponse, new io.realm.internal.o.a<>(i, futureMultiAssignResponse2));
        } else {
            if (i >= aVar.a) {
                return (FutureMultiAssignResponse) aVar.b;
            }
            FutureMultiAssignResponse futureMultiAssignResponse3 = (FutureMultiAssignResponse) aVar.b;
            aVar.a = i;
            futureMultiAssignResponse2 = futureMultiAssignResponse3;
        }
        futureMultiAssignResponse2.H(futureMultiAssignResponse.getTicketNo());
        int i3 = i + 1;
        futureMultiAssignResponse2.Dg(jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignUserRealmProxy.in(futureMultiAssignResponse.getUser(), i3, i2, map));
        futureMultiAssignResponse2.fg(jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignedMemberRealmProxy.in(futureMultiAssignResponse.getAssignedMember(), i3, i2, map));
        if (i == i2) {
            futureMultiAssignResponse2.K3(null);
            return futureMultiAssignResponse2;
        }
        W<FutureMultiAssignableGroup> groups = futureMultiAssignResponse.getGroups();
        W<FutureMultiAssignableGroup> w = new W<>();
        futureMultiAssignResponse2.K3(w);
        int size = groups.size();
        for (int i4 = 0; i4 < size; i4++) {
            w.add(jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignableGroupRealmProxy.en(groups.get(i4), i3, i2, map));
        }
        return futureMultiAssignResponse2;
    }

    private static OsObjectSchemaInfo gn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "FutureMultiAssignResponse", false, 4, 0);
        bVar.b("", "ticketNo", RealmFieldType.STRING, false, false, true);
        RealmFieldType realmFieldType = RealmFieldType.OBJECT;
        bVar.a("", "user", realmFieldType, "FutureMultiAssignUser");
        bVar.a("", "assignedMember", realmFieldType, "FutureMultiAssignedMember");
        bVar.a("", "groups", RealmFieldType.LIST, "FutureMultiAssignableGroup");
        return bVar.d();
    }

    public static OsObjectSchemaInfo hn() {
        return h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long in(M m, FutureMultiAssignResponse futureMultiAssignResponse, Map<Z, Long> map) {
        if ((futureMultiAssignResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(futureMultiAssignResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) futureMultiAssignResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(FutureMultiAssignResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FutureMultiAssignResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(futureMultiAssignResponse, Long.valueOf(jCreateRow));
        String ticketNo = futureMultiAssignResponse.getTicketNo();
        if (ticketNo != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, ticketNo, false);
        }
        FutureMultiAssignUser user = futureMultiAssignResponse.getUser();
        if (user != null) {
            Long lValueOf = map.get(user);
            if (lValueOf == null) {
                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignUserRealmProxy.ln(m, user, map));
            }
            Table.nativeSetLink(nativePtr, aVar.f, jCreateRow, lValueOf.longValue(), false);
        }
        FutureMultiAssignedMember assignedMember = futureMultiAssignResponse.getAssignedMember();
        if (assignedMember != null) {
            Long lValueOf2 = map.get(assignedMember);
            if (lValueOf2 == null) {
                lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignedMemberRealmProxy.ln(m, assignedMember, map));
            }
            Table.nativeSetLink(nativePtr, aVar.g, jCreateRow, lValueOf2.longValue(), false);
        }
        W<FutureMultiAssignableGroup> groups = futureMultiAssignResponse.getGroups();
        if (groups != null) {
            OsList osList = new OsList(tableN1.v(jCreateRow), aVar.h);
            for (FutureMultiAssignableGroup futureMultiAssignableGroup : groups) {
                Long lValueOf3 = map.get(futureMultiAssignableGroup);
                if (lValueOf3 == null) {
                    lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignableGroupRealmProxy.hn(m, futureMultiAssignableGroup, map));
                }
                osList.k(lValueOf3.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void jn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(FutureMultiAssignResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FutureMultiAssignResponse.class);
        while (it.hasNext()) {
            FutureMultiAssignResponse futureMultiAssignResponse = (FutureMultiAssignResponse) it.next();
            if (!map.containsKey(futureMultiAssignResponse)) {
                if ((futureMultiAssignResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(futureMultiAssignResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) futureMultiAssignResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(futureMultiAssignResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(futureMultiAssignResponse, Long.valueOf(jCreateRow));
                String ticketNo = futureMultiAssignResponse.getTicketNo();
                if (ticketNo != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, ticketNo, false);
                }
                FutureMultiAssignUser user = futureMultiAssignResponse.getUser();
                if (user != null) {
                    Long lValueOf = map.get(user);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignUserRealmProxy.ln(m, user, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.f, jCreateRow, lValueOf.longValue(), false);
                }
                FutureMultiAssignedMember assignedMember = futureMultiAssignResponse.getAssignedMember();
                if (assignedMember != null) {
                    Long lValueOf2 = map.get(assignedMember);
                    if (lValueOf2 == null) {
                        lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignedMemberRealmProxy.ln(m, assignedMember, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.g, jCreateRow, lValueOf2.longValue(), false);
                }
                W<FutureMultiAssignableGroup> groups = futureMultiAssignResponse.getGroups();
                if (groups != null) {
                    OsList osList = new OsList(tableN1.v(jCreateRow), aVar.h);
                    for (FutureMultiAssignableGroup futureMultiAssignableGroup : groups) {
                        Long lValueOf3 = map.get(futureMultiAssignableGroup);
                        if (lValueOf3 == null) {
                            lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignableGroupRealmProxy.hn(m, futureMultiAssignableGroup, map));
                        }
                        osList.k(lValueOf3.longValue());
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long kn(M m, FutureMultiAssignResponse futureMultiAssignResponse, Map<Z, Long> map) {
        if ((futureMultiAssignResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(futureMultiAssignResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) futureMultiAssignResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(FutureMultiAssignResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FutureMultiAssignResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(futureMultiAssignResponse, Long.valueOf(jCreateRow));
        String ticketNo = futureMultiAssignResponse.getTicketNo();
        if (ticketNo != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, ticketNo, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        FutureMultiAssignUser user = futureMultiAssignResponse.getUser();
        if (user != null) {
            Long lValueOf = map.get(user);
            if (lValueOf == null) {
                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignUserRealmProxy.nn(m, user, map));
            }
            Table.nativeSetLink(nativePtr, aVar.f, jCreateRow, lValueOf.longValue(), false);
        } else {
            Table.nativeNullifyLink(nativePtr, aVar.f, jCreateRow);
        }
        FutureMultiAssignedMember assignedMember = futureMultiAssignResponse.getAssignedMember();
        if (assignedMember != null) {
            Long lValueOf2 = map.get(assignedMember);
            if (lValueOf2 == null) {
                lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignedMemberRealmProxy.nn(m, assignedMember, map));
            }
            Table.nativeSetLink(nativePtr, aVar.g, jCreateRow, lValueOf2.longValue(), false);
        } else {
            Table.nativeNullifyLink(nativePtr, aVar.g, jCreateRow);
        }
        OsList osList = new OsList(tableN1.v(jCreateRow), aVar.h);
        W<FutureMultiAssignableGroup> groups = futureMultiAssignResponse.getGroups();
        if (groups == null || groups.size() != osList.Y()) {
            osList.K();
            if (groups != null) {
                for (FutureMultiAssignableGroup futureMultiAssignableGroup : groups) {
                    Long lValueOf3 = map.get(futureMultiAssignableGroup);
                    if (lValueOf3 == null) {
                        lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignableGroupRealmProxy.jn(m, futureMultiAssignableGroup, map));
                    }
                    osList.k(lValueOf3.longValue());
                }
            }
        } else {
            int size = groups.size();
            for (int i = 0; i < size; i++) {
                FutureMultiAssignableGroup futureMultiAssignableGroup2 = groups.get(i);
                Long lValueOf4 = map.get(futureMultiAssignableGroup2);
                if (lValueOf4 == null) {
                    lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignableGroupRealmProxy.jn(m, futureMultiAssignableGroup2, map));
                }
                osList.V(i, lValueOf4.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void ln(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(FutureMultiAssignResponse.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FutureMultiAssignResponse.class);
        while (it.hasNext()) {
            FutureMultiAssignResponse futureMultiAssignResponse = (FutureMultiAssignResponse) it.next();
            if (!map.containsKey(futureMultiAssignResponse)) {
                if ((futureMultiAssignResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(futureMultiAssignResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) futureMultiAssignResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(futureMultiAssignResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(futureMultiAssignResponse, Long.valueOf(jCreateRow));
                String ticketNo = futureMultiAssignResponse.getTicketNo();
                if (ticketNo != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, ticketNo, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                FutureMultiAssignUser user = futureMultiAssignResponse.getUser();
                if (user != null) {
                    Long lValueOf = map.get(user);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignUserRealmProxy.nn(m, user, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.f, jCreateRow, lValueOf.longValue(), false);
                } else {
                    Table.nativeNullifyLink(nativePtr, aVar.f, jCreateRow);
                }
                FutureMultiAssignedMember assignedMember = futureMultiAssignResponse.getAssignedMember();
                if (assignedMember != null) {
                    Long lValueOf2 = map.get(assignedMember);
                    if (lValueOf2 == null) {
                        lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignedMemberRealmProxy.nn(m, assignedMember, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.g, jCreateRow, lValueOf2.longValue(), false);
                } else {
                    Table.nativeNullifyLink(nativePtr, aVar.g, jCreateRow);
                }
                OsList osList = new OsList(tableN1.v(jCreateRow), aVar.h);
                W<FutureMultiAssignableGroup> groups = futureMultiAssignResponse.getGroups();
                if (groups == null || groups.size() != osList.Y()) {
                    osList.K();
                    if (groups != null) {
                        for (FutureMultiAssignableGroup futureMultiAssignableGroup : groups) {
                            Long lValueOf3 = map.get(futureMultiAssignableGroup);
                            if (lValueOf3 == null) {
                                lValueOf3 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignableGroupRealmProxy.jn(m, futureMultiAssignableGroup, map));
                            }
                            osList.k(lValueOf3.longValue());
                        }
                    }
                } else {
                    int size = groups.size();
                    for (int i = 0; i < size; i++) {
                        FutureMultiAssignableGroup futureMultiAssignableGroup2 = groups.get(i);
                        Long lValueOf4 = map.get(futureMultiAssignableGroup2);
                        if (lValueOf4 == null) {
                            lValueOf4 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_FutureMultiAssignableGroupRealmProxy.jn(m, futureMultiAssignableGroup2, map));
                        }
                        osList.V(i, lValueOf4.longValue());
                    }
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_apis_responses_FutureMultiAssignResponseRealmProxy mn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(FutureMultiAssignResponse.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_apis_responses_FutureMultiAssignResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_futuremultiassignresponserealmproxy = new jp_tokyodisneyresort_portalapp_domain_apis_responses_FutureMultiAssignResponseRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_futuremultiassignresponserealmproxy;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FutureMultiAssignResponse, io.realm.A0
    public void Dg(FutureMultiAssignUser futureMultiAssignUser) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.f.e();
        if (!this.f.g()) {
            this.f.e().i();
            if (futureMultiAssignUser == 0) {
                this.f.f().J(this.e.f);
                return;
            } else {
                this.f.b(futureMultiAssignUser);
                this.f.f().i(this.e.f, ((io.realm.internal.o) futureMultiAssignUser).wd().f().T());
                return;
            }
        }
        if (this.f.c()) {
            if (this.f.d().contains("user")) {
                abstractC1490c0 = futureMultiAssignUser;
                return;
            }
            if (futureMultiAssignUser != 0) {
                boolean zWm = AbstractC1490c0.Wm(futureMultiAssignUser);
                abstractC1490c0 = futureMultiAssignUser;
                if (!zWm) {
                    abstractC1490c0 = (FutureMultiAssignUser) m.Z0(futureMultiAssignUser, new EnumC1610u[0]);
                }
            }
            io.realm.internal.q qVarF = this.f.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.e.f);
            } else {
                this.f.b(abstractC1490c0);
                qVarF.b().L(this.e.f, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FutureMultiAssignResponse, io.realm.A0
    public void H(String str) {
        if (!this.f.g()) {
            this.f.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'ticketNo' to null.");
            }
            this.f.f().a(this.e.e, str);
            return;
        }
        if (this.f.c()) {
            io.realm.internal.q qVarF = this.f.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'ticketNo' to null.");
            }
            qVarF.b().O(this.e.e, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FutureMultiAssignResponse, io.realm.A0
    /* JADX INFO: renamed from: H7 */
    public FutureMultiAssignUser getUser() {
        this.f.e().i();
        if (this.f.f().N(this.e.f)) {
            return null;
        }
        return (FutureMultiAssignUser) this.f.e().Q(FutureMultiAssignUser.class, this.f.f().q(this.e.f), false, Collections.EMPTY_LIST);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FutureMultiAssignResponse, io.realm.A0
    /* JADX INFO: renamed from: K */
    public String getTicketNo() {
        this.f.e().i();
        return this.f.f().O(this.e.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FutureMultiAssignResponse, io.realm.A0
    public void K3(W<FutureMultiAssignableGroup> w) {
        int i = 0;
        if (this.f.g()) {
            if (!this.f.c() || this.f.d().contains("groups")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.f.e();
                W<FutureMultiAssignableGroup> w2 = new W<>();
                for (FutureMultiAssignableGroup futureMultiAssignableGroup : w) {
                    if (futureMultiAssignableGroup == null || AbstractC1490c0.Wm(futureMultiAssignableGroup)) {
                        w2.add(futureMultiAssignableGroup);
                    } else {
                        w2.add((FutureMultiAssignableGroup) m.Z0(futureMultiAssignableGroup, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.f.e().i();
        OsList osListG = this.f.f().G(this.e.h);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (FutureMultiAssignableGroup) w.get(i);
                this.f.b(z);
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
            Z z2 = (FutureMultiAssignableGroup) w.get(i);
            this.f.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.f != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.e = (a) dVar.c();
        J<FutureMultiAssignResponse> j = new J<>(this);
        this.f = j;
        j.m(dVar.e());
        this.f.n(dVar.f());
        this.f.j(dVar.b());
        this.f.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FutureMultiAssignResponse, io.realm.A0
    /* JADX INFO: renamed from: a9 */
    public FutureMultiAssignedMember getAssignedMember() {
        this.f.e().i();
        if (this.f.f().N(this.e.g)) {
            return null;
        }
        return (FutureMultiAssignedMember) this.f.e().Q(FutureMultiAssignedMember.class, this.f.f().q(this.e.g), false, Collections.EMPTY_LIST);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FutureMultiAssignResponse, io.realm.A0
    /* JADX INFO: renamed from: d4 */
    public W<FutureMultiAssignableGroup> getGroups() {
        this.f.e().i();
        W<FutureMultiAssignableGroup> w = this.g;
        if (w != null) {
            return w;
        }
        W<FutureMultiAssignableGroup> w2 = new W<>(FutureMultiAssignableGroup.class, this.f.f().G(this.e.h), this.f.e());
        this.g = w2;
        return w2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.FutureMultiAssignResponse, io.realm.A0
    public void fg(FutureMultiAssignedMember futureMultiAssignedMember) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.f.e();
        if (!this.f.g()) {
            this.f.e().i();
            if (futureMultiAssignedMember == 0) {
                this.f.f().J(this.e.g);
                return;
            } else {
                this.f.b(futureMultiAssignedMember);
                this.f.f().i(this.e.g, ((io.realm.internal.o) futureMultiAssignedMember).wd().f().T());
                return;
            }
        }
        if (this.f.c()) {
            if (this.f.d().contains("assignedMember")) {
                abstractC1490c0 = futureMultiAssignedMember;
                return;
            }
            if (futureMultiAssignedMember != 0) {
                boolean zWm = AbstractC1490c0.Wm(futureMultiAssignedMember);
                abstractC1490c0 = futureMultiAssignedMember;
                if (!zWm) {
                    abstractC1490c0 = (FutureMultiAssignedMember) m.Z0(futureMultiAssignedMember, new EnumC1610u[0]);
                }
            }
            io.realm.internal.q qVarF = this.f.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.e.g);
            } else {
                this.f.b(abstractC1490c0);
                qVarF.b().L(this.e.g, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.f;
    }
}

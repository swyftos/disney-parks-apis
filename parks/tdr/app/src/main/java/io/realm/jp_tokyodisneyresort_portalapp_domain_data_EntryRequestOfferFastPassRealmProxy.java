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
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferFastPass;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferFastPassRealmProxy extends EntryRequestOfferFastPass implements io.realm.internal.o, S1 {
    private static final OsObjectSchemaInfo e = en();
    private a b;
    private J<EntryRequestOfferFastPass> c;
    private W<RealmString> d;

    static final class a extends io.realm.internal.c {
        long e;

        a(OsSchemaInfo osSchemaInfo) {
            super(1);
            this.e = a("entitlementIdList", "entitlementIdList", osSchemaInfo.b("EntryRequestOfferFastPass"));
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            ((a) cVar2).e = ((a) cVar).e;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferFastPassRealmProxy() {
        this.c.k();
    }

    public static EntryRequestOfferFastPass an(M m, a aVar, EntryRequestOfferFastPass entryRequestOfferFastPass, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        boolean z2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        Z z3 = (io.realm.internal.o) map.get(entryRequestOfferFastPass);
        if (z3 != null) {
            return (EntryRequestOfferFastPass) z3;
        }
        jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferFastPassRealmProxy jp_tokyodisneyresort_portalapp_domain_data_entryrequestofferfastpassrealmproxyKn = kn(m, new OsObjectBuilder(m.n1(EntryRequestOfferFastPass.class), set).o1());
        map.put(entryRequestOfferFastPass, jp_tokyodisneyresort_portalapp_domain_data_entryrequestofferfastpassrealmproxyKn);
        W<RealmString> entitlementIdList = entryRequestOfferFastPass.getEntitlementIdList();
        if (entitlementIdList != null) {
            W<RealmString> entitlementIdList2 = jp_tokyodisneyresort_portalapp_domain_data_entryrequestofferfastpassrealmproxyKn.getEntitlementIdList();
            entitlementIdList2.clear();
            int i = 0;
            while (i < entitlementIdList.size()) {
                RealmString realmString = entitlementIdList.get(i);
                RealmString realmString2 = (RealmString) map.get(realmString);
                if (realmString2 != null) {
                    entitlementIdList2.add(realmString2);
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                } else {
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                    entitlementIdList2.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.a) m.Y().h(RealmString.class), realmString, z2, map2, set2));
                }
                i++;
                m = m2;
                z = z2;
                map = map2;
                set = set2;
            }
        }
        return jp_tokyodisneyresort_portalapp_domain_data_entryrequestofferfastpassrealmproxyKn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static EntryRequestOfferFastPass bn(M m, a aVar, EntryRequestOfferFastPass entryRequestOfferFastPass, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((entryRequestOfferFastPass instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entryRequestOfferFastPass)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entryRequestOfferFastPass;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return entryRequestOfferFastPass;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(entryRequestOfferFastPass);
        return z2 != null ? (EntryRequestOfferFastPass) z2 : an(m, aVar, entryRequestOfferFastPass, z, map, set);
    }

    public static a cn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static EntryRequestOfferFastPass dn(EntryRequestOfferFastPass entryRequestOfferFastPass, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        EntryRequestOfferFastPass entryRequestOfferFastPass2;
        if (i > i2 || entryRequestOfferFastPass == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(entryRequestOfferFastPass);
        if (aVar == null) {
            entryRequestOfferFastPass2 = new EntryRequestOfferFastPass();
            map.put(entryRequestOfferFastPass, new io.realm.internal.o.a<>(i, entryRequestOfferFastPass2));
        } else {
            if (i >= aVar.a) {
                return (EntryRequestOfferFastPass) aVar.b;
            }
            EntryRequestOfferFastPass entryRequestOfferFastPass3 = (EntryRequestOfferFastPass) aVar.b;
            aVar.a = i;
            entryRequestOfferFastPass2 = entryRequestOfferFastPass3;
        }
        if (i == i2) {
            entryRequestOfferFastPass2.ve(null);
            return entryRequestOfferFastPass2;
        }
        W<RealmString> entitlementIdList = entryRequestOfferFastPass.getEntitlementIdList();
        W<RealmString> w = new W<>();
        entryRequestOfferFastPass2.ve(w);
        int i3 = i + 1;
        int size = entitlementIdList.size();
        for (int i4 = 0; i4 < size; i4++) {
            w.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.dn(entitlementIdList.get(i4), i3, i2, map));
        }
        return entryRequestOfferFastPass2;
    }

    private static OsObjectSchemaInfo en() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "EntryRequestOfferFastPass", false, 1, 0);
        bVar.a("", "entitlementIdList", RealmFieldType.LIST, "RealmString");
        return bVar.d();
    }

    public static OsObjectSchemaInfo fn() {
        return e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long gn(M m, EntryRequestOfferFastPass entryRequestOfferFastPass, Map<Z, Long> map) {
        if ((entryRequestOfferFastPass instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entryRequestOfferFastPass)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entryRequestOfferFastPass;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(EntryRequestOfferFastPass.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntryRequestOfferFastPass.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(entryRequestOfferFastPass, Long.valueOf(jCreateRow));
        W<RealmString> entitlementIdList = entryRequestOfferFastPass.getEntitlementIdList();
        if (entitlementIdList != null) {
            OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
            for (RealmString realmString : entitlementIdList) {
                Long lValueOf = map.get(realmString);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.gn(m, realmString, map));
                }
                osList.k(lValueOf.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void hn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(EntryRequestOfferFastPass.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntryRequestOfferFastPass.class);
        while (it.hasNext()) {
            EntryRequestOfferFastPass entryRequestOfferFastPass = (EntryRequestOfferFastPass) it.next();
            if (!map.containsKey(entryRequestOfferFastPass)) {
                if ((entryRequestOfferFastPass instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entryRequestOfferFastPass)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) entryRequestOfferFastPass;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(entryRequestOfferFastPass, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(entryRequestOfferFastPass, Long.valueOf(jCreateRow));
                W<RealmString> entitlementIdList = entryRequestOfferFastPass.getEntitlementIdList();
                if (entitlementIdList != null) {
                    OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
                    for (RealmString realmString : entitlementIdList) {
                        Long lValueOf = map.get(realmString);
                        if (lValueOf == null) {
                            lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.gn(m, realmString, map));
                        }
                        osList.k(lValueOf.longValue());
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long in(M m, EntryRequestOfferFastPass entryRequestOfferFastPass, Map<Z, Long> map) {
        if ((entryRequestOfferFastPass instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entryRequestOfferFastPass)) {
            io.realm.internal.o oVar = (io.realm.internal.o) entryRequestOfferFastPass;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(EntryRequestOfferFastPass.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntryRequestOfferFastPass.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(entryRequestOfferFastPass, Long.valueOf(jCreateRow));
        OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
        W<RealmString> entitlementIdList = entryRequestOfferFastPass.getEntitlementIdList();
        if (entitlementIdList == null || entitlementIdList.size() != osList.Y()) {
            osList.K();
            if (entitlementIdList != null) {
                for (RealmString realmString : entitlementIdList) {
                    Long lValueOf = map.get(realmString);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString, map));
                    }
                    osList.k(lValueOf.longValue());
                }
            }
        } else {
            int size = entitlementIdList.size();
            for (int i = 0; i < size; i++) {
                RealmString realmString2 = entitlementIdList.get(i);
                Long lValueOf2 = map.get(realmString2);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString2, map));
                }
                osList.V(i, lValueOf2.longValue());
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void jn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(EntryRequestOfferFastPass.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(EntryRequestOfferFastPass.class);
        while (it.hasNext()) {
            EntryRequestOfferFastPass entryRequestOfferFastPass = (EntryRequestOfferFastPass) it.next();
            if (!map.containsKey(entryRequestOfferFastPass)) {
                if ((entryRequestOfferFastPass instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(entryRequestOfferFastPass)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) entryRequestOfferFastPass;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(entryRequestOfferFastPass, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(entryRequestOfferFastPass, Long.valueOf(jCreateRow));
                OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
                W<RealmString> entitlementIdList = entryRequestOfferFastPass.getEntitlementIdList();
                if (entitlementIdList == null || entitlementIdList.size() != osList.Y()) {
                    osList.K();
                    if (entitlementIdList != null) {
                        for (RealmString realmString : entitlementIdList) {
                            Long lValueOf = map.get(realmString);
                            if (lValueOf == null) {
                                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString, map));
                            }
                            osList.k(lValueOf.longValue());
                        }
                    }
                } else {
                    int size = entitlementIdList.size();
                    for (int i = 0; i < size; i++) {
                        RealmString realmString2 = entitlementIdList.get(i);
                        Long lValueOf2 = map.get(realmString2);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString2, map));
                        }
                        osList.V(i, lValueOf2.longValue());
                    }
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferFastPassRealmProxy kn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(EntryRequestOfferFastPass.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferFastPassRealmProxy jp_tokyodisneyresort_portalapp_domain_data_entryrequestofferfastpassrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_EntryRequestOfferFastPassRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_entryrequestofferfastpassrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferFastPass, io.realm.S1
    /* JADX INFO: renamed from: Fl */
    public W<RealmString> getEntitlementIdList() {
        this.c.e().i();
        W<RealmString> w = this.d;
        if (w != null) {
            return w;
        }
        W<RealmString> w2 = new W<>(RealmString.class, this.c.f().G(this.b.e), this.c.e());
        this.d = w2;
        return w2;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.c != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.b = (a) dVar.c();
        J<EntryRequestOfferFastPass> j = new J<>(this);
        this.c = j;
        j.m(dVar.e());
        this.c.n(dVar.f());
        this.c.j(dVar.b());
        this.c.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferFastPass, io.realm.S1
    public void ve(W<RealmString> w) {
        int i = 0;
        if (this.c.g()) {
            if (!this.c.c() || this.c.d().contains("entitlementIdList")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.c.e();
                W<RealmString> w2 = new W<>();
                for (RealmString realmString : w) {
                    if (realmString == null || AbstractC1490c0.Wm(realmString)) {
                        w2.add(realmString);
                    } else {
                        w2.add((RealmString) m.Z0(realmString, new EnumC1610u[0]));
                    }
                }
                w = w2;
            }
        }
        this.c.e().i();
        OsList osListG = this.c.f().G(this.b.e);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (RealmString) w.get(i);
                this.c.b(z);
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
            Z z2 = (RealmString) w.get(i);
            this.c.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.c;
    }
}

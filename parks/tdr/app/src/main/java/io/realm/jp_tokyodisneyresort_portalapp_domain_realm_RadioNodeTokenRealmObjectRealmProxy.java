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
import jp.tokyodisneyresort.portalapp.domain.realm.RadioNodeTokenRealmObject;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_realm_RadioNodeTokenRealmObjectRealmProxy extends RadioNodeTokenRealmObject implements io.realm.internal.o, I4 {
    private static final OsObjectSchemaInfo g = jn();
    private a d;
    private J<RadioNodeTokenRealmObject> e;
    private W<RealmString> f;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;

        a(OsSchemaInfo osSchemaInfo) {
            super(3);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("RadioNodeTokenRealmObject");
            this.e = a("bleIdentifierRealmList", "bleIdentifierRealmList", osObjectSchemaInfoB);
            this.f = a("expirationDateTime", "expirationDateTime", osObjectSchemaInfoB);
            this.g = a("guestOptInPreference", "guestOptInPreference", osObjectSchemaInfoB);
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

    jp_tokyodisneyresort_portalapp_domain_realm_RadioNodeTokenRealmObjectRealmProxy() {
        this.e.k();
    }

    public static RadioNodeTokenRealmObject fn(M m, a aVar, RadioNodeTokenRealmObject radioNodeTokenRealmObject, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        boolean z2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        Z z3 = (io.realm.internal.o) map.get(radioNodeTokenRealmObject);
        if (z3 != null) {
            return (RadioNodeTokenRealmObject) z3;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(RadioNodeTokenRealmObject.class), set);
        osObjectBuilder.d1(aVar.f, radioNodeTokenRealmObject.getExpirationDateTime());
        osObjectBuilder.b1(aVar.g, Boolean.valueOf(radioNodeTokenRealmObject.getGuestOptInPreference()));
        jp_tokyodisneyresort_portalapp_domain_realm_RadioNodeTokenRealmObjectRealmProxy jp_tokyodisneyresort_portalapp_domain_realm_radionodetokenrealmobjectrealmproxyPn = pn(m, osObjectBuilder.o1());
        map.put(radioNodeTokenRealmObject, jp_tokyodisneyresort_portalapp_domain_realm_radionodetokenrealmobjectrealmproxyPn);
        W<RealmString> bleIdentifierRealmList = radioNodeTokenRealmObject.getBleIdentifierRealmList();
        if (bleIdentifierRealmList != null) {
            W<RealmString> bleIdentifierRealmList2 = jp_tokyodisneyresort_portalapp_domain_realm_radionodetokenrealmobjectrealmproxyPn.getBleIdentifierRealmList();
            bleIdentifierRealmList2.clear();
            int i = 0;
            while (i < bleIdentifierRealmList.size()) {
                RealmString realmString = bleIdentifierRealmList.get(i);
                RealmString realmString2 = (RealmString) map.get(realmString);
                if (realmString2 != null) {
                    bleIdentifierRealmList2.add(realmString2);
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                } else {
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                    bleIdentifierRealmList2.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.a) m.Y().h(RealmString.class), realmString, z2, map2, set2));
                }
                i++;
                m = m2;
                z = z2;
                map = map2;
                set = set2;
            }
        }
        return jp_tokyodisneyresort_portalapp_domain_realm_radionodetokenrealmobjectrealmproxyPn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static RadioNodeTokenRealmObject gn(M m, a aVar, RadioNodeTokenRealmObject radioNodeTokenRealmObject, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((radioNodeTokenRealmObject instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(radioNodeTokenRealmObject)) {
            io.realm.internal.o oVar = (io.realm.internal.o) radioNodeTokenRealmObject;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return radioNodeTokenRealmObject;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(radioNodeTokenRealmObject);
        return z2 != null ? (RadioNodeTokenRealmObject) z2 : fn(m, aVar, radioNodeTokenRealmObject, z, map, set);
    }

    public static a hn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static RadioNodeTokenRealmObject in(RadioNodeTokenRealmObject radioNodeTokenRealmObject, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        RadioNodeTokenRealmObject radioNodeTokenRealmObject2;
        if (i > i2 || radioNodeTokenRealmObject == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(radioNodeTokenRealmObject);
        if (aVar == null) {
            radioNodeTokenRealmObject2 = new RadioNodeTokenRealmObject();
            map.put(radioNodeTokenRealmObject, new io.realm.internal.o.a<>(i, radioNodeTokenRealmObject2));
        } else {
            if (i >= aVar.a) {
                return (RadioNodeTokenRealmObject) aVar.b;
            }
            RadioNodeTokenRealmObject radioNodeTokenRealmObject3 = (RadioNodeTokenRealmObject) aVar.b;
            aVar.a = i;
            radioNodeTokenRealmObject2 = radioNodeTokenRealmObject3;
        }
        if (i == i2) {
            radioNodeTokenRealmObject2.Kl(null);
        } else {
            W<RealmString> bleIdentifierRealmList = radioNodeTokenRealmObject.getBleIdentifierRealmList();
            W<RealmString> w = new W<>();
            radioNodeTokenRealmObject2.Kl(w);
            int i3 = i + 1;
            int size = bleIdentifierRealmList.size();
            for (int i4 = 0; i4 < size; i4++) {
                w.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.dn(bleIdentifierRealmList.get(i4), i3, i2, map));
            }
        }
        radioNodeTokenRealmObject2.W9(radioNodeTokenRealmObject.getExpirationDateTime());
        radioNodeTokenRealmObject2.uk(radioNodeTokenRealmObject.getGuestOptInPreference());
        return radioNodeTokenRealmObject2;
    }

    private static OsObjectSchemaInfo jn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "RadioNodeTokenRealmObject", false, 3, 0);
        bVar.a("", "bleIdentifierRealmList", RealmFieldType.LIST, "RealmString");
        bVar.b("", "expirationDateTime", RealmFieldType.DATE, false, false, true);
        bVar.b("", "guestOptInPreference", RealmFieldType.BOOLEAN, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo kn() {
        return g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long ln(M m, RadioNodeTokenRealmObject radioNodeTokenRealmObject, Map<Z, Long> map) {
        if ((radioNodeTokenRealmObject instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(radioNodeTokenRealmObject)) {
            io.realm.internal.o oVar = (io.realm.internal.o) radioNodeTokenRealmObject;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(RadioNodeTokenRealmObject.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RadioNodeTokenRealmObject.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(radioNodeTokenRealmObject, Long.valueOf(jCreateRow));
        W<RealmString> bleIdentifierRealmList = radioNodeTokenRealmObject.getBleIdentifierRealmList();
        if (bleIdentifierRealmList != null) {
            OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
            for (RealmString realmString : bleIdentifierRealmList) {
                Long lValueOf = map.get(realmString);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.gn(m, realmString, map));
                }
                osList.k(lValueOf.longValue());
            }
        }
        Date expirationDateTime = radioNodeTokenRealmObject.getExpirationDateTime();
        if (expirationDateTime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f, jCreateRow, expirationDateTime.getTime(), false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.g, jCreateRow, radioNodeTokenRealmObject.getGuestOptInPreference(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void mn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(RadioNodeTokenRealmObject.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RadioNodeTokenRealmObject.class);
        while (it.hasNext()) {
            RadioNodeTokenRealmObject radioNodeTokenRealmObject = (RadioNodeTokenRealmObject) it.next();
            if (!map.containsKey(radioNodeTokenRealmObject)) {
                if ((radioNodeTokenRealmObject instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(radioNodeTokenRealmObject)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) radioNodeTokenRealmObject;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(radioNodeTokenRealmObject, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(radioNodeTokenRealmObject, Long.valueOf(jCreateRow));
                W<RealmString> bleIdentifierRealmList = radioNodeTokenRealmObject.getBleIdentifierRealmList();
                if (bleIdentifierRealmList != null) {
                    OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
                    for (RealmString realmString : bleIdentifierRealmList) {
                        Long lValueOf = map.get(realmString);
                        if (lValueOf == null) {
                            lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.gn(m, realmString, map));
                        }
                        osList.k(lValueOf.longValue());
                    }
                }
                Date expirationDateTime = radioNodeTokenRealmObject.getExpirationDateTime();
                if (expirationDateTime != null) {
                    Table.nativeSetTimestamp(nativePtr, aVar.f, jCreateRow, expirationDateTime.getTime(), false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.g, jCreateRow, radioNodeTokenRealmObject.getGuestOptInPreference(), false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long nn(M m, RadioNodeTokenRealmObject radioNodeTokenRealmObject, Map<Z, Long> map) {
        if ((radioNodeTokenRealmObject instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(radioNodeTokenRealmObject)) {
            io.realm.internal.o oVar = (io.realm.internal.o) radioNodeTokenRealmObject;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(RadioNodeTokenRealmObject.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RadioNodeTokenRealmObject.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(radioNodeTokenRealmObject, Long.valueOf(jCreateRow));
        OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
        W<RealmString> bleIdentifierRealmList = radioNodeTokenRealmObject.getBleIdentifierRealmList();
        if (bleIdentifierRealmList == null || bleIdentifierRealmList.size() != osList.Y()) {
            osList.K();
            if (bleIdentifierRealmList != null) {
                for (RealmString realmString : bleIdentifierRealmList) {
                    Long lValueOf = map.get(realmString);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString, map));
                    }
                    osList.k(lValueOf.longValue());
                }
            }
        } else {
            int size = bleIdentifierRealmList.size();
            for (int i = 0; i < size; i++) {
                RealmString realmString2 = bleIdentifierRealmList.get(i);
                Long lValueOf2 = map.get(realmString2);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString2, map));
                }
                osList.V(i, lValueOf2.longValue());
            }
        }
        Date expirationDateTime = radioNodeTokenRealmObject.getExpirationDateTime();
        if (expirationDateTime != null) {
            Table.nativeSetTimestamp(nativePtr, aVar.f, jCreateRow, expirationDateTime.getTime(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        Table.nativeSetBoolean(nativePtr, aVar.g, jCreateRow, radioNodeTokenRealmObject.getGuestOptInPreference(), false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void on(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table table;
        long j;
        long j2;
        long j3;
        Table tableN1 = m.n1(RadioNodeTokenRealmObject.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RadioNodeTokenRealmObject.class);
        while (it.hasNext()) {
            RadioNodeTokenRealmObject radioNodeTokenRealmObject = (RadioNodeTokenRealmObject) it.next();
            if (!map.containsKey(radioNodeTokenRealmObject)) {
                if ((radioNodeTokenRealmObject instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(radioNodeTokenRealmObject)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) radioNodeTokenRealmObject;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(radioNodeTokenRealmObject, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(radioNodeTokenRealmObject, Long.valueOf(jCreateRow));
                OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
                W<RealmString> bleIdentifierRealmList = radioNodeTokenRealmObject.getBleIdentifierRealmList();
                if (bleIdentifierRealmList == null || bleIdentifierRealmList.size() != osList.Y()) {
                    table = tableN1;
                    j = nativePtr;
                    j2 = jCreateRow;
                    osList.K();
                    if (bleIdentifierRealmList != null) {
                        for (RealmString realmString : bleIdentifierRealmList) {
                            Long lValueOf = map.get(realmString);
                            if (lValueOf == null) {
                                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString, map));
                            }
                            osList.k(lValueOf.longValue());
                        }
                    }
                } else {
                    int size = bleIdentifierRealmList.size();
                    int i = 0;
                    while (i < size) {
                        RealmString realmString2 = bleIdentifierRealmList.get(i);
                        Long lValueOf2 = map.get(realmString2);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString2, map));
                        }
                        osList.V(i, lValueOf2.longValue());
                        i++;
                        bleIdentifierRealmList = bleIdentifierRealmList;
                        tableN1 = tableN1;
                        nativePtr = nativePtr;
                        jCreateRow = jCreateRow;
                    }
                    table = tableN1;
                    j = nativePtr;
                    j2 = jCreateRow;
                }
                Date expirationDateTime = radioNodeTokenRealmObject.getExpirationDateTime();
                if (expirationDateTime != null) {
                    nativePtr = j;
                    j3 = j2;
                    Table.nativeSetTimestamp(nativePtr, aVar.f, j3, expirationDateTime.getTime(), false);
                } else {
                    nativePtr = j;
                    j3 = j2;
                    Table.nativeSetNull(nativePtr, aVar.f, j3, false);
                }
                Table.nativeSetBoolean(nativePtr, aVar.g, j3, radioNodeTokenRealmObject.getGuestOptInPreference(), false);
                tableN1 = table;
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_realm_RadioNodeTokenRealmObjectRealmProxy pn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(RadioNodeTokenRealmObject.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_realm_RadioNodeTokenRealmObjectRealmProxy jp_tokyodisneyresort_portalapp_domain_realm_radionodetokenrealmobjectrealmproxy = new jp_tokyodisneyresort_portalapp_domain_realm_RadioNodeTokenRealmObjectRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_realm_radionodetokenrealmobjectrealmproxy;
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.e != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.d = (a) dVar.c();
        J<RadioNodeTokenRealmObject> j = new J<>(this);
        this.e = j;
        j.m(dVar.e());
        this.e.n(dVar.f());
        this.e.j(dVar.b());
        this.e.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.RadioNodeTokenRealmObject, io.realm.I4
    public void Kl(W<RealmString> w) {
        int i = 0;
        if (this.e.g()) {
            if (!this.e.c() || this.e.d().contains("bleIdentifierRealmList")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.e.e();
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
        this.e.e().i();
        OsList osListG = this.e.f().G(this.d.e);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (RealmString) w.get(i);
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
            Z z2 = (RealmString) w.get(i);
            this.e.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.RadioNodeTokenRealmObject, io.realm.I4
    /* JADX INFO: renamed from: W6 */
    public W<RealmString> getBleIdentifierRealmList() {
        this.e.e().i();
        W<RealmString> w = this.f;
        if (w != null) {
            return w;
        }
        W<RealmString> w2 = new W<>(RealmString.class, this.e.f().G(this.d.e), this.e.e());
        this.f = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.RadioNodeTokenRealmObject, io.realm.I4
    public void W9(Date date) {
        if (!this.e.g()) {
            this.e.e().i();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'expirationDateTime' to null.");
            }
            this.e.f().t(this.d.f, date);
            return;
        }
        if (this.e.c()) {
            io.realm.internal.q qVarF = this.e.f();
            if (date == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'expirationDateTime' to null.");
            }
            qVarF.b().J(this.d.f, qVarF.T(), date, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.RadioNodeTokenRealmObject, io.realm.I4
    /* JADX INFO: renamed from: Xa */
    public boolean getGuestOptInPreference() {
        this.e.e().i();
        return this.e.f().D(this.d.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.RadioNodeTokenRealmObject, io.realm.I4
    public void uk(boolean z) {
        if (!this.e.g()) {
            this.e.e().i();
            this.e.f().x(this.d.g, z);
        } else if (this.e.c()) {
            io.realm.internal.q qVarF = this.e.f();
            qVarF.b().I(this.d.g, qVarF.T(), z, true);
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.e;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.RadioNodeTokenRealmObject, io.realm.I4
    /* JADX INFO: renamed from: yb */
    public Date getExpirationDateTime() {
        this.e.e().i();
        return this.e.f().H(this.d.f);
    }
}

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
import jp.tokyodisneyresort.portalapp.domain.realm.ETagRealmObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_realm_ETagRealmObjectRealmProxy extends ETagRealmObject implements io.realm.internal.o, C4 {
    private static final OsObjectSchemaInfo f = in();
    private a d;
    private J<ETagRealmObject> e;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;

        a(OsSchemaInfo osSchemaInfo) {
            super(3);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("ETagRealmObject");
            this.e = a("url", "url", osObjectSchemaInfoB);
            this.f = a("eTag", "eTag", osObjectSchemaInfoB);
            this.g = a("language", "language", osObjectSchemaInfoB);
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

    jp_tokyodisneyresort_portalapp_domain_realm_ETagRealmObjectRealmProxy() {
        this.e.k();
    }

    public static ETagRealmObject en(M m, a aVar, ETagRealmObject eTagRealmObject, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(eTagRealmObject);
        if (oVar != null) {
            return (ETagRealmObject) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(ETagRealmObject.class), set);
        osObjectBuilder.n1(aVar.e, eTagRealmObject.getUrl());
        osObjectBuilder.n1(aVar.f, eTagRealmObject.getETag());
        osObjectBuilder.n1(aVar.g, eTagRealmObject.getLanguage());
        jp_tokyodisneyresort_portalapp_domain_realm_ETagRealmObjectRealmProxy jp_tokyodisneyresort_portalapp_domain_realm_etagrealmobjectrealmproxyOn = on(m, osObjectBuilder.o1());
        map.put(eTagRealmObject, jp_tokyodisneyresort_portalapp_domain_realm_etagrealmobjectrealmproxyOn);
        return jp_tokyodisneyresort_portalapp_domain_realm_etagrealmobjectrealmproxyOn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ETagRealmObject fn(M m, a aVar, ETagRealmObject eTagRealmObject, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((eTagRealmObject instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(eTagRealmObject)) {
            io.realm.internal.o oVar = (io.realm.internal.o) eTagRealmObject;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return eTagRealmObject;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(eTagRealmObject);
        return z2 != null ? (ETagRealmObject) z2 : en(m, aVar, eTagRealmObject, z, map, set);
    }

    public static a gn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ETagRealmObject hn(ETagRealmObject eTagRealmObject, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        ETagRealmObject eTagRealmObject2;
        if (i > i2 || eTagRealmObject == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(eTagRealmObject);
        if (aVar == null) {
            eTagRealmObject2 = new ETagRealmObject();
            map.put(eTagRealmObject, new io.realm.internal.o.a<>(i, eTagRealmObject2));
        } else {
            if (i >= aVar.a) {
                return (ETagRealmObject) aVar.b;
            }
            ETagRealmObject eTagRealmObject3 = (ETagRealmObject) aVar.b;
            aVar.a = i;
            eTagRealmObject2 = eTagRealmObject3;
        }
        eTagRealmObject2.u(eTagRealmObject.getUrl());
        eTagRealmObject2.de(eTagRealmObject.getETag());
        eTagRealmObject2.B3(eTagRealmObject.getLanguage());
        return eTagRealmObject2;
    }

    private static OsObjectSchemaInfo in() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "ETagRealmObject", false, 3, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "url", realmFieldType, false, false, true);
        bVar.b("", "eTag", realmFieldType, false, false, true);
        bVar.b("", "language", realmFieldType, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo jn() {
        return f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long kn(M m, ETagRealmObject eTagRealmObject, Map<Z, Long> map) {
        if ((eTagRealmObject instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(eTagRealmObject)) {
            io.realm.internal.o oVar = (io.realm.internal.o) eTagRealmObject;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(ETagRealmObject.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ETagRealmObject.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(eTagRealmObject, Long.valueOf(jCreateRow));
        String url = eTagRealmObject.getUrl();
        if (url != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, url, false);
        }
        String eTag = eTagRealmObject.getETag();
        if (eTag != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, eTag, false);
        }
        String language = eTagRealmObject.getLanguage();
        if (language != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, language, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void ln(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(ETagRealmObject.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ETagRealmObject.class);
        while (it.hasNext()) {
            ETagRealmObject eTagRealmObject = (ETagRealmObject) it.next();
            if (!map.containsKey(eTagRealmObject)) {
                if ((eTagRealmObject instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(eTagRealmObject)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) eTagRealmObject;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(eTagRealmObject, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(eTagRealmObject, Long.valueOf(jCreateRow));
                String url = eTagRealmObject.getUrl();
                if (url != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, url, false);
                }
                String eTag = eTagRealmObject.getETag();
                if (eTag != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, eTag, false);
                }
                String language = eTagRealmObject.getLanguage();
                if (language != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, language, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long mn(M m, ETagRealmObject eTagRealmObject, Map<Z, Long> map) {
        if ((eTagRealmObject instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(eTagRealmObject)) {
            io.realm.internal.o oVar = (io.realm.internal.o) eTagRealmObject;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(ETagRealmObject.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ETagRealmObject.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(eTagRealmObject, Long.valueOf(jCreateRow));
        String url = eTagRealmObject.getUrl();
        if (url != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, url, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        String eTag = eTagRealmObject.getETag();
        if (eTag != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, eTag, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        String language = eTagRealmObject.getLanguage();
        if (language != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, language, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void nn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(ETagRealmObject.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(ETagRealmObject.class);
        while (it.hasNext()) {
            ETagRealmObject eTagRealmObject = (ETagRealmObject) it.next();
            if (!map.containsKey(eTagRealmObject)) {
                if ((eTagRealmObject instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(eTagRealmObject)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) eTagRealmObject;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(eTagRealmObject, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(eTagRealmObject, Long.valueOf(jCreateRow));
                String url = eTagRealmObject.getUrl();
                if (url != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, url, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                String eTag = eTagRealmObject.getETag();
                if (eTag != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, eTag, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                String language = eTagRealmObject.getLanguage();
                if (language != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, language, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_realm_ETagRealmObjectRealmProxy on(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(ETagRealmObject.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_realm_ETagRealmObjectRealmProxy jp_tokyodisneyresort_portalapp_domain_realm_etagrealmobjectrealmproxy = new jp_tokyodisneyresort_portalapp_domain_realm_ETagRealmObjectRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_realm_etagrealmobjectrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.ETagRealmObject, io.realm.C4
    /* JADX INFO: renamed from: A */
    public String getUrl() {
        this.e.e().i();
        return this.e.f().O(this.d.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.ETagRealmObject, io.realm.C4
    public void B3(String str) {
        if (!this.e.g()) {
            this.e.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'language' to null.");
            }
            this.e.f().a(this.d.g, str);
            return;
        }
        if (this.e.c()) {
            io.realm.internal.q qVarF = this.e.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'language' to null.");
            }
            qVarF.b().O(this.d.g, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.ETagRealmObject, io.realm.C4
    /* JADX INFO: renamed from: I3 */
    public String getLanguage() {
        this.e.e().i();
        return this.e.f().O(this.d.g);
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.e != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.d = (a) dVar.c();
        J<ETagRealmObject> j = new J<>(this);
        this.e = j;
        j.m(dVar.e());
        this.e.n(dVar.f());
        this.e.j(dVar.b());
        this.e.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.ETagRealmObject, io.realm.C4
    /* JADX INFO: renamed from: c7 */
    public String getETag() {
        this.e.e().i();
        return this.e.f().O(this.d.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.ETagRealmObject, io.realm.C4
    public void de(String str) {
        if (!this.e.g()) {
            this.e.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'eTag' to null.");
            }
            this.e.f().a(this.d.f, str);
            return;
        }
        if (this.e.c()) {
            io.realm.internal.q qVarF = this.e.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'eTag' to null.");
            }
            qVarF.b().O(this.d.f, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.ETagRealmObject, io.realm.C4
    public void u(String str) {
        if (!this.e.g()) {
            this.e.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'url' to null.");
            }
            this.e.f().a(this.d.e, str);
            return;
        }
        if (this.e.c()) {
            io.realm.internal.q qVarF = this.e.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'url' to null.");
            }
            qVarF.b().O(this.d.e, qVarF.T(), str, true);
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.e;
    }
}

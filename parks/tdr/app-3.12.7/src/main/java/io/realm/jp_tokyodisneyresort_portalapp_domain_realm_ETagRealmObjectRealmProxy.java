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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_realm_ETagRealmObjectRealmProxy extends ETagRealmObject implements io.realm.internal.o, I4 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final OsObjectSchemaInfo f37388f = On();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f37389d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private J<ETagRealmObject> f37390e;

    static final class a extends io.realm.internal.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f37391e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f37392f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        long f37393g;

        a(OsSchemaInfo osSchemaInfo) {
            super(3);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("ETagRealmObject");
            this.f37391e = a("url", "url", osObjectSchemaInfoB);
            this.f37392f = a("eTag", "eTag", osObjectSchemaInfoB);
            this.f37393g = a("language", "language", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.f37391e = aVar.f37391e;
            aVar2.f37392f = aVar.f37392f;
            aVar2.f37393g = aVar.f37393g;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_realm_ETagRealmObjectRealmProxy() {
        this.f37390e.k();
    }

    public static ETagRealmObject Kn(M m10, a aVar, ETagRealmObject eTagRealmObject, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        io.realm.internal.o oVar = map.get(eTagRealmObject);
        if (oVar != null) {
            return (ETagRealmObject) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m10.n1(ETagRealmObject.class), set);
        osObjectBuilder.n1(aVar.f37391e, eTagRealmObject.getUrl());
        osObjectBuilder.n1(aVar.f37392f, eTagRealmObject.getETag());
        osObjectBuilder.n1(aVar.f37393g, eTagRealmObject.getLanguage());
        jp_tokyodisneyresort_portalapp_domain_realm_ETagRealmObjectRealmProxy jp_tokyodisneyresort_portalapp_domain_realm_etagrealmobjectrealmproxyUn = Un(m10, osObjectBuilder.o1());
        map.put(eTagRealmObject, jp_tokyodisneyresort_portalapp_domain_realm_etagrealmobjectrealmproxyUn);
        return jp_tokyodisneyresort_portalapp_domain_realm_etagrealmobjectrealmproxyUn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ETagRealmObject Ln(M m10, a aVar, ETagRealmObject eTagRealmObject, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        if ((eTagRealmObject instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(eTagRealmObject)) {
            io.realm.internal.o oVar = (io.realm.internal.o) eTagRealmObject;
            if (oVar.Kd().e() != null) {
                AbstractC3452a abstractC3452aE = oVar.Kd().e();
                if (abstractC3452aE.f34658b != m10.f34658b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC3452aE.getPath().equals(m10.getPath())) {
                    return eTagRealmObject;
                }
            }
        }
        AbstractC3452a.f34656k.get();
        Z z11 = (io.realm.internal.o) map.get(eTagRealmObject);
        return z11 != null ? (ETagRealmObject) z11 : Kn(m10, aVar, eTagRealmObject, z10, map, set);
    }

    public static a Mn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ETagRealmObject Nn(ETagRealmObject eTagRealmObject, int i10, int i11, Map<Z, io.realm.internal.o.a<Z>> map) {
        ETagRealmObject eTagRealmObject2;
        if (i10 > i11 || eTagRealmObject == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(eTagRealmObject);
        if (aVar == null) {
            eTagRealmObject2 = new ETagRealmObject();
            map.put(eTagRealmObject, new io.realm.internal.o.a<>(i10, eTagRealmObject2));
        } else {
            if (i10 >= aVar.f34852a) {
                return (ETagRealmObject) aVar.f34853b;
            }
            ETagRealmObject eTagRealmObject3 = (ETagRealmObject) aVar.f34853b;
            aVar.f34852a = i10;
            eTagRealmObject2 = eTagRealmObject3;
        }
        eTagRealmObject2.u(eTagRealmObject.getUrl());
        eTagRealmObject2.re(eTagRealmObject.getETag());
        eTagRealmObject2.B3(eTagRealmObject.getLanguage());
        return eTagRealmObject2;
    }

    private static OsObjectSchemaInfo On() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "ETagRealmObject", false, 3, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "url", realmFieldType, false, false, true);
        bVar.b("", "eTag", realmFieldType, false, false, true);
        bVar.b("", "language", realmFieldType, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo Pn() {
        return f37388f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Qn(M m10, ETagRealmObject eTagRealmObject, Map<Z, Long> map) {
        if ((eTagRealmObject instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(eTagRealmObject)) {
            io.realm.internal.o oVar = (io.realm.internal.o) eTagRealmObject;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(ETagRealmObject.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(ETagRealmObject.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(eTagRealmObject, Long.valueOf(jCreateRow));
        String url = eTagRealmObject.getUrl();
        if (url != null) {
            Table.nativeSetString(nativePtr, aVar.f37391e, jCreateRow, url, false);
        }
        String eTag = eTagRealmObject.getETag();
        if (eTag != null) {
            Table.nativeSetString(nativePtr, aVar.f37392f, jCreateRow, eTag, false);
        }
        String language = eTagRealmObject.getLanguage();
        if (language != null) {
            Table.nativeSetString(nativePtr, aVar.f37393g, jCreateRow, language, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Rn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(ETagRealmObject.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(ETagRealmObject.class);
        while (it.hasNext()) {
            ETagRealmObject eTagRealmObject = (ETagRealmObject) it.next();
            if (!map.containsKey(eTagRealmObject)) {
                if ((eTagRealmObject instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(eTagRealmObject)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) eTagRealmObject;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(eTagRealmObject, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(eTagRealmObject, Long.valueOf(jCreateRow));
                String url = eTagRealmObject.getUrl();
                if (url != null) {
                    Table.nativeSetString(nativePtr, aVar.f37391e, jCreateRow, url, false);
                }
                String eTag = eTagRealmObject.getETag();
                if (eTag != null) {
                    Table.nativeSetString(nativePtr, aVar.f37392f, jCreateRow, eTag, false);
                }
                String language = eTagRealmObject.getLanguage();
                if (language != null) {
                    Table.nativeSetString(nativePtr, aVar.f37393g, jCreateRow, language, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Sn(M m10, ETagRealmObject eTagRealmObject, Map<Z, Long> map) {
        if ((eTagRealmObject instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(eTagRealmObject)) {
            io.realm.internal.o oVar = (io.realm.internal.o) eTagRealmObject;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(ETagRealmObject.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(ETagRealmObject.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(eTagRealmObject, Long.valueOf(jCreateRow));
        String url = eTagRealmObject.getUrl();
        if (url != null) {
            Table.nativeSetString(nativePtr, aVar.f37391e, jCreateRow, url, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f37391e, jCreateRow, false);
        }
        String eTag = eTagRealmObject.getETag();
        if (eTag != null) {
            Table.nativeSetString(nativePtr, aVar.f37392f, jCreateRow, eTag, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f37392f, jCreateRow, false);
        }
        String language = eTagRealmObject.getLanguage();
        if (language != null) {
            Table.nativeSetString(nativePtr, aVar.f37393g, jCreateRow, language, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.f37393g, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Tn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(ETagRealmObject.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(ETagRealmObject.class);
        while (it.hasNext()) {
            ETagRealmObject eTagRealmObject = (ETagRealmObject) it.next();
            if (!map.containsKey(eTagRealmObject)) {
                if ((eTagRealmObject instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(eTagRealmObject)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) eTagRealmObject;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(eTagRealmObject, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(eTagRealmObject, Long.valueOf(jCreateRow));
                String url = eTagRealmObject.getUrl();
                if (url != null) {
                    Table.nativeSetString(nativePtr, aVar.f37391e, jCreateRow, url, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f37391e, jCreateRow, false);
                }
                String eTag = eTagRealmObject.getETag();
                if (eTag != null) {
                    Table.nativeSetString(nativePtr, aVar.f37392f, jCreateRow, eTag, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f37392f, jCreateRow, false);
                }
                String language = eTagRealmObject.getLanguage();
                if (language != null) {
                    Table.nativeSetString(nativePtr, aVar.f37393g, jCreateRow, language, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f37393g, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_realm_ETagRealmObjectRealmProxy Un(AbstractC3452a abstractC3452a, io.realm.internal.q qVar) {
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        dVar.g(abstractC3452a, qVar, abstractC3452a.W().h(ETagRealmObject.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_realm_ETagRealmObjectRealmProxy jp_tokyodisneyresort_portalapp_domain_realm_etagrealmobjectrealmproxy = new jp_tokyodisneyresort_portalapp_domain_realm_ETagRealmObjectRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_realm_etagrealmobjectrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.ETagRealmObject, io.realm.I4
    /* JADX INFO: renamed from: A */
    public String getUrl() {
        this.f37390e.e().i();
        return this.f37390e.f().O(this.f37389d.f37391e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.ETagRealmObject, io.realm.I4
    public void B3(String str) {
        if (!this.f37390e.g()) {
            this.f37390e.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'language' to null.");
            }
            this.f37390e.f().a(this.f37389d.f37393g, str);
            return;
        }
        if (this.f37390e.c()) {
            io.realm.internal.q qVarF = this.f37390e.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'language' to null.");
            }
            qVarF.b().O(this.f37389d.f37393g, qVarF.S(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.ETagRealmObject, io.realm.I4
    /* JADX INFO: renamed from: I3 */
    public String getLanguage() {
        this.f37390e.e().i();
        return this.f37390e.f().O(this.f37389d.f37393g);
    }

    @Override // io.realm.internal.o
    public J<?> Kd() {
        return this.f37390e;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.ETagRealmObject, io.realm.I4
    /* JADX INFO: renamed from: d7 */
    public String getETag() {
        this.f37390e.e().i();
        return this.f37390e.f().O(this.f37389d.f37392f);
    }

    @Override // io.realm.internal.o
    public void jj() {
        if (this.f37390e != null) {
            return;
        }
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        this.f37389d = (a) dVar.c();
        J<ETagRealmObject> j10 = new J<>(this);
        this.f37390e = j10;
        j10.m(dVar.e());
        this.f37390e.n(dVar.f());
        this.f37390e.j(dVar.b());
        this.f37390e.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.ETagRealmObject, io.realm.I4
    public void re(String str) {
        if (!this.f37390e.g()) {
            this.f37390e.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'eTag' to null.");
            }
            this.f37390e.f().a(this.f37389d.f37392f, str);
            return;
        }
        if (this.f37390e.c()) {
            io.realm.internal.q qVarF = this.f37390e.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'eTag' to null.");
            }
            qVarF.b().O(this.f37389d.f37392f, qVarF.S(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.ETagRealmObject, io.realm.I4
    public void u(String str) {
        if (!this.f37390e.g()) {
            this.f37390e.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'url' to null.");
            }
            this.f37390e.f().a(this.f37389d.f37391e, str);
            return;
        }
        if (this.f37390e.c()) {
            io.realm.internal.q qVarF = this.f37390e.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'url' to null.");
            }
            qVarF.b().O(this.f37389d.f37391e, qVarF.S(), str, true);
        }
    }
}

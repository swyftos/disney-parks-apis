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
import jp.tokyodisneyresort.portalapp.domain.realm.LastModifiedRealmObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_realm_LastModifiedRealmObjectRealmProxy extends LastModifiedRealmObject implements io.realm.internal.o, J4 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final OsObjectSchemaInfo f37394f = On();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f37395d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private J<LastModifiedRealmObject> f37396e;

    static final class a extends io.realm.internal.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f37397e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f37398f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        long f37399g;

        a(OsSchemaInfo osSchemaInfo) {
            super(3);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("LastModifiedRealmObject");
            this.f37397e = a("url", "url", osObjectSchemaInfoB);
            this.f37398f = a("lastModified", "lastModified", osObjectSchemaInfoB);
            this.f37399g = a("language", "language", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.f37397e = aVar.f37397e;
            aVar2.f37398f = aVar.f37398f;
            aVar2.f37399g = aVar.f37399g;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_realm_LastModifiedRealmObjectRealmProxy() {
        this.f37396e.k();
    }

    public static LastModifiedRealmObject Kn(M m10, a aVar, LastModifiedRealmObject lastModifiedRealmObject, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        io.realm.internal.o oVar = map.get(lastModifiedRealmObject);
        if (oVar != null) {
            return (LastModifiedRealmObject) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m10.n1(LastModifiedRealmObject.class), set);
        osObjectBuilder.n1(aVar.f37397e, lastModifiedRealmObject.getUrl());
        osObjectBuilder.n1(aVar.f37398f, lastModifiedRealmObject.getLastModified());
        osObjectBuilder.n1(aVar.f37399g, lastModifiedRealmObject.getLanguage());
        jp_tokyodisneyresort_portalapp_domain_realm_LastModifiedRealmObjectRealmProxy jp_tokyodisneyresort_portalapp_domain_realm_lastmodifiedrealmobjectrealmproxyUn = Un(m10, osObjectBuilder.o1());
        map.put(lastModifiedRealmObject, jp_tokyodisneyresort_portalapp_domain_realm_lastmodifiedrealmobjectrealmproxyUn);
        return jp_tokyodisneyresort_portalapp_domain_realm_lastmodifiedrealmobjectrealmproxyUn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static LastModifiedRealmObject Ln(M m10, a aVar, LastModifiedRealmObject lastModifiedRealmObject, boolean z10, Map<Z, io.realm.internal.o> map, Set<EnumC3590u> set) {
        if ((lastModifiedRealmObject instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(lastModifiedRealmObject)) {
            io.realm.internal.o oVar = (io.realm.internal.o) lastModifiedRealmObject;
            if (oVar.Kd().e() != null) {
                AbstractC3452a abstractC3452aE = oVar.Kd().e();
                if (abstractC3452aE.f34658b != m10.f34658b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC3452aE.getPath().equals(m10.getPath())) {
                    return lastModifiedRealmObject;
                }
            }
        }
        AbstractC3452a.f34656k.get();
        Z z11 = (io.realm.internal.o) map.get(lastModifiedRealmObject);
        return z11 != null ? (LastModifiedRealmObject) z11 : Kn(m10, aVar, lastModifiedRealmObject, z10, map, set);
    }

    public static a Mn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static LastModifiedRealmObject Nn(LastModifiedRealmObject lastModifiedRealmObject, int i10, int i11, Map<Z, io.realm.internal.o.a<Z>> map) {
        LastModifiedRealmObject lastModifiedRealmObject2;
        if (i10 > i11 || lastModifiedRealmObject == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(lastModifiedRealmObject);
        if (aVar == null) {
            lastModifiedRealmObject2 = new LastModifiedRealmObject();
            map.put(lastModifiedRealmObject, new io.realm.internal.o.a<>(i10, lastModifiedRealmObject2));
        } else {
            if (i10 >= aVar.f34852a) {
                return (LastModifiedRealmObject) aVar.f34853b;
            }
            LastModifiedRealmObject lastModifiedRealmObject3 = (LastModifiedRealmObject) aVar.f34853b;
            aVar.f34852a = i10;
            lastModifiedRealmObject2 = lastModifiedRealmObject3;
        }
        lastModifiedRealmObject2.u(lastModifiedRealmObject.getUrl());
        lastModifiedRealmObject2.dg(lastModifiedRealmObject.getLastModified());
        lastModifiedRealmObject2.B3(lastModifiedRealmObject.getLanguage());
        return lastModifiedRealmObject2;
    }

    private static OsObjectSchemaInfo On() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "LastModifiedRealmObject", false, 3, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "url", realmFieldType, false, false, true);
        bVar.b("", "lastModified", realmFieldType, false, false, true);
        bVar.b("", "language", realmFieldType, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo Pn() {
        return f37394f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Qn(M m10, LastModifiedRealmObject lastModifiedRealmObject, Map<Z, Long> map) {
        if ((lastModifiedRealmObject instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(lastModifiedRealmObject)) {
            io.realm.internal.o oVar = (io.realm.internal.o) lastModifiedRealmObject;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(LastModifiedRealmObject.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(LastModifiedRealmObject.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(lastModifiedRealmObject, Long.valueOf(jCreateRow));
        String url = lastModifiedRealmObject.getUrl();
        if (url != null) {
            Table.nativeSetString(nativePtr, aVar.f37397e, jCreateRow, url, false);
        }
        String lastModified = lastModifiedRealmObject.getLastModified();
        if (lastModified != null) {
            Table.nativeSetString(nativePtr, aVar.f37398f, jCreateRow, lastModified, false);
        }
        String language = lastModifiedRealmObject.getLanguage();
        if (language != null) {
            Table.nativeSetString(nativePtr, aVar.f37399g, jCreateRow, language, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Rn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(LastModifiedRealmObject.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(LastModifiedRealmObject.class);
        while (it.hasNext()) {
            LastModifiedRealmObject lastModifiedRealmObject = (LastModifiedRealmObject) it.next();
            if (!map.containsKey(lastModifiedRealmObject)) {
                if ((lastModifiedRealmObject instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(lastModifiedRealmObject)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) lastModifiedRealmObject;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(lastModifiedRealmObject, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(lastModifiedRealmObject, Long.valueOf(jCreateRow));
                String url = lastModifiedRealmObject.getUrl();
                if (url != null) {
                    Table.nativeSetString(nativePtr, aVar.f37397e, jCreateRow, url, false);
                }
                String lastModified = lastModifiedRealmObject.getLastModified();
                if (lastModified != null) {
                    Table.nativeSetString(nativePtr, aVar.f37398f, jCreateRow, lastModified, false);
                }
                String language = lastModifiedRealmObject.getLanguage();
                if (language != null) {
                    Table.nativeSetString(nativePtr, aVar.f37399g, jCreateRow, language, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long Sn(M m10, LastModifiedRealmObject lastModifiedRealmObject, Map<Z, Long> map) {
        if ((lastModifiedRealmObject instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(lastModifiedRealmObject)) {
            io.realm.internal.o oVar = (io.realm.internal.o) lastModifiedRealmObject;
            if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                return oVar.Kd().f().S();
            }
        }
        Table tableN1 = m10.n1(LastModifiedRealmObject.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(LastModifiedRealmObject.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(lastModifiedRealmObject, Long.valueOf(jCreateRow));
        String url = lastModifiedRealmObject.getUrl();
        if (url != null) {
            Table.nativeSetString(nativePtr, aVar.f37397e, jCreateRow, url, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f37397e, jCreateRow, false);
        }
        String lastModified = lastModifiedRealmObject.getLastModified();
        if (lastModified != null) {
            Table.nativeSetString(nativePtr, aVar.f37398f, jCreateRow, lastModified, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f37398f, jCreateRow, false);
        }
        String language = lastModifiedRealmObject.getLanguage();
        if (language != null) {
            Table.nativeSetString(nativePtr, aVar.f37399g, jCreateRow, language, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.f37399g, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Tn(M m10, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m10.n1(LastModifiedRealmObject.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m10.W().h(LastModifiedRealmObject.class);
        while (it.hasNext()) {
            LastModifiedRealmObject lastModifiedRealmObject = (LastModifiedRealmObject) it.next();
            if (!map.containsKey(lastModifiedRealmObject)) {
                if ((lastModifiedRealmObject instanceof io.realm.internal.o) && !AbstractC3465c0.Bn(lastModifiedRealmObject)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) lastModifiedRealmObject;
                    if (oVar.Kd().e() != null && oVar.Kd().e().getPath().equals(m10.getPath())) {
                        map.put(lastModifiedRealmObject, Long.valueOf(oVar.Kd().f().S()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(lastModifiedRealmObject, Long.valueOf(jCreateRow));
                String url = lastModifiedRealmObject.getUrl();
                if (url != null) {
                    Table.nativeSetString(nativePtr, aVar.f37397e, jCreateRow, url, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f37397e, jCreateRow, false);
                }
                String lastModified = lastModifiedRealmObject.getLastModified();
                if (lastModified != null) {
                    Table.nativeSetString(nativePtr, aVar.f37398f, jCreateRow, lastModified, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f37398f, jCreateRow, false);
                }
                String language = lastModifiedRealmObject.getLanguage();
                if (language != null) {
                    Table.nativeSetString(nativePtr, aVar.f37399g, jCreateRow, language, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f37399g, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_realm_LastModifiedRealmObjectRealmProxy Un(AbstractC3452a abstractC3452a, io.realm.internal.q qVar) {
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        dVar.g(abstractC3452a, qVar, abstractC3452a.W().h(LastModifiedRealmObject.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_realm_LastModifiedRealmObjectRealmProxy jp_tokyodisneyresort_portalapp_domain_realm_lastmodifiedrealmobjectrealmproxy = new jp_tokyodisneyresort_portalapp_domain_realm_LastModifiedRealmObjectRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_realm_lastmodifiedrealmobjectrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.LastModifiedRealmObject, io.realm.J4
    /* JADX INFO: renamed from: A */
    public String getUrl() {
        this.f37396e.e().i();
        return this.f37396e.f().O(this.f37395d.f37397e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.LastModifiedRealmObject, io.realm.J4
    public void B3(String str) {
        if (!this.f37396e.g()) {
            this.f37396e.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'language' to null.");
            }
            this.f37396e.f().a(this.f37395d.f37399g, str);
            return;
        }
        if (this.f37396e.c()) {
            io.realm.internal.q qVarF = this.f37396e.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'language' to null.");
            }
            qVarF.b().O(this.f37395d.f37399g, qVarF.S(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.LastModifiedRealmObject, io.realm.J4
    /* JADX INFO: renamed from: I3 */
    public String getLanguage() {
        this.f37396e.e().i();
        return this.f37396e.f().O(this.f37395d.f37399g);
    }

    @Override // io.realm.internal.o
    public J<?> Kd() {
        return this.f37396e;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.LastModifiedRealmObject, io.realm.J4
    public void dg(String str) {
        if (!this.f37396e.g()) {
            this.f37396e.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'lastModified' to null.");
            }
            this.f37396e.f().a(this.f37395d.f37398f, str);
            return;
        }
        if (this.f37396e.c()) {
            io.realm.internal.q qVarF = this.f37396e.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'lastModified' to null.");
            }
            qVarF.b().O(this.f37395d.f37398f, qVarF.S(), str, true);
        }
    }

    @Override // io.realm.internal.o
    public void jj() {
        if (this.f37396e != null) {
            return;
        }
        AbstractC3452a.d dVar = AbstractC3452a.f34656k.get();
        this.f37395d = (a) dVar.c();
        J<LastModifiedRealmObject> j10 = new J<>(this);
        this.f37396e = j10;
        j10.m(dVar.e());
        this.f37396e.n(dVar.f());
        this.f37396e.j(dVar.b());
        this.f37396e.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.LastModifiedRealmObject, io.realm.J4
    /* JADX INFO: renamed from: pb */
    public String getLastModified() {
        this.f37396e.e().i();
        return this.f37396e.f().O(this.f37395d.f37398f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.realm.LastModifiedRealmObject, io.realm.J4
    public void u(String str) {
        if (!this.f37396e.g()) {
            this.f37396e.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'url' to null.");
            }
            this.f37396e.f().a(this.f37395d.f37397e, str);
            return;
        }
        if (this.f37396e.c()) {
            io.realm.internal.q qVarF = this.f37396e.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'url' to null.");
            }
            qVarF.b().O(this.f37395d.f37397e, qVarF.S(), str, true);
        }
    }
}

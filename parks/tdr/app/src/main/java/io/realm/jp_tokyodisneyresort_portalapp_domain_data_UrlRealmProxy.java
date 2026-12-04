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
import jp.tokyodisneyresort.portalapp.domain.data.Url;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_UrlRealmProxy extends Url implements io.realm.internal.o, x4 {
    private static final OsObjectSchemaInfo f = fn();
    private a d;
    private J<Url> e;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;

        a(OsSchemaInfo osSchemaInfo) {
            super(3);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("Url");
            this.e = a("siteIdTypeValue", "siteIdTypeValue", osObjectSchemaInfoB);
            this.f = a("language", "language", osObjectSchemaInfoB);
            this.g = a("url", "url", osObjectSchemaInfoB);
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

    jp_tokyodisneyresort_portalapp_domain_data_UrlRealmProxy() {
        this.e.k();
    }

    public static Url bn(M m, a aVar, Url url, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(url);
        if (oVar != null) {
            return (Url) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(Url.class), set);
        osObjectBuilder.n1(aVar.e, url.getSiteIdTypeValue());
        osObjectBuilder.n1(aVar.f, url.getLanguage());
        osObjectBuilder.n1(aVar.g, url.getUrl());
        jp_tokyodisneyresort_portalapp_domain_data_UrlRealmProxy jp_tokyodisneyresort_portalapp_domain_data_urlrealmproxyLn = ln(m, osObjectBuilder.o1());
        map.put(url, jp_tokyodisneyresort_portalapp_domain_data_urlrealmproxyLn);
        return jp_tokyodisneyresort_portalapp_domain_data_urlrealmproxyLn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Url cn(M m, a aVar, Url url, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((url instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(url)) {
            io.realm.internal.o oVar = (io.realm.internal.o) url;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return url;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(url);
        return z2 != null ? (Url) z2 : bn(m, aVar, url, z, map, set);
    }

    public static a dn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Url en(Url url, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        Url url2;
        if (i > i2 || url == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(url);
        if (aVar == null) {
            url2 = new Url();
            map.put(url, new io.realm.internal.o.a<>(i, url2));
        } else {
            if (i >= aVar.a) {
                return (Url) aVar.b;
            }
            Url url3 = (Url) aVar.b;
            aVar.a = i;
            url2 = url3;
        }
        url2.n9(url.getSiteIdTypeValue());
        url2.B3(url.getLanguage());
        url2.u(url.getUrl());
        return url2;
    }

    private static OsObjectSchemaInfo fn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "Url", false, 3, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "siteIdTypeValue", realmFieldType, false, false, true);
        bVar.b("", "language", realmFieldType, false, false, true);
        bVar.b("", "url", realmFieldType, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo gn() {
        return f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long hn(M m, Url url, Map<Z, Long> map) {
        if ((url instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(url)) {
            io.realm.internal.o oVar = (io.realm.internal.o) url;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(Url.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(Url.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(url, Long.valueOf(jCreateRow));
        String siteIdTypeValue = url.getSiteIdTypeValue();
        if (siteIdTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, siteIdTypeValue, false);
        }
        String language = url.getLanguage();
        if (language != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, language, false);
        }
        String url2 = url.getUrl();
        if (url2 != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, url2, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void in(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(Url.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(Url.class);
        while (it.hasNext()) {
            Url url = (Url) it.next();
            if (!map.containsKey(url)) {
                if ((url instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(url)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) url;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(url, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(url, Long.valueOf(jCreateRow));
                String siteIdTypeValue = url.getSiteIdTypeValue();
                if (siteIdTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, siteIdTypeValue, false);
                }
                String language = url.getLanguage();
                if (language != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, language, false);
                }
                String url2 = url.getUrl();
                if (url2 != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, url2, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long jn(M m, Url url, Map<Z, Long> map) {
        if ((url instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(url)) {
            io.realm.internal.o oVar = (io.realm.internal.o) url;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(Url.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(Url.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(url, Long.valueOf(jCreateRow));
        String siteIdTypeValue = url.getSiteIdTypeValue();
        if (siteIdTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, siteIdTypeValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        String language = url.getLanguage();
        if (language != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, language, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        String url2 = url.getUrl();
        if (url2 != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, url2, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void kn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(Url.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(Url.class);
        while (it.hasNext()) {
            Url url = (Url) it.next();
            if (!map.containsKey(url)) {
                if ((url instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(url)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) url;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(url, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(url, Long.valueOf(jCreateRow));
                String siteIdTypeValue = url.getSiteIdTypeValue();
                if (siteIdTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, siteIdTypeValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                String language = url.getLanguage();
                if (language != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, language, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                String url2 = url.getUrl();
                if (url2 != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, url2, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_UrlRealmProxy ln(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(Url.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_UrlRealmProxy jp_tokyodisneyresort_portalapp_domain_data_urlrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_UrlRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_urlrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Url, io.realm.x4
    /* JADX INFO: renamed from: A */
    public String getUrl() {
        this.e.e().i();
        return this.e.f().O(this.d.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Url, io.realm.x4
    public void B3(String str) {
        if (!this.e.g()) {
            this.e.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'language' to null.");
            }
            this.e.f().a(this.d.f, str);
            return;
        }
        if (this.e.c()) {
            io.realm.internal.q qVarF = this.e.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'language' to null.");
            }
            qVarF.b().O(this.d.f, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Url, io.realm.x4
    /* JADX INFO: renamed from: I3 */
    public String getLanguage() {
        this.e.e().i();
        return this.e.f().O(this.d.f);
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.e != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.d = (a) dVar.c();
        J<Url> j = new J<>(this);
        this.e = j;
        j.m(dVar.e());
        this.e.n(dVar.f());
        this.e.j(dVar.b());
        this.e.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Url, io.realm.x4
    /* JADX INFO: renamed from: gb */
    public String getSiteIdTypeValue() {
        this.e.e().i();
        return this.e.f().O(this.d.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Url, io.realm.x4
    public void n9(String str) {
        if (!this.e.g()) {
            this.e.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'siteIdTypeValue' to null.");
            }
            this.e.f().a(this.d.e, str);
            return;
        }
        if (this.e.c()) {
            io.realm.internal.q qVarF = this.e.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'siteIdTypeValue' to null.");
            }
            qVarF.b().O(this.d.e, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Url, io.realm.x4
    public void u(String str) {
        if (!this.e.g()) {
            this.e.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'url' to null.");
            }
            this.e.f().a(this.d.g, str);
            return;
        }
        if (this.e.c()) {
            io.realm.internal.q qVarF = this.e.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'url' to null.");
            }
            qVarF.b().O(this.d.g, qVarF.T(), str, true);
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.e;
    }
}

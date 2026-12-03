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
import jp.tokyodisneyresort.portalapp.domain.data.SpotlightBanner;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_SpotlightBannerRealmProxy extends SpotlightBanner implements io.realm.internal.o, InterfaceC1482a4 {
    private static final OsObjectSchemaInfo e = fn();
    private a c;
    private J<SpotlightBanner> d;

    static final class a extends io.realm.internal.c {
        long e;
        long f;

        a(OsSchemaInfo osSchemaInfo) {
            super(2);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("SpotlightBanner");
            this.e = a("imageUrl", "imageUrl", osObjectSchemaInfoB);
            this.f = a("text", "text", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_SpotlightBannerRealmProxy() {
        this.d.k();
    }

    public static SpotlightBanner bn(M m, a aVar, SpotlightBanner spotlightBanner, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(spotlightBanner);
        if (oVar != null) {
            return (SpotlightBanner) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(SpotlightBanner.class), set);
        osObjectBuilder.n1(aVar.e, spotlightBanner.getImageUrl());
        osObjectBuilder.n1(aVar.f, spotlightBanner.getText());
        jp_tokyodisneyresort_portalapp_domain_data_SpotlightBannerRealmProxy jp_tokyodisneyresort_portalapp_domain_data_spotlightbannerrealmproxyLn = ln(m, osObjectBuilder.o1());
        map.put(spotlightBanner, jp_tokyodisneyresort_portalapp_domain_data_spotlightbannerrealmproxyLn);
        return jp_tokyodisneyresort_portalapp_domain_data_spotlightbannerrealmproxyLn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static SpotlightBanner cn(M m, a aVar, SpotlightBanner spotlightBanner, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((spotlightBanner instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(spotlightBanner)) {
            io.realm.internal.o oVar = (io.realm.internal.o) spotlightBanner;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return spotlightBanner;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(spotlightBanner);
        return z2 != null ? (SpotlightBanner) z2 : bn(m, aVar, spotlightBanner, z, map, set);
    }

    public static a dn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static SpotlightBanner en(SpotlightBanner spotlightBanner, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        SpotlightBanner spotlightBanner2;
        if (i > i2 || spotlightBanner == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(spotlightBanner);
        if (aVar == null) {
            spotlightBanner2 = new SpotlightBanner();
            map.put(spotlightBanner, new io.realm.internal.o.a<>(i, spotlightBanner2));
        } else {
            if (i >= aVar.a) {
                return (SpotlightBanner) aVar.b;
            }
            SpotlightBanner spotlightBanner3 = (SpotlightBanner) aVar.b;
            aVar.a = i;
            spotlightBanner2 = spotlightBanner3;
        }
        spotlightBanner2.K0(spotlightBanner.getImageUrl());
        spotlightBanner2.i5(spotlightBanner.getText());
        return spotlightBanner2;
    }

    private static OsObjectSchemaInfo fn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "SpotlightBanner", false, 2, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "imageUrl", realmFieldType, false, false, true);
        bVar.b("", "text", realmFieldType, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo gn() {
        return e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long hn(M m, SpotlightBanner spotlightBanner, Map<Z, Long> map) {
        if ((spotlightBanner instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(spotlightBanner)) {
            io.realm.internal.o oVar = (io.realm.internal.o) spotlightBanner;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(SpotlightBanner.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(SpotlightBanner.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(spotlightBanner, Long.valueOf(jCreateRow));
        String imageUrl = spotlightBanner.getImageUrl();
        if (imageUrl != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, imageUrl, false);
        }
        String text = spotlightBanner.getText();
        if (text != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, text, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void in(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(SpotlightBanner.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(SpotlightBanner.class);
        while (it.hasNext()) {
            SpotlightBanner spotlightBanner = (SpotlightBanner) it.next();
            if (!map.containsKey(spotlightBanner)) {
                if ((spotlightBanner instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(spotlightBanner)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) spotlightBanner;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(spotlightBanner, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(spotlightBanner, Long.valueOf(jCreateRow));
                String imageUrl = spotlightBanner.getImageUrl();
                if (imageUrl != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, imageUrl, false);
                }
                String text = spotlightBanner.getText();
                if (text != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, text, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long jn(M m, SpotlightBanner spotlightBanner, Map<Z, Long> map) {
        if ((spotlightBanner instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(spotlightBanner)) {
            io.realm.internal.o oVar = (io.realm.internal.o) spotlightBanner;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(SpotlightBanner.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(SpotlightBanner.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(spotlightBanner, Long.valueOf(jCreateRow));
        String imageUrl = spotlightBanner.getImageUrl();
        if (imageUrl != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, imageUrl, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        String text = spotlightBanner.getText();
        if (text != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, text, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void kn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(SpotlightBanner.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(SpotlightBanner.class);
        while (it.hasNext()) {
            SpotlightBanner spotlightBanner = (SpotlightBanner) it.next();
            if (!map.containsKey(spotlightBanner)) {
                if ((spotlightBanner instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(spotlightBanner)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) spotlightBanner;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(spotlightBanner, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(spotlightBanner, Long.valueOf(jCreateRow));
                String imageUrl = spotlightBanner.getImageUrl();
                if (imageUrl != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, imageUrl, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                String text = spotlightBanner.getText();
                if (text != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, text, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_SpotlightBannerRealmProxy ln(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(SpotlightBanner.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_SpotlightBannerRealmProxy jp_tokyodisneyresort_portalapp_domain_data_spotlightbannerrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_SpotlightBannerRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_spotlightbannerrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SpotlightBanner, io.realm.InterfaceC1482a4
    /* JADX INFO: renamed from: A0 */
    public String getImageUrl() {
        this.d.e().i();
        return this.d.f().O(this.c.e);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SpotlightBanner, io.realm.InterfaceC1482a4
    public void K0(String str) {
        if (!this.d.g()) {
            this.d.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'imageUrl' to null.");
            }
            this.d.f().a(this.c.e, str);
            return;
        }
        if (this.d.c()) {
            io.realm.internal.q qVarF = this.d.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'imageUrl' to null.");
            }
            qVarF.b().O(this.c.e, qVarF.T(), str, true);
        }
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.d != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.c = (a) dVar.c();
        J<SpotlightBanner> j = new J<>(this);
        this.d = j;
        j.m(dVar.e());
        this.d.n(dVar.f());
        this.d.j(dVar.b());
        this.d.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SpotlightBanner, io.realm.InterfaceC1482a4
    public void i5(String str) {
        if (!this.d.g()) {
            this.d.e().i();
            if (str == null) {
                this.d.f().n(this.c.f);
                return;
            } else {
                this.d.f().a(this.c.f, str);
                return;
            }
        }
        if (this.d.c()) {
            io.realm.internal.q qVarF = this.d.f();
            if (str == null) {
                qVarF.b().N(this.c.f, qVarF.T(), true);
            } else {
                qVarF.b().O(this.c.f, qVarF.T(), str, true);
            }
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.d;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.SpotlightBanner, io.realm.InterfaceC1482a4
    /* JADX INFO: renamed from: x4 */
    public String getText() {
        this.d.e().i();
        return this.d.f().O(this.c.f);
    }
}

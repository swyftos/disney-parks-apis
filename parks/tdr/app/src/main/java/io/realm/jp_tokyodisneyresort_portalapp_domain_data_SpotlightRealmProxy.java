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
import jp.tokyodisneyresort.portalapp.domain.data.Spotlight;
import jp.tokyodisneyresort.portalapp.domain.data.SpotlightBanner;
import jp.tokyodisneyresort.portalapp.domain.data.SpotlightButton;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_SpotlightRealmProxy extends Spotlight implements io.realm.internal.o, InterfaceC1494c4 {
    private static final OsObjectSchemaInfo i = jn();
    private a g;
    private J<Spotlight> h;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;
        long i;
        long j;

        a(OsSchemaInfo osSchemaInfo) {
            super(6);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("Spotlight");
            this.e = a("banner", "banner", osObjectSchemaInfoB);
            this.f = a("bodyTextUrl", "bodyTextUrl", osObjectSchemaInfoB);
            this.g = a("button", "button", osObjectSchemaInfoB);
            this.h = a("weight", "weight", osObjectSchemaInfoB);
            this.i = a("analyticsName", "analyticsName", osObjectSchemaInfoB);
            this.j = a("spotlightIdentifierValue", "spotlightIdentifierValue", osObjectSchemaInfoB);
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            a aVar = (a) cVar;
            a aVar2 = (a) cVar2;
            aVar2.e = aVar.e;
            aVar2.f = aVar.f;
            aVar2.g = aVar.g;
            aVar2.h = aVar.h;
            aVar2.i = aVar.i;
            aVar2.j = aVar.j;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_data_SpotlightRealmProxy() {
        this.h.k();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0082  */
    /* JADX WARN: Code duplicated, block: B:18:0x0086  */
    /* JADX WARN: Code duplicated, block: B:20:0x008e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0092  */
    public static Spotlight fn(M m, a aVar, Spotlight spotlight, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        boolean z2;
        Set<EnumC1610u> set2;
        Map map2;
        SpotlightButton button;
        SpotlightButton spotlightButton;
        io.realm.internal.o oVar = map.get(spotlight);
        if (oVar != null) {
            return (Spotlight) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(Spotlight.class), set);
        osObjectBuilder.n1(aVar.f, spotlight.getBodyTextUrl());
        osObjectBuilder.i1(aVar.h, Long.valueOf(spotlight.getWeight()));
        osObjectBuilder.n1(aVar.i, spotlight.getAnalyticsName());
        osObjectBuilder.n1(aVar.j, spotlight.getSpotlightIdentifierValue());
        jp_tokyodisneyresort_portalapp_domain_data_SpotlightRealmProxy jp_tokyodisneyresort_portalapp_domain_data_spotlightrealmproxyPn = pn(m, osObjectBuilder.o1());
        map.put(spotlight, jp_tokyodisneyresort_portalapp_domain_data_spotlightrealmproxyPn);
        SpotlightBanner banner = spotlight.getBanner();
        if (banner != null) {
            SpotlightBanner spotlightBanner = (SpotlightBanner) map.get(banner);
            if (spotlightBanner != null) {
                jp_tokyodisneyresort_portalapp_domain_data_spotlightrealmproxyPn.pb(spotlightBanner);
            } else {
                m2 = m;
                z2 = z;
                Map map3 = map;
                set2 = set;
                jp_tokyodisneyresort_portalapp_domain_data_spotlightrealmproxyPn.pb(jp_tokyodisneyresort_portalapp_domain_data_SpotlightBannerRealmProxy.cn(m2, (jp_tokyodisneyresort_portalapp_domain_data_SpotlightBannerRealmProxy.a) m.Y().h(SpotlightBanner.class), banner, z2, map3, set2));
                map2 = map3;
            }
            button = spotlight.getButton();
            if (button == null) {
                jp_tokyodisneyresort_portalapp_domain_data_spotlightrealmproxyPn.Ji(null);
                return jp_tokyodisneyresort_portalapp_domain_data_spotlightrealmproxyPn;
            }
            spotlightButton = (SpotlightButton) map2.get(button);
            if (spotlightButton != null) {
                jp_tokyodisneyresort_portalapp_domain_data_spotlightrealmproxyPn.Ji(spotlightButton);
                return jp_tokyodisneyresort_portalapp_domain_data_spotlightrealmproxyPn;
            }
            jp_tokyodisneyresort_portalapp_domain_data_spotlightrealmproxyPn.Ji(jp_tokyodisneyresort_portalapp_domain_data_SpotlightButtonRealmProxy.en(m2, (jp_tokyodisneyresort_portalapp_domain_data_SpotlightButtonRealmProxy.a) m2.Y().h(SpotlightButton.class), button, z2, map2, set2));
            return jp_tokyodisneyresort_portalapp_domain_data_spotlightrealmproxyPn;
        }
        jp_tokyodisneyresort_portalapp_domain_data_spotlightrealmproxyPn.pb(null);
        m2 = m;
        z2 = z;
        map2 = map;
        set2 = set;
        button = spotlight.getButton();
        if (button == null) {
            jp_tokyodisneyresort_portalapp_domain_data_spotlightrealmproxyPn.Ji(null);
            return jp_tokyodisneyresort_portalapp_domain_data_spotlightrealmproxyPn;
        }
        spotlightButton = (SpotlightButton) map2.get(button);
        if (spotlightButton != null) {
            jp_tokyodisneyresort_portalapp_domain_data_spotlightrealmproxyPn.Ji(spotlightButton);
            return jp_tokyodisneyresort_portalapp_domain_data_spotlightrealmproxyPn;
        }
        jp_tokyodisneyresort_portalapp_domain_data_spotlightrealmproxyPn.Ji(jp_tokyodisneyresort_portalapp_domain_data_SpotlightButtonRealmProxy.en(m2, (jp_tokyodisneyresort_portalapp_domain_data_SpotlightButtonRealmProxy.a) m2.Y().h(SpotlightButton.class), button, z2, map2, set2));
        return jp_tokyodisneyresort_portalapp_domain_data_spotlightrealmproxyPn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Spotlight gn(M m, a aVar, Spotlight spotlight, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((spotlight instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(spotlight)) {
            io.realm.internal.o oVar = (io.realm.internal.o) spotlight;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return spotlight;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(spotlight);
        return z2 != null ? (Spotlight) z2 : fn(m, aVar, spotlight, z, map, set);
    }

    public static a hn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Spotlight in(Spotlight spotlight, int i2, int i3, Map<Z, io.realm.internal.o.a<Z>> map) {
        Spotlight spotlight2;
        if (i2 > i3 || spotlight == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(spotlight);
        if (aVar == null) {
            spotlight2 = new Spotlight();
            map.put(spotlight, new io.realm.internal.o.a<>(i2, spotlight2));
        } else {
            if (i2 >= aVar.a) {
                return (Spotlight) aVar.b;
            }
            Spotlight spotlight3 = (Spotlight) aVar.b;
            aVar.a = i2;
            spotlight2 = spotlight3;
        }
        int i4 = i2 + 1;
        spotlight2.pb(jp_tokyodisneyresort_portalapp_domain_data_SpotlightBannerRealmProxy.en(spotlight.getBanner(), i4, i3, map));
        spotlight2.Ai(spotlight.getBodyTextUrl());
        spotlight2.Ji(jp_tokyodisneyresort_portalapp_domain_data_SpotlightButtonRealmProxy.gn(spotlight.getButton(), i4, i3, map));
        spotlight2.h(spotlight.getWeight());
        spotlight2.q(spotlight.getAnalyticsName());
        spotlight2.V9(spotlight.getSpotlightIdentifierValue());
        return spotlight2;
    }

    private static OsObjectSchemaInfo jn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "Spotlight", false, 6, 0);
        RealmFieldType realmFieldType = RealmFieldType.OBJECT;
        bVar.a("", "banner", realmFieldType, "SpotlightBanner");
        RealmFieldType realmFieldType2 = RealmFieldType.STRING;
        bVar.b("", "bodyTextUrl", realmFieldType2, false, false, true);
        bVar.a("", "button", realmFieldType, "SpotlightButton");
        bVar.b("", "weight", RealmFieldType.INTEGER, false, false, true);
        bVar.b("", "analyticsName", realmFieldType2, false, false, true);
        bVar.b("", "spotlightIdentifierValue", realmFieldType2, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo kn() {
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long ln(M m, Spotlight spotlight, Map<Z, Long> map) {
        if ((spotlight instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(spotlight)) {
            io.realm.internal.o oVar = (io.realm.internal.o) spotlight;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(Spotlight.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(Spotlight.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(spotlight, Long.valueOf(jCreateRow));
        SpotlightBanner banner = spotlight.getBanner();
        if (banner != null) {
            Long lValueOf = map.get(banner);
            if (lValueOf == null) {
                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SpotlightBannerRealmProxy.hn(m, banner, map));
            }
            Table.nativeSetLink(nativePtr, aVar.e, jCreateRow, lValueOf.longValue(), false);
        }
        String bodyTextUrl = spotlight.getBodyTextUrl();
        if (bodyTextUrl != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, bodyTextUrl, false);
        }
        SpotlightButton button = spotlight.getButton();
        if (button != null) {
            Long lValueOf2 = map.get(button);
            if (lValueOf2 == null) {
                lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SpotlightButtonRealmProxy.jn(m, button, map));
            }
            Table.nativeSetLink(nativePtr, aVar.g, jCreateRow, lValueOf2.longValue(), false);
        }
        Table.nativeSetLong(nativePtr, aVar.h, jCreateRow, spotlight.getWeight(), false);
        String analyticsName = spotlight.getAnalyticsName();
        if (analyticsName != null) {
            Table.nativeSetString(nativePtr, aVar.i, jCreateRow, analyticsName, false);
        }
        String spotlightIdentifierValue = spotlight.getSpotlightIdentifierValue();
        if (spotlightIdentifierValue != null) {
            Table.nativeSetString(nativePtr, aVar.j, jCreateRow, spotlightIdentifierValue, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void mn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(Spotlight.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(Spotlight.class);
        while (it.hasNext()) {
            Spotlight spotlight = (Spotlight) it.next();
            if (!map.containsKey(spotlight)) {
                if ((spotlight instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(spotlight)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) spotlight;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(spotlight, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(spotlight, Long.valueOf(jCreateRow));
                SpotlightBanner banner = spotlight.getBanner();
                if (banner != null) {
                    Long lValueOf = map.get(banner);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SpotlightBannerRealmProxy.hn(m, banner, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.e, jCreateRow, lValueOf.longValue(), false);
                }
                String bodyTextUrl = spotlight.getBodyTextUrl();
                if (bodyTextUrl != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, bodyTextUrl, false);
                }
                SpotlightButton button = spotlight.getButton();
                if (button != null) {
                    Long lValueOf2 = map.get(button);
                    if (lValueOf2 == null) {
                        lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SpotlightButtonRealmProxy.jn(m, button, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.g, jCreateRow, lValueOf2.longValue(), false);
                }
                Table.nativeSetLong(nativePtr, aVar.h, jCreateRow, spotlight.getWeight(), false);
                String analyticsName = spotlight.getAnalyticsName();
                if (analyticsName != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jCreateRow, analyticsName, false);
                }
                String spotlightIdentifierValue = spotlight.getSpotlightIdentifierValue();
                if (spotlightIdentifierValue != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jCreateRow, spotlightIdentifierValue, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long nn(M m, Spotlight spotlight, Map<Z, Long> map) {
        if ((spotlight instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(spotlight)) {
            io.realm.internal.o oVar = (io.realm.internal.o) spotlight;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(Spotlight.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(Spotlight.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(spotlight, Long.valueOf(jCreateRow));
        SpotlightBanner banner = spotlight.getBanner();
        if (banner != null) {
            Long lValueOf = map.get(banner);
            if (lValueOf == null) {
                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SpotlightBannerRealmProxy.jn(m, banner, map));
            }
            Table.nativeSetLink(nativePtr, aVar.e, jCreateRow, lValueOf.longValue(), false);
        } else {
            Table.nativeNullifyLink(nativePtr, aVar.e, jCreateRow);
        }
        String bodyTextUrl = spotlight.getBodyTextUrl();
        if (bodyTextUrl != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, bodyTextUrl, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        SpotlightButton button = spotlight.getButton();
        if (button != null) {
            Long lValueOf2 = map.get(button);
            if (lValueOf2 == null) {
                lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SpotlightButtonRealmProxy.ln(m, button, map));
            }
            Table.nativeSetLink(nativePtr, aVar.g, jCreateRow, lValueOf2.longValue(), false);
        } else {
            Table.nativeNullifyLink(nativePtr, aVar.g, jCreateRow);
        }
        Table.nativeSetLong(nativePtr, aVar.h, jCreateRow, spotlight.getWeight(), false);
        String analyticsName = spotlight.getAnalyticsName();
        if (analyticsName != null) {
            Table.nativeSetString(nativePtr, aVar.i, jCreateRow, analyticsName, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
        }
        String spotlightIdentifierValue = spotlight.getSpotlightIdentifierValue();
        if (spotlightIdentifierValue != null) {
            Table.nativeSetString(nativePtr, aVar.j, jCreateRow, spotlightIdentifierValue, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.j, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void on(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(Spotlight.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(Spotlight.class);
        while (it.hasNext()) {
            Spotlight spotlight = (Spotlight) it.next();
            if (!map.containsKey(spotlight)) {
                if ((spotlight instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(spotlight)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) spotlight;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(spotlight, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(spotlight, Long.valueOf(jCreateRow));
                SpotlightBanner banner = spotlight.getBanner();
                if (banner != null) {
                    Long lValueOf = map.get(banner);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SpotlightBannerRealmProxy.jn(m, banner, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.e, jCreateRow, lValueOf.longValue(), false);
                } else {
                    Table.nativeNullifyLink(nativePtr, aVar.e, jCreateRow);
                }
                String bodyTextUrl = spotlight.getBodyTextUrl();
                if (bodyTextUrl != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, bodyTextUrl, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                SpotlightButton button = spotlight.getButton();
                if (button != null) {
                    Long lValueOf2 = map.get(button);
                    if (lValueOf2 == null) {
                        lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_SpotlightButtonRealmProxy.ln(m, button, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.g, jCreateRow, lValueOf2.longValue(), false);
                } else {
                    Table.nativeNullifyLink(nativePtr, aVar.g, jCreateRow);
                }
                Table.nativeSetLong(nativePtr, aVar.h, jCreateRow, spotlight.getWeight(), false);
                String analyticsName = spotlight.getAnalyticsName();
                if (analyticsName != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jCreateRow, analyticsName, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
                }
                String spotlightIdentifierValue = spotlight.getSpotlightIdentifierValue();
                if (spotlightIdentifierValue != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jCreateRow, spotlightIdentifierValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.j, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_SpotlightRealmProxy pn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(Spotlight.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_SpotlightRealmProxy jp_tokyodisneyresort_portalapp_domain_data_spotlightrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_SpotlightRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_spotlightrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Spotlight, io.realm.InterfaceC1494c4
    public void Ai(String str) {
        if (!this.h.g()) {
            this.h.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'bodyTextUrl' to null.");
            }
            this.h.f().a(this.g.f, str);
            return;
        }
        if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'bodyTextUrl' to null.");
            }
            qVarF.b().O(this.g.f, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Spotlight, io.realm.InterfaceC1494c4
    /* JADX INFO: renamed from: Jh */
    public String getSpotlightIdentifierValue() {
        this.h.e().i();
        return this.h.f().O(this.g.j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.data.Spotlight, io.realm.InterfaceC1494c4
    public void Ji(SpotlightButton spotlightButton) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.h.e();
        if (!this.h.g()) {
            this.h.e().i();
            if (spotlightButton == 0) {
                this.h.f().J(this.g.g);
                return;
            } else {
                this.h.b(spotlightButton);
                this.h.f().i(this.g.g, ((io.realm.internal.o) spotlightButton).wd().f().T());
                return;
            }
        }
        if (this.h.c()) {
            if (this.h.d().contains("button")) {
                abstractC1490c0 = spotlightButton;
                return;
            }
            if (spotlightButton != 0) {
                boolean zWm = AbstractC1490c0.Wm(spotlightButton);
                abstractC1490c0 = spotlightButton;
                if (!zWm) {
                    abstractC1490c0 = (SpotlightButton) m.Z0(spotlightButton, new EnumC1610u[0]);
                }
            }
            io.realm.internal.q qVarF = this.h.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.g.g);
            } else {
                this.h.b(abstractC1490c0);
                qVarF.b().L(this.g.g, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.h != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.g = (a) dVar.c();
        J<Spotlight> j = new J<>(this);
        this.h = j;
        j.m(dVar.e());
        this.h.n(dVar.f());
        this.h.j(dVar.b());
        this.h.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Spotlight, io.realm.InterfaceC1494c4
    /* JADX INFO: renamed from: Oe */
    public SpotlightBanner getBanner() {
        this.h.e().i();
        if (this.h.f().N(this.g.e)) {
            return null;
        }
        return (SpotlightBanner) this.h.e().Q(SpotlightBanner.class, this.h.f().q(this.g.e), false, Collections.EMPTY_LIST);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Spotlight, io.realm.InterfaceC1494c4
    public void V9(String str) {
        if (!this.h.g()) {
            this.h.e().i();
            if (str == null) {
                this.h.f().n(this.g.j);
                return;
            } else {
                this.h.f().a(this.g.j, str);
                return;
            }
        }
        if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            if (str == null) {
                qVarF.b().N(this.g.j, qVarF.T(), true);
            } else {
                qVarF.b().O(this.g.j, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Spotlight, io.realm.InterfaceC1494c4
    /* JADX INFO: renamed from: Yj */
    public SpotlightButton getButton() {
        this.h.e().i();
        if (this.h.f().N(this.g.g)) {
            return null;
        }
        return (SpotlightButton) this.h.e().Q(SpotlightButton.class, this.h.f().q(this.g.g), false, Collections.EMPTY_LIST);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Spotlight, io.realm.InterfaceC1494c4
    /* JADX INFO: renamed from: e */
    public long getWeight() {
        this.h.e().i();
        return this.h.f().E(this.g.h);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Spotlight, io.realm.InterfaceC1494c4
    public void h(long j) {
        if (!this.h.g()) {
            this.h.e().i();
            this.h.f().j(this.g.h, j);
        } else if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            qVarF.b().M(this.g.h, qVarF.T(), j, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.data.Spotlight, io.realm.InterfaceC1494c4
    public void pb(SpotlightBanner spotlightBanner) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.h.e();
        if (!this.h.g()) {
            this.h.e().i();
            if (spotlightBanner == 0) {
                this.h.f().J(this.g.e);
                return;
            } else {
                this.h.b(spotlightBanner);
                this.h.f().i(this.g.e, ((io.realm.internal.o) spotlightBanner).wd().f().T());
                return;
            }
        }
        if (this.h.c()) {
            if (this.h.d().contains("banner")) {
                abstractC1490c0 = spotlightBanner;
                return;
            }
            if (spotlightBanner != 0) {
                boolean zWm = AbstractC1490c0.Wm(spotlightBanner);
                abstractC1490c0 = spotlightBanner;
                if (!zWm) {
                    abstractC1490c0 = (SpotlightBanner) m.Z0(spotlightBanner, new EnumC1610u[0]);
                }
            }
            io.realm.internal.q qVarF = this.h.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.g.e);
            } else {
                this.h.b(abstractC1490c0);
                qVarF.b().L(this.g.e, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Spotlight, io.realm.InterfaceC1494c4
    public void q(String str) {
        if (!this.h.g()) {
            this.h.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'analyticsName' to null.");
            }
            this.h.f().a(this.g.i, str);
            return;
        }
        if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'analyticsName' to null.");
            }
            qVarF.b().O(this.g.i, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Spotlight, io.realm.InterfaceC1494c4
    /* JADX INFO: renamed from: r */
    public String getAnalyticsName() {
        this.h.e().i();
        return this.h.f().O(this.g.i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.Spotlight, io.realm.InterfaceC1494c4
    /* JADX INFO: renamed from: t7 */
    public String getBodyTextUrl() {
        this.h.e().i();
        return this.h.f().O(this.g.f);
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.h;
    }
}

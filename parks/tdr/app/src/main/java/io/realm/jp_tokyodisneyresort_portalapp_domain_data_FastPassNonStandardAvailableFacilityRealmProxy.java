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
import jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardAvailableFacility;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardAvailableFacilityRealmProxy extends FastPassNonStandardAvailableFacility implements io.realm.internal.o, InterfaceC1504e2 {
    private static final OsObjectSchemaInfo j = hn();
    private a g;
    private J<FastPassNonStandardAvailableFacility> h;
    private W<RealmString> i;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;
        long h;
        long i;
        long j;

        a(OsSchemaInfo osSchemaInfo) {
            super(6);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("FastPassNonStandardAvailableFacility");
            this.e = a("code", "code", osObjectSchemaInfoB);
            this.f = a("name", "name", osObjectSchemaInfoB);
            this.g = a("facilityCategoryValue", "facilityCategoryValue", osObjectSchemaInfoB);
            this.h = a("images", "images", osObjectSchemaInfoB);
            this.i = a("thumbnail", "thumbnail", osObjectSchemaInfoB);
            this.j = a("parkTypeValue", "parkTypeValue", osObjectSchemaInfoB);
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

    jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardAvailableFacilityRealmProxy() {
        this.h.k();
    }

    public static FastPassNonStandardAvailableFacility dn(M m, a aVar, FastPassNonStandardAvailableFacility fastPassNonStandardAvailableFacility, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        M m2;
        boolean z2;
        Map<Z, io.realm.internal.o> map2;
        Set<EnumC1610u> set2;
        Z z3 = (io.realm.internal.o) map.get(fastPassNonStandardAvailableFacility);
        if (z3 != null) {
            return (FastPassNonStandardAvailableFacility) z3;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(FastPassNonStandardAvailableFacility.class), set);
        osObjectBuilder.n1(aVar.e, fastPassNonStandardAvailableFacility.getCode());
        osObjectBuilder.n1(aVar.f, fastPassNonStandardAvailableFacility.getName());
        osObjectBuilder.n1(aVar.g, fastPassNonStandardAvailableFacility.getFacilityCategoryValue());
        osObjectBuilder.n1(aVar.i, fastPassNonStandardAvailableFacility.getThumbnail());
        osObjectBuilder.n1(aVar.j, fastPassNonStandardAvailableFacility.getParkTypeValue());
        jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardAvailableFacilityRealmProxy jp_tokyodisneyresort_portalapp_domain_data_fastpassnonstandardavailablefacilityrealmproxyNn = nn(m, osObjectBuilder.o1());
        map.put(fastPassNonStandardAvailableFacility, jp_tokyodisneyresort_portalapp_domain_data_fastpassnonstandardavailablefacilityrealmproxyNn);
        W<RealmString> images = fastPassNonStandardAvailableFacility.getImages();
        if (images != null) {
            W<RealmString> images2 = jp_tokyodisneyresort_portalapp_domain_data_fastpassnonstandardavailablefacilityrealmproxyNn.getImages();
            images2.clear();
            int i = 0;
            while (i < images.size()) {
                RealmString realmString = images.get(i);
                RealmString realmString2 = (RealmString) map.get(realmString);
                if (realmString2 != null) {
                    images2.add(realmString2);
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                } else {
                    m2 = m;
                    z2 = z;
                    map2 = map;
                    set2 = set;
                    images2.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.bn(m2, (jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.a) m.Y().h(RealmString.class), realmString, z2, map2, set2));
                }
                i++;
                m = m2;
                z = z2;
                map = map2;
                set = set2;
            }
        }
        return jp_tokyodisneyresort_portalapp_domain_data_fastpassnonstandardavailablefacilityrealmproxyNn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static FastPassNonStandardAvailableFacility en(M m, a aVar, FastPassNonStandardAvailableFacility fastPassNonStandardAvailableFacility, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((fastPassNonStandardAvailableFacility instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(fastPassNonStandardAvailableFacility)) {
            io.realm.internal.o oVar = (io.realm.internal.o) fastPassNonStandardAvailableFacility;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return fastPassNonStandardAvailableFacility;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(fastPassNonStandardAvailableFacility);
        return z2 != null ? (FastPassNonStandardAvailableFacility) z2 : dn(m, aVar, fastPassNonStandardAvailableFacility, z, map, set);
    }

    public static a fn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static FastPassNonStandardAvailableFacility gn(FastPassNonStandardAvailableFacility fastPassNonStandardAvailableFacility, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        FastPassNonStandardAvailableFacility fastPassNonStandardAvailableFacility2;
        if (i > i2 || fastPassNonStandardAvailableFacility == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(fastPassNonStandardAvailableFacility);
        if (aVar == null) {
            fastPassNonStandardAvailableFacility2 = new FastPassNonStandardAvailableFacility();
            map.put(fastPassNonStandardAvailableFacility, new io.realm.internal.o.a<>(i, fastPassNonStandardAvailableFacility2));
        } else {
            if (i >= aVar.a) {
                return (FastPassNonStandardAvailableFacility) aVar.b;
            }
            FastPassNonStandardAvailableFacility fastPassNonStandardAvailableFacility3 = (FastPassNonStandardAvailableFacility) aVar.b;
            aVar.a = i;
            fastPassNonStandardAvailableFacility2 = fastPassNonStandardAvailableFacility3;
        }
        fastPassNonStandardAvailableFacility2.Oj(fastPassNonStandardAvailableFacility.getCode());
        fastPassNonStandardAvailableFacility2.b(fastPassNonStandardAvailableFacility.getName());
        fastPassNonStandardAvailableFacility2.V0(fastPassNonStandardAvailableFacility.getFacilityCategoryValue());
        if (i == i2) {
            fastPassNonStandardAvailableFacility2.U(null);
        } else {
            W<RealmString> images = fastPassNonStandardAvailableFacility.getImages();
            W<RealmString> w = new W<>();
            fastPassNonStandardAvailableFacility2.U(w);
            int i3 = i + 1;
            int size = images.size();
            for (int i4 = 0; i4 < size; i4++) {
                w.add(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.dn(images.get(i4), i3, i2, map));
            }
        }
        fastPassNonStandardAvailableFacility2.S(fastPassNonStandardAvailableFacility.getThumbnail());
        fastPassNonStandardAvailableFacility2.l(fastPassNonStandardAvailableFacility.getParkTypeValue());
        return fastPassNonStandardAvailableFacility2;
    }

    private static OsObjectSchemaInfo hn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "FastPassNonStandardAvailableFacility", false, 6, 0);
        RealmFieldType realmFieldType = RealmFieldType.STRING;
        bVar.b("", "code", realmFieldType, false, false, true);
        bVar.b("", "name", realmFieldType, false, false, true);
        bVar.b("", "facilityCategoryValue", realmFieldType, false, false, true);
        bVar.a("", "images", RealmFieldType.LIST, "RealmString");
        bVar.b("", "thumbnail", realmFieldType, false, false, false);
        bVar.b("", "parkTypeValue", realmFieldType, false, false, true);
        return bVar.d();
    }

    public static OsObjectSchemaInfo in() {
        return j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long jn(M m, FastPassNonStandardAvailableFacility fastPassNonStandardAvailableFacility, Map<Z, Long> map) {
        if ((fastPassNonStandardAvailableFacility instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(fastPassNonStandardAvailableFacility)) {
            io.realm.internal.o oVar = (io.realm.internal.o) fastPassNonStandardAvailableFacility;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(FastPassNonStandardAvailableFacility.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FastPassNonStandardAvailableFacility.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(fastPassNonStandardAvailableFacility, Long.valueOf(jCreateRow));
        String code = fastPassNonStandardAvailableFacility.getCode();
        if (code != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, code, false);
        }
        String name = fastPassNonStandardAvailableFacility.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, name, false);
        }
        String facilityCategoryValue = fastPassNonStandardAvailableFacility.getFacilityCategoryValue();
        if (facilityCategoryValue != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, facilityCategoryValue, false);
        }
        W<RealmString> images = fastPassNonStandardAvailableFacility.getImages();
        if (images != null) {
            OsList osList = new OsList(tableN1.v(jCreateRow), aVar.h);
            for (RealmString realmString : images) {
                Long lValueOf = map.get(realmString);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.gn(m, realmString, map));
                }
                osList.k(lValueOf.longValue());
            }
        }
        String thumbnail = fastPassNonStandardAvailableFacility.getThumbnail();
        if (thumbnail != null) {
            Table.nativeSetString(nativePtr, aVar.i, jCreateRow, thumbnail, false);
        }
        String parkTypeValue = fastPassNonStandardAvailableFacility.getParkTypeValue();
        if (parkTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.j, jCreateRow, parkTypeValue, false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void kn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(FastPassNonStandardAvailableFacility.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FastPassNonStandardAvailableFacility.class);
        while (it.hasNext()) {
            FastPassNonStandardAvailableFacility fastPassNonStandardAvailableFacility = (FastPassNonStandardAvailableFacility) it.next();
            if (!map.containsKey(fastPassNonStandardAvailableFacility)) {
                if ((fastPassNonStandardAvailableFacility instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(fastPassNonStandardAvailableFacility)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) fastPassNonStandardAvailableFacility;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(fastPassNonStandardAvailableFacility, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(fastPassNonStandardAvailableFacility, Long.valueOf(jCreateRow));
                String code = fastPassNonStandardAvailableFacility.getCode();
                if (code != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, code, false);
                }
                String name = fastPassNonStandardAvailableFacility.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, name, false);
                }
                String facilityCategoryValue = fastPassNonStandardAvailableFacility.getFacilityCategoryValue();
                if (facilityCategoryValue != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, facilityCategoryValue, false);
                }
                W<RealmString> images = fastPassNonStandardAvailableFacility.getImages();
                if (images != null) {
                    OsList osList = new OsList(tableN1.v(jCreateRow), aVar.h);
                    for (RealmString realmString : images) {
                        Long lValueOf = map.get(realmString);
                        if (lValueOf == null) {
                            lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.gn(m, realmString, map));
                        }
                        osList.k(lValueOf.longValue());
                    }
                }
                String thumbnail = fastPassNonStandardAvailableFacility.getThumbnail();
                if (thumbnail != null) {
                    Table.nativeSetString(nativePtr, aVar.i, jCreateRow, thumbnail, false);
                }
                String parkTypeValue = fastPassNonStandardAvailableFacility.getParkTypeValue();
                if (parkTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.j, jCreateRow, parkTypeValue, false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long ln(M m, FastPassNonStandardAvailableFacility fastPassNonStandardAvailableFacility, Map<Z, Long> map) {
        if ((fastPassNonStandardAvailableFacility instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(fastPassNonStandardAvailableFacility)) {
            io.realm.internal.o oVar = (io.realm.internal.o) fastPassNonStandardAvailableFacility;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(FastPassNonStandardAvailableFacility.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FastPassNonStandardAvailableFacility.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(fastPassNonStandardAvailableFacility, Long.valueOf(jCreateRow));
        String code = fastPassNonStandardAvailableFacility.getCode();
        if (code != null) {
            Table.nativeSetString(nativePtr, aVar.e, jCreateRow, code, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
        }
        String name = fastPassNonStandardAvailableFacility.getName();
        if (name != null) {
            Table.nativeSetString(nativePtr, aVar.f, jCreateRow, name, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        String facilityCategoryValue = fastPassNonStandardAvailableFacility.getFacilityCategoryValue();
        if (facilityCategoryValue != null) {
            Table.nativeSetString(nativePtr, aVar.g, jCreateRow, facilityCategoryValue, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        }
        OsList osList = new OsList(tableN1.v(jCreateRow), aVar.h);
        W<RealmString> images = fastPassNonStandardAvailableFacility.getImages();
        if (images == null || images.size() != osList.Y()) {
            osList.K();
            if (images != null) {
                for (RealmString realmString : images) {
                    Long lValueOf = map.get(realmString);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString, map));
                    }
                    osList.k(lValueOf.longValue());
                }
            }
        } else {
            int size = images.size();
            for (int i = 0; i < size; i++) {
                RealmString realmString2 = images.get(i);
                Long lValueOf2 = map.get(realmString2);
                if (lValueOf2 == null) {
                    lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString2, map));
                }
                osList.V(i, lValueOf2.longValue());
            }
        }
        String thumbnail = fastPassNonStandardAvailableFacility.getThumbnail();
        if (thumbnail != null) {
            Table.nativeSetString(nativePtr, aVar.i, jCreateRow, thumbnail, false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.i, jCreateRow, false);
        }
        String parkTypeValue = fastPassNonStandardAvailableFacility.getParkTypeValue();
        if (parkTypeValue != null) {
            Table.nativeSetString(nativePtr, aVar.j, jCreateRow, parkTypeValue, false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.j, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void mn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table table;
        long j2;
        long j3;
        long j4;
        Table tableN1 = m.n1(FastPassNonStandardAvailableFacility.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(FastPassNonStandardAvailableFacility.class);
        while (it.hasNext()) {
            FastPassNonStandardAvailableFacility fastPassNonStandardAvailableFacility = (FastPassNonStandardAvailableFacility) it.next();
            if (!map.containsKey(fastPassNonStandardAvailableFacility)) {
                if ((fastPassNonStandardAvailableFacility instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(fastPassNonStandardAvailableFacility)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) fastPassNonStandardAvailableFacility;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(fastPassNonStandardAvailableFacility, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(fastPassNonStandardAvailableFacility, Long.valueOf(jCreateRow));
                String code = fastPassNonStandardAvailableFacility.getCode();
                if (code != null) {
                    Table.nativeSetString(nativePtr, aVar.e, jCreateRow, code, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.e, jCreateRow, false);
                }
                String name = fastPassNonStandardAvailableFacility.getName();
                if (name != null) {
                    Table.nativeSetString(nativePtr, aVar.f, jCreateRow, name, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                String facilityCategoryValue = fastPassNonStandardAvailableFacility.getFacilityCategoryValue();
                if (facilityCategoryValue != null) {
                    Table.nativeSetString(nativePtr, aVar.g, jCreateRow, facilityCategoryValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
                OsList osList = new OsList(tableN1.v(jCreateRow), aVar.h);
                W<RealmString> images = fastPassNonStandardAvailableFacility.getImages();
                if (images == null || images.size() != osList.Y()) {
                    table = tableN1;
                    j2 = nativePtr;
                    j3 = jCreateRow;
                    osList.K();
                    if (images != null) {
                        for (RealmString realmString : images) {
                            Long lValueOf = map.get(realmString);
                            if (lValueOf == null) {
                                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString, map));
                            }
                            osList.k(lValueOf.longValue());
                        }
                    }
                } else {
                    int size = images.size();
                    int i = 0;
                    while (i < size) {
                        RealmString realmString2 = images.get(i);
                        Long lValueOf2 = map.get(realmString2);
                        if (lValueOf2 == null) {
                            lValueOf2 = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_realm_primitives_RealmStringRealmProxy.in(m, realmString2, map));
                        }
                        osList.V(i, lValueOf2.longValue());
                        i++;
                        images = images;
                        tableN1 = tableN1;
                        nativePtr = nativePtr;
                        jCreateRow = jCreateRow;
                    }
                    table = tableN1;
                    j2 = nativePtr;
                    j3 = jCreateRow;
                }
                String thumbnail = fastPassNonStandardAvailableFacility.getThumbnail();
                if (thumbnail != null) {
                    nativePtr = j2;
                    j4 = j3;
                    Table.nativeSetString(nativePtr, aVar.i, j4, thumbnail, false);
                } else {
                    nativePtr = j2;
                    j4 = j3;
                    Table.nativeSetNull(nativePtr, aVar.i, j4, false);
                }
                String parkTypeValue = fastPassNonStandardAvailableFacility.getParkTypeValue();
                if (parkTypeValue != null) {
                    Table.nativeSetString(nativePtr, aVar.j, j4, parkTypeValue, false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.j, j4, false);
                }
                tableN1 = table;
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardAvailableFacilityRealmProxy nn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(FastPassNonStandardAvailableFacility.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardAvailableFacilityRealmProxy jp_tokyodisneyresort_portalapp_domain_data_fastpassnonstandardavailablefacilityrealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_FastPassNonStandardAvailableFacilityRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_fastpassnonstandardavailablefacilityrealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardAvailableFacility, io.realm.InterfaceC1504e2
    /* JADX INFO: renamed from: Ci */
    public String getCode() {
        this.h.e().i();
        return this.h.f().O(this.g.e);
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.h != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.g = (a) dVar.c();
        J<FastPassNonStandardAvailableFacility> j2 = new J<>(this);
        this.h = j2;
        j2.m(dVar.e());
        this.h.n(dVar.f());
        this.h.j(dVar.b());
        this.h.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardAvailableFacility, io.realm.InterfaceC1504e2
    /* JADX INFO: renamed from: O */
    public String getThumbnail() {
        this.h.e().i();
        return this.h.f().O(this.g.i);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardAvailableFacility, io.realm.InterfaceC1504e2
    public void Oj(String str) {
        if (!this.h.g()) {
            this.h.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'code' to null.");
            }
            this.h.f().a(this.g.e, str);
            return;
        }
        if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'code' to null.");
            }
            qVarF.b().O(this.g.e, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardAvailableFacility, io.realm.InterfaceC1504e2
    public void S(String str) {
        if (!this.h.g()) {
            this.h.e().i();
            if (str == null) {
                this.h.f().n(this.g.i);
                return;
            } else {
                this.h.f().a(this.g.i, str);
                return;
            }
        }
        if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            if (str == null) {
                qVarF.b().N(this.g.i, qVarF.T(), true);
            } else {
                qVarF.b().O(this.g.i, qVarF.T(), str, true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardAvailableFacility, io.realm.InterfaceC1504e2
    public void U(W<RealmString> w) {
        int i = 0;
        if (this.h.g()) {
            if (!this.h.c() || this.h.d().contains("images")) {
                return;
            }
            if (w != null && !w.w()) {
                M m = (M) this.h.e();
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
        this.h.e().i();
        OsList osListG = this.h.f().G(this.g.h);
        if (w != null && w.size() == osListG.Y()) {
            int size = w.size();
            while (i < size) {
                Z z = (RealmString) w.get(i);
                this.h.b(z);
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
            this.h.b(z2);
            osListG.k(((io.realm.internal.o) z2).wd().f().T());
            i++;
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardAvailableFacility, io.realm.InterfaceC1504e2
    /* JADX INFO: renamed from: U0 */
    public String getFacilityCategoryValue() {
        this.h.e().i();
        return this.h.f().O(this.g.g);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardAvailableFacility, io.realm.InterfaceC1504e2
    public void V0(String str) {
        if (!this.h.g()) {
            this.h.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityCategoryValue' to null.");
            }
            this.h.f().a(this.g.g, str);
            return;
        }
        if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'facilityCategoryValue' to null.");
            }
            qVarF.b().O(this.g.g, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardAvailableFacility, io.realm.InterfaceC1504e2
    /* JADX INFO: renamed from: Z */
    public W<RealmString> getImages() {
        this.h.e().i();
        W<RealmString> w = this.i;
        if (w != null) {
            return w;
        }
        W<RealmString> w2 = new W<>(RealmString.class, this.h.f().G(this.g.h), this.h.e());
        this.i = w2;
        return w2;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardAvailableFacility, io.realm.InterfaceC1504e2
    public void b(String str) {
        if (!this.h.g()) {
            this.h.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'name' to null.");
            }
            this.h.f().a(this.g.f, str);
            return;
        }
        if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'name' to null.");
            }
            qVarF.b().O(this.g.f, qVarF.T(), str, true);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardAvailableFacility, io.realm.InterfaceC1504e2
    /* JADX INFO: renamed from: c */
    public String getName() {
        this.h.e().i();
        return this.h.f().O(this.g.f);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardAvailableFacility, io.realm.InterfaceC1504e2
    /* JADX INFO: renamed from: k */
    public String getParkTypeValue() {
        this.h.e().i();
        return this.h.f().O(this.g.j);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardAvailableFacility, io.realm.InterfaceC1504e2
    public void l(String str) {
        if (!this.h.g()) {
            this.h.e().i();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'parkTypeValue' to null.");
            }
            this.h.f().a(this.g.j, str);
            return;
        }
        if (this.h.c()) {
            io.realm.internal.q qVarF = this.h.f();
            if (str == null) {
                throw new IllegalArgumentException("Trying to set non-nullable field 'parkTypeValue' to null.");
            }
            qVarF.b().O(this.g.j, qVarF.T(), str, true);
        }
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.h;
    }
}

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
import jp.tokyodisneyresort.portalapp.domain.data.RestaurantPrice;
import jp.tokyodisneyresort.portalapp.domain.data.TimeDivision;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_data_RestaurantPriceRealmProxy extends RestaurantPrice implements io.realm.internal.o, F3 {
    private static final OsObjectSchemaInfo f = gn();
    private a d;
    private J<RestaurantPrice> e;

    static final class a extends io.realm.internal.c {
        long e;
        long f;
        long g;

        a(OsSchemaInfo osSchemaInfo) {
            super(3);
            OsObjectSchemaInfo osObjectSchemaInfoB = osSchemaInfo.b("RestaurantPrice");
            this.e = a("timeDivision", "timeDivision", osObjectSchemaInfoB);
            this.f = a("lower", "lower", osObjectSchemaInfoB);
            this.g = a("upper", "upper", osObjectSchemaInfoB);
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

    jp_tokyodisneyresort_portalapp_domain_data_RestaurantPriceRealmProxy() {
        this.e.k();
    }

    public static RestaurantPrice cn(M m, a aVar, RestaurantPrice restaurantPrice, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(restaurantPrice);
        if (oVar != null) {
            return (RestaurantPrice) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(RestaurantPrice.class), set);
        osObjectBuilder.h1(aVar.f, restaurantPrice.getLower());
        osObjectBuilder.h1(aVar.g, restaurantPrice.getUpper());
        jp_tokyodisneyresort_portalapp_domain_data_RestaurantPriceRealmProxy jp_tokyodisneyresort_portalapp_domain_data_restaurantpricerealmproxyMn = mn(m, osObjectBuilder.o1());
        map.put(restaurantPrice, jp_tokyodisneyresort_portalapp_domain_data_restaurantpricerealmproxyMn);
        TimeDivision timeDivision = restaurantPrice.getTimeDivision();
        if (timeDivision == null) {
            jp_tokyodisneyresort_portalapp_domain_data_restaurantpricerealmproxyMn.hb(null);
            return jp_tokyodisneyresort_portalapp_domain_data_restaurantpricerealmproxyMn;
        }
        TimeDivision timeDivision2 = (TimeDivision) map.get(timeDivision);
        if (timeDivision2 != null) {
            jp_tokyodisneyresort_portalapp_domain_data_restaurantpricerealmproxyMn.hb(timeDivision2);
            return jp_tokyodisneyresort_portalapp_domain_data_restaurantpricerealmproxyMn;
        }
        jp_tokyodisneyresort_portalapp_domain_data_restaurantpricerealmproxyMn.hb(jp_tokyodisneyresort_portalapp_domain_data_TimeDivisionRealmProxy.bn(m, (jp_tokyodisneyresort_portalapp_domain_data_TimeDivisionRealmProxy.a) m.Y().h(TimeDivision.class), timeDivision, z, map, set));
        return jp_tokyodisneyresort_portalapp_domain_data_restaurantpricerealmproxyMn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static RestaurantPrice dn(M m, a aVar, RestaurantPrice restaurantPrice, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((restaurantPrice instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(restaurantPrice)) {
            io.realm.internal.o oVar = (io.realm.internal.o) restaurantPrice;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return restaurantPrice;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(restaurantPrice);
        return z2 != null ? (RestaurantPrice) z2 : cn(m, aVar, restaurantPrice, z, map, set);
    }

    public static a en(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static RestaurantPrice fn(RestaurantPrice restaurantPrice, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        RestaurantPrice restaurantPrice2;
        if (i > i2 || restaurantPrice == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(restaurantPrice);
        if (aVar == null) {
            restaurantPrice2 = new RestaurantPrice();
            map.put(restaurantPrice, new io.realm.internal.o.a<>(i, restaurantPrice2));
        } else {
            if (i >= aVar.a) {
                return (RestaurantPrice) aVar.b;
            }
            RestaurantPrice restaurantPrice3 = (RestaurantPrice) aVar.b;
            aVar.a = i;
            restaurantPrice2 = restaurantPrice3;
        }
        restaurantPrice2.hb(jp_tokyodisneyresort_portalapp_domain_data_TimeDivisionRealmProxy.dn(restaurantPrice.getTimeDivision(), i + 1, i2, map));
        restaurantPrice2.ej(restaurantPrice.getLower());
        restaurantPrice2.Pg(restaurantPrice.getUpper());
        return restaurantPrice2;
    }

    private static OsObjectSchemaInfo gn() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "RestaurantPrice", false, 3, 0);
        bVar.a("", "timeDivision", RealmFieldType.OBJECT, "TimeDivision");
        RealmFieldType realmFieldType = RealmFieldType.INTEGER;
        bVar.b("", "lower", realmFieldType, false, false, false);
        bVar.b("", "upper", realmFieldType, false, false, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo hn() {
        return f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long in(M m, RestaurantPrice restaurantPrice, Map<Z, Long> map) {
        if ((restaurantPrice instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(restaurantPrice)) {
            io.realm.internal.o oVar = (io.realm.internal.o) restaurantPrice;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(RestaurantPrice.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RestaurantPrice.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(restaurantPrice, Long.valueOf(jCreateRow));
        TimeDivision timeDivision = restaurantPrice.getTimeDivision();
        if (timeDivision != null) {
            Long lValueOf = map.get(timeDivision);
            if (lValueOf == null) {
                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_TimeDivisionRealmProxy.gn(m, timeDivision, map));
            }
            Table.nativeSetLink(nativePtr, aVar.e, jCreateRow, lValueOf.longValue(), false);
        }
        Integer lower = restaurantPrice.getLower();
        if (lower != null) {
            Table.nativeSetLong(nativePtr, aVar.f, jCreateRow, lower.longValue(), false);
        }
        Integer upper = restaurantPrice.getUpper();
        if (upper != null) {
            Table.nativeSetLong(nativePtr, aVar.g, jCreateRow, upper.longValue(), false);
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void jn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(RestaurantPrice.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RestaurantPrice.class);
        while (it.hasNext()) {
            RestaurantPrice restaurantPrice = (RestaurantPrice) it.next();
            if (!map.containsKey(restaurantPrice)) {
                if ((restaurantPrice instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(restaurantPrice)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) restaurantPrice;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(restaurantPrice, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(restaurantPrice, Long.valueOf(jCreateRow));
                TimeDivision timeDivision = restaurantPrice.getTimeDivision();
                if (timeDivision != null) {
                    Long lValueOf = map.get(timeDivision);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_TimeDivisionRealmProxy.gn(m, timeDivision, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.e, jCreateRow, lValueOf.longValue(), false);
                }
                Integer lower = restaurantPrice.getLower();
                if (lower != null) {
                    Table.nativeSetLong(nativePtr, aVar.f, jCreateRow, lower.longValue(), false);
                }
                Integer upper = restaurantPrice.getUpper();
                if (upper != null) {
                    Table.nativeSetLong(nativePtr, aVar.g, jCreateRow, upper.longValue(), false);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long kn(M m, RestaurantPrice restaurantPrice, Map<Z, Long> map) {
        if ((restaurantPrice instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(restaurantPrice)) {
            io.realm.internal.o oVar = (io.realm.internal.o) restaurantPrice;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(RestaurantPrice.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RestaurantPrice.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(restaurantPrice, Long.valueOf(jCreateRow));
        TimeDivision timeDivision = restaurantPrice.getTimeDivision();
        if (timeDivision != null) {
            Long lValueOf = map.get(timeDivision);
            if (lValueOf == null) {
                lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_TimeDivisionRealmProxy.in(m, timeDivision, map));
            }
            Table.nativeSetLink(nativePtr, aVar.e, jCreateRow, lValueOf.longValue(), false);
        } else {
            Table.nativeNullifyLink(nativePtr, aVar.e, jCreateRow);
        }
        Integer lower = restaurantPrice.getLower();
        if (lower != null) {
            Table.nativeSetLong(nativePtr, aVar.f, jCreateRow, lower.longValue(), false);
        } else {
            Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
        }
        Integer upper = restaurantPrice.getUpper();
        if (upper != null) {
            Table.nativeSetLong(nativePtr, aVar.g, jCreateRow, upper.longValue(), false);
            return jCreateRow;
        }
        Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void ln(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(RestaurantPrice.class);
        long nativePtr = tableN1.getNativePtr();
        a aVar = (a) m.Y().h(RestaurantPrice.class);
        while (it.hasNext()) {
            RestaurantPrice restaurantPrice = (RestaurantPrice) it.next();
            if (!map.containsKey(restaurantPrice)) {
                if ((restaurantPrice instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(restaurantPrice)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) restaurantPrice;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(restaurantPrice, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(restaurantPrice, Long.valueOf(jCreateRow));
                TimeDivision timeDivision = restaurantPrice.getTimeDivision();
                if (timeDivision != null) {
                    Long lValueOf = map.get(timeDivision);
                    if (lValueOf == null) {
                        lValueOf = Long.valueOf(jp_tokyodisneyresort_portalapp_domain_data_TimeDivisionRealmProxy.in(m, timeDivision, map));
                    }
                    Table.nativeSetLink(nativePtr, aVar.e, jCreateRow, lValueOf.longValue(), false);
                } else {
                    Table.nativeNullifyLink(nativePtr, aVar.e, jCreateRow);
                }
                Integer lower = restaurantPrice.getLower();
                if (lower != null) {
                    Table.nativeSetLong(nativePtr, aVar.f, jCreateRow, lower.longValue(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.f, jCreateRow, false);
                }
                Integer upper = restaurantPrice.getUpper();
                if (upper != null) {
                    Table.nativeSetLong(nativePtr, aVar.g, jCreateRow, upper.longValue(), false);
                } else {
                    Table.nativeSetNull(nativePtr, aVar.g, jCreateRow, false);
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_data_RestaurantPriceRealmProxy mn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(RestaurantPrice.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_data_RestaurantPriceRealmProxy jp_tokyodisneyresort_portalapp_domain_data_restaurantpricerealmproxy = new jp_tokyodisneyresort_portalapp_domain_data_RestaurantPriceRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_data_restaurantpricerealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantPrice, io.realm.F3
    /* JADX INFO: renamed from: If */
    public Integer getUpper() {
        this.e.e().i();
        if (this.e.f().k(this.d.g)) {
            return null;
        }
        return Integer.valueOf((int) this.e.f().E(this.d.g));
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.e != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.d = (a) dVar.c();
        J<RestaurantPrice> j = new J<>(this);
        this.e = j;
        j.m(dVar.e());
        this.e.n(dVar.f());
        this.e.j(dVar.b());
        this.e.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantPrice, io.realm.F3
    public void Pg(Integer num) {
        if (!this.e.g()) {
            this.e.e().i();
            if (num == null) {
                this.e.f().n(this.d.g);
                return;
            } else {
                this.e.f().j(this.d.g, num.intValue());
                return;
            }
        }
        if (this.e.c()) {
            io.realm.internal.q qVarF = this.e.f();
            if (num == null) {
                qVarF.b().N(this.d.g, qVarF.T(), true);
            } else {
                qVarF.b().M(this.d.g, qVarF.T(), num.intValue(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantPrice, io.realm.F3
    /* JADX INFO: renamed from: ak */
    public TimeDivision getTimeDivision() {
        this.e.e().i();
        if (this.e.f().N(this.d.e)) {
            return null;
        }
        return (TimeDivision) this.e.e().Q(TimeDivision.class, this.e.f().q(this.d.e), false, Collections.EMPTY_LIST);
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantPrice, io.realm.F3
    public void ej(Integer num) {
        if (!this.e.g()) {
            this.e.e().i();
            if (num == null) {
                this.e.f().n(this.d.f);
                return;
            } else {
                this.e.f().j(this.d.f, num.intValue());
                return;
            }
        }
        if (this.e.c()) {
            io.realm.internal.q qVarF = this.e.f();
            if (num == null) {
                qVarF.b().N(this.d.f, qVarF.T(), true);
            } else {
                qVarF.b().M(this.d.f, qVarF.T(), num.intValue(), true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantPrice, io.realm.F3
    public void hb(TimeDivision timeDivision) {
        AbstractC1490c0 abstractC1490c0;
        M m = (M) this.e.e();
        if (!this.e.g()) {
            this.e.e().i();
            if (timeDivision == 0) {
                this.e.f().J(this.d.e);
                return;
            } else {
                this.e.b(timeDivision);
                this.e.f().i(this.d.e, ((io.realm.internal.o) timeDivision).wd().f().T());
                return;
            }
        }
        if (this.e.c()) {
            if (this.e.d().contains("timeDivision")) {
                abstractC1490c0 = timeDivision;
                return;
            }
            if (timeDivision != 0) {
                boolean zWm = AbstractC1490c0.Wm(timeDivision);
                abstractC1490c0 = timeDivision;
                if (!zWm) {
                    abstractC1490c0 = (TimeDivision) m.b1(timeDivision, new EnumC1610u[0]);
                }
            }
            io.realm.internal.q qVarF = this.e.f();
            if (abstractC1490c0 == 0) {
                qVarF.J(this.d.e);
            } else {
                this.e.b(abstractC1490c0);
                qVarF.b().L(this.d.e, qVarF.T(), ((io.realm.internal.o) abstractC1490c0).wd().f().T(), true);
            }
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.data.RestaurantPrice, io.realm.F3
    /* JADX INFO: renamed from: qb */
    public Integer getLower() {
        this.e.e().i();
        if (this.e.f().k(this.d.f)) {
            return null;
        }
        return Integer.valueOf((int) this.e.f().E(this.d.f));
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.e;
    }
}

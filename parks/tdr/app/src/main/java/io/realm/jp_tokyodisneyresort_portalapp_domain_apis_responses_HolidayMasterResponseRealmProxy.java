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
import jp.tokyodisneyresort.portalapp.domain.apis.responses.HolidayMasterResponse;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class jp_tokyodisneyresort_portalapp_domain_apis_responses_HolidayMasterResponseRealmProxy extends HolidayMasterResponse implements io.realm.internal.o, C0 {
    private static final OsObjectSchemaInfo e = en();
    private a b;
    private J<HolidayMasterResponse> c;
    private W<Date> d;

    static final class a extends io.realm.internal.c {
        long e;

        a(OsSchemaInfo osSchemaInfo) {
            super(1);
            this.e = a("holidays", "holidays", osSchemaInfo.b("HolidayMasterResponse"));
        }

        @Override // io.realm.internal.c
        protected final void b(io.realm.internal.c cVar, io.realm.internal.c cVar2) {
            ((a) cVar2).e = ((a) cVar).e;
        }
    }

    jp_tokyodisneyresort_portalapp_domain_apis_responses_HolidayMasterResponseRealmProxy() {
        this.c.k();
    }

    public static HolidayMasterResponse an(M m, a aVar, HolidayMasterResponse holidayMasterResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        io.realm.internal.o oVar = map.get(holidayMasterResponse);
        if (oVar != null) {
            return (HolidayMasterResponse) oVar;
        }
        OsObjectBuilder osObjectBuilder = new OsObjectBuilder(m.n1(HolidayMasterResponse.class), set);
        osObjectBuilder.e1(aVar.e, holidayMasterResponse.getHolidays());
        jp_tokyodisneyresort_portalapp_domain_apis_responses_HolidayMasterResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_holidaymasterresponserealmproxyKn = kn(m, osObjectBuilder.o1());
        map.put(holidayMasterResponse, jp_tokyodisneyresort_portalapp_domain_apis_responses_holidaymasterresponserealmproxyKn);
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_holidaymasterresponserealmproxyKn;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static HolidayMasterResponse bn(M m, a aVar, HolidayMasterResponse holidayMasterResponse, boolean z, Map<Z, io.realm.internal.o> map, Set<EnumC1610u> set) {
        if ((holidayMasterResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(holidayMasterResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) holidayMasterResponse;
            if (oVar.wd().e() != null) {
                AbstractC1477a abstractC1477aE = oVar.wd().e();
                if (abstractC1477aE.b != m.b) {
                    throw new IllegalArgumentException("Objects which belong to Realm instances in other threads cannot be copied into this Realm instance.");
                }
                if (abstractC1477aE.getPath().equals(m.getPath())) {
                    return holidayMasterResponse;
                }
            }
        }
        AbstractC1477a.k.get();
        Z z2 = (io.realm.internal.o) map.get(holidayMasterResponse);
        return z2 != null ? (HolidayMasterResponse) z2 : an(m, aVar, holidayMasterResponse, z, map, set);
    }

    public static a cn(OsSchemaInfo osSchemaInfo) {
        return new a(osSchemaInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static HolidayMasterResponse dn(HolidayMasterResponse holidayMasterResponse, int i, int i2, Map<Z, io.realm.internal.o.a<Z>> map) {
        HolidayMasterResponse holidayMasterResponse2;
        if (i > i2 || holidayMasterResponse == 0) {
            return null;
        }
        io.realm.internal.o.a<Z> aVar = map.get(holidayMasterResponse);
        if (aVar == null) {
            holidayMasterResponse2 = new HolidayMasterResponse();
            map.put(holidayMasterResponse, new io.realm.internal.o.a<>(i, holidayMasterResponse2));
        } else {
            if (i >= aVar.a) {
                return (HolidayMasterResponse) aVar.b;
            }
            HolidayMasterResponse holidayMasterResponse3 = (HolidayMasterResponse) aVar.b;
            aVar.a = i;
            holidayMasterResponse2 = holidayMasterResponse3;
        }
        holidayMasterResponse2.Hd(new W<>());
        holidayMasterResponse2.getHolidays().addAll(holidayMasterResponse.getHolidays());
        return holidayMasterResponse2;
    }

    private static OsObjectSchemaInfo en() {
        OsObjectSchemaInfo.b bVar = new OsObjectSchemaInfo.b("", "HolidayMasterResponse", false, 1, 0);
        bVar.c("", "holidays", RealmFieldType.DATE_LIST, false);
        return bVar.d();
    }

    public static OsObjectSchemaInfo fn() {
        return e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long gn(M m, HolidayMasterResponse holidayMasterResponse, Map<Z, Long> map) {
        if ((holidayMasterResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(holidayMasterResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) holidayMasterResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(HolidayMasterResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(HolidayMasterResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(holidayMasterResponse, Long.valueOf(jCreateRow));
        W<Date> holidays = holidayMasterResponse.getHolidays();
        if (holidays != null) {
            OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
            for (Date date : holidays) {
                if (date == null) {
                    osList.h();
                } else {
                    osList.c(date);
                }
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void hn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(HolidayMasterResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(HolidayMasterResponse.class);
        while (it.hasNext()) {
            HolidayMasterResponse holidayMasterResponse = (HolidayMasterResponse) it.next();
            if (!map.containsKey(holidayMasterResponse)) {
                if ((holidayMasterResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(holidayMasterResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) holidayMasterResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(holidayMasterResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(holidayMasterResponse, Long.valueOf(jCreateRow));
                W<Date> holidays = holidayMasterResponse.getHolidays();
                if (holidays != null) {
                    OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
                    for (Date date : holidays) {
                        if (date == null) {
                            osList.h();
                        } else {
                            osList.c(date);
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long in(M m, HolidayMasterResponse holidayMasterResponse, Map<Z, Long> map) {
        if ((holidayMasterResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(holidayMasterResponse)) {
            io.realm.internal.o oVar = (io.realm.internal.o) holidayMasterResponse;
            if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                return oVar.wd().f().T();
            }
        }
        Table tableN1 = m.n1(HolidayMasterResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(HolidayMasterResponse.class);
        long jCreateRow = OsObject.createRow(tableN1);
        map.put(holidayMasterResponse, Long.valueOf(jCreateRow));
        OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
        osList.K();
        W<Date> holidays = holidayMasterResponse.getHolidays();
        if (holidays != null) {
            for (Date date : holidays) {
                if (date == null) {
                    osList.h();
                } else {
                    osList.c(date);
                }
            }
        }
        return jCreateRow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void jn(M m, Iterator<? extends Z> it, Map<Z, Long> map) {
        Table tableN1 = m.n1(HolidayMasterResponse.class);
        tableN1.getNativePtr();
        a aVar = (a) m.Y().h(HolidayMasterResponse.class);
        while (it.hasNext()) {
            HolidayMasterResponse holidayMasterResponse = (HolidayMasterResponse) it.next();
            if (!map.containsKey(holidayMasterResponse)) {
                if ((holidayMasterResponse instanceof io.realm.internal.o) && !AbstractC1490c0.Vm(holidayMasterResponse)) {
                    io.realm.internal.o oVar = (io.realm.internal.o) holidayMasterResponse;
                    if (oVar.wd().e() != null && oVar.wd().e().getPath().equals(m.getPath())) {
                        map.put(holidayMasterResponse, Long.valueOf(oVar.wd().f().T()));
                    }
                }
                long jCreateRow = OsObject.createRow(tableN1);
                map.put(holidayMasterResponse, Long.valueOf(jCreateRow));
                OsList osList = new OsList(tableN1.v(jCreateRow), aVar.e);
                osList.K();
                W<Date> holidays = holidayMasterResponse.getHolidays();
                if (holidays != null) {
                    for (Date date : holidays) {
                        if (date == null) {
                            osList.h();
                        } else {
                            osList.c(date);
                        }
                    }
                }
            }
        }
    }

    static jp_tokyodisneyresort_portalapp_domain_apis_responses_HolidayMasterResponseRealmProxy kn(AbstractC1477a abstractC1477a, io.realm.internal.q qVar) {
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        dVar.g(abstractC1477a, qVar, abstractC1477a.Y().h(HolidayMasterResponse.class), false, Collections.EMPTY_LIST);
        jp_tokyodisneyresort_portalapp_domain_apis_responses_HolidayMasterResponseRealmProxy jp_tokyodisneyresort_portalapp_domain_apis_responses_holidaymasterresponserealmproxy = new jp_tokyodisneyresort_portalapp_domain_apis_responses_HolidayMasterResponseRealmProxy();
        dVar.a();
        return jp_tokyodisneyresort_portalapp_domain_apis_responses_holidaymasterresponserealmproxy;
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.HolidayMasterResponse, io.realm.C0
    public void Hd(W<Date> w) {
        if (!this.c.g() || (this.c.c() && !this.c.d().contains("holidays"))) {
            this.c.e().i();
            OsList osListS = this.c.f().s(this.b.e, RealmFieldType.DATE_LIST);
            osListS.K();
            if (w == null) {
                return;
            }
            for (Date date : w) {
                if (date == null) {
                    osListS.h();
                } else {
                    osListS.c(date);
                }
            }
        }
    }

    @Override // io.realm.internal.o
    public void Ki() {
        if (this.c != null) {
            return;
        }
        AbstractC1477a.d dVar = AbstractC1477a.k.get();
        this.b = (a) dVar.c();
        J<HolidayMasterResponse> j = new J<>(this);
        this.c = j;
        j.m(dVar.e());
        this.c.n(dVar.f());
        this.c.j(dVar.b());
        this.c.l(dVar.d());
    }

    @Override // jp.tokyodisneyresort.portalapp.domain.apis.responses.HolidayMasterResponse, io.realm.C0
    /* JADX INFO: renamed from: V6 */
    public W<Date> getHolidays() {
        this.c.e().i();
        W<Date> w = this.d;
        if (w != null) {
            return w;
        }
        W<Date> w2 = new W<>(Date.class, this.c.f().s(this.b.e, RealmFieldType.DATE_LIST), this.c.e());
        this.d = w2;
        return w2;
    }

    @Override // io.realm.internal.o
    public J<?> wd() {
        return this.c;
    }
}

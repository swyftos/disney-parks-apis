package zs;

import au.a0;
import au.v;
import au.w;
import au.x;
import com.disney.wdpro.commons.config.Vendomatic;
import com.disney.wdpro.facility.model.Address;
import com.disney.wdpro.facility.model.FacilityDiscount;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.FacilityPolicy;
import com.disney.wdpro.facility.model.FacilityPrice;
import com.disney.wdpro.facility.model.MealPeriod;
import com.disney.wdpro.facility.model.MonetizationSection;
import com.disney.wdpro.facility.model.Schedule;
import com.google.common.collect.u0;
import et.FacilityCtaData;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class m {
    private final Address address;
    private ArrayList<FacilityFacet> facetList;
    private final ArrayList<FacilityDiscount> facilityDiscounts;
    private final ArrayList<FacilityPolicy> facilityPolicies;
    private final List<FacilityPrice> facilityPrices;
    private FacilityCtaData fdsCtaContent;
    private x finderItem;
    private final boolean isNdreEnabled;
    private final boolean isParkOpen;
    private final boolean isPrepaid;
    private final List<MealPeriod> mealPeriods;
    private MonetizationSection monetizationSection;
    private final String playAppDeepLink;
    private final ArrayList<x> relatedFacilities;
    private ArrayList<Schedule> scheduleList;
    private ws.g schedulesEvent;
    private final ArrayList<a0> themeParks;
    private ws.i waitTimesEvent;

    public m(x xVar, List<x> list, List<Schedule> list2, List<MealPeriod> list3, boolean z, List<FacilityFacet> list4, List<a0> list5, List<FacilityPolicy> list6, List<FacilityDiscount> list7, Address address, boolean z2, List<FacilityPrice> list8, String str, Vendomatic vendomatic) {
        this.finderItem = xVar;
        this.address = address;
        this.isParkOpen = z2;
        this.facilityPolicies = u0.i(list6);
        this.facilityDiscounts = u0.i(list7);
        this.relatedFacilities = u0.i(list);
        this.scheduleList = u0.i(list2);
        this.mealPeriods = list3;
        this.isPrepaid = z;
        this.facetList = u0.i(list4);
        this.themeParks = u0.i(list5);
        this.facilityPrices = list8;
        this.playAppDeepLink = str;
        if (xVar instanceof v) {
            this.monetizationSection = ((v) xVar).f();
        }
        this.isNdreEnabled = vendomatic.isNDREEnabled();
    }

    public Address a() {
        return this.address;
    }

    public List<FacilityFacet> b() {
        return this.facetList;
    }

    public List<FacilityDiscount> c() {
        return this.facilityDiscounts;
    }

    public List<FacilityPolicy> d() {
        return this.facilityPolicies;
    }

    public w e() {
        return this.finderItem.F1();
    }

    public FacilityCtaData f() {
        return this.fdsCtaContent;
    }

    public x g() {
        return this.finderItem;
    }

    public List<MealPeriod> h() {
        return this.mealPeriods;
    }

    public MonetizationSection i() {
        MonetizationSection monetizationSection = this.monetizationSection;
        return monetizationSection == null ? new MonetizationSection.Builder().build() : monetizationSection;
    }

    public List<FacilityPrice> j() {
        return this.facilityPrices;
    }

    public List<x> k() {
        return this.relatedFacilities;
    }

    public ArrayList<Schedule> l() {
        return this.scheduleList;
    }

    public ws.g m() {
        return this.schedulesEvent;
    }

    public List<a0> n() {
        return this.themeParks;
    }

    public ws.i o() {
        return this.waitTimesEvent;
    }

    public boolean p() {
        return this.isNdreEnabled;
    }

    public void q(List<x> list) {
        for (x xVar : list) {
            au.d dVar = (au.d) xVar;
            if (!dVar.c().isEmpty() && dVar.c().equals(((au.d) this.finderItem).c())) {
                this.finderItem = xVar;
                return;
            }
        }
    }

    public void r(List<FacilityFacet> list) {
        this.facetList = u0.i(list);
    }

    public void s(FacilityCtaData facilityCtaData) {
        this.fdsCtaContent = facilityCtaData;
    }

    public void t(ws.g gVar) {
        this.schedulesEvent = gVar;
        this.scheduleList = (ArrayList) gVar.c(this.finderItem.q0());
    }

    public void u(ws.i iVar) {
        this.waitTimesEvent = iVar;
    }

    public boolean v() {
        return this.monetizationSection != null;
    }
}

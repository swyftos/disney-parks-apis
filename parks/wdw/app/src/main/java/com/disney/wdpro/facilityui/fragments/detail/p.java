package com.disney.wdpro.facilityui.fragments.detail;

import com.disney.wdpro.commons.config.Vendomatic;
import com.disney.wdpro.facility.model.Address;
import com.disney.wdpro.facility.model.FacilityDiscount;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.FacilityPolicy;
import com.disney.wdpro.facility.model.FacilityPrice;
import com.disney.wdpro.facility.model.MealPeriod;
import com.disney.wdpro.facility.model.MonetizationSection;
import com.disney.wdpro.facility.model.Schedule;
import com.google.common.collect.q1;
import gp.b0;
import gp.v;
import gp.w;
import gp.x;
import java.util.ArrayList;
import java.util.List;
import xo.FacilityCtaData;

/* JADX INFO: loaded from: classes3.dex */
public class p {
    private final Address address;
    private ArrayList<FacilityFacet> facetList;
    private final ArrayList<FacilityDiscount> facilityDiscounts;
    private final ArrayList<FacilityPolicy> facilityPolicies;
    private final List<FacilityPrice> facilityPrices;
    private FacilityCtaData fdsCtaContent;
    private x finderItem;
    private String headerText;
    private final boolean isNdreEnabled;
    private final boolean isParkOpen;
    private final boolean isPrepaid;
    private final List<MealPeriod> mealPeriods;
    private MonetizationSection monetizationSection;
    private final String playAppDeepLink;
    private final ArrayList<x> relatedFacilities;
    private ArrayList<Schedule> scheduleList;
    private com.disney.wdpro.facilityui.event.g schedulesEvent;
    private final ArrayList<b0> themeParks;
    private com.disney.wdpro.facilityui.event.i waitTimesEvent;

    public p(x xVar, List<x> list, List<Schedule> list2, List<MealPeriod> list3, boolean z, List<FacilityFacet> list4, List<b0> list5, List<FacilityPolicy> list6, List<FacilityDiscount> list7, Address address, boolean z2, List<FacilityPrice> list8, String str, Vendomatic vendomatic) {
        this.finderItem = xVar;
        this.address = address;
        this.isParkOpen = z2;
        this.facilityPolicies = q1.j(list6);
        this.facilityDiscounts = q1.j(list7);
        this.relatedFacilities = q1.j(list);
        this.scheduleList = q1.j(list2);
        this.mealPeriods = list3;
        this.isPrepaid = z;
        this.facetList = q1.j(list4);
        this.themeParks = q1.j(list5);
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
        return this.finderItem.getBuildingFacilityType();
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

    public com.disney.wdpro.facilityui.event.g m() {
        return this.schedulesEvent;
    }

    public List<b0> n() {
        return this.themeParks;
    }

    public com.disney.wdpro.facilityui.event.i o() {
        return this.waitTimesEvent;
    }

    public boolean p() {
        return this.isNdreEnabled;
    }

    public void q(List<x> list) {
        for (x xVar : list) {
            gp.d dVar = (gp.d) xVar;
            if (!dVar.c().isEmpty() && dVar.c().equals(((gp.d) this.finderItem).c())) {
                this.finderItem = xVar;
                return;
            }
        }
    }

    public void r(List<FacilityFacet> list) {
        this.facetList = q1.j(list);
    }

    public void s(FacilityCtaData facilityCtaData) {
        this.fdsCtaContent = facilityCtaData;
    }

    public void t(com.disney.wdpro.facilityui.event.g gVar) {
        this.schedulesEvent = gVar;
        this.scheduleList = (ArrayList) gVar.c(this.finderItem.getBaseFacilityId());
    }

    public void u(com.disney.wdpro.facilityui.event.i iVar) {
        this.waitTimesEvent = iVar;
    }

    public boolean v() {
        return this.monetizationSection != null;
    }
}

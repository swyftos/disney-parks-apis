package com.disney.wdpro.facilityui.fragments.detail;

import android.text.TextUtils;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facility.model.Address;
import com.disney.wdpro.facility.model.FacilityDiscount;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.FacilityPrice;
import com.disney.wdpro.facility.model.MealPeriod;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facility.model.WaitTimeInfo;
import com.disney.wdpro.facilityui.activities.FinderDetailsActivity;
import com.disney.wdpro.facilityui.business.u;
import com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.a1;
import com.disney.wdpro.facilityui.n2;
import com.disney.wdpro.facilityui.util.i0;
import com.disney.wdpro.family_and_friends_ui.util.Constants;
import com.google.common.base.y;
import com.google.common.collect.h1;
import com.google.common.collect.n1;
import io.FacilityCtaData;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.tika.metadata.OfficeOpenXMLExtended;
import org.apache.tika.metadata.TikaCoreProperties;
import ro.v;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public class q implements com.disney.wdpro.commons.adapter.g {
    private static final String NO_FASTPASS_FOR_DISTRIBUTION = "FASTPASS is Not Available";
    private final List<String> backNavigationIdentifiers;
    private Set<String> ctaIdentifiersToHide = new HashSet();
    private final FinderDetailsActivity.b detailsContext;
    private final String entitlementId;
    private final ExpeditedAccessDataModel expeditedAccessDataModel;
    private final com.disney.wdpro.facilityui.manager.i facetCategoryConfig;
    private final u facilityLocationRule;
    private final String facilityName;
    private final com.disney.wdpro.facilityui.manager.k facilityTypeContainer;
    private final p finderDetailModel;
    private List<o70.a> forecastedWaitTimeModel;
    private final boolean hideRelatedLocationArea;
    private final boolean isFoundation;
    private final int locationSource;
    private final i0 schedulesFilter;
    private final x time;

    public q(p pVar, x xVar, i0 i0Var, com.disney.wdpro.facilityui.manager.k kVar, com.disney.wdpro.facilityui.manager.i iVar, u uVar, FinderDetailsActivity.b bVar, boolean z, int i, String str, List<String> list, boolean z2, ExpeditedAccessDataModel expeditedAccessDataModel, List<o70.a> list2, String str2, ArrayList<String> arrayList) {
        this.finderDetailModel = pVar;
        this.time = xVar;
        this.schedulesFilter = i0Var;
        this.facilityTypeContainer = kVar;
        this.facetCategoryConfig = iVar;
        this.facilityLocationRule = uVar;
        this.detailsContext = bVar;
        this.hideRelatedLocationArea = z;
        this.locationSource = i;
        this.facilityName = str;
        this.backNavigationIdentifiers = list;
        this.isFoundation = z2;
        this.expeditedAccessDataModel = expeditedAccessDataModel;
        this.forecastedWaitTimeModel = list2;
        this.entitlementId = str2;
        X(arrayList);
    }

    private String B(String str) {
        try {
            return String.valueOf(this.time.u(this.time.S(this.time.C().parse(str)).getTime()) - this.time.u(x.v().getTime()));
        } catch (ParseException unused) {
            return null;
        }
    }

    private void X(ArrayList<String> arrayList) {
        this.ctaIdentifiersToHide.addAll(com.disney.wdpro.facilityui.util.c.formatCTAsIdentifier(arrayList));
    }

    private String a(String str) {
        if (str == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder(str);
        int length = sb.length();
        boolean z = true;
        for (int i = 0; i < length; i++) {
            char cCharAt = sb.charAt(i);
            if (z) {
                if (Character.isLetter(cCharAt)) {
                    sb.setCharAt(i, Character.toTitleCase(cCharAt));
                    z = false;
                }
            } else if (Character.isLetter(cCharAt)) {
                sb.setCharAt(i, Character.toLowerCase(cCharAt));
            } else {
                z = true;
            }
        }
        return sb.toString().replace("_", Constants.WHITE_SPACE_STRING);
    }

    private String b(String str) {
        return x.g(str, this.time.z(), this.time.C());
    }

    public String A() {
        return this.finderDetailModel.i().getTitle();
    }

    public Map<String, String> C() {
        Object obj;
        Object obj2;
        HashMap map = new HashMap();
        ro.x xVarG = this.finderDetailModel.g();
        map.put("page.detailname", xVarG.getName());
        map.put("entity.type", a(xVarG.v1().name()));
        map.put("onesourceid", xVarG.getId().split(";")[0]);
        map.put("view.type", a1.ANALYTICS_VIEW_TYPE_VALUE);
        WaitTimeInfo waitTimeInfoH = this.finderDetailModel.o() != null ? this.finderDetailModel.o().h(xVarG.getId()) : null;
        if (this.finderDetailModel.v()) {
            obj = (TextUtils.isEmpty(this.finderDetailModel.i().getTitle()) && TextUtils.isEmpty(this.finderDetailModel.i().getSubtitle())) ? "0" : "1";
            obj2 = (TextUtils.isEmpty(this.finderDetailModel.i().getCtaTitle()) || TextUtils.isEmpty(this.finderDetailModel.i().getCtaDeeplink())) ? "0" : "1";
        } else {
            obj = "0";
            obj2 = obj;
        }
        map.put("steAppMon.header", obj);
        map.put("steAppMon.button", obj2);
        if (waitTimeInfoH == null || waitTimeInfoH.getFastPassStart() == null || waitTimeInfoH.getFastPassEnd() == null || waitTimeInfoH.getFastPassStart().isEmpty() || waitTimeInfoH.getFastPassEnd().isEmpty() || waitTimeInfoH.getFastPassStart().contains(NO_FASTPASS_FOR_DISTRIBUTION)) {
            map.put("fpreturn.time", "None Available");
            map.put("fpreturn.window", OfficeOpenXMLExtended.SECURITY_NONE);
        } else {
            String strB = b(waitTimeInfoH.getFastPassStart());
            String strB2 = B(strB);
            if (!TextUtils.isEmpty(strB2)) {
                map.put("fpreturn.time", strB);
                map.put("fpreturn.window", strB2);
            }
        }
        String str = (String) h1.g(n1.l(new String[]{xVarG.getAncestorThemePark(), xVarG.getAncestorResort(), xVarG.getAncestorEntertainmentVenue()}), com.google.common.base.u.j(), (Object) null);
        if (str != null && (xVarG instanceof v)) {
            String ancestorLand = xVarG.getAncestorLand();
            if (!TextUtils.isEmpty(ancestorLand)) {
                str = str + TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER + ancestorLand;
            }
        }
        map.put("location", str);
        map.put("refurb", v(Schedule.ScheduleType.REFURBISHMENT).isEmpty() ? "0" : "1");
        if (waitTimeInfoH != null) {
            map.put("closed", waitTimeInfoH.isDown() ? "1" : "0");
        }
        return map;
    }

    public boolean D(ro.j.a aVar) {
        return !g(aVar).isEmpty();
    }

    public boolean E(String str) {
        List<String> list = this.backNavigationIdentifiers;
        if (list == null || list.isEmpty()) {
            return false;
        }
        return this.backNavigationIdentifiers.contains(str);
    }

    public boolean F() {
        return H(ro.j.a.EA);
    }

    public boolean G() {
        return H(ro.j.a.EA_PLUS);
    }

    public boolean H(ro.j.a aVar) {
        String strI = i(aVar);
        List<FacilityFacet> listB = m().b();
        if (!listB.isEmpty() && !y.b(strI)) {
            Iterator<FacilityFacet> it = listB.iterator();
            while (it.hasNext()) {
                if (strI.equals(it.next().getFacetId())) {
                    return true;
                }
            }
        }
        return false;
    }

    public Boolean I() {
        return Boolean.valueOf(this.entitlementId != null);
    }

    public boolean J() {
        return this.isFoundation;
    }

    public boolean K() {
        return this.detailsContext == FinderDetailsActivity.b.MOBILE_ORDER;
    }

    public boolean L() {
        return H(ro.j.a.VQ);
    }

    public void M(List<ro.x> list) {
        p pVar = this.finderDetailModel;
        if (pVar != null) {
            pVar.q(list);
        }
    }

    public void N(List<FacilityFacet> list) {
        p pVar = this.finderDetailModel;
        if (pVar != null) {
            pVar.r(list);
        }
    }

    public void O(FacilityCtaData facilityCtaData) {
        p pVar = this.finderDetailModel;
        if (pVar != null) {
            pVar.s(facilityCtaData);
        }
    }

    public void P(com.disney.wdpro.facilityui.event.g gVar) {
        p pVar = this.finderDetailModel;
        if (pVar != null) {
            pVar.t(gVar);
        }
    }

    public void Q(com.disney.wdpro.facilityui.event.i iVar) {
        p pVar = this.finderDetailModel;
        if (pVar != null) {
            pVar.u(iVar);
        }
    }

    public boolean R() {
        return (c().isEmpty() && g(ro.j.a.INTERESTS).isEmpty() && this.finderDetailModel.d().isEmpty() && t() == -1) ? false : true;
    }

    public boolean S() {
        return !H(ro.j.a.HIDE_MAP) && this.finderDetailModel.g().hasCoordinates();
    }

    public boolean T() {
        if (this.finderDetailModel.p()) {
            return (s() == null && e() == null) ? false : true;
        }
        return false;
    }

    public boolean U() {
        return !v(Schedule.ScheduleType.OPERATING, Schedule.ScheduleType.PERFORMANCE_TIME, Schedule.ScheduleType.SPECIAL_TICKETING_EVENT, Schedule.ScheduleType.NO_PERFORMANCE).isEmpty();
    }

    public boolean V() {
        return !v(Schedule.ScheduleType.OPERATING, Schedule.ScheduleType.SPECIAL_TICKETING_EVENT).isEmpty();
    }

    public boolean W() {
        return this.finderDetailModel.v();
    }

    public List<ro.a> c() {
        return this.facetCategoryConfig.c(this.finderDetailModel.b());
    }

    public String d() {
        Address addressA = this.finderDetailModel.a();
        String str = "";
        if (addressA == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(addressA.getFirstLine());
        if (!y.b(addressA.getSecondLine())) {
            str = "\n" + addressA.getSecondLine();
        }
        sb.append(str);
        sb.append("\n");
        sb.append(addressA.getCity());
        sb.append(", ");
        sb.append(addressA.getState());
        if (!y.b(addressA.getPostalCode())) {
            sb.append(Constants.WHITE_SPACE_STRING);
            sb.append(addressA.getPostalCode());
        }
        return sb.toString();
    }

    public String e() {
        ro.x xVarN = n();
        if (xVarN instanceof v) {
            try {
                return ((v) xVarN).a().getReservableExperience().getHref();
            } catch (NullPointerException unused) {
            }
        }
        return null;
    }

    public ExpeditedAccessDataModel f() {
        return this.expeditedAccessDataModel;
    }

    public List<FacilityFacet> g(ro.j.a aVar) {
        return FacilityFacet.filterByCategory(this.finderDetailModel.b(), this.facetCategoryConfig.j(aVar));
    }

    public int getViewType() {
        return 0;
    }

    public String h(ro.j.a aVar) {
        return this.facetCategoryConfig.g(aVar);
    }

    public String i(ro.j.a aVar) {
        return this.facetCategoryConfig.j(aVar);
    }

    public List<FacilityFacet> j(ro.j.a aVar) {
        List<ro.j.a> listK = this.facetCategoryConfig.k(aVar);
        ArrayList arrayListI = n1.i();
        Iterator<ro.j.a> it = listK.iterator();
        while (it.hasNext()) {
            arrayListI.addAll(g(it.next()));
        }
        return arrayListI;
    }

    public List<FacilityDiscount> k() {
        return this.finderDetailModel.c();
    }

    public String l() {
        return this.facilityName;
    }

    public p m() {
        return this.finderDetailModel;
    }

    public ro.x n() {
        return this.finderDetailModel.g();
    }

    public List<o70.a> o() {
        return this.forecastedWaitTimeModel;
    }

    public Set<String> p() {
        return this.ctaIdentifiersToHide;
    }

    public String q() {
        return this.facilityLocationRule.c(this.finderDetailModel.g(), this.locationSource);
    }

    public List<MealPeriod> r() {
        return this.finderDetailModel.h();
    }

    public String s() {
        if (n() instanceof v) {
            return ((v) n()).g();
        }
        return null;
    }

    public int t() {
        List listFilterByCategory = FacilityFacet.filterByCategory(this.finderDetailModel.b(), i(ro.j.a.ACCESSIBILITY_PHYSICAL_CON));
        if (listFilterByCategory.isEmpty()) {
            return -1;
        }
        if (!FacilityFacet.filterById(listFilterByCategory, i(ro.j.a.HEALTH_CONCERNS)).isEmpty()) {
            return n2.cb_physical_considerations_health_advisory;
        }
        if (FacilityFacet.filterById(listFilterByCategory, i(ro.j.a.EXPECTANT_MOTHERS)).isEmpty()) {
            return -1;
        }
        return n2.cb_physical_considerations_expecting_mother;
    }

    public List<FacilityPrice> u() {
        return this.finderDetailModel.j();
    }

    public List<Schedule> v(Schedule.ScheduleType... scheduleTypeArr) {
        return this.schedulesFilter.c(this.time.w(), this.finderDetailModel.l(), scheduleTypeArr);
    }

    public List<Schedule> w() {
        return this.schedulesFilter.b(this.time.w(), this.finderDetailModel.l());
    }

    public String x() {
        return this.finderDetailModel.i().getCtaDeeplink();
    }

    public String y() {
        return this.finderDetailModel.i().getCtaTitle();
    }

    public String z() {
        return this.finderDetailModel.i().getSubtitle();
    }
}

package zs;

import android.text.TextUtils;
import au.v;
import com.disney.hkdlprofile.constants.HKDLProfileConstants;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facility.model.Address;
import com.disney.wdpro.facility.model.FacilityDiscount;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.FacilityPrice;
import com.disney.wdpro.facility.model.MealPeriod;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facility.model.WaitTimeInfo;
import com.disney.wdpro.facilityui.activities.FinderDetailsActivity;
import com.google.common.base.r;
import com.google.common.collect.r0;
import com.google.common.collect.u0;
import et.FacilityCtaData;
import gu.k0;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import ls.n2;
import qs.u;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class n implements com.disney.wdpro.commons.adapter.g {
    private final List<String> backNavigationIdentifiers;
    private Set<String> ctaIdentifiersToHide = new HashSet();
    private final FinderDetailsActivity.b detailsContext;
    private final String entitlementId;
    private final qt.h facetCategoryConfig;
    private final u facilityLocationRule;
    private final String facilityName;
    private final qt.j facilityTypeContainer;
    private final m finderDetailModel;
    private List<y70.a> forecastedWaitTimeModel;
    private final boolean hideRelatedLocationArea;
    private final boolean isFoundation;
    private final int locationSource;
    private final k0 schedulesFilter;
    private final x time;

    public n(m mVar, x xVar, k0 k0Var, qt.j jVar, qt.h hVar, u uVar, FinderDetailsActivity.b bVar, boolean z, int i, String str, List<String> list, boolean z2, a aVar, List<y70.a> list2, String str2, ArrayList<String> arrayList) {
        this.finderDetailModel = mVar;
        this.time = xVar;
        this.schedulesFilter = k0Var;
        this.facilityTypeContainer = jVar;
        this.facetCategoryConfig = hVar;
        this.facilityLocationRule = uVar;
        this.detailsContext = bVar;
        this.hideRelatedLocationArea = z;
        this.locationSource = i;
        this.facilityName = str;
        this.backNavigationIdentifiers = list;
        this.isFoundation = z2;
        this.forecastedWaitTimeModel = list2;
        this.entitlementId = str2;
        X(arrayList);
    }

    private String B(String str) {
        try {
            return String.valueOf(this.time.m(this.time.E(this.time.s().parse(str)).getTime()) - this.time.m(x.n().getTime()));
        } catch (ParseException unused) {
            return null;
        }
    }

    private void X(ArrayList<String> arrayList) {
        this.ctaIdentifiersToHide.addAll(gu.c.formatCTAsIdentifier(arrayList));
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
        return sb.toString().replace("_", " ");
    }

    private String b(String str) {
        return x.f(str, this.time.r(), this.time.s());
    }

    public String A() {
        return this.finderDetailModel.i().getTitle();
    }

    public Map<String, String> C() {
        Object obj;
        Object obj2;
        HashMap map = new HashMap();
        au.x xVarG = this.finderDetailModel.g();
        map.put("page.detailname", xVarG.getName());
        map.put("entity.type", a(xVarG.F1().name()));
        map.put("onesourceid", xVarG.getId().split(";")[0]);
        map.put("view.type", "Detail");
        WaitTimeInfo waitTimeInfoH = this.finderDetailModel.o() != null ? this.finderDetailModel.o().h(xVarG.getId()) : null;
        boolean zV = this.finderDetailModel.v();
        String str = HKDLProfileConstants.APIConstants.Cookie.SHOW_HYBRID_NAV_BAR;
        if (zV) {
            obj = (TextUtils.isEmpty(this.finderDetailModel.i().getTitle()) && TextUtils.isEmpty(this.finderDetailModel.i().getSubtitle())) ? HKDLProfileConstants.APIConstants.Cookie.HIDE_HYBRID_NAV_BAR : HKDLProfileConstants.APIConstants.Cookie.SHOW_HYBRID_NAV_BAR;
            obj2 = (TextUtils.isEmpty(this.finderDetailModel.i().getCtaTitle()) || TextUtils.isEmpty(this.finderDetailModel.i().getCtaDeeplink())) ? HKDLProfileConstants.APIConstants.Cookie.HIDE_HYBRID_NAV_BAR : HKDLProfileConstants.APIConstants.Cookie.SHOW_HYBRID_NAV_BAR;
        } else {
            obj = HKDLProfileConstants.APIConstants.Cookie.HIDE_HYBRID_NAV_BAR;
            obj2 = obj;
        }
        map.put("steAppMon.header", obj);
        map.put("steAppMon.button", obj2);
        if (waitTimeInfoH == null || waitTimeInfoH.getFastPassStart() == null || waitTimeInfoH.getFastPassEnd() == null || waitTimeInfoH.getFastPassStart().isEmpty() || waitTimeInfoH.getFastPassEnd().isEmpty() || waitTimeInfoH.getFastPassStart().contains("FASTPASS is Not Available")) {
            map.put("fpreturn.time", "None Available");
            map.put("fpreturn.window", "None");
        } else {
            String strB = b(waitTimeInfoH.getFastPassStart());
            String strB2 = B(strB);
            if (!TextUtils.isEmpty(strB2)) {
                map.put("fpreturn.time", strB);
                map.put("fpreturn.window", strB2);
            }
        }
        String str2 = (String) r0.f(u0.k(new String[]{xVarG.getAncestorThemePark(), xVarG.getAncestorResort(), xVarG.getAncestorEntertainmentVenue()}), r.h(), (Object) null);
        if (str2 != null && (xVarG instanceof v)) {
            String ancestorLand = xVarG.getAncestorLand();
            if (!TextUtils.isEmpty(ancestorLand)) {
                str2 = str2 + ":" + ancestorLand;
            }
        }
        map.put("location", str2);
        map.put("refurb", v(Schedule.ScheduleType.REFURBISHMENT).isEmpty() ? HKDLProfileConstants.APIConstants.Cookie.HIDE_HYBRID_NAV_BAR : HKDLProfileConstants.APIConstants.Cookie.SHOW_HYBRID_NAV_BAR);
        if (waitTimeInfoH != null) {
            if (!waitTimeInfoH.isDown()) {
                str = HKDLProfileConstants.APIConstants.Cookie.HIDE_HYBRID_NAV_BAR;
            }
            map.put("closed", str);
        }
        return map;
    }

    public boolean D(au.j.a aVar) {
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
        return H(au.j.a.EA);
    }

    public boolean G() {
        return H(au.j.a.EA_PLUS);
    }

    public boolean H(au.j.a aVar) {
        String strI = i(aVar);
        List<FacilityFacet> listB = m().b();
        if (!listB.isEmpty() && !com.google.common.base.v.b(strI)) {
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
        return H(au.j.a.VQ);
    }

    public void M(List<au.x> list) {
        m mVar = this.finderDetailModel;
        if (mVar != null) {
            mVar.q(list);
        }
    }

    public void N(List<FacilityFacet> list) {
        m mVar = this.finderDetailModel;
        if (mVar != null) {
            mVar.r(list);
        }
    }

    public void O(FacilityCtaData facilityCtaData) {
        m mVar = this.finderDetailModel;
        if (mVar != null) {
            mVar.s(facilityCtaData);
        }
    }

    public void P(ws.g gVar) {
        m mVar = this.finderDetailModel;
        if (mVar != null) {
            mVar.t(gVar);
        }
    }

    public void Q(ws.i iVar) {
        m mVar = this.finderDetailModel;
        if (mVar != null) {
            mVar.u(iVar);
        }
    }

    public boolean R() {
        return (c().isEmpty() && g(au.j.a.INTERESTS).isEmpty() && this.finderDetailModel.d().isEmpty() && t() == -1) ? false : true;
    }

    public boolean S() {
        return !H(au.j.a.HIDE_MAP) && this.finderDetailModel.g().hasCoordinates();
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

    public List<au.a> c() {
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
        if (!com.google.common.base.v.b(addressA.getSecondLine())) {
            str = "\n" + addressA.getSecondLine();
        }
        sb.append(str);
        sb.append("\n");
        sb.append(addressA.getCity());
        sb.append(", ");
        sb.append(addressA.getState());
        if (!com.google.common.base.v.b(addressA.getPostalCode())) {
            sb.append(" ");
            sb.append(addressA.getPostalCode());
        }
        return sb.toString();
    }

    public String e() {
        au.x xVarN = n();
        if (xVarN instanceof v) {
            try {
                return ((v) xVarN).a().getReservableExperience().getHref();
            } catch (NullPointerException unused) {
            }
        }
        return null;
    }

    public a f() {
        return null;
    }

    public List<FacilityFacet> g(au.j.a aVar) {
        return FacilityFacet.filterByCategory(this.finderDetailModel.b(), this.facetCategoryConfig.j(aVar));
    }

    @Override // com.disney.wdpro.commons.adapter.g
    public int getViewType() {
        return 0;
    }

    public String h(au.j.a aVar) {
        return this.facetCategoryConfig.g(aVar);
    }

    public String i(au.j.a aVar) {
        return this.facetCategoryConfig.j(aVar);
    }

    public List<FacilityFacet> j(au.j.a aVar) {
        List<au.j.a> listK = this.facetCategoryConfig.k(aVar);
        ArrayList arrayListH = u0.h();
        Iterator<au.j.a> it = listK.iterator();
        while (it.hasNext()) {
            arrayListH.addAll(g(it.next()));
        }
        return arrayListH;
    }

    public List<FacilityDiscount> k() {
        return this.finderDetailModel.c();
    }

    public String l() {
        return this.facilityName;
    }

    public m m() {
        return this.finderDetailModel;
    }

    public au.x n() {
        return this.finderDetailModel.g();
    }

    public List<y70.a> o() {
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
        List<FacilityFacet> listFilterByCategory = FacilityFacet.filterByCategory(this.finderDetailModel.b(), i(au.j.a.ACCESSIBILITY_PHYSICAL_CON));
        if (listFilterByCategory.isEmpty()) {
            return -1;
        }
        if (!FacilityFacet.filterById(listFilterByCategory, i(au.j.a.HEALTH_CONCERNS)).isEmpty()) {
            return n2.cb_physical_considerations_health_advisory;
        }
        if (FacilityFacet.filterById(listFilterByCategory, i(au.j.a.EXPECTANT_MOTHERS)).isEmpty()) {
            return -1;
        }
        return n2.cb_physical_considerations_expecting_mother;
    }

    public List<FacilityPrice> u() {
        return this.finderDetailModel.j();
    }

    public List<Schedule> v(Schedule.ScheduleType... scheduleTypeArr) {
        return this.schedulesFilter.c(this.time.o(), this.finderDetailModel.l(), scheduleTypeArr);
    }

    public List<Schedule> w() {
        return this.schedulesFilter.b(this.time.o(), this.finderDetailModel.l());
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

package com.disney.wdpro.apcommerce.util.mocks;

import com.disney.wdpro.apcommerce.ui.model.AnnualPassItem;
import com.disney.wdpro.base_sales_ui_lib.analytics.TicketSalesAnalyticsConstants;
import com.google.common.collect.n1;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class MockChoosePass {
    private static AnnualPassItem mockAnnualPass(boolean z, boolean z2, boolean z3, boolean z4) {
        return new AnnualPassItem.Builder("fakeproductinstance").setName("Disney Weekday Select Pass").setProductTypeId(TicketSalesAnalyticsConstants.ANALYTICS_TICKET_SALES_PRODVIEW_DEFAULT).setPricePerMonth("55.22").setSubtotalPrice("49.90").setDiscount(z4 ? "6" : "").setBlockoutDates(z).setAdmissionDays("200+ days of admission").setDisclaimersAndPolicies("Disclaimers long very long Disclaimers long very long Disclaimers long very long Disclaimers long very long Disclaimers long very long Disclaimers long very long Disclaimers long very long Disclaimers long very long Disclaimers long very long Disclaimers long very long Disclaimers long very long Disclaimers long very long Disclaimers long very long ").setMonthlyPaymentElegible(z2).setFlipped(z3).setAdmissionBenefits(mockBenefitList()).build();
    }

    private static List<String> mockBenefitList() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("Visit all 4 theme parks");
        arrayList.add("Visit more than one park on the same day");
        arrayList.add("Theme park parking");
        arrayList.add("Include Disney PhotoPass downloads");
        arrayList.add("Benefit 5");
        arrayList.add("Benefit 6");
        return arrayList;
    }

    public static List<AnnualPassItem> mockChoosePassData() {
        ArrayList arrayListI = n1.i();
        arrayListI.add(mockAnnualPass(false, false, false, true));
        arrayListI.add(mockAnnualPass(true, false, false, true));
        arrayListI.add(mockAnnualPass(true, true, false, false));
        arrayListI.add(mockAnnualPass(false, true, false, true));
        return arrayListI;
    }
}

package com.disney.wdpro.ma.orion.ui.party.confirm.v1.analytics.helpers;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalytics;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.analytics.constants.OrionChoosePartyAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.common.OrionPartyProductFlowFactory;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchData;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J1\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\n¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\n¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\n¢\u0006\u0004\b\u0013\u0010\u0012J!\u0010\u0014\u001a\u00020\f2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\n¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0016\u001a\u00020\f2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\n¢\u0006\u0004\b\u0016\u0010\u0015Jq\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\n2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u0006¢\u0006\u0004\b$\u0010%J)\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\n2\u0006\u0010&\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u0006¢\u0006\u0004\b'\u0010(J)\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\n2\u0006\u0010&\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u0006¢\u0006\u0004\b)\u0010(JI\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\n2\u0006\u0010&\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u0006¢\u0006\u0004\b+\u0010,Ja\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\n2\u0006\u0010&\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u00062\u0006\u00100\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u0006¢\u0006\u0004\b1\u00102¨\u00063"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/analytics/helpers/OrionChoosePartyGeneralAnalyticsHelper;", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/OrionCommonAnalytics;", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Lcom/disney/wdpro/analytics/k;)V", "", "callingClassName", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyProductFlowFactory$OrionPartyProductFlow;", "productFlow", "", "contextMap", "", "trackStateChoosePartyScreenLoad", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyProductFlowFactory$OrionPartyProductFlow;Ljava/util/Map;)V", "", "isSelected", "trackActionSelectAll", "(ZLjava/util/Map;)V", "trackActionAddGuest", "trackActionContinueCTA", "(Ljava/util/Map;)V", "trackActionPurchaseGeniePlus", "", "eligibilityNum", "ineligibilityNum", "numOfSelectedGuests", "totalPartySize", "isOnBoarded", "oneSourceId", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;", "searchData", "parkName", "productString", "flowName", "ineligibleReason", "getStateChoosePartyScreenLoadContextMap", "(IILjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;", "linkCategory", "getActionSelectAllContextMap", "(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;", "getActionAddGuestContextMap", "selectedPartySize", "getActionContinueCTAContextMap", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchData;Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;", "partyEligibility", "searchPartySize", "location", "pageDetailName", "getActionPurchaseGeniePlusContextMap", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionChoosePartyGeneralAnalyticsHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionChoosePartyGeneralAnalyticsHelper.kt\ncom/disney/wdpro/ma/orion/ui/party/confirm/v1/analytics/helpers/OrionChoosePartyGeneralAnalyticsHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,174:1\n1#2:175\n*E\n"})
public final class OrionChoosePartyGeneralAnalyticsHelper extends OrionCommonAnalytics {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public OrionChoosePartyGeneralAnalyticsHelper(@NotNull k kVar) {
        super(kVar);
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
    }

    @NotNull
    public final Map<String, String> getActionAddGuestContextMap(@NotNull String linkCategory, @NotNull String flowName) {
        Intrinsics.checkNotNullParameter(linkCategory, "linkCategory");
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        return MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", linkCategory), TuplesKt.to("flow.name", flowName)});
    }

    @NotNull
    public final Map<String, String> getActionContinueCTAContextMap(@NotNull String linkCategory, @NotNull String selectedPartySize, @NotNull String oneSourceId, @NotNull MAAnalyticsSearchData searchData, @NotNull String productString, @NotNull String flowName) {
        Intrinsics.checkNotNullParameter(linkCategory, "linkCategory");
        Intrinsics.checkNotNullParameter(selectedPartySize, "selectedPartySize");
        Intrinsics.checkNotNullParameter(oneSourceId, "oneSourceId");
        Intrinsics.checkNotNullParameter(searchData, "searchData");
        Intrinsics.checkNotNullParameter(productString, "productString");
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", linkCategory), TuplesKt.to("search.partysize", selectedPartySize), TuplesKt.to("search.windowdays", searchData.getSearchWindowDays()), TuplesKt.to("&&products", productString), TuplesKt.to("flow.name", flowName)});
        if (oneSourceId.length() <= 0) {
            oneSourceId = null;
        }
        if (oneSourceId != null) {
            mapMutableMapOf.put(OrionCommonAnalyticsConstants.KEY_ONE_SOURCE_ID, oneSourceId);
        }
        return mapMutableMapOf;
    }

    @NotNull
    public final Map<String, String> getActionPurchaseGeniePlusContextMap(@NotNull String linkCategory, @NotNull String partyEligibility, @NotNull String searchPartySize, @NotNull String totalPartySize, @NotNull String location, @NotNull String pageDetailName, @NotNull String oneSourceId, @NotNull String productString, @NotNull String flowName) {
        Intrinsics.checkNotNullParameter(linkCategory, "linkCategory");
        Intrinsics.checkNotNullParameter(partyEligibility, "partyEligibility");
        Intrinsics.checkNotNullParameter(searchPartySize, "searchPartySize");
        Intrinsics.checkNotNullParameter(totalPartySize, "totalPartySize");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(pageDetailName, "pageDetailName");
        Intrinsics.checkNotNullParameter(oneSourceId, "oneSourceId");
        Intrinsics.checkNotNullParameter(productString, "productString");
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        return MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", linkCategory), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_PARTY_ELIGIBILITY, partyEligibility), TuplesKt.to("search.partysize", searchPartySize), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_TOTAL_PARTY_SIZE, totalPartySize), TuplesKt.to("location", location), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_PAGE_DETAIL_NAME, pageDetailName), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_ONE_SOURCE_ID, oneSourceId), TuplesKt.to("&&products", productString), TuplesKt.to("flow.name", flowName)});
    }

    @NotNull
    public final Map<String, String> getActionSelectAllContextMap(@NotNull String linkCategory, @NotNull String flowName) {
        Intrinsics.checkNotNullParameter(linkCategory, "linkCategory");
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        return MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", linkCategory), TuplesKt.to("flow.name", flowName)});
    }

    @NotNull
    public final Map<String, String> getStateChoosePartyScreenLoadContextMap(int eligibilityNum, int ineligibilityNum, @NotNull String numOfSelectedGuests, @NotNull String totalPartySize, boolean isOnBoarded, @NotNull String oneSourceId, @NotNull MAAnalyticsSearchData searchData, @NotNull String parkName, @NotNull String productString, @NotNull String flowName, @NotNull String ineligibleReason) {
        Intrinsics.checkNotNullParameter(numOfSelectedGuests, "numOfSelectedGuests");
        Intrinsics.checkNotNullParameter(totalPartySize, "totalPartySize");
        String str = oneSourceId;
        Intrinsics.checkNotNullParameter(str, "oneSourceId");
        Intrinsics.checkNotNullParameter(searchData, "searchData");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(productString, "productString");
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        Intrinsics.checkNotNullParameter(ineligibleReason, "ineligibleReason");
        String str2 = "Eligible:" + eligibilityNum + ",Ineligible:" + ineligibilityNum;
        if (ineligibleReason.length() > 0) {
            str2 = str2 + "," + ineligibleReason;
        }
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("store", "Experience"), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_TOTAL_PARTY_SIZE, totalPartySize), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_STATUS, getAnalyticsOnboardingStatus(isOnBoarded)), TuplesKt.to("search.windowdays", searchData.getSearchWindowDays()), TuplesKt.to("search.date", searchData.getSearchDate()), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_SEARCH_TIME, searchData.getSearchTime()), TuplesKt.to("search.partysize", numOfSelectedGuests), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_PARTY_ELIGIBILITY, str2), TuplesKt.to("location", parkName), TuplesKt.to("&&products", productString), TuplesKt.to("flow.name", flowName)});
        if (str.length() <= 0) {
            str = null;
        }
        if (str != null) {
            mapMutableMapOf.put(OrionCommonAnalyticsConstants.KEY_ONE_SOURCE_ID, str);
        }
        String str3 = parkName.length() > 0 ? parkName : null;
        if (str3 != null) {
            mapMutableMapOf.put("location", str3);
        }
        return mapMutableMapOf;
    }

    public final void trackActionAddGuest(boolean isSelected, @NotNull Map<String, String> contextMap) {
        Intrinsics.checkNotNullParameter(contextMap, "contextMap");
        getAnalyticsHelper().b(isSelected ? OrionChoosePartyAnalyticsConstants.ACTION_ADD_GUEST : OrionChoosePartyAnalyticsConstants.ACTION_REMOVE_GUEST, contextMap);
    }

    public final void trackActionContinueCTA(@NotNull Map<String, String> contextMap) {
        Intrinsics.checkNotNullParameter(contextMap, "contextMap");
        getAnalyticsHelper().b(OrionChoosePartyAnalyticsConstants.ACTION_CONTINUE, contextMap);
    }

    public final void trackActionPurchaseGeniePlus(@NotNull Map<String, String> contextMap) {
        Intrinsics.checkNotNullParameter(contextMap, "contextMap");
        getAnalyticsHelper().b(OrionChoosePartyAnalyticsConstants.ACTION_PURCHASE_GENIE_PLUS, contextMap);
    }

    public final void trackActionSelectAll(boolean isSelected, @NotNull Map<String, String> contextMap) {
        Intrinsics.checkNotNullParameter(contextMap, "contextMap");
        getAnalyticsHelper().b(isSelected ? OrionChoosePartyAnalyticsConstants.ACTION_SELECT_ALL : OrionChoosePartyAnalyticsConstants.ACTION_DESELECT_ALL, contextMap);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void trackStateChoosePartyScreenLoad(@NotNull String callingClassName, @NotNull OrionPartyProductFlowFactory.OrionPartyProductFlow productFlow, @NotNull Map<String, String> contextMap) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(callingClassName, "callingClassName");
        Intrinsics.checkNotNullParameter(productFlow, "productFlow");
        Intrinsics.checkNotNullParameter(contextMap, "contextMap");
        if (productFlow instanceof OrionPartyProductFlowFactory.OrionPartyProductFlow.OrionFlex) {
            getAnalyticsHelper().d("tools/experience/genieplus/reserve/confirmyourparty", callingClassName, contextMap);
        } else if (productFlow instanceof OrionPartyProductFlowFactory.OrionPartyProductFlow.OrionGenie) {
            getAnalyticsHelper().d("commerce/experience/geniepluspurchase/confirmyourparty", callingClassName, contextMap);
        } else {
            if (!(productFlow instanceof OrionPartyProductFlowFactory.OrionPartyProductFlow.OrionIndividual)) {
                throw new NoWhenBranchMatchedException();
            }
            getAnalyticsHelper().d(OrionChoosePartyAnalyticsConstants.VALUE_EA_SELECT_PARTY_PAGE_NAME, callingClassName, contextMap);
        }
    }
}

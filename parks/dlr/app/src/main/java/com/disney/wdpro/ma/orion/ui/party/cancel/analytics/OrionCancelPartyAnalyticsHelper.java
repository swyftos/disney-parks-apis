package com.disney.wdpro.ma.orion.ui.party.cancel.analytics;

import com.disney.wdpro.ma.orion.ui.party.common.analytics.OrionPartyEVarBuilder;
import com.disney.wdpro.ma.support.itinerary.cache.MAEntitlementDetails;
import java.time.LocalDate;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J0\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&J@\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0011H&J \u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0011H&J\u0010\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u000eH&J\"\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H&¨\u0006\u001dÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/cancel/analytics/OrionCancelPartyAnalyticsHelper;", "", "init", "", "attractionName", "", "parkName", "productId", "searchDate", "Ljava/time/LocalDate;", "entitlementDetails", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementDetails;", "trackStateCancelSelectionScreenLoad", "isOnboarded", "", "isAccountHolderIncluded", "totalPartySize", "", "oneSourceId", "eVar36Data", "Lcom/disney/wdpro/ma/orion/ui/party/common/analytics/OrionPartyEVarBuilder$OrionFlowEVar36Data;", "eligbleNum", "inEligbleNum", "trackActionSelectAllSelection", "isSelected", "numOfSelectedGuests", "trackActionGuestSelection", "trackActionContinue", "numOfUnselectedGuests", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionCancelPartyAnalyticsHelper {
    void init(@NotNull String attractionName, @NotNull String parkName, @NotNull String productId, @NotNull LocalDate searchDate, @NotNull MAEntitlementDetails entitlementDetails);

    void trackActionContinue(int numOfSelectedGuests, int numOfUnselectedGuests, @Nullable OrionPartyEVarBuilder.OrionFlowEVar36Data eVar36Data);

    void trackActionGuestSelection(boolean isSelected);

    void trackActionSelectAllSelection(boolean isSelected, int totalPartySize, int numOfSelectedGuests);

    void trackStateCancelSelectionScreenLoad(boolean isOnboarded, boolean isAccountHolderIncluded, int totalPartySize, @NotNull String oneSourceId, @NotNull OrionPartyEVarBuilder.OrionFlowEVar36Data eVar36Data, int eligbleNum, int inEligbleNum);
}

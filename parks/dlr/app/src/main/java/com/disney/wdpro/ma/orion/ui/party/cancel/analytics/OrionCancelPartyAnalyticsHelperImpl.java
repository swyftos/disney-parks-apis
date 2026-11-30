package com.disney.wdpro.ma.orion.ui.party.cancel.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalytics;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.party.cancel.analytics.OrionCancelPartyAnalyticsHelperImpl;
import com.disney.wdpro.ma.orion.ui.party.cancel.analytics.maps.OrionCancelPartyContinueContextMap;
import com.disney.wdpro.ma.orion.ui.party.cancel.analytics.maps.OrionCancelPartyScreenLoadContextMap;
import com.disney.wdpro.ma.orion.ui.party.cancel.analytics.maps.OrionCancelPartySelectAllContextMap;
import com.disney.wdpro.ma.orion.ui.party.cancel.analytics.maps.OrionCancelPartySelectGuestContextMap;
import com.disney.wdpro.ma.orion.ui.party.common.analytics.OrionPartyAnalyticsProductStringFactory;
import com.disney.wdpro.ma.orion.ui.party.common.analytics.OrionPartyEVarBuilder;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsEventString;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchDataFactory;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import com.disney.wdpro.ma.support.itinerary.cache.MAEntitlementDetails;
import java.time.LocalDate;
import java.time.LocalDateTime;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0007\u0018\u0000 ;2\u00020\u00012\u00020\u0002:\u0001;B3\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J7\u0010!\u001a\u00020 2\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b!\u0010\"JG\u0010*\u001a\u00020 2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020#2\u0006\u0010&\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u000f2\u0006\u0010)\u001a\u00020\u000fH\u0016¢\u0006\u0004\b*\u0010+J'\u0010-\u001a\u00020 2\u0006\u0010,\u001a\u00020#2\u0006\u0010&\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020 2\u0006\u0010,\u001a\u00020#H\u0016¢\u0006\u0004\b/\u00100J)\u00102\u001a\u00020 2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u00101\u001a\u00020\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b2\u00103R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u00104R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u00105R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u00106R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u00107R\u0016\u0010\u0019\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u00104R\u0016\u0010\u001a\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u00104R\u0016\u00108\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00104R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u00109R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010:¨\u0006<"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/cancel/analytics/OrionCancelPartyAnalyticsHelperImpl;", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/OrionCommonAnalytics;", "Lcom/disney/wdpro/ma/orion/ui/party/cancel/analytics/OrionCancelPartyAnalyticsHelper;", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "", "callingClass", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;", "analyticsSearchDataFactory", "Lcom/disney/wdpro/ma/orion/ui/party/common/analytics/OrionPartyAnalyticsProductStringFactory;", "productStringFactory", "<init>", "(Lcom/disney/wdpro/analytics/k;Ljava/lang/String;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;Lcom/disney/wdpro/ma/orion/ui/party/common/analytics/OrionPartyAnalyticsProductStringFactory;)V", "", "numOfSelectedGuests", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsEventString;", "events", "Lcom/disney/wdpro/ma/orion/ui/party/common/analytics/OrionPartyEVarBuilder$OrionFlowEVar36Data;", "eVar36Data", "createProductString", "(ILcom/disney/wdpro/ma/support/analytics/MAAnalyticsEventString;Lcom/disney/wdpro/ma/orion/ui/party/common/analytics/OrionPartyEVarBuilder$OrionFlowEVar36Data;)Ljava/lang/String;", "getSearchWindowMinutes", "()Ljava/lang/String;", "attractionName", "parkName", "productId", "Ljava/time/LocalDate;", "searchDate", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementDetails;", "entitlementDetails", "", "init", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDate;Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementDetails;)V", "", "isOnboarded", "isAccountHolderIncluded", "totalPartySize", "oneSourceId", "eligbleNum", "inEligbleNum", "trackStateCancelSelectionScreenLoad", "(ZZILjava/lang/String;Lcom/disney/wdpro/ma/orion/ui/party/common/analytics/OrionPartyEVarBuilder$OrionFlowEVar36Data;II)V", "isSelected", "trackActionSelectAllSelection", "(ZII)V", "trackActionGuestSelection", "(Z)V", "numOfUnselectedGuests", "trackActionContinue", "(IILcom/disney/wdpro/ma/orion/ui/party/common/analytics/OrionPartyEVarBuilder$OrionFlowEVar36Data;)V", "Ljava/lang/String;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsSearchDataFactory;", "Lcom/disney/wdpro/ma/orion/ui/party/common/analytics/OrionPartyAnalyticsProductStringFactory;", "productCode", "Ljava/time/LocalDate;", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAEntitlementDetails;", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionCancelPartyAnalyticsHelperImpl extends OrionCommonAnalytics implements OrionCancelPartyAnalyticsHelper {

    @NotNull
    private static final String NOT_SET = "";

    @NotNull
    private final MAAnalyticsSearchDataFactory analyticsSearchDataFactory;

    @NotNull
    private String attractionName;

    @NotNull
    private final String callingClass;

    @Nullable
    private MAEntitlementDetails entitlementDetails;

    @NotNull
    private String parkName;

    @NotNull
    private String productCode;

    @NotNull
    private final OrionPartyAnalyticsProductStringFactory productStringFactory;

    @Nullable
    private LocalDate searchDate;

    @NotNull
    private final x time;
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public OrionCancelPartyAnalyticsHelperImpl(@NotNull k kVar, @MACallingClass @NotNull String str, @NotNull x xVar, @NotNull MAAnalyticsSearchDataFactory mAAnalyticsSearchDataFactory, @NotNull OrionPartyAnalyticsProductStringFactory orionPartyAnalyticsProductStringFactory) {
        super(kVar);
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(str, "callingClass");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(mAAnalyticsSearchDataFactory, "analyticsSearchDataFactory");
        Intrinsics.checkNotNullParameter(orionPartyAnalyticsProductStringFactory, "productStringFactory");
        this.callingClass = str;
        this.time = xVar;
        this.analyticsSearchDataFactory = mAAnalyticsSearchDataFactory;
        this.productStringFactory = orionPartyAnalyticsProductStringFactory;
        this.attractionName = "";
        this.parkName = "";
        this.productCode = "";
    }

    private final String createProductString(int numOfSelectedGuests, MAAnalyticsEventString events, OrionPartyEVarBuilder.OrionFlowEVar36Data eVar36Data) {
        return this.productStringFactory.create(numOfSelectedGuests, this.productCode, events, "gplus", eVar36Data);
    }

    private final String getSearchWindowMinutes() {
        LocalDateTime startDateTime;
        String searchWindow;
        MAEntitlementDetails mAEntitlementDetails = this.entitlementDetails;
        return (mAEntitlementDetails == null || (startDateTime = mAEntitlementDetails.getStartDateTime()) == null || (searchWindow = getSearchWindow(TimeExtensionsKt.toLocalDateTime(this.time), startDateTime)) == null) ? "0" : searchWindow;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit trackActionContinue$lambda$0(int i, MAAnalyticsEventString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$create");
        builder.addEvent(OrionCancelPartyAnalyticsConstants.EVENT_274_COUNTER, "1");
        builder.addEvent(OrionCancelPartyAnalyticsConstants.EVENT_275_NUM_OF_SELECTED_GUESTS, String.valueOf(i));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit trackStateCancelSelectionScreenLoad$lambda$0(boolean z, MAAnalyticsEventString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$create");
        if (z) {
            builder.addEvent(OrionCommonAnalyticsConstants.EVENT_140_ACCOUNT_HOLDER_INCLUDED, "1");
        }
        return Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.cancel.analytics.OrionCancelPartyAnalyticsHelper
    public void init(@NotNull String attractionName, @NotNull String parkName, @NotNull String productId, @NotNull LocalDate searchDate, @NotNull MAEntitlementDetails entitlementDetails) {
        Intrinsics.checkNotNullParameter(attractionName, "attractionName");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        Intrinsics.checkNotNullParameter(entitlementDetails, "entitlementDetails");
        this.attractionName = attractionName;
        this.parkName = parkName;
        this.productCode = productId;
        this.searchDate = searchDate;
        this.entitlementDetails = entitlementDetails;
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.cancel.analytics.OrionCancelPartyAnalyticsHelper
    public void trackActionContinue(final int numOfSelectedGuests, int numOfUnselectedGuests, @Nullable OrionPartyEVarBuilder.OrionFlowEVar36Data eVar36Data) {
        MAAnalyticsEventString mAAnalyticsEventStringCreate = MAAnalyticsEventString.Companion.create(new Function1() { // from class: t10.a
            public final Object invoke(Object obj) {
                return OrionCancelPartyAnalyticsHelperImpl.trackActionContinue$lambda$0(numOfSelectedGuests, (MAAnalyticsEventString.Builder) obj);
            }
        });
        String strValueOf = String.valueOf(numOfSelectedGuests);
        String strValueOf2 = String.valueOf(numOfUnselectedGuests);
        MAAnalyticsSearchDataFactory mAAnalyticsSearchDataFactory = this.analyticsSearchDataFactory;
        MAEntitlementDetails mAEntitlementDetails = this.entitlementDetails;
        getAnalyticsHelper().b(OrionCancelPartyAnalyticsConstants.ACTION_CONTINUE, new OrionCancelPartyContinueContextMap(strValueOf, strValueOf2, MAAnalyticsSearchDataFactory.create$default(mAAnalyticsSearchDataFactory, mAEntitlementDetails != null ? mAEntitlementDetails.getStartDateTime() : null, (LocalDateTime) null, this.searchDate, 2, (Object) null), getSearchWindowMinutes(), this.parkName, createProductString(numOfSelectedGuests, mAAnalyticsEventStringCreate, eVar36Data), mAAnalyticsEventStringCreate.toString()).build());
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.cancel.analytics.OrionCancelPartyAnalyticsHelper
    public void trackActionGuestSelection(boolean isSelected) {
        getAnalyticsHelper().b(isSelected ? OrionCancelPartyAnalyticsConstants.ACTION_SELECT_GUEST : OrionCancelPartyAnalyticsConstants.ACTION_DESELECT_GUEST, OrionCancelPartySelectGuestContextMap.INSTANCE.build());
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.cancel.analytics.OrionCancelPartyAnalyticsHelper
    public void trackActionSelectAllSelection(boolean isSelected, int totalPartySize, int numOfSelectedGuests) {
        String str = isSelected ? OrionCancelPartyAnalyticsConstants.ACTION_SELECT_ALL : OrionCancelPartyAnalyticsConstants.ACTION_DESELECT_ALL;
        String strValueOf = String.valueOf(totalPartySize);
        MAAnalyticsSearchDataFactory mAAnalyticsSearchDataFactory = this.analyticsSearchDataFactory;
        MAEntitlementDetails mAEntitlementDetails = this.entitlementDetails;
        getAnalyticsHelper().b(str, new OrionCancelPartySelectAllContextMap(strValueOf, MAAnalyticsSearchDataFactory.create$default(mAAnalyticsSearchDataFactory, mAEntitlementDetails != null ? mAEntitlementDetails.getStartDateTime() : null, (LocalDateTime) null, this.searchDate, 2, (Object) null), getSearchWindowMinutes(), this.parkName).build());
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.cancel.analytics.OrionCancelPartyAnalyticsHelper
    public void trackStateCancelSelectionScreenLoad(boolean isOnboarded, final boolean isAccountHolderIncluded, int totalPartySize, @NotNull String oneSourceId, @NotNull OrionPartyEVarBuilder.OrionFlowEVar36Data eVar36Data, int eligbleNum, int inEligbleNum) {
        Intrinsics.checkNotNullParameter(oneSourceId, "oneSourceId");
        Intrinsics.checkNotNullParameter(eVar36Data, "eVar36Data");
        String analyticsOnboardingStatus = getAnalyticsOnboardingStatus(isOnboarded);
        String strValueOf = String.valueOf(totalPartySize);
        MAAnalyticsEventString mAAnalyticsEventStringCreate = MAAnalyticsEventString.Companion.create(new Function1() { // from class: t10.b
            public final Object invoke(Object obj) {
                return OrionCancelPartyAnalyticsHelperImpl.trackStateCancelSelectionScreenLoad$lambda$0(isAccountHolderIncluded, (MAAnalyticsEventString.Builder) obj);
            }
        });
        String str = this.attractionName;
        MAAnalyticsSearchDataFactory mAAnalyticsSearchDataFactory = this.analyticsSearchDataFactory;
        MAEntitlementDetails mAEntitlementDetails = this.entitlementDetails;
        getAnalyticsHelper().d(OrionCancelPartyAnalyticsConstants.VALUE_PAGE_NAME, this.callingClass, new OrionCancelPartyScreenLoadContextMap(analyticsOnboardingStatus, strValueOf, strValueOf, str, oneSourceId, MAAnalyticsSearchDataFactory.create$default(mAAnalyticsSearchDataFactory, mAEntitlementDetails != null ? mAEntitlementDetails.getStartDateTime() : null, (LocalDateTime) null, this.searchDate, 2, (Object) null), getSearchWindowMinutes(), this.parkName, createProductString(0, mAAnalyticsEventStringCreate, eVar36Data), mAAnalyticsEventStringCreate.toString(), eligbleNum, inEligbleNum).build());
    }
}

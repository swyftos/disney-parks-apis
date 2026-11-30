package com.disney.wdpro.ma.orion.ui.party.change.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalytics;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrors;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.common.OrionPartyProductFlowFactory;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsEventString;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B3\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\u0010JC\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001a\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJO\u0010)\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020!2\u0006\u0010$\u001a\u00020!2\u0006\u0010%\u001a\u00020!2\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020\u0005H\u0016¢\u0006\u0004\b)\u0010*J'\u0010,\u001a\u00020\u001b2\u0006\u0010+\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020!2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\u001b2\u0006\u0010+\u001a\u00020\u001eH\u0016¢\u0006\u0004\b.\u0010/J/\u00101\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020!2\u0006\u00100\u001a\u00020!2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b1\u00102J'\u00106\u001a\u00020\u001b2\u0006\u00104\u001a\u0002032\u0006\u0010$\u001a\u00020!2\u0006\u00105\u001a\u00020!H\u0016¢\u0006\u0004\b6\u00107J\u001f\u00108\u001a\u00020\u001b2\u0006\u00104\u001a\u0002032\u0006\u0010$\u001a\u00020!H\u0016¢\u0006\u0004\b8\u00109R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010:R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010;R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010<R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010=R\u0018\u0010?\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@¨\u0006A"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/change/analytics/OrionChangePartyAnalyticsHelperImpl;", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/OrionCommonAnalytics;", "Lcom/disney/wdpro/ma/orion/ui/party/change/analytics/OrionChangePartyAnalyticsHelper;", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "", "callingClass", "Lcom/disney/wdpro/ma/orion/ui/party/change/analytics/OrionChangePartyContextMapFactory;", "contextMapFactory", "Lcom/disney/wdpro/ma/orion/ui/party/change/analytics/OrionDataForChangePartyAnalyticsFactory;", "dataForAnalyticsFactory", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/analytics/k;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/party/change/analytics/OrionChangePartyContextMapFactory;Lcom/disney/wdpro/ma/orion/ui/party/change/analytics/OrionDataForChangePartyAnalyticsFactory;Lcom/disney/wdpro/analytics/o;)V", "getState", "()Ljava/lang/String;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyProductFlowFactory$OrionPartyProductFlow;", "productFlow", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "facilityInfo", "attractionName", "Ljava/time/LocalDate;", "searchDate", "Ljava/time/LocalTime;", ServicesConstants.URL_PARAM_MENU_START_TIME, "parkName", "", "init", "(Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyProductFlowFactory$OrionPartyProductFlow;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/lang/String;Ljava/time/LocalDate;Ljava/time/LocalTime;Ljava/lang/String;)V", "", "hasAccountHolder", "isOnboarded", "", "eligibilityNum", "ineligibilityNum", "numOfSelectedGuests", "totalPartySize", "Ljava/time/LocalDateTime;", "currentDateTime", "ineligibleReason", "trackStateChangePartyScreenLoad", "(ZZIIIILjava/time/LocalDateTime;Ljava/lang/String;)V", "isSelected", "trackActionSelectAll", "(ZILjava/time/LocalDateTime;)V", "trackActionGuestSelection", "(Z)V", "eligiblePartySize", "trackActionContinue", "(ZIILjava/time/LocalDateTime;)V", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "error", "limit", "trackActionMaxPartySizeExceeded", "(Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;II)V", "trackActionUserAlert", "(Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;I)V", "Ljava/lang/String;", "Lcom/disney/wdpro/ma/orion/ui/party/change/analytics/OrionChangePartyContextMapFactory;", "Lcom/disney/wdpro/ma/orion/ui/party/change/analytics/OrionDataForChangePartyAnalyticsFactory;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/orion/ui/party/change/analytics/OrionDataForChangePartyAnalytics;", "dataForAnalytics", "Lcom/disney/wdpro/ma/orion/ui/party/change/analytics/OrionDataForChangePartyAnalytics;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionChangePartyAnalyticsHelperImpl extends OrionCommonAnalytics implements OrionChangePartyAnalyticsHelper {
    public static final int $stable = 8;

    @NotNull
    private final String callingClass;

    @NotNull
    private final OrionChangePartyContextMapFactory contextMapFactory;

    @NotNull
    private final o crashHelper;

    @Nullable
    private OrionDataForChangePartyAnalytics dataForAnalytics;

    @NotNull
    private final OrionDataForChangePartyAnalyticsFactory dataForAnalyticsFactory;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public OrionChangePartyAnalyticsHelperImpl(@NotNull k kVar, @MACallingClass @NotNull String str, @NotNull OrionChangePartyContextMapFactory orionChangePartyContextMapFactory, @NotNull OrionDataForChangePartyAnalyticsFactory orionDataForChangePartyAnalyticsFactory, @NotNull o oVar) {
        super(kVar);
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(str, "callingClass");
        Intrinsics.checkNotNullParameter(orionChangePartyContextMapFactory, "contextMapFactory");
        Intrinsics.checkNotNullParameter(orionDataForChangePartyAnalyticsFactory, "dataForAnalyticsFactory");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.callingClass = str;
        this.contextMapFactory = orionChangePartyContextMapFactory;
        this.dataForAnalyticsFactory = orionDataForChangePartyAnalyticsFactory;
        this.crashHelper = oVar;
    }

    private final String getState() {
        String pageName;
        OrionDataForChangePartyAnalytics orionDataForChangePartyAnalytics = this.dataForAnalytics;
        if (orionDataForChangePartyAnalytics != null && (pageName = orionDataForChangePartyAnalytics.getPageName()) != null) {
            return pageName;
        }
        recordNullOrionDataForChangePartyAnalytics(this.crashHelper, this.callingClass);
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit trackActionContinue$lambda$0(boolean z, MAAnalyticsEventString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$create");
        if (z) {
            builder.addEvent(OrionCommonAnalyticsConstants.EVENT_140_ACCOUNT_HOLDER_INCLUDED, "1");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit trackStateChangePartyScreenLoad$lambda$0(boolean z, MAAnalyticsEventString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$create");
        if (z) {
            builder.addEvent(OrionCommonAnalyticsConstants.EVENT_140_ACCOUNT_HOLDER_INCLUDED, "1");
        }
        return Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.change.analytics.OrionChangePartyAnalyticsHelper
    public void init(@NotNull OrionPartyProductFlowFactory.OrionPartyProductFlow productFlow, @NotNull OrionFacilityInfo facilityInfo, @NotNull String attractionName, @Nullable LocalDate searchDate, @Nullable LocalTime startTime, @NotNull String parkName) {
        Intrinsics.checkNotNullParameter(productFlow, "productFlow");
        Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(attractionName, "attractionName");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        this.dataForAnalytics = this.dataForAnalyticsFactory.create(productFlow, facilityInfo, attractionName, searchDate, startTime, parkName);
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.change.analytics.exception.OrionChangePartyAnalyticsExceptions
    public /* bridge */ void recordNullOrionDataForChangePartyAnalytics(@NotNull o oVar, @NotNull String str) {
        super.recordNullOrionDataForChangePartyAnalytics(oVar, str);
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.change.analytics.OrionChangePartyAnalyticsHelper
    public void trackActionContinue(final boolean hasAccountHolder, int numOfSelectedGuests, int eligiblePartySize, @NotNull LocalDateTime currentDateTime) {
        Intrinsics.checkNotNullParameter(currentDateTime, "currentDateTime");
        getAnalyticsHelper().b("ConfirmParty_Confirm", this.contextMapFactory.createContinueContextMap(this.dataForAnalytics, numOfSelectedGuests, MAAnalyticsEventString.Companion.create(new Function1() { // from class: com.disney.wdpro.ma.orion.ui.party.change.analytics.b
            public final Object invoke(Object obj) {
                return OrionChangePartyAnalyticsHelperImpl.trackActionContinue$lambda$0(hasAccountHolder, (MAAnalyticsEventString.Builder) obj);
            }
        })));
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.change.analytics.OrionChangePartyAnalyticsHelper
    public void trackActionGuestSelection(boolean isSelected) {
        getAnalyticsHelper().b(isSelected ? OrionChangePartyAnalyticsConstants.ACTION_SELECT_GUEST : OrionChangePartyAnalyticsConstants.ACTION_DESELECT_GUEST, this.contextMapFactory.createGuestSelectionContextMap(this.dataForAnalytics));
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.common.analytics.OrionPartyAlertsAnalytics
    public void trackActionMaxPartySizeExceeded(@NotNull OrionErrors error, int numOfSelectedGuests, int limit) {
        Intrinsics.checkNotNullParameter(error, "error");
        getAnalyticsHelper().b("User Alert", this.contextMapFactory.createMaxPartySizeExceededContextMap(this.dataForAnalytics, error, numOfSelectedGuests, MAAnalyticsEventString.Companion.create$default(MAAnalyticsEventString.Companion, (Function1) null, 1, (Object) null)));
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.change.analytics.OrionChangePartyAnalyticsHelper
    public void trackActionSelectAll(boolean isSelected, int numOfSelectedGuests, @NotNull LocalDateTime currentDateTime) {
        Intrinsics.checkNotNullParameter(currentDateTime, "currentDateTime");
        getAnalyticsHelper().b(isSelected ? "ConfirmParty_SelectAll" : "ConfirmParty_DeselectAll", this.contextMapFactory.createSelectAllContextMap(this.dataForAnalytics, numOfSelectedGuests));
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.common.analytics.OrionPartyAlertsAnalytics
    public void trackActionUserAlert(@NotNull OrionErrors error, int numOfSelectedGuests) {
        Intrinsics.checkNotNullParameter(error, "error");
        getAnalyticsHelper().b("User Alert", this.contextMapFactory.createUserAlertContextMap(this.dataForAnalytics, error, numOfSelectedGuests, MAAnalyticsEventString.Companion.create$default(MAAnalyticsEventString.Companion, (Function1) null, 1, (Object) null)));
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.change.analytics.OrionChangePartyAnalyticsHelper
    public void trackStateChangePartyScreenLoad(final boolean hasAccountHolder, boolean isOnboarded, int eligibilityNum, int ineligibilityNum, int numOfSelectedGuests, int totalPartySize, @NotNull LocalDateTime currentDateTime, @NotNull String ineligibleReason) {
        Intrinsics.checkNotNullParameter(currentDateTime, "currentDateTime");
        Intrinsics.checkNotNullParameter(ineligibleReason, "ineligibleReason");
        getAnalyticsHelper().d(getState(), this.callingClass, this.contextMapFactory.createScreenLoadContextMap(this.dataForAnalytics, getAnalyticsOnboardingStatus(isOnboarded), eligibilityNum, ineligibilityNum, totalPartySize, numOfSelectedGuests, MAAnalyticsEventString.Companion.create(new Function1() { // from class: com.disney.wdpro.ma.orion.ui.party.change.analytics.a
            public final Object invoke(Object obj) {
                return OrionChangePartyAnalyticsHelperImpl.trackStateChangePartyScreenLoad$lambda$0(hasAccountHolder, (MAAnalyticsEventString.Builder) obj);
            }
        }), ineligibleReason));
    }
}

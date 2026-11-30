package com.disney.wdpro.ma.orion.ui.genie_intro.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalytics;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.genie_intro.analytics.maps.OrionGenieIntroAlertContextMap;
import com.disney.wdpro.ma.orion.ui.genie_intro.analytics.maps.OrionGenieIntroBookLightningLaneContextMap;
import com.disney.wdpro.ma.orion.ui.genie_intro.analytics.maps.OrionGenieIntroConfirmDateContextMap;
import com.disney.wdpro.ma.orion.ui.genie_intro.analytics.maps.OrionGenieIntroLandingContextMap;
import com.disney.wdpro.ma.orion.ui.genie_intro.analytics.maps.OrionGenieIntroLearnAboutContextMap;
import com.disney.wdpro.ma.orion.ui.genie_intro.analytics.maps.OrionGenieIntroPurchaseContextMap;
import com.disney.wdpro.ma.orion.ui.genie_intro.analytics.maps.OrionGenieIntroSeeEligibleExpContextMap;
import com.disney.wdpro.ma.orion.ui.genie_intro.analytics.maps.OrionGenieIntroSeeExperiencesContextMap;
import com.disney.wdpro.ma.orion.ui.genie_intro.analytics.maps.OrionGenieIntroSomethingWenWrongScreenLoadContextMap;
import com.disney.wdpro.ma.orion.ui.genie_intro.analytics.maps.OrionGenieIntroSomethingWentWrongReloadContextMap;
import com.disney.wdpro.ma.orion.ui.genie_intro.analytics.maps.OrionGenieIntroTermsAndConditionsContextMap;
import com.disney.wdpro.ma.orion.ui.genie_intro.analytics.maps.OrionGeniePlusEligibleAttractionsContextMap;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J9\u0010\u000f\u001a\u00020\u000e2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u000e¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u0019\u001a\u00020\u000e2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00022\b\u0010\u001b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u001c\u0010\u001dJ+\u0010\u001f\u001a\u00020\u000e2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u0002¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010!\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u000e¢\u0006\u0004\b#\u0010\u0017J\u0015\u0010&\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J\u001f\u0010)\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\f2\b\u0010\u001b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b)\u0010*J#\u0010,\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00020\b¢\u0006\u0004\b,\u0010-J\r\u0010.\u001a\u00020\u000e¢\u0006\u0004\b.\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010/¨\u00060"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/genie_intro/analytics/OrionGenieIntroAnalyticsHelper;", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/OrionCommonAnalytics;", "", "callingClass", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/analytics/k;)V", "", OrionDeepLinkConstants.GUEST_IDS_KEY, "needsGeniePlusIds", "pricePerUnit", "Ljava/time/LocalDate;", "searchDate", "", "trackStateIntroScreenLoad", "(Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/time/LocalDate;)V", "userAlert", "alertMessage", "alertTitle", "trackStateSomethingWentWrongScreenLoad", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "trackActionSomethingWentWrongReload", "()V", "onBoardedIds", "trackActionPurchaseGeniePlus", "(Ljava/util/List;Ljava/lang/String;)V", OrionDeepLinkConstants.DATE_TO_SELECT_KEY, "trackActionPurchaseGeniePlusIntroAlert", "(Ljava/time/LocalDate;Ljava/lang/String;Ljava/time/LocalDate;)V", "oneSourceId", "trackActionBookingLightningLane", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "trackActionSeeEligibleExp", "(Ljava/time/LocalDate;)V", "trackActionIntroSeeExperiences", "", "collapsed", "trackActionLearnAboutGeniePlus", "(Z)V", "todayDate", "trackActionConfirmDate", "(Ljava/time/LocalDate;Ljava/time/LocalDate;)V", "experienceIds", "trackStateSeeEligibleExp", "(Ljava/time/LocalDate;Ljava/util/List;)V", "trackActionTermsAndConditions", "Ljava/lang/String;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionGenieIntroAnalyticsHelper extends OrionCommonAnalytics {
    public static final int $stable = 8;

    @NotNull
    private final String callingClass;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public OrionGenieIntroAnalyticsHelper(@MACallingClass @NotNull String str, @NotNull k kVar) {
        super(kVar);
        Intrinsics.checkNotNullParameter(str, "callingClass");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.callingClass = str;
    }

    public final void trackActionBookingLightningLane(@NotNull List<String> onBoardedIds, @NotNull String pricePerUnit, @NotNull String oneSourceId) {
        Intrinsics.checkNotNullParameter(onBoardedIds, "onBoardedIds");
        Intrinsics.checkNotNullParameter(pricePerUnit, "pricePerUnit");
        Intrinsics.checkNotNullParameter(oneSourceId, "oneSourceId");
        getAnalyticsHelper().b(OrionGenieIntroAnalyticsConstants.ACTION_PURCHASE_BOOK_LIGHTNING_LANE, new OrionGenieIntroBookLightningLaneContextMap(onBoardedIds.size(), pricePerUnit, oneSourceId).build());
    }

    public final void trackActionConfirmDate(@NotNull LocalDate todayDate, @Nullable LocalDate dateToSelect) {
        Intrinsics.checkNotNullParameter(todayDate, "todayDate");
        getAnalyticsHelper().b(OrionGenieIntroAnalyticsConstants.ACTION_GENIE_PLUS_PURCHASE_INTRO_CONFIRM_DATE, new OrionGenieIntroConfirmDateContextMap(dateToSelect != null ? dateToSelect.format(DateTimeFormatterPatterns.INSTANCE.getMonthDayYearWithSlashesPattern()) : null, dateToSelect != null ? Long.valueOf(ChronoUnit.DAYS.between(todayDate, dateToSelect)) : null).build());
    }

    public final void trackActionIntroSeeExperiences() {
        getAnalyticsHelper().b(OrionGenieIntroAnalyticsConstants.ACTION_GENIE_PLUS_PURCHASE_INTRO_SEE_EXPERIENCES, new OrionGenieIntroSeeExperiencesContextMap().build());
    }

    public final void trackActionLearnAboutGeniePlus(boolean collapsed) {
        Map<String, String> mapBuild = new OrionGenieIntroLearnAboutContextMap().build();
        if (collapsed) {
            getAnalyticsHelper().b(OrionGenieIntroAnalyticsConstants.ACTION_GENIE_PLUS_PURCHASE_INTRO_LEARN_ABOUT_COLLAPSED, mapBuild);
        } else {
            getAnalyticsHelper().b(OrionGenieIntroAnalyticsConstants.ACTION_GENIE_PLUS_PURCHASE_INTRO_LEARN_ABOUT_EXPANDED, mapBuild);
        }
    }

    public final void trackActionPurchaseGeniePlus(@NotNull List<String> onBoardedIds, @NotNull String pricePerUnit) {
        Intrinsics.checkNotNullParameter(onBoardedIds, "onBoardedIds");
        Intrinsics.checkNotNullParameter(pricePerUnit, "pricePerUnit");
        getAnalyticsHelper().b(OrionGenieIntroAnalyticsConstants.ACTION_PURCHASE_GENIE_PLUS, new OrionGenieIntroPurchaseContextMap(onBoardedIds.size(), pricePerUnit).build());
    }

    public final void trackActionPurchaseGeniePlusIntroAlert(@NotNull LocalDate searchDate, @NotNull String userAlert, @Nullable LocalDate dateToSelect) {
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        Intrinsics.checkNotNullParameter(userAlert, "userAlert");
        Long lValueOf = dateToSelect != null ? Long.valueOf(ChronoUnit.DAYS.between(searchDate, dateToSelect)) : null;
        String str = searchDate.format(DateTimeFormatterPatterns.INSTANCE.getMonthDayYearWithSlashesPattern());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        getAnalyticsHelper().b("User Alert", new OrionGenieIntroAlertContextMap(str, userAlert, lValueOf).build());
    }

    public final void trackActionSeeEligibleExp(@NotNull LocalDate searchDate) {
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        String str = searchDate.format(DateTimeFormatterPatterns.INSTANCE.getMonthDayYearWithSlashesPattern());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        getAnalyticsHelper().b(OrionGenieIntroAnalyticsConstants.ACTION_SELECT_GENIE_PLUS_SEE_ELIGIBLE_EXP, new OrionGenieIntroSeeEligibleExpContextMap(str).build());
    }

    public final void trackActionSomethingWentWrongReload() {
        getAnalyticsHelper().b(OrionGenieIntroAnalyticsConstants.ACTION_GENIE_PLUS_PURCHASE_SOMETHING_WENT_WRONG_RELOAD, new OrionGenieIntroSomethingWentWrongReloadContextMap().build());
    }

    public final void trackActionTermsAndConditions() {
        getAnalyticsHelper().b(OrionGenieIntroAnalyticsConstants.ACTION_GENIE_PLUS_PURCHASE_INTRO_TERMS_AND_CONDITIONS, new OrionGenieIntroTermsAndConditionsContextMap().build());
    }

    public final void trackStateIntroScreenLoad(@NotNull List<String> guestIds, @NotNull List<String> needsGeniePlusIds, @NotNull String pricePerUnit, @NotNull LocalDate searchDate) {
        Intrinsics.checkNotNullParameter(guestIds, OrionDeepLinkConstants.GUEST_IDS_KEY);
        Intrinsics.checkNotNullParameter(needsGeniePlusIds, "needsGeniePlusIds");
        Intrinsics.checkNotNullParameter(pricePerUnit, "pricePerUnit");
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        String analyticsOnboardingStatus = getAnalyticsOnboardingStatus(!guestIds.isEmpty() && needsGeniePlusIds.isEmpty());
        int size = guestIds.size();
        String str = searchDate.format(DateTimeFormatterPatterns.INSTANCE.getMonthDayYearWithSlashesPattern());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        getAnalyticsHelper().d(OrionGenieIntroAnalyticsConstants.STATE_GENIE_PLUS_PURCHASE_INTRO, this.callingClass, new OrionGenieIntroLandingContextMap(size, analyticsOnboardingStatus, pricePerUnit, str).build());
    }

    public final void trackStateSeeEligibleExp(@NotNull LocalDate searchDate, @NotNull List<String> experienceIds) {
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        Intrinsics.checkNotNullParameter(experienceIds, "experienceIds");
        String str = searchDate.format(DateTimeFormatterPatterns.INSTANCE.getMonthDayYearWithSlashesPattern());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        getAnalyticsHelper().b(OrionGenieIntroAnalyticsConstants.STATE_GENIE_PLUS_ELIGIBLE_ATTRACTIONS, new OrionGeniePlusEligibleAttractionsContextMap(str, experienceIds).build());
    }

    public final void trackStateSomethingWentWrongScreenLoad(@NotNull String userAlert, @NotNull String alertMessage, @NotNull String alertTitle) {
        Intrinsics.checkNotNullParameter(userAlert, "userAlert");
        Intrinsics.checkNotNullParameter(alertMessage, "alertMessage");
        Intrinsics.checkNotNullParameter(alertTitle, "alertTitle");
        getAnalyticsHelper().d(OrionGenieIntroAnalyticsConstants.STATE_GENIE_PLUS_PURCHASE_SOMETHING_WENT_WRONG, this.callingClass, new OrionGenieIntroSomethingWenWrongScreenLoadContextMap(userAlert, alertMessage, alertTitle).build());
    }
}

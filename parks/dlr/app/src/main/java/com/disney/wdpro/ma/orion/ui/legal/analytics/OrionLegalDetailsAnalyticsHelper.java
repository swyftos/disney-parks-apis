package com.disney.wdpro.ma.orion.ui.legal.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionAnalyticsProductType;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalytics;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.legal.analytics.maps.OrionLegalDetailsAnalyticsScreenLoadContextMap;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.time.LocalDate;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0001\u0018\u0000 \u00142\u00020\u0001:\u0002\u0015\u0014B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/legal/analytics/OrionLegalDetailsAnalyticsHelper;", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/OrionCommonAnalytics;", "", "callingClass", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/analytics/k;)V", OrionDeepLinkConstants.POLICY_TYPE_KEY, "Lcom/disney/wdpro/ma/orion/ui/common/analytics/OrionAnalyticsProductType;", ServicesConstants.PRODUCT_TYPE, "Lcom/disney/wdpro/ma/orion/ui/legal/analytics/OrionLegalDetailsAnalyticsHelper$LegalDetailsAnalyticsPair;", "getLegalDetailsAnalyticsPair", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/common/analytics/OrionAnalyticsProductType;)Lcom/disney/wdpro/ma/orion/ui/legal/analytics/OrionLegalDetailsAnalyticsHelper$LegalDetailsAnalyticsPair;", "Ljava/time/LocalDate;", "searchDate", "", "trackStateScreenLoad", "(Ljava/time/LocalDate;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/common/analytics/OrionAnalyticsProductType;)V", "Ljava/lang/String;", "Companion", "LegalDetailsAnalyticsPair", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionLegalDetailsAnalyticsHelper extends OrionCommonAnalytics {

    @NotNull
    private static final String EA_PURCHASE_IMPORTANT_DETAILS_SCREEN_PAGE = "commerce/experience/expeditedaccess/book/importantdetails";

    @NotNull
    private static final String FLEX_MODS_IMPORTANT_DETAILS_SCREEN_PAGE = "tools/experience/genieplus/modify/review/importantdetails";

    @NotNull
    private static final String GENIE_PURCHASE_IMPORTANT_DETAILS_SCREEN_PAGE = "tools/experience/geniepluspurchase/importantdetails";

    @NotNull
    private static final String GENIE_PURCHASE_TERMS_AND_CONDITIONS_SCREEN_PAGE = "tools/experience/geniepluspurchase/termsandconditions";

    @NotNull
    private static final String GENIE_RESERVE_IMPORTANT_DETAILS_SCREEN_PAGE = "tools/experience/genieplus/reserve/importantdetails";

    @NotNull
    private final String callingClass;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/legal/analytics/OrionLegalDetailsAnalyticsHelper$LegalDetailsAnalyticsPair;", "", "flowName", "", "screenState", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getFlowName", "()Ljava/lang/String;", "getScreenState", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class LegalDetailsAnalyticsPair {
        public static final int $stable = 0;

        @NotNull
        private final String flowName;

        @NotNull
        private final String screenState;

        public LegalDetailsAnalyticsPair(@NotNull String str, @NotNull String str2) {
            Intrinsics.checkNotNullParameter(str, "flowName");
            Intrinsics.checkNotNullParameter(str2, "screenState");
            this.flowName = str;
            this.screenState = str2;
        }

        public static /* synthetic */ LegalDetailsAnalyticsPair copy$default(LegalDetailsAnalyticsPair legalDetailsAnalyticsPair, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = legalDetailsAnalyticsPair.flowName;
            }
            if ((i & 2) != 0) {
                str2 = legalDetailsAnalyticsPair.screenState;
            }
            return legalDetailsAnalyticsPair.copy(str, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getFlowName() {
            return this.flowName;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getScreenState() {
            return this.screenState;
        }

        @NotNull
        public final LegalDetailsAnalyticsPair copy(@NotNull String flowName, @NotNull String screenState) {
            Intrinsics.checkNotNullParameter(flowName, "flowName");
            Intrinsics.checkNotNullParameter(screenState, "screenState");
            return new LegalDetailsAnalyticsPair(flowName, screenState);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LegalDetailsAnalyticsPair)) {
                return false;
            }
            LegalDetailsAnalyticsPair legalDetailsAnalyticsPair = (LegalDetailsAnalyticsPair) other;
            return Intrinsics.areEqual(this.flowName, legalDetailsAnalyticsPair.flowName) && Intrinsics.areEqual(this.screenState, legalDetailsAnalyticsPair.screenState);
        }

        @NotNull
        public final String getFlowName() {
            return this.flowName;
        }

        @NotNull
        public final String getScreenState() {
            return this.screenState;
        }

        public int hashCode() {
            return (this.flowName.hashCode() * 31) + this.screenState.hashCode();
        }

        @NotNull
        public String toString() {
            return "LegalDetailsAnalyticsPair(flowName=" + this.flowName + ", screenState=" + this.screenState + ")";
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OrionAnalyticsProductType.values().length];
            try {
                iArr[OrionAnalyticsProductType.INDIVIDUAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OrionAnalyticsProductType.FLEX.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OrionAnalyticsProductType.FLEX_MODS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[OrionAnalyticsProductType.GENIE_PLUS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[OrionAnalyticsProductType.NONE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public OrionLegalDetailsAnalyticsHelper(@MACallingClass @NotNull String str, @NotNull k kVar) {
        super(kVar);
        Intrinsics.checkNotNullParameter(str, "callingClass");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.callingClass = str;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final LegalDetailsAnalyticsPair getLegalDetailsAnalyticsPair(String policyType, OrionAnalyticsProductType productType) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[productType.ordinal()];
        if (i == 1) {
            return new LegalDetailsAnalyticsPair("Genie_Expedited_Access", EA_PURCHASE_IMPORTANT_DETAILS_SCREEN_PAGE);
        }
        if (i == 2) {
            return new LegalDetailsAnalyticsPair("Genie_Plus_Reservation", GENIE_RESERVE_IMPORTANT_DETAILS_SCREEN_PAGE);
        }
        if (i == 3) {
            return new LegalDetailsAnalyticsPair("Genie_Plus_Modification", FLEX_MODS_IMPORTANT_DETAILS_SCREEN_PAGE);
        }
        if (i == 4) {
            return Intrinsics.areEqual(policyType, "GENIE_PLUS_OVERVIEW") ? new LegalDetailsAnalyticsPair("Genie_Plus_Purchase", GENIE_PURCHASE_TERMS_AND_CONDITIONS_SCREEN_PAGE) : new LegalDetailsAnalyticsPair("Genie_Plus_Purchase", GENIE_PURCHASE_IMPORTANT_DETAILS_SCREEN_PAGE);
        }
        if (i == 5) {
            return new LegalDetailsAnalyticsPair("", "");
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void trackStateScreenLoad(@NotNull LocalDate searchDate, @NotNull String policyType, @NotNull OrionAnalyticsProductType productType) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        Intrinsics.checkNotNullParameter(policyType, OrionDeepLinkConstants.POLICY_TYPE_KEY);
        Intrinsics.checkNotNullParameter(productType, ServicesConstants.PRODUCT_TYPE);
        LegalDetailsAnalyticsPair legalDetailsAnalyticsPair = getLegalDetailsAnalyticsPair(policyType, productType);
        String str = searchDate.format(DateTimeFormatterPatterns.INSTANCE.getMonthDayYearWithSlashesPattern());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        getAnalyticsHelper().d(legalDetailsAnalyticsPair.getScreenState(), this.callingClass, new OrionLegalDetailsAnalyticsScreenLoadContextMap("0", str, legalDetailsAnalyticsPair.getFlowName()).build());
    }
}

package com.disney.wdpro.ma.orion.cms.dynamicdata.review.purchase.genie_plus.v2;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionDialogWithSingleOptionContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionDialogWithTwoOptionsContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionErrorBannerScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionImportantDetailsScreenContent;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.time.LocalDate;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001e\b\u0086\b\u0018\u0000 [2\u00020\u0001:\u0005\\]^_[B\u0099\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\u0006\u0010\u000e\u001a\u00020\u0004\u0012\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00180\u000f¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010 \u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u0015\u0010#\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u0002¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b)\u0010(J\u0010\u0010*\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b*\u0010(J\u0010\u0010+\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b-\u0010(J\u0010\u0010.\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b.\u0010(J\u0010\u0010/\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b/\u0010(J\u0010\u00100\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b0\u0010(J\u0010\u00101\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b1\u0010(J\u001c\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00100\u000fHÆ\u0003¢\u0006\u0004\b2\u00103J\u0010\u00104\u001a\u00020\u0012HÆ\u0003¢\u0006\u0004\b4\u00105J\u0010\u00106\u001a\u00020\u0014HÆ\u0003¢\u0006\u0004\b6\u00107J\u0010\u00108\u001a\u00020\u0016HÆ\u0003¢\u0006\u0004\b8\u00109J\u001c\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00180\u000fHÆ\u0003¢\u0006\u0004\b:\u00103J¾\u0001\u0010;\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\u00042\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00100\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\u0014\b\u0002\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00180\u000fHÆ\u0001¢\u0006\u0004\b;\u0010<J\u0010\u0010=\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b=\u0010&J\u0010\u0010?\u001a\u00020>HÖ\u0001¢\u0006\u0004\b?\u0010@J\u001a\u0010C\u001a\u00020B2\b\u0010A\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\bC\u0010DR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010E\u001a\u0004\bF\u0010&R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010G\u001a\u0004\bH\u0010(R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010G\u001a\u0004\bI\u0010(R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010G\u001a\u0004\bJ\u0010(R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010K\u001a\u0004\bL\u0010,R\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010G\u001a\u0004\bM\u0010(R\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010G\u001a\u0004\bN\u0010(R\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010G\u001a\u0004\bO\u0010(R\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010G\u001a\u0004\bP\u0010(R\u0017\u0010\u000e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010G\u001a\u0004\bQ\u0010(R#\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00100\u000f8\u0006¢\u0006\f\n\u0004\b\u0011\u0010R\u001a\u0004\bS\u00103R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010T\u001a\u0004\bU\u00105R\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010V\u001a\u0004\bW\u00107R\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010X\u001a\u0004\bY\u00109R#\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00180\u000f8\u0006¢\u0006\f\n\u0004\b\u0019\u0010R\u001a\u0004\bZ\u00103¨\u0006`"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/OrionGenieReviewDetailsV2ScreenContent;", "", "", "operationalDateToday", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "screenTitle", "validDateLabel", "subTotal", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionImportantDetailsScreenContent;", "importantDetails", "legalDisclaimerText", "primaryCTA", "secondaryCTA", "removeCTA", "loading", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionErrorBannerScreenContent;", "errorBanners", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/OrionGenieReviewDetailsV2ScreenContent$OrionReviewDetailsDialogsContent;", "dialogs", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/OrionGenieReviewDetailsV2ScreenContent$OrionReviewDetailsEmptyStateScreenContent;", "emptyState", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/OrionGenieReviewDetailsV2ScreenContent$OrionReviewDetailsLoadingFailedErrorScreenContent;", "experienceLoadingFailedError", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/OrionGenieReviewDetailsV2ScreenContent$OrionReviewDetailsWarningStateScreenContent;", "warningStates", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionImportantDetailsScreenContent;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/Map;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/OrionGenieReviewDetailsV2ScreenContent$OrionReviewDetailsDialogsContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/OrionGenieReviewDetailsV2ScreenContent$OrionReviewDetailsEmptyStateScreenContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/OrionGenieReviewDetailsV2ScreenContent$OrionReviewDetailsLoadingFailedErrorScreenContent;Ljava/util/Map;)V", "Ljava/time/LocalDate;", "date", "Lcom/disney/wdpro/commons/x;", "time", "getValidDateWithTodayText", "(Ljava/time/LocalDate;Lcom/disney/wdpro/commons/x;)Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "textToReplace", "getSubTotalTextWithAccessibility", "(Ljava/lang/String;)Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component1", "()Ljava/lang/String;", "component2", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component3", "component4", "component5", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionImportantDetailsScreenContent;", "component6", "component7", "component8", "component9", "component10", "component11", "()Ljava/util/Map;", "component12", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/OrionGenieReviewDetailsV2ScreenContent$OrionReviewDetailsDialogsContent;", "component13", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/OrionGenieReviewDetailsV2ScreenContent$OrionReviewDetailsEmptyStateScreenContent;", "component14", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/OrionGenieReviewDetailsV2ScreenContent$OrionReviewDetailsLoadingFailedErrorScreenContent;", "component15", "copy", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionImportantDetailsScreenContent;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/Map;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/OrionGenieReviewDetailsV2ScreenContent$OrionReviewDetailsDialogsContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/OrionGenieReviewDetailsV2ScreenContent$OrionReviewDetailsEmptyStateScreenContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/OrionGenieReviewDetailsV2ScreenContent$OrionReviewDetailsLoadingFailedErrorScreenContent;Ljava/util/Map;)Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/OrionGenieReviewDetailsV2ScreenContent;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getOperationalDateToday", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getScreenTitle", "getValidDateLabel", "getSubTotal", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionImportantDetailsScreenContent;", "getImportantDetails", "getLegalDisclaimerText", "getPrimaryCTA", "getSecondaryCTA", "getRemoveCTA", "getLoading", "Ljava/util/Map;", "getErrorBanners", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/OrionGenieReviewDetailsV2ScreenContent$OrionReviewDetailsDialogsContent;", "getDialogs", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/OrionGenieReviewDetailsV2ScreenContent$OrionReviewDetailsEmptyStateScreenContent;", "getEmptyState", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/OrionGenieReviewDetailsV2ScreenContent$OrionReviewDetailsLoadingFailedErrorScreenContent;", "getExperienceLoadingFailedError", "getWarningStates", "Companion", "OrionReviewDetailsEmptyStateScreenContent", "OrionReviewDetailsDialogsContent", "OrionReviewDetailsLoadingFailedErrorScreenContent", "OrionReviewDetailsWarningStateScreenContent", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionGenieReviewDetailsV2ScreenContent {

    @NotNull
    private static final String DATE_PLACEHOLDER = "{date}";

    @NotNull
    private static final String PRICE_PLACEHOLDER = "{price}";

    @NotNull
    private final OrionReviewDetailsDialogsContent dialogs;

    @NotNull
    private final OrionReviewDetailsEmptyStateScreenContent emptyState;

    @NotNull
    private final Map<String, OrionErrorBannerScreenContent> errorBanners;

    @NotNull
    private final OrionReviewDetailsLoadingFailedErrorScreenContent experienceLoadingFailedError;

    @NotNull
    private final OrionImportantDetailsScreenContent importantDetails;

    @NotNull
    private final TextWithAccessibility legalDisclaimerText;

    @NotNull
    private final TextWithAccessibility loading;

    @NotNull
    private final String operationalDateToday;

    @NotNull
    private final TextWithAccessibility primaryCTA;

    @NotNull
    private final TextWithAccessibility removeCTA;

    @NotNull
    private final TextWithAccessibility screenTitle;

    @NotNull
    private final TextWithAccessibility secondaryCTA;

    @NotNull
    private final TextWithAccessibility subTotal;

    @NotNull
    private final TextWithAccessibility validDateLabel;

    @NotNull
    private final Map<String, OrionReviewDetailsWarningStateScreenContent> warningStates;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/OrionGenieReviewDetailsV2ScreenContent$OrionReviewDetailsDialogsContent;", "", "remove", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionDialogWithTwoOptionsContent;", "expired", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionDialogWithSingleOptionContent;", "exitScreen", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionDialogWithTwoOptionsContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionDialogWithSingleOptionContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionDialogWithTwoOptionsContent;)V", "getRemove", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionDialogWithTwoOptionsContent;", "getExpired", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionDialogWithSingleOptionContent;", "getExitScreen", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionReviewDetailsDialogsContent {

        @NotNull
        private final OrionDialogWithTwoOptionsContent exitScreen;

        @NotNull
        private final OrionDialogWithSingleOptionContent expired;

        @NotNull
        private final OrionDialogWithTwoOptionsContent remove;

        public OrionReviewDetailsDialogsContent(@NotNull OrionDialogWithTwoOptionsContent orionDialogWithTwoOptionsContent, @NotNull OrionDialogWithSingleOptionContent orionDialogWithSingleOptionContent, @NotNull OrionDialogWithTwoOptionsContent orionDialogWithTwoOptionsContent2) {
            Intrinsics.checkNotNullParameter(orionDialogWithTwoOptionsContent, "remove");
            Intrinsics.checkNotNullParameter(orionDialogWithSingleOptionContent, "expired");
            Intrinsics.checkNotNullParameter(orionDialogWithTwoOptionsContent2, "exitScreen");
            this.remove = orionDialogWithTwoOptionsContent;
            this.expired = orionDialogWithSingleOptionContent;
            this.exitScreen = orionDialogWithTwoOptionsContent2;
        }

        public static /* synthetic */ OrionReviewDetailsDialogsContent copy$default(OrionReviewDetailsDialogsContent orionReviewDetailsDialogsContent, OrionDialogWithTwoOptionsContent orionDialogWithTwoOptionsContent, OrionDialogWithSingleOptionContent orionDialogWithSingleOptionContent, OrionDialogWithTwoOptionsContent orionDialogWithTwoOptionsContent2, int i, Object obj) {
            if ((i & 1) != 0) {
                orionDialogWithTwoOptionsContent = orionReviewDetailsDialogsContent.remove;
            }
            if ((i & 2) != 0) {
                orionDialogWithSingleOptionContent = orionReviewDetailsDialogsContent.expired;
            }
            if ((i & 4) != 0) {
                orionDialogWithTwoOptionsContent2 = orionReviewDetailsDialogsContent.exitScreen;
            }
            return orionReviewDetailsDialogsContent.copy(orionDialogWithTwoOptionsContent, orionDialogWithSingleOptionContent, orionDialogWithTwoOptionsContent2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OrionDialogWithTwoOptionsContent getRemove() {
            return this.remove;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final OrionDialogWithSingleOptionContent getExpired() {
            return this.expired;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final OrionDialogWithTwoOptionsContent getExitScreen() {
            return this.exitScreen;
        }

        @NotNull
        public final OrionReviewDetailsDialogsContent copy(@NotNull OrionDialogWithTwoOptionsContent remove, @NotNull OrionDialogWithSingleOptionContent expired, @NotNull OrionDialogWithTwoOptionsContent exitScreen) {
            Intrinsics.checkNotNullParameter(remove, "remove");
            Intrinsics.checkNotNullParameter(expired, "expired");
            Intrinsics.checkNotNullParameter(exitScreen, "exitScreen");
            return new OrionReviewDetailsDialogsContent(remove, expired, exitScreen);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionReviewDetailsDialogsContent)) {
                return false;
            }
            OrionReviewDetailsDialogsContent orionReviewDetailsDialogsContent = (OrionReviewDetailsDialogsContent) other;
            return Intrinsics.areEqual(this.remove, orionReviewDetailsDialogsContent.remove) && Intrinsics.areEqual(this.expired, orionReviewDetailsDialogsContent.expired) && Intrinsics.areEqual(this.exitScreen, orionReviewDetailsDialogsContent.exitScreen);
        }

        @NotNull
        public final OrionDialogWithTwoOptionsContent getExitScreen() {
            return this.exitScreen;
        }

        @NotNull
        public final OrionDialogWithSingleOptionContent getExpired() {
            return this.expired;
        }

        @NotNull
        public final OrionDialogWithTwoOptionsContent getRemove() {
            return this.remove;
        }

        public int hashCode() {
            return (((this.remove.hashCode() * 31) + this.expired.hashCode()) * 31) + this.exitScreen.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionReviewDetailsDialogsContent(remove=" + this.remove + ", expired=" + this.expired + ", exitScreen=" + this.exitScreen + ")";
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/OrionGenieReviewDetailsV2ScreenContent$OrionReviewDetailsEmptyStateScreenContent;", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "asset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/assets/MAAssetType;)V", "getText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionReviewDetailsEmptyStateScreenContent {

        @NotNull
        private final MAAssetType asset;

        @NotNull
        private final TextWithAccessibility text;

        public OrionReviewDetailsEmptyStateScreenContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull MAAssetType mAAssetType) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
            Intrinsics.checkNotNullParameter(mAAssetType, "asset");
            this.text = textWithAccessibility;
            this.asset = mAAssetType;
        }

        public static /* synthetic */ OrionReviewDetailsEmptyStateScreenContent copy$default(OrionReviewDetailsEmptyStateScreenContent orionReviewDetailsEmptyStateScreenContent, TextWithAccessibility textWithAccessibility, MAAssetType mAAssetType, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = orionReviewDetailsEmptyStateScreenContent.text;
            }
            if ((i & 2) != 0) {
                mAAssetType = orionReviewDetailsEmptyStateScreenContent.asset;
            }
            return orionReviewDetailsEmptyStateScreenContent.copy(textWithAccessibility, mAAssetType);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getText() {
            return this.text;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MAAssetType getAsset() {
            return this.asset;
        }

        @NotNull
        public final OrionReviewDetailsEmptyStateScreenContent copy(@NotNull TextWithAccessibility text, @NotNull MAAssetType asset) {
            Intrinsics.checkNotNullParameter(text, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
            Intrinsics.checkNotNullParameter(asset, "asset");
            return new OrionReviewDetailsEmptyStateScreenContent(text, asset);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionReviewDetailsEmptyStateScreenContent)) {
                return false;
            }
            OrionReviewDetailsEmptyStateScreenContent orionReviewDetailsEmptyStateScreenContent = (OrionReviewDetailsEmptyStateScreenContent) other;
            return Intrinsics.areEqual(this.text, orionReviewDetailsEmptyStateScreenContent.text) && Intrinsics.areEqual(this.asset, orionReviewDetailsEmptyStateScreenContent.asset);
        }

        @NotNull
        public final MAAssetType getAsset() {
            return this.asset;
        }

        @NotNull
        public final TextWithAccessibility getText() {
            return this.text;
        }

        public int hashCode() {
            return (this.text.hashCode() * 31) + this.asset.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionReviewDetailsEmptyStateScreenContent(text=" + this.text + ", asset=" + this.asset + ")";
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/OrionGenieReviewDetailsV2ScreenContent$OrionReviewDetailsLoadingFailedErrorScreenContent;", "", "assetId", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "retryLink", "title", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getAssetId", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getDescription", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getRetryLink", "getTitle", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionReviewDetailsLoadingFailedErrorScreenContent {

        @NotNull
        private final MAAssetType assetId;

        @NotNull
        private final TextWithAccessibility description;

        @NotNull
        private final TextWithAccessibility retryLink;

        @NotNull
        private final TextWithAccessibility title;

        public OrionReviewDetailsLoadingFailedErrorScreenContent(@NotNull MAAssetType mAAssetType, @NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3) {
            Intrinsics.checkNotNullParameter(mAAssetType, "assetId");
            Intrinsics.checkNotNullParameter(textWithAccessibility, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE);
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "retryLink");
            Intrinsics.checkNotNullParameter(textWithAccessibility3, "title");
            this.assetId = mAAssetType;
            this.description = textWithAccessibility;
            this.retryLink = textWithAccessibility2;
            this.title = textWithAccessibility3;
        }

        public static /* synthetic */ OrionReviewDetailsLoadingFailedErrorScreenContent copy$default(OrionReviewDetailsLoadingFailedErrorScreenContent orionReviewDetailsLoadingFailedErrorScreenContent, MAAssetType mAAssetType, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, int i, Object obj) {
            if ((i & 1) != 0) {
                mAAssetType = orionReviewDetailsLoadingFailedErrorScreenContent.assetId;
            }
            if ((i & 2) != 0) {
                textWithAccessibility = orionReviewDetailsLoadingFailedErrorScreenContent.description;
            }
            if ((i & 4) != 0) {
                textWithAccessibility2 = orionReviewDetailsLoadingFailedErrorScreenContent.retryLink;
            }
            if ((i & 8) != 0) {
                textWithAccessibility3 = orionReviewDetailsLoadingFailedErrorScreenContent.title;
            }
            return orionReviewDetailsLoadingFailedErrorScreenContent.copy(mAAssetType, textWithAccessibility, textWithAccessibility2, textWithAccessibility3);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAAssetType getAssetId() {
            return this.assetId;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getDescription() {
            return this.description;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final TextWithAccessibility getRetryLink() {
            return this.retryLink;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        @NotNull
        public final OrionReviewDetailsLoadingFailedErrorScreenContent copy(@NotNull MAAssetType assetId, @NotNull TextWithAccessibility description, @NotNull TextWithAccessibility retryLink, @NotNull TextWithAccessibility title) {
            Intrinsics.checkNotNullParameter(assetId, "assetId");
            Intrinsics.checkNotNullParameter(description, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE);
            Intrinsics.checkNotNullParameter(retryLink, "retryLink");
            Intrinsics.checkNotNullParameter(title, "title");
            return new OrionReviewDetailsLoadingFailedErrorScreenContent(assetId, description, retryLink, title);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionReviewDetailsLoadingFailedErrorScreenContent)) {
                return false;
            }
            OrionReviewDetailsLoadingFailedErrorScreenContent orionReviewDetailsLoadingFailedErrorScreenContent = (OrionReviewDetailsLoadingFailedErrorScreenContent) other;
            return Intrinsics.areEqual(this.assetId, orionReviewDetailsLoadingFailedErrorScreenContent.assetId) && Intrinsics.areEqual(this.description, orionReviewDetailsLoadingFailedErrorScreenContent.description) && Intrinsics.areEqual(this.retryLink, orionReviewDetailsLoadingFailedErrorScreenContent.retryLink) && Intrinsics.areEqual(this.title, orionReviewDetailsLoadingFailedErrorScreenContent.title);
        }

        @NotNull
        public final MAAssetType getAssetId() {
            return this.assetId;
        }

        @NotNull
        public final TextWithAccessibility getDescription() {
            return this.description;
        }

        @NotNull
        public final TextWithAccessibility getRetryLink() {
            return this.retryLink;
        }

        @NotNull
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        public int hashCode() {
            return (((((this.assetId.hashCode() * 31) + this.description.hashCode()) * 31) + this.retryLink.hashCode()) * 31) + this.title.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionReviewDetailsLoadingFailedErrorScreenContent(assetId=" + this.assetId + ", description=" + this.description + ", retryLink=" + this.retryLink + ", title=" + this.title + ")";
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review/purchase/genie_plus/v2/OrionGenieReviewDetailsV2ScreenContent$OrionReviewDetailsWarningStateScreenContent;", "", "asset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionReviewDetailsWarningStateScreenContent {

        @NotNull
        private final MAAssetType asset;

        @NotNull
        private final TextWithAccessibility text;

        public OrionReviewDetailsWarningStateScreenContent(@NotNull MAAssetType mAAssetType, @NotNull TextWithAccessibility textWithAccessibility) {
            Intrinsics.checkNotNullParameter(mAAssetType, "asset");
            Intrinsics.checkNotNullParameter(textWithAccessibility, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
            this.asset = mAAssetType;
            this.text = textWithAccessibility;
        }

        public static /* synthetic */ OrionReviewDetailsWarningStateScreenContent copy$default(OrionReviewDetailsWarningStateScreenContent orionReviewDetailsWarningStateScreenContent, MAAssetType mAAssetType, TextWithAccessibility textWithAccessibility, int i, Object obj) {
            if ((i & 1) != 0) {
                mAAssetType = orionReviewDetailsWarningStateScreenContent.asset;
            }
            if ((i & 2) != 0) {
                textWithAccessibility = orionReviewDetailsWarningStateScreenContent.text;
            }
            return orionReviewDetailsWarningStateScreenContent.copy(mAAssetType, textWithAccessibility);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAAssetType getAsset() {
            return this.asset;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getText() {
            return this.text;
        }

        @NotNull
        public final OrionReviewDetailsWarningStateScreenContent copy(@NotNull MAAssetType asset, @NotNull TextWithAccessibility text) {
            Intrinsics.checkNotNullParameter(asset, "asset");
            Intrinsics.checkNotNullParameter(text, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
            return new OrionReviewDetailsWarningStateScreenContent(asset, text);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionReviewDetailsWarningStateScreenContent)) {
                return false;
            }
            OrionReviewDetailsWarningStateScreenContent orionReviewDetailsWarningStateScreenContent = (OrionReviewDetailsWarningStateScreenContent) other;
            return Intrinsics.areEqual(this.asset, orionReviewDetailsWarningStateScreenContent.asset) && Intrinsics.areEqual(this.text, orionReviewDetailsWarningStateScreenContent.text);
        }

        @NotNull
        public final MAAssetType getAsset() {
            return this.asset;
        }

        @NotNull
        public final TextWithAccessibility getText() {
            return this.text;
        }

        public int hashCode() {
            return (this.asset.hashCode() * 31) + this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionReviewDetailsWarningStateScreenContent(asset=" + this.asset + ", text=" + this.text + ")";
        }
    }

    public OrionGenieReviewDetailsV2ScreenContent(@NotNull String str, @NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull OrionImportantDetailsScreenContent orionImportantDetailsScreenContent, @NotNull TextWithAccessibility textWithAccessibility4, @NotNull TextWithAccessibility textWithAccessibility5, @NotNull TextWithAccessibility textWithAccessibility6, @NotNull TextWithAccessibility textWithAccessibility7, @NotNull TextWithAccessibility textWithAccessibility8, @NotNull Map<String, OrionErrorBannerScreenContent> map, @NotNull OrionReviewDetailsDialogsContent orionReviewDetailsDialogsContent, @NotNull OrionReviewDetailsEmptyStateScreenContent orionReviewDetailsEmptyStateScreenContent, @NotNull OrionReviewDetailsLoadingFailedErrorScreenContent orionReviewDetailsLoadingFailedErrorScreenContent, @NotNull Map<String, OrionReviewDetailsWarningStateScreenContent> map2) {
        Intrinsics.checkNotNullParameter(str, "operationalDateToday");
        Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "validDateLabel");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "subTotal");
        Intrinsics.checkNotNullParameter(orionImportantDetailsScreenContent, "importantDetails");
        Intrinsics.checkNotNullParameter(textWithAccessibility4, "legalDisclaimerText");
        Intrinsics.checkNotNullParameter(textWithAccessibility5, "primaryCTA");
        Intrinsics.checkNotNullParameter(textWithAccessibility6, "secondaryCTA");
        Intrinsics.checkNotNullParameter(textWithAccessibility7, "removeCTA");
        Intrinsics.checkNotNullParameter(textWithAccessibility8, "loading");
        Intrinsics.checkNotNullParameter(map, "errorBanners");
        Intrinsics.checkNotNullParameter(orionReviewDetailsDialogsContent, "dialogs");
        Intrinsics.checkNotNullParameter(orionReviewDetailsEmptyStateScreenContent, "emptyState");
        Intrinsics.checkNotNullParameter(orionReviewDetailsLoadingFailedErrorScreenContent, "experienceLoadingFailedError");
        Intrinsics.checkNotNullParameter(map2, "warningStates");
        this.operationalDateToday = str;
        this.screenTitle = textWithAccessibility;
        this.validDateLabel = textWithAccessibility2;
        this.subTotal = textWithAccessibility3;
        this.importantDetails = orionImportantDetailsScreenContent;
        this.legalDisclaimerText = textWithAccessibility4;
        this.primaryCTA = textWithAccessibility5;
        this.secondaryCTA = textWithAccessibility6;
        this.removeCTA = textWithAccessibility7;
        this.loading = textWithAccessibility8;
        this.errorBanners = map;
        this.dialogs = orionReviewDetailsDialogsContent;
        this.emptyState = orionReviewDetailsEmptyStateScreenContent;
        this.experienceLoadingFailedError = orionReviewDetailsLoadingFailedErrorScreenContent;
        this.warningStates = map2;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOperationalDateToday() {
        return this.operationalDateToday;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final TextWithAccessibility getLoading() {
        return this.loading;
    }

    @NotNull
    public final Map<String, OrionErrorBannerScreenContent> component11() {
        return this.errorBanners;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final OrionReviewDetailsDialogsContent getDialogs() {
        return this.dialogs;
    }

    @NotNull
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final OrionReviewDetailsEmptyStateScreenContent getEmptyState() {
        return this.emptyState;
    }

    @NotNull
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final OrionReviewDetailsLoadingFailedErrorScreenContent getExperienceLoadingFailedError() {
        return this.experienceLoadingFailedError;
    }

    @NotNull
    public final Map<String, OrionReviewDetailsWarningStateScreenContent> component15() {
        return this.warningStates;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextWithAccessibility getScreenTitle() {
        return this.screenTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextWithAccessibility getValidDateLabel() {
        return this.validDateLabel;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TextWithAccessibility getSubTotal() {
        return this.subTotal;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final OrionImportantDetailsScreenContent getImportantDetails() {
        return this.importantDetails;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final TextWithAccessibility getLegalDisclaimerText() {
        return this.legalDisclaimerText;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final TextWithAccessibility getPrimaryCTA() {
        return this.primaryCTA;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final TextWithAccessibility getSecondaryCTA() {
        return this.secondaryCTA;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final TextWithAccessibility getRemoveCTA() {
        return this.removeCTA;
    }

    @NotNull
    public final OrionGenieReviewDetailsV2ScreenContent copy(@NotNull String operationalDateToday, @NotNull TextWithAccessibility screenTitle, @NotNull TextWithAccessibility validDateLabel, @NotNull TextWithAccessibility subTotal, @NotNull OrionImportantDetailsScreenContent importantDetails, @NotNull TextWithAccessibility legalDisclaimerText, @NotNull TextWithAccessibility primaryCTA, @NotNull TextWithAccessibility secondaryCTA, @NotNull TextWithAccessibility removeCTA, @NotNull TextWithAccessibility loading, @NotNull Map<String, OrionErrorBannerScreenContent> errorBanners, @NotNull OrionReviewDetailsDialogsContent dialogs, @NotNull OrionReviewDetailsEmptyStateScreenContent emptyState, @NotNull OrionReviewDetailsLoadingFailedErrorScreenContent experienceLoadingFailedError, @NotNull Map<String, OrionReviewDetailsWarningStateScreenContent> warningStates) {
        Intrinsics.checkNotNullParameter(operationalDateToday, "operationalDateToday");
        Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
        Intrinsics.checkNotNullParameter(validDateLabel, "validDateLabel");
        Intrinsics.checkNotNullParameter(subTotal, "subTotal");
        Intrinsics.checkNotNullParameter(importantDetails, "importantDetails");
        Intrinsics.checkNotNullParameter(legalDisclaimerText, "legalDisclaimerText");
        Intrinsics.checkNotNullParameter(primaryCTA, "primaryCTA");
        Intrinsics.checkNotNullParameter(secondaryCTA, "secondaryCTA");
        Intrinsics.checkNotNullParameter(removeCTA, "removeCTA");
        Intrinsics.checkNotNullParameter(loading, "loading");
        Intrinsics.checkNotNullParameter(errorBanners, "errorBanners");
        Intrinsics.checkNotNullParameter(dialogs, "dialogs");
        Intrinsics.checkNotNullParameter(emptyState, "emptyState");
        Intrinsics.checkNotNullParameter(experienceLoadingFailedError, "experienceLoadingFailedError");
        Intrinsics.checkNotNullParameter(warningStates, "warningStates");
        return new OrionGenieReviewDetailsV2ScreenContent(operationalDateToday, screenTitle, validDateLabel, subTotal, importantDetails, legalDisclaimerText, primaryCTA, secondaryCTA, removeCTA, loading, errorBanners, dialogs, emptyState, experienceLoadingFailedError, warningStates);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionGenieReviewDetailsV2ScreenContent)) {
            return false;
        }
        OrionGenieReviewDetailsV2ScreenContent orionGenieReviewDetailsV2ScreenContent = (OrionGenieReviewDetailsV2ScreenContent) other;
        return Intrinsics.areEqual(this.operationalDateToday, orionGenieReviewDetailsV2ScreenContent.operationalDateToday) && Intrinsics.areEqual(this.screenTitle, orionGenieReviewDetailsV2ScreenContent.screenTitle) && Intrinsics.areEqual(this.validDateLabel, orionGenieReviewDetailsV2ScreenContent.validDateLabel) && Intrinsics.areEqual(this.subTotal, orionGenieReviewDetailsV2ScreenContent.subTotal) && Intrinsics.areEqual(this.importantDetails, orionGenieReviewDetailsV2ScreenContent.importantDetails) && Intrinsics.areEqual(this.legalDisclaimerText, orionGenieReviewDetailsV2ScreenContent.legalDisclaimerText) && Intrinsics.areEqual(this.primaryCTA, orionGenieReviewDetailsV2ScreenContent.primaryCTA) && Intrinsics.areEqual(this.secondaryCTA, orionGenieReviewDetailsV2ScreenContent.secondaryCTA) && Intrinsics.areEqual(this.removeCTA, orionGenieReviewDetailsV2ScreenContent.removeCTA) && Intrinsics.areEqual(this.loading, orionGenieReviewDetailsV2ScreenContent.loading) && Intrinsics.areEqual(this.errorBanners, orionGenieReviewDetailsV2ScreenContent.errorBanners) && Intrinsics.areEqual(this.dialogs, orionGenieReviewDetailsV2ScreenContent.dialogs) && Intrinsics.areEqual(this.emptyState, orionGenieReviewDetailsV2ScreenContent.emptyState) && Intrinsics.areEqual(this.experienceLoadingFailedError, orionGenieReviewDetailsV2ScreenContent.experienceLoadingFailedError) && Intrinsics.areEqual(this.warningStates, orionGenieReviewDetailsV2ScreenContent.warningStates);
    }

    @NotNull
    public final OrionReviewDetailsDialogsContent getDialogs() {
        return this.dialogs;
    }

    @NotNull
    public final OrionReviewDetailsEmptyStateScreenContent getEmptyState() {
        return this.emptyState;
    }

    @NotNull
    public final Map<String, OrionErrorBannerScreenContent> getErrorBanners() {
        return this.errorBanners;
    }

    @NotNull
    public final OrionReviewDetailsLoadingFailedErrorScreenContent getExperienceLoadingFailedError() {
        return this.experienceLoadingFailedError;
    }

    @NotNull
    public final OrionImportantDetailsScreenContent getImportantDetails() {
        return this.importantDetails;
    }

    @NotNull
    public final TextWithAccessibility getLegalDisclaimerText() {
        return this.legalDisclaimerText;
    }

    @NotNull
    public final TextWithAccessibility getLoading() {
        return this.loading;
    }

    @NotNull
    public final String getOperationalDateToday() {
        return this.operationalDateToday;
    }

    @NotNull
    public final TextWithAccessibility getPrimaryCTA() {
        return this.primaryCTA;
    }

    @NotNull
    public final TextWithAccessibility getRemoveCTA() {
        return this.removeCTA;
    }

    @NotNull
    public final TextWithAccessibility getScreenTitle() {
        return this.screenTitle;
    }

    @NotNull
    public final TextWithAccessibility getSecondaryCTA() {
        return this.secondaryCTA;
    }

    @NotNull
    public final TextWithAccessibility getSubTotal() {
        return this.subTotal;
    }

    @NotNull
    public final TextWithAccessibility getSubTotalTextWithAccessibility(@NotNull String textToReplace) {
        Intrinsics.checkNotNullParameter(textToReplace, "textToReplace");
        return TextWithAccessibility.Companion.toAccessibilityText(this.subTotal.getText(), StringsKt.replace$default(this.subTotal.getAccessibilityText(), PRICE_PLACEHOLDER, textToReplace, false, 4, (Object) null));
    }

    @NotNull
    public final TextWithAccessibility getValidDateLabel() {
        return this.validDateLabel;
    }

    @NotNull
    public final TextWithAccessibility getValidDateWithTodayText(@NotNull LocalDate date, @NotNull x time) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(time, "time");
        String str = Intrinsics.areEqual(TimeExtensionsKt.toLocalDate(time), date) ? this.operationalDateToday : "";
        String str2 = str + ", " + date.format(DateTimeFormatterPatterns.INSTANCE.getMonthDayYearPattern());
        return TextWithAccessibility.Companion.toAccessibilityText(StringsKt.replace$default(this.validDateLabel.getText(), DATE_PLACEHOLDER, str2, false, 4, (Object) null), StringsKt.replace$default(this.validDateLabel.getAccessibilityText(), DATE_PLACEHOLDER, str2, false, 4, (Object) null));
    }

    @NotNull
    public final Map<String, OrionReviewDetailsWarningStateScreenContent> getWarningStates() {
        return this.warningStates;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((this.operationalDateToday.hashCode() * 31) + this.screenTitle.hashCode()) * 31) + this.validDateLabel.hashCode()) * 31) + this.subTotal.hashCode()) * 31) + this.importantDetails.hashCode()) * 31) + this.legalDisclaimerText.hashCode()) * 31) + this.primaryCTA.hashCode()) * 31) + this.secondaryCTA.hashCode()) * 31) + this.removeCTA.hashCode()) * 31) + this.loading.hashCode()) * 31) + this.errorBanners.hashCode()) * 31) + this.dialogs.hashCode()) * 31) + this.emptyState.hashCode()) * 31) + this.experienceLoadingFailedError.hashCode()) * 31) + this.warningStates.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionGenieReviewDetailsV2ScreenContent(operationalDateToday=" + this.operationalDateToday + ", screenTitle=" + this.screenTitle + ", validDateLabel=" + this.validDateLabel + ", subTotal=" + this.subTotal + ", importantDetails=" + this.importantDetails + ", legalDisclaimerText=" + this.legalDisclaimerText + ", primaryCTA=" + this.primaryCTA + ", secondaryCTA=" + this.secondaryCTA + ", removeCTA=" + this.removeCTA + ", loading=" + this.loading + ", errorBanners=" + this.errorBanners + ", dialogs=" + this.dialogs + ", emptyState=" + this.emptyState + ", experienceLoadingFailedError=" + this.experienceLoadingFailedError + ", warningStates=" + this.warningStates + ")";
    }

    public /* synthetic */ OrionGenieReviewDetailsV2ScreenContent(String str, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, OrionImportantDetailsScreenContent orionImportantDetailsScreenContent, TextWithAccessibility textWithAccessibility4, TextWithAccessibility textWithAccessibility5, TextWithAccessibility textWithAccessibility6, TextWithAccessibility textWithAccessibility7, TextWithAccessibility textWithAccessibility8, Map map, OrionReviewDetailsDialogsContent orionReviewDetailsDialogsContent, OrionReviewDetailsEmptyStateScreenContent orionReviewDetailsEmptyStateScreenContent, OrionReviewDetailsLoadingFailedErrorScreenContent orionReviewDetailsLoadingFailedErrorScreenContent, Map map2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "Today" : str, textWithAccessibility, textWithAccessibility2, textWithAccessibility3, orionImportantDetailsScreenContent, textWithAccessibility4, textWithAccessibility5, textWithAccessibility6, textWithAccessibility7, textWithAccessibility8, map, orionReviewDetailsDialogsContent, orionReviewDetailsEmptyStateScreenContent, orionReviewDetailsLoadingFailedErrorScreenContent, map2);
    }
}

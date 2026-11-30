package com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content;

import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionDialogWithSingleOptionRawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionDialogWithTwoOptionsRawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionErrorBannerRawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionImportantDetailsRawContent;
import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.api.v1.Defaults;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Streams;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b6\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u0004[\\]^Bû\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d\u0012\u0014\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u0016¢\u0006\u0004\b \u0010!J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010O\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0019HÆ\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u001bHÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u001dHÆ\u0003J\u0017\u0010S\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u0016HÆ\u0003J©\u0002\u0010T\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00162\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0016\b\u0002\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u0016HÆ\u0001J\u0013\u0010U\u001a\u00020V2\b\u0010W\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010X\u001a\u00020YHÖ\u0001J\t\u0010Z\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010#R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010#R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010#R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010#R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010#R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010#R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010#R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010#R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010#R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010#R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010#R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010#R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010#R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010#R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010#R\u001f\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u001b¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u001f\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\b=\u00106¨\u0006_"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieReviewDetailsV2RawContent;", "", "screenTitle", "", "screenTitleAccessibility", "validDateLabel", "validDateLabelAccessibility", "subTotal", "subTotalAccessibility", "importantDetails", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionImportantDetailsRawContent;", "legalDisclaimerText", "legalDisclaimerTextAccessibility", "primaryCTA", "primaryCTAAccessibility", "secondaryCTA", "secondaryCTAAccessibility", "removeCTA", "removeCTAAccessibility", "loading", "loadingAccessibility", "errorBanners", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionErrorBannerRawContent;", "dialogs", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieReviewDetailsV2RawContent$OrionReviewDetailsDialogsRawContent;", "emptyState", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieReviewDetailsV2RawContent$OrionReviewDetailsEmptyStateRawContent;", "experienceLoadingFailedError", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieReviewDetailsV2RawContent$OrionReviewDetailsLoadingFailedErrorRawContent;", "warningStates", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieReviewDetailsV2RawContent$OrionReviewDetailsWarningStateRawContent;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionImportantDetailsRawContent;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieReviewDetailsV2RawContent$OrionReviewDetailsDialogsRawContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieReviewDetailsV2RawContent$OrionReviewDetailsEmptyStateRawContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieReviewDetailsV2RawContent$OrionReviewDetailsLoadingFailedErrorRawContent;Ljava/util/Map;)V", "getScreenTitle", "()Ljava/lang/String;", "getScreenTitleAccessibility", "getValidDateLabel", "getValidDateLabelAccessibility", "getSubTotal", "getSubTotalAccessibility", "getImportantDetails", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionImportantDetailsRawContent;", "getLegalDisclaimerText", "getLegalDisclaimerTextAccessibility", "getPrimaryCTA", "getPrimaryCTAAccessibility", "getSecondaryCTA", "getSecondaryCTAAccessibility", "getRemoveCTA", "getRemoveCTAAccessibility", "getLoading", "getLoadingAccessibility", "getErrorBanners", "()Ljava/util/Map;", "getDialogs", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieReviewDetailsV2RawContent$OrionReviewDetailsDialogsRawContent;", "getEmptyState", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieReviewDetailsV2RawContent$OrionReviewDetailsEmptyStateRawContent;", "getExperienceLoadingFailedError", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieReviewDetailsV2RawContent$OrionReviewDetailsLoadingFailedErrorRawContent;", "getWarningStates", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "copy", "equals", "", "other", "hashCode", "", "toString", "OrionReviewDetailsDialogsRawContent", "OrionReviewDetailsEmptyStateRawContent", "OrionReviewDetailsLoadingFailedErrorRawContent", "OrionReviewDetailsWarningStateRawContent", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionGenieReviewDetailsV2RawContent {

    @Nullable
    private final OrionReviewDetailsDialogsRawContent dialogs;

    @Nullable
    private final OrionReviewDetailsEmptyStateRawContent emptyState;

    @Nullable
    private final Map<String, OrionErrorBannerRawContent> errorBanners;

    @Nullable
    private final OrionReviewDetailsLoadingFailedErrorRawContent experienceLoadingFailedError;

    @Nullable
    private final OrionImportantDetailsRawContent importantDetails;

    @Nullable
    private final String legalDisclaimerText;

    @Nullable
    private final String legalDisclaimerTextAccessibility;

    @Nullable
    private final String loading;

    @Nullable
    private final String loadingAccessibility;

    @Nullable
    private final String primaryCTA;

    @Nullable
    private final String primaryCTAAccessibility;

    @Nullable
    private final String removeCTA;

    @Nullable
    private final String removeCTAAccessibility;

    @Nullable
    private final String screenTitle;

    @Nullable
    private final String screenTitleAccessibility;

    @Nullable
    private final String secondaryCTA;

    @Nullable
    private final String secondaryCTAAccessibility;

    @Nullable
    private final String subTotal;

    @Nullable
    private final String subTotalAccessibility;

    @Nullable
    private final String validDateLabel;

    @Nullable
    private final String validDateLabelAccessibility;

    @Nullable
    private final Map<String, OrionReviewDetailsWarningStateRawContent> warningStates;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieReviewDetailsV2RawContent$OrionReviewDetailsDialogsRawContent;", "", "remove", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionDialogWithTwoOptionsRawContent;", "expired", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionDialogWithSingleOptionRawContent;", "exitScreen", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionDialogWithTwoOptionsRawContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionDialogWithSingleOptionRawContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionDialogWithTwoOptionsRawContent;)V", "getRemove", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionDialogWithTwoOptionsRawContent;", "getExpired", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionDialogWithSingleOptionRawContent;", "getExitScreen", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionReviewDetailsDialogsRawContent {

        @Nullable
        private final OrionDialogWithTwoOptionsRawContent exitScreen;

        @NotNull
        private final OrionDialogWithSingleOptionRawContent expired;

        @Nullable
        private final OrionDialogWithTwoOptionsRawContent remove;

        public OrionReviewDetailsDialogsRawContent(@Nullable OrionDialogWithTwoOptionsRawContent orionDialogWithTwoOptionsRawContent, @NotNull OrionDialogWithSingleOptionRawContent orionDialogWithSingleOptionRawContent, @Nullable OrionDialogWithTwoOptionsRawContent orionDialogWithTwoOptionsRawContent2) {
            Intrinsics.checkNotNullParameter(orionDialogWithSingleOptionRawContent, "expired");
            this.remove = orionDialogWithTwoOptionsRawContent;
            this.expired = orionDialogWithSingleOptionRawContent;
            this.exitScreen = orionDialogWithTwoOptionsRawContent2;
        }

        public static /* synthetic */ OrionReviewDetailsDialogsRawContent copy$default(OrionReviewDetailsDialogsRawContent orionReviewDetailsDialogsRawContent, OrionDialogWithTwoOptionsRawContent orionDialogWithTwoOptionsRawContent, OrionDialogWithSingleOptionRawContent orionDialogWithSingleOptionRawContent, OrionDialogWithTwoOptionsRawContent orionDialogWithTwoOptionsRawContent2, int i, Object obj) {
            if ((i & 1) != 0) {
                orionDialogWithTwoOptionsRawContent = orionReviewDetailsDialogsRawContent.remove;
            }
            if ((i & 2) != 0) {
                orionDialogWithSingleOptionRawContent = orionReviewDetailsDialogsRawContent.expired;
            }
            if ((i & 4) != 0) {
                orionDialogWithTwoOptionsRawContent2 = orionReviewDetailsDialogsRawContent.exitScreen;
            }
            return orionReviewDetailsDialogsRawContent.copy(orionDialogWithTwoOptionsRawContent, orionDialogWithSingleOptionRawContent, orionDialogWithTwoOptionsRawContent2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OrionDialogWithTwoOptionsRawContent getRemove() {
            return this.remove;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final OrionDialogWithSingleOptionRawContent getExpired() {
            return this.expired;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final OrionDialogWithTwoOptionsRawContent getExitScreen() {
            return this.exitScreen;
        }

        @NotNull
        public final OrionReviewDetailsDialogsRawContent copy(@Nullable OrionDialogWithTwoOptionsRawContent remove, @NotNull OrionDialogWithSingleOptionRawContent expired, @Nullable OrionDialogWithTwoOptionsRawContent exitScreen) {
            Intrinsics.checkNotNullParameter(expired, "expired");
            return new OrionReviewDetailsDialogsRawContent(remove, expired, exitScreen);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionReviewDetailsDialogsRawContent)) {
                return false;
            }
            OrionReviewDetailsDialogsRawContent orionReviewDetailsDialogsRawContent = (OrionReviewDetailsDialogsRawContent) other;
            return Intrinsics.areEqual(this.remove, orionReviewDetailsDialogsRawContent.remove) && Intrinsics.areEqual(this.expired, orionReviewDetailsDialogsRawContent.expired) && Intrinsics.areEqual(this.exitScreen, orionReviewDetailsDialogsRawContent.exitScreen);
        }

        @Nullable
        public final OrionDialogWithTwoOptionsRawContent getExitScreen() {
            return this.exitScreen;
        }

        @NotNull
        public final OrionDialogWithSingleOptionRawContent getExpired() {
            return this.expired;
        }

        @Nullable
        public final OrionDialogWithTwoOptionsRawContent getRemove() {
            return this.remove;
        }

        public int hashCode() {
            OrionDialogWithTwoOptionsRawContent orionDialogWithTwoOptionsRawContent = this.remove;
            int iHashCode = (((orionDialogWithTwoOptionsRawContent == null ? 0 : orionDialogWithTwoOptionsRawContent.hashCode()) * 31) + this.expired.hashCode()) * 31;
            OrionDialogWithTwoOptionsRawContent orionDialogWithTwoOptionsRawContent2 = this.exitScreen;
            return iHashCode + (orionDialogWithTwoOptionsRawContent2 != null ? orionDialogWithTwoOptionsRawContent2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OrionReviewDetailsDialogsRawContent(remove=" + this.remove + ", expired=" + this.expired + ", exitScreen=" + this.exitScreen + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieReviewDetailsV2RawContent$OrionReviewDetailsEmptyStateRawContent;", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "", "textAccessibility", "assetId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "getTextAccessibility", "getAssetId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionReviewDetailsEmptyStateRawContent {

        @Nullable
        private final String assetId;

        @Nullable
        private final String text;

        @Nullable
        private final String textAccessibility;

        public OrionReviewDetailsEmptyStateRawContent(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            this.text = str;
            this.textAccessibility = str2;
            this.assetId = str3;
        }

        public static /* synthetic */ OrionReviewDetailsEmptyStateRawContent copy$default(OrionReviewDetailsEmptyStateRawContent orionReviewDetailsEmptyStateRawContent, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = orionReviewDetailsEmptyStateRawContent.text;
            }
            if ((i & 2) != 0) {
                str2 = orionReviewDetailsEmptyStateRawContent.textAccessibility;
            }
            if ((i & 4) != 0) {
                str3 = orionReviewDetailsEmptyStateRawContent.assetId;
            }
            return orionReviewDetailsEmptyStateRawContent.copy(str, str2, str3);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTextAccessibility() {
            return this.textAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getAssetId() {
            return this.assetId;
        }

        @NotNull
        public final OrionReviewDetailsEmptyStateRawContent copy(@Nullable String text, @Nullable String textAccessibility, @Nullable String assetId) {
            return new OrionReviewDetailsEmptyStateRawContent(text, textAccessibility, assetId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionReviewDetailsEmptyStateRawContent)) {
                return false;
            }
            OrionReviewDetailsEmptyStateRawContent orionReviewDetailsEmptyStateRawContent = (OrionReviewDetailsEmptyStateRawContent) other;
            return Intrinsics.areEqual(this.text, orionReviewDetailsEmptyStateRawContent.text) && Intrinsics.areEqual(this.textAccessibility, orionReviewDetailsEmptyStateRawContent.textAccessibility) && Intrinsics.areEqual(this.assetId, orionReviewDetailsEmptyStateRawContent.assetId);
        }

        @Nullable
        public final String getAssetId() {
            return this.assetId;
        }

        @Nullable
        public final String getText() {
            return this.text;
        }

        @Nullable
        public final String getTextAccessibility() {
            return this.textAccessibility;
        }

        public int hashCode() {
            String str = this.text;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.textAccessibility;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.assetId;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OrionReviewDetailsEmptyStateRawContent(text=" + this.text + ", textAccessibility=" + this.textAccessibility + ", assetId=" + this.assetId + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J]\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieReviewDetailsV2RawContent$OrionReviewDetailsLoadingFailedErrorRawContent;", "", "assetId", "", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "descriptionAccessibility", "retryLinkAccessibility", "retryLinkText", "title", "titleAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAssetId", "()Ljava/lang/String;", "getDescription", "getDescriptionAccessibility", "getRetryLinkAccessibility", "getRetryLinkText", "getTitle", "getTitleAccessibility", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionReviewDetailsLoadingFailedErrorRawContent {

        @Nullable
        private final String assetId;

        @Nullable
        private final String description;

        @Nullable
        private final String descriptionAccessibility;

        @Nullable
        private final String retryLinkAccessibility;

        @Nullable
        private final String retryLinkText;

        @Nullable
        private final String title;

        @Nullable
        private final String titleAccessibility;

        public OrionReviewDetailsLoadingFailedErrorRawContent(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7) {
            this.assetId = str;
            this.description = str2;
            this.descriptionAccessibility = str3;
            this.retryLinkAccessibility = str4;
            this.retryLinkText = str5;
            this.title = str6;
            this.titleAccessibility = str7;
        }

        public static /* synthetic */ OrionReviewDetailsLoadingFailedErrorRawContent copy$default(OrionReviewDetailsLoadingFailedErrorRawContent orionReviewDetailsLoadingFailedErrorRawContent, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
            if ((i & 1) != 0) {
                str = orionReviewDetailsLoadingFailedErrorRawContent.assetId;
            }
            if ((i & 2) != 0) {
                str2 = orionReviewDetailsLoadingFailedErrorRawContent.description;
            }
            if ((i & 4) != 0) {
                str3 = orionReviewDetailsLoadingFailedErrorRawContent.descriptionAccessibility;
            }
            if ((i & 8) != 0) {
                str4 = orionReviewDetailsLoadingFailedErrorRawContent.retryLinkAccessibility;
            }
            if ((i & 16) != 0) {
                str5 = orionReviewDetailsLoadingFailedErrorRawContent.retryLinkText;
            }
            if ((i & 32) != 0) {
                str6 = orionReviewDetailsLoadingFailedErrorRawContent.title;
            }
            if ((i & 64) != 0) {
                str7 = orionReviewDetailsLoadingFailedErrorRawContent.titleAccessibility;
            }
            String str8 = str6;
            String str9 = str7;
            String str10 = str5;
            String str11 = str3;
            return orionReviewDetailsLoadingFailedErrorRawContent.copy(str, str2, str11, str4, str10, str8, str9);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAssetId() {
            return this.assetId;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getDescriptionAccessibility() {
            return this.descriptionAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getRetryLinkAccessibility() {
            return this.retryLinkAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getRetryLinkText() {
            return this.retryLinkText;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getTitleAccessibility() {
            return this.titleAccessibility;
        }

        @NotNull
        public final OrionReviewDetailsLoadingFailedErrorRawContent copy(@Nullable String assetId, @Nullable String description, @Nullable String descriptionAccessibility, @Nullable String retryLinkAccessibility, @Nullable String retryLinkText, @Nullable String title, @Nullable String titleAccessibility) {
            return new OrionReviewDetailsLoadingFailedErrorRawContent(assetId, description, descriptionAccessibility, retryLinkAccessibility, retryLinkText, title, titleAccessibility);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionReviewDetailsLoadingFailedErrorRawContent)) {
                return false;
            }
            OrionReviewDetailsLoadingFailedErrorRawContent orionReviewDetailsLoadingFailedErrorRawContent = (OrionReviewDetailsLoadingFailedErrorRawContent) other;
            return Intrinsics.areEqual(this.assetId, orionReviewDetailsLoadingFailedErrorRawContent.assetId) && Intrinsics.areEqual(this.description, orionReviewDetailsLoadingFailedErrorRawContent.description) && Intrinsics.areEqual(this.descriptionAccessibility, orionReviewDetailsLoadingFailedErrorRawContent.descriptionAccessibility) && Intrinsics.areEqual(this.retryLinkAccessibility, orionReviewDetailsLoadingFailedErrorRawContent.retryLinkAccessibility) && Intrinsics.areEqual(this.retryLinkText, orionReviewDetailsLoadingFailedErrorRawContent.retryLinkText) && Intrinsics.areEqual(this.title, orionReviewDetailsLoadingFailedErrorRawContent.title) && Intrinsics.areEqual(this.titleAccessibility, orionReviewDetailsLoadingFailedErrorRawContent.titleAccessibility);
        }

        @Nullable
        public final String getAssetId() {
            return this.assetId;
        }

        @Nullable
        public final String getDescription() {
            return this.description;
        }

        @Nullable
        public final String getDescriptionAccessibility() {
            return this.descriptionAccessibility;
        }

        @Nullable
        public final String getRetryLinkAccessibility() {
            return this.retryLinkAccessibility;
        }

        @Nullable
        public final String getRetryLinkText() {
            return this.retryLinkText;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        public final String getTitleAccessibility() {
            return this.titleAccessibility;
        }

        public int hashCode() {
            String str = this.assetId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.description;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.descriptionAccessibility;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.retryLinkAccessibility;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.retryLinkText;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.title;
            int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.titleAccessibility;
            return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OrionReviewDetailsLoadingFailedErrorRawContent(assetId=" + this.assetId + ", description=" + this.description + ", descriptionAccessibility=" + this.descriptionAccessibility + ", retryLinkAccessibility=" + this.retryLinkAccessibility + ", retryLinkText=" + this.retryLinkText + ", title=" + this.title + ", titleAccessibility=" + this.titleAccessibility + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieReviewDetailsV2RawContent$OrionReviewDetailsWarningStateRawContent;", "", "assetId", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "textAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAssetId", "()Ljava/lang/String;", "getText", "getTextAccessibility", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionReviewDetailsWarningStateRawContent {

        @Nullable
        private final String assetId;

        @Nullable
        private final String text;

        @Nullable
        private final String textAccessibility;

        public OrionReviewDetailsWarningStateRawContent(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            this.assetId = str;
            this.text = str2;
            this.textAccessibility = str3;
        }

        public static /* synthetic */ OrionReviewDetailsWarningStateRawContent copy$default(OrionReviewDetailsWarningStateRawContent orionReviewDetailsWarningStateRawContent, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = orionReviewDetailsWarningStateRawContent.assetId;
            }
            if ((i & 2) != 0) {
                str2 = orionReviewDetailsWarningStateRawContent.text;
            }
            if ((i & 4) != 0) {
                str3 = orionReviewDetailsWarningStateRawContent.textAccessibility;
            }
            return orionReviewDetailsWarningStateRawContent.copy(str, str2, str3);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAssetId() {
            return this.assetId;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getText() {
            return this.text;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getTextAccessibility() {
            return this.textAccessibility;
        }

        @NotNull
        public final OrionReviewDetailsWarningStateRawContent copy(@Nullable String assetId, @Nullable String text, @Nullable String textAccessibility) {
            return new OrionReviewDetailsWarningStateRawContent(assetId, text, textAccessibility);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionReviewDetailsWarningStateRawContent)) {
                return false;
            }
            OrionReviewDetailsWarningStateRawContent orionReviewDetailsWarningStateRawContent = (OrionReviewDetailsWarningStateRawContent) other;
            return Intrinsics.areEqual(this.assetId, orionReviewDetailsWarningStateRawContent.assetId) && Intrinsics.areEqual(this.text, orionReviewDetailsWarningStateRawContent.text) && Intrinsics.areEqual(this.textAccessibility, orionReviewDetailsWarningStateRawContent.textAccessibility);
        }

        @Nullable
        public final String getAssetId() {
            return this.assetId;
        }

        @Nullable
        public final String getText() {
            return this.text;
        }

        @Nullable
        public final String getTextAccessibility() {
            return this.textAccessibility;
        }

        public int hashCode() {
            String str = this.assetId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.text;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.textAccessibility;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OrionReviewDetailsWarningStateRawContent(assetId=" + this.assetId + ", text=" + this.text + ", textAccessibility=" + this.textAccessibility + ")";
        }
    }

    public OrionGenieReviewDetailsV2RawContent(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable OrionImportantDetailsRawContent orionImportantDetailsRawContent, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable String str14, @Nullable String str15, @Nullable String str16, @Nullable Map<String, OrionErrorBannerRawContent> map, @Nullable OrionReviewDetailsDialogsRawContent orionReviewDetailsDialogsRawContent, @Nullable OrionReviewDetailsEmptyStateRawContent orionReviewDetailsEmptyStateRawContent, @Nullable OrionReviewDetailsLoadingFailedErrorRawContent orionReviewDetailsLoadingFailedErrorRawContent, @Nullable Map<String, OrionReviewDetailsWarningStateRawContent> map2) {
        this.screenTitle = str;
        this.screenTitleAccessibility = str2;
        this.validDateLabel = str3;
        this.validDateLabelAccessibility = str4;
        this.subTotal = str5;
        this.subTotalAccessibility = str6;
        this.importantDetails = orionImportantDetailsRawContent;
        this.legalDisclaimerText = str7;
        this.legalDisclaimerTextAccessibility = str8;
        this.primaryCTA = str9;
        this.primaryCTAAccessibility = str10;
        this.secondaryCTA = str11;
        this.secondaryCTAAccessibility = str12;
        this.removeCTA = str13;
        this.removeCTAAccessibility = str14;
        this.loading = str15;
        this.loadingAccessibility = str16;
        this.errorBanners = map;
        this.dialogs = orionReviewDetailsDialogsRawContent;
        this.emptyState = orionReviewDetailsEmptyStateRawContent;
        this.experienceLoadingFailedError = orionReviewDetailsLoadingFailedErrorRawContent;
        this.warningStates = map2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionGenieReviewDetailsV2RawContent copy$default(OrionGenieReviewDetailsV2RawContent orionGenieReviewDetailsV2RawContent, String str, String str2, String str3, String str4, String str5, String str6, OrionImportantDetailsRawContent orionImportantDetailsRawContent, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, Map map, OrionReviewDetailsDialogsRawContent orionReviewDetailsDialogsRawContent, OrionReviewDetailsEmptyStateRawContent orionReviewDetailsEmptyStateRawContent, OrionReviewDetailsLoadingFailedErrorRawContent orionReviewDetailsLoadingFailedErrorRawContent, Map map2, int i, Object obj) {
        Map map3;
        OrionReviewDetailsLoadingFailedErrorRawContent orionReviewDetailsLoadingFailedErrorRawContent2;
        String str17 = (i & 1) != 0 ? orionGenieReviewDetailsV2RawContent.screenTitle : str;
        String str18 = (i & 2) != 0 ? orionGenieReviewDetailsV2RawContent.screenTitleAccessibility : str2;
        String str19 = (i & 4) != 0 ? orionGenieReviewDetailsV2RawContent.validDateLabel : str3;
        String str20 = (i & 8) != 0 ? orionGenieReviewDetailsV2RawContent.validDateLabelAccessibility : str4;
        String str21 = (i & 16) != 0 ? orionGenieReviewDetailsV2RawContent.subTotal : str5;
        String str22 = (i & 32) != 0 ? orionGenieReviewDetailsV2RawContent.subTotalAccessibility : str6;
        OrionImportantDetailsRawContent orionImportantDetailsRawContent2 = (i & 64) != 0 ? orionGenieReviewDetailsV2RawContent.importantDetails : orionImportantDetailsRawContent;
        String str23 = (i & Gestures.TYPE_LONG_PRESS) != 0 ? orionGenieReviewDetailsV2RawContent.legalDisclaimerText : str7;
        String str24 = (i & 256) != 0 ? orionGenieReviewDetailsV2RawContent.legalDisclaimerTextAccessibility : str8;
        String str25 = (i & 512) != 0 ? orionGenieReviewDetailsV2RawContent.primaryCTA : str9;
        String str26 = (i & Defaults.RESPONSE_BODY_LIMIT) != 0 ? orionGenieReviewDetailsV2RawContent.primaryCTAAccessibility : str10;
        String str27 = (i & 2048) != 0 ? orionGenieReviewDetailsV2RawContent.secondaryCTA : str11;
        String str28 = (i & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH) != 0 ? orionGenieReviewDetailsV2RawContent.secondaryCTAAccessibility : str12;
        String str29 = (i & 8192) != 0 ? orionGenieReviewDetailsV2RawContent.removeCTA : str13;
        String str30 = str17;
        String str31 = (i & 16384) != 0 ? orionGenieReviewDetailsV2RawContent.removeCTAAccessibility : str14;
        String str32 = (i & MessageValidator.MAX_MESSAGE_LEN) != 0 ? orionGenieReviewDetailsV2RawContent.loading : str15;
        String str33 = (i & Streams.DEFAULT_BUFFER_SIZE) != 0 ? orionGenieReviewDetailsV2RawContent.loadingAccessibility : str16;
        Map map4 = (i & 131072) != 0 ? orionGenieReviewDetailsV2RawContent.errorBanners : map;
        OrionReviewDetailsDialogsRawContent orionReviewDetailsDialogsRawContent2 = (i & 262144) != 0 ? orionGenieReviewDetailsV2RawContent.dialogs : orionReviewDetailsDialogsRawContent;
        OrionReviewDetailsEmptyStateRawContent orionReviewDetailsEmptyStateRawContent2 = (i & 524288) != 0 ? orionGenieReviewDetailsV2RawContent.emptyState : orionReviewDetailsEmptyStateRawContent;
        OrionReviewDetailsLoadingFailedErrorRawContent orionReviewDetailsLoadingFailedErrorRawContent3 = (i & 1048576) != 0 ? orionGenieReviewDetailsV2RawContent.experienceLoadingFailedError : orionReviewDetailsLoadingFailedErrorRawContent;
        if ((i & 2097152) != 0) {
            orionReviewDetailsLoadingFailedErrorRawContent2 = orionReviewDetailsLoadingFailedErrorRawContent3;
            map3 = orionGenieReviewDetailsV2RawContent.warningStates;
        } else {
            map3 = map2;
            orionReviewDetailsLoadingFailedErrorRawContent2 = orionReviewDetailsLoadingFailedErrorRawContent3;
        }
        return orionGenieReviewDetailsV2RawContent.copy(str30, str18, str19, str20, str21, str22, orionImportantDetailsRawContent2, str23, str24, str25, str26, str27, str28, str29, str31, str32, str33, map4, orionReviewDetailsDialogsRawContent2, orionReviewDetailsEmptyStateRawContent2, orionReviewDetailsLoadingFailedErrorRawContent2, map3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getScreenTitle() {
        return this.screenTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getPrimaryCTA() {
        return this.primaryCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getPrimaryCTAAccessibility() {
        return this.primaryCTAAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getSecondaryCTA() {
        return this.secondaryCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getSecondaryCTAAccessibility() {
        return this.secondaryCTAAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getRemoveCTA() {
        return this.removeCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getRemoveCTAAccessibility() {
        return this.removeCTAAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getLoading() {
        return this.loading;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getLoadingAccessibility() {
        return this.loadingAccessibility;
    }

    @Nullable
    public final Map<String, OrionErrorBannerRawContent> component18() {
        return this.errorBanners;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final OrionReviewDetailsDialogsRawContent getDialogs() {
        return this.dialogs;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getScreenTitleAccessibility() {
        return this.screenTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final OrionReviewDetailsEmptyStateRawContent getEmptyState() {
        return this.emptyState;
    }

    @Nullable
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final OrionReviewDetailsLoadingFailedErrorRawContent getExperienceLoadingFailedError() {
        return this.experienceLoadingFailedError;
    }

    @Nullable
    public final Map<String, OrionReviewDetailsWarningStateRawContent> component22() {
        return this.warningStates;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getValidDateLabel() {
        return this.validDateLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getValidDateLabelAccessibility() {
        return this.validDateLabelAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSubTotal() {
        return this.subTotal;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSubTotalAccessibility() {
        return this.subTotalAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final OrionImportantDetailsRawContent getImportantDetails() {
        return this.importantDetails;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getLegalDisclaimerText() {
        return this.legalDisclaimerText;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getLegalDisclaimerTextAccessibility() {
        return this.legalDisclaimerTextAccessibility;
    }

    @NotNull
    public final OrionGenieReviewDetailsV2RawContent copy(@Nullable String screenTitle, @Nullable String screenTitleAccessibility, @Nullable String validDateLabel, @Nullable String validDateLabelAccessibility, @Nullable String subTotal, @Nullable String subTotalAccessibility, @Nullable OrionImportantDetailsRawContent importantDetails, @Nullable String legalDisclaimerText, @Nullable String legalDisclaimerTextAccessibility, @Nullable String primaryCTA, @Nullable String primaryCTAAccessibility, @Nullable String secondaryCTA, @Nullable String secondaryCTAAccessibility, @Nullable String removeCTA, @Nullable String removeCTAAccessibility, @Nullable String loading, @Nullable String loadingAccessibility, @Nullable Map<String, OrionErrorBannerRawContent> errorBanners, @Nullable OrionReviewDetailsDialogsRawContent dialogs, @Nullable OrionReviewDetailsEmptyStateRawContent emptyState, @Nullable OrionReviewDetailsLoadingFailedErrorRawContent experienceLoadingFailedError, @Nullable Map<String, OrionReviewDetailsWarningStateRawContent> warningStates) {
        return new OrionGenieReviewDetailsV2RawContent(screenTitle, screenTitleAccessibility, validDateLabel, validDateLabelAccessibility, subTotal, subTotalAccessibility, importantDetails, legalDisclaimerText, legalDisclaimerTextAccessibility, primaryCTA, primaryCTAAccessibility, secondaryCTA, secondaryCTAAccessibility, removeCTA, removeCTAAccessibility, loading, loadingAccessibility, errorBanners, dialogs, emptyState, experienceLoadingFailedError, warningStates);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionGenieReviewDetailsV2RawContent)) {
            return false;
        }
        OrionGenieReviewDetailsV2RawContent orionGenieReviewDetailsV2RawContent = (OrionGenieReviewDetailsV2RawContent) other;
        return Intrinsics.areEqual(this.screenTitle, orionGenieReviewDetailsV2RawContent.screenTitle) && Intrinsics.areEqual(this.screenTitleAccessibility, orionGenieReviewDetailsV2RawContent.screenTitleAccessibility) && Intrinsics.areEqual(this.validDateLabel, orionGenieReviewDetailsV2RawContent.validDateLabel) && Intrinsics.areEqual(this.validDateLabelAccessibility, orionGenieReviewDetailsV2RawContent.validDateLabelAccessibility) && Intrinsics.areEqual(this.subTotal, orionGenieReviewDetailsV2RawContent.subTotal) && Intrinsics.areEqual(this.subTotalAccessibility, orionGenieReviewDetailsV2RawContent.subTotalAccessibility) && Intrinsics.areEqual(this.importantDetails, orionGenieReviewDetailsV2RawContent.importantDetails) && Intrinsics.areEqual(this.legalDisclaimerText, orionGenieReviewDetailsV2RawContent.legalDisclaimerText) && Intrinsics.areEqual(this.legalDisclaimerTextAccessibility, orionGenieReviewDetailsV2RawContent.legalDisclaimerTextAccessibility) && Intrinsics.areEqual(this.primaryCTA, orionGenieReviewDetailsV2RawContent.primaryCTA) && Intrinsics.areEqual(this.primaryCTAAccessibility, orionGenieReviewDetailsV2RawContent.primaryCTAAccessibility) && Intrinsics.areEqual(this.secondaryCTA, orionGenieReviewDetailsV2RawContent.secondaryCTA) && Intrinsics.areEqual(this.secondaryCTAAccessibility, orionGenieReviewDetailsV2RawContent.secondaryCTAAccessibility) && Intrinsics.areEqual(this.removeCTA, orionGenieReviewDetailsV2RawContent.removeCTA) && Intrinsics.areEqual(this.removeCTAAccessibility, orionGenieReviewDetailsV2RawContent.removeCTAAccessibility) && Intrinsics.areEqual(this.loading, orionGenieReviewDetailsV2RawContent.loading) && Intrinsics.areEqual(this.loadingAccessibility, orionGenieReviewDetailsV2RawContent.loadingAccessibility) && Intrinsics.areEqual(this.errorBanners, orionGenieReviewDetailsV2RawContent.errorBanners) && Intrinsics.areEqual(this.dialogs, orionGenieReviewDetailsV2RawContent.dialogs) && Intrinsics.areEqual(this.emptyState, orionGenieReviewDetailsV2RawContent.emptyState) && Intrinsics.areEqual(this.experienceLoadingFailedError, orionGenieReviewDetailsV2RawContent.experienceLoadingFailedError) && Intrinsics.areEqual(this.warningStates, orionGenieReviewDetailsV2RawContent.warningStates);
    }

    @Nullable
    public final OrionReviewDetailsDialogsRawContent getDialogs() {
        return this.dialogs;
    }

    @Nullable
    public final OrionReviewDetailsEmptyStateRawContent getEmptyState() {
        return this.emptyState;
    }

    @Nullable
    public final Map<String, OrionErrorBannerRawContent> getErrorBanners() {
        return this.errorBanners;
    }

    @Nullable
    public final OrionReviewDetailsLoadingFailedErrorRawContent getExperienceLoadingFailedError() {
        return this.experienceLoadingFailedError;
    }

    @Nullable
    public final OrionImportantDetailsRawContent getImportantDetails() {
        return this.importantDetails;
    }

    @Nullable
    public final String getLegalDisclaimerText() {
        return this.legalDisclaimerText;
    }

    @Nullable
    public final String getLegalDisclaimerTextAccessibility() {
        return this.legalDisclaimerTextAccessibility;
    }

    @Nullable
    public final String getLoading() {
        return this.loading;
    }

    @Nullable
    public final String getLoadingAccessibility() {
        return this.loadingAccessibility;
    }

    @Nullable
    public final String getPrimaryCTA() {
        return this.primaryCTA;
    }

    @Nullable
    public final String getPrimaryCTAAccessibility() {
        return this.primaryCTAAccessibility;
    }

    @Nullable
    public final String getRemoveCTA() {
        return this.removeCTA;
    }

    @Nullable
    public final String getRemoveCTAAccessibility() {
        return this.removeCTAAccessibility;
    }

    @Nullable
    public final String getScreenTitle() {
        return this.screenTitle;
    }

    @Nullable
    public final String getScreenTitleAccessibility() {
        return this.screenTitleAccessibility;
    }

    @Nullable
    public final String getSecondaryCTA() {
        return this.secondaryCTA;
    }

    @Nullable
    public final String getSecondaryCTAAccessibility() {
        return this.secondaryCTAAccessibility;
    }

    @Nullable
    public final String getSubTotal() {
        return this.subTotal;
    }

    @Nullable
    public final String getSubTotalAccessibility() {
        return this.subTotalAccessibility;
    }

    @Nullable
    public final String getValidDateLabel() {
        return this.validDateLabel;
    }

    @Nullable
    public final String getValidDateLabelAccessibility() {
        return this.validDateLabelAccessibility;
    }

    @Nullable
    public final Map<String, OrionReviewDetailsWarningStateRawContent> getWarningStates() {
        return this.warningStates;
    }

    public int hashCode() {
        String str = this.screenTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.screenTitleAccessibility;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.validDateLabel;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.validDateLabelAccessibility;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.subTotal;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.subTotalAccessibility;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        OrionImportantDetailsRawContent orionImportantDetailsRawContent = this.importantDetails;
        int iHashCode7 = (iHashCode6 + (orionImportantDetailsRawContent == null ? 0 : orionImportantDetailsRawContent.hashCode())) * 31;
        String str7 = this.legalDisclaimerText;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.legalDisclaimerTextAccessibility;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.primaryCTA;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.primaryCTAAccessibility;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.secondaryCTA;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.secondaryCTAAccessibility;
        int iHashCode13 = (iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.removeCTA;
        int iHashCode14 = (iHashCode13 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.removeCTAAccessibility;
        int iHashCode15 = (iHashCode14 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.loading;
        int iHashCode16 = (iHashCode15 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.loadingAccessibility;
        int iHashCode17 = (iHashCode16 + (str16 == null ? 0 : str16.hashCode())) * 31;
        Map<String, OrionErrorBannerRawContent> map = this.errorBanners;
        int iHashCode18 = (iHashCode17 + (map == null ? 0 : map.hashCode())) * 31;
        OrionReviewDetailsDialogsRawContent orionReviewDetailsDialogsRawContent = this.dialogs;
        int iHashCode19 = (iHashCode18 + (orionReviewDetailsDialogsRawContent == null ? 0 : orionReviewDetailsDialogsRawContent.hashCode())) * 31;
        OrionReviewDetailsEmptyStateRawContent orionReviewDetailsEmptyStateRawContent = this.emptyState;
        int iHashCode20 = (iHashCode19 + (orionReviewDetailsEmptyStateRawContent == null ? 0 : orionReviewDetailsEmptyStateRawContent.hashCode())) * 31;
        OrionReviewDetailsLoadingFailedErrorRawContent orionReviewDetailsLoadingFailedErrorRawContent = this.experienceLoadingFailedError;
        int iHashCode21 = (iHashCode20 + (orionReviewDetailsLoadingFailedErrorRawContent == null ? 0 : orionReviewDetailsLoadingFailedErrorRawContent.hashCode())) * 31;
        Map<String, OrionReviewDetailsWarningStateRawContent> map2 = this.warningStates;
        return iHashCode21 + (map2 != null ? map2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OrionGenieReviewDetailsV2RawContent(screenTitle=" + this.screenTitle + ", screenTitleAccessibility=" + this.screenTitleAccessibility + ", validDateLabel=" + this.validDateLabel + ", validDateLabelAccessibility=" + this.validDateLabelAccessibility + ", subTotal=" + this.subTotal + ", subTotalAccessibility=" + this.subTotalAccessibility + ", importantDetails=" + this.importantDetails + ", legalDisclaimerText=" + this.legalDisclaimerText + ", legalDisclaimerTextAccessibility=" + this.legalDisclaimerTextAccessibility + ", primaryCTA=" + this.primaryCTA + ", primaryCTAAccessibility=" + this.primaryCTAAccessibility + ", secondaryCTA=" + this.secondaryCTA + ", secondaryCTAAccessibility=" + this.secondaryCTAAccessibility + ", removeCTA=" + this.removeCTA + ", removeCTAAccessibility=" + this.removeCTAAccessibility + ", loading=" + this.loading + ", loadingAccessibility=" + this.loadingAccessibility + ", errorBanners=" + this.errorBanners + ", dialogs=" + this.dialogs + ", emptyState=" + this.emptyState + ", experienceLoadingFailedError=" + this.experienceLoadingFailedError + ", warningStates=" + this.warningStates + ")";
    }
}

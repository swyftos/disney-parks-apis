package com.disney.wdpro.ma.orion.cms.dynamicdata.v2.genie_intro;

import com.disney.wdpro.ma.orion.cms.dynamicdata.genie_intro.OrionGenieIntroScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.common_content.OrionCommonScreenContentV2;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.genie_intro.OrionGeniePlusIntroScreenContentV2;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.distributedtracing.DistributedTracing;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u0000 O2\u00020\u0001:\tGHIJKLMNOB_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010)\u001a\u0004\u0018\u00010*2\u0006\u0010+\u001a\u00020,H\u0002J\u001c\u0010-\u001a\u0004\u0018\u00010.2\b\u0010/\u001a\u0004\u0018\u00010,2\b\u00100\u001a\u0004\u0018\u000101J\u001e\u00102\u001a\u00020,2\u0006\u00103\u001a\u00020,2\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u000205J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0005HÆ\u0003J\t\u00109\u001a\u00020\u0007HÆ\u0003J\t\u0010:\u001a\u00020\tHÆ\u0003J\t\u0010;\u001a\u00020\tHÆ\u0003J\u000f\u0010<\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\t\u0010?\u001a\u00020\u0012HÆ\u0003J\t\u0010@\u001a\u00020\u0014HÆ\u0003Ju\u0010A\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u0014HÆ\u0001J\u0013\u0010B\u001a\u00020C2\b\u0010D\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010E\u001a\u000205HÖ\u0001J\t\u0010F\u001a\u00020,HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0018R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(¨\u0006P"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/genie_intro/OrionGeniePlusIntroScreenContentV2;", "", "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "loader", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonScreenContentV2$OrionLoaderContentV2;", "heroAsset", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/genie_intro/OrionGenieIntroScreenContent$OrionHeroAsset;", "topParagraph", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/genie_intro/OrionGenieIntroScreenContent$OrionParagraphWithHeaderAndLink;", "bottomParagraph", "bulletList", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/genie_intro/OrionGenieIntroScreenContent$OrionAssetAndParagraph;", "primaryCTA", "loadingFailedError", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonScreenContentV2$OrionLoadingFailedError;", "dayPrior", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/genie_intro/OrionGeniePlusIntroScreenContentV2$OrionGeniePlusIntroDayPriorContent;", "primaryCTAStateColors", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/genie_intro/OrionGeniePlusIntroScreenContentV2$OrionMultiPassIntroCtaColor;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonScreenContentV2$OrionLoaderContentV2;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/genie_intro/OrionGenieIntroScreenContent$OrionHeroAsset;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/genie_intro/OrionGenieIntroScreenContent$OrionParagraphWithHeaderAndLink;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/genie_intro/OrionGenieIntroScreenContent$OrionParagraphWithHeaderAndLink;Ljava/util/List;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonScreenContentV2$OrionLoadingFailedError;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/genie_intro/OrionGeniePlusIntroScreenContentV2$OrionGeniePlusIntroDayPriorContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/genie_intro/OrionGeniePlusIntroScreenContentV2$OrionMultiPassIntroCtaColor;)V", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getLoader", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonScreenContentV2$OrionLoaderContentV2;", "getHeroAsset", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/genie_intro/OrionGenieIntroScreenContent$OrionHeroAsset;", "getTopParagraph", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/genie_intro/OrionGenieIntroScreenContent$OrionParagraphWithHeaderAndLink;", "getBottomParagraph", "getBulletList", "()Ljava/util/List;", "getPrimaryCTA", "getLoadingFailedError", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonScreenContentV2$OrionLoadingFailedError;", "getDayPrior", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/genie_intro/OrionGeniePlusIntroScreenContentV2$OrionGeniePlusIntroDayPriorContent;", "getPrimaryCTAStateColors", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/genie_intro/OrionGeniePlusIntroScreenContentV2$OrionMultiPassIntroCtaColor;", "getFormatter", "Ljava/time/format/DateTimeFormatter;", DistributedTracing.NR_ID_ATTRIBUTE, "", "getUnavailableReason", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/genie_intro/OrionGeniePlusIntroScreenContentV2$OrionGeniePlusUnavailableReasonContent;", AnalyticsAttribute.APP_EXIT_REASON_ATTRIBUTE, "startDateTime", "Ljava/time/LocalDateTime;", "getMenuItemAccessibility", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "itemCount", "", "totalItems", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", "toString", "OrionGeniePlusIntroDayPriorContent", "OrionGeniePlusIntroPTRContent", "OrionGeniePlusIntroLearnMoreContent", "OrionGeniePlusAssetWithDescription", "OrionGeniePlusIntroDateSectionContent", "OrionGeniePlusUnavailableReasonContent", "OrionUnavailableReasonTemplateDictionary", "OrionMultiPassIntroCtaColor", "Companion", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionGeniePlusIntroScreenContentV2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionGeniePlusIntroScreenContentV2.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/v2/genie_intro/OrionGeniePlusIntroScreenContentV2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,161:1\n1869#2,2:162\n*S KotlinDebug\n*F\n+ 1 OrionGeniePlusIntroScreenContentV2.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/v2/genie_intro/OrionGeniePlusIntroScreenContentV2\n*L\n106#1:162,2\n*E\n"})
public final /* data */ class OrionGeniePlusIntroScreenContentV2 {

    @NotNull
    private static final String KEY_COPY = "{copy}";

    @NotNull
    private static final String KEY_ITEM_COUNT = "{itemCount}";

    @NotNull
    private static final String KEY_ITEM_NUMBER = "{itemNumber}";

    @NotNull
    private final OrionGenieIntroScreenContent.OrionParagraphWithHeaderAndLink bottomParagraph;

    @NotNull
    private final List<OrionGenieIntroScreenContent.OrionAssetAndParagraph> bulletList;

    @NotNull
    private final OrionGeniePlusIntroDayPriorContent dayPrior;

    @NotNull
    private final OrionGenieIntroScreenContent.OrionHeroAsset heroAsset;

    @NotNull
    private final OrionCommonScreenContentV2.OrionLoaderContentV2 loader;

    @Nullable
    private final OrionCommonScreenContentV2.OrionLoadingFailedError loadingFailedError;

    @NotNull
    private final TextWithAccessibility primaryCTA;

    @NotNull
    private final OrionMultiPassIntroCtaColor primaryCTAStateColors;

    @NotNull
    private final TextWithAccessibility screenTitle;

    @NotNull
    private final OrionGenieIntroScreenContent.OrionParagraphWithHeaderAndLink topParagraph;

    @NotNull
    private static final Map<String, OrionUnavailableReasonTemplateDictionary> unavailableReasonTemplateDictionary = MapsKt.mapOf(new Pair[]{TuplesKt.to("time", new OrionUnavailableReasonTemplateDictionary("DYNAMIC", "SALES_START_DATE_TIME", "HOUR_MINUTE_MERIDIAN_CAP")), TuplesKt.to("monthDay", new OrionUnavailableReasonTemplateDictionary("DYNAMIC", "SALES_START_DATE_TIME", "SHORT_MONTH_DAY"))});

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/genie_intro/OrionGeniePlusIntroScreenContentV2$OrionGeniePlusAssetWithDescription;", "", "asset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "stateDescription", "", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/lang/String;)V", "getAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getStateDescription", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionGeniePlusAssetWithDescription {

        @NotNull
        private final MAAssetType asset;

        @Nullable
        private final String stateDescription;

        public OrionGeniePlusAssetWithDescription(@NotNull MAAssetType mAAssetType, @Nullable String str) {
            Intrinsics.checkNotNullParameter(mAAssetType, "asset");
            this.asset = mAAssetType;
            this.stateDescription = str;
        }

        public static /* synthetic */ OrionGeniePlusAssetWithDescription copy$default(OrionGeniePlusAssetWithDescription orionGeniePlusAssetWithDescription, MAAssetType mAAssetType, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                mAAssetType = orionGeniePlusAssetWithDescription.asset;
            }
            if ((i & 2) != 0) {
                str = orionGeniePlusAssetWithDescription.stateDescription;
            }
            return orionGeniePlusAssetWithDescription.copy(mAAssetType, str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAAssetType getAsset() {
            return this.asset;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getStateDescription() {
            return this.stateDescription;
        }

        @NotNull
        public final OrionGeniePlusAssetWithDescription copy(@NotNull MAAssetType asset, @Nullable String stateDescription) {
            Intrinsics.checkNotNullParameter(asset, "asset");
            return new OrionGeniePlusAssetWithDescription(asset, stateDescription);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionGeniePlusAssetWithDescription)) {
                return false;
            }
            OrionGeniePlusAssetWithDescription orionGeniePlusAssetWithDescription = (OrionGeniePlusAssetWithDescription) other;
            return Intrinsics.areEqual(this.asset, orionGeniePlusAssetWithDescription.asset) && Intrinsics.areEqual(this.stateDescription, orionGeniePlusAssetWithDescription.stateDescription);
        }

        @NotNull
        public final MAAssetType getAsset() {
            return this.asset;
        }

        @Nullable
        public final String getStateDescription() {
            return this.stateDescription;
        }

        public int hashCode() {
            int iHashCode = this.asset.hashCode() * 31;
            String str = this.stateDescription;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "OrionGeniePlusAssetWithDescription(asset=" + this.asset + ", stateDescription=" + this.stateDescription + ")";
        }
    }

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\tHÆ\u0003J\u0015\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J]\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011¨\u0006)"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/genie_intro/OrionGeniePlusIntroScreenContentV2$OrionGeniePlusIntroDateSectionContent;", "", "header", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "label", "trailingIconAsset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "cta", "menuItemAccessibility", "", "unavailableReasons", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/genie_intro/OrionGeniePlusIntroScreenContentV2$OrionGeniePlusUnavailableReasonContent;", "priceDisclaimer", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Ljava/util/Map;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getHeader", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getLabel", "getTrailingIconAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getCta", "getMenuItemAccessibility", "()Ljava/lang/String;", "getUnavailableReasons", "()Ljava/util/Map;", "getPriceDisclaimer", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionGeniePlusIntroDateSectionContent {

        @NotNull
        private final TextWithAccessibility cta;

        @NotNull
        private final TextWithAccessibility header;

        @NotNull
        private final TextWithAccessibility label;

        @NotNull
        private final String menuItemAccessibility;

        @Nullable
        private final TextWithAccessibility priceDisclaimer;

        @NotNull
        private final MAAssetType trailingIconAsset;

        @NotNull
        private final Map<String, OrionGeniePlusUnavailableReasonContent> unavailableReasons;

        public OrionGeniePlusIntroDateSectionContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull MAAssetType mAAssetType, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull String str, @NotNull Map<String, OrionGeniePlusUnavailableReasonContent> map, @Nullable TextWithAccessibility textWithAccessibility4) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "header");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "label");
            Intrinsics.checkNotNullParameter(mAAssetType, "trailingIconAsset");
            Intrinsics.checkNotNullParameter(textWithAccessibility3, "cta");
            Intrinsics.checkNotNullParameter(str, "menuItemAccessibility");
            Intrinsics.checkNotNullParameter(map, "unavailableReasons");
            this.header = textWithAccessibility;
            this.label = textWithAccessibility2;
            this.trailingIconAsset = mAAssetType;
            this.cta = textWithAccessibility3;
            this.menuItemAccessibility = str;
            this.unavailableReasons = map;
            this.priceDisclaimer = textWithAccessibility4;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OrionGeniePlusIntroDateSectionContent copy$default(OrionGeniePlusIntroDateSectionContent orionGeniePlusIntroDateSectionContent, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, MAAssetType mAAssetType, TextWithAccessibility textWithAccessibility3, String str, Map map, TextWithAccessibility textWithAccessibility4, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = orionGeniePlusIntroDateSectionContent.header;
            }
            if ((i & 2) != 0) {
                textWithAccessibility2 = orionGeniePlusIntroDateSectionContent.label;
            }
            if ((i & 4) != 0) {
                mAAssetType = orionGeniePlusIntroDateSectionContent.trailingIconAsset;
            }
            if ((i & 8) != 0) {
                textWithAccessibility3 = orionGeniePlusIntroDateSectionContent.cta;
            }
            if ((i & 16) != 0) {
                str = orionGeniePlusIntroDateSectionContent.menuItemAccessibility;
            }
            if ((i & 32) != 0) {
                map = orionGeniePlusIntroDateSectionContent.unavailableReasons;
            }
            if ((i & 64) != 0) {
                textWithAccessibility4 = orionGeniePlusIntroDateSectionContent.priceDisclaimer;
            }
            Map map2 = map;
            TextWithAccessibility textWithAccessibility5 = textWithAccessibility4;
            String str2 = str;
            MAAssetType mAAssetType2 = mAAssetType;
            return orionGeniePlusIntroDateSectionContent.copy(textWithAccessibility, textWithAccessibility2, mAAssetType2, textWithAccessibility3, str2, map2, textWithAccessibility5);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getHeader() {
            return this.header;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getLabel() {
            return this.label;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final MAAssetType getTrailingIconAsset() {
            return this.trailingIconAsset;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final TextWithAccessibility getCta() {
            return this.cta;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getMenuItemAccessibility() {
            return this.menuItemAccessibility;
        }

        @NotNull
        public final Map<String, OrionGeniePlusUnavailableReasonContent> component6() {
            return this.unavailableReasons;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final TextWithAccessibility getPriceDisclaimer() {
            return this.priceDisclaimer;
        }

        @NotNull
        public final OrionGeniePlusIntroDateSectionContent copy(@NotNull TextWithAccessibility header, @NotNull TextWithAccessibility label, @NotNull MAAssetType trailingIconAsset, @NotNull TextWithAccessibility cta, @NotNull String menuItemAccessibility, @NotNull Map<String, OrionGeniePlusUnavailableReasonContent> unavailableReasons, @Nullable TextWithAccessibility priceDisclaimer) {
            Intrinsics.checkNotNullParameter(header, "header");
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(trailingIconAsset, "trailingIconAsset");
            Intrinsics.checkNotNullParameter(cta, "cta");
            Intrinsics.checkNotNullParameter(menuItemAccessibility, "menuItemAccessibility");
            Intrinsics.checkNotNullParameter(unavailableReasons, "unavailableReasons");
            return new OrionGeniePlusIntroDateSectionContent(header, label, trailingIconAsset, cta, menuItemAccessibility, unavailableReasons, priceDisclaimer);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionGeniePlusIntroDateSectionContent)) {
                return false;
            }
            OrionGeniePlusIntroDateSectionContent orionGeniePlusIntroDateSectionContent = (OrionGeniePlusIntroDateSectionContent) other;
            return Intrinsics.areEqual(this.header, orionGeniePlusIntroDateSectionContent.header) && Intrinsics.areEqual(this.label, orionGeniePlusIntroDateSectionContent.label) && Intrinsics.areEqual(this.trailingIconAsset, orionGeniePlusIntroDateSectionContent.trailingIconAsset) && Intrinsics.areEqual(this.cta, orionGeniePlusIntroDateSectionContent.cta) && Intrinsics.areEqual(this.menuItemAccessibility, orionGeniePlusIntroDateSectionContent.menuItemAccessibility) && Intrinsics.areEqual(this.unavailableReasons, orionGeniePlusIntroDateSectionContent.unavailableReasons) && Intrinsics.areEqual(this.priceDisclaimer, orionGeniePlusIntroDateSectionContent.priceDisclaimer);
        }

        @NotNull
        public final TextWithAccessibility getCta() {
            return this.cta;
        }

        @NotNull
        public final TextWithAccessibility getHeader() {
            return this.header;
        }

        @NotNull
        public final TextWithAccessibility getLabel() {
            return this.label;
        }

        @NotNull
        public final String getMenuItemAccessibility() {
            return this.menuItemAccessibility;
        }

        @Nullable
        public final TextWithAccessibility getPriceDisclaimer() {
            return this.priceDisclaimer;
        }

        @NotNull
        public final MAAssetType getTrailingIconAsset() {
            return this.trailingIconAsset;
        }

        @NotNull
        public final Map<String, OrionGeniePlusUnavailableReasonContent> getUnavailableReasons() {
            return this.unavailableReasons;
        }

        public int hashCode() {
            int iHashCode = ((((((((((this.header.hashCode() * 31) + this.label.hashCode()) * 31) + this.trailingIconAsset.hashCode()) * 31) + this.cta.hashCode()) * 31) + this.menuItemAccessibility.hashCode()) * 31) + this.unavailableReasons.hashCode()) * 31;
            TextWithAccessibility textWithAccessibility = this.priceDisclaimer;
            return iHashCode + (textWithAccessibility == null ? 0 : textWithAccessibility.hashCode());
        }

        @NotNull
        public String toString() {
            return "OrionGeniePlusIntroDateSectionContent(header=" + this.header + ", label=" + this.label + ", trailingIconAsset=" + this.trailingIconAsset + ", cta=" + this.cta + ", menuItemAccessibility=" + this.menuItemAccessibility + ", unavailableReasons=" + this.unavailableReasons + ", priceDisclaimer=" + this.priceDisclaimer + ")";
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\tHÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003J;\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/genie_intro/OrionGeniePlusIntroScreenContentV2$OrionGeniePlusIntroDayPriorContent;", "", "dateSection", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/genie_intro/OrionGeniePlusIntroScreenContentV2$OrionGeniePlusIntroDateSectionContent;", "learnMoreGeniePlus", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/genie_intro/OrionGeniePlusIntroScreenContentV2$OrionGeniePlusIntroLearnMoreContent;", "pullToRefresh", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/genie_intro/OrionGeniePlusIntroScreenContentV2$OrionGeniePlusIntroPTRContent;", "today", "", "tomorrow", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/genie_intro/OrionGeniePlusIntroScreenContentV2$OrionGeniePlusIntroDateSectionContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/genie_intro/OrionGeniePlusIntroScreenContentV2$OrionGeniePlusIntroLearnMoreContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/genie_intro/OrionGeniePlusIntroScreenContentV2$OrionGeniePlusIntroPTRContent;Ljava/lang/String;Ljava/lang/String;)V", "getDateSection", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/genie_intro/OrionGeniePlusIntroScreenContentV2$OrionGeniePlusIntroDateSectionContent;", "getLearnMoreGeniePlus", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/genie_intro/OrionGeniePlusIntroScreenContentV2$OrionGeniePlusIntroLearnMoreContent;", "getPullToRefresh", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/genie_intro/OrionGeniePlusIntroScreenContentV2$OrionGeniePlusIntroPTRContent;", "getToday", "()Ljava/lang/String;", "getTomorrow", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionGeniePlusIntroDayPriorContent {

        @NotNull
        private final OrionGeniePlusIntroDateSectionContent dateSection;

        @NotNull
        private final OrionGeniePlusIntroLearnMoreContent learnMoreGeniePlus;

        @NotNull
        private final OrionGeniePlusIntroPTRContent pullToRefresh;

        @NotNull
        private final String today;

        @NotNull
        private final String tomorrow;

        public OrionGeniePlusIntroDayPriorContent(@NotNull OrionGeniePlusIntroDateSectionContent orionGeniePlusIntroDateSectionContent, @NotNull OrionGeniePlusIntroLearnMoreContent orionGeniePlusIntroLearnMoreContent, @NotNull OrionGeniePlusIntroPTRContent orionGeniePlusIntroPTRContent, @NotNull String str, @NotNull String str2) {
            Intrinsics.checkNotNullParameter(orionGeniePlusIntroDateSectionContent, "dateSection");
            Intrinsics.checkNotNullParameter(orionGeniePlusIntroLearnMoreContent, "learnMoreGeniePlus");
            Intrinsics.checkNotNullParameter(orionGeniePlusIntroPTRContent, "pullToRefresh");
            Intrinsics.checkNotNullParameter(str, "today");
            Intrinsics.checkNotNullParameter(str2, "tomorrow");
            this.dateSection = orionGeniePlusIntroDateSectionContent;
            this.learnMoreGeniePlus = orionGeniePlusIntroLearnMoreContent;
            this.pullToRefresh = orionGeniePlusIntroPTRContent;
            this.today = str;
            this.tomorrow = str2;
        }

        public static /* synthetic */ OrionGeniePlusIntroDayPriorContent copy$default(OrionGeniePlusIntroDayPriorContent orionGeniePlusIntroDayPriorContent, OrionGeniePlusIntroDateSectionContent orionGeniePlusIntroDateSectionContent, OrionGeniePlusIntroLearnMoreContent orionGeniePlusIntroLearnMoreContent, OrionGeniePlusIntroPTRContent orionGeniePlusIntroPTRContent, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                orionGeniePlusIntroDateSectionContent = orionGeniePlusIntroDayPriorContent.dateSection;
            }
            if ((i & 2) != 0) {
                orionGeniePlusIntroLearnMoreContent = orionGeniePlusIntroDayPriorContent.learnMoreGeniePlus;
            }
            if ((i & 4) != 0) {
                orionGeniePlusIntroPTRContent = orionGeniePlusIntroDayPriorContent.pullToRefresh;
            }
            if ((i & 8) != 0) {
                str = orionGeniePlusIntroDayPriorContent.today;
            }
            if ((i & 16) != 0) {
                str2 = orionGeniePlusIntroDayPriorContent.tomorrow;
            }
            String str3 = str2;
            OrionGeniePlusIntroPTRContent orionGeniePlusIntroPTRContent2 = orionGeniePlusIntroPTRContent;
            return orionGeniePlusIntroDayPriorContent.copy(orionGeniePlusIntroDateSectionContent, orionGeniePlusIntroLearnMoreContent, orionGeniePlusIntroPTRContent2, str, str3);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OrionGeniePlusIntroDateSectionContent getDateSection() {
            return this.dateSection;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final OrionGeniePlusIntroLearnMoreContent getLearnMoreGeniePlus() {
            return this.learnMoreGeniePlus;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final OrionGeniePlusIntroPTRContent getPullToRefresh() {
            return this.pullToRefresh;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getToday() {
            return this.today;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getTomorrow() {
            return this.tomorrow;
        }

        @NotNull
        public final OrionGeniePlusIntroDayPriorContent copy(@NotNull OrionGeniePlusIntroDateSectionContent dateSection, @NotNull OrionGeniePlusIntroLearnMoreContent learnMoreGeniePlus, @NotNull OrionGeniePlusIntroPTRContent pullToRefresh, @NotNull String today, @NotNull String tomorrow) {
            Intrinsics.checkNotNullParameter(dateSection, "dateSection");
            Intrinsics.checkNotNullParameter(learnMoreGeniePlus, "learnMoreGeniePlus");
            Intrinsics.checkNotNullParameter(pullToRefresh, "pullToRefresh");
            Intrinsics.checkNotNullParameter(today, "today");
            Intrinsics.checkNotNullParameter(tomorrow, "tomorrow");
            return new OrionGeniePlusIntroDayPriorContent(dateSection, learnMoreGeniePlus, pullToRefresh, today, tomorrow);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionGeniePlusIntroDayPriorContent)) {
                return false;
            }
            OrionGeniePlusIntroDayPriorContent orionGeniePlusIntroDayPriorContent = (OrionGeniePlusIntroDayPriorContent) other;
            return Intrinsics.areEqual(this.dateSection, orionGeniePlusIntroDayPriorContent.dateSection) && Intrinsics.areEqual(this.learnMoreGeniePlus, orionGeniePlusIntroDayPriorContent.learnMoreGeniePlus) && Intrinsics.areEqual(this.pullToRefresh, orionGeniePlusIntroDayPriorContent.pullToRefresh) && Intrinsics.areEqual(this.today, orionGeniePlusIntroDayPriorContent.today) && Intrinsics.areEqual(this.tomorrow, orionGeniePlusIntroDayPriorContent.tomorrow);
        }

        @NotNull
        public final OrionGeniePlusIntroDateSectionContent getDateSection() {
            return this.dateSection;
        }

        @NotNull
        public final OrionGeniePlusIntroLearnMoreContent getLearnMoreGeniePlus() {
            return this.learnMoreGeniePlus;
        }

        @NotNull
        public final OrionGeniePlusIntroPTRContent getPullToRefresh() {
            return this.pullToRefresh;
        }

        @NotNull
        public final String getToday() {
            return this.today;
        }

        @NotNull
        public final String getTomorrow() {
            return this.tomorrow;
        }

        public int hashCode() {
            return (((((((this.dateSection.hashCode() * 31) + this.learnMoreGeniePlus.hashCode()) * 31) + this.pullToRefresh.hashCode()) * 31) + this.today.hashCode()) * 31) + this.tomorrow.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionGeniePlusIntroDayPriorContent(dateSection=" + this.dateSection + ", learnMoreGeniePlus=" + this.learnMoreGeniePlus + ", pullToRefresh=" + this.pullToRefresh + ", today=" + this.today + ", tomorrow=" + this.tomorrow + ")";
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/genie_intro/OrionGeniePlusIntroScreenContentV2$OrionGeniePlusIntroLearnMoreContent;", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "collapsed", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/genie_intro/OrionGeniePlusIntroScreenContentV2$OrionGeniePlusAssetWithDescription;", "expanded", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/genie_intro/OrionGeniePlusIntroScreenContentV2$OrionGeniePlusAssetWithDescription;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/genie_intro/OrionGeniePlusIntroScreenContentV2$OrionGeniePlusAssetWithDescription;)V", "getText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getCollapsed", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/genie_intro/OrionGeniePlusIntroScreenContentV2$OrionGeniePlusAssetWithDescription;", "getExpanded", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionGeniePlusIntroLearnMoreContent {

        @NotNull
        private final OrionGeniePlusAssetWithDescription collapsed;

        @NotNull
        private final OrionGeniePlusAssetWithDescription expanded;

        @NotNull
        private final TextWithAccessibility text;

        public OrionGeniePlusIntroLearnMoreContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull OrionGeniePlusAssetWithDescription orionGeniePlusAssetWithDescription, @NotNull OrionGeniePlusAssetWithDescription orionGeniePlusAssetWithDescription2) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
            Intrinsics.checkNotNullParameter(orionGeniePlusAssetWithDescription, "collapsed");
            Intrinsics.checkNotNullParameter(orionGeniePlusAssetWithDescription2, "expanded");
            this.text = textWithAccessibility;
            this.collapsed = orionGeniePlusAssetWithDescription;
            this.expanded = orionGeniePlusAssetWithDescription2;
        }

        public static /* synthetic */ OrionGeniePlusIntroLearnMoreContent copy$default(OrionGeniePlusIntroLearnMoreContent orionGeniePlusIntroLearnMoreContent, TextWithAccessibility textWithAccessibility, OrionGeniePlusAssetWithDescription orionGeniePlusAssetWithDescription, OrionGeniePlusAssetWithDescription orionGeniePlusAssetWithDescription2, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = orionGeniePlusIntroLearnMoreContent.text;
            }
            if ((i & 2) != 0) {
                orionGeniePlusAssetWithDescription = orionGeniePlusIntroLearnMoreContent.collapsed;
            }
            if ((i & 4) != 0) {
                orionGeniePlusAssetWithDescription2 = orionGeniePlusIntroLearnMoreContent.expanded;
            }
            return orionGeniePlusIntroLearnMoreContent.copy(textWithAccessibility, orionGeniePlusAssetWithDescription, orionGeniePlusAssetWithDescription2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getText() {
            return this.text;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final OrionGeniePlusAssetWithDescription getCollapsed() {
            return this.collapsed;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final OrionGeniePlusAssetWithDescription getExpanded() {
            return this.expanded;
        }

        @NotNull
        public final OrionGeniePlusIntroLearnMoreContent copy(@NotNull TextWithAccessibility text, @NotNull OrionGeniePlusAssetWithDescription collapsed, @NotNull OrionGeniePlusAssetWithDescription expanded) {
            Intrinsics.checkNotNullParameter(text, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
            Intrinsics.checkNotNullParameter(collapsed, "collapsed");
            Intrinsics.checkNotNullParameter(expanded, "expanded");
            return new OrionGeniePlusIntroLearnMoreContent(text, collapsed, expanded);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionGeniePlusIntroLearnMoreContent)) {
                return false;
            }
            OrionGeniePlusIntroLearnMoreContent orionGeniePlusIntroLearnMoreContent = (OrionGeniePlusIntroLearnMoreContent) other;
            return Intrinsics.areEqual(this.text, orionGeniePlusIntroLearnMoreContent.text) && Intrinsics.areEqual(this.collapsed, orionGeniePlusIntroLearnMoreContent.collapsed) && Intrinsics.areEqual(this.expanded, orionGeniePlusIntroLearnMoreContent.expanded);
        }

        @NotNull
        public final OrionGeniePlusAssetWithDescription getCollapsed() {
            return this.collapsed;
        }

        @NotNull
        public final OrionGeniePlusAssetWithDescription getExpanded() {
            return this.expanded;
        }

        @NotNull
        public final TextWithAccessibility getText() {
            return this.text;
        }

        public int hashCode() {
            return (((this.text.hashCode() * 31) + this.collapsed.hashCode()) * 31) + this.expanded.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionGeniePlusIntroLearnMoreContent(text=" + this.text + ", collapsed=" + this.collapsed + ", expanded=" + this.expanded + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0004HÆ\u0003J)\u0010\u000f\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0004HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/genie_intro/OrionGeniePlusIntroScreenContentV2$OrionGeniePlusIntroPTRContent;", "", "states", "", "", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "accessibility", "<init>", "(Ljava/util/Map;Ljava/lang/String;)V", "getStates", "()Ljava/util/Map;", "getAccessibility", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionGeniePlusIntroPTRContent {

        @NotNull
        private final String accessibility;

        @NotNull
        private final Map<String, TextWithAccessibility> states;

        public OrionGeniePlusIntroPTRContent(@NotNull Map<String, TextWithAccessibility> map, @NotNull String str) {
            Intrinsics.checkNotNullParameter(map, "states");
            Intrinsics.checkNotNullParameter(str, "accessibility");
            this.states = map;
            this.accessibility = str;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OrionGeniePlusIntroPTRContent copy$default(OrionGeniePlusIntroPTRContent orionGeniePlusIntroPTRContent, Map map, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                map = orionGeniePlusIntroPTRContent.states;
            }
            if ((i & 2) != 0) {
                str = orionGeniePlusIntroPTRContent.accessibility;
            }
            return orionGeniePlusIntroPTRContent.copy(map, str);
        }

        @NotNull
        public final Map<String, TextWithAccessibility> component1() {
            return this.states;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        @NotNull
        public final OrionGeniePlusIntroPTRContent copy(@NotNull Map<String, TextWithAccessibility> states, @NotNull String accessibility) {
            Intrinsics.checkNotNullParameter(states, "states");
            Intrinsics.checkNotNullParameter(accessibility, "accessibility");
            return new OrionGeniePlusIntroPTRContent(states, accessibility);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionGeniePlusIntroPTRContent)) {
                return false;
            }
            OrionGeniePlusIntroPTRContent orionGeniePlusIntroPTRContent = (OrionGeniePlusIntroPTRContent) other;
            return Intrinsics.areEqual(this.states, orionGeniePlusIntroPTRContent.states) && Intrinsics.areEqual(this.accessibility, orionGeniePlusIntroPTRContent.accessibility);
        }

        @NotNull
        public final String getAccessibility() {
            return this.accessibility;
        }

        @NotNull
        public final Map<String, TextWithAccessibility> getStates() {
            return this.states;
        }

        public int hashCode() {
            return (this.states.hashCode() * 31) + this.accessibility.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionGeniePlusIntroPTRContent(states=" + this.states + ", accessibility=" + this.accessibility + ")";
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/genie_intro/OrionGeniePlusIntroScreenContentV2$OrionGeniePlusUnavailableReasonContent;", "", "asset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "textWithAccessibility", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getTextWithAccessibility", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionGeniePlusUnavailableReasonContent {

        @NotNull
        private final MAAssetType asset;

        @NotNull
        private final TextWithAccessibility textWithAccessibility;

        public OrionGeniePlusUnavailableReasonContent(@NotNull MAAssetType mAAssetType, @NotNull TextWithAccessibility textWithAccessibility) {
            Intrinsics.checkNotNullParameter(mAAssetType, "asset");
            Intrinsics.checkNotNullParameter(textWithAccessibility, "textWithAccessibility");
            this.asset = mAAssetType;
            this.textWithAccessibility = textWithAccessibility;
        }

        public static /* synthetic */ OrionGeniePlusUnavailableReasonContent copy$default(OrionGeniePlusUnavailableReasonContent orionGeniePlusUnavailableReasonContent, MAAssetType mAAssetType, TextWithAccessibility textWithAccessibility, int i, Object obj) {
            if ((i & 1) != 0) {
                mAAssetType = orionGeniePlusUnavailableReasonContent.asset;
            }
            if ((i & 2) != 0) {
                textWithAccessibility = orionGeniePlusUnavailableReasonContent.textWithAccessibility;
            }
            return orionGeniePlusUnavailableReasonContent.copy(mAAssetType, textWithAccessibility);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAAssetType getAsset() {
            return this.asset;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getTextWithAccessibility() {
            return this.textWithAccessibility;
        }

        @NotNull
        public final OrionGeniePlusUnavailableReasonContent copy(@NotNull MAAssetType asset, @NotNull TextWithAccessibility textWithAccessibility) {
            Intrinsics.checkNotNullParameter(asset, "asset");
            Intrinsics.checkNotNullParameter(textWithAccessibility, "textWithAccessibility");
            return new OrionGeniePlusUnavailableReasonContent(asset, textWithAccessibility);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionGeniePlusUnavailableReasonContent)) {
                return false;
            }
            OrionGeniePlusUnavailableReasonContent orionGeniePlusUnavailableReasonContent = (OrionGeniePlusUnavailableReasonContent) other;
            return Intrinsics.areEqual(this.asset, orionGeniePlusUnavailableReasonContent.asset) && Intrinsics.areEqual(this.textWithAccessibility, orionGeniePlusUnavailableReasonContent.textWithAccessibility);
        }

        @NotNull
        public final MAAssetType getAsset() {
            return this.asset;
        }

        @NotNull
        public final TextWithAccessibility getTextWithAccessibility() {
            return this.textWithAccessibility;
        }

        public int hashCode() {
            return (this.asset.hashCode() * 31) + this.textWithAccessibility.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionGeniePlusUnavailableReasonContent(asset=" + this.asset + ", textWithAccessibility=" + this.textWithAccessibility + ")";
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0014B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/genie_intro/OrionGeniePlusIntroScreenContentV2$OrionMultiPassIntroCtaColor;", "", "normal", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/genie_intro/OrionGeniePlusIntroScreenContentV2$OrionMultiPassIntroCtaColor$Color;", "pressed", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/genie_intro/OrionGeniePlusIntroScreenContentV2$OrionMultiPassIntroCtaColor$Color;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/genie_intro/OrionGeniePlusIntroScreenContentV2$OrionMultiPassIntroCtaColor$Color;)V", "getNormal", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/genie_intro/OrionGeniePlusIntroScreenContentV2$OrionMultiPassIntroCtaColor$Color;", "getPressed", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Color", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionMultiPassIntroCtaColor {

        @NotNull
        private final Color normal;

        @NotNull
        private final Color pressed;

        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0015B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/genie_intro/OrionGeniePlusIntroScreenContentV2$OrionMultiPassIntroCtaColor$Color;", "", "foreground", "", AnalyticsAttribute.BACKGROUND_ATTRIBUTE_NAME, "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/genie_intro/OrionGeniePlusIntroScreenContentV2$OrionMultiPassIntroCtaColor$Color$GradientColor;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/genie_intro/OrionGeniePlusIntroScreenContentV2$OrionMultiPassIntroCtaColor$Color$GradientColor;)V", "getForeground", "()Ljava/lang/String;", "getBackground", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/genie_intro/OrionGeniePlusIntroScreenContentV2$OrionMultiPassIntroCtaColor$Color$GradientColor;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "GradientColor", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Color {

            @NotNull
            private final GradientColor background;

            @NotNull
            private final String foreground;

            @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/genie_intro/OrionGeniePlusIntroScreenContentV2$OrionMultiPassIntroCtaColor$Color$GradientColor;", "", "gradientColorStart", "", "gradientColorEnd", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getGradientColorStart", "()Ljava/lang/String;", "getGradientColorEnd", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class GradientColor {

                @NotNull
                private final String gradientColorEnd;

                @NotNull
                private final String gradientColorStart;

                public GradientColor(@NotNull String str, @NotNull String str2) {
                    Intrinsics.checkNotNullParameter(str, "gradientColorStart");
                    Intrinsics.checkNotNullParameter(str2, "gradientColorEnd");
                    this.gradientColorStart = str;
                    this.gradientColorEnd = str2;
                }

                public static /* synthetic */ GradientColor copy$default(GradientColor gradientColor, String str, String str2, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = gradientColor.gradientColorStart;
                    }
                    if ((i & 2) != 0) {
                        str2 = gradientColor.gradientColorEnd;
                    }
                    return gradientColor.copy(str, str2);
                }

                @NotNull
                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getGradientColorStart() {
                    return this.gradientColorStart;
                }

                @NotNull
                /* JADX INFO: renamed from: component2, reason: from getter */
                public final String getGradientColorEnd() {
                    return this.gradientColorEnd;
                }

                @NotNull
                public final GradientColor copy(@NotNull String gradientColorStart, @NotNull String gradientColorEnd) {
                    Intrinsics.checkNotNullParameter(gradientColorStart, "gradientColorStart");
                    Intrinsics.checkNotNullParameter(gradientColorEnd, "gradientColorEnd");
                    return new GradientColor(gradientColorStart, gradientColorEnd);
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof GradientColor)) {
                        return false;
                    }
                    GradientColor gradientColor = (GradientColor) other;
                    return Intrinsics.areEqual(this.gradientColorStart, gradientColor.gradientColorStart) && Intrinsics.areEqual(this.gradientColorEnd, gradientColor.gradientColorEnd);
                }

                @NotNull
                public final String getGradientColorEnd() {
                    return this.gradientColorEnd;
                }

                @NotNull
                public final String getGradientColorStart() {
                    return this.gradientColorStart;
                }

                public int hashCode() {
                    return (this.gradientColorStart.hashCode() * 31) + this.gradientColorEnd.hashCode();
                }

                @NotNull
                public String toString() {
                    return "GradientColor(gradientColorStart=" + this.gradientColorStart + ", gradientColorEnd=" + this.gradientColorEnd + ")";
                }
            }

            public Color(@NotNull String str, @NotNull GradientColor gradientColor) {
                Intrinsics.checkNotNullParameter(str, "foreground");
                Intrinsics.checkNotNullParameter(gradientColor, AnalyticsAttribute.BACKGROUND_ATTRIBUTE_NAME);
                this.foreground = str;
                this.background = gradientColor;
            }

            public static /* synthetic */ Color copy$default(Color color, String str, GradientColor gradientColor, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = color.foreground;
                }
                if ((i & 2) != 0) {
                    gradientColor = color.background;
                }
                return color.copy(str, gradientColor);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getForeground() {
                return this.foreground;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final GradientColor getBackground() {
                return this.background;
            }

            @NotNull
            public final Color copy(@NotNull String foreground, @NotNull GradientColor background) {
                Intrinsics.checkNotNullParameter(foreground, "foreground");
                Intrinsics.checkNotNullParameter(background, AnalyticsAttribute.BACKGROUND_ATTRIBUTE_NAME);
                return new Color(foreground, background);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Color)) {
                    return false;
                }
                Color color = (Color) other;
                return Intrinsics.areEqual(this.foreground, color.foreground) && Intrinsics.areEqual(this.background, color.background);
            }

            @NotNull
            public final GradientColor getBackground() {
                return this.background;
            }

            @NotNull
            public final String getForeground() {
                return this.foreground;
            }

            public int hashCode() {
                return (this.foreground.hashCode() * 31) + this.background.hashCode();
            }

            @NotNull
            public String toString() {
                return "Color(foreground=" + this.foreground + ", background=" + this.background + ")";
            }
        }

        public OrionMultiPassIntroCtaColor(@NotNull Color color, @NotNull Color color2) {
            Intrinsics.checkNotNullParameter(color, "normal");
            Intrinsics.checkNotNullParameter(color2, "pressed");
            this.normal = color;
            this.pressed = color2;
        }

        public static /* synthetic */ OrionMultiPassIntroCtaColor copy$default(OrionMultiPassIntroCtaColor orionMultiPassIntroCtaColor, Color color, Color color2, int i, Object obj) {
            if ((i & 1) != 0) {
                color = orionMultiPassIntroCtaColor.normal;
            }
            if ((i & 2) != 0) {
                color2 = orionMultiPassIntroCtaColor.pressed;
            }
            return orionMultiPassIntroCtaColor.copy(color, color2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Color getNormal() {
            return this.normal;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Color getPressed() {
            return this.pressed;
        }

        @NotNull
        public final OrionMultiPassIntroCtaColor copy(@NotNull Color normal, @NotNull Color pressed) {
            Intrinsics.checkNotNullParameter(normal, "normal");
            Intrinsics.checkNotNullParameter(pressed, "pressed");
            return new OrionMultiPassIntroCtaColor(normal, pressed);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionMultiPassIntroCtaColor)) {
                return false;
            }
            OrionMultiPassIntroCtaColor orionMultiPassIntroCtaColor = (OrionMultiPassIntroCtaColor) other;
            return Intrinsics.areEqual(this.normal, orionMultiPassIntroCtaColor.normal) && Intrinsics.areEqual(this.pressed, orionMultiPassIntroCtaColor.pressed);
        }

        @NotNull
        public final Color getNormal() {
            return this.normal;
        }

        @NotNull
        public final Color getPressed() {
            return this.pressed;
        }

        public int hashCode() {
            return (this.normal.hashCode() * 31) + this.pressed.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionMultiPassIntroCtaColor(normal=" + this.normal + ", pressed=" + this.pressed + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/genie_intro/OrionGeniePlusIntroScreenContentV2$OrionUnavailableReasonTemplateDictionary;", "", "source", "", "key", "formatId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSource", "()Ljava/lang/String;", "getKey", "getFormatId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionUnavailableReasonTemplateDictionary {

        @NotNull
        private final String formatId;

        @NotNull
        private final String key;

        @NotNull
        private final String source;

        public OrionUnavailableReasonTemplateDictionary(@NotNull String str, @NotNull String str2, @NotNull String str3) {
            Intrinsics.checkNotNullParameter(str, "source");
            Intrinsics.checkNotNullParameter(str2, "key");
            Intrinsics.checkNotNullParameter(str3, "formatId");
            this.source = str;
            this.key = str2;
            this.formatId = str3;
        }

        public static /* synthetic */ OrionUnavailableReasonTemplateDictionary copy$default(OrionUnavailableReasonTemplateDictionary orionUnavailableReasonTemplateDictionary, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = orionUnavailableReasonTemplateDictionary.source;
            }
            if ((i & 2) != 0) {
                str2 = orionUnavailableReasonTemplateDictionary.key;
            }
            if ((i & 4) != 0) {
                str3 = orionUnavailableReasonTemplateDictionary.formatId;
            }
            return orionUnavailableReasonTemplateDictionary.copy(str, str2, str3);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSource() {
            return this.source;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getFormatId() {
            return this.formatId;
        }

        @NotNull
        public final OrionUnavailableReasonTemplateDictionary copy(@NotNull String source, @NotNull String key, @NotNull String formatId) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(formatId, "formatId");
            return new OrionUnavailableReasonTemplateDictionary(source, key, formatId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionUnavailableReasonTemplateDictionary)) {
                return false;
            }
            OrionUnavailableReasonTemplateDictionary orionUnavailableReasonTemplateDictionary = (OrionUnavailableReasonTemplateDictionary) other;
            return Intrinsics.areEqual(this.source, orionUnavailableReasonTemplateDictionary.source) && Intrinsics.areEqual(this.key, orionUnavailableReasonTemplateDictionary.key) && Intrinsics.areEqual(this.formatId, orionUnavailableReasonTemplateDictionary.formatId);
        }

        @NotNull
        public final String getFormatId() {
            return this.formatId;
        }

        @NotNull
        public final String getKey() {
            return this.key;
        }

        @NotNull
        public final String getSource() {
            return this.source;
        }

        public int hashCode() {
            return (((this.source.hashCode() * 31) + this.key.hashCode()) * 31) + this.formatId.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionUnavailableReasonTemplateDictionary(source=" + this.source + ", key=" + this.key + ", formatId=" + this.formatId + ")";
        }
    }

    public OrionGeniePlusIntroScreenContentV2(@NotNull TextWithAccessibility textWithAccessibility, @NotNull OrionCommonScreenContentV2.OrionLoaderContentV2 orionLoaderContentV2, @NotNull OrionGenieIntroScreenContent.OrionHeroAsset orionHeroAsset, @NotNull OrionGenieIntroScreenContent.OrionParagraphWithHeaderAndLink orionParagraphWithHeaderAndLink, @NotNull OrionGenieIntroScreenContent.OrionParagraphWithHeaderAndLink orionParagraphWithHeaderAndLink2, @NotNull List<OrionGenieIntroScreenContent.OrionAssetAndParagraph> list, @NotNull TextWithAccessibility textWithAccessibility2, @Nullable OrionCommonScreenContentV2.OrionLoadingFailedError orionLoadingFailedError, @NotNull OrionGeniePlusIntroDayPriorContent orionGeniePlusIntroDayPriorContent, @NotNull OrionMultiPassIntroCtaColor orionMultiPassIntroCtaColor) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
        Intrinsics.checkNotNullParameter(orionLoaderContentV2, "loader");
        Intrinsics.checkNotNullParameter(orionHeroAsset, "heroAsset");
        Intrinsics.checkNotNullParameter(orionParagraphWithHeaderAndLink, "topParagraph");
        Intrinsics.checkNotNullParameter(orionParagraphWithHeaderAndLink2, "bottomParagraph");
        Intrinsics.checkNotNullParameter(list, "bulletList");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "primaryCTA");
        Intrinsics.checkNotNullParameter(orionGeniePlusIntroDayPriorContent, "dayPrior");
        Intrinsics.checkNotNullParameter(orionMultiPassIntroCtaColor, "primaryCTAStateColors");
        this.screenTitle = textWithAccessibility;
        this.loader = orionLoaderContentV2;
        this.heroAsset = orionHeroAsset;
        this.topParagraph = orionParagraphWithHeaderAndLink;
        this.bottomParagraph = orionParagraphWithHeaderAndLink2;
        this.bulletList = list;
        this.primaryCTA = textWithAccessibility2;
        this.loadingFailedError = orionLoadingFailedError;
        this.dayPrior = orionGeniePlusIntroDayPriorContent;
        this.primaryCTAStateColors = orionMultiPassIntroCtaColor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionGeniePlusIntroScreenContentV2 copy$default(OrionGeniePlusIntroScreenContentV2 orionGeniePlusIntroScreenContentV2, TextWithAccessibility textWithAccessibility, OrionCommonScreenContentV2.OrionLoaderContentV2 orionLoaderContentV2, OrionGenieIntroScreenContent.OrionHeroAsset orionHeroAsset, OrionGenieIntroScreenContent.OrionParagraphWithHeaderAndLink orionParagraphWithHeaderAndLink, OrionGenieIntroScreenContent.OrionParagraphWithHeaderAndLink orionParagraphWithHeaderAndLink2, List list, TextWithAccessibility textWithAccessibility2, OrionCommonScreenContentV2.OrionLoadingFailedError orionLoadingFailedError, OrionGeniePlusIntroDayPriorContent orionGeniePlusIntroDayPriorContent, OrionMultiPassIntroCtaColor orionMultiPassIntroCtaColor, int i, Object obj) {
        if ((i & 1) != 0) {
            textWithAccessibility = orionGeniePlusIntroScreenContentV2.screenTitle;
        }
        if ((i & 2) != 0) {
            orionLoaderContentV2 = orionGeniePlusIntroScreenContentV2.loader;
        }
        if ((i & 4) != 0) {
            orionHeroAsset = orionGeniePlusIntroScreenContentV2.heroAsset;
        }
        if ((i & 8) != 0) {
            orionParagraphWithHeaderAndLink = orionGeniePlusIntroScreenContentV2.topParagraph;
        }
        if ((i & 16) != 0) {
            orionParagraphWithHeaderAndLink2 = orionGeniePlusIntroScreenContentV2.bottomParagraph;
        }
        if ((i & 32) != 0) {
            list = orionGeniePlusIntroScreenContentV2.bulletList;
        }
        if ((i & 64) != 0) {
            textWithAccessibility2 = orionGeniePlusIntroScreenContentV2.primaryCTA;
        }
        if ((i & Gestures.TYPE_LONG_PRESS) != 0) {
            orionLoadingFailedError = orionGeniePlusIntroScreenContentV2.loadingFailedError;
        }
        if ((i & 256) != 0) {
            orionGeniePlusIntroDayPriorContent = orionGeniePlusIntroScreenContentV2.dayPrior;
        }
        if ((i & 512) != 0) {
            orionMultiPassIntroCtaColor = orionGeniePlusIntroScreenContentV2.primaryCTAStateColors;
        }
        OrionGeniePlusIntroDayPriorContent orionGeniePlusIntroDayPriorContent2 = orionGeniePlusIntroDayPriorContent;
        OrionMultiPassIntroCtaColor orionMultiPassIntroCtaColor2 = orionMultiPassIntroCtaColor;
        TextWithAccessibility textWithAccessibility3 = textWithAccessibility2;
        OrionCommonScreenContentV2.OrionLoadingFailedError orionLoadingFailedError2 = orionLoadingFailedError;
        OrionGenieIntroScreenContent.OrionParagraphWithHeaderAndLink orionParagraphWithHeaderAndLink3 = orionParagraphWithHeaderAndLink2;
        List list2 = list;
        return orionGeniePlusIntroScreenContentV2.copy(textWithAccessibility, orionLoaderContentV2, orionHeroAsset, orionParagraphWithHeaderAndLink, orionParagraphWithHeaderAndLink3, list2, textWithAccessibility3, orionLoadingFailedError2, orionGeniePlusIntroDayPriorContent2, orionMultiPassIntroCtaColor2);
    }

    private final DateTimeFormatter getFormatter(String id) {
        if (Intrinsics.areEqual(id, "HOUR_MINUTE_MERIDIAN_CAP")) {
            return DateTimeFormatterPatterns.INSTANCE.getHourMinsAMPMPattern();
        }
        if (Intrinsics.areEqual(id, "SHORT_MONTH_DAY")) {
            return DateTimeFormatter.ofPattern("MMM d");
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getUnavailableReason$lambda$0(MatchResult matchResult) {
        Intrinsics.checkNotNullParameter(matchResult, "it");
        return (String) matchResult.getGroupValues().get(1);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getScreenTitle() {
        return this.screenTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final OrionMultiPassIntroCtaColor getPrimaryCTAStateColors() {
        return this.primaryCTAStateColors;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final OrionCommonScreenContentV2.OrionLoaderContentV2 getLoader() {
        return this.loader;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final OrionGenieIntroScreenContent.OrionHeroAsset getHeroAsset() {
        return this.heroAsset;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final OrionGenieIntroScreenContent.OrionParagraphWithHeaderAndLink getTopParagraph() {
        return this.topParagraph;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final OrionGenieIntroScreenContent.OrionParagraphWithHeaderAndLink getBottomParagraph() {
        return this.bottomParagraph;
    }

    @NotNull
    public final List<OrionGenieIntroScreenContent.OrionAssetAndParagraph> component6() {
        return this.bulletList;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final TextWithAccessibility getPrimaryCTA() {
        return this.primaryCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final OrionCommonScreenContentV2.OrionLoadingFailedError getLoadingFailedError() {
        return this.loadingFailedError;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final OrionGeniePlusIntroDayPriorContent getDayPrior() {
        return this.dayPrior;
    }

    @NotNull
    public final OrionGeniePlusIntroScreenContentV2 copy(@NotNull TextWithAccessibility screenTitle, @NotNull OrionCommonScreenContentV2.OrionLoaderContentV2 loader, @NotNull OrionGenieIntroScreenContent.OrionHeroAsset heroAsset, @NotNull OrionGenieIntroScreenContent.OrionParagraphWithHeaderAndLink topParagraph, @NotNull OrionGenieIntroScreenContent.OrionParagraphWithHeaderAndLink bottomParagraph, @NotNull List<OrionGenieIntroScreenContent.OrionAssetAndParagraph> bulletList, @NotNull TextWithAccessibility primaryCTA, @Nullable OrionCommonScreenContentV2.OrionLoadingFailedError loadingFailedError, @NotNull OrionGeniePlusIntroDayPriorContent dayPrior, @NotNull OrionMultiPassIntroCtaColor primaryCTAStateColors) {
        Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
        Intrinsics.checkNotNullParameter(loader, "loader");
        Intrinsics.checkNotNullParameter(heroAsset, "heroAsset");
        Intrinsics.checkNotNullParameter(topParagraph, "topParagraph");
        Intrinsics.checkNotNullParameter(bottomParagraph, "bottomParagraph");
        Intrinsics.checkNotNullParameter(bulletList, "bulletList");
        Intrinsics.checkNotNullParameter(primaryCTA, "primaryCTA");
        Intrinsics.checkNotNullParameter(dayPrior, "dayPrior");
        Intrinsics.checkNotNullParameter(primaryCTAStateColors, "primaryCTAStateColors");
        return new OrionGeniePlusIntroScreenContentV2(screenTitle, loader, heroAsset, topParagraph, bottomParagraph, bulletList, primaryCTA, loadingFailedError, dayPrior, primaryCTAStateColors);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionGeniePlusIntroScreenContentV2)) {
            return false;
        }
        OrionGeniePlusIntroScreenContentV2 orionGeniePlusIntroScreenContentV2 = (OrionGeniePlusIntroScreenContentV2) other;
        return Intrinsics.areEqual(this.screenTitle, orionGeniePlusIntroScreenContentV2.screenTitle) && Intrinsics.areEqual(this.loader, orionGeniePlusIntroScreenContentV2.loader) && Intrinsics.areEqual(this.heroAsset, orionGeniePlusIntroScreenContentV2.heroAsset) && Intrinsics.areEqual(this.topParagraph, orionGeniePlusIntroScreenContentV2.topParagraph) && Intrinsics.areEqual(this.bottomParagraph, orionGeniePlusIntroScreenContentV2.bottomParagraph) && Intrinsics.areEqual(this.bulletList, orionGeniePlusIntroScreenContentV2.bulletList) && Intrinsics.areEqual(this.primaryCTA, orionGeniePlusIntroScreenContentV2.primaryCTA) && Intrinsics.areEqual(this.loadingFailedError, orionGeniePlusIntroScreenContentV2.loadingFailedError) && Intrinsics.areEqual(this.dayPrior, orionGeniePlusIntroScreenContentV2.dayPrior) && Intrinsics.areEqual(this.primaryCTAStateColors, orionGeniePlusIntroScreenContentV2.primaryCTAStateColors);
    }

    @NotNull
    public final OrionGenieIntroScreenContent.OrionParagraphWithHeaderAndLink getBottomParagraph() {
        return this.bottomParagraph;
    }

    @NotNull
    public final List<OrionGenieIntroScreenContent.OrionAssetAndParagraph> getBulletList() {
        return this.bulletList;
    }

    @NotNull
    public final OrionGeniePlusIntroDayPriorContent getDayPrior() {
        return this.dayPrior;
    }

    @NotNull
    public final OrionGenieIntroScreenContent.OrionHeroAsset getHeroAsset() {
        return this.heroAsset;
    }

    @NotNull
    public final OrionCommonScreenContentV2.OrionLoaderContentV2 getLoader() {
        return this.loader;
    }

    @Nullable
    public final OrionCommonScreenContentV2.OrionLoadingFailedError getLoadingFailedError() {
        return this.loadingFailedError;
    }

    @NotNull
    public final String getMenuItemAccessibility(@NotNull String text, int itemCount, int totalItems) {
        Intrinsics.checkNotNullParameter(text, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
        return StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(this.dayPrior.getDateSection().getMenuItemAccessibility(), KEY_COPY, text, false, 4, (Object) null), KEY_ITEM_NUMBER, String.valueOf(itemCount), false, 4, (Object) null), KEY_ITEM_COUNT, String.valueOf(totalItems), false, 4, (Object) null);
    }

    @NotNull
    public final TextWithAccessibility getPrimaryCTA() {
        return this.primaryCTA;
    }

    @NotNull
    public final OrionMultiPassIntroCtaColor getPrimaryCTAStateColors() {
        return this.primaryCTAStateColors;
    }

    @NotNull
    public final TextWithAccessibility getScreenTitle() {
        return this.screenTitle;
    }

    @NotNull
    public final OrionGenieIntroScreenContent.OrionParagraphWithHeaderAndLink getTopParagraph() {
        return this.topParagraph;
    }

    @Nullable
    public final OrionGeniePlusUnavailableReasonContent getUnavailableReason(@Nullable String reason, @Nullable LocalDateTime startDateTime) {
        String formatId;
        String strReplace$default;
        String str;
        OrionGeniePlusUnavailableReasonContent orDefault = this.dayPrior.getDateSection().getUnavailableReasons().getOrDefault(reason, null);
        if (orDefault == null || startDateTime == null) {
            return orDefault;
        }
        String text = orDefault.getTextWithAccessibility().getText();
        String accessibilityText = orDefault.getTextWithAccessibility().getAccessibilityText();
        String strReplace$default2 = text;
        for (String str2 : SequencesKt.toList(SequencesKt.map(Regex.findAll$default(new Regex("\\{([^\\{\\}]+)\\}"), text, 0, 2, (Object) null), new Function1() { // from class: jz.a
            public final Object invoke(Object obj) {
                return OrionGeniePlusIntroScreenContentV2.getUnavailableReason$lambda$0((MatchResult) obj);
            }
        }))) {
            OrionUnavailableReasonTemplateDictionary orionUnavailableReasonTemplateDictionary = unavailableReasonTemplateDictionary.get(str2);
            if (orionUnavailableReasonTemplateDictionary == null || (formatId = orionUnavailableReasonTemplateDictionary.getFormatId()) == null) {
                accessibilityText = accessibilityText;
            } else {
                DateTimeFormatter formatter = getFormatter(formatId);
                if (formatter == null || (str = formatter.format(startDateTime)) == null || (strReplace$default = StringsKt.replace$default(str, " ", " ", false, 4, (Object) null)) == null) {
                    strReplace$default = "";
                }
                String str3 = strReplace$default;
                strReplace$default2 = StringsKt.replace$default(strReplace$default2, "{" + str2 + "}", str3, false, 4, (Object) null);
                accessibilityText = StringsKt.replace$default(accessibilityText, "{" + str2 + "}", str3, false, 4, (Object) null);
            }
        }
        return OrionGeniePlusUnavailableReasonContent.copy$default(orDefault, null, TextWithAccessibility.Companion.toAccessibilityText(strReplace$default2, accessibilityText), 1, null);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.screenTitle.hashCode() * 31) + this.loader.hashCode()) * 31) + this.heroAsset.hashCode()) * 31) + this.topParagraph.hashCode()) * 31) + this.bottomParagraph.hashCode()) * 31) + this.bulletList.hashCode()) * 31) + this.primaryCTA.hashCode()) * 31;
        OrionCommonScreenContentV2.OrionLoadingFailedError orionLoadingFailedError = this.loadingFailedError;
        return ((((iHashCode + (orionLoadingFailedError == null ? 0 : orionLoadingFailedError.hashCode())) * 31) + this.dayPrior.hashCode()) * 31) + this.primaryCTAStateColors.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionGeniePlusIntroScreenContentV2(screenTitle=" + this.screenTitle + ", loader=" + this.loader + ", heroAsset=" + this.heroAsset + ", topParagraph=" + this.topParagraph + ", bottomParagraph=" + this.bottomParagraph + ", bulletList=" + this.bulletList + ", primaryCTA=" + this.primaryCTA + ", loadingFailedError=" + this.loadingFailedError + ", dayPrior=" + this.dayPrior + ", primaryCTAStateColors=" + this.primaryCTAStateColors + ")";
    }
}

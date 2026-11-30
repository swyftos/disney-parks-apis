package com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.park_select;

import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionImportantDetailsScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.common_content.OrionCommonScreenContentV2;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.api.v1.Defaults;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u0000 =2\u00020\u0001:\u0002<=Bs\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u000e\u0010'\u001a\u00020\b2\u0006\u0010(\u001a\u00020\bJ\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0006HÆ\u0003J\t\u0010,\u001a\u00020\bHÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u000eHÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\u0015\u00104\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00130\u0012HÆ\u0003J\u008d\u0001\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00130\u0012HÆ\u0001J\u0013\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00109\u001a\u00020:HÖ\u0001J\t\u0010;\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0017R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0017R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0017R\u001d\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&¨\u0006>"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/park_select/OrionGenieParkSelectV2ScreenContent;", "", "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "selectAParkHeading", "multipleParks", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/park_select/OrionGenieParkSelectV2ScreenContent$OrionGenieMultipleParksScreenContent;", "parkOptionAccessibility", "", "legalDisclaimer", "continueBtnCta", "unavailableSectionHeading", "perGuest", "seeExperiences", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionImportantDetailsScreenContent;", "today", "tomorrow", "geniePlusProductOptions", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonScreenContentV2$OrionGenieCommonV2ProductOptionScreenContent;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/park_select/OrionGenieParkSelectV2ScreenContent$OrionGenieMultipleParksScreenContent;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionImportantDetailsScreenContent;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/Map;)V", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getSelectAParkHeading", "getMultipleParks", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/park_select/OrionGenieParkSelectV2ScreenContent$OrionGenieMultipleParksScreenContent;", "getParkOptionAccessibility", "()Ljava/lang/String;", "getLegalDisclaimer", "getContinueBtnCta", "getUnavailableSectionHeading", "getPerGuest", "getSeeExperiences", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionImportantDetailsScreenContent;", "getToday", "getTomorrow", "getGeniePlusProductOptions", "()Ljava/util/Map;", "getSeeExperiencesAccessibilityForProduct", "productName", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "", "other", "hashCode", "", "toString", "OrionGenieMultipleParksScreenContent", "Companion", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionGenieParkSelectV2ScreenContent {

    @NotNull
    private static final String PRODUCT_NAME_PLACEHOLDER = "{productName}";

    @NotNull
    private final TextWithAccessibility continueBtnCta;

    @NotNull
    private final Map<String, OrionCommonScreenContentV2.OrionGenieCommonV2ProductOptionScreenContent> geniePlusProductOptions;

    @NotNull
    private final TextWithAccessibility legalDisclaimer;

    @NotNull
    private final OrionGenieMultipleParksScreenContent multipleParks;

    @NotNull
    private final String parkOptionAccessibility;

    @NotNull
    private final TextWithAccessibility perGuest;

    @NotNull
    private final TextWithAccessibility screenTitle;

    @NotNull
    private final OrionImportantDetailsScreenContent seeExperiences;

    @NotNull
    private final TextWithAccessibility selectAParkHeading;

    @NotNull
    private final TextWithAccessibility today;

    @NotNull
    private final TextWithAccessibility tomorrow;

    @NotNull
    private final TextWithAccessibility unavailableSectionHeading;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/park_select/OrionGenieParkSelectV2ScreenContent$OrionGenieMultipleParksScreenContent;", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "asset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/assets/MAAssetType;)V", "getText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getDescription", "getAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionGenieMultipleParksScreenContent {

        @NotNull
        private final MAAssetType asset;

        @NotNull
        private final TextWithAccessibility description;

        @NotNull
        private final TextWithAccessibility text;

        public OrionGenieMultipleParksScreenContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull MAAssetType mAAssetType) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
            Intrinsics.checkNotNullParameter(textWithAccessibility2, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE);
            Intrinsics.checkNotNullParameter(mAAssetType, "asset");
            this.text = textWithAccessibility;
            this.description = textWithAccessibility2;
            this.asset = mAAssetType;
        }

        public static /* synthetic */ OrionGenieMultipleParksScreenContent copy$default(OrionGenieMultipleParksScreenContent orionGenieMultipleParksScreenContent, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, MAAssetType mAAssetType, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = orionGenieMultipleParksScreenContent.text;
            }
            if ((i & 2) != 0) {
                textWithAccessibility2 = orionGenieMultipleParksScreenContent.description;
            }
            if ((i & 4) != 0) {
                mAAssetType = orionGenieMultipleParksScreenContent.asset;
            }
            return orionGenieMultipleParksScreenContent.copy(textWithAccessibility, textWithAccessibility2, mAAssetType);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getText() {
            return this.text;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getDescription() {
            return this.description;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final MAAssetType getAsset() {
            return this.asset;
        }

        @NotNull
        public final OrionGenieMultipleParksScreenContent copy(@NotNull TextWithAccessibility text, @NotNull TextWithAccessibility description, @NotNull MAAssetType asset) {
            Intrinsics.checkNotNullParameter(text, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
            Intrinsics.checkNotNullParameter(description, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE);
            Intrinsics.checkNotNullParameter(asset, "asset");
            return new OrionGenieMultipleParksScreenContent(text, description, asset);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionGenieMultipleParksScreenContent)) {
                return false;
            }
            OrionGenieMultipleParksScreenContent orionGenieMultipleParksScreenContent = (OrionGenieMultipleParksScreenContent) other;
            return Intrinsics.areEqual(this.text, orionGenieMultipleParksScreenContent.text) && Intrinsics.areEqual(this.description, orionGenieMultipleParksScreenContent.description) && Intrinsics.areEqual(this.asset, orionGenieMultipleParksScreenContent.asset);
        }

        @NotNull
        public final MAAssetType getAsset() {
            return this.asset;
        }

        @NotNull
        public final TextWithAccessibility getDescription() {
            return this.description;
        }

        @NotNull
        public final TextWithAccessibility getText() {
            return this.text;
        }

        public int hashCode() {
            return (((this.text.hashCode() * 31) + this.description.hashCode()) * 31) + this.asset.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionGenieMultipleParksScreenContent(text=" + this.text + ", description=" + this.description + ", asset=" + this.asset + ")";
        }
    }

    public OrionGenieParkSelectV2ScreenContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull OrionGenieMultipleParksScreenContent orionGenieMultipleParksScreenContent, @NotNull String str, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull TextWithAccessibility textWithAccessibility4, @NotNull TextWithAccessibility textWithAccessibility5, @NotNull TextWithAccessibility textWithAccessibility6, @NotNull OrionImportantDetailsScreenContent orionImportantDetailsScreenContent, @NotNull TextWithAccessibility textWithAccessibility7, @NotNull TextWithAccessibility textWithAccessibility8, @NotNull Map<String, OrionCommonScreenContentV2.OrionGenieCommonV2ProductOptionScreenContent> map) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "selectAParkHeading");
        Intrinsics.checkNotNullParameter(orionGenieMultipleParksScreenContent, "multipleParks");
        Intrinsics.checkNotNullParameter(str, "parkOptionAccessibility");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "legalDisclaimer");
        Intrinsics.checkNotNullParameter(textWithAccessibility4, "continueBtnCta");
        Intrinsics.checkNotNullParameter(textWithAccessibility5, "unavailableSectionHeading");
        Intrinsics.checkNotNullParameter(textWithAccessibility6, "perGuest");
        Intrinsics.checkNotNullParameter(orionImportantDetailsScreenContent, "seeExperiences");
        Intrinsics.checkNotNullParameter(textWithAccessibility7, "today");
        Intrinsics.checkNotNullParameter(textWithAccessibility8, "tomorrow");
        Intrinsics.checkNotNullParameter(map, "geniePlusProductOptions");
        this.screenTitle = textWithAccessibility;
        this.selectAParkHeading = textWithAccessibility2;
        this.multipleParks = orionGenieMultipleParksScreenContent;
        this.parkOptionAccessibility = str;
        this.legalDisclaimer = textWithAccessibility3;
        this.continueBtnCta = textWithAccessibility4;
        this.unavailableSectionHeading = textWithAccessibility5;
        this.perGuest = textWithAccessibility6;
        this.seeExperiences = orionImportantDetailsScreenContent;
        this.today = textWithAccessibility7;
        this.tomorrow = textWithAccessibility8;
        this.geniePlusProductOptions = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionGenieParkSelectV2ScreenContent copy$default(OrionGenieParkSelectV2ScreenContent orionGenieParkSelectV2ScreenContent, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, OrionGenieMultipleParksScreenContent orionGenieMultipleParksScreenContent, String str, TextWithAccessibility textWithAccessibility3, TextWithAccessibility textWithAccessibility4, TextWithAccessibility textWithAccessibility5, TextWithAccessibility textWithAccessibility6, OrionImportantDetailsScreenContent orionImportantDetailsScreenContent, TextWithAccessibility textWithAccessibility7, TextWithAccessibility textWithAccessibility8, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            textWithAccessibility = orionGenieParkSelectV2ScreenContent.screenTitle;
        }
        if ((i & 2) != 0) {
            textWithAccessibility2 = orionGenieParkSelectV2ScreenContent.selectAParkHeading;
        }
        if ((i & 4) != 0) {
            orionGenieMultipleParksScreenContent = orionGenieParkSelectV2ScreenContent.multipleParks;
        }
        if ((i & 8) != 0) {
            str = orionGenieParkSelectV2ScreenContent.parkOptionAccessibility;
        }
        if ((i & 16) != 0) {
            textWithAccessibility3 = orionGenieParkSelectV2ScreenContent.legalDisclaimer;
        }
        if ((i & 32) != 0) {
            textWithAccessibility4 = orionGenieParkSelectV2ScreenContent.continueBtnCta;
        }
        if ((i & 64) != 0) {
            textWithAccessibility5 = orionGenieParkSelectV2ScreenContent.unavailableSectionHeading;
        }
        if ((i & Gestures.TYPE_LONG_PRESS) != 0) {
            textWithAccessibility6 = orionGenieParkSelectV2ScreenContent.perGuest;
        }
        if ((i & 256) != 0) {
            orionImportantDetailsScreenContent = orionGenieParkSelectV2ScreenContent.seeExperiences;
        }
        if ((i & 512) != 0) {
            textWithAccessibility7 = orionGenieParkSelectV2ScreenContent.today;
        }
        if ((i & Defaults.RESPONSE_BODY_LIMIT) != 0) {
            textWithAccessibility8 = orionGenieParkSelectV2ScreenContent.tomorrow;
        }
        if ((i & 2048) != 0) {
            map = orionGenieParkSelectV2ScreenContent.geniePlusProductOptions;
        }
        TextWithAccessibility textWithAccessibility9 = textWithAccessibility8;
        Map map2 = map;
        OrionImportantDetailsScreenContent orionImportantDetailsScreenContent2 = orionImportantDetailsScreenContent;
        TextWithAccessibility textWithAccessibility10 = textWithAccessibility7;
        TextWithAccessibility textWithAccessibility11 = textWithAccessibility5;
        TextWithAccessibility textWithAccessibility12 = textWithAccessibility6;
        TextWithAccessibility textWithAccessibility13 = textWithAccessibility3;
        TextWithAccessibility textWithAccessibility14 = textWithAccessibility4;
        return orionGenieParkSelectV2ScreenContent.copy(textWithAccessibility, textWithAccessibility2, orionGenieMultipleParksScreenContent, str, textWithAccessibility13, textWithAccessibility14, textWithAccessibility11, textWithAccessibility12, orionImportantDetailsScreenContent2, textWithAccessibility10, textWithAccessibility9, map2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getScreenTitle() {
        return this.screenTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final TextWithAccessibility getToday() {
        return this.today;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final TextWithAccessibility getTomorrow() {
        return this.tomorrow;
    }

    @NotNull
    public final Map<String, OrionCommonScreenContentV2.OrionGenieCommonV2ProductOptionScreenContent> component12() {
        return this.geniePlusProductOptions;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextWithAccessibility getSelectAParkHeading() {
        return this.selectAParkHeading;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final OrionGenieMultipleParksScreenContent getMultipleParks() {
        return this.multipleParks;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getParkOptionAccessibility() {
        return this.parkOptionAccessibility;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final TextWithAccessibility getLegalDisclaimer() {
        return this.legalDisclaimer;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final TextWithAccessibility getContinueBtnCta() {
        return this.continueBtnCta;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final TextWithAccessibility getUnavailableSectionHeading() {
        return this.unavailableSectionHeading;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final TextWithAccessibility getPerGuest() {
        return this.perGuest;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final OrionImportantDetailsScreenContent getSeeExperiences() {
        return this.seeExperiences;
    }

    @NotNull
    public final OrionGenieParkSelectV2ScreenContent copy(@NotNull TextWithAccessibility screenTitle, @NotNull TextWithAccessibility selectAParkHeading, @NotNull OrionGenieMultipleParksScreenContent multipleParks, @NotNull String parkOptionAccessibility, @NotNull TextWithAccessibility legalDisclaimer, @NotNull TextWithAccessibility continueBtnCta, @NotNull TextWithAccessibility unavailableSectionHeading, @NotNull TextWithAccessibility perGuest, @NotNull OrionImportantDetailsScreenContent seeExperiences, @NotNull TextWithAccessibility today, @NotNull TextWithAccessibility tomorrow, @NotNull Map<String, OrionCommonScreenContentV2.OrionGenieCommonV2ProductOptionScreenContent> geniePlusProductOptions) {
        Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
        Intrinsics.checkNotNullParameter(selectAParkHeading, "selectAParkHeading");
        Intrinsics.checkNotNullParameter(multipleParks, "multipleParks");
        Intrinsics.checkNotNullParameter(parkOptionAccessibility, "parkOptionAccessibility");
        Intrinsics.checkNotNullParameter(legalDisclaimer, "legalDisclaimer");
        Intrinsics.checkNotNullParameter(continueBtnCta, "continueBtnCta");
        Intrinsics.checkNotNullParameter(unavailableSectionHeading, "unavailableSectionHeading");
        Intrinsics.checkNotNullParameter(perGuest, "perGuest");
        Intrinsics.checkNotNullParameter(seeExperiences, "seeExperiences");
        Intrinsics.checkNotNullParameter(today, "today");
        Intrinsics.checkNotNullParameter(tomorrow, "tomorrow");
        Intrinsics.checkNotNullParameter(geniePlusProductOptions, "geniePlusProductOptions");
        return new OrionGenieParkSelectV2ScreenContent(screenTitle, selectAParkHeading, multipleParks, parkOptionAccessibility, legalDisclaimer, continueBtnCta, unavailableSectionHeading, perGuest, seeExperiences, today, tomorrow, geniePlusProductOptions);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionGenieParkSelectV2ScreenContent)) {
            return false;
        }
        OrionGenieParkSelectV2ScreenContent orionGenieParkSelectV2ScreenContent = (OrionGenieParkSelectV2ScreenContent) other;
        return Intrinsics.areEqual(this.screenTitle, orionGenieParkSelectV2ScreenContent.screenTitle) && Intrinsics.areEqual(this.selectAParkHeading, orionGenieParkSelectV2ScreenContent.selectAParkHeading) && Intrinsics.areEqual(this.multipleParks, orionGenieParkSelectV2ScreenContent.multipleParks) && Intrinsics.areEqual(this.parkOptionAccessibility, orionGenieParkSelectV2ScreenContent.parkOptionAccessibility) && Intrinsics.areEqual(this.legalDisclaimer, orionGenieParkSelectV2ScreenContent.legalDisclaimer) && Intrinsics.areEqual(this.continueBtnCta, orionGenieParkSelectV2ScreenContent.continueBtnCta) && Intrinsics.areEqual(this.unavailableSectionHeading, orionGenieParkSelectV2ScreenContent.unavailableSectionHeading) && Intrinsics.areEqual(this.perGuest, orionGenieParkSelectV2ScreenContent.perGuest) && Intrinsics.areEqual(this.seeExperiences, orionGenieParkSelectV2ScreenContent.seeExperiences) && Intrinsics.areEqual(this.today, orionGenieParkSelectV2ScreenContent.today) && Intrinsics.areEqual(this.tomorrow, orionGenieParkSelectV2ScreenContent.tomorrow) && Intrinsics.areEqual(this.geniePlusProductOptions, orionGenieParkSelectV2ScreenContent.geniePlusProductOptions);
    }

    @NotNull
    public final TextWithAccessibility getContinueBtnCta() {
        return this.continueBtnCta;
    }

    @NotNull
    public final Map<String, OrionCommonScreenContentV2.OrionGenieCommonV2ProductOptionScreenContent> getGeniePlusProductOptions() {
        return this.geniePlusProductOptions;
    }

    @NotNull
    public final TextWithAccessibility getLegalDisclaimer() {
        return this.legalDisclaimer;
    }

    @NotNull
    public final OrionGenieMultipleParksScreenContent getMultipleParks() {
        return this.multipleParks;
    }

    @NotNull
    public final String getParkOptionAccessibility() {
        return this.parkOptionAccessibility;
    }

    @NotNull
    public final TextWithAccessibility getPerGuest() {
        return this.perGuest;
    }

    @NotNull
    public final TextWithAccessibility getScreenTitle() {
        return this.screenTitle;
    }

    @NotNull
    public final OrionImportantDetailsScreenContent getSeeExperiences() {
        return this.seeExperiences;
    }

    @NotNull
    public final String getSeeExperiencesAccessibilityForProduct(@NotNull String productName) {
        Intrinsics.checkNotNullParameter(productName, "productName");
        return StringsKt.replace$default(this.seeExperiences.getText().getAccessibilityText(), PRODUCT_NAME_PLACEHOLDER, productName, false, 4, (Object) null);
    }

    @NotNull
    public final TextWithAccessibility getSelectAParkHeading() {
        return this.selectAParkHeading;
    }

    @NotNull
    public final TextWithAccessibility getToday() {
        return this.today;
    }

    @NotNull
    public final TextWithAccessibility getTomorrow() {
        return this.tomorrow;
    }

    @NotNull
    public final TextWithAccessibility getUnavailableSectionHeading() {
        return this.unavailableSectionHeading;
    }

    public int hashCode() {
        return (((((((((((((((((((((this.screenTitle.hashCode() * 31) + this.selectAParkHeading.hashCode()) * 31) + this.multipleParks.hashCode()) * 31) + this.parkOptionAccessibility.hashCode()) * 31) + this.legalDisclaimer.hashCode()) * 31) + this.continueBtnCta.hashCode()) * 31) + this.unavailableSectionHeading.hashCode()) * 31) + this.perGuest.hashCode()) * 31) + this.seeExperiences.hashCode()) * 31) + this.today.hashCode()) * 31) + this.tomorrow.hashCode()) * 31) + this.geniePlusProductOptions.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionGenieParkSelectV2ScreenContent(screenTitle=" + this.screenTitle + ", selectAParkHeading=" + this.selectAParkHeading + ", multipleParks=" + this.multipleParks + ", parkOptionAccessibility=" + this.parkOptionAccessibility + ", legalDisclaimer=" + this.legalDisclaimer + ", continueBtnCta=" + this.continueBtnCta + ", unavailableSectionHeading=" + this.unavailableSectionHeading + ", perGuest=" + this.perGuest + ", seeExperiences=" + this.seeExperiences + ", today=" + this.today + ", tomorrow=" + this.tomorrow + ", geniePlusProductOptions=" + this.geniePlusProductOptions + ")";
    }
}

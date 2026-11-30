package com.disney.wdpro.ma.orion.cms.dynamicdata.purchase.genie_plus.v2.common_content;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001:\u0005()*+,BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\nHÆ\u0003J\u0015\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\r0\fHÆ\u0003JQ\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\r0\fHÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006-"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonScreenContentV2;", "", "loader", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonScreenContentV2$OrionLoaderContentV2;", "loadingFailedError", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonScreenContentV2$OrionLoadingFailedError;", "today", "", "tomorrow", "gateErrors", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonScreenContentV2$OrionUserEligibilityGateErrors;", "geniePlusProductOptions", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonScreenContentV2$OrionGenieCommonV2ProductOptionScreenContent;", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonScreenContentV2$OrionLoaderContentV2;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonScreenContentV2$OrionLoadingFailedError;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonScreenContentV2$OrionUserEligibilityGateErrors;Ljava/util/Map;)V", "getLoader", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonScreenContentV2$OrionLoaderContentV2;", "getLoadingFailedError", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonScreenContentV2$OrionLoadingFailedError;", "getToday", "()Ljava/lang/String;", "getTomorrow", "getGateErrors", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonScreenContentV2$OrionUserEligibilityGateErrors;", "getGeniePlusProductOptions", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "OrionLoadingFailedError", "OrionLoaderContentV2", "OrionUserEligibilityGateErrors", "OrionGateErrorContent", "OrionGenieCommonV2ProductOptionScreenContent", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionCommonScreenContentV2 {

    @NotNull
    private final OrionUserEligibilityGateErrors gateErrors;

    @NotNull
    private final Map<String, OrionGenieCommonV2ProductOptionScreenContent> geniePlusProductOptions;

    @NotNull
    private final OrionLoaderContentV2 loader;

    @NotNull
    private final OrionLoadingFailedError loadingFailedError;

    @NotNull
    private final String today;

    @NotNull
    private final String tomorrow;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonScreenContentV2$OrionGateErrorContent;", "", "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "assetType", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/assets/MAAssetType;)V", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getDescription", "getAssetType", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionGateErrorContent {

        @NotNull
        private final MAAssetType assetType;

        @NotNull
        private final TextWithAccessibility description;

        @NotNull
        private final TextWithAccessibility title;

        public OrionGateErrorContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull MAAssetType mAAssetType) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE);
            Intrinsics.checkNotNullParameter(mAAssetType, "assetType");
            this.title = textWithAccessibility;
            this.description = textWithAccessibility2;
            this.assetType = mAAssetType;
        }

        public static /* synthetic */ OrionGateErrorContent copy$default(OrionGateErrorContent orionGateErrorContent, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, MAAssetType mAAssetType, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = orionGateErrorContent.title;
            }
            if ((i & 2) != 0) {
                textWithAccessibility2 = orionGateErrorContent.description;
            }
            if ((i & 4) != 0) {
                mAAssetType = orionGateErrorContent.assetType;
            }
            return orionGateErrorContent.copy(textWithAccessibility, textWithAccessibility2, mAAssetType);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getDescription() {
            return this.description;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final MAAssetType getAssetType() {
            return this.assetType;
        }

        @NotNull
        public final OrionGateErrorContent copy(@NotNull TextWithAccessibility title, @NotNull TextWithAccessibility description, @NotNull MAAssetType assetType) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(description, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE);
            Intrinsics.checkNotNullParameter(assetType, "assetType");
            return new OrionGateErrorContent(title, description, assetType);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionGateErrorContent)) {
                return false;
            }
            OrionGateErrorContent orionGateErrorContent = (OrionGateErrorContent) other;
            return Intrinsics.areEqual(this.title, orionGateErrorContent.title) && Intrinsics.areEqual(this.description, orionGateErrorContent.description) && Intrinsics.areEqual(this.assetType, orionGateErrorContent.assetType);
        }

        @NotNull
        public final MAAssetType getAssetType() {
            return this.assetType;
        }

        @NotNull
        public final TextWithAccessibility getDescription() {
            return this.description;
        }

        @NotNull
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        public int hashCode() {
            return (((this.title.hashCode() * 31) + this.description.hashCode()) * 31) + this.assetType.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionGateErrorContent(title=" + this.title + ", description=" + this.description + ", assetType=" + this.assetType + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonScreenContentV2$OrionGenieCommonV2ProductOptionScreenContent;", "", "name", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "asset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/assets/MAAssetType;)V", "getName", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getDescription", "getAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionGenieCommonV2ProductOptionScreenContent {

        @NotNull
        private final MAAssetType asset;

        @NotNull
        private final TextWithAccessibility description;

        @NotNull
        private final TextWithAccessibility name;

        public OrionGenieCommonV2ProductOptionScreenContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull MAAssetType mAAssetType) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "name");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE);
            Intrinsics.checkNotNullParameter(mAAssetType, "asset");
            this.name = textWithAccessibility;
            this.description = textWithAccessibility2;
            this.asset = mAAssetType;
        }

        public static /* synthetic */ OrionGenieCommonV2ProductOptionScreenContent copy$default(OrionGenieCommonV2ProductOptionScreenContent orionGenieCommonV2ProductOptionScreenContent, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, MAAssetType mAAssetType, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = orionGenieCommonV2ProductOptionScreenContent.name;
            }
            if ((i & 2) != 0) {
                textWithAccessibility2 = orionGenieCommonV2ProductOptionScreenContent.description;
            }
            if ((i & 4) != 0) {
                mAAssetType = orionGenieCommonV2ProductOptionScreenContent.asset;
            }
            return orionGenieCommonV2ProductOptionScreenContent.copy(textWithAccessibility, textWithAccessibility2, mAAssetType);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getName() {
            return this.name;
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
        public final OrionGenieCommonV2ProductOptionScreenContent copy(@NotNull TextWithAccessibility name, @NotNull TextWithAccessibility description, @NotNull MAAssetType asset) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(description, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE);
            Intrinsics.checkNotNullParameter(asset, "asset");
            return new OrionGenieCommonV2ProductOptionScreenContent(name, description, asset);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionGenieCommonV2ProductOptionScreenContent)) {
                return false;
            }
            OrionGenieCommonV2ProductOptionScreenContent orionGenieCommonV2ProductOptionScreenContent = (OrionGenieCommonV2ProductOptionScreenContent) other;
            return Intrinsics.areEqual(this.name, orionGenieCommonV2ProductOptionScreenContent.name) && Intrinsics.areEqual(this.description, orionGenieCommonV2ProductOptionScreenContent.description) && Intrinsics.areEqual(this.asset, orionGenieCommonV2ProductOptionScreenContent.asset);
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
        public final TextWithAccessibility getName() {
            return this.name;
        }

        public int hashCode() {
            return (((this.name.hashCode() * 31) + this.description.hashCode()) * 31) + this.asset.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionGenieCommonV2ProductOptionScreenContent(name=" + this.name + ", description=" + this.description + ", asset=" + this.asset + ")";
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonScreenContentV2$OrionLoadingFailedError;", "", "assetType", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "retryLinkText", "title", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getAssetType", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getDescription", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getRetryLinkText", "getTitle", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionLoadingFailedError {

        @NotNull
        private final MAAssetType assetType;

        @NotNull
        private final TextWithAccessibility description;

        @NotNull
        private final TextWithAccessibility retryLinkText;

        @NotNull
        private final TextWithAccessibility title;

        public OrionLoadingFailedError(@NotNull MAAssetType mAAssetType, @NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3) {
            Intrinsics.checkNotNullParameter(mAAssetType, "assetType");
            Intrinsics.checkNotNullParameter(textWithAccessibility, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE);
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "retryLinkText");
            Intrinsics.checkNotNullParameter(textWithAccessibility3, "title");
            this.assetType = mAAssetType;
            this.description = textWithAccessibility;
            this.retryLinkText = textWithAccessibility2;
            this.title = textWithAccessibility3;
        }

        public static /* synthetic */ OrionLoadingFailedError copy$default(OrionLoadingFailedError orionLoadingFailedError, MAAssetType mAAssetType, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, int i, Object obj) {
            if ((i & 1) != 0) {
                mAAssetType = orionLoadingFailedError.assetType;
            }
            if ((i & 2) != 0) {
                textWithAccessibility = orionLoadingFailedError.description;
            }
            if ((i & 4) != 0) {
                textWithAccessibility2 = orionLoadingFailedError.retryLinkText;
            }
            if ((i & 8) != 0) {
                textWithAccessibility3 = orionLoadingFailedError.title;
            }
            return orionLoadingFailedError.copy(mAAssetType, textWithAccessibility, textWithAccessibility2, textWithAccessibility3);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAAssetType getAssetType() {
            return this.assetType;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getDescription() {
            return this.description;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final TextWithAccessibility getRetryLinkText() {
            return this.retryLinkText;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        @NotNull
        public final OrionLoadingFailedError copy(@NotNull MAAssetType assetType, @NotNull TextWithAccessibility description, @NotNull TextWithAccessibility retryLinkText, @NotNull TextWithAccessibility title) {
            Intrinsics.checkNotNullParameter(assetType, "assetType");
            Intrinsics.checkNotNullParameter(description, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE);
            Intrinsics.checkNotNullParameter(retryLinkText, "retryLinkText");
            Intrinsics.checkNotNullParameter(title, "title");
            return new OrionLoadingFailedError(assetType, description, retryLinkText, title);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionLoadingFailedError)) {
                return false;
            }
            OrionLoadingFailedError orionLoadingFailedError = (OrionLoadingFailedError) other;
            return Intrinsics.areEqual(this.assetType, orionLoadingFailedError.assetType) && Intrinsics.areEqual(this.description, orionLoadingFailedError.description) && Intrinsics.areEqual(this.retryLinkText, orionLoadingFailedError.retryLinkText) && Intrinsics.areEqual(this.title, orionLoadingFailedError.title);
        }

        @NotNull
        public final MAAssetType getAssetType() {
            return this.assetType;
        }

        @NotNull
        public final TextWithAccessibility getDescription() {
            return this.description;
        }

        @NotNull
        public final TextWithAccessibility getRetryLinkText() {
            return this.retryLinkText;
        }

        @NotNull
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        public int hashCode() {
            return (((((this.assetType.hashCode() * 31) + this.description.hashCode()) * 31) + this.retryLinkText.hashCode()) * 31) + this.title.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionLoadingFailedError(assetType=" + this.assetType + ", description=" + this.description + ", retryLinkText=" + this.retryLinkText + ", title=" + this.title + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonScreenContentV2$OrionUserEligibilityGateErrors;", "", "userIsUnderAge", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonScreenContentV2$OrionGateErrorContent;", "userIsInWrongCountry", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonScreenContentV2$OrionGateErrorContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonScreenContentV2$OrionGateErrorContent;)V", "getUserIsUnderAge", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonScreenContentV2$OrionGateErrorContent;", "getUserIsInWrongCountry", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionUserEligibilityGateErrors {

        @NotNull
        private final OrionGateErrorContent userIsInWrongCountry;

        @NotNull
        private final OrionGateErrorContent userIsUnderAge;

        public OrionUserEligibilityGateErrors(@NotNull OrionGateErrorContent orionGateErrorContent, @NotNull OrionGateErrorContent orionGateErrorContent2) {
            Intrinsics.checkNotNullParameter(orionGateErrorContent, "userIsUnderAge");
            Intrinsics.checkNotNullParameter(orionGateErrorContent2, "userIsInWrongCountry");
            this.userIsUnderAge = orionGateErrorContent;
            this.userIsInWrongCountry = orionGateErrorContent2;
        }

        public static /* synthetic */ OrionUserEligibilityGateErrors copy$default(OrionUserEligibilityGateErrors orionUserEligibilityGateErrors, OrionGateErrorContent orionGateErrorContent, OrionGateErrorContent orionGateErrorContent2, int i, Object obj) {
            if ((i & 1) != 0) {
                orionGateErrorContent = orionUserEligibilityGateErrors.userIsUnderAge;
            }
            if ((i & 2) != 0) {
                orionGateErrorContent2 = orionUserEligibilityGateErrors.userIsInWrongCountry;
            }
            return orionUserEligibilityGateErrors.copy(orionGateErrorContent, orionGateErrorContent2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OrionGateErrorContent getUserIsUnderAge() {
            return this.userIsUnderAge;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final OrionGateErrorContent getUserIsInWrongCountry() {
            return this.userIsInWrongCountry;
        }

        @NotNull
        public final OrionUserEligibilityGateErrors copy(@NotNull OrionGateErrorContent userIsUnderAge, @NotNull OrionGateErrorContent userIsInWrongCountry) {
            Intrinsics.checkNotNullParameter(userIsUnderAge, "userIsUnderAge");
            Intrinsics.checkNotNullParameter(userIsInWrongCountry, "userIsInWrongCountry");
            return new OrionUserEligibilityGateErrors(userIsUnderAge, userIsInWrongCountry);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionUserEligibilityGateErrors)) {
                return false;
            }
            OrionUserEligibilityGateErrors orionUserEligibilityGateErrors = (OrionUserEligibilityGateErrors) other;
            return Intrinsics.areEqual(this.userIsUnderAge, orionUserEligibilityGateErrors.userIsUnderAge) && Intrinsics.areEqual(this.userIsInWrongCountry, orionUserEligibilityGateErrors.userIsInWrongCountry);
        }

        @NotNull
        public final OrionGateErrorContent getUserIsInWrongCountry() {
            return this.userIsInWrongCountry;
        }

        @NotNull
        public final OrionGateErrorContent getUserIsUnderAge() {
            return this.userIsUnderAge;
        }

        public int hashCode() {
            return (this.userIsUnderAge.hashCode() * 31) + this.userIsInWrongCountry.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionUserEligibilityGateErrors(userIsUnderAge=" + this.userIsUnderAge + ", userIsInWrongCountry=" + this.userIsInWrongCountry + ")";
        }
    }

    public OrionCommonScreenContentV2(@NotNull OrionLoaderContentV2 orionLoaderContentV2, @NotNull OrionLoadingFailedError orionLoadingFailedError, @NotNull String str, @NotNull String str2, @NotNull OrionUserEligibilityGateErrors orionUserEligibilityGateErrors, @NotNull Map<String, OrionGenieCommonV2ProductOptionScreenContent> map) {
        Intrinsics.checkNotNullParameter(orionLoaderContentV2, "loader");
        Intrinsics.checkNotNullParameter(orionLoadingFailedError, "loadingFailedError");
        Intrinsics.checkNotNullParameter(str, "today");
        Intrinsics.checkNotNullParameter(str2, "tomorrow");
        Intrinsics.checkNotNullParameter(orionUserEligibilityGateErrors, "gateErrors");
        Intrinsics.checkNotNullParameter(map, "geniePlusProductOptions");
        this.loader = orionLoaderContentV2;
        this.loadingFailedError = orionLoadingFailedError;
        this.today = str;
        this.tomorrow = str2;
        this.gateErrors = orionUserEligibilityGateErrors;
        this.geniePlusProductOptions = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionCommonScreenContentV2 copy$default(OrionCommonScreenContentV2 orionCommonScreenContentV2, OrionLoaderContentV2 orionLoaderContentV2, OrionLoadingFailedError orionLoadingFailedError, String str, String str2, OrionUserEligibilityGateErrors orionUserEligibilityGateErrors, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            orionLoaderContentV2 = orionCommonScreenContentV2.loader;
        }
        if ((i & 2) != 0) {
            orionLoadingFailedError = orionCommonScreenContentV2.loadingFailedError;
        }
        if ((i & 4) != 0) {
            str = orionCommonScreenContentV2.today;
        }
        if ((i & 8) != 0) {
            str2 = orionCommonScreenContentV2.tomorrow;
        }
        if ((i & 16) != 0) {
            orionUserEligibilityGateErrors = orionCommonScreenContentV2.gateErrors;
        }
        if ((i & 32) != 0) {
            map = orionCommonScreenContentV2.geniePlusProductOptions;
        }
        OrionUserEligibilityGateErrors orionUserEligibilityGateErrors2 = orionUserEligibilityGateErrors;
        Map map2 = map;
        return orionCommonScreenContentV2.copy(orionLoaderContentV2, orionLoadingFailedError, str, str2, orionUserEligibilityGateErrors2, map2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OrionLoaderContentV2 getLoader() {
        return this.loader;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final OrionLoadingFailedError getLoadingFailedError() {
        return this.loadingFailedError;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getToday() {
        return this.today;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTomorrow() {
        return this.tomorrow;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final OrionUserEligibilityGateErrors getGateErrors() {
        return this.gateErrors;
    }

    @NotNull
    public final Map<String, OrionGenieCommonV2ProductOptionScreenContent> component6() {
        return this.geniePlusProductOptions;
    }

    @NotNull
    public final OrionCommonScreenContentV2 copy(@NotNull OrionLoaderContentV2 loader, @NotNull OrionLoadingFailedError loadingFailedError, @NotNull String today, @NotNull String tomorrow, @NotNull OrionUserEligibilityGateErrors gateErrors, @NotNull Map<String, OrionGenieCommonV2ProductOptionScreenContent> geniePlusProductOptions) {
        Intrinsics.checkNotNullParameter(loader, "loader");
        Intrinsics.checkNotNullParameter(loadingFailedError, "loadingFailedError");
        Intrinsics.checkNotNullParameter(today, "today");
        Intrinsics.checkNotNullParameter(tomorrow, "tomorrow");
        Intrinsics.checkNotNullParameter(gateErrors, "gateErrors");
        Intrinsics.checkNotNullParameter(geniePlusProductOptions, "geniePlusProductOptions");
        return new OrionCommonScreenContentV2(loader, loadingFailedError, today, tomorrow, gateErrors, geniePlusProductOptions);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionCommonScreenContentV2)) {
            return false;
        }
        OrionCommonScreenContentV2 orionCommonScreenContentV2 = (OrionCommonScreenContentV2) other;
        return Intrinsics.areEqual(this.loader, orionCommonScreenContentV2.loader) && Intrinsics.areEqual(this.loadingFailedError, orionCommonScreenContentV2.loadingFailedError) && Intrinsics.areEqual(this.today, orionCommonScreenContentV2.today) && Intrinsics.areEqual(this.tomorrow, orionCommonScreenContentV2.tomorrow) && Intrinsics.areEqual(this.gateErrors, orionCommonScreenContentV2.gateErrors) && Intrinsics.areEqual(this.geniePlusProductOptions, orionCommonScreenContentV2.geniePlusProductOptions);
    }

    @NotNull
    public final OrionUserEligibilityGateErrors getGateErrors() {
        return this.gateErrors;
    }

    @NotNull
    public final Map<String, OrionGenieCommonV2ProductOptionScreenContent> getGeniePlusProductOptions() {
        return this.geniePlusProductOptions;
    }

    @NotNull
    public final OrionLoaderContentV2 getLoader() {
        return this.loader;
    }

    @NotNull
    public final OrionLoadingFailedError getLoadingFailedError() {
        return this.loadingFailedError;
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
        return (((((((((this.loader.hashCode() * 31) + this.loadingFailedError.hashCode()) * 31) + this.today.hashCode()) * 31) + this.tomorrow.hashCode()) * 31) + this.gateErrors.hashCode()) * 31) + this.geniePlusProductOptions.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionCommonScreenContentV2(loader=" + this.loader + ", loadingFailedError=" + this.loadingFailedError + ", today=" + this.today + ", tomorrow=" + this.tomorrow + ", gateErrors=" + this.gateErrors + ", geniePlusProductOptions=" + this.geniePlusProductOptions + ")";
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\rJ.\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonScreenContentV2$OrionLoaderContentV2;", "", "textWithAccessibility", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "elapsedLoadingMessage", "elapsedLoadingMessageThresholdInSeconds", "", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/Long;)V", "getTextWithAccessibility", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getElapsedLoadingMessage", "getElapsedLoadingMessageThresholdInSeconds", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "copy", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/Long;)Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchase/genie_plus/v2/common_content/OrionCommonScreenContentV2$OrionLoaderContentV2;", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionLoaderContentV2 {

        @NotNull
        private final TextWithAccessibility elapsedLoadingMessage;

        @Nullable
        private final Long elapsedLoadingMessageThresholdInSeconds;

        @NotNull
        private final TextWithAccessibility textWithAccessibility;

        public OrionLoaderContentV2(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @Nullable Long l) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "textWithAccessibility");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "elapsedLoadingMessage");
            this.textWithAccessibility = textWithAccessibility;
            this.elapsedLoadingMessage = textWithAccessibility2;
            this.elapsedLoadingMessageThresholdInSeconds = l;
        }

        public static /* synthetic */ OrionLoaderContentV2 copy$default(OrionLoaderContentV2 orionLoaderContentV2, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, Long l, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = orionLoaderContentV2.textWithAccessibility;
            }
            if ((i & 2) != 0) {
                textWithAccessibility2 = orionLoaderContentV2.elapsedLoadingMessage;
            }
            if ((i & 4) != 0) {
                l = orionLoaderContentV2.elapsedLoadingMessageThresholdInSeconds;
            }
            return orionLoaderContentV2.copy(textWithAccessibility, textWithAccessibility2, l);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getTextWithAccessibility() {
            return this.textWithAccessibility;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getElapsedLoadingMessage() {
            return this.elapsedLoadingMessage;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Long getElapsedLoadingMessageThresholdInSeconds() {
            return this.elapsedLoadingMessageThresholdInSeconds;
        }

        @NotNull
        public final OrionLoaderContentV2 copy(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility elapsedLoadingMessage, @Nullable Long elapsedLoadingMessageThresholdInSeconds) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "textWithAccessibility");
            Intrinsics.checkNotNullParameter(elapsedLoadingMessage, "elapsedLoadingMessage");
            return new OrionLoaderContentV2(textWithAccessibility, elapsedLoadingMessage, elapsedLoadingMessageThresholdInSeconds);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionLoaderContentV2)) {
                return false;
            }
            OrionLoaderContentV2 orionLoaderContentV2 = (OrionLoaderContentV2) other;
            return Intrinsics.areEqual(this.textWithAccessibility, orionLoaderContentV2.textWithAccessibility) && Intrinsics.areEqual(this.elapsedLoadingMessage, orionLoaderContentV2.elapsedLoadingMessage) && Intrinsics.areEqual(this.elapsedLoadingMessageThresholdInSeconds, orionLoaderContentV2.elapsedLoadingMessageThresholdInSeconds);
        }

        @NotNull
        public final TextWithAccessibility getElapsedLoadingMessage() {
            return this.elapsedLoadingMessage;
        }

        @Nullable
        public final Long getElapsedLoadingMessageThresholdInSeconds() {
            return this.elapsedLoadingMessageThresholdInSeconds;
        }

        @NotNull
        public final TextWithAccessibility getTextWithAccessibility() {
            return this.textWithAccessibility;
        }

        public int hashCode() {
            int iHashCode = ((this.textWithAccessibility.hashCode() * 31) + this.elapsedLoadingMessage.hashCode()) * 31;
            Long l = this.elapsedLoadingMessageThresholdInSeconds;
            return iHashCode + (l == null ? 0 : l.hashCode());
        }

        @NotNull
        public String toString() {
            return "OrionLoaderContentV2(textWithAccessibility=" + this.textWithAccessibility + ", elapsedLoadingMessage=" + this.elapsedLoadingMessage + ", elapsedLoadingMessageThresholdInSeconds=" + this.elapsedLoadingMessageThresholdInSeconds + ")";
        }

        public /* synthetic */ OrionLoaderContentV2(TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, Long l, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(textWithAccessibility, textWithAccessibility2, (i & 4) != 0 ? null : l);
        }
    }
}

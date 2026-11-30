package com.disney.wdpro.recommender.cms.database.dto.model.dashboard.passes;

import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.fragments.LottieLoaderFragment;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0004\b\t\n\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/dashboard/passes/GeniePassData;", "", "<init>", "()V", "module", "Lcom/disney/wdpro/recommender/cms/database/dto/model/dashboard/passes/GeniePassData$Module;", "getModule", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/dashboard/passes/GeniePassData$Module;", "Module", "DashboardImageData", "DashboardCTAData", "TextWithAccessibility", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY)
public final class GeniePassData {

    @Nullable
    private final Module module;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0003#$%BO\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006&"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/dashboard/passes/GeniePassData$DashboardCTAData;", "", "accessibility", "", "analytics", "Lcom/disney/wdpro/recommender/cms/database/dto/model/dashboard/passes/GeniePassData$DashboardCTAData$Analytics;", "contentType", "deepLink", "defaultColors", "Lcom/disney/wdpro/recommender/cms/database/dto/model/dashboard/passes/GeniePassData$DashboardCTAData$CTAColors;", "title", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/recommender/cms/database/dto/model/dashboard/passes/GeniePassData$DashboardCTAData$Analytics;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/recommender/cms/database/dto/model/dashboard/passes/GeniePassData$DashboardCTAData$CTAColors;Ljava/lang/String;)V", "getAccessibility", "()Ljava/lang/String;", "getAnalytics", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/dashboard/passes/GeniePassData$DashboardCTAData$Analytics;", "getContentType", "getDeepLink", "getDefaultColors", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/dashboard/passes/GeniePassData$DashboardCTAData$CTAColors;", "getTitle", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "Analytics", "AnalyticsData", "CTAColors", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class DashboardCTAData {

        @Nullable
        private final String accessibility;

        @Nullable
        private final Analytics analytics;

        @Nullable
        private final String contentType;

        @Nullable
        private final String deepLink;

        @Nullable
        private final CTAColors defaultColors;

        @Nullable
        private final String title;

        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/dashboard/passes/GeniePassData$DashboardCTAData$Analytics;", "", "action", "", "data", "Lcom/disney/wdpro/recommender/cms/database/dto/model/dashboard/passes/GeniePassData$DashboardCTAData$AnalyticsData;", "componentName", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/recommender/cms/database/dto/model/dashboard/passes/GeniePassData$DashboardCTAData$AnalyticsData;Ljava/lang/String;)V", "getAction", "()Ljava/lang/String;", "getData", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/dashboard/passes/GeniePassData$DashboardCTAData$AnalyticsData;", "getComponentName", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Analytics {

            @Nullable
            private final String action;

            @Nullable
            private final String componentName;

            @Nullable
            private final AnalyticsData data;

            public Analytics() {
                this(null, null, null, 7, null);
            }

            public static /* synthetic */ Analytics copy$default(Analytics analytics, String str, AnalyticsData analyticsData, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = analytics.action;
                }
                if ((i & 2) != 0) {
                    analyticsData = analytics.data;
                }
                if ((i & 4) != 0) {
                    str2 = analytics.componentName;
                }
                return analytics.copy(str, analyticsData, str2);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getAction() {
                return this.action;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final AnalyticsData getData() {
                return this.data;
            }

            @Nullable
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getComponentName() {
                return this.componentName;
            }

            @NotNull
            public final Analytics copy(@Nullable String action, @Nullable AnalyticsData data, @Nullable String componentName) {
                return new Analytics(action, data, componentName);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Analytics)) {
                    return false;
                }
                Analytics analytics = (Analytics) other;
                return Intrinsics.areEqual(this.action, analytics.action) && Intrinsics.areEqual(this.data, analytics.data) && Intrinsics.areEqual(this.componentName, analytics.componentName);
            }

            @Nullable
            public final String getAction() {
                return this.action;
            }

            @Nullable
            public final String getComponentName() {
                return this.componentName;
            }

            @Nullable
            public final AnalyticsData getData() {
                return this.data;
            }

            public int hashCode() {
                String str = this.action;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                AnalyticsData analyticsData = this.data;
                int iHashCode2 = (iHashCode + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
                String str2 = this.componentName;
                return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "Analytics(action=" + this.action + ", data=" + this.data + ", componentName=" + this.componentName + ")";
            }

            public Analytics(@Nullable String str, @Nullable AnalyticsData analyticsData, @Nullable String str2) {
                this.action = str;
                this.data = analyticsData;
                this.componentName = str2;
            }

            public /* synthetic */ Analytics(String str, AnalyticsData analyticsData, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : analyticsData, (i & 4) != 0 ? null : str2);
            }
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u0018\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/dashboard/passes/GeniePassData$DashboardCTAData$AnalyticsData;", "", "assetId", "", "contentId", "linkCategory", "linkType", "pageDetailName", "templateType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAssetId", "()Ljava/lang/String;", "getContentId", "getLinkCategory", "getLinkType", "getPageDetailName", "getTemplateType", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class AnalyticsData {

            @Nullable
            private final String assetId;

            @Nullable
            private final String contentId;

            @Nullable
            private final String linkCategory;

            @Nullable
            private final String linkType;

            @Nullable
            private final String pageDetailName;

            @Nullable
            private final String templateType;

            public AnalyticsData() {
                this(null, null, null, null, null, null, 63, null);
            }

            public static /* synthetic */ AnalyticsData copy$default(AnalyticsData analyticsData, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = analyticsData.assetId;
                }
                if ((i & 2) != 0) {
                    str2 = analyticsData.contentId;
                }
                if ((i & 4) != 0) {
                    str3 = analyticsData.linkCategory;
                }
                if ((i & 8) != 0) {
                    str4 = analyticsData.linkType;
                }
                if ((i & 16) != 0) {
                    str5 = analyticsData.pageDetailName;
                }
                if ((i & 32) != 0) {
                    str6 = analyticsData.templateType;
                }
                String str7 = str5;
                String str8 = str6;
                return analyticsData.copy(str, str2, str3, str4, str7, str8);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getAssetId() {
                return this.assetId;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getContentId() {
                return this.contentId;
            }

            @Nullable
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getLinkCategory() {
                return this.linkCategory;
            }

            @Nullable
            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getLinkType() {
                return this.linkType;
            }

            @Nullable
            /* JADX INFO: renamed from: component5, reason: from getter */
            public final String getPageDetailName() {
                return this.pageDetailName;
            }

            @Nullable
            /* JADX INFO: renamed from: component6, reason: from getter */
            public final String getTemplateType() {
                return this.templateType;
            }

            @NotNull
            public final AnalyticsData copy(@JsonProperty("assetid") @Nullable String assetId, @JsonProperty("contentid") @Nullable String contentId, @JsonProperty("link.category") @Nullable String linkCategory, @JsonProperty("link.type") @Nullable String linkType, @JsonProperty("page.detailname") @Nullable String pageDetailName, @Nullable String templateType) {
                return new AnalyticsData(assetId, contentId, linkCategory, linkType, pageDetailName, templateType);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof AnalyticsData)) {
                    return false;
                }
                AnalyticsData analyticsData = (AnalyticsData) other;
                return Intrinsics.areEqual(this.assetId, analyticsData.assetId) && Intrinsics.areEqual(this.contentId, analyticsData.contentId) && Intrinsics.areEqual(this.linkCategory, analyticsData.linkCategory) && Intrinsics.areEqual(this.linkType, analyticsData.linkType) && Intrinsics.areEqual(this.pageDetailName, analyticsData.pageDetailName) && Intrinsics.areEqual(this.templateType, analyticsData.templateType);
            }

            @Nullable
            public final String getAssetId() {
                return this.assetId;
            }

            @Nullable
            public final String getContentId() {
                return this.contentId;
            }

            @Nullable
            public final String getLinkCategory() {
                return this.linkCategory;
            }

            @Nullable
            public final String getLinkType() {
                return this.linkType;
            }

            @Nullable
            public final String getPageDetailName() {
                return this.pageDetailName;
            }

            @Nullable
            public final String getTemplateType() {
                return this.templateType;
            }

            public int hashCode() {
                String str = this.assetId;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.contentId;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.linkCategory;
                int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.linkType;
                int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
                String str5 = this.pageDetailName;
                int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
                String str6 = this.templateType;
                return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "AnalyticsData(assetId=" + this.assetId + ", contentId=" + this.contentId + ", linkCategory=" + this.linkCategory + ", linkType=" + this.linkType + ", pageDetailName=" + this.pageDetailName + ", templateType=" + this.templateType + ")";
            }

            public AnalyticsData(@JsonProperty("assetid") @Nullable String str, @JsonProperty("contentid") @Nullable String str2, @JsonProperty("link.category") @Nullable String str3, @JsonProperty("link.type") @Nullable String str4, @JsonProperty("page.detailname") @Nullable String str5, @Nullable String str6) {
                this.assetId = str;
                this.contentId = str2;
                this.linkCategory = str3;
                this.linkType = str4;
                this.pageDetailName = str5;
                this.templateType = str6;
            }

            public /* synthetic */ AnalyticsData(String str, String str2, String str3, String str4, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6);
            }
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/dashboard/passes/GeniePassData$DashboardCTAData$CTAColors;", "", "backgroundColor", "", "borderColor", LottieLoaderFragment.ARG_TEXT_COLOR, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBackgroundColor", "()Ljava/lang/String;", "getBorderColor", "getTextColor", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class CTAColors {

            @Nullable
            private final String backgroundColor;

            @Nullable
            private final String borderColor;

            @Nullable
            private final String textColor;

            public CTAColors() {
                this(null, null, null, 7, null);
            }

            public static /* synthetic */ CTAColors copy$default(CTAColors cTAColors, String str, String str2, String str3, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = cTAColors.backgroundColor;
                }
                if ((i & 2) != 0) {
                    str2 = cTAColors.borderColor;
                }
                if ((i & 4) != 0) {
                    str3 = cTAColors.textColor;
                }
                return cTAColors.copy(str, str2, str3);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getBackgroundColor() {
                return this.backgroundColor;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getBorderColor() {
                return this.borderColor;
            }

            @Nullable
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getTextColor() {
                return this.textColor;
            }

            @NotNull
            public final CTAColors copy(@Nullable String backgroundColor, @Nullable String borderColor, @Nullable String textColor) {
                return new CTAColors(backgroundColor, borderColor, textColor);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof CTAColors)) {
                    return false;
                }
                CTAColors cTAColors = (CTAColors) other;
                return Intrinsics.areEqual(this.backgroundColor, cTAColors.backgroundColor) && Intrinsics.areEqual(this.borderColor, cTAColors.borderColor) && Intrinsics.areEqual(this.textColor, cTAColors.textColor);
            }

            @Nullable
            public final String getBackgroundColor() {
                return this.backgroundColor;
            }

            @Nullable
            public final String getBorderColor() {
                return this.borderColor;
            }

            @Nullable
            public final String getTextColor() {
                return this.textColor;
            }

            public int hashCode() {
                String str = this.backgroundColor;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.borderColor;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.textColor;
                return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "CTAColors(backgroundColor=" + this.backgroundColor + ", borderColor=" + this.borderColor + ", textColor=" + this.textColor + ")";
            }

            public CTAColors(@Nullable String str, @Nullable String str2, @Nullable String str3) {
                this.backgroundColor = str;
                this.borderColor = str2;
                this.textColor = str3;
            }

            public /* synthetic */ CTAColors(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3);
            }
        }

        public DashboardCTAData() {
            this(null, null, null, null, null, null, 63, null);
        }

        public static /* synthetic */ DashboardCTAData copy$default(DashboardCTAData dashboardCTAData, String str, Analytics analytics, String str2, String str3, CTAColors cTAColors, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = dashboardCTAData.accessibility;
            }
            if ((i & 2) != 0) {
                analytics = dashboardCTAData.analytics;
            }
            if ((i & 4) != 0) {
                str2 = dashboardCTAData.contentType;
            }
            if ((i & 8) != 0) {
                str3 = dashboardCTAData.deepLink;
            }
            if ((i & 16) != 0) {
                cTAColors = dashboardCTAData.defaultColors;
            }
            if ((i & 32) != 0) {
                str4 = dashboardCTAData.title;
            }
            CTAColors cTAColors2 = cTAColors;
            String str5 = str4;
            return dashboardCTAData.copy(str, analytics, str2, str3, cTAColors2, str5);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Analytics getAnalytics() {
            return this.analytics;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getContentType() {
            return this.contentType;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getDeepLink() {
            return this.deepLink;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final CTAColors getDefaultColors() {
            return this.defaultColors;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        public final DashboardCTAData copy(@Nullable String accessibility, @Nullable Analytics analytics, @Nullable String contentType, @Nullable String deepLink, @Nullable CTAColors defaultColors, @Nullable String title) {
            return new DashboardCTAData(accessibility, analytics, contentType, deepLink, defaultColors, title);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DashboardCTAData)) {
                return false;
            }
            DashboardCTAData dashboardCTAData = (DashboardCTAData) other;
            return Intrinsics.areEqual(this.accessibility, dashboardCTAData.accessibility) && Intrinsics.areEqual(this.analytics, dashboardCTAData.analytics) && Intrinsics.areEqual(this.contentType, dashboardCTAData.contentType) && Intrinsics.areEqual(this.deepLink, dashboardCTAData.deepLink) && Intrinsics.areEqual(this.defaultColors, dashboardCTAData.defaultColors) && Intrinsics.areEqual(this.title, dashboardCTAData.title);
        }

        @Nullable
        public final String getAccessibility() {
            return this.accessibility;
        }

        @Nullable
        public final Analytics getAnalytics() {
            return this.analytics;
        }

        @Nullable
        public final String getContentType() {
            return this.contentType;
        }

        @Nullable
        public final String getDeepLink() {
            return this.deepLink;
        }

        @Nullable
        public final CTAColors getDefaultColors() {
            return this.defaultColors;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            String str = this.accessibility;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Analytics analytics = this.analytics;
            int iHashCode2 = (iHashCode + (analytics == null ? 0 : analytics.hashCode())) * 31;
            String str2 = this.contentType;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.deepLink;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            CTAColors cTAColors = this.defaultColors;
            int iHashCode5 = (iHashCode4 + (cTAColors == null ? 0 : cTAColors.hashCode())) * 31;
            String str4 = this.title;
            return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "DashboardCTAData(accessibility=" + this.accessibility + ", analytics=" + this.analytics + ", contentType=" + this.contentType + ", deepLink=" + this.deepLink + ", defaultColors=" + this.defaultColors + ", title=" + this.title + ")";
        }

        public DashboardCTAData(@Nullable String str, @Nullable Analytics analytics, @Nullable String str2, @Nullable String str3, @Nullable CTAColors cTAColors, @Nullable String str4) {
            this.accessibility = str;
            this.analytics = analytics;
            this.contentType = str2;
            this.deepLink = str3;
            this.defaultColors = cTAColors;
            this.title = str4;
        }

        public /* synthetic */ DashboardCTAData(String str, Analytics analytics, String str2, String str3, CTAColors cTAColors, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : analytics, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : cTAColors, (i & 32) != 0 ? null : str4);
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/dashboard/passes/GeniePassData$DashboardImageData;", "", "contentType", "", "src", "url", RecommenderThemerConstants.TYPE, "accessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getContentType", "()Ljava/lang/String;", "getSrc", "getUrl", "getType", "getAccessibility", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class DashboardImageData {

        @Nullable
        private final String accessibility;

        @Nullable
        private final String contentType;

        @Nullable
        private final String src;

        @Nullable
        private final String type;

        @Nullable
        private final String url;

        public DashboardImageData() {
            this(null, null, null, null, null, 31, null);
        }

        public static /* synthetic */ DashboardImageData copy$default(DashboardImageData dashboardImageData, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = dashboardImageData.contentType;
            }
            if ((i & 2) != 0) {
                str2 = dashboardImageData.src;
            }
            if ((i & 4) != 0) {
                str3 = dashboardImageData.url;
            }
            if ((i & 8) != 0) {
                str4 = dashboardImageData.type;
            }
            if ((i & 16) != 0) {
                str5 = dashboardImageData.accessibility;
            }
            String str6 = str5;
            String str7 = str3;
            return dashboardImageData.copy(str, str2, str7, str4, str6);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getContentType() {
            return this.contentType;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSrc() {
            return this.src;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getType() {
            return this.type;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        @NotNull
        public final DashboardImageData copy(@Nullable String contentType, @Nullable String src, @Nullable String url, @Nullable String type, @Nullable String accessibility) {
            return new DashboardImageData(contentType, src, url, type, accessibility);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DashboardImageData)) {
                return false;
            }
            DashboardImageData dashboardImageData = (DashboardImageData) other;
            return Intrinsics.areEqual(this.contentType, dashboardImageData.contentType) && Intrinsics.areEqual(this.src, dashboardImageData.src) && Intrinsics.areEqual(this.url, dashboardImageData.url) && Intrinsics.areEqual(this.type, dashboardImageData.type) && Intrinsics.areEqual(this.accessibility, dashboardImageData.accessibility);
        }

        @Nullable
        public final String getAccessibility() {
            return this.accessibility;
        }

        @Nullable
        public final String getContentType() {
            return this.contentType;
        }

        @Nullable
        public final String getSrc() {
            return this.src;
        }

        @Nullable
        public final String getType() {
            return this.type;
        }

        @Nullable
        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            String str = this.contentType;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.src;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.url;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.type;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.accessibility;
            return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "DashboardImageData(contentType=" + this.contentType + ", src=" + this.src + ", url=" + this.url + ", type=" + this.type + ", accessibility=" + this.accessibility + ")";
        }

        public DashboardImageData(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
            this.contentType = str;
            this.src = str2;
            this.url = str3;
            this.type = str4;
            this.accessibility = str5;
        }

        public /* synthetic */ DashboardImageData(String str, String str2, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5);
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B£\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0007HÆ\u0003J¥\u0001\u00103\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u00104\u001a\u0002052\b\u00106\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00107\u001a\u000208HÖ\u0001J\t\u00109\u001a\u00020\u0007HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001aR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0018R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001aR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0018R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001a¨\u0006:"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/dashboard/passes/GeniePassData$Module;", "", "backgroundImage", "Lcom/disney/wdpro/recommender/cms/database/dto/model/dashboard/passes/GeniePassData$DashboardImageData;", RecommenderThemerConstants.DESCRIPTION, "Lcom/disney/wdpro/recommender/cms/database/dto/model/dashboard/passes/GeniePassData$TextWithAccessibility;", "gradientColor", "", "image", "maxAppVersion", "minAppVersion", "orderingId", "primaryCta", "Lcom/disney/wdpro/recommender/cms/database/dto/model/dashboard/passes/GeniePassData$DashboardCTAData;", "secondaryCta", "subtitle", LottieLoaderFragment.ARG_TEXT_COLOR, "title", "moduleAccessibility", "<init>", "(Lcom/disney/wdpro/recommender/cms/database/dto/model/dashboard/passes/GeniePassData$DashboardImageData;Lcom/disney/wdpro/recommender/cms/database/dto/model/dashboard/passes/GeniePassData$TextWithAccessibility;Ljava/lang/String;Lcom/disney/wdpro/recommender/cms/database/dto/model/dashboard/passes/GeniePassData$DashboardImageData;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/recommender/cms/database/dto/model/dashboard/passes/GeniePassData$DashboardCTAData;Lcom/disney/wdpro/recommender/cms/database/dto/model/dashboard/passes/GeniePassData$DashboardCTAData;Lcom/disney/wdpro/recommender/cms/database/dto/model/dashboard/passes/GeniePassData$TextWithAccessibility;Ljava/lang/String;Lcom/disney/wdpro/recommender/cms/database/dto/model/dashboard/passes/GeniePassData$TextWithAccessibility;Ljava/lang/String;)V", "getBackgroundImage", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/dashboard/passes/GeniePassData$DashboardImageData;", "getDescription", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/dashboard/passes/GeniePassData$TextWithAccessibility;", "getGradientColor", "()Ljava/lang/String;", "getImage", "getMaxAppVersion", "getMinAppVersion", "getOrderingId", "getPrimaryCta", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/dashboard/passes/GeniePassData$DashboardCTAData;", "getSecondaryCta", "getSubtitle", "getTextColor", "getTitle", "getModuleAccessibility", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Module {

        @Nullable
        private final DashboardImageData backgroundImage;

        @Nullable
        private final TextWithAccessibility description;

        @Nullable
        private final String gradientColor;

        @Nullable
        private final DashboardImageData image;

        @Nullable
        private final String maxAppVersion;

        @Nullable
        private final String minAppVersion;

        @Nullable
        private final String moduleAccessibility;

        @Nullable
        private final String orderingId;

        @Nullable
        private final DashboardCTAData primaryCta;

        @Nullable
        private final DashboardCTAData secondaryCta;

        @Nullable
        private final TextWithAccessibility subtitle;

        @Nullable
        private final String textColor;

        @Nullable
        private final TextWithAccessibility title;

        public Module() {
            this(null, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null);
        }

        public static /* synthetic */ Module copy$default(Module module, DashboardImageData dashboardImageData, TextWithAccessibility textWithAccessibility, String str, DashboardImageData dashboardImageData2, String str2, String str3, String str4, DashboardCTAData dashboardCTAData, DashboardCTAData dashboardCTAData2, TextWithAccessibility textWithAccessibility2, String str5, TextWithAccessibility textWithAccessibility3, String str6, int i, Object obj) {
            if ((i & 1) != 0) {
                dashboardImageData = module.backgroundImage;
            }
            return module.copy(dashboardImageData, (i & 2) != 0 ? module.description : textWithAccessibility, (i & 4) != 0 ? module.gradientColor : str, (i & 8) != 0 ? module.image : dashboardImageData2, (i & 16) != 0 ? module.maxAppVersion : str2, (i & 32) != 0 ? module.minAppVersion : str3, (i & 64) != 0 ? module.orderingId : str4, (i & 128) != 0 ? module.primaryCta : dashboardCTAData, (i & 256) != 0 ? module.secondaryCta : dashboardCTAData2, (i & 512) != 0 ? module.subtitle : textWithAccessibility2, (i & RecommenderConstants.ITINERARY_SUMMARY_PARK_VIEW_TYPE) != 0 ? module.textColor : str5, (i & 2048) != 0 ? module.title : textWithAccessibility3, (i & 4096) != 0 ? module.moduleAccessibility : str6);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final DashboardImageData getBackgroundImage() {
            return this.backgroundImage;
        }

        @Nullable
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final TextWithAccessibility getSubtitle() {
            return this.subtitle;
        }

        @Nullable
        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getTextColor() {
            return this.textColor;
        }

        @Nullable
        /* JADX INFO: renamed from: component12, reason: from getter */
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: component13, reason: from getter */
        public final String getModuleAccessibility() {
            return this.moduleAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getDescription() {
            return this.description;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getGradientColor() {
            return this.gradientColor;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final DashboardImageData getImage() {
            return this.image;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getMaxAppVersion() {
            return this.maxAppVersion;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getMinAppVersion() {
            return this.minAppVersion;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getOrderingId() {
            return this.orderingId;
        }

        @Nullable
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final DashboardCTAData getPrimaryCta() {
            return this.primaryCta;
        }

        @Nullable
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final DashboardCTAData getSecondaryCta() {
            return this.secondaryCta;
        }

        @NotNull
        public final Module copy(@Nullable DashboardImageData backgroundImage, @Nullable TextWithAccessibility description, @Nullable String gradientColor, @Nullable DashboardImageData image, @Nullable String maxAppVersion, @Nullable String minAppVersion, @Nullable String orderingId, @Nullable DashboardCTAData primaryCta, @Nullable DashboardCTAData secondaryCta, @Nullable TextWithAccessibility subtitle, @Nullable String textColor, @Nullable TextWithAccessibility title, @Nullable String moduleAccessibility) {
            return new Module(backgroundImage, description, gradientColor, image, maxAppVersion, minAppVersion, orderingId, primaryCta, secondaryCta, subtitle, textColor, title, moduleAccessibility);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Module)) {
                return false;
            }
            Module module = (Module) other;
            return Intrinsics.areEqual(this.backgroundImage, module.backgroundImage) && Intrinsics.areEqual(this.description, module.description) && Intrinsics.areEqual(this.gradientColor, module.gradientColor) && Intrinsics.areEqual(this.image, module.image) && Intrinsics.areEqual(this.maxAppVersion, module.maxAppVersion) && Intrinsics.areEqual(this.minAppVersion, module.minAppVersion) && Intrinsics.areEqual(this.orderingId, module.orderingId) && Intrinsics.areEqual(this.primaryCta, module.primaryCta) && Intrinsics.areEqual(this.secondaryCta, module.secondaryCta) && Intrinsics.areEqual(this.subtitle, module.subtitle) && Intrinsics.areEqual(this.textColor, module.textColor) && Intrinsics.areEqual(this.title, module.title) && Intrinsics.areEqual(this.moduleAccessibility, module.moduleAccessibility);
        }

        @Nullable
        public final DashboardImageData getBackgroundImage() {
            return this.backgroundImage;
        }

        @Nullable
        public final TextWithAccessibility getDescription() {
            return this.description;
        }

        @Nullable
        public final String getGradientColor() {
            return this.gradientColor;
        }

        @Nullable
        public final DashboardImageData getImage() {
            return this.image;
        }

        @Nullable
        public final String getMaxAppVersion() {
            return this.maxAppVersion;
        }

        @Nullable
        public final String getMinAppVersion() {
            return this.minAppVersion;
        }

        @Nullable
        public final String getModuleAccessibility() {
            return this.moduleAccessibility;
        }

        @Nullable
        public final String getOrderingId() {
            return this.orderingId;
        }

        @Nullable
        public final DashboardCTAData getPrimaryCta() {
            return this.primaryCta;
        }

        @Nullable
        public final DashboardCTAData getSecondaryCta() {
            return this.secondaryCta;
        }

        @Nullable
        public final TextWithAccessibility getSubtitle() {
            return this.subtitle;
        }

        @Nullable
        public final String getTextColor() {
            return this.textColor;
        }

        @Nullable
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        public int hashCode() {
            DashboardImageData dashboardImageData = this.backgroundImage;
            int iHashCode = (dashboardImageData == null ? 0 : dashboardImageData.hashCode()) * 31;
            TextWithAccessibility textWithAccessibility = this.description;
            int iHashCode2 = (iHashCode + (textWithAccessibility == null ? 0 : textWithAccessibility.hashCode())) * 31;
            String str = this.gradientColor;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            DashboardImageData dashboardImageData2 = this.image;
            int iHashCode4 = (iHashCode3 + (dashboardImageData2 == null ? 0 : dashboardImageData2.hashCode())) * 31;
            String str2 = this.maxAppVersion;
            int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.minAppVersion;
            int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.orderingId;
            int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
            DashboardCTAData dashboardCTAData = this.primaryCta;
            int iHashCode8 = (iHashCode7 + (dashboardCTAData == null ? 0 : dashboardCTAData.hashCode())) * 31;
            DashboardCTAData dashboardCTAData2 = this.secondaryCta;
            int iHashCode9 = (iHashCode8 + (dashboardCTAData2 == null ? 0 : dashboardCTAData2.hashCode())) * 31;
            TextWithAccessibility textWithAccessibility2 = this.subtitle;
            int iHashCode10 = (iHashCode9 + (textWithAccessibility2 == null ? 0 : textWithAccessibility2.hashCode())) * 31;
            String str5 = this.textColor;
            int iHashCode11 = (iHashCode10 + (str5 == null ? 0 : str5.hashCode())) * 31;
            TextWithAccessibility textWithAccessibility3 = this.title;
            int iHashCode12 = (iHashCode11 + (textWithAccessibility3 == null ? 0 : textWithAccessibility3.hashCode())) * 31;
            String str6 = this.moduleAccessibility;
            return iHashCode12 + (str6 != null ? str6.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Module(backgroundImage=" + this.backgroundImage + ", description=" + this.description + ", gradientColor=" + this.gradientColor + ", image=" + this.image + ", maxAppVersion=" + this.maxAppVersion + ", minAppVersion=" + this.minAppVersion + ", orderingId=" + this.orderingId + ", primaryCta=" + this.primaryCta + ", secondaryCta=" + this.secondaryCta + ", subtitle=" + this.subtitle + ", textColor=" + this.textColor + ", title=" + this.title + ", moduleAccessibility=" + this.moduleAccessibility + ")";
        }

        public Module(@Nullable DashboardImageData dashboardImageData, @Nullable TextWithAccessibility textWithAccessibility, @Nullable String str, @Nullable DashboardImageData dashboardImageData2, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable DashboardCTAData dashboardCTAData, @Nullable DashboardCTAData dashboardCTAData2, @Nullable TextWithAccessibility textWithAccessibility2, @Nullable String str5, @Nullable TextWithAccessibility textWithAccessibility3, @Nullable String str6) {
            this.backgroundImage = dashboardImageData;
            this.description = textWithAccessibility;
            this.gradientColor = str;
            this.image = dashboardImageData2;
            this.maxAppVersion = str2;
            this.minAppVersion = str3;
            this.orderingId = str4;
            this.primaryCta = dashboardCTAData;
            this.secondaryCta = dashboardCTAData2;
            this.subtitle = textWithAccessibility2;
            this.textColor = str5;
            this.title = textWithAccessibility3;
            this.moduleAccessibility = str6;
        }

        public /* synthetic */ Module(DashboardImageData dashboardImageData, TextWithAccessibility textWithAccessibility, String str, DashboardImageData dashboardImageData2, String str2, String str3, String str4, DashboardCTAData dashboardCTAData, DashboardCTAData dashboardCTAData2, TextWithAccessibility textWithAccessibility2, String str5, TextWithAccessibility textWithAccessibility3, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : dashboardImageData, (i & 2) != 0 ? null : textWithAccessibility, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : dashboardImageData2, (i & 16) != 0 ? null : str2, (i & 32) != 0 ? null : str3, (i & 64) != 0 ? null : str4, (i & 128) != 0 ? null : dashboardCTAData, (i & 256) != 0 ? null : dashboardCTAData2, (i & 512) != 0 ? null : textWithAccessibility2, (i & RecommenderConstants.ITINERARY_SUMMARY_PARK_VIEW_TYPE) != 0 ? null : str5, (i & 2048) != 0 ? null : textWithAccessibility3, (i & 4096) != 0 ? null : str6);
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/dto/model/dashboard/passes/GeniePassData$TextWithAccessibility;", "", "accessibility", "", RecommenderThemerConstants.TEXT, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getAccessibility", "()Ljava/lang/String;", "getText", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TextWithAccessibility {

        @Nullable
        private final String accessibility;

        @Nullable
        private final String text;

        /* JADX WARN: Illegal instructions before constructor call */
        public TextWithAccessibility() {
            String str = null;
            this(str, str, 3, str);
        }

        public static /* synthetic */ TextWithAccessibility copy$default(TextWithAccessibility textWithAccessibility, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = textWithAccessibility.accessibility;
            }
            if ((i & 2) != 0) {
                str2 = textWithAccessibility.text;
            }
            return textWithAccessibility.copy(str, str2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getText() {
            return this.text;
        }

        @NotNull
        public final TextWithAccessibility copy(@Nullable String accessibility, @Nullable String text) {
            return new TextWithAccessibility(accessibility, text);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TextWithAccessibility)) {
                return false;
            }
            TextWithAccessibility textWithAccessibility = (TextWithAccessibility) other;
            return Intrinsics.areEqual(this.accessibility, textWithAccessibility.accessibility) && Intrinsics.areEqual(this.text, textWithAccessibility.text);
        }

        @Nullable
        public final String getAccessibility() {
            return this.accessibility;
        }

        @Nullable
        public final String getText() {
            return this.text;
        }

        public int hashCode() {
            String str = this.accessibility;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.text;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "TextWithAccessibility(accessibility=" + this.accessibility + ", text=" + this.text + ")";
        }

        public TextWithAccessibility(@Nullable String str, @Nullable String str2) {
            this.accessibility = str;
            this.text = str2;
        }

        public /* synthetic */ TextWithAccessibility(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
        }
    }

    @Nullable
    public final Module getModule() {
        return this.module;
    }
}

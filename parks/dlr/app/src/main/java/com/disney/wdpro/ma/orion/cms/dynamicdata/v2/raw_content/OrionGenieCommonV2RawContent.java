package com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001:\u0006-./012BW\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\r0\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0015\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\r0\fHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u000fHÆ\u0003Jg\u0010&\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\r0\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020+HÖ\u0001J\t\u0010,\u001a\u00020\u0007HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001d\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u00063"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieCommonV2RawContent;", "", "loader", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieCommonV2RawContent$OrionGenieCommonLoaderRawContent;", "loadingFailedError", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieCommonV2RawContent$OrionGenieCommonLoadingFailedErrorRawContent;", "today", "", "tomorrow", "gateErrors", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieCommonV2RawContent$OrionGateErrorsRawContent;", "geniePlusProductOptions", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieCommonV2RawContent$OrionGenieCommonV2ProductOptionRawContent;", "accessibility", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieCommonV2RawContent$OrionGenieCommonAccessibilityRawContent;", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieCommonV2RawContent$OrionGenieCommonLoaderRawContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieCommonV2RawContent$OrionGenieCommonLoadingFailedErrorRawContent;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieCommonV2RawContent$OrionGateErrorsRawContent;Ljava/util/Map;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieCommonV2RawContent$OrionGenieCommonAccessibilityRawContent;)V", "getLoader", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieCommonV2RawContent$OrionGenieCommonLoaderRawContent;", "getLoadingFailedError", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieCommonV2RawContent$OrionGenieCommonLoadingFailedErrorRawContent;", "getToday", "()Ljava/lang/String;", "getTomorrow", "getGateErrors", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieCommonV2RawContent$OrionGateErrorsRawContent;", "getGeniePlusProductOptions", "()Ljava/util/Map;", "getAccessibility", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieCommonV2RawContent$OrionGenieCommonAccessibilityRawContent;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "OrionGenieCommonAccessibilityRawContent", "OrionGenieCommonLoadingFailedErrorRawContent", "OrionGenieCommonLoaderRawContent", "OrionGateErrorsRawContent", "OrionGateErrorRawContent", "OrionGenieCommonV2ProductOptionRawContent", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionGenieCommonV2RawContent {

    @Nullable
    private final OrionGenieCommonAccessibilityRawContent accessibility;

    @Nullable
    private final OrionGateErrorsRawContent gateErrors;

    @NotNull
    private final Map<String, OrionGenieCommonV2ProductOptionRawContent> geniePlusProductOptions;

    @Nullable
    private final OrionGenieCommonLoaderRawContent loader;

    @Nullable
    private final OrionGenieCommonLoadingFailedErrorRawContent loadingFailedError;

    @Nullable
    private final String today;

    @Nullable
    private final String tomorrow;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieCommonV2RawContent$OrionGateErrorRawContent;", "", "title", "", "titleAccessibility", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "descriptionAccessibility", "assetId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getTitleAccessibility", "getDescription", "getDescriptionAccessibility", "getAssetId", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionGateErrorRawContent {

        @Nullable
        private final String assetId;

        @Nullable
        private final String description;

        @Nullable
        private final String descriptionAccessibility;

        @Nullable
        private final String title;

        @Nullable
        private final String titleAccessibility;

        public OrionGateErrorRawContent(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
            this.title = str;
            this.titleAccessibility = str2;
            this.description = str3;
            this.descriptionAccessibility = str4;
            this.assetId = str5;
        }

        public static /* synthetic */ OrionGateErrorRawContent copy$default(OrionGateErrorRawContent orionGateErrorRawContent, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = orionGateErrorRawContent.title;
            }
            if ((i & 2) != 0) {
                str2 = orionGateErrorRawContent.titleAccessibility;
            }
            if ((i & 4) != 0) {
                str3 = orionGateErrorRawContent.description;
            }
            if ((i & 8) != 0) {
                str4 = orionGateErrorRawContent.descriptionAccessibility;
            }
            if ((i & 16) != 0) {
                str5 = orionGateErrorRawContent.assetId;
            }
            String str6 = str5;
            String str7 = str3;
            return orionGateErrorRawContent.copy(str, str2, str7, str4, str6);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitleAccessibility() {
            return this.titleAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getDescriptionAccessibility() {
            return this.descriptionAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getAssetId() {
            return this.assetId;
        }

        @NotNull
        public final OrionGateErrorRawContent copy(@Nullable String title, @Nullable String titleAccessibility, @Nullable String description, @Nullable String descriptionAccessibility, @Nullable String assetId) {
            return new OrionGateErrorRawContent(title, titleAccessibility, description, descriptionAccessibility, assetId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionGateErrorRawContent)) {
                return false;
            }
            OrionGateErrorRawContent orionGateErrorRawContent = (OrionGateErrorRawContent) other;
            return Intrinsics.areEqual(this.title, orionGateErrorRawContent.title) && Intrinsics.areEqual(this.titleAccessibility, orionGateErrorRawContent.titleAccessibility) && Intrinsics.areEqual(this.description, orionGateErrorRawContent.description) && Intrinsics.areEqual(this.descriptionAccessibility, orionGateErrorRawContent.descriptionAccessibility) && Intrinsics.areEqual(this.assetId, orionGateErrorRawContent.assetId);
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
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        public final String getTitleAccessibility() {
            return this.titleAccessibility;
        }

        public int hashCode() {
            String str = this.title;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.titleAccessibility;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.description;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.descriptionAccessibility;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.assetId;
            return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OrionGateErrorRawContent(title=" + this.title + ", titleAccessibility=" + this.titleAccessibility + ", description=" + this.description + ", descriptionAccessibility=" + this.descriptionAccessibility + ", assetId=" + this.assetId + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieCommonV2RawContent$OrionGateErrorsRawContent;", "", "userIsUnderAge", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieCommonV2RawContent$OrionGateErrorRawContent;", "userIsInWrongCountry", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieCommonV2RawContent$OrionGateErrorRawContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieCommonV2RawContent$OrionGateErrorRawContent;)V", "getUserIsUnderAge", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieCommonV2RawContent$OrionGateErrorRawContent;", "getUserIsInWrongCountry", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionGateErrorsRawContent {

        @Nullable
        private final OrionGateErrorRawContent userIsInWrongCountry;

        @Nullable
        private final OrionGateErrorRawContent userIsUnderAge;

        public OrionGateErrorsRawContent(@Nullable OrionGateErrorRawContent orionGateErrorRawContent, @Nullable OrionGateErrorRawContent orionGateErrorRawContent2) {
            this.userIsUnderAge = orionGateErrorRawContent;
            this.userIsInWrongCountry = orionGateErrorRawContent2;
        }

        public static /* synthetic */ OrionGateErrorsRawContent copy$default(OrionGateErrorsRawContent orionGateErrorsRawContent, OrionGateErrorRawContent orionGateErrorRawContent, OrionGateErrorRawContent orionGateErrorRawContent2, int i, Object obj) {
            if ((i & 1) != 0) {
                orionGateErrorRawContent = orionGateErrorsRawContent.userIsUnderAge;
            }
            if ((i & 2) != 0) {
                orionGateErrorRawContent2 = orionGateErrorsRawContent.userIsInWrongCountry;
            }
            return orionGateErrorsRawContent.copy(orionGateErrorRawContent, orionGateErrorRawContent2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OrionGateErrorRawContent getUserIsUnderAge() {
            return this.userIsUnderAge;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final OrionGateErrorRawContent getUserIsInWrongCountry() {
            return this.userIsInWrongCountry;
        }

        @NotNull
        public final OrionGateErrorsRawContent copy(@Nullable OrionGateErrorRawContent userIsUnderAge, @Nullable OrionGateErrorRawContent userIsInWrongCountry) {
            return new OrionGateErrorsRawContent(userIsUnderAge, userIsInWrongCountry);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionGateErrorsRawContent)) {
                return false;
            }
            OrionGateErrorsRawContent orionGateErrorsRawContent = (OrionGateErrorsRawContent) other;
            return Intrinsics.areEqual(this.userIsUnderAge, orionGateErrorsRawContent.userIsUnderAge) && Intrinsics.areEqual(this.userIsInWrongCountry, orionGateErrorsRawContent.userIsInWrongCountry);
        }

        @Nullable
        public final OrionGateErrorRawContent getUserIsInWrongCountry() {
            return this.userIsInWrongCountry;
        }

        @Nullable
        public final OrionGateErrorRawContent getUserIsUnderAge() {
            return this.userIsUnderAge;
        }

        public int hashCode() {
            OrionGateErrorRawContent orionGateErrorRawContent = this.userIsUnderAge;
            int iHashCode = (orionGateErrorRawContent == null ? 0 : orionGateErrorRawContent.hashCode()) * 31;
            OrionGateErrorRawContent orionGateErrorRawContent2 = this.userIsInWrongCountry;
            return iHashCode + (orionGateErrorRawContent2 != null ? orionGateErrorRawContent2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OrionGateErrorsRawContent(userIsUnderAge=" + this.userIsUnderAge + ", userIsInWrongCountry=" + this.userIsInWrongCountry + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieCommonV2RawContent$OrionGenieCommonAccessibilityRawContent;", "", "expandedStateAccessibility", "", "collapsedStateAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getExpandedStateAccessibility", "()Ljava/lang/String;", "getCollapsedStateAccessibility", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionGenieCommonAccessibilityRawContent {

        @Nullable
        private final String collapsedStateAccessibility;

        @Nullable
        private final String expandedStateAccessibility;

        public OrionGenieCommonAccessibilityRawContent(@Nullable String str, @Nullable String str2) {
            this.expandedStateAccessibility = str;
            this.collapsedStateAccessibility = str2;
        }

        public static /* synthetic */ OrionGenieCommonAccessibilityRawContent copy$default(OrionGenieCommonAccessibilityRawContent orionGenieCommonAccessibilityRawContent, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = orionGenieCommonAccessibilityRawContent.expandedStateAccessibility;
            }
            if ((i & 2) != 0) {
                str2 = orionGenieCommonAccessibilityRawContent.collapsedStateAccessibility;
            }
            return orionGenieCommonAccessibilityRawContent.copy(str, str2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getExpandedStateAccessibility() {
            return this.expandedStateAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCollapsedStateAccessibility() {
            return this.collapsedStateAccessibility;
        }

        @NotNull
        public final OrionGenieCommonAccessibilityRawContent copy(@Nullable String expandedStateAccessibility, @Nullable String collapsedStateAccessibility) {
            return new OrionGenieCommonAccessibilityRawContent(expandedStateAccessibility, collapsedStateAccessibility);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionGenieCommonAccessibilityRawContent)) {
                return false;
            }
            OrionGenieCommonAccessibilityRawContent orionGenieCommonAccessibilityRawContent = (OrionGenieCommonAccessibilityRawContent) other;
            return Intrinsics.areEqual(this.expandedStateAccessibility, orionGenieCommonAccessibilityRawContent.expandedStateAccessibility) && Intrinsics.areEqual(this.collapsedStateAccessibility, orionGenieCommonAccessibilityRawContent.collapsedStateAccessibility);
        }

        @Nullable
        public final String getCollapsedStateAccessibility() {
            return this.collapsedStateAccessibility;
        }

        @Nullable
        public final String getExpandedStateAccessibility() {
            return this.expandedStateAccessibility;
        }

        public int hashCode() {
            String str = this.expandedStateAccessibility;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.collapsedStateAccessibility;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OrionGenieCommonAccessibilityRawContent(expandedStateAccessibility=" + this.expandedStateAccessibility + ", collapsedStateAccessibility=" + this.collapsedStateAccessibility + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieCommonV2RawContent$OrionGenieCommonLoaderRawContent;", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "", "textAccessibility", "elapsedLoadingMessage", "elapsedLoadingMessageAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "getTextAccessibility", "getElapsedLoadingMessage", "getElapsedLoadingMessageAccessibility", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionGenieCommonLoaderRawContent {

        @Nullable
        private final String elapsedLoadingMessage;

        @Nullable
        private final String elapsedLoadingMessageAccessibility;

        @Nullable
        private final String text;

        @Nullable
        private final String textAccessibility;

        public OrionGenieCommonLoaderRawContent(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
            this.text = str;
            this.textAccessibility = str2;
            this.elapsedLoadingMessage = str3;
            this.elapsedLoadingMessageAccessibility = str4;
        }

        public static /* synthetic */ OrionGenieCommonLoaderRawContent copy$default(OrionGenieCommonLoaderRawContent orionGenieCommonLoaderRawContent, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = orionGenieCommonLoaderRawContent.text;
            }
            if ((i & 2) != 0) {
                str2 = orionGenieCommonLoaderRawContent.textAccessibility;
            }
            if ((i & 4) != 0) {
                str3 = orionGenieCommonLoaderRawContent.elapsedLoadingMessage;
            }
            if ((i & 8) != 0) {
                str4 = orionGenieCommonLoaderRawContent.elapsedLoadingMessageAccessibility;
            }
            return orionGenieCommonLoaderRawContent.copy(str, str2, str3, str4);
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
        public final String getElapsedLoadingMessage() {
            return this.elapsedLoadingMessage;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getElapsedLoadingMessageAccessibility() {
            return this.elapsedLoadingMessageAccessibility;
        }

        @NotNull
        public final OrionGenieCommonLoaderRawContent copy(@Nullable String text, @Nullable String textAccessibility, @Nullable String elapsedLoadingMessage, @Nullable String elapsedLoadingMessageAccessibility) {
            return new OrionGenieCommonLoaderRawContent(text, textAccessibility, elapsedLoadingMessage, elapsedLoadingMessageAccessibility);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionGenieCommonLoaderRawContent)) {
                return false;
            }
            OrionGenieCommonLoaderRawContent orionGenieCommonLoaderRawContent = (OrionGenieCommonLoaderRawContent) other;
            return Intrinsics.areEqual(this.text, orionGenieCommonLoaderRawContent.text) && Intrinsics.areEqual(this.textAccessibility, orionGenieCommonLoaderRawContent.textAccessibility) && Intrinsics.areEqual(this.elapsedLoadingMessage, orionGenieCommonLoaderRawContent.elapsedLoadingMessage) && Intrinsics.areEqual(this.elapsedLoadingMessageAccessibility, orionGenieCommonLoaderRawContent.elapsedLoadingMessageAccessibility);
        }

        @Nullable
        public final String getElapsedLoadingMessage() {
            return this.elapsedLoadingMessage;
        }

        @Nullable
        public final String getElapsedLoadingMessageAccessibility() {
            return this.elapsedLoadingMessageAccessibility;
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
            String str3 = this.elapsedLoadingMessage;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.elapsedLoadingMessageAccessibility;
            return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OrionGenieCommonLoaderRawContent(text=" + this.text + ", textAccessibility=" + this.textAccessibility + ", elapsedLoadingMessage=" + this.elapsedLoadingMessage + ", elapsedLoadingMessageAccessibility=" + this.elapsedLoadingMessageAccessibility + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J]\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieCommonV2RawContent$OrionGenieCommonLoadingFailedErrorRawContent;", "", "assetId", "", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "descriptionAccessibility", "retryLinkAccessibility", "retryLinkText", "title", "titleAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAssetId", "()Ljava/lang/String;", "getDescription", "getDescriptionAccessibility", "getRetryLinkAccessibility", "getRetryLinkText", "getTitle", "getTitleAccessibility", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionGenieCommonLoadingFailedErrorRawContent {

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

        public OrionGenieCommonLoadingFailedErrorRawContent(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7) {
            this.assetId = str;
            this.description = str2;
            this.descriptionAccessibility = str3;
            this.retryLinkAccessibility = str4;
            this.retryLinkText = str5;
            this.title = str6;
            this.titleAccessibility = str7;
        }

        public static /* synthetic */ OrionGenieCommonLoadingFailedErrorRawContent copy$default(OrionGenieCommonLoadingFailedErrorRawContent orionGenieCommonLoadingFailedErrorRawContent, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
            if ((i & 1) != 0) {
                str = orionGenieCommonLoadingFailedErrorRawContent.assetId;
            }
            if ((i & 2) != 0) {
                str2 = orionGenieCommonLoadingFailedErrorRawContent.description;
            }
            if ((i & 4) != 0) {
                str3 = orionGenieCommonLoadingFailedErrorRawContent.descriptionAccessibility;
            }
            if ((i & 8) != 0) {
                str4 = orionGenieCommonLoadingFailedErrorRawContent.retryLinkAccessibility;
            }
            if ((i & 16) != 0) {
                str5 = orionGenieCommonLoadingFailedErrorRawContent.retryLinkText;
            }
            if ((i & 32) != 0) {
                str6 = orionGenieCommonLoadingFailedErrorRawContent.title;
            }
            if ((i & 64) != 0) {
                str7 = orionGenieCommonLoadingFailedErrorRawContent.titleAccessibility;
            }
            String str8 = str6;
            String str9 = str7;
            String str10 = str5;
            String str11 = str3;
            return orionGenieCommonLoadingFailedErrorRawContent.copy(str, str2, str11, str4, str10, str8, str9);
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
        public final OrionGenieCommonLoadingFailedErrorRawContent copy(@Nullable String assetId, @Nullable String description, @Nullable String descriptionAccessibility, @Nullable String retryLinkAccessibility, @Nullable String retryLinkText, @Nullable String title, @Nullable String titleAccessibility) {
            return new OrionGenieCommonLoadingFailedErrorRawContent(assetId, description, descriptionAccessibility, retryLinkAccessibility, retryLinkText, title, titleAccessibility);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionGenieCommonLoadingFailedErrorRawContent)) {
                return false;
            }
            OrionGenieCommonLoadingFailedErrorRawContent orionGenieCommonLoadingFailedErrorRawContent = (OrionGenieCommonLoadingFailedErrorRawContent) other;
            return Intrinsics.areEqual(this.assetId, orionGenieCommonLoadingFailedErrorRawContent.assetId) && Intrinsics.areEqual(this.description, orionGenieCommonLoadingFailedErrorRawContent.description) && Intrinsics.areEqual(this.descriptionAccessibility, orionGenieCommonLoadingFailedErrorRawContent.descriptionAccessibility) && Intrinsics.areEqual(this.retryLinkAccessibility, orionGenieCommonLoadingFailedErrorRawContent.retryLinkAccessibility) && Intrinsics.areEqual(this.retryLinkText, orionGenieCommonLoadingFailedErrorRawContent.retryLinkText) && Intrinsics.areEqual(this.title, orionGenieCommonLoadingFailedErrorRawContent.title) && Intrinsics.areEqual(this.titleAccessibility, orionGenieCommonLoadingFailedErrorRawContent.titleAccessibility);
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
            return "OrionGenieCommonLoadingFailedErrorRawContent(assetId=" + this.assetId + ", description=" + this.description + ", descriptionAccessibility=" + this.descriptionAccessibility + ", retryLinkAccessibility=" + this.retryLinkAccessibility + ", retryLinkText=" + this.retryLinkText + ", title=" + this.title + ", titleAccessibility=" + this.titleAccessibility + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieCommonV2RawContent$OrionGenieCommonV2ProductOptionRawContent;", "", "name", "", "nameAccessibility", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "descriptionAccessibility", "assetId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getNameAccessibility", "getDescription", "getDescriptionAccessibility", "getAssetId", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionGenieCommonV2ProductOptionRawContent {

        @Nullable
        private final String assetId;

        @Nullable
        private final String description;

        @Nullable
        private final String descriptionAccessibility;

        @Nullable
        private final String name;

        @Nullable
        private final String nameAccessibility;

        public OrionGenieCommonV2ProductOptionRawContent(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
            this.name = str;
            this.nameAccessibility = str2;
            this.description = str3;
            this.descriptionAccessibility = str4;
            this.assetId = str5;
        }

        public static /* synthetic */ OrionGenieCommonV2ProductOptionRawContent copy$default(OrionGenieCommonV2ProductOptionRawContent orionGenieCommonV2ProductOptionRawContent, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = orionGenieCommonV2ProductOptionRawContent.name;
            }
            if ((i & 2) != 0) {
                str2 = orionGenieCommonV2ProductOptionRawContent.nameAccessibility;
            }
            if ((i & 4) != 0) {
                str3 = orionGenieCommonV2ProductOptionRawContent.description;
            }
            if ((i & 8) != 0) {
                str4 = orionGenieCommonV2ProductOptionRawContent.descriptionAccessibility;
            }
            if ((i & 16) != 0) {
                str5 = orionGenieCommonV2ProductOptionRawContent.assetId;
            }
            String str6 = str5;
            String str7 = str3;
            return orionGenieCommonV2ProductOptionRawContent.copy(str, str2, str7, str4, str6);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getNameAccessibility() {
            return this.nameAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getDescriptionAccessibility() {
            return this.descriptionAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getAssetId() {
            return this.assetId;
        }

        @NotNull
        public final OrionGenieCommonV2ProductOptionRawContent copy(@Nullable String name, @Nullable String nameAccessibility, @Nullable String description, @Nullable String descriptionAccessibility, @Nullable String assetId) {
            return new OrionGenieCommonV2ProductOptionRawContent(name, nameAccessibility, description, descriptionAccessibility, assetId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionGenieCommonV2ProductOptionRawContent)) {
                return false;
            }
            OrionGenieCommonV2ProductOptionRawContent orionGenieCommonV2ProductOptionRawContent = (OrionGenieCommonV2ProductOptionRawContent) other;
            return Intrinsics.areEqual(this.name, orionGenieCommonV2ProductOptionRawContent.name) && Intrinsics.areEqual(this.nameAccessibility, orionGenieCommonV2ProductOptionRawContent.nameAccessibility) && Intrinsics.areEqual(this.description, orionGenieCommonV2ProductOptionRawContent.description) && Intrinsics.areEqual(this.descriptionAccessibility, orionGenieCommonV2ProductOptionRawContent.descriptionAccessibility) && Intrinsics.areEqual(this.assetId, orionGenieCommonV2ProductOptionRawContent.assetId);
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
        public final String getName() {
            return this.name;
        }

        @Nullable
        public final String getNameAccessibility() {
            return this.nameAccessibility;
        }

        public int hashCode() {
            String str = this.name;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.nameAccessibility;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.description;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.descriptionAccessibility;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.assetId;
            return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OrionGenieCommonV2ProductOptionRawContent(name=" + this.name + ", nameAccessibility=" + this.nameAccessibility + ", description=" + this.description + ", descriptionAccessibility=" + this.descriptionAccessibility + ", assetId=" + this.assetId + ")";
        }
    }

    public OrionGenieCommonV2RawContent(@Nullable OrionGenieCommonLoaderRawContent orionGenieCommonLoaderRawContent, @Nullable OrionGenieCommonLoadingFailedErrorRawContent orionGenieCommonLoadingFailedErrorRawContent, @Nullable String str, @Nullable String str2, @Nullable OrionGateErrorsRawContent orionGateErrorsRawContent, @NotNull Map<String, OrionGenieCommonV2ProductOptionRawContent> map, @Nullable OrionGenieCommonAccessibilityRawContent orionGenieCommonAccessibilityRawContent) {
        Intrinsics.checkNotNullParameter(map, "geniePlusProductOptions");
        this.loader = orionGenieCommonLoaderRawContent;
        this.loadingFailedError = orionGenieCommonLoadingFailedErrorRawContent;
        this.today = str;
        this.tomorrow = str2;
        this.gateErrors = orionGateErrorsRawContent;
        this.geniePlusProductOptions = map;
        this.accessibility = orionGenieCommonAccessibilityRawContent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionGenieCommonV2RawContent copy$default(OrionGenieCommonV2RawContent orionGenieCommonV2RawContent, OrionGenieCommonLoaderRawContent orionGenieCommonLoaderRawContent, OrionGenieCommonLoadingFailedErrorRawContent orionGenieCommonLoadingFailedErrorRawContent, String str, String str2, OrionGateErrorsRawContent orionGateErrorsRawContent, Map map, OrionGenieCommonAccessibilityRawContent orionGenieCommonAccessibilityRawContent, int i, Object obj) {
        if ((i & 1) != 0) {
            orionGenieCommonLoaderRawContent = orionGenieCommonV2RawContent.loader;
        }
        if ((i & 2) != 0) {
            orionGenieCommonLoadingFailedErrorRawContent = orionGenieCommonV2RawContent.loadingFailedError;
        }
        if ((i & 4) != 0) {
            str = orionGenieCommonV2RawContent.today;
        }
        if ((i & 8) != 0) {
            str2 = orionGenieCommonV2RawContent.tomorrow;
        }
        if ((i & 16) != 0) {
            orionGateErrorsRawContent = orionGenieCommonV2RawContent.gateErrors;
        }
        if ((i & 32) != 0) {
            map = orionGenieCommonV2RawContent.geniePlusProductOptions;
        }
        if ((i & 64) != 0) {
            orionGenieCommonAccessibilityRawContent = orionGenieCommonV2RawContent.accessibility;
        }
        Map map2 = map;
        OrionGenieCommonAccessibilityRawContent orionGenieCommonAccessibilityRawContent2 = orionGenieCommonAccessibilityRawContent;
        OrionGateErrorsRawContent orionGateErrorsRawContent2 = orionGateErrorsRawContent;
        String str3 = str;
        return orionGenieCommonV2RawContent.copy(orionGenieCommonLoaderRawContent, orionGenieCommonLoadingFailedErrorRawContent, str3, str2, orionGateErrorsRawContent2, map2, orionGenieCommonAccessibilityRawContent2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OrionGenieCommonLoaderRawContent getLoader() {
        return this.loader;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final OrionGenieCommonLoadingFailedErrorRawContent getLoadingFailedError() {
        return this.loadingFailedError;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getToday() {
        return this.today;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTomorrow() {
        return this.tomorrow;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final OrionGateErrorsRawContent getGateErrors() {
        return this.gateErrors;
    }

    @NotNull
    public final Map<String, OrionGenieCommonV2ProductOptionRawContent> component6() {
        return this.geniePlusProductOptions;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final OrionGenieCommonAccessibilityRawContent getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    public final OrionGenieCommonV2RawContent copy(@Nullable OrionGenieCommonLoaderRawContent loader, @Nullable OrionGenieCommonLoadingFailedErrorRawContent loadingFailedError, @Nullable String today, @Nullable String tomorrow, @Nullable OrionGateErrorsRawContent gateErrors, @NotNull Map<String, OrionGenieCommonV2ProductOptionRawContent> geniePlusProductOptions, @Nullable OrionGenieCommonAccessibilityRawContent accessibility) {
        Intrinsics.checkNotNullParameter(geniePlusProductOptions, "geniePlusProductOptions");
        return new OrionGenieCommonV2RawContent(loader, loadingFailedError, today, tomorrow, gateErrors, geniePlusProductOptions, accessibility);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionGenieCommonV2RawContent)) {
            return false;
        }
        OrionGenieCommonV2RawContent orionGenieCommonV2RawContent = (OrionGenieCommonV2RawContent) other;
        return Intrinsics.areEqual(this.loader, orionGenieCommonV2RawContent.loader) && Intrinsics.areEqual(this.loadingFailedError, orionGenieCommonV2RawContent.loadingFailedError) && Intrinsics.areEqual(this.today, orionGenieCommonV2RawContent.today) && Intrinsics.areEqual(this.tomorrow, orionGenieCommonV2RawContent.tomorrow) && Intrinsics.areEqual(this.gateErrors, orionGenieCommonV2RawContent.gateErrors) && Intrinsics.areEqual(this.geniePlusProductOptions, orionGenieCommonV2RawContent.geniePlusProductOptions) && Intrinsics.areEqual(this.accessibility, orionGenieCommonV2RawContent.accessibility);
    }

    @Nullable
    public final OrionGenieCommonAccessibilityRawContent getAccessibility() {
        return this.accessibility;
    }

    @Nullable
    public final OrionGateErrorsRawContent getGateErrors() {
        return this.gateErrors;
    }

    @NotNull
    public final Map<String, OrionGenieCommonV2ProductOptionRawContent> getGeniePlusProductOptions() {
        return this.geniePlusProductOptions;
    }

    @Nullable
    public final OrionGenieCommonLoaderRawContent getLoader() {
        return this.loader;
    }

    @Nullable
    public final OrionGenieCommonLoadingFailedErrorRawContent getLoadingFailedError() {
        return this.loadingFailedError;
    }

    @Nullable
    public final String getToday() {
        return this.today;
    }

    @Nullable
    public final String getTomorrow() {
        return this.tomorrow;
    }

    public int hashCode() {
        OrionGenieCommonLoaderRawContent orionGenieCommonLoaderRawContent = this.loader;
        int iHashCode = (orionGenieCommonLoaderRawContent == null ? 0 : orionGenieCommonLoaderRawContent.hashCode()) * 31;
        OrionGenieCommonLoadingFailedErrorRawContent orionGenieCommonLoadingFailedErrorRawContent = this.loadingFailedError;
        int iHashCode2 = (iHashCode + (orionGenieCommonLoadingFailedErrorRawContent == null ? 0 : orionGenieCommonLoadingFailedErrorRawContent.hashCode())) * 31;
        String str = this.today;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.tomorrow;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        OrionGateErrorsRawContent orionGateErrorsRawContent = this.gateErrors;
        int iHashCode5 = (((iHashCode4 + (orionGateErrorsRawContent == null ? 0 : orionGateErrorsRawContent.hashCode())) * 31) + this.geniePlusProductOptions.hashCode()) * 31;
        OrionGenieCommonAccessibilityRawContent orionGenieCommonAccessibilityRawContent = this.accessibility;
        return iHashCode5 + (orionGenieCommonAccessibilityRawContent != null ? orionGenieCommonAccessibilityRawContent.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OrionGenieCommonV2RawContent(loader=" + this.loader + ", loadingFailedError=" + this.loadingFailedError + ", today=" + this.today + ", tomorrow=" + this.tomorrow + ", gateErrors=" + this.gateErrors + ", geniePlusProductOptions=" + this.geniePlusProductOptions + ", accessibility=" + this.accessibility + ")";
    }
}

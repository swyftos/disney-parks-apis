package com.disney.wdpro.ma.orion.pam.payments.data.content;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001:\u0003 !\"B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003JK\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\r¨\u0006#"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickTermsAndConditions;", "", "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "otherScreenTitle", "ontarioLegalItems", "", "Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickTermsAndConditions$LegalItem;", "otherLegalItems", "agreementCta", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/List;Ljava/util/List;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getOtherScreenTitle", "getOntarioLegalItems", "()Ljava/util/List;", "getOtherLegalItems", "getAgreementCta", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "LegalItem", "Analytics", "AnalyticsData", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionPamOneClickTermsAndConditions {
    public static final int $stable = 8;

    @NotNull
    private final TextWithAccessibility agreementCta;

    @Nullable
    private final List<LegalItem> ontarioLegalItems;

    @Nullable
    private final List<LegalItem> otherLegalItems;

    @NotNull
    private final TextWithAccessibility otherScreenTitle;

    @NotNull
    private final TextWithAccessibility screenTitle;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickTermsAndConditions$Analytics;", "", "action", "", "data", "Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickTermsAndConditions$AnalyticsData;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickTermsAndConditions$AnalyticsData;)V", "getAction", "()Ljava/lang/String;", "getData", "()Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickTermsAndConditions$AnalyticsData;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Analytics {
        public static final int $stable = 0;

        @Nullable
        private final String action;

        @NotNull
        private final AnalyticsData data;

        public Analytics(@Nullable String str, @NotNull AnalyticsData analyticsData) {
            Intrinsics.checkNotNullParameter(analyticsData, "data");
            this.action = str;
            this.data = analyticsData;
        }

        public static /* synthetic */ Analytics copy$default(Analytics analytics, String str, AnalyticsData analyticsData, int i, Object obj) {
            if ((i & 1) != 0) {
                str = analytics.action;
            }
            if ((i & 2) != 0) {
                analyticsData = analytics.data;
            }
            return analytics.copy(str, analyticsData);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAction() {
            return this.action;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final AnalyticsData getData() {
            return this.data;
        }

        @NotNull
        public final Analytics copy(@Nullable String action, @NotNull AnalyticsData data) {
            Intrinsics.checkNotNullParameter(data, "data");
            return new Analytics(action, data);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Analytics)) {
                return false;
            }
            Analytics analytics = (Analytics) other;
            return Intrinsics.areEqual(this.action, analytics.action) && Intrinsics.areEqual(this.data, analytics.data);
        }

        @Nullable
        public final String getAction() {
            return this.action;
        }

        @NotNull
        public final AnalyticsData getData() {
            return this.data;
        }

        public int hashCode() {
            String str = this.action;
            return ((str == null ? 0 : str.hashCode()) * 31) + this.data.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics(action=" + this.action + ", data=" + this.data + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickTermsAndConditions$AnalyticsData;", "", "assetId", "", "contentId", "linkCategory", "linkType", "pageDetailName", "templateType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAssetId", "()Ljava/lang/String;", "getContentId", "getLinkCategory", "getLinkType", "getPageDetailName", "getTemplateType", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class AnalyticsData {
        public static final int $stable = 0;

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

        public AnalyticsData(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6) {
            this.assetId = str;
            this.contentId = str2;
            this.linkCategory = str3;
            this.linkType = str4;
            this.pageDetailName = str5;
            this.templateType = str6;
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
        public final AnalyticsData copy(@Nullable String assetId, @Nullable String contentId, @Nullable String linkCategory, @Nullable String linkType, @Nullable String pageDetailName, @Nullable String templateType) {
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
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickTermsAndConditions$LegalItem;", "", "heading", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "paragraph", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getHeading", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getParagraph", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class LegalItem {
        public static final int $stable = 8;

        @Nullable
        private final TextWithAccessibility heading;

        @Nullable
        private final TextWithAccessibility paragraph;

        public LegalItem(@Nullable TextWithAccessibility textWithAccessibility, @Nullable TextWithAccessibility textWithAccessibility2) {
            this.heading = textWithAccessibility;
            this.paragraph = textWithAccessibility2;
        }

        public static /* synthetic */ LegalItem copy$default(LegalItem legalItem, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = legalItem.heading;
            }
            if ((i & 2) != 0) {
                textWithAccessibility2 = legalItem.paragraph;
            }
            return legalItem.copy(textWithAccessibility, textWithAccessibility2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getHeading() {
            return this.heading;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getParagraph() {
            return this.paragraph;
        }

        @NotNull
        public final LegalItem copy(@Nullable TextWithAccessibility heading, @Nullable TextWithAccessibility paragraph) {
            return new LegalItem(heading, paragraph);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LegalItem)) {
                return false;
            }
            LegalItem legalItem = (LegalItem) other;
            return Intrinsics.areEqual(this.heading, legalItem.heading) && Intrinsics.areEqual(this.paragraph, legalItem.paragraph);
        }

        @Nullable
        public final TextWithAccessibility getHeading() {
            return this.heading;
        }

        @Nullable
        public final TextWithAccessibility getParagraph() {
            return this.paragraph;
        }

        public int hashCode() {
            TextWithAccessibility textWithAccessibility = this.heading;
            int iHashCode = (textWithAccessibility == null ? 0 : textWithAccessibility.hashCode()) * 31;
            TextWithAccessibility textWithAccessibility2 = this.paragraph;
            return iHashCode + (textWithAccessibility2 != null ? textWithAccessibility2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "LegalItem(heading=" + this.heading + ", paragraph=" + this.paragraph + ")";
        }
    }

    public OrionPamOneClickTermsAndConditions(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @Nullable List<LegalItem> list, @Nullable List<LegalItem> list2, @NotNull TextWithAccessibility textWithAccessibility3) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "otherScreenTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "agreementCta");
        this.screenTitle = textWithAccessibility;
        this.otherScreenTitle = textWithAccessibility2;
        this.ontarioLegalItems = list;
        this.otherLegalItems = list2;
        this.agreementCta = textWithAccessibility3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionPamOneClickTermsAndConditions copy$default(OrionPamOneClickTermsAndConditions orionPamOneClickTermsAndConditions, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, List list, List list2, TextWithAccessibility textWithAccessibility3, int i, Object obj) {
        if ((i & 1) != 0) {
            textWithAccessibility = orionPamOneClickTermsAndConditions.screenTitle;
        }
        if ((i & 2) != 0) {
            textWithAccessibility2 = orionPamOneClickTermsAndConditions.otherScreenTitle;
        }
        if ((i & 4) != 0) {
            list = orionPamOneClickTermsAndConditions.ontarioLegalItems;
        }
        if ((i & 8) != 0) {
            list2 = orionPamOneClickTermsAndConditions.otherLegalItems;
        }
        if ((i & 16) != 0) {
            textWithAccessibility3 = orionPamOneClickTermsAndConditions.agreementCta;
        }
        TextWithAccessibility textWithAccessibility4 = textWithAccessibility3;
        List list3 = list;
        return orionPamOneClickTermsAndConditions.copy(textWithAccessibility, textWithAccessibility2, list3, list2, textWithAccessibility4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getScreenTitle() {
        return this.screenTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextWithAccessibility getOtherScreenTitle() {
        return this.otherScreenTitle;
    }

    @Nullable
    public final List<LegalItem> component3() {
        return this.ontarioLegalItems;
    }

    @Nullable
    public final List<LegalItem> component4() {
        return this.otherLegalItems;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final TextWithAccessibility getAgreementCta() {
        return this.agreementCta;
    }

    @NotNull
    public final OrionPamOneClickTermsAndConditions copy(@NotNull TextWithAccessibility screenTitle, @NotNull TextWithAccessibility otherScreenTitle, @Nullable List<LegalItem> ontarioLegalItems, @Nullable List<LegalItem> otherLegalItems, @NotNull TextWithAccessibility agreementCta) {
        Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
        Intrinsics.checkNotNullParameter(otherScreenTitle, "otherScreenTitle");
        Intrinsics.checkNotNullParameter(agreementCta, "agreementCta");
        return new OrionPamOneClickTermsAndConditions(screenTitle, otherScreenTitle, ontarioLegalItems, otherLegalItems, agreementCta);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionPamOneClickTermsAndConditions)) {
            return false;
        }
        OrionPamOneClickTermsAndConditions orionPamOneClickTermsAndConditions = (OrionPamOneClickTermsAndConditions) other;
        return Intrinsics.areEqual(this.screenTitle, orionPamOneClickTermsAndConditions.screenTitle) && Intrinsics.areEqual(this.otherScreenTitle, orionPamOneClickTermsAndConditions.otherScreenTitle) && Intrinsics.areEqual(this.ontarioLegalItems, orionPamOneClickTermsAndConditions.ontarioLegalItems) && Intrinsics.areEqual(this.otherLegalItems, orionPamOneClickTermsAndConditions.otherLegalItems) && Intrinsics.areEqual(this.agreementCta, orionPamOneClickTermsAndConditions.agreementCta);
    }

    @NotNull
    public final TextWithAccessibility getAgreementCta() {
        return this.agreementCta;
    }

    @Nullable
    public final List<LegalItem> getOntarioLegalItems() {
        return this.ontarioLegalItems;
    }

    @Nullable
    public final List<LegalItem> getOtherLegalItems() {
        return this.otherLegalItems;
    }

    @NotNull
    public final TextWithAccessibility getOtherScreenTitle() {
        return this.otherScreenTitle;
    }

    @NotNull
    public final TextWithAccessibility getScreenTitle() {
        return this.screenTitle;
    }

    public int hashCode() {
        int iHashCode = ((this.screenTitle.hashCode() * 31) + this.otherScreenTitle.hashCode()) * 31;
        List<LegalItem> list = this.ontarioLegalItems;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<LegalItem> list2 = this.otherLegalItems;
        return ((iHashCode2 + (list2 != null ? list2.hashCode() : 0)) * 31) + this.agreementCta.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionPamOneClickTermsAndConditions(screenTitle=" + this.screenTitle + ", otherScreenTitle=" + this.otherScreenTitle + ", ontarioLegalItems=" + this.ontarioLegalItems + ", otherLegalItems=" + this.otherLegalItems + ", agreementCta=" + this.agreementCta + ")";
    }
}

package com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content;

import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001eB9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003JE\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieEligibleExperiencesV2RawContent;", "", "title", "", "titleAccessibility", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "descriptionAccessibility", "error", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieEligibleExperiencesV2RawContent$OrionUnableToDisplayExperiencesRawContent;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieEligibleExperiencesV2RawContent$OrionUnableToDisplayExperiencesRawContent;)V", "getTitle", "()Ljava/lang/String;", "getTitleAccessibility", "getDescription", "getDescriptionAccessibility", "getError", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieEligibleExperiencesV2RawContent$OrionUnableToDisplayExperiencesRawContent;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "OrionUnableToDisplayExperiencesRawContent", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionGenieEligibleExperiencesV2RawContent {

    @Nullable
    private final String description;

    @Nullable
    private final String descriptionAccessibility;

    @Nullable
    private final OrionUnableToDisplayExperiencesRawContent error;

    @Nullable
    private final String title;

    @Nullable
    private final String titleAccessibility;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003Ji\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006%"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieEligibleExperiencesV2RawContent$OrionUnableToDisplayExperiencesRawContent;", "", "title", "", "titleAccessibility", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "descriptionAccessibility", "primaryCTA", "primaryCTAAccessibility", "secondaryCTA", "secondaryCTAAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getTitleAccessibility", "getDescription", "getDescriptionAccessibility", "getPrimaryCTA", "getPrimaryCTAAccessibility", "getSecondaryCTA", "getSecondaryCTAAccessibility", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionUnableToDisplayExperiencesRawContent {

        @Nullable
        private final String description;

        @Nullable
        private final String descriptionAccessibility;

        @Nullable
        private final String primaryCTA;

        @Nullable
        private final String primaryCTAAccessibility;

        @Nullable
        private final String secondaryCTA;

        @Nullable
        private final String secondaryCTAAccessibility;

        @Nullable
        private final String title;

        @Nullable
        private final String titleAccessibility;

        public OrionUnableToDisplayExperiencesRawContent(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8) {
            this.title = str;
            this.titleAccessibility = str2;
            this.description = str3;
            this.descriptionAccessibility = str4;
            this.primaryCTA = str5;
            this.primaryCTAAccessibility = str6;
            this.secondaryCTA = str7;
            this.secondaryCTAAccessibility = str8;
        }

        public static /* synthetic */ OrionUnableToDisplayExperiencesRawContent copy$default(OrionUnableToDisplayExperiencesRawContent orionUnableToDisplayExperiencesRawContent, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, Object obj) {
            if ((i & 1) != 0) {
                str = orionUnableToDisplayExperiencesRawContent.title;
            }
            if ((i & 2) != 0) {
                str2 = orionUnableToDisplayExperiencesRawContent.titleAccessibility;
            }
            if ((i & 4) != 0) {
                str3 = orionUnableToDisplayExperiencesRawContent.description;
            }
            if ((i & 8) != 0) {
                str4 = orionUnableToDisplayExperiencesRawContent.descriptionAccessibility;
            }
            if ((i & 16) != 0) {
                str5 = orionUnableToDisplayExperiencesRawContent.primaryCTA;
            }
            if ((i & 32) != 0) {
                str6 = orionUnableToDisplayExperiencesRawContent.primaryCTAAccessibility;
            }
            if ((i & 64) != 0) {
                str7 = orionUnableToDisplayExperiencesRawContent.secondaryCTA;
            }
            if ((i & Gestures.TYPE_LONG_PRESS) != 0) {
                str8 = orionUnableToDisplayExperiencesRawContent.secondaryCTAAccessibility;
            }
            String str9 = str7;
            String str10 = str8;
            String str11 = str5;
            String str12 = str6;
            return orionUnableToDisplayExperiencesRawContent.copy(str, str2, str3, str4, str11, str12, str9, str10);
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
        public final String getPrimaryCTA() {
            return this.primaryCTA;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getPrimaryCTAAccessibility() {
            return this.primaryCTAAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getSecondaryCTA() {
            return this.secondaryCTA;
        }

        @Nullable
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getSecondaryCTAAccessibility() {
            return this.secondaryCTAAccessibility;
        }

        @NotNull
        public final OrionUnableToDisplayExperiencesRawContent copy(@Nullable String title, @Nullable String titleAccessibility, @Nullable String description, @Nullable String descriptionAccessibility, @Nullable String primaryCTA, @Nullable String primaryCTAAccessibility, @Nullable String secondaryCTA, @Nullable String secondaryCTAAccessibility) {
            return new OrionUnableToDisplayExperiencesRawContent(title, titleAccessibility, description, descriptionAccessibility, primaryCTA, primaryCTAAccessibility, secondaryCTA, secondaryCTAAccessibility);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionUnableToDisplayExperiencesRawContent)) {
                return false;
            }
            OrionUnableToDisplayExperiencesRawContent orionUnableToDisplayExperiencesRawContent = (OrionUnableToDisplayExperiencesRawContent) other;
            return Intrinsics.areEqual(this.title, orionUnableToDisplayExperiencesRawContent.title) && Intrinsics.areEqual(this.titleAccessibility, orionUnableToDisplayExperiencesRawContent.titleAccessibility) && Intrinsics.areEqual(this.description, orionUnableToDisplayExperiencesRawContent.description) && Intrinsics.areEqual(this.descriptionAccessibility, orionUnableToDisplayExperiencesRawContent.descriptionAccessibility) && Intrinsics.areEqual(this.primaryCTA, orionUnableToDisplayExperiencesRawContent.primaryCTA) && Intrinsics.areEqual(this.primaryCTAAccessibility, orionUnableToDisplayExperiencesRawContent.primaryCTAAccessibility) && Intrinsics.areEqual(this.secondaryCTA, orionUnableToDisplayExperiencesRawContent.secondaryCTA) && Intrinsics.areEqual(this.secondaryCTAAccessibility, orionUnableToDisplayExperiencesRawContent.secondaryCTAAccessibility);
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
        public final String getPrimaryCTA() {
            return this.primaryCTA;
        }

        @Nullable
        public final String getPrimaryCTAAccessibility() {
            return this.primaryCTAAccessibility;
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
            String str5 = this.primaryCTA;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.primaryCTAAccessibility;
            int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.secondaryCTA;
            int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
            String str8 = this.secondaryCTAAccessibility;
            return iHashCode7 + (str8 != null ? str8.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OrionUnableToDisplayExperiencesRawContent(title=" + this.title + ", titleAccessibility=" + this.titleAccessibility + ", description=" + this.description + ", descriptionAccessibility=" + this.descriptionAccessibility + ", primaryCTA=" + this.primaryCTA + ", primaryCTAAccessibility=" + this.primaryCTAAccessibility + ", secondaryCTA=" + this.secondaryCTA + ", secondaryCTAAccessibility=" + this.secondaryCTAAccessibility + ")";
        }
    }

    public OrionGenieEligibleExperiencesV2RawContent(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable OrionUnableToDisplayExperiencesRawContent orionUnableToDisplayExperiencesRawContent) {
        this.title = str;
        this.titleAccessibility = str2;
        this.description = str3;
        this.descriptionAccessibility = str4;
        this.error = orionUnableToDisplayExperiencesRawContent;
    }

    public static /* synthetic */ OrionGenieEligibleExperiencesV2RawContent copy$default(OrionGenieEligibleExperiencesV2RawContent orionGenieEligibleExperiencesV2RawContent, String str, String str2, String str3, String str4, OrionUnableToDisplayExperiencesRawContent orionUnableToDisplayExperiencesRawContent, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionGenieEligibleExperiencesV2RawContent.title;
        }
        if ((i & 2) != 0) {
            str2 = orionGenieEligibleExperiencesV2RawContent.titleAccessibility;
        }
        if ((i & 4) != 0) {
            str3 = orionGenieEligibleExperiencesV2RawContent.description;
        }
        if ((i & 8) != 0) {
            str4 = orionGenieEligibleExperiencesV2RawContent.descriptionAccessibility;
        }
        if ((i & 16) != 0) {
            orionUnableToDisplayExperiencesRawContent = orionGenieEligibleExperiencesV2RawContent.error;
        }
        OrionUnableToDisplayExperiencesRawContent orionUnableToDisplayExperiencesRawContent2 = orionUnableToDisplayExperiencesRawContent;
        String str5 = str3;
        return orionGenieEligibleExperiencesV2RawContent.copy(str, str2, str5, str4, orionUnableToDisplayExperiencesRawContent2);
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
    public final OrionUnableToDisplayExperiencesRawContent getError() {
        return this.error;
    }

    @NotNull
    public final OrionGenieEligibleExperiencesV2RawContent copy(@Nullable String title, @Nullable String titleAccessibility, @Nullable String description, @Nullable String descriptionAccessibility, @Nullable OrionUnableToDisplayExperiencesRawContent error) {
        return new OrionGenieEligibleExperiencesV2RawContent(title, titleAccessibility, description, descriptionAccessibility, error);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionGenieEligibleExperiencesV2RawContent)) {
            return false;
        }
        OrionGenieEligibleExperiencesV2RawContent orionGenieEligibleExperiencesV2RawContent = (OrionGenieEligibleExperiencesV2RawContent) other;
        return Intrinsics.areEqual(this.title, orionGenieEligibleExperiencesV2RawContent.title) && Intrinsics.areEqual(this.titleAccessibility, orionGenieEligibleExperiencesV2RawContent.titleAccessibility) && Intrinsics.areEqual(this.description, orionGenieEligibleExperiencesV2RawContent.description) && Intrinsics.areEqual(this.descriptionAccessibility, orionGenieEligibleExperiencesV2RawContent.descriptionAccessibility) && Intrinsics.areEqual(this.error, orionGenieEligibleExperiencesV2RawContent.error);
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
    public final OrionUnableToDisplayExperiencesRawContent getError() {
        return this.error;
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
        OrionUnableToDisplayExperiencesRawContent orionUnableToDisplayExperiencesRawContent = this.error;
        return iHashCode4 + (orionUnableToDisplayExperiencesRawContent != null ? orionUnableToDisplayExperiencesRawContent.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OrionGenieEligibleExperiencesV2RawContent(title=" + this.title + ", titleAccessibility=" + this.titleAccessibility + ", description=" + this.description + ", descriptionAccessibility=" + this.descriptionAccessibility + ", error=" + this.error + ")";
    }
}

package com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content;

import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionImportantDetailsRawContent;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001>B\u009d\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0013HÆ\u0003J½\u0001\u00107\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÆ\u0001J\u0013\u00108\u001a\u0002092\b\u0010:\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010;\u001a\u00020<HÖ\u0001J\t\u0010=\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0017R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0017R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0017R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0017R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0017R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0017R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'¨\u0006?"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieParkSelectV2RawContent;", "", "screenTitle", "", "screenTitleAccessibility", "selectAParkHeading", "selectAParkHeadingAccessibility", "multipleParks", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieParkSelectV2RawContent$OrionGenieMultipleParksRawContent;", "parkOptionAccessibility", "legalDisclaimer", "legalDisclaimerAccessibility", "continueBtnCta", "continueBtnCtaAccessibility", "unavailableSectionHeading", "unavailableSectionHeadingAccessibility", "perGuest", "perGuestAccessibility", "seeExperiences", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionImportantDetailsRawContent;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieParkSelectV2RawContent$OrionGenieMultipleParksRawContent;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionImportantDetailsRawContent;)V", "getScreenTitle", "()Ljava/lang/String;", "getScreenTitleAccessibility", "getSelectAParkHeading", "getSelectAParkHeadingAccessibility", "getMultipleParks", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieParkSelectV2RawContent$OrionGenieMultipleParksRawContent;", "getParkOptionAccessibility", "getLegalDisclaimer", "getLegalDisclaimerAccessibility", "getContinueBtnCta", "getContinueBtnCtaAccessibility", "getUnavailableSectionHeading", "getUnavailableSectionHeadingAccessibility", "getPerGuest", "getPerGuestAccessibility", "getSeeExperiences", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionImportantDetailsRawContent;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "equals", "", "other", "hashCode", "", "toString", "OrionGenieMultipleParksRawContent", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionGenieParkSelectV2RawContent {

    @Nullable
    private final String continueBtnCta;

    @Nullable
    private final String continueBtnCtaAccessibility;

    @Nullable
    private final String legalDisclaimer;

    @Nullable
    private final String legalDisclaimerAccessibility;

    @Nullable
    private final OrionGenieMultipleParksRawContent multipleParks;

    @Nullable
    private final String parkOptionAccessibility;

    @Nullable
    private final String perGuest;

    @Nullable
    private final String perGuestAccessibility;

    @Nullable
    private final String screenTitle;

    @Nullable
    private final String screenTitleAccessibility;

    @Nullable
    private final OrionImportantDetailsRawContent seeExperiences;

    @Nullable
    private final String selectAParkHeading;

    @Nullable
    private final String selectAParkHeadingAccessibility;

    @Nullable
    private final String unavailableSectionHeading;

    @Nullable
    private final String unavailableSectionHeadingAccessibility;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieParkSelectV2RawContent$OrionGenieMultipleParksRawContent;", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "", "textAccessibility", "assetId", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "descriptionAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "getTextAccessibility", "getAssetId", "getDescription", "getDescriptionAccessibility", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionGenieMultipleParksRawContent {

        @Nullable
        private final String assetId;

        @Nullable
        private final String description;

        @Nullable
        private final String descriptionAccessibility;

        @Nullable
        private final String text;

        @Nullable
        private final String textAccessibility;

        public OrionGenieMultipleParksRawContent(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
            this.text = str;
            this.textAccessibility = str2;
            this.assetId = str3;
            this.description = str4;
            this.descriptionAccessibility = str5;
        }

        public static /* synthetic */ OrionGenieMultipleParksRawContent copy$default(OrionGenieMultipleParksRawContent orionGenieMultipleParksRawContent, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = orionGenieMultipleParksRawContent.text;
            }
            if ((i & 2) != 0) {
                str2 = orionGenieMultipleParksRawContent.textAccessibility;
            }
            if ((i & 4) != 0) {
                str3 = orionGenieMultipleParksRawContent.assetId;
            }
            if ((i & 8) != 0) {
                str4 = orionGenieMultipleParksRawContent.description;
            }
            if ((i & 16) != 0) {
                str5 = orionGenieMultipleParksRawContent.descriptionAccessibility;
            }
            String str6 = str5;
            String str7 = str3;
            return orionGenieMultipleParksRawContent.copy(str, str2, str7, str4, str6);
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

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getDescriptionAccessibility() {
            return this.descriptionAccessibility;
        }

        @NotNull
        public final OrionGenieMultipleParksRawContent copy(@Nullable String text, @Nullable String textAccessibility, @Nullable String assetId, @Nullable String description, @Nullable String descriptionAccessibility) {
            return new OrionGenieMultipleParksRawContent(text, textAccessibility, assetId, description, descriptionAccessibility);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionGenieMultipleParksRawContent)) {
                return false;
            }
            OrionGenieMultipleParksRawContent orionGenieMultipleParksRawContent = (OrionGenieMultipleParksRawContent) other;
            return Intrinsics.areEqual(this.text, orionGenieMultipleParksRawContent.text) && Intrinsics.areEqual(this.textAccessibility, orionGenieMultipleParksRawContent.textAccessibility) && Intrinsics.areEqual(this.assetId, orionGenieMultipleParksRawContent.assetId) && Intrinsics.areEqual(this.description, orionGenieMultipleParksRawContent.description) && Intrinsics.areEqual(this.descriptionAccessibility, orionGenieMultipleParksRawContent.descriptionAccessibility);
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
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.description;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.descriptionAccessibility;
            return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OrionGenieMultipleParksRawContent(text=" + this.text + ", textAccessibility=" + this.textAccessibility + ", assetId=" + this.assetId + ", description=" + this.description + ", descriptionAccessibility=" + this.descriptionAccessibility + ")";
        }
    }

    public OrionGenieParkSelectV2RawContent(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable OrionGenieMultipleParksRawContent orionGenieMultipleParksRawContent, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable OrionImportantDetailsRawContent orionImportantDetailsRawContent) {
        this.screenTitle = str;
        this.screenTitleAccessibility = str2;
        this.selectAParkHeading = str3;
        this.selectAParkHeadingAccessibility = str4;
        this.multipleParks = orionGenieMultipleParksRawContent;
        this.parkOptionAccessibility = str5;
        this.legalDisclaimer = str6;
        this.legalDisclaimerAccessibility = str7;
        this.continueBtnCta = str8;
        this.continueBtnCtaAccessibility = str9;
        this.unavailableSectionHeading = str10;
        this.unavailableSectionHeadingAccessibility = str11;
        this.perGuest = str12;
        this.perGuestAccessibility = str13;
        this.seeExperiences = orionImportantDetailsRawContent;
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getScreenTitle() {
        return this.screenTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getContinueBtnCtaAccessibility() {
        return this.continueBtnCtaAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getUnavailableSectionHeading() {
        return this.unavailableSectionHeading;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getUnavailableSectionHeadingAccessibility() {
        return this.unavailableSectionHeadingAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getPerGuest() {
        return this.perGuest;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getPerGuestAccessibility() {
        return this.perGuestAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final OrionImportantDetailsRawContent getSeeExperiences() {
        return this.seeExperiences;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getScreenTitleAccessibility() {
        return this.screenTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSelectAParkHeading() {
        return this.selectAParkHeading;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSelectAParkHeadingAccessibility() {
        return this.selectAParkHeadingAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final OrionGenieMultipleParksRawContent getMultipleParks() {
        return this.multipleParks;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getParkOptionAccessibility() {
        return this.parkOptionAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getLegalDisclaimer() {
        return this.legalDisclaimer;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getLegalDisclaimerAccessibility() {
        return this.legalDisclaimerAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getContinueBtnCta() {
        return this.continueBtnCta;
    }

    @NotNull
    public final OrionGenieParkSelectV2RawContent copy(@Nullable String screenTitle, @Nullable String screenTitleAccessibility, @Nullable String selectAParkHeading, @Nullable String selectAParkHeadingAccessibility, @Nullable OrionGenieMultipleParksRawContent multipleParks, @Nullable String parkOptionAccessibility, @Nullable String legalDisclaimer, @Nullable String legalDisclaimerAccessibility, @Nullable String continueBtnCta, @Nullable String continueBtnCtaAccessibility, @Nullable String unavailableSectionHeading, @Nullable String unavailableSectionHeadingAccessibility, @Nullable String perGuest, @Nullable String perGuestAccessibility, @Nullable OrionImportantDetailsRawContent seeExperiences) {
        return new OrionGenieParkSelectV2RawContent(screenTitle, screenTitleAccessibility, selectAParkHeading, selectAParkHeadingAccessibility, multipleParks, parkOptionAccessibility, legalDisclaimer, legalDisclaimerAccessibility, continueBtnCta, continueBtnCtaAccessibility, unavailableSectionHeading, unavailableSectionHeadingAccessibility, perGuest, perGuestAccessibility, seeExperiences);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionGenieParkSelectV2RawContent)) {
            return false;
        }
        OrionGenieParkSelectV2RawContent orionGenieParkSelectV2RawContent = (OrionGenieParkSelectV2RawContent) other;
        return Intrinsics.areEqual(this.screenTitle, orionGenieParkSelectV2RawContent.screenTitle) && Intrinsics.areEqual(this.screenTitleAccessibility, orionGenieParkSelectV2RawContent.screenTitleAccessibility) && Intrinsics.areEqual(this.selectAParkHeading, orionGenieParkSelectV2RawContent.selectAParkHeading) && Intrinsics.areEqual(this.selectAParkHeadingAccessibility, orionGenieParkSelectV2RawContent.selectAParkHeadingAccessibility) && Intrinsics.areEqual(this.multipleParks, orionGenieParkSelectV2RawContent.multipleParks) && Intrinsics.areEqual(this.parkOptionAccessibility, orionGenieParkSelectV2RawContent.parkOptionAccessibility) && Intrinsics.areEqual(this.legalDisclaimer, orionGenieParkSelectV2RawContent.legalDisclaimer) && Intrinsics.areEqual(this.legalDisclaimerAccessibility, orionGenieParkSelectV2RawContent.legalDisclaimerAccessibility) && Intrinsics.areEqual(this.continueBtnCta, orionGenieParkSelectV2RawContent.continueBtnCta) && Intrinsics.areEqual(this.continueBtnCtaAccessibility, orionGenieParkSelectV2RawContent.continueBtnCtaAccessibility) && Intrinsics.areEqual(this.unavailableSectionHeading, orionGenieParkSelectV2RawContent.unavailableSectionHeading) && Intrinsics.areEqual(this.unavailableSectionHeadingAccessibility, orionGenieParkSelectV2RawContent.unavailableSectionHeadingAccessibility) && Intrinsics.areEqual(this.perGuest, orionGenieParkSelectV2RawContent.perGuest) && Intrinsics.areEqual(this.perGuestAccessibility, orionGenieParkSelectV2RawContent.perGuestAccessibility) && Intrinsics.areEqual(this.seeExperiences, orionGenieParkSelectV2RawContent.seeExperiences);
    }

    @Nullable
    public final String getContinueBtnCta() {
        return this.continueBtnCta;
    }

    @Nullable
    public final String getContinueBtnCtaAccessibility() {
        return this.continueBtnCtaAccessibility;
    }

    @Nullable
    public final String getLegalDisclaimer() {
        return this.legalDisclaimer;
    }

    @Nullable
    public final String getLegalDisclaimerAccessibility() {
        return this.legalDisclaimerAccessibility;
    }

    @Nullable
    public final OrionGenieMultipleParksRawContent getMultipleParks() {
        return this.multipleParks;
    }

    @Nullable
    public final String getParkOptionAccessibility() {
        return this.parkOptionAccessibility;
    }

    @Nullable
    public final String getPerGuest() {
        return this.perGuest;
    }

    @Nullable
    public final String getPerGuestAccessibility() {
        return this.perGuestAccessibility;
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
    public final OrionImportantDetailsRawContent getSeeExperiences() {
        return this.seeExperiences;
    }

    @Nullable
    public final String getSelectAParkHeading() {
        return this.selectAParkHeading;
    }

    @Nullable
    public final String getSelectAParkHeadingAccessibility() {
        return this.selectAParkHeadingAccessibility;
    }

    @Nullable
    public final String getUnavailableSectionHeading() {
        return this.unavailableSectionHeading;
    }

    @Nullable
    public final String getUnavailableSectionHeadingAccessibility() {
        return this.unavailableSectionHeadingAccessibility;
    }

    public int hashCode() {
        String str = this.screenTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.screenTitleAccessibility;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.selectAParkHeading;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.selectAParkHeadingAccessibility;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        OrionGenieMultipleParksRawContent orionGenieMultipleParksRawContent = this.multipleParks;
        int iHashCode5 = (iHashCode4 + (orionGenieMultipleParksRawContent == null ? 0 : orionGenieMultipleParksRawContent.hashCode())) * 31;
        String str5 = this.parkOptionAccessibility;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.legalDisclaimer;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.legalDisclaimerAccessibility;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.continueBtnCta;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.continueBtnCtaAccessibility;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.unavailableSectionHeading;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.unavailableSectionHeadingAccessibility;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.perGuest;
        int iHashCode13 = (iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.perGuestAccessibility;
        int iHashCode14 = (iHashCode13 + (str13 == null ? 0 : str13.hashCode())) * 31;
        OrionImportantDetailsRawContent orionImportantDetailsRawContent = this.seeExperiences;
        return iHashCode14 + (orionImportantDetailsRawContent != null ? orionImportantDetailsRawContent.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OrionGenieParkSelectV2RawContent(screenTitle=" + this.screenTitle + ", screenTitleAccessibility=" + this.screenTitleAccessibility + ", selectAParkHeading=" + this.selectAParkHeading + ", selectAParkHeadingAccessibility=" + this.selectAParkHeadingAccessibility + ", multipleParks=" + this.multipleParks + ", parkOptionAccessibility=" + this.parkOptionAccessibility + ", legalDisclaimer=" + this.legalDisclaimer + ", legalDisclaimerAccessibility=" + this.legalDisclaimerAccessibility + ", continueBtnCta=" + this.continueBtnCta + ", continueBtnCtaAccessibility=" + this.continueBtnCtaAccessibility + ", unavailableSectionHeading=" + this.unavailableSectionHeading + ", unavailableSectionHeadingAccessibility=" + this.unavailableSectionHeadingAccessibility + ", perGuest=" + this.perGuest + ", perGuestAccessibility=" + this.perGuestAccessibility + ", seeExperiences=" + this.seeExperiences + ")";
    }
}

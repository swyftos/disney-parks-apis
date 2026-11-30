package com.disney.wdpro.ma.orion.cms.dynamicdata.mods.flex.confirm;

import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionImportantDetailsLink;
import com.disney.wdpro.ma.orion.cms.dynamicdata.intro.OrionIntroScreenContent;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u0000 62\u00020\u0001:\u000256BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u000e\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0007J\u0010\u0010 \u001a\u00020\u00072\b\u0010!\u001a\u0004\u0018\u00010\"J\u000e\u0010#\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u0007J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0007HÆ\u0003J\t\u0010)\u001a\u00020\tHÆ\u0003J\t\u0010*\u001a\u00020\u000bHÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003Jc\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u0003HÆ\u0001J\u0013\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00102\u001a\u000203HÖ\u0001J\t\u00104\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0012¨\u00067"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/confirm/OrionFlexModsSelectionConfirmedScreenContent;", "", "bookAnotherMessage", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "congratulationsMessage", "continueCta", "heightRequirementAccessibility", "", "heroAsset", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/intro/OrionIntroScreenContent$OrionHeroAsset;", "newEntitlementSection", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/confirm/OrionFlexModsSelectionConfirmedScreenContent$OrionFlexModsSelectionConfirmedNewEntitlementSection;", "partySectionTitle", "redeemWindow", "screenTitle", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/intro/OrionIntroScreenContent$OrionHeroAsset;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/confirm/OrionFlexModsSelectionConfirmedScreenContent$OrionFlexModsSelectionConfirmedNewEntitlementSection;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getBookAnotherMessage", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getCongratulationsMessage", "getContinueCta", "getHeightRequirementAccessibility", "()Ljava/lang/String;", "getHeroAsset", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/intro/OrionIntroScreenContent$OrionHeroAsset;", "getNewEntitlementSection", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/confirm/OrionFlexModsSelectionConfirmedScreenContent$OrionFlexModsSelectionConfirmedNewEntitlementSection;", "getPartySectionTitle", "getRedeemWindow", "getScreenTitle", "getHeightRequirementText", "facilityHeight", "getValidDateText", "date", "Ljava/time/LocalDate;", "getRedeemBetween", "window", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "OrionFlexModsSelectionConfirmedNewEntitlementSection", "Companion", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionFlexModsSelectionConfirmedScreenContent {

    @NotNull
    private static final String HEIGHT_REQUIREMENT_PLACEHOLDER = "{height}";

    @NotNull
    public static final String PARTY_COUNT_PLACEHOLDER = "{partyCount}";

    @NotNull
    private static final String TIME_RANGE_PLACEHOLDER = "{timeRange}";

    @NotNull
    private final TextWithAccessibility bookAnotherMessage;

    @NotNull
    private final TextWithAccessibility congratulationsMessage;

    @NotNull
    private final TextWithAccessibility continueCta;

    @NotNull
    private final String heightRequirementAccessibility;

    @NotNull
    private final OrionIntroScreenContent.OrionHeroAsset heroAsset;

    @NotNull
    private final OrionFlexModsSelectionConfirmedNewEntitlementSection newEntitlementSection;

    @NotNull
    private final TextWithAccessibility partySectionTitle;

    @NotNull
    private final TextWithAccessibility redeemWindow;

    @NotNull
    private final TextWithAccessibility screenTitle;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/confirm/OrionFlexModsSelectionConfirmedScreenContent$OrionFlexModsSelectionConfirmedNewEntitlementSection;", "", "header", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "validDate", "importantDetails", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionImportantDetailsLink;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionImportantDetailsLink;)V", "getHeader", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getDescription", "getValidDate", "getImportantDetails", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionImportantDetailsLink;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionFlexModsSelectionConfirmedNewEntitlementSection {

        @NotNull
        private final TextWithAccessibility description;

        @NotNull
        private final TextWithAccessibility header;

        @NotNull
        private final OrionImportantDetailsLink importantDetails;

        @NotNull
        private final TextWithAccessibility validDate;

        public OrionFlexModsSelectionConfirmedNewEntitlementSection(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull OrionImportantDetailsLink orionImportantDetailsLink) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "header");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE);
            Intrinsics.checkNotNullParameter(textWithAccessibility3, "validDate");
            Intrinsics.checkNotNullParameter(orionImportantDetailsLink, "importantDetails");
            this.header = textWithAccessibility;
            this.description = textWithAccessibility2;
            this.validDate = textWithAccessibility3;
            this.importantDetails = orionImportantDetailsLink;
        }

        public static /* synthetic */ OrionFlexModsSelectionConfirmedNewEntitlementSection copy$default(OrionFlexModsSelectionConfirmedNewEntitlementSection orionFlexModsSelectionConfirmedNewEntitlementSection, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, OrionImportantDetailsLink orionImportantDetailsLink, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = orionFlexModsSelectionConfirmedNewEntitlementSection.header;
            }
            if ((i & 2) != 0) {
                textWithAccessibility2 = orionFlexModsSelectionConfirmedNewEntitlementSection.description;
            }
            if ((i & 4) != 0) {
                textWithAccessibility3 = orionFlexModsSelectionConfirmedNewEntitlementSection.validDate;
            }
            if ((i & 8) != 0) {
                orionImportantDetailsLink = orionFlexModsSelectionConfirmedNewEntitlementSection.importantDetails;
            }
            return orionFlexModsSelectionConfirmedNewEntitlementSection.copy(textWithAccessibility, textWithAccessibility2, textWithAccessibility3, orionImportantDetailsLink);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getHeader() {
            return this.header;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getDescription() {
            return this.description;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final TextWithAccessibility getValidDate() {
            return this.validDate;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final OrionImportantDetailsLink getImportantDetails() {
            return this.importantDetails;
        }

        @NotNull
        public final OrionFlexModsSelectionConfirmedNewEntitlementSection copy(@NotNull TextWithAccessibility header, @NotNull TextWithAccessibility description, @NotNull TextWithAccessibility validDate, @NotNull OrionImportantDetailsLink importantDetails) {
            Intrinsics.checkNotNullParameter(header, "header");
            Intrinsics.checkNotNullParameter(description, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE);
            Intrinsics.checkNotNullParameter(validDate, "validDate");
            Intrinsics.checkNotNullParameter(importantDetails, "importantDetails");
            return new OrionFlexModsSelectionConfirmedNewEntitlementSection(header, description, validDate, importantDetails);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionFlexModsSelectionConfirmedNewEntitlementSection)) {
                return false;
            }
            OrionFlexModsSelectionConfirmedNewEntitlementSection orionFlexModsSelectionConfirmedNewEntitlementSection = (OrionFlexModsSelectionConfirmedNewEntitlementSection) other;
            return Intrinsics.areEqual(this.header, orionFlexModsSelectionConfirmedNewEntitlementSection.header) && Intrinsics.areEqual(this.description, orionFlexModsSelectionConfirmedNewEntitlementSection.description) && Intrinsics.areEqual(this.validDate, orionFlexModsSelectionConfirmedNewEntitlementSection.validDate) && Intrinsics.areEqual(this.importantDetails, orionFlexModsSelectionConfirmedNewEntitlementSection.importantDetails);
        }

        @NotNull
        public final TextWithAccessibility getDescription() {
            return this.description;
        }

        @NotNull
        public final TextWithAccessibility getHeader() {
            return this.header;
        }

        @NotNull
        public final OrionImportantDetailsLink getImportantDetails() {
            return this.importantDetails;
        }

        @NotNull
        public final TextWithAccessibility getValidDate() {
            return this.validDate;
        }

        public int hashCode() {
            return (((((this.header.hashCode() * 31) + this.description.hashCode()) * 31) + this.validDate.hashCode()) * 31) + this.importantDetails.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionFlexModsSelectionConfirmedNewEntitlementSection(header=" + this.header + ", description=" + this.description + ", validDate=" + this.validDate + ", importantDetails=" + this.importantDetails + ")";
        }
    }

    public OrionFlexModsSelectionConfirmedScreenContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull String str, @NotNull OrionIntroScreenContent.OrionHeroAsset orionHeroAsset, @NotNull OrionFlexModsSelectionConfirmedNewEntitlementSection orionFlexModsSelectionConfirmedNewEntitlementSection, @NotNull TextWithAccessibility textWithAccessibility4, @NotNull TextWithAccessibility textWithAccessibility5, @NotNull TextWithAccessibility textWithAccessibility6) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "bookAnotherMessage");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "congratulationsMessage");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "continueCta");
        Intrinsics.checkNotNullParameter(str, "heightRequirementAccessibility");
        Intrinsics.checkNotNullParameter(orionHeroAsset, "heroAsset");
        Intrinsics.checkNotNullParameter(orionFlexModsSelectionConfirmedNewEntitlementSection, "newEntitlementSection");
        Intrinsics.checkNotNullParameter(textWithAccessibility4, "partySectionTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility5, "redeemWindow");
        Intrinsics.checkNotNullParameter(textWithAccessibility6, "screenTitle");
        this.bookAnotherMessage = textWithAccessibility;
        this.congratulationsMessage = textWithAccessibility2;
        this.continueCta = textWithAccessibility3;
        this.heightRequirementAccessibility = str;
        this.heroAsset = orionHeroAsset;
        this.newEntitlementSection = orionFlexModsSelectionConfirmedNewEntitlementSection;
        this.partySectionTitle = textWithAccessibility4;
        this.redeemWindow = textWithAccessibility5;
        this.screenTitle = textWithAccessibility6;
    }

    public static /* synthetic */ OrionFlexModsSelectionConfirmedScreenContent copy$default(OrionFlexModsSelectionConfirmedScreenContent orionFlexModsSelectionConfirmedScreenContent, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, String str, OrionIntroScreenContent.OrionHeroAsset orionHeroAsset, OrionFlexModsSelectionConfirmedNewEntitlementSection orionFlexModsSelectionConfirmedNewEntitlementSection, TextWithAccessibility textWithAccessibility4, TextWithAccessibility textWithAccessibility5, TextWithAccessibility textWithAccessibility6, int i, Object obj) {
        if ((i & 1) != 0) {
            textWithAccessibility = orionFlexModsSelectionConfirmedScreenContent.bookAnotherMessage;
        }
        if ((i & 2) != 0) {
            textWithAccessibility2 = orionFlexModsSelectionConfirmedScreenContent.congratulationsMessage;
        }
        if ((i & 4) != 0) {
            textWithAccessibility3 = orionFlexModsSelectionConfirmedScreenContent.continueCta;
        }
        if ((i & 8) != 0) {
            str = orionFlexModsSelectionConfirmedScreenContent.heightRequirementAccessibility;
        }
        if ((i & 16) != 0) {
            orionHeroAsset = orionFlexModsSelectionConfirmedScreenContent.heroAsset;
        }
        if ((i & 32) != 0) {
            orionFlexModsSelectionConfirmedNewEntitlementSection = orionFlexModsSelectionConfirmedScreenContent.newEntitlementSection;
        }
        if ((i & 64) != 0) {
            textWithAccessibility4 = orionFlexModsSelectionConfirmedScreenContent.partySectionTitle;
        }
        if ((i & Gestures.TYPE_LONG_PRESS) != 0) {
            textWithAccessibility5 = orionFlexModsSelectionConfirmedScreenContent.redeemWindow;
        }
        if ((i & 256) != 0) {
            textWithAccessibility6 = orionFlexModsSelectionConfirmedScreenContent.screenTitle;
        }
        TextWithAccessibility textWithAccessibility7 = textWithAccessibility5;
        TextWithAccessibility textWithAccessibility8 = textWithAccessibility6;
        OrionFlexModsSelectionConfirmedNewEntitlementSection orionFlexModsSelectionConfirmedNewEntitlementSection2 = orionFlexModsSelectionConfirmedNewEntitlementSection;
        TextWithAccessibility textWithAccessibility9 = textWithAccessibility4;
        OrionIntroScreenContent.OrionHeroAsset orionHeroAsset2 = orionHeroAsset;
        TextWithAccessibility textWithAccessibility10 = textWithAccessibility3;
        return orionFlexModsSelectionConfirmedScreenContent.copy(textWithAccessibility, textWithAccessibility2, textWithAccessibility10, str, orionHeroAsset2, orionFlexModsSelectionConfirmedNewEntitlementSection2, textWithAccessibility9, textWithAccessibility7, textWithAccessibility8);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getBookAnotherMessage() {
        return this.bookAnotherMessage;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextWithAccessibility getCongratulationsMessage() {
        return this.congratulationsMessage;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextWithAccessibility getContinueCta() {
        return this.continueCta;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getHeightRequirementAccessibility() {
        return this.heightRequirementAccessibility;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final OrionIntroScreenContent.OrionHeroAsset getHeroAsset() {
        return this.heroAsset;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final OrionFlexModsSelectionConfirmedNewEntitlementSection getNewEntitlementSection() {
        return this.newEntitlementSection;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final TextWithAccessibility getPartySectionTitle() {
        return this.partySectionTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final TextWithAccessibility getRedeemWindow() {
        return this.redeemWindow;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final TextWithAccessibility getScreenTitle() {
        return this.screenTitle;
    }

    @NotNull
    public final OrionFlexModsSelectionConfirmedScreenContent copy(@NotNull TextWithAccessibility bookAnotherMessage, @NotNull TextWithAccessibility congratulationsMessage, @NotNull TextWithAccessibility continueCta, @NotNull String heightRequirementAccessibility, @NotNull OrionIntroScreenContent.OrionHeroAsset heroAsset, @NotNull OrionFlexModsSelectionConfirmedNewEntitlementSection newEntitlementSection, @NotNull TextWithAccessibility partySectionTitle, @NotNull TextWithAccessibility redeemWindow, @NotNull TextWithAccessibility screenTitle) {
        Intrinsics.checkNotNullParameter(bookAnotherMessage, "bookAnotherMessage");
        Intrinsics.checkNotNullParameter(congratulationsMessage, "congratulationsMessage");
        Intrinsics.checkNotNullParameter(continueCta, "continueCta");
        Intrinsics.checkNotNullParameter(heightRequirementAccessibility, "heightRequirementAccessibility");
        Intrinsics.checkNotNullParameter(heroAsset, "heroAsset");
        Intrinsics.checkNotNullParameter(newEntitlementSection, "newEntitlementSection");
        Intrinsics.checkNotNullParameter(partySectionTitle, "partySectionTitle");
        Intrinsics.checkNotNullParameter(redeemWindow, "redeemWindow");
        Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
        return new OrionFlexModsSelectionConfirmedScreenContent(bookAnotherMessage, congratulationsMessage, continueCta, heightRequirementAccessibility, heroAsset, newEntitlementSection, partySectionTitle, redeemWindow, screenTitle);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionFlexModsSelectionConfirmedScreenContent)) {
            return false;
        }
        OrionFlexModsSelectionConfirmedScreenContent orionFlexModsSelectionConfirmedScreenContent = (OrionFlexModsSelectionConfirmedScreenContent) other;
        return Intrinsics.areEqual(this.bookAnotherMessage, orionFlexModsSelectionConfirmedScreenContent.bookAnotherMessage) && Intrinsics.areEqual(this.congratulationsMessage, orionFlexModsSelectionConfirmedScreenContent.congratulationsMessage) && Intrinsics.areEqual(this.continueCta, orionFlexModsSelectionConfirmedScreenContent.continueCta) && Intrinsics.areEqual(this.heightRequirementAccessibility, orionFlexModsSelectionConfirmedScreenContent.heightRequirementAccessibility) && Intrinsics.areEqual(this.heroAsset, orionFlexModsSelectionConfirmedScreenContent.heroAsset) && Intrinsics.areEqual(this.newEntitlementSection, orionFlexModsSelectionConfirmedScreenContent.newEntitlementSection) && Intrinsics.areEqual(this.partySectionTitle, orionFlexModsSelectionConfirmedScreenContent.partySectionTitle) && Intrinsics.areEqual(this.redeemWindow, orionFlexModsSelectionConfirmedScreenContent.redeemWindow) && Intrinsics.areEqual(this.screenTitle, orionFlexModsSelectionConfirmedScreenContent.screenTitle);
    }

    @NotNull
    public final TextWithAccessibility getBookAnotherMessage() {
        return this.bookAnotherMessage;
    }

    @NotNull
    public final TextWithAccessibility getCongratulationsMessage() {
        return this.congratulationsMessage;
    }

    @NotNull
    public final TextWithAccessibility getContinueCta() {
        return this.continueCta;
    }

    @NotNull
    public final String getHeightRequirementAccessibility() {
        return this.heightRequirementAccessibility;
    }

    @NotNull
    public final String getHeightRequirementText(@NotNull String facilityHeight) {
        Intrinsics.checkNotNullParameter(facilityHeight, "facilityHeight");
        return StringsKt.replace$default(this.heightRequirementAccessibility, "{height}", facilityHeight, false, 4, (Object) null);
    }

    @NotNull
    public final OrionIntroScreenContent.OrionHeroAsset getHeroAsset() {
        return this.heroAsset;
    }

    @NotNull
    public final OrionFlexModsSelectionConfirmedNewEntitlementSection getNewEntitlementSection() {
        return this.newEntitlementSection;
    }

    @NotNull
    public final TextWithAccessibility getPartySectionTitle() {
        return this.partySectionTitle;
    }

    @NotNull
    public final String getRedeemBetween(@NotNull String window) {
        Intrinsics.checkNotNullParameter(window, "window");
        return StringsKt.replace$default(this.redeemWindow.getText(), TIME_RANGE_PLACEHOLDER, window, false, 4, (Object) null);
    }

    @NotNull
    public final TextWithAccessibility getRedeemWindow() {
        return this.redeemWindow;
    }

    @NotNull
    public final TextWithAccessibility getScreenTitle() {
        return this.screenTitle;
    }

    @NotNull
    public final String getValidDateText(@Nullable LocalDate date) {
        if (date == null) {
            return "";
        }
        String str = date.format(DateTimeFormatterPatterns.INSTANCE.getLongDatePattern());
        String text = this.newEntitlementSection.getValidDate().getText();
        Intrinsics.checkNotNull(str);
        String strReplace$default = StringsKt.replace$default(text, "{date}", str, false, 4, (Object) null);
        return strReplace$default == null ? "" : strReplace$default;
    }

    public int hashCode() {
        return (((((((((((((((this.bookAnotherMessage.hashCode() * 31) + this.congratulationsMessage.hashCode()) * 31) + this.continueCta.hashCode()) * 31) + this.heightRequirementAccessibility.hashCode()) * 31) + this.heroAsset.hashCode()) * 31) + this.newEntitlementSection.hashCode()) * 31) + this.partySectionTitle.hashCode()) * 31) + this.redeemWindow.hashCode()) * 31) + this.screenTitle.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionFlexModsSelectionConfirmedScreenContent(bookAnotherMessage=" + this.bookAnotherMessage + ", congratulationsMessage=" + this.congratulationsMessage + ", continueCta=" + this.continueCta + ", heightRequirementAccessibility=" + this.heightRequirementAccessibility + ", heroAsset=" + this.heroAsset + ", newEntitlementSection=" + this.newEntitlementSection + ", partySectionTitle=" + this.partySectionTitle + ", redeemWindow=" + this.redeemWindow + ", screenTitle=" + this.screenTitle + ")";
    }
}

package com.disney.wdpro.ma.orion.cms.dynamicdata.confirm;

import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionImportantDetailsLink;
import com.disney.wdpro.ma.orion.cms.dynamicdata.intro.OrionIntroScreenContent;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.looksery.sdk.touch.Gestures;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0007HÆ\u0003J\t\u0010\"\u001a\u00020\tHÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\fHÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003Jc\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u0003HÆ\u0001J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020,HÖ\u0001J\t\u0010-\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0012¨\u0006."}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/confirm/OrionSelectionConfirmed;", "", "bookAnotherMessage", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "congratulationsMessage", "continueCta", "heightRequirementAccessibility", "", "heroAsset", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/intro/OrionIntroScreenContent$OrionHeroAsset;", "partySectionTitle", "importantDetails", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionImportantDetailsLink;", "screenTitle", "geniePlusLightningLaneProductTitle", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/intro/OrionIntroScreenContent$OrionHeroAsset;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionImportantDetailsLink;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getBookAnotherMessage", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getCongratulationsMessage", "getContinueCta", "getHeightRequirementAccessibility", "()Ljava/lang/String;", "getHeroAsset", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/intro/OrionIntroScreenContent$OrionHeroAsset;", "getPartySectionTitle", "getImportantDetails", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionImportantDetailsLink;", "getScreenTitle", "getGeniePlusLightningLaneProductTitle", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionSelectionConfirmed {

    @NotNull
    private final TextWithAccessibility bookAnotherMessage;

    @NotNull
    private final TextWithAccessibility congratulationsMessage;

    @NotNull
    private final TextWithAccessibility continueCta;

    @NotNull
    private final TextWithAccessibility geniePlusLightningLaneProductTitle;

    @NotNull
    private final String heightRequirementAccessibility;

    @NotNull
    private final OrionIntroScreenContent.OrionHeroAsset heroAsset;

    @NotNull
    private final OrionImportantDetailsLink importantDetails;

    @NotNull
    private final TextWithAccessibility partySectionTitle;

    @NotNull
    private final TextWithAccessibility screenTitle;

    public OrionSelectionConfirmed(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull String str, @NotNull OrionIntroScreenContent.OrionHeroAsset orionHeroAsset, @NotNull TextWithAccessibility textWithAccessibility4, @NotNull OrionImportantDetailsLink orionImportantDetailsLink, @NotNull TextWithAccessibility textWithAccessibility5, @NotNull TextWithAccessibility textWithAccessibility6) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "bookAnotherMessage");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "congratulationsMessage");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "continueCta");
        Intrinsics.checkNotNullParameter(str, "heightRequirementAccessibility");
        Intrinsics.checkNotNullParameter(orionHeroAsset, "heroAsset");
        Intrinsics.checkNotNullParameter(textWithAccessibility4, "partySectionTitle");
        Intrinsics.checkNotNullParameter(orionImportantDetailsLink, "importantDetails");
        Intrinsics.checkNotNullParameter(textWithAccessibility5, "screenTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility6, "geniePlusLightningLaneProductTitle");
        this.bookAnotherMessage = textWithAccessibility;
        this.congratulationsMessage = textWithAccessibility2;
        this.continueCta = textWithAccessibility3;
        this.heightRequirementAccessibility = str;
        this.heroAsset = orionHeroAsset;
        this.partySectionTitle = textWithAccessibility4;
        this.importantDetails = orionImportantDetailsLink;
        this.screenTitle = textWithAccessibility5;
        this.geniePlusLightningLaneProductTitle = textWithAccessibility6;
    }

    public static /* synthetic */ OrionSelectionConfirmed copy$default(OrionSelectionConfirmed orionSelectionConfirmed, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, String str, OrionIntroScreenContent.OrionHeroAsset orionHeroAsset, TextWithAccessibility textWithAccessibility4, OrionImportantDetailsLink orionImportantDetailsLink, TextWithAccessibility textWithAccessibility5, TextWithAccessibility textWithAccessibility6, int i, Object obj) {
        if ((i & 1) != 0) {
            textWithAccessibility = orionSelectionConfirmed.bookAnotherMessage;
        }
        if ((i & 2) != 0) {
            textWithAccessibility2 = orionSelectionConfirmed.congratulationsMessage;
        }
        if ((i & 4) != 0) {
            textWithAccessibility3 = orionSelectionConfirmed.continueCta;
        }
        if ((i & 8) != 0) {
            str = orionSelectionConfirmed.heightRequirementAccessibility;
        }
        if ((i & 16) != 0) {
            orionHeroAsset = orionSelectionConfirmed.heroAsset;
        }
        if ((i & 32) != 0) {
            textWithAccessibility4 = orionSelectionConfirmed.partySectionTitle;
        }
        if ((i & 64) != 0) {
            orionImportantDetailsLink = orionSelectionConfirmed.importantDetails;
        }
        if ((i & Gestures.TYPE_LONG_PRESS) != 0) {
            textWithAccessibility5 = orionSelectionConfirmed.screenTitle;
        }
        if ((i & 256) != 0) {
            textWithAccessibility6 = orionSelectionConfirmed.geniePlusLightningLaneProductTitle;
        }
        TextWithAccessibility textWithAccessibility7 = textWithAccessibility5;
        TextWithAccessibility textWithAccessibility8 = textWithAccessibility6;
        TextWithAccessibility textWithAccessibility9 = textWithAccessibility4;
        OrionImportantDetailsLink orionImportantDetailsLink2 = orionImportantDetailsLink;
        OrionIntroScreenContent.OrionHeroAsset orionHeroAsset2 = orionHeroAsset;
        TextWithAccessibility textWithAccessibility10 = textWithAccessibility3;
        return orionSelectionConfirmed.copy(textWithAccessibility, textWithAccessibility2, textWithAccessibility10, str, orionHeroAsset2, textWithAccessibility9, orionImportantDetailsLink2, textWithAccessibility7, textWithAccessibility8);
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
    public final TextWithAccessibility getPartySectionTitle() {
        return this.partySectionTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final OrionImportantDetailsLink getImportantDetails() {
        return this.importantDetails;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final TextWithAccessibility getScreenTitle() {
        return this.screenTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final TextWithAccessibility getGeniePlusLightningLaneProductTitle() {
        return this.geniePlusLightningLaneProductTitle;
    }

    @NotNull
    public final OrionSelectionConfirmed copy(@NotNull TextWithAccessibility bookAnotherMessage, @NotNull TextWithAccessibility congratulationsMessage, @NotNull TextWithAccessibility continueCta, @NotNull String heightRequirementAccessibility, @NotNull OrionIntroScreenContent.OrionHeroAsset heroAsset, @NotNull TextWithAccessibility partySectionTitle, @NotNull OrionImportantDetailsLink importantDetails, @NotNull TextWithAccessibility screenTitle, @NotNull TextWithAccessibility geniePlusLightningLaneProductTitle) {
        Intrinsics.checkNotNullParameter(bookAnotherMessage, "bookAnotherMessage");
        Intrinsics.checkNotNullParameter(congratulationsMessage, "congratulationsMessage");
        Intrinsics.checkNotNullParameter(continueCta, "continueCta");
        Intrinsics.checkNotNullParameter(heightRequirementAccessibility, "heightRequirementAccessibility");
        Intrinsics.checkNotNullParameter(heroAsset, "heroAsset");
        Intrinsics.checkNotNullParameter(partySectionTitle, "partySectionTitle");
        Intrinsics.checkNotNullParameter(importantDetails, "importantDetails");
        Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
        Intrinsics.checkNotNullParameter(geniePlusLightningLaneProductTitle, "geniePlusLightningLaneProductTitle");
        return new OrionSelectionConfirmed(bookAnotherMessage, congratulationsMessage, continueCta, heightRequirementAccessibility, heroAsset, partySectionTitle, importantDetails, screenTitle, geniePlusLightningLaneProductTitle);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionSelectionConfirmed)) {
            return false;
        }
        OrionSelectionConfirmed orionSelectionConfirmed = (OrionSelectionConfirmed) other;
        return Intrinsics.areEqual(this.bookAnotherMessage, orionSelectionConfirmed.bookAnotherMessage) && Intrinsics.areEqual(this.congratulationsMessage, orionSelectionConfirmed.congratulationsMessage) && Intrinsics.areEqual(this.continueCta, orionSelectionConfirmed.continueCta) && Intrinsics.areEqual(this.heightRequirementAccessibility, orionSelectionConfirmed.heightRequirementAccessibility) && Intrinsics.areEqual(this.heroAsset, orionSelectionConfirmed.heroAsset) && Intrinsics.areEqual(this.partySectionTitle, orionSelectionConfirmed.partySectionTitle) && Intrinsics.areEqual(this.importantDetails, orionSelectionConfirmed.importantDetails) && Intrinsics.areEqual(this.screenTitle, orionSelectionConfirmed.screenTitle) && Intrinsics.areEqual(this.geniePlusLightningLaneProductTitle, orionSelectionConfirmed.geniePlusLightningLaneProductTitle);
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
    public final TextWithAccessibility getGeniePlusLightningLaneProductTitle() {
        return this.geniePlusLightningLaneProductTitle;
    }

    @NotNull
    public final String getHeightRequirementAccessibility() {
        return this.heightRequirementAccessibility;
    }

    @NotNull
    public final OrionIntroScreenContent.OrionHeroAsset getHeroAsset() {
        return this.heroAsset;
    }

    @NotNull
    public final OrionImportantDetailsLink getImportantDetails() {
        return this.importantDetails;
    }

    @NotNull
    public final TextWithAccessibility getPartySectionTitle() {
        return this.partySectionTitle;
    }

    @NotNull
    public final TextWithAccessibility getScreenTitle() {
        return this.screenTitle;
    }

    public int hashCode() {
        return (((((((((((((((this.bookAnotherMessage.hashCode() * 31) + this.congratulationsMessage.hashCode()) * 31) + this.continueCta.hashCode()) * 31) + this.heightRequirementAccessibility.hashCode()) * 31) + this.heroAsset.hashCode()) * 31) + this.partySectionTitle.hashCode()) * 31) + this.importantDetails.hashCode()) * 31) + this.screenTitle.hashCode()) * 31) + this.geniePlusLightningLaneProductTitle.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionSelectionConfirmed(bookAnotherMessage=" + this.bookAnotherMessage + ", congratulationsMessage=" + this.congratulationsMessage + ", continueCta=" + this.continueCta + ", heightRequirementAccessibility=" + this.heightRequirementAccessibility + ", heroAsset=" + this.heroAsset + ", partySectionTitle=" + this.partySectionTitle + ", importantDetails=" + this.importantDetails + ", screenTitle=" + this.screenTitle + ", geniePlusLightningLaneProductTitle=" + this.geniePlusLightningLaneProductTitle + ")";
    }
}

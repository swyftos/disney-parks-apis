package com.disney.wdpro.ma.orion.cms.dynamicdata.confirm;

import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionImportantDetailsLink;
import com.disney.wdpro.ma.orion.cms.dynamicdata.intro.OrionIntroScreenContent;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.api.v1.Defaults;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 ;2\u00020\u0001:\u0001;Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u001b\u001a\u00020\b2\b\u0010$\u001a\u0004\u0018\u00010%J\u000e\u0010&\u001a\u00020\b2\u0006\u0010'\u001a\u00020\bJ\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\bHÆ\u0003J\t\u0010,\u001a\u00020\bHÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\fHÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\u0081\u0001\u00104\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u0003HÆ\u0001J\u0013\u00105\u001a\u0002062\b\u00107\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00108\u001a\u000209HÖ\u0001J\t\u0010:\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0015R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0015R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0015R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0015¨\u0006<"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/confirm/OrionSelectionConfirmedScreenContent;", "", "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "heroAsset", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/intro/OrionIntroScreenContent$OrionHeroAsset;", "productType", "heightRequirementAccessibility", "", "validDateText", "includedWithGenie", "importantDetailsLink", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionImportantDetailsLink;", "redeemWindow", "partySectionTitle", "congratulationsMessage", "bookAnotherMessage", "cta", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/intro/OrionIntroScreenContent$OrionHeroAsset;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionImportantDetailsLink;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getHeroAsset", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/intro/OrionIntroScreenContent$OrionHeroAsset;", "getProductType", "getHeightRequirementAccessibility", "()Ljava/lang/String;", "getValidDateText", "getIncludedWithGenie", "getImportantDetailsLink", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionImportantDetailsLink;", "getRedeemWindow", "getPartySectionTitle", "getCongratulationsMessage", "getBookAnotherMessage", "getCta", "date", "Ljava/time/LocalDate;", "getRedeemBetween", "window", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionSelectionConfirmedScreenContent {

    @NotNull
    private static final String TIME_RANGE_PLACEHOLDER = "{timeRange}";

    @NotNull
    private final TextWithAccessibility bookAnotherMessage;

    @NotNull
    private final TextWithAccessibility congratulationsMessage;

    @NotNull
    private final TextWithAccessibility cta;

    @NotNull
    private final String heightRequirementAccessibility;

    @NotNull
    private final OrionIntroScreenContent.OrionHeroAsset heroAsset;

    @NotNull
    private final OrionImportantDetailsLink importantDetailsLink;

    @NotNull
    private final TextWithAccessibility includedWithGenie;

    @NotNull
    private final TextWithAccessibility partySectionTitle;

    @NotNull
    private final TextWithAccessibility productType;

    @NotNull
    private final TextWithAccessibility redeemWindow;

    @NotNull
    private final TextWithAccessibility screenTitle;

    @NotNull
    private final String validDateText;

    public OrionSelectionConfirmedScreenContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull OrionIntroScreenContent.OrionHeroAsset orionHeroAsset, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull String str, @NotNull String str2, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull OrionImportantDetailsLink orionImportantDetailsLink, @NotNull TextWithAccessibility textWithAccessibility4, @NotNull TextWithAccessibility textWithAccessibility5, @NotNull TextWithAccessibility textWithAccessibility6, @NotNull TextWithAccessibility textWithAccessibility7, @NotNull TextWithAccessibility textWithAccessibility8) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
        Intrinsics.checkNotNullParameter(orionHeroAsset, "heroAsset");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "productType");
        Intrinsics.checkNotNullParameter(str, "heightRequirementAccessibility");
        Intrinsics.checkNotNullParameter(str2, "validDateText");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "includedWithGenie");
        Intrinsics.checkNotNullParameter(orionImportantDetailsLink, "importantDetailsLink");
        Intrinsics.checkNotNullParameter(textWithAccessibility4, "redeemWindow");
        Intrinsics.checkNotNullParameter(textWithAccessibility5, "partySectionTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility6, "congratulationsMessage");
        Intrinsics.checkNotNullParameter(textWithAccessibility7, "bookAnotherMessage");
        Intrinsics.checkNotNullParameter(textWithAccessibility8, "cta");
        this.screenTitle = textWithAccessibility;
        this.heroAsset = orionHeroAsset;
        this.productType = textWithAccessibility2;
        this.heightRequirementAccessibility = str;
        this.validDateText = str2;
        this.includedWithGenie = textWithAccessibility3;
        this.importantDetailsLink = orionImportantDetailsLink;
        this.redeemWindow = textWithAccessibility4;
        this.partySectionTitle = textWithAccessibility5;
        this.congratulationsMessage = textWithAccessibility6;
        this.bookAnotherMessage = textWithAccessibility7;
        this.cta = textWithAccessibility8;
    }

    public static /* synthetic */ OrionSelectionConfirmedScreenContent copy$default(OrionSelectionConfirmedScreenContent orionSelectionConfirmedScreenContent, TextWithAccessibility textWithAccessibility, OrionIntroScreenContent.OrionHeroAsset orionHeroAsset, TextWithAccessibility textWithAccessibility2, String str, String str2, TextWithAccessibility textWithAccessibility3, OrionImportantDetailsLink orionImportantDetailsLink, TextWithAccessibility textWithAccessibility4, TextWithAccessibility textWithAccessibility5, TextWithAccessibility textWithAccessibility6, TextWithAccessibility textWithAccessibility7, TextWithAccessibility textWithAccessibility8, int i, Object obj) {
        if ((i & 1) != 0) {
            textWithAccessibility = orionSelectionConfirmedScreenContent.screenTitle;
        }
        if ((i & 2) != 0) {
            orionHeroAsset = orionSelectionConfirmedScreenContent.heroAsset;
        }
        if ((i & 4) != 0) {
            textWithAccessibility2 = orionSelectionConfirmedScreenContent.productType;
        }
        if ((i & 8) != 0) {
            str = orionSelectionConfirmedScreenContent.heightRequirementAccessibility;
        }
        if ((i & 16) != 0) {
            str2 = orionSelectionConfirmedScreenContent.validDateText;
        }
        if ((i & 32) != 0) {
            textWithAccessibility3 = orionSelectionConfirmedScreenContent.includedWithGenie;
        }
        if ((i & 64) != 0) {
            orionImportantDetailsLink = orionSelectionConfirmedScreenContent.importantDetailsLink;
        }
        if ((i & Gestures.TYPE_LONG_PRESS) != 0) {
            textWithAccessibility4 = orionSelectionConfirmedScreenContent.redeemWindow;
        }
        if ((i & 256) != 0) {
            textWithAccessibility5 = orionSelectionConfirmedScreenContent.partySectionTitle;
        }
        if ((i & 512) != 0) {
            textWithAccessibility6 = orionSelectionConfirmedScreenContent.congratulationsMessage;
        }
        if ((i & Defaults.RESPONSE_BODY_LIMIT) != 0) {
            textWithAccessibility7 = orionSelectionConfirmedScreenContent.bookAnotherMessage;
        }
        if ((i & 2048) != 0) {
            textWithAccessibility8 = orionSelectionConfirmedScreenContent.cta;
        }
        TextWithAccessibility textWithAccessibility9 = textWithAccessibility7;
        TextWithAccessibility textWithAccessibility10 = textWithAccessibility8;
        TextWithAccessibility textWithAccessibility11 = textWithAccessibility5;
        TextWithAccessibility textWithAccessibility12 = textWithAccessibility6;
        OrionImportantDetailsLink orionImportantDetailsLink2 = orionImportantDetailsLink;
        TextWithAccessibility textWithAccessibility13 = textWithAccessibility4;
        String str3 = str2;
        TextWithAccessibility textWithAccessibility14 = textWithAccessibility3;
        return orionSelectionConfirmedScreenContent.copy(textWithAccessibility, orionHeroAsset, textWithAccessibility2, str, str3, textWithAccessibility14, orionImportantDetailsLink2, textWithAccessibility13, textWithAccessibility11, textWithAccessibility12, textWithAccessibility9, textWithAccessibility10);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getScreenTitle() {
        return this.screenTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final TextWithAccessibility getCongratulationsMessage() {
        return this.congratulationsMessage;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final TextWithAccessibility getBookAnotherMessage() {
        return this.bookAnotherMessage;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final TextWithAccessibility getCta() {
        return this.cta;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final OrionIntroScreenContent.OrionHeroAsset getHeroAsset() {
        return this.heroAsset;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextWithAccessibility getProductType() {
        return this.productType;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getHeightRequirementAccessibility() {
        return this.heightRequirementAccessibility;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getValidDateText() {
        return this.validDateText;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final TextWithAccessibility getIncludedWithGenie() {
        return this.includedWithGenie;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final OrionImportantDetailsLink getImportantDetailsLink() {
        return this.importantDetailsLink;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final TextWithAccessibility getRedeemWindow() {
        return this.redeemWindow;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final TextWithAccessibility getPartySectionTitle() {
        return this.partySectionTitle;
    }

    @NotNull
    public final OrionSelectionConfirmedScreenContent copy(@NotNull TextWithAccessibility screenTitle, @NotNull OrionIntroScreenContent.OrionHeroAsset heroAsset, @NotNull TextWithAccessibility productType, @NotNull String heightRequirementAccessibility, @NotNull String validDateText, @NotNull TextWithAccessibility includedWithGenie, @NotNull OrionImportantDetailsLink importantDetailsLink, @NotNull TextWithAccessibility redeemWindow, @NotNull TextWithAccessibility partySectionTitle, @NotNull TextWithAccessibility congratulationsMessage, @NotNull TextWithAccessibility bookAnotherMessage, @NotNull TextWithAccessibility cta) {
        Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
        Intrinsics.checkNotNullParameter(heroAsset, "heroAsset");
        Intrinsics.checkNotNullParameter(productType, "productType");
        Intrinsics.checkNotNullParameter(heightRequirementAccessibility, "heightRequirementAccessibility");
        Intrinsics.checkNotNullParameter(validDateText, "validDateText");
        Intrinsics.checkNotNullParameter(includedWithGenie, "includedWithGenie");
        Intrinsics.checkNotNullParameter(importantDetailsLink, "importantDetailsLink");
        Intrinsics.checkNotNullParameter(redeemWindow, "redeemWindow");
        Intrinsics.checkNotNullParameter(partySectionTitle, "partySectionTitle");
        Intrinsics.checkNotNullParameter(congratulationsMessage, "congratulationsMessage");
        Intrinsics.checkNotNullParameter(bookAnotherMessage, "bookAnotherMessage");
        Intrinsics.checkNotNullParameter(cta, "cta");
        return new OrionSelectionConfirmedScreenContent(screenTitle, heroAsset, productType, heightRequirementAccessibility, validDateText, includedWithGenie, importantDetailsLink, redeemWindow, partySectionTitle, congratulationsMessage, bookAnotherMessage, cta);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionSelectionConfirmedScreenContent)) {
            return false;
        }
        OrionSelectionConfirmedScreenContent orionSelectionConfirmedScreenContent = (OrionSelectionConfirmedScreenContent) other;
        return Intrinsics.areEqual(this.screenTitle, orionSelectionConfirmedScreenContent.screenTitle) && Intrinsics.areEqual(this.heroAsset, orionSelectionConfirmedScreenContent.heroAsset) && Intrinsics.areEqual(this.productType, orionSelectionConfirmedScreenContent.productType) && Intrinsics.areEqual(this.heightRequirementAccessibility, orionSelectionConfirmedScreenContent.heightRequirementAccessibility) && Intrinsics.areEqual(this.validDateText, orionSelectionConfirmedScreenContent.validDateText) && Intrinsics.areEqual(this.includedWithGenie, orionSelectionConfirmedScreenContent.includedWithGenie) && Intrinsics.areEqual(this.importantDetailsLink, orionSelectionConfirmedScreenContent.importantDetailsLink) && Intrinsics.areEqual(this.redeemWindow, orionSelectionConfirmedScreenContent.redeemWindow) && Intrinsics.areEqual(this.partySectionTitle, orionSelectionConfirmedScreenContent.partySectionTitle) && Intrinsics.areEqual(this.congratulationsMessage, orionSelectionConfirmedScreenContent.congratulationsMessage) && Intrinsics.areEqual(this.bookAnotherMessage, orionSelectionConfirmedScreenContent.bookAnotherMessage) && Intrinsics.areEqual(this.cta, orionSelectionConfirmedScreenContent.cta);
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
    public final TextWithAccessibility getCta() {
        return this.cta;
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
    public final OrionImportantDetailsLink getImportantDetailsLink() {
        return this.importantDetailsLink;
    }

    @NotNull
    public final TextWithAccessibility getIncludedWithGenie() {
        return this.includedWithGenie;
    }

    @NotNull
    public final TextWithAccessibility getPartySectionTitle() {
        return this.partySectionTitle;
    }

    @NotNull
    public final TextWithAccessibility getProductType() {
        return this.productType;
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
    public final String getValidDateText() {
        return this.validDateText;
    }

    public int hashCode() {
        return (((((((((((((((((((((this.screenTitle.hashCode() * 31) + this.heroAsset.hashCode()) * 31) + this.productType.hashCode()) * 31) + this.heightRequirementAccessibility.hashCode()) * 31) + this.validDateText.hashCode()) * 31) + this.includedWithGenie.hashCode()) * 31) + this.importantDetailsLink.hashCode()) * 31) + this.redeemWindow.hashCode()) * 31) + this.partySectionTitle.hashCode()) * 31) + this.congratulationsMessage.hashCode()) * 31) + this.bookAnotherMessage.hashCode()) * 31) + this.cta.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionSelectionConfirmedScreenContent(screenTitle=" + this.screenTitle + ", heroAsset=" + this.heroAsset + ", productType=" + this.productType + ", heightRequirementAccessibility=" + this.heightRequirementAccessibility + ", validDateText=" + this.validDateText + ", includedWithGenie=" + this.includedWithGenie + ", importantDetailsLink=" + this.importantDetailsLink + ", redeemWindow=" + this.redeemWindow + ", partySectionTitle=" + this.partySectionTitle + ", congratulationsMessage=" + this.congratulationsMessage + ", bookAnotherMessage=" + this.bookAnotherMessage + ", cta=" + this.cta + ")";
    }

    @NotNull
    public final String getValidDateText(@Nullable LocalDate date) {
        if (date == null) {
            return "";
        }
        String str = date.format(DateTimeFormatterPatterns.INSTANCE.getLongDatePattern());
        String str2 = this.validDateText;
        Intrinsics.checkNotNull(str);
        String strReplace$default = StringsKt.replace$default(str2, "{date}", str, false, 4, (Object) null);
        return strReplace$default == null ? "" : strReplace$default;
    }
}

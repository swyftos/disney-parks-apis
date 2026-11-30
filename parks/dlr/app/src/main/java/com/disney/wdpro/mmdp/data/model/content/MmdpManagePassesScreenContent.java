package com.disney.wdpro.mmdp.data.model.content;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDynamicDataKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\bHÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\fHÆ\u0003J\t\u0010)\u001a\u00020\u000eHÆ\u0003J\t\u0010*\u001a\u00020\u0010HÆ\u0003Je\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0010HÆ\u0001J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u000200HÖ\u0001J\t\u00101\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u00062"}, d2 = {"Lcom/disney/wdpro/mmdp/data/model/content/MmdpManagePassesScreenContent;", "", "screenTitle", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;", "rightHeaderViewContentDescription", "", "changeDesignButtonText", "yourPassesHeader", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "noPassesTitleText", "noPassesMessageText", "viewGooglePassesCtaContent", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpViewGooglePassesCtaContent;", "nfcDisabledDialogContent", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpNfcDisabledDialogContent;", "learnMoreCard", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpLearnMoreCard;", "<init>", "(Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;Ljava/lang/String;Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;Lcom/disney/wdpro/mmdp/data/model/content/MmdpViewGooglePassesCtaContent;Lcom/disney/wdpro/mmdp/data/model/content/MmdpNfcDisabledDialogContent;Lcom/disney/wdpro/mmdp/data/model/content/MmdpLearnMoreCard;)V", "getScreenTitle", "()Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;", "getRightHeaderViewContentDescription", "()Ljava/lang/String;", "getChangeDesignButtonText", "getYourPassesHeader", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getNoPassesTitleText", "getNoPassesMessageText", "getViewGooglePassesCtaContent", "()Lcom/disney/wdpro/mmdp/data/model/content/MmdpViewGooglePassesCtaContent;", "getNfcDisabledDialogContent", "()Lcom/disney/wdpro/mmdp/data/model/content/MmdpNfcDisabledDialogContent;", "getLearnMoreCard", "()Lcom/disney/wdpro/mmdp/data/model/content/MmdpLearnMoreCard;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "other", "hashCode", "", "toString", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MmdpManagePassesScreenContent {

    @NotNull
    private final MmdpAccessibilityText changeDesignButtonText;

    @NotNull
    private final MmdpLearnMoreCard learnMoreCard;

    @NotNull
    private final MmdpNfcDisabledDialogContent nfcDisabledDialogContent;

    @NotNull
    private final MmdpAccessibilityText noPassesMessageText;

    @NotNull
    private final MmdpAccessibilityText noPassesTitleText;

    @NotNull
    private final String rightHeaderViewContentDescription;

    @NotNull
    private final MmdpAccessibilityText screenTitle;

    @Nullable
    private final MmdpViewGooglePassesCtaContent viewGooglePassesCtaContent;

    @NotNull
    private final TextWithAccessibility yourPassesHeader;

    public MmdpManagePassesScreenContent(@NotNull MmdpAccessibilityText mmdpAccessibilityText, @NotNull String str, @NotNull MmdpAccessibilityText mmdpAccessibilityText2, @NotNull TextWithAccessibility textWithAccessibility, @NotNull MmdpAccessibilityText mmdpAccessibilityText3, @NotNull MmdpAccessibilityText mmdpAccessibilityText4, @Nullable MmdpViewGooglePassesCtaContent mmdpViewGooglePassesCtaContent, @NotNull MmdpNfcDisabledDialogContent mmdpNfcDisabledDialogContent, @NotNull MmdpLearnMoreCard mmdpLearnMoreCard) {
        Intrinsics.checkNotNullParameter(mmdpAccessibilityText, "screenTitle");
        Intrinsics.checkNotNullParameter(str, "rightHeaderViewContentDescription");
        Intrinsics.checkNotNullParameter(mmdpAccessibilityText2, "changeDesignButtonText");
        Intrinsics.checkNotNullParameter(textWithAccessibility, "yourPassesHeader");
        Intrinsics.checkNotNullParameter(mmdpAccessibilityText3, "noPassesTitleText");
        Intrinsics.checkNotNullParameter(mmdpAccessibilityText4, "noPassesMessageText");
        Intrinsics.checkNotNullParameter(mmdpNfcDisabledDialogContent, "nfcDisabledDialogContent");
        Intrinsics.checkNotNullParameter(mmdpLearnMoreCard, "learnMoreCard");
        this.screenTitle = mmdpAccessibilityText;
        this.rightHeaderViewContentDescription = str;
        this.changeDesignButtonText = mmdpAccessibilityText2;
        this.yourPassesHeader = textWithAccessibility;
        this.noPassesTitleText = mmdpAccessibilityText3;
        this.noPassesMessageText = mmdpAccessibilityText4;
        this.viewGooglePassesCtaContent = mmdpViewGooglePassesCtaContent;
        this.nfcDisabledDialogContent = mmdpNfcDisabledDialogContent;
        this.learnMoreCard = mmdpLearnMoreCard;
    }

    public static /* synthetic */ MmdpManagePassesScreenContent copy$default(MmdpManagePassesScreenContent mmdpManagePassesScreenContent, MmdpAccessibilityText mmdpAccessibilityText, String str, MmdpAccessibilityText mmdpAccessibilityText2, TextWithAccessibility textWithAccessibility, MmdpAccessibilityText mmdpAccessibilityText3, MmdpAccessibilityText mmdpAccessibilityText4, MmdpViewGooglePassesCtaContent mmdpViewGooglePassesCtaContent, MmdpNfcDisabledDialogContent mmdpNfcDisabledDialogContent, MmdpLearnMoreCard mmdpLearnMoreCard, int i, Object obj) {
        if ((i & 1) != 0) {
            mmdpAccessibilityText = mmdpManagePassesScreenContent.screenTitle;
        }
        if ((i & 2) != 0) {
            str = mmdpManagePassesScreenContent.rightHeaderViewContentDescription;
        }
        if ((i & 4) != 0) {
            mmdpAccessibilityText2 = mmdpManagePassesScreenContent.changeDesignButtonText;
        }
        if ((i & 8) != 0) {
            textWithAccessibility = mmdpManagePassesScreenContent.yourPassesHeader;
        }
        if ((i & 16) != 0) {
            mmdpAccessibilityText3 = mmdpManagePassesScreenContent.noPassesTitleText;
        }
        if ((i & 32) != 0) {
            mmdpAccessibilityText4 = mmdpManagePassesScreenContent.noPassesMessageText;
        }
        if ((i & 64) != 0) {
            mmdpViewGooglePassesCtaContent = mmdpManagePassesScreenContent.viewGooglePassesCtaContent;
        }
        if ((i & 128) != 0) {
            mmdpNfcDisabledDialogContent = mmdpManagePassesScreenContent.nfcDisabledDialogContent;
        }
        if ((i & 256) != 0) {
            mmdpLearnMoreCard = mmdpManagePassesScreenContent.learnMoreCard;
        }
        MmdpNfcDisabledDialogContent mmdpNfcDisabledDialogContent2 = mmdpNfcDisabledDialogContent;
        MmdpLearnMoreCard mmdpLearnMoreCard2 = mmdpLearnMoreCard;
        MmdpAccessibilityText mmdpAccessibilityText5 = mmdpAccessibilityText4;
        MmdpViewGooglePassesCtaContent mmdpViewGooglePassesCtaContent2 = mmdpViewGooglePassesCtaContent;
        MmdpAccessibilityText mmdpAccessibilityText6 = mmdpAccessibilityText3;
        MmdpAccessibilityText mmdpAccessibilityText7 = mmdpAccessibilityText2;
        return mmdpManagePassesScreenContent.copy(mmdpAccessibilityText, str, mmdpAccessibilityText7, textWithAccessibility, mmdpAccessibilityText6, mmdpAccessibilityText5, mmdpViewGooglePassesCtaContent2, mmdpNfcDisabledDialogContent2, mmdpLearnMoreCard2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MmdpAccessibilityText getScreenTitle() {
        return this.screenTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRightHeaderViewContentDescription() {
        return this.rightHeaderViewContentDescription;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MmdpAccessibilityText getChangeDesignButtonText() {
        return this.changeDesignButtonText;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TextWithAccessibility getYourPassesHeader() {
        return this.yourPassesHeader;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final MmdpAccessibilityText getNoPassesTitleText() {
        return this.noPassesTitleText;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final MmdpAccessibilityText getNoPassesMessageText() {
        return this.noPassesMessageText;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final MmdpViewGooglePassesCtaContent getViewGooglePassesCtaContent() {
        return this.viewGooglePassesCtaContent;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final MmdpNfcDisabledDialogContent getNfcDisabledDialogContent() {
        return this.nfcDisabledDialogContent;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final MmdpLearnMoreCard getLearnMoreCard() {
        return this.learnMoreCard;
    }

    @NotNull
    public final MmdpManagePassesScreenContent copy(@NotNull MmdpAccessibilityText screenTitle, @NotNull String rightHeaderViewContentDescription, @NotNull MmdpAccessibilityText changeDesignButtonText, @NotNull TextWithAccessibility yourPassesHeader, @NotNull MmdpAccessibilityText noPassesTitleText, @NotNull MmdpAccessibilityText noPassesMessageText, @Nullable MmdpViewGooglePassesCtaContent viewGooglePassesCtaContent, @NotNull MmdpNfcDisabledDialogContent nfcDisabledDialogContent, @NotNull MmdpLearnMoreCard learnMoreCard) {
        Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
        Intrinsics.checkNotNullParameter(rightHeaderViewContentDescription, "rightHeaderViewContentDescription");
        Intrinsics.checkNotNullParameter(changeDesignButtonText, "changeDesignButtonText");
        Intrinsics.checkNotNullParameter(yourPassesHeader, "yourPassesHeader");
        Intrinsics.checkNotNullParameter(noPassesTitleText, "noPassesTitleText");
        Intrinsics.checkNotNullParameter(noPassesMessageText, "noPassesMessageText");
        Intrinsics.checkNotNullParameter(nfcDisabledDialogContent, "nfcDisabledDialogContent");
        Intrinsics.checkNotNullParameter(learnMoreCard, "learnMoreCard");
        return new MmdpManagePassesScreenContent(screenTitle, rightHeaderViewContentDescription, changeDesignButtonText, yourPassesHeader, noPassesTitleText, noPassesMessageText, viewGooglePassesCtaContent, nfcDisabledDialogContent, learnMoreCard);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MmdpManagePassesScreenContent)) {
            return false;
        }
        MmdpManagePassesScreenContent mmdpManagePassesScreenContent = (MmdpManagePassesScreenContent) other;
        return Intrinsics.areEqual(this.screenTitle, mmdpManagePassesScreenContent.screenTitle) && Intrinsics.areEqual(this.rightHeaderViewContentDescription, mmdpManagePassesScreenContent.rightHeaderViewContentDescription) && Intrinsics.areEqual(this.changeDesignButtonText, mmdpManagePassesScreenContent.changeDesignButtonText) && Intrinsics.areEqual(this.yourPassesHeader, mmdpManagePassesScreenContent.yourPassesHeader) && Intrinsics.areEqual(this.noPassesTitleText, mmdpManagePassesScreenContent.noPassesTitleText) && Intrinsics.areEqual(this.noPassesMessageText, mmdpManagePassesScreenContent.noPassesMessageText) && Intrinsics.areEqual(this.viewGooglePassesCtaContent, mmdpManagePassesScreenContent.viewGooglePassesCtaContent) && Intrinsics.areEqual(this.nfcDisabledDialogContent, mmdpManagePassesScreenContent.nfcDisabledDialogContent) && Intrinsics.areEqual(this.learnMoreCard, mmdpManagePassesScreenContent.learnMoreCard);
    }

    @NotNull
    public final MmdpAccessibilityText getChangeDesignButtonText() {
        return this.changeDesignButtonText;
    }

    @NotNull
    public final MmdpLearnMoreCard getLearnMoreCard() {
        return this.learnMoreCard;
    }

    @NotNull
    public final MmdpNfcDisabledDialogContent getNfcDisabledDialogContent() {
        return this.nfcDisabledDialogContent;
    }

    @NotNull
    public final MmdpAccessibilityText getNoPassesMessageText() {
        return this.noPassesMessageText;
    }

    @NotNull
    public final MmdpAccessibilityText getNoPassesTitleText() {
        return this.noPassesTitleText;
    }

    @NotNull
    public final String getRightHeaderViewContentDescription() {
        return this.rightHeaderViewContentDescription;
    }

    @NotNull
    public final MmdpAccessibilityText getScreenTitle() {
        return this.screenTitle;
    }

    @Nullable
    public final MmdpViewGooglePassesCtaContent getViewGooglePassesCtaContent() {
        return this.viewGooglePassesCtaContent;
    }

    @NotNull
    public final TextWithAccessibility getYourPassesHeader() {
        return this.yourPassesHeader;
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.screenTitle.hashCode() * 31) + this.rightHeaderViewContentDescription.hashCode()) * 31) + this.changeDesignButtonText.hashCode()) * 31) + this.yourPassesHeader.hashCode()) * 31) + this.noPassesTitleText.hashCode()) * 31) + this.noPassesMessageText.hashCode()) * 31;
        MmdpViewGooglePassesCtaContent mmdpViewGooglePassesCtaContent = this.viewGooglePassesCtaContent;
        return ((((iHashCode + (mmdpViewGooglePassesCtaContent == null ? 0 : mmdpViewGooglePassesCtaContent.hashCode())) * 31) + this.nfcDisabledDialogContent.hashCode()) * 31) + this.learnMoreCard.hashCode();
    }

    @NotNull
    public String toString() {
        return "MmdpManagePassesScreenContent(screenTitle=" + this.screenTitle + ", rightHeaderViewContentDescription=" + this.rightHeaderViewContentDescription + ", changeDesignButtonText=" + this.changeDesignButtonText + ", yourPassesHeader=" + this.yourPassesHeader + ", noPassesTitleText=" + this.noPassesTitleText + ", noPassesMessageText=" + this.noPassesMessageText + ", viewGooglePassesCtaContent=" + this.viewGooglePassesCtaContent + ", nfcDisabledDialogContent=" + this.nfcDisabledDialogContent + ", learnMoreCard=" + this.learnMoreCard + ")";
    }
}

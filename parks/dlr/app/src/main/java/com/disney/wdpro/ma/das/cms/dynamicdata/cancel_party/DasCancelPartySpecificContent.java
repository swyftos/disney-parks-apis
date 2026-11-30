package com.disney.wdpro.ma.das.cms.dynamicdata.cancel_party;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.google.android.gms.vision.barcode.Barcode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b&\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001By\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u0011\u001a\u00020\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\bHÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\fHÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\u0095\u0001\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u0011\u001a\u00020\u0003HÆ\u0001J\u0013\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00105\u001a\u000206HÖ\u0001J\t\u00107\u001a\u00020\fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001eR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001eR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001eR\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0015¨\u00068"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/cancel_party/DasCancelPartySpecificContent;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "pageTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "loaderText", "selectAllMessage", "selectedPartyTitle", "selectedPartyDisclaimerAsset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "selectedPartyDisclaimer", "nonSelectedPartyTitle", "selectGuestAccessibility", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "disabledSelectGuestAccessibility", "guestAddedAccessibilityAnnouncement", "guestRemovedAccessibilityAnnouncement", "disabledSelectedGuestDisclaimerAccessibility", "continueCTA", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getPageTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getLoaderText", "getSelectAllMessage", "getSelectedPartyTitle", "getSelectedPartyDisclaimerAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getSelectedPartyDisclaimer", "getNonSelectedPartyTitle", "getSelectGuestAccessibility", "()Ljava/lang/String;", "getDisabledSelectGuestAccessibility", "getGuestAddedAccessibilityAnnouncement", "getGuestRemovedAccessibilityAnnouncement", "getDisabledSelectedGuestDisclaimerAccessibility", "getContinueCTA", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DasCancelPartySpecificContent {

    @NotNull
    private final TextWithAccessibility continueCTA;

    @Nullable
    private final String disabledSelectGuestAccessibility;

    @Nullable
    private final String disabledSelectedGuestDisclaimerAccessibility;

    @Nullable
    private final String guestAddedAccessibilityAnnouncement;

    @Nullable
    private final String guestRemovedAccessibilityAnnouncement;

    @NotNull
    private final TextWithAccessibility loaderText;

    @NotNull
    private final TextWithAccessibility nonSelectedPartyTitle;

    @NotNull
    private final TextWithAccessibility pageTitle;

    @NotNull
    private final TextWithAccessibility selectAllMessage;

    @Nullable
    private final String selectGuestAccessibility;

    @NotNull
    private final TextWithAccessibility selectedPartyDisclaimer;

    @NotNull
    private final MAAssetType selectedPartyDisclaimerAsset;

    @NotNull
    private final TextWithAccessibility selectedPartyTitle;

    public DasCancelPartySpecificContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull TextWithAccessibility textWithAccessibility4, @NotNull MAAssetType mAAssetType, @NotNull TextWithAccessibility textWithAccessibility5, @NotNull TextWithAccessibility textWithAccessibility6, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @NotNull TextWithAccessibility textWithAccessibility7) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "pageTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "loaderText");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "selectAllMessage");
        Intrinsics.checkNotNullParameter(textWithAccessibility4, "selectedPartyTitle");
        Intrinsics.checkNotNullParameter(mAAssetType, "selectedPartyDisclaimerAsset");
        Intrinsics.checkNotNullParameter(textWithAccessibility5, "selectedPartyDisclaimer");
        Intrinsics.checkNotNullParameter(textWithAccessibility6, "nonSelectedPartyTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility7, "continueCTA");
        this.pageTitle = textWithAccessibility;
        this.loaderText = textWithAccessibility2;
        this.selectAllMessage = textWithAccessibility3;
        this.selectedPartyTitle = textWithAccessibility4;
        this.selectedPartyDisclaimerAsset = mAAssetType;
        this.selectedPartyDisclaimer = textWithAccessibility5;
        this.nonSelectedPartyTitle = textWithAccessibility6;
        this.selectGuestAccessibility = str;
        this.disabledSelectGuestAccessibility = str2;
        this.guestAddedAccessibilityAnnouncement = str3;
        this.guestRemovedAccessibilityAnnouncement = str4;
        this.disabledSelectedGuestDisclaimerAccessibility = str5;
        this.continueCTA = textWithAccessibility7;
    }

    public static /* synthetic */ DasCancelPartySpecificContent copy$default(DasCancelPartySpecificContent dasCancelPartySpecificContent, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, TextWithAccessibility textWithAccessibility4, MAAssetType mAAssetType, TextWithAccessibility textWithAccessibility5, TextWithAccessibility textWithAccessibility6, String str, String str2, String str3, String str4, String str5, TextWithAccessibility textWithAccessibility7, int i, Object obj) {
        if ((i & 1) != 0) {
            textWithAccessibility = dasCancelPartySpecificContent.pageTitle;
        }
        return dasCancelPartySpecificContent.copy(textWithAccessibility, (i & 2) != 0 ? dasCancelPartySpecificContent.loaderText : textWithAccessibility2, (i & 4) != 0 ? dasCancelPartySpecificContent.selectAllMessage : textWithAccessibility3, (i & 8) != 0 ? dasCancelPartySpecificContent.selectedPartyTitle : textWithAccessibility4, (i & 16) != 0 ? dasCancelPartySpecificContent.selectedPartyDisclaimerAsset : mAAssetType, (i & 32) != 0 ? dasCancelPartySpecificContent.selectedPartyDisclaimer : textWithAccessibility5, (i & 64) != 0 ? dasCancelPartySpecificContent.nonSelectedPartyTitle : textWithAccessibility6, (i & Barcode.ITF) != 0 ? dasCancelPartySpecificContent.selectGuestAccessibility : str, (i & Barcode.QR_CODE) != 0 ? dasCancelPartySpecificContent.disabledSelectGuestAccessibility : str2, (i & Barcode.UPC_A) != 0 ? dasCancelPartySpecificContent.guestAddedAccessibilityAnnouncement : str3, (i & Barcode.UPC_E) != 0 ? dasCancelPartySpecificContent.guestRemovedAccessibilityAnnouncement : str4, (i & Barcode.PDF417) != 0 ? dasCancelPartySpecificContent.disabledSelectedGuestDisclaimerAccessibility : str5, (i & Barcode.AZTEC) != 0 ? dasCancelPartySpecificContent.continueCTA : textWithAccessibility7);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getPageTitle() {
        return this.pageTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getGuestAddedAccessibilityAnnouncement() {
        return this.guestAddedAccessibilityAnnouncement;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getGuestRemovedAccessibilityAnnouncement() {
        return this.guestRemovedAccessibilityAnnouncement;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getDisabledSelectedGuestDisclaimerAccessibility() {
        return this.disabledSelectedGuestDisclaimerAccessibility;
    }

    @NotNull
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final TextWithAccessibility getContinueCTA() {
        return this.continueCTA;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextWithAccessibility getLoaderText() {
        return this.loaderText;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextWithAccessibility getSelectAllMessage() {
        return this.selectAllMessage;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TextWithAccessibility getSelectedPartyTitle() {
        return this.selectedPartyTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final MAAssetType getSelectedPartyDisclaimerAsset() {
        return this.selectedPartyDisclaimerAsset;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final TextWithAccessibility getSelectedPartyDisclaimer() {
        return this.selectedPartyDisclaimer;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final TextWithAccessibility getNonSelectedPartyTitle() {
        return this.nonSelectedPartyTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSelectGuestAccessibility() {
        return this.selectGuestAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getDisabledSelectGuestAccessibility() {
        return this.disabledSelectGuestAccessibility;
    }

    @NotNull
    public final DasCancelPartySpecificContent copy(@NotNull TextWithAccessibility pageTitle, @NotNull TextWithAccessibility loaderText, @NotNull TextWithAccessibility selectAllMessage, @NotNull TextWithAccessibility selectedPartyTitle, @NotNull MAAssetType selectedPartyDisclaimerAsset, @NotNull TextWithAccessibility selectedPartyDisclaimer, @NotNull TextWithAccessibility nonSelectedPartyTitle, @Nullable String selectGuestAccessibility, @Nullable String disabledSelectGuestAccessibility, @Nullable String guestAddedAccessibilityAnnouncement, @Nullable String guestRemovedAccessibilityAnnouncement, @Nullable String disabledSelectedGuestDisclaimerAccessibility, @NotNull TextWithAccessibility continueCTA) {
        Intrinsics.checkNotNullParameter(pageTitle, "pageTitle");
        Intrinsics.checkNotNullParameter(loaderText, "loaderText");
        Intrinsics.checkNotNullParameter(selectAllMessage, "selectAllMessage");
        Intrinsics.checkNotNullParameter(selectedPartyTitle, "selectedPartyTitle");
        Intrinsics.checkNotNullParameter(selectedPartyDisclaimerAsset, "selectedPartyDisclaimerAsset");
        Intrinsics.checkNotNullParameter(selectedPartyDisclaimer, "selectedPartyDisclaimer");
        Intrinsics.checkNotNullParameter(nonSelectedPartyTitle, "nonSelectedPartyTitle");
        Intrinsics.checkNotNullParameter(continueCTA, "continueCTA");
        return new DasCancelPartySpecificContent(pageTitle, loaderText, selectAllMessage, selectedPartyTitle, selectedPartyDisclaimerAsset, selectedPartyDisclaimer, nonSelectedPartyTitle, selectGuestAccessibility, disabledSelectGuestAccessibility, guestAddedAccessibilityAnnouncement, guestRemovedAccessibilityAnnouncement, disabledSelectedGuestDisclaimerAccessibility, continueCTA);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DasCancelPartySpecificContent)) {
            return false;
        }
        DasCancelPartySpecificContent dasCancelPartySpecificContent = (DasCancelPartySpecificContent) other;
        return Intrinsics.areEqual(this.pageTitle, dasCancelPartySpecificContent.pageTitle) && Intrinsics.areEqual(this.loaderText, dasCancelPartySpecificContent.loaderText) && Intrinsics.areEqual(this.selectAllMessage, dasCancelPartySpecificContent.selectAllMessage) && Intrinsics.areEqual(this.selectedPartyTitle, dasCancelPartySpecificContent.selectedPartyTitle) && Intrinsics.areEqual(this.selectedPartyDisclaimerAsset, dasCancelPartySpecificContent.selectedPartyDisclaimerAsset) && Intrinsics.areEqual(this.selectedPartyDisclaimer, dasCancelPartySpecificContent.selectedPartyDisclaimer) && Intrinsics.areEqual(this.nonSelectedPartyTitle, dasCancelPartySpecificContent.nonSelectedPartyTitle) && Intrinsics.areEqual(this.selectGuestAccessibility, dasCancelPartySpecificContent.selectGuestAccessibility) && Intrinsics.areEqual(this.disabledSelectGuestAccessibility, dasCancelPartySpecificContent.disabledSelectGuestAccessibility) && Intrinsics.areEqual(this.guestAddedAccessibilityAnnouncement, dasCancelPartySpecificContent.guestAddedAccessibilityAnnouncement) && Intrinsics.areEqual(this.guestRemovedAccessibilityAnnouncement, dasCancelPartySpecificContent.guestRemovedAccessibilityAnnouncement) && Intrinsics.areEqual(this.disabledSelectedGuestDisclaimerAccessibility, dasCancelPartySpecificContent.disabledSelectedGuestDisclaimerAccessibility) && Intrinsics.areEqual(this.continueCTA, dasCancelPartySpecificContent.continueCTA);
    }

    @NotNull
    public final TextWithAccessibility getContinueCTA() {
        return this.continueCTA;
    }

    @Nullable
    public final String getDisabledSelectGuestAccessibility() {
        return this.disabledSelectGuestAccessibility;
    }

    @Nullable
    public final String getDisabledSelectedGuestDisclaimerAccessibility() {
        return this.disabledSelectedGuestDisclaimerAccessibility;
    }

    @Nullable
    public final String getGuestAddedAccessibilityAnnouncement() {
        return this.guestAddedAccessibilityAnnouncement;
    }

    @Nullable
    public final String getGuestRemovedAccessibilityAnnouncement() {
        return this.guestRemovedAccessibilityAnnouncement;
    }

    @NotNull
    public final TextWithAccessibility getLoaderText() {
        return this.loaderText;
    }

    @NotNull
    public final TextWithAccessibility getNonSelectedPartyTitle() {
        return this.nonSelectedPartyTitle;
    }

    @NotNull
    public final TextWithAccessibility getPageTitle() {
        return this.pageTitle;
    }

    @NotNull
    public final TextWithAccessibility getSelectAllMessage() {
        return this.selectAllMessage;
    }

    @Nullable
    public final String getSelectGuestAccessibility() {
        return this.selectGuestAccessibility;
    }

    @NotNull
    public final TextWithAccessibility getSelectedPartyDisclaimer() {
        return this.selectedPartyDisclaimer;
    }

    @NotNull
    public final MAAssetType getSelectedPartyDisclaimerAsset() {
        return this.selectedPartyDisclaimerAsset;
    }

    @NotNull
    public final TextWithAccessibility getSelectedPartyTitle() {
        return this.selectedPartyTitle;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.pageTitle.hashCode() * 31) + this.loaderText.hashCode()) * 31) + this.selectAllMessage.hashCode()) * 31) + this.selectedPartyTitle.hashCode()) * 31) + this.selectedPartyDisclaimerAsset.hashCode()) * 31) + this.selectedPartyDisclaimer.hashCode()) * 31) + this.nonSelectedPartyTitle.hashCode()) * 31;
        String str = this.selectGuestAccessibility;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.disabledSelectGuestAccessibility;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.guestAddedAccessibilityAnnouncement;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.guestRemovedAccessibilityAnnouncement;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.disabledSelectedGuestDisclaimerAccessibility;
        return ((iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.continueCTA.hashCode();
    }

    @NotNull
    public String toString() {
        return "DasCancelPartySpecificContent(pageTitle=" + this.pageTitle + ", loaderText=" + this.loaderText + ", selectAllMessage=" + this.selectAllMessage + ", selectedPartyTitle=" + this.selectedPartyTitle + ", selectedPartyDisclaimerAsset=" + this.selectedPartyDisclaimerAsset + ", selectedPartyDisclaimer=" + this.selectedPartyDisclaimer + ", nonSelectedPartyTitle=" + this.nonSelectedPartyTitle + ", selectGuestAccessibility=" + this.selectGuestAccessibility + ", disabledSelectGuestAccessibility=" + this.disabledSelectGuestAccessibility + ", guestAddedAccessibilityAnnouncement=" + this.guestAddedAccessibilityAnnouncement + ", guestRemovedAccessibilityAnnouncement=" + this.guestRemovedAccessibilityAnnouncement + ", disabledSelectedGuestDisclaimerAccessibility=" + this.disabledSelectedGuestDisclaimerAccessibility + ", continueCTA=" + this.continueCTA + ")";
    }
}

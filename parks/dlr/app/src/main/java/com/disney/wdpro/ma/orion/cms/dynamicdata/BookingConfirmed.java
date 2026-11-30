package com.disney.wdpro.ma.orion.cms.dynamicdata;

import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.api.v1.Defaults;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0089\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J¥\u0001\u00101\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00105\u001a\u000206HÖ\u0001J\t\u00107\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0015R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0015R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0015R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0015¨\u00068"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/BookingConfirmed;", "", "bookAnotherMessage", "", "confirmationMessage", "continueBtnCta", "continueBtnCtaAccessibility", "heightRequirementAccessibility", "heroImage", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionLandingIntro$HeroImage;", "importantDetails", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/ImportantDetails;", "partySectionTitle", "partySectionTitleAccessibility", "screenTitle", "screenTitleAccessibility", "geniePlusLightningLaneProductTitle", "geniePlusLightningLaneProductTitleAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionLandingIntro$HeroImage;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/ImportantDetails;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBookAnotherMessage", "()Ljava/lang/String;", "getConfirmationMessage", "getContinueBtnCta", "getContinueBtnCtaAccessibility", "getHeightRequirementAccessibility", "getHeroImage", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionLandingIntro$HeroImage;", "getImportantDetails", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/ImportantDetails;", "getPartySectionTitle", "getPartySectionTitleAccessibility", "getScreenTitle", "getScreenTitleAccessibility", "getGeniePlusLightningLaneProductTitle", "getGeniePlusLightningLaneProductTitleAccessibility", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class BookingConfirmed {

    @Nullable
    private final String bookAnotherMessage;

    @Nullable
    private final String confirmationMessage;

    @Nullable
    private final String continueBtnCta;

    @Nullable
    private final String continueBtnCtaAccessibility;

    @Nullable
    private final String geniePlusLightningLaneProductTitle;

    @Nullable
    private final String geniePlusLightningLaneProductTitleAccessibility;

    @Nullable
    private final String heightRequirementAccessibility;

    @Nullable
    private final OrionLandingIntro.HeroImage heroImage;

    @Nullable
    private final ImportantDetails importantDetails;

    @Nullable
    private final String partySectionTitle;

    @Nullable
    private final String partySectionTitleAccessibility;

    @Nullable
    private final String screenTitle;

    @Nullable
    private final String screenTitleAccessibility;

    public BookingConfirmed(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable OrionLandingIntro.HeroImage heroImage, @Nullable ImportantDetails importantDetails, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11) {
        this.bookAnotherMessage = str;
        this.confirmationMessage = str2;
        this.continueBtnCta = str3;
        this.continueBtnCtaAccessibility = str4;
        this.heightRequirementAccessibility = str5;
        this.heroImage = heroImage;
        this.importantDetails = importantDetails;
        this.partySectionTitle = str6;
        this.partySectionTitleAccessibility = str7;
        this.screenTitle = str8;
        this.screenTitleAccessibility = str9;
        this.geniePlusLightningLaneProductTitle = str10;
        this.geniePlusLightningLaneProductTitleAccessibility = str11;
    }

    public static /* synthetic */ BookingConfirmed copy$default(BookingConfirmed bookingConfirmed, String str, String str2, String str3, String str4, String str5, OrionLandingIntro.HeroImage heroImage, ImportantDetails importantDetails, String str6, String str7, String str8, String str9, String str10, String str11, int i, Object obj) {
        if ((i & 1) != 0) {
            str = bookingConfirmed.bookAnotherMessage;
        }
        return bookingConfirmed.copy(str, (i & 2) != 0 ? bookingConfirmed.confirmationMessage : str2, (i & 4) != 0 ? bookingConfirmed.continueBtnCta : str3, (i & 8) != 0 ? bookingConfirmed.continueBtnCtaAccessibility : str4, (i & 16) != 0 ? bookingConfirmed.heightRequirementAccessibility : str5, (i & 32) != 0 ? bookingConfirmed.heroImage : heroImage, (i & 64) != 0 ? bookingConfirmed.importantDetails : importantDetails, (i & Gestures.TYPE_LONG_PRESS) != 0 ? bookingConfirmed.partySectionTitle : str6, (i & 256) != 0 ? bookingConfirmed.partySectionTitleAccessibility : str7, (i & 512) != 0 ? bookingConfirmed.screenTitle : str8, (i & Defaults.RESPONSE_BODY_LIMIT) != 0 ? bookingConfirmed.screenTitleAccessibility : str9, (i & 2048) != 0 ? bookingConfirmed.geniePlusLightningLaneProductTitle : str10, (i & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH) != 0 ? bookingConfirmed.geniePlusLightningLaneProductTitleAccessibility : str11);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBookAnotherMessage() {
        return this.bookAnotherMessage;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getScreenTitle() {
        return this.screenTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getScreenTitleAccessibility() {
        return this.screenTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getGeniePlusLightningLaneProductTitle() {
        return this.geniePlusLightningLaneProductTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getGeniePlusLightningLaneProductTitleAccessibility() {
        return this.geniePlusLightningLaneProductTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getConfirmationMessage() {
        return this.confirmationMessage;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getContinueBtnCta() {
        return this.continueBtnCta;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getContinueBtnCtaAccessibility() {
        return this.continueBtnCtaAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getHeightRequirementAccessibility() {
        return this.heightRequirementAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final OrionLandingIntro.HeroImage getHeroImage() {
        return this.heroImage;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final ImportantDetails getImportantDetails() {
        return this.importantDetails;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPartySectionTitle() {
        return this.partySectionTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getPartySectionTitleAccessibility() {
        return this.partySectionTitleAccessibility;
    }

    @NotNull
    public final BookingConfirmed copy(@Nullable String bookAnotherMessage, @Nullable String confirmationMessage, @Nullable String continueBtnCta, @Nullable String continueBtnCtaAccessibility, @Nullable String heightRequirementAccessibility, @Nullable OrionLandingIntro.HeroImage heroImage, @Nullable ImportantDetails importantDetails, @Nullable String partySectionTitle, @Nullable String partySectionTitleAccessibility, @Nullable String screenTitle, @Nullable String screenTitleAccessibility, @Nullable String geniePlusLightningLaneProductTitle, @Nullable String geniePlusLightningLaneProductTitleAccessibility) {
        return new BookingConfirmed(bookAnotherMessage, confirmationMessage, continueBtnCta, continueBtnCtaAccessibility, heightRequirementAccessibility, heroImage, importantDetails, partySectionTitle, partySectionTitleAccessibility, screenTitle, screenTitleAccessibility, geniePlusLightningLaneProductTitle, geniePlusLightningLaneProductTitleAccessibility);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingConfirmed)) {
            return false;
        }
        BookingConfirmed bookingConfirmed = (BookingConfirmed) other;
        return Intrinsics.areEqual(this.bookAnotherMessage, bookingConfirmed.bookAnotherMessage) && Intrinsics.areEqual(this.confirmationMessage, bookingConfirmed.confirmationMessage) && Intrinsics.areEqual(this.continueBtnCta, bookingConfirmed.continueBtnCta) && Intrinsics.areEqual(this.continueBtnCtaAccessibility, bookingConfirmed.continueBtnCtaAccessibility) && Intrinsics.areEqual(this.heightRequirementAccessibility, bookingConfirmed.heightRequirementAccessibility) && Intrinsics.areEqual(this.heroImage, bookingConfirmed.heroImage) && Intrinsics.areEqual(this.importantDetails, bookingConfirmed.importantDetails) && Intrinsics.areEqual(this.partySectionTitle, bookingConfirmed.partySectionTitle) && Intrinsics.areEqual(this.partySectionTitleAccessibility, bookingConfirmed.partySectionTitleAccessibility) && Intrinsics.areEqual(this.screenTitle, bookingConfirmed.screenTitle) && Intrinsics.areEqual(this.screenTitleAccessibility, bookingConfirmed.screenTitleAccessibility) && Intrinsics.areEqual(this.geniePlusLightningLaneProductTitle, bookingConfirmed.geniePlusLightningLaneProductTitle) && Intrinsics.areEqual(this.geniePlusLightningLaneProductTitleAccessibility, bookingConfirmed.geniePlusLightningLaneProductTitleAccessibility);
    }

    @Nullable
    public final String getBookAnotherMessage() {
        return this.bookAnotherMessage;
    }

    @Nullable
    public final String getConfirmationMessage() {
        return this.confirmationMessage;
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
    public final String getGeniePlusLightningLaneProductTitle() {
        return this.geniePlusLightningLaneProductTitle;
    }

    @Nullable
    public final String getGeniePlusLightningLaneProductTitleAccessibility() {
        return this.geniePlusLightningLaneProductTitleAccessibility;
    }

    @Nullable
    public final String getHeightRequirementAccessibility() {
        return this.heightRequirementAccessibility;
    }

    @Nullable
    public final OrionLandingIntro.HeroImage getHeroImage() {
        return this.heroImage;
    }

    @Nullable
    public final ImportantDetails getImportantDetails() {
        return this.importantDetails;
    }

    @Nullable
    public final String getPartySectionTitle() {
        return this.partySectionTitle;
    }

    @Nullable
    public final String getPartySectionTitleAccessibility() {
        return this.partySectionTitleAccessibility;
    }

    @Nullable
    public final String getScreenTitle() {
        return this.screenTitle;
    }

    @Nullable
    public final String getScreenTitleAccessibility() {
        return this.screenTitleAccessibility;
    }

    public int hashCode() {
        String str = this.bookAnotherMessage;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.confirmationMessage;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.continueBtnCta;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.continueBtnCtaAccessibility;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.heightRequirementAccessibility;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        OrionLandingIntro.HeroImage heroImage = this.heroImage;
        int iHashCode6 = (iHashCode5 + (heroImage == null ? 0 : heroImage.hashCode())) * 31;
        ImportantDetails importantDetails = this.importantDetails;
        int iHashCode7 = (iHashCode6 + (importantDetails == null ? 0 : importantDetails.hashCode())) * 31;
        String str6 = this.partySectionTitle;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.partySectionTitleAccessibility;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.screenTitle;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.screenTitleAccessibility;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.geniePlusLightningLaneProductTitle;
        int iHashCode12 = (iHashCode11 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.geniePlusLightningLaneProductTitleAccessibility;
        return iHashCode12 + (str11 != null ? str11.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BookingConfirmed(bookAnotherMessage=" + this.bookAnotherMessage + ", confirmationMessage=" + this.confirmationMessage + ", continueBtnCta=" + this.continueBtnCta + ", continueBtnCtaAccessibility=" + this.continueBtnCtaAccessibility + ", heightRequirementAccessibility=" + this.heightRequirementAccessibility + ", heroImage=" + this.heroImage + ", importantDetails=" + this.importantDetails + ", partySectionTitle=" + this.partySectionTitle + ", partySectionTitleAccessibility=" + this.partySectionTitleAccessibility + ", screenTitle=" + this.screenTitle + ", screenTitleAccessibility=" + this.screenTitleAccessibility + ", geniePlusLightningLaneProductTitle=" + this.geniePlusLightningLaneProductTitle + ", geniePlusLightningLaneProductTitleAccessibility=" + this.geniePlusLightningLaneProductTitleAccessibility + ")";
    }
}

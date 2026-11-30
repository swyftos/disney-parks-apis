package com.disney.wdpro.eservices_ui.olci.data.dto.content;

import com.disney.wdpro.facility.model.ResortConfigurationModel;
import com.looksery.sdk.touch.Gestures;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b7\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001B±\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J³\u0001\u00109\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u0003HÆ\u0001J\u0013\u0010:\u001a\u00020;2\b\u0010<\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010=\u001a\u00020>HÖ\u0001J\t\u0010?\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0014\u0010\u0006\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0014\u0010\b\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0014\u0010\t\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0014\u0010\n\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u0014\u0010\u000b\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017R\u0014\u0010\f\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0017R\u0014\u0010\r\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0017R\u0014\u0010\u000e\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0017R\u0014\u0010\u000f\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0017R\u0014\u0010\u0010\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0017R\u0014\u0010\u0011\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0017R\u0014\u0010\u0012\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0017R\u0014\u0010\u0013\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0017¨\u0006@"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ResortCommunicationSection;", "", "title", "", "titleAccessibility", ResortConfigurationModel.MB_DESC_KEY, "additionalInformation", "emailPlaceHolder", "phonePlaceHolder", "mobileInfoAvailability", "mobileInfoRates", "reviewEmailTitle", "reviewPhoneTitle", "reviewNoEmailTitle", "reviewNoPhoneTitle", "privacyPolicy", "privacyPolicyLink", "emptyError", "invalidPhone", "invalidEmail", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getTitleAccessibility", "getDescription", "getAdditionalInformation", "getEmailPlaceHolder", "getPhonePlaceHolder", "getMobileInfoAvailability", "getMobileInfoRates", "getReviewEmailTitle", "getReviewPhoneTitle", "getReviewNoEmailTitle", "getReviewNoPhoneTitle", "getPrivacyPolicy", "getPrivacyPolicyLink", "getEmptyError", "getInvalidPhone", "getInvalidEmail", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class ResortCommunicationSection {
    public static final int $stable = 0;

    @NotNull
    private final String additionalInformation;

    @NotNull
    private final String description;

    @NotNull
    private final String emailPlaceHolder;

    @NotNull
    private final String emptyError;

    @NotNull
    private final String invalidEmail;

    @NotNull
    private final String invalidPhone;

    @NotNull
    private final String mobileInfoAvailability;

    @NotNull
    private final String mobileInfoRates;

    @NotNull
    private final String phonePlaceHolder;

    @NotNull
    private final String privacyPolicy;

    @NotNull
    private final String privacyPolicyLink;

    @NotNull
    private final String reviewEmailTitle;

    @NotNull
    private final String reviewNoEmailTitle;

    @NotNull
    private final String reviewNoPhoneTitle;

    @NotNull
    private final String reviewPhoneTitle;

    @NotNull
    private final String title;

    @NotNull
    private final String titleAccessibility;

    public ResortCommunicationSection() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 131071, null);
    }

    public static /* synthetic */ ResortCommunicationSection copy$default(ResortCommunicationSection resortCommunicationSection, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, int i, Object obj) {
        if (obj == null) {
            return resortCommunicationSection.copy((i & 1) != 0 ? resortCommunicationSection.getTitle() : str, (i & 2) != 0 ? resortCommunicationSection.getTitleAccessibility() : str2, (i & 4) != 0 ? resortCommunicationSection.getDescription() : str3, (i & 8) != 0 ? resortCommunicationSection.getAdditionalInformation() : str4, (i & 16) != 0 ? resortCommunicationSection.getEmailPlaceHolder() : str5, (i & 32) != 0 ? resortCommunicationSection.getPhonePlaceHolder() : str6, (i & 64) != 0 ? resortCommunicationSection.getMobileInfoAvailability() : str7, (i & Gestures.TYPE_LONG_PRESS) != 0 ? resortCommunicationSection.getMobileInfoRates() : str8, (i & 256) != 0 ? resortCommunicationSection.getReviewEmailTitle() : str9, (i & 512) != 0 ? resortCommunicationSection.getReviewPhoneTitle() : str10, (i & 1024) != 0 ? resortCommunicationSection.getReviewNoEmailTitle() : str11, (i & 2048) != 0 ? resortCommunicationSection.getReviewNoPhoneTitle() : str12, (i & 4096) != 0 ? resortCommunicationSection.getPrivacyPolicy() : str13, (i & 8192) != 0 ? resortCommunicationSection.getPrivacyPolicyLink() : str14, (i & 16384) != 0 ? resortCommunicationSection.getEmptyError() : str15, (i & 32768) != 0 ? resortCommunicationSection.getInvalidPhone() : str16, (i & 65536) != 0 ? resortCommunicationSection.getInvalidEmail() : str17);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
    }

    @NotNull
    public final String component1() {
        return getTitle();
    }

    @NotNull
    public final String component10() {
        return getReviewPhoneTitle();
    }

    @NotNull
    public final String component11() {
        return getReviewNoEmailTitle();
    }

    @NotNull
    public final String component12() {
        return getReviewNoPhoneTitle();
    }

    @NotNull
    public final String component13() {
        return getPrivacyPolicy();
    }

    @NotNull
    public final String component14() {
        return getPrivacyPolicyLink();
    }

    @NotNull
    public final String component15() {
        return getEmptyError();
    }

    @NotNull
    public final String component16() {
        return getInvalidPhone();
    }

    @NotNull
    public final String component17() {
        return getInvalidEmail();
    }

    @NotNull
    public final String component2() {
        return getTitleAccessibility();
    }

    @NotNull
    public final String component3() {
        return getDescription();
    }

    @NotNull
    public final String component4() {
        return getAdditionalInformation();
    }

    @NotNull
    public final String component5() {
        return getEmailPlaceHolder();
    }

    @NotNull
    public final String component6() {
        return getPhonePlaceHolder();
    }

    @NotNull
    public final String component7() {
        return getMobileInfoAvailability();
    }

    @NotNull
    public final String component8() {
        return getMobileInfoRates();
    }

    @NotNull
    public final String component9() {
        return getReviewEmailTitle();
    }

    @NotNull
    public final ResortCommunicationSection copy(@NotNull String title, @NotNull String titleAccessibility, @NotNull String description, @NotNull String additionalInformation, @NotNull String emailPlaceHolder, @NotNull String phonePlaceHolder, @NotNull String mobileInfoAvailability, @NotNull String mobileInfoRates, @NotNull String reviewEmailTitle, @NotNull String reviewPhoneTitle, @NotNull String reviewNoEmailTitle, @NotNull String reviewNoPhoneTitle, @NotNull String privacyPolicy, @NotNull String privacyPolicyLink, @NotNull String emptyError, @NotNull String invalidPhone, @NotNull String invalidEmail) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(titleAccessibility, "titleAccessibility");
        Intrinsics.checkNotNullParameter(description, ResortConfigurationModel.MB_DESC_KEY);
        Intrinsics.checkNotNullParameter(additionalInformation, "additionalInformation");
        Intrinsics.checkNotNullParameter(emailPlaceHolder, "emailPlaceHolder");
        Intrinsics.checkNotNullParameter(phonePlaceHolder, "phonePlaceHolder");
        Intrinsics.checkNotNullParameter(mobileInfoAvailability, "mobileInfoAvailability");
        Intrinsics.checkNotNullParameter(mobileInfoRates, "mobileInfoRates");
        Intrinsics.checkNotNullParameter(reviewEmailTitle, "reviewEmailTitle");
        Intrinsics.checkNotNullParameter(reviewPhoneTitle, "reviewPhoneTitle");
        Intrinsics.checkNotNullParameter(reviewNoEmailTitle, "reviewNoEmailTitle");
        Intrinsics.checkNotNullParameter(reviewNoPhoneTitle, "reviewNoPhoneTitle");
        Intrinsics.checkNotNullParameter(privacyPolicy, "privacyPolicy");
        Intrinsics.checkNotNullParameter(privacyPolicyLink, "privacyPolicyLink");
        Intrinsics.checkNotNullParameter(emptyError, "emptyError");
        Intrinsics.checkNotNullParameter(invalidPhone, "invalidPhone");
        Intrinsics.checkNotNullParameter(invalidEmail, "invalidEmail");
        return new ResortCommunicationSection(title, titleAccessibility, description, additionalInformation, emailPlaceHolder, phonePlaceHolder, mobileInfoAvailability, mobileInfoRates, reviewEmailTitle, reviewPhoneTitle, reviewNoEmailTitle, reviewNoPhoneTitle, privacyPolicy, privacyPolicyLink, emptyError, invalidPhone, invalidEmail);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResortCommunicationSection)) {
            return false;
        }
        ResortCommunicationSection resortCommunicationSection = (ResortCommunicationSection) other;
        return Intrinsics.areEqual(getTitle(), resortCommunicationSection.getTitle()) && Intrinsics.areEqual(getTitleAccessibility(), resortCommunicationSection.getTitleAccessibility()) && Intrinsics.areEqual(getDescription(), resortCommunicationSection.getDescription()) && Intrinsics.areEqual(getAdditionalInformation(), resortCommunicationSection.getAdditionalInformation()) && Intrinsics.areEqual(getEmailPlaceHolder(), resortCommunicationSection.getEmailPlaceHolder()) && Intrinsics.areEqual(getPhonePlaceHolder(), resortCommunicationSection.getPhonePlaceHolder()) && Intrinsics.areEqual(getMobileInfoAvailability(), resortCommunicationSection.getMobileInfoAvailability()) && Intrinsics.areEqual(getMobileInfoRates(), resortCommunicationSection.getMobileInfoRates()) && Intrinsics.areEqual(getReviewEmailTitle(), resortCommunicationSection.getReviewEmailTitle()) && Intrinsics.areEqual(getReviewPhoneTitle(), resortCommunicationSection.getReviewPhoneTitle()) && Intrinsics.areEqual(getReviewNoEmailTitle(), resortCommunicationSection.getReviewNoEmailTitle()) && Intrinsics.areEqual(getReviewNoPhoneTitle(), resortCommunicationSection.getReviewNoPhoneTitle()) && Intrinsics.areEqual(getPrivacyPolicy(), resortCommunicationSection.getPrivacyPolicy()) && Intrinsics.areEqual(getPrivacyPolicyLink(), resortCommunicationSection.getPrivacyPolicyLink()) && Intrinsics.areEqual(getEmptyError(), resortCommunicationSection.getEmptyError()) && Intrinsics.areEqual(getInvalidPhone(), resortCommunicationSection.getInvalidPhone()) && Intrinsics.areEqual(getInvalidEmail(), resortCommunicationSection.getInvalidEmail());
    }

    @NotNull
    public String getAdditionalInformation() {
        return this.additionalInformation;
    }

    @NotNull
    public String getDescription() {
        return this.description;
    }

    @NotNull
    public String getEmailPlaceHolder() {
        return this.emailPlaceHolder;
    }

    @NotNull
    public String getEmptyError() {
        return this.emptyError;
    }

    @NotNull
    public String getInvalidEmail() {
        return this.invalidEmail;
    }

    @NotNull
    public String getInvalidPhone() {
        return this.invalidPhone;
    }

    @NotNull
    public String getMobileInfoAvailability() {
        return this.mobileInfoAvailability;
    }

    @NotNull
    public String getMobileInfoRates() {
        return this.mobileInfoRates;
    }

    @NotNull
    public String getPhonePlaceHolder() {
        return this.phonePlaceHolder;
    }

    @NotNull
    public String getPrivacyPolicy() {
        return this.privacyPolicy;
    }

    @NotNull
    public String getPrivacyPolicyLink() {
        return this.privacyPolicyLink;
    }

    @NotNull
    public String getReviewEmailTitle() {
        return this.reviewEmailTitle;
    }

    @NotNull
    public String getReviewNoEmailTitle() {
        return this.reviewNoEmailTitle;
    }

    @NotNull
    public String getReviewNoPhoneTitle() {
        return this.reviewNoPhoneTitle;
    }

    @NotNull
    public String getReviewPhoneTitle() {
        return this.reviewPhoneTitle;
    }

    @NotNull
    public String getTitle() {
        return this.title;
    }

    @NotNull
    public String getTitleAccessibility() {
        return this.titleAccessibility;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((getTitle().hashCode() * 31) + getTitleAccessibility().hashCode()) * 31) + getDescription().hashCode()) * 31) + getAdditionalInformation().hashCode()) * 31) + getEmailPlaceHolder().hashCode()) * 31) + getPhonePlaceHolder().hashCode()) * 31) + getMobileInfoAvailability().hashCode()) * 31) + getMobileInfoRates().hashCode()) * 31) + getReviewEmailTitle().hashCode()) * 31) + getReviewPhoneTitle().hashCode()) * 31) + getReviewNoEmailTitle().hashCode()) * 31) + getReviewNoPhoneTitle().hashCode()) * 31) + getPrivacyPolicy().hashCode()) * 31) + getPrivacyPolicyLink().hashCode()) * 31) + getEmptyError().hashCode()) * 31) + getInvalidPhone().hashCode()) * 31) + getInvalidEmail().hashCode();
    }

    @NotNull
    public String toString() {
        return "ResortCommunicationSection(title=" + getTitle() + ", titleAccessibility=" + getTitleAccessibility() + ", description=" + getDescription() + ", additionalInformation=" + getAdditionalInformation() + ", emailPlaceHolder=" + getEmailPlaceHolder() + ", phonePlaceHolder=" + getPhonePlaceHolder() + ", mobileInfoAvailability=" + getMobileInfoAvailability() + ", mobileInfoRates=" + getMobileInfoRates() + ", reviewEmailTitle=" + getReviewEmailTitle() + ", reviewPhoneTitle=" + getReviewPhoneTitle() + ", reviewNoEmailTitle=" + getReviewNoEmailTitle() + ", reviewNoPhoneTitle=" + getReviewNoPhoneTitle() + ", privacyPolicy=" + getPrivacyPolicy() + ", privacyPolicyLink=" + getPrivacyPolicyLink() + ", emptyError=" + getEmptyError() + ", invalidPhone=" + getInvalidPhone() + ", invalidEmail=" + getInvalidEmail() + ")";
    }

    public ResortCommunicationSection(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9, @NotNull String str10, @NotNull String str11, @NotNull String str12, @NotNull String str13, @NotNull String str14, @NotNull String str15, @NotNull String str16, @NotNull String str17) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "titleAccessibility");
        Intrinsics.checkNotNullParameter(str3, ResortConfigurationModel.MB_DESC_KEY);
        Intrinsics.checkNotNullParameter(str4, "additionalInformation");
        Intrinsics.checkNotNullParameter(str5, "emailPlaceHolder");
        Intrinsics.checkNotNullParameter(str6, "phonePlaceHolder");
        Intrinsics.checkNotNullParameter(str7, "mobileInfoAvailability");
        Intrinsics.checkNotNullParameter(str8, "mobileInfoRates");
        Intrinsics.checkNotNullParameter(str9, "reviewEmailTitle");
        Intrinsics.checkNotNullParameter(str10, "reviewPhoneTitle");
        Intrinsics.checkNotNullParameter(str11, "reviewNoEmailTitle");
        Intrinsics.checkNotNullParameter(str12, "reviewNoPhoneTitle");
        Intrinsics.checkNotNullParameter(str13, "privacyPolicy");
        Intrinsics.checkNotNullParameter(str14, "privacyPolicyLink");
        Intrinsics.checkNotNullParameter(str15, "emptyError");
        Intrinsics.checkNotNullParameter(str16, "invalidPhone");
        Intrinsics.checkNotNullParameter(str17, "invalidEmail");
        this.title = str;
        this.titleAccessibility = str2;
        this.description = str3;
        this.additionalInformation = str4;
        this.emailPlaceHolder = str5;
        this.phonePlaceHolder = str6;
        this.mobileInfoAvailability = str7;
        this.mobileInfoRates = str8;
        this.reviewEmailTitle = str9;
        this.reviewPhoneTitle = str10;
        this.reviewNoEmailTitle = str11;
        this.reviewNoPhoneTitle = str12;
        this.privacyPolicy = str13;
        this.privacyPolicyLink = str14;
        this.emptyError = str15;
        this.invalidPhone = str16;
        this.invalidEmail = str17;
    }

    public /* synthetic */ ResortCommunicationSection(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? "" : str6, (i & 64) != 0 ? "" : str7, (i & Gestures.TYPE_LONG_PRESS) != 0 ? "" : str8, (i & 256) != 0 ? "" : str9, (i & 512) != 0 ? "" : str10, (i & 1024) != 0 ? "" : str11, (i & 2048) != 0 ? "" : str12, (i & 4096) != 0 ? "" : str13, (i & 8192) != 0 ? "" : str14, (i & 16384) != 0 ? "" : str15, (i & 32768) != 0 ? "" : str16, (i & 65536) != 0 ? "" : str17);
    }
}

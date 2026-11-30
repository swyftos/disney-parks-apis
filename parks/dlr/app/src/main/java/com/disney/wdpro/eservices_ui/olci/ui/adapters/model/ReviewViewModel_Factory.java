package com.disney.wdpro.eservices_ui.olci.ui.adapters.model;

import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.AdditionalInfo;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PaymentSessionResponse;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PetPolicyInfo;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckInStaticContent;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ReviewViewModel_Factory implements e<ReviewViewModel> {
    private final j<AdditionalInfo> additionalInfoConditionsProvider;
    private final j<String> arrivalDateProvider;
    private final j<String> arrivalTimeLabelProvider;
    private final j<String> arrivalTimeProvider;
    private final j<String> cardExpirationMonthAccessibilityProvider;
    private final j<String> cardExpirationMonthProvider;
    private final j<String> cardExpirationYearAccessibilityProvider;
    private final j<String> cardExpirationYearProvider;
    private final j<Integer> cardLogoDrawableIdProvider;
    private final j<String> cardNameProvider;
    private final j<String> countryCodeProvider;
    private final j<Boolean> editionEnabledProvider;
    private final j<String> emailNotificationProvider;
    private final j<String> firstLineAddressProvider;
    private final j<String> firstRequestProvider;
    private final j<Boolean> hasDpayCardProvider;
    private final j<Boolean> isAllowedMagicBandsOrderModificationProvider;
    private final j<Boolean> isDmeAccommodationProvider;
    private final j<Boolean> isRoomReadyOverLocationProvider;
    private final j<String> lastFourDigitsProvider;
    private final j<String> magicBandsDescriptionProvider;
    private final j<Boolean> magicBandsOptedOutProvider;
    private final j<String> mobileNotificationProvider;
    private final j<CharSequence> notificationsDescriptionProvider;
    private final j<CharSequence> notificationsTermsConditionsProvider;
    private final j<CharSequence> notificationsTitleProvider;
    private final j<CheckInStaticContent> olciStaticContentProvider;
    private final j<PetPolicyInfo> petInfoProvider;
    private final j<Integer> pinsCountProvider;
    private final j<Boolean> pinsEstablishedProvider;
    private final j<Boolean> pinsNotSettedProvider;
    private final j<Integer> pinsToSetCountProvider;
    private final j<String> secondLineAddressProvider;
    private final j<String> secondRequestProvider;
    private final j<Boolean> serviceYouWayOptedInProvider;
    private final j<PaymentSessionResponse> sessionDetailsProvider;
    private final j<Boolean> showDpayViewProvider;
    private final j<String> thirdLineAddressProvider;

    private ReviewViewModel_Factory(j<String> jVar, j<String> jVar2, j<String> jVar3, j<Boolean> jVar4, j<String> jVar5, j<String> jVar6, j<String> jVar7, j<String> jVar8, j<String> jVar9, j<String> jVar10, j<String> jVar11, j<String> jVar12, j<String> jVar13, j<Integer> jVar14, j<String> jVar15, j<String> jVar16, j<String> jVar17, j<Boolean> jVar18, j<String> jVar19, j<String> jVar20, j<Boolean> jVar21, j<CharSequence> jVar22, j<CharSequence> jVar23, j<CharSequence> jVar24, j<Boolean> jVar25, j<String> jVar26, j<Boolean> jVar27, j<AdditionalInfo> jVar28, j<Boolean> jVar29, j<CheckInStaticContent> jVar30, j<Integer> jVar31, j<Integer> jVar32, j<Boolean> jVar33, j<Boolean> jVar34, j<PaymentSessionResponse> jVar35, j<Boolean> jVar36, j<Boolean> jVar37, j<PetPolicyInfo> jVar38) {
        this.arrivalTimeProvider = jVar;
        this.arrivalDateProvider = jVar2;
        this.arrivalTimeLabelProvider = jVar3;
        this.isDmeAccommodationProvider = jVar4;
        this.firstLineAddressProvider = jVar5;
        this.secondLineAddressProvider = jVar6;
        this.thirdLineAddressProvider = jVar7;
        this.countryCodeProvider = jVar8;
        this.lastFourDigitsProvider = jVar9;
        this.cardExpirationMonthProvider = jVar10;
        this.cardExpirationYearProvider = jVar11;
        this.cardExpirationMonthAccessibilityProvider = jVar12;
        this.cardExpirationYearAccessibilityProvider = jVar13;
        this.cardLogoDrawableIdProvider = jVar14;
        this.cardNameProvider = jVar15;
        this.firstRequestProvider = jVar16;
        this.secondRequestProvider = jVar17;
        this.isRoomReadyOverLocationProvider = jVar18;
        this.emailNotificationProvider = jVar19;
        this.mobileNotificationProvider = jVar20;
        this.editionEnabledProvider = jVar21;
        this.notificationsTermsConditionsProvider = jVar22;
        this.notificationsTitleProvider = jVar23;
        this.notificationsDescriptionProvider = jVar24;
        this.magicBandsOptedOutProvider = jVar25;
        this.magicBandsDescriptionProvider = jVar26;
        this.serviceYouWayOptedInProvider = jVar27;
        this.additionalInfoConditionsProvider = jVar28;
        this.isAllowedMagicBandsOrderModificationProvider = jVar29;
        this.olciStaticContentProvider = jVar30;
        this.pinsCountProvider = jVar31;
        this.pinsToSetCountProvider = jVar32;
        this.pinsEstablishedProvider = jVar33;
        this.pinsNotSettedProvider = jVar34;
        this.sessionDetailsProvider = jVar35;
        this.showDpayViewProvider = jVar36;
        this.hasDpayCardProvider = jVar37;
        this.petInfoProvider = jVar38;
    }

    public static ReviewViewModel_Factory create(j<String> jVar, j<String> jVar2, j<String> jVar3, j<Boolean> jVar4, j<String> jVar5, j<String> jVar6, j<String> jVar7, j<String> jVar8, j<String> jVar9, j<String> jVar10, j<String> jVar11, j<String> jVar12, j<String> jVar13, j<Integer> jVar14, j<String> jVar15, j<String> jVar16, j<String> jVar17, j<Boolean> jVar18, j<String> jVar19, j<String> jVar20, j<Boolean> jVar21, j<CharSequence> jVar22, j<CharSequence> jVar23, j<CharSequence> jVar24, j<Boolean> jVar25, j<String> jVar26, j<Boolean> jVar27, j<AdditionalInfo> jVar28, j<Boolean> jVar29, j<CheckInStaticContent> jVar30, j<Integer> jVar31, j<Integer> jVar32, j<Boolean> jVar33, j<Boolean> jVar34, j<PaymentSessionResponse> jVar35, j<Boolean> jVar36, j<Boolean> jVar37, j<PetPolicyInfo> jVar38) {
        return new ReviewViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19, jVar20, jVar21, jVar22, jVar23, jVar24, jVar25, jVar26, jVar27, jVar28, jVar29, jVar30, jVar31, jVar32, jVar33, jVar34, jVar35, jVar36, jVar37, jVar38);
    }

    public static ReviewViewModel newInstance(String str, String str2, String str3, boolean z, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, int i, String str13, String str14, String str15, boolean z2, String str16, String str17, boolean z3, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, boolean z4, String str18, Boolean bool, AdditionalInfo additionalInfo, boolean z5, CheckInStaticContent checkInStaticContent, int i2, int i3, boolean z6, boolean z7, PaymentSessionResponse paymentSessionResponse, boolean z8, boolean z9, PetPolicyInfo petPolicyInfo) {
        return new ReviewViewModel(str, str2, str3, z, str4, str5, str6, str7, str8, str9, str10, str11, str12, i, str13, str14, str15, z2, str16, str17, z3, charSequence, charSequence2, charSequence3, z4, str18, bool, additionalInfo, z5, checkInStaticContent, i2, i3, z6, z7, paymentSessionResponse, z8, z9, petPolicyInfo);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ReviewViewModel m275get() {
        return newInstance((String) this.arrivalTimeProvider.get(), (String) this.arrivalDateProvider.get(), (String) this.arrivalTimeLabelProvider.get(), ((Boolean) this.isDmeAccommodationProvider.get()).booleanValue(), (String) this.firstLineAddressProvider.get(), (String) this.secondLineAddressProvider.get(), (String) this.thirdLineAddressProvider.get(), (String) this.countryCodeProvider.get(), (String) this.lastFourDigitsProvider.get(), (String) this.cardExpirationMonthProvider.get(), (String) this.cardExpirationYearProvider.get(), (String) this.cardExpirationMonthAccessibilityProvider.get(), (String) this.cardExpirationYearAccessibilityProvider.get(), ((Integer) this.cardLogoDrawableIdProvider.get()).intValue(), (String) this.cardNameProvider.get(), (String) this.firstRequestProvider.get(), (String) this.secondRequestProvider.get(), ((Boolean) this.isRoomReadyOverLocationProvider.get()).booleanValue(), (String) this.emailNotificationProvider.get(), (String) this.mobileNotificationProvider.get(), ((Boolean) this.editionEnabledProvider.get()).booleanValue(), (CharSequence) this.notificationsTermsConditionsProvider.get(), (CharSequence) this.notificationsTitleProvider.get(), (CharSequence) this.notificationsDescriptionProvider.get(), ((Boolean) this.magicBandsOptedOutProvider.get()).booleanValue(), (String) this.magicBandsDescriptionProvider.get(), (Boolean) this.serviceYouWayOptedInProvider.get(), (AdditionalInfo) this.additionalInfoConditionsProvider.get(), ((Boolean) this.isAllowedMagicBandsOrderModificationProvider.get()).booleanValue(), (CheckInStaticContent) this.olciStaticContentProvider.get(), ((Integer) this.pinsCountProvider.get()).intValue(), ((Integer) this.pinsToSetCountProvider.get()).intValue(), ((Boolean) this.pinsEstablishedProvider.get()).booleanValue(), ((Boolean) this.pinsNotSettedProvider.get()).booleanValue(), (PaymentSessionResponse) this.sessionDetailsProvider.get(), ((Boolean) this.showDpayViewProvider.get()).booleanValue(), ((Boolean) this.hasDpayCardProvider.get()).booleanValue(), (PetPolicyInfo) this.petInfoProvider.get());
    }
}

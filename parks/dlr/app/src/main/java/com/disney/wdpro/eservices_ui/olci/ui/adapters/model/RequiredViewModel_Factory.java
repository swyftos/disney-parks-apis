package com.disney.wdpro.eservices_ui.olci.ui.adapters.model;

import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.AdditionalInfo;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PaymentSessionResponse;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PetPolicyInfo;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckInStaticContent;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class RequiredViewModel_Factory implements e<RequiredViewModel> {
    private final j<AdditionalInfo> additionalInfoConditionsProvider;
    private final j<String> arrivalDateProvider;
    private final j<String> arrivalTimeLabelProvider;
    private final j<String> arrivalTimeProvider;
    private final j<String> defaultArrivalTimeLabelProvider;
    private final j<String> defaultArrivalTimeProvider;
    private final j<Boolean> editionEnabledProvider;
    private final j<String> emailNotificationProvider;
    private final j<Boolean> hasDpayCardProvider;
    private final j<Boolean> hasPreselectedArrivalTimeProvider;
    private final j<Boolean> magicBandsOptedOutProvider;
    private final j<String> mobileNotificationProvider;
    private final j<CharSequence> notificationsDescriptionProvider;
    private final j<CharSequence> notificationsTermsConditionsProvider;
    private final j<CharSequence> notificationsTitleProvider;
    private final j<CheckInStaticContent> olciStaticContentProvider;
    private final j<PetPolicyInfo> petInfoProvider;
    private final j<Integer> pinsCountProvider;
    private final j<Boolean> pinsEstablishedProvider;
    private final j<Boolean> pinsNotSetProvider;
    private final j<Integer> pinsToSetCountProvider;
    private final j<Boolean> serviceYouWayOptedInProvider;
    private final j<PaymentSessionResponse> sessionDetailsProvider;
    private final j<Boolean> showDpayViewProvider;

    private RequiredViewModel_Factory(j<String> jVar, j<String> jVar2, j<String> jVar3, j<String> jVar4, j<String> jVar5, j<Boolean> jVar6, j<Integer> jVar7, j<Integer> jVar8, j<Boolean> jVar9, j<String> jVar10, j<String> jVar11, j<Boolean> jVar12, j<CharSequence> jVar13, j<CharSequence> jVar14, j<CharSequence> jVar15, j<Boolean> jVar16, j<Boolean> jVar17, j<AdditionalInfo> jVar18, j<CheckInStaticContent> jVar19, j<Boolean> jVar20, j<PaymentSessionResponse> jVar21, j<Boolean> jVar22, j<Boolean> jVar23, j<PetPolicyInfo> jVar24) {
        this.arrivalDateProvider = jVar;
        this.arrivalTimeProvider = jVar2;
        this.arrivalTimeLabelProvider = jVar3;
        this.defaultArrivalTimeProvider = jVar4;
        this.defaultArrivalTimeLabelProvider = jVar5;
        this.hasPreselectedArrivalTimeProvider = jVar6;
        this.pinsCountProvider = jVar7;
        this.pinsToSetCountProvider = jVar8;
        this.pinsEstablishedProvider = jVar9;
        this.emailNotificationProvider = jVar10;
        this.mobileNotificationProvider = jVar11;
        this.editionEnabledProvider = jVar12;
        this.notificationsTermsConditionsProvider = jVar13;
        this.notificationsTitleProvider = jVar14;
        this.notificationsDescriptionProvider = jVar15;
        this.magicBandsOptedOutProvider = jVar16;
        this.serviceYouWayOptedInProvider = jVar17;
        this.additionalInfoConditionsProvider = jVar18;
        this.olciStaticContentProvider = jVar19;
        this.pinsNotSetProvider = jVar20;
        this.sessionDetailsProvider = jVar21;
        this.showDpayViewProvider = jVar22;
        this.hasDpayCardProvider = jVar23;
        this.petInfoProvider = jVar24;
    }

    public static RequiredViewModel_Factory create(j<String> jVar, j<String> jVar2, j<String> jVar3, j<String> jVar4, j<String> jVar5, j<Boolean> jVar6, j<Integer> jVar7, j<Integer> jVar8, j<Boolean> jVar9, j<String> jVar10, j<String> jVar11, j<Boolean> jVar12, j<CharSequence> jVar13, j<CharSequence> jVar14, j<CharSequence> jVar15, j<Boolean> jVar16, j<Boolean> jVar17, j<AdditionalInfo> jVar18, j<CheckInStaticContent> jVar19, j<Boolean> jVar20, j<PaymentSessionResponse> jVar21, j<Boolean> jVar22, j<Boolean> jVar23, j<PetPolicyInfo> jVar24) {
        return new RequiredViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19, jVar20, jVar21, jVar22, jVar23, jVar24);
    }

    public static RequiredViewModel newInstance(String str, String str2, String str3, String str4, String str5, boolean z, int i, int i2, boolean z2, String str6, String str7, boolean z3, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, boolean z4, Boolean bool, AdditionalInfo additionalInfo, CheckInStaticContent checkInStaticContent, boolean z5, PaymentSessionResponse paymentSessionResponse, boolean z6, boolean z7, PetPolicyInfo petPolicyInfo) {
        return new RequiredViewModel(str, str2, str3, str4, str5, z, i, i2, z2, str6, str7, z3, charSequence, charSequence2, charSequence3, z4, bool, additionalInfo, checkInStaticContent, z5, paymentSessionResponse, z6, z7, petPolicyInfo);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public RequiredViewModel m274get() {
        return newInstance((String) this.arrivalDateProvider.get(), (String) this.arrivalTimeProvider.get(), (String) this.arrivalTimeLabelProvider.get(), (String) this.defaultArrivalTimeProvider.get(), (String) this.defaultArrivalTimeLabelProvider.get(), ((Boolean) this.hasPreselectedArrivalTimeProvider.get()).booleanValue(), ((Integer) this.pinsCountProvider.get()).intValue(), ((Integer) this.pinsToSetCountProvider.get()).intValue(), ((Boolean) this.pinsEstablishedProvider.get()).booleanValue(), (String) this.emailNotificationProvider.get(), (String) this.mobileNotificationProvider.get(), ((Boolean) this.editionEnabledProvider.get()).booleanValue(), (CharSequence) this.notificationsTermsConditionsProvider.get(), (CharSequence) this.notificationsTitleProvider.get(), (CharSequence) this.notificationsDescriptionProvider.get(), ((Boolean) this.magicBandsOptedOutProvider.get()).booleanValue(), (Boolean) this.serviceYouWayOptedInProvider.get(), (AdditionalInfo) this.additionalInfoConditionsProvider.get(), (CheckInStaticContent) this.olciStaticContentProvider.get(), ((Boolean) this.pinsNotSetProvider.get()).booleanValue(), (PaymentSessionResponse) this.sessionDetailsProvider.get(), ((Boolean) this.showDpayViewProvider.get()).booleanValue(), ((Boolean) this.hasDpayCardProvider.get()).booleanValue(), (PetPolicyInfo) this.petInfoProvider.get());
    }
}

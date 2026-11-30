package com.disney.commerce.hkdlcommercelib.features.membership.domain;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.commerce.hkdlcommercelib.constants.AutomationID;
import com.disney.commerce.hkdlcommercelib.domain.TranslationUseCase;
import com.disney.commerce.hkdlcommercelib.domain.entity.EligibilityEntity;
import com.disney.commerce.hkdlcommercelib.domain.entity.VoucherEntity;
import com.disney.commerce.hkdlcommercelib.extensions.OnePlatformUiConfigExtKt;
import com.disney.commerce.hkdlcommercelib.extensions.StringXKt;
import com.disney.commerce.hkdlcommercelib.extensions.ViewXKt;
import com.disney.commerce.hkdlcommercelib.features.membership.data.ProfileRoleBenefitsRepository;
import com.disney.commerce.hkdlcommercelib.features.membership.data.RemoteProfileRoleBenefitsDataSource;
import com.disney.commerce.hkdlcommercelib.features.membership.data.response.BenefitResponse;
import com.disney.commerce.hkdlcommercelib.features.membership.data.response.CardResponse;
import com.disney.commerce.hkdlcommercelib.features.membership.data.response.DiscountResponse;
import com.disney.commerce.hkdlcommercelib.features.membership.data.response.EntitlementResponse;
import com.disney.commerce.hkdlcommercelib.features.membership.data.response.ProfileRoleBenefitsResponse;
import com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipDiscountSectionDisplayModel;
import com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipDisplayModel;
import com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipEntitlementSectionDisplayModel;
import com.disney.commerce.hkdlcommercelib.features.voucher.DiscountItemAccessibility;
import com.disney.commerce.hkdlcommercelib.features.voucher.DiscountItemDisplayModel;
import com.disney.commerce.hkdlcommercelib.features.voucher.DiscountOfferAccessibility;
import com.disney.commerce.hkdlcommercelib.features.voucher.DiscountOfferDisplayModel;
import com.disney.commerce.hkdlcommercelib.features.voucher.VoucherFragmentV2;
import com.disney.commerce.hkdlcommercelib.models.responses.EligibilityResponse;
import com.disney.hkdlcore.data.model.OnePlatformListing;
import com.disney.hkdlcore.data.model.OnePlatformUiConfig;
import com.disney.hkdlcore.domain.UiConfigUseCase;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ4\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001bH\u0086@¢\u0006\u0002\u0010\u001dJ*\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001b2\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001b2\b\u0010 \u001a\u0004\u0018\u00010!H\u0002J,\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001b2\u0006\u0010#\u001a\u00020$2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010 \u001a\u0004\u0018\u00010!H\u0002J\u0010\u0010%\u001a\u0004\u0018\u00010\u00192\u0006\u0010&\u001a\u00020\u0017J\u0010\u0010'\u001a\u0004\u0018\u00010\u00192\u0006\u0010(\u001a\u00020\u0017J\u001c\u0010)\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001b2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001bJ\"\u0010+\u001a\u00020,2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bJ\u0006\u0010/\u001a\u000200R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u00061"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/membership/domain/MembershipUseCase;", C4Constants.LogDomain.DEFAULT, "profileRoleBenefitsRepository", "Lcom/disney/commerce/hkdlcommercelib/features/membership/data/ProfileRoleBenefitsRepository;", "uiConfigUseCase", "Lcom/disney/hkdlcore/domain/UiConfigUseCase;", "translationUseCase", "Lcom/disney/commerce/hkdlcommercelib/domain/TranslationUseCase;", "discountUseCase", "Lcom/disney/commerce/hkdlcommercelib/features/membership/domain/DiscountUseCase;", "<init>", "(Lcom/disney/commerce/hkdlcommercelib/features/membership/data/ProfileRoleBenefitsRepository;Lcom/disney/hkdlcore/domain/UiConfigUseCase;Lcom/disney/commerce/hkdlcommercelib/domain/TranslationUseCase;Lcom/disney/commerce/hkdlcommercelib/features/membership/domain/DiscountUseCase;)V", "getProfileRoleBenefitsRepository", "()Lcom/disney/commerce/hkdlcommercelib/features/membership/data/ProfileRoleBenefitsRepository;", "getUiConfigUseCase", "()Lcom/disney/hkdlcore/domain/UiConfigUseCase;", "getTranslationUseCase", "()Lcom/disney/commerce/hkdlcommercelib/domain/TranslationUseCase;", "getDiscountUseCase", "()Lcom/disney/commerce/hkdlcommercelib/features/membership/domain/DiscountUseCase;", "getMembershipDisplayModel", "Lcom/disney/commerce/hkdlcommercelib/features/membership/presentation/MembershipDisplayModel;", VoucherFragmentV2.BUNDLE_KEY_LISTING_ID, C4Constants.LogDomain.DEFAULT, "checkoutSelectedCard", "Lcom/disney/commerce/hkdlcommercelib/features/membership/data/response/CardResponse;", "checkoutEntitlementList", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/domain/entity/VoucherEntity;", "(Ljava/lang/String;Lcom/disney/commerce/hkdlcommercelib/features/membership/data/response/CardResponse;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getEntitlementDisplayItemList", "Lcom/disney/commerce/hkdlcommercelib/features/voucher/DiscountItemDisplayModel;", "response", "Lcom/disney/commerce/hkdlcommercelib/features/membership/data/response/ProfileRoleBenefitsResponse;", "getDiscountDisplayItemList", "isSelectedEntitlement", C4Constants.LogDomain.DEFAULT, "getCardByCardNumber", "cardNumber", "getCardByVoucherCode", "voucherCode", "getVoucherEntityBySelectedItem", "selectedItemList", "getRemovedDiscountEntityCount", C4Constants.LogDomain.DEFAULT, "previousDisplayList", "currentDisplayList", "cleanCacheData", C4Constants.LogDomain.DEFAULT, "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nMembershipUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MembershipUseCase.kt\ncom/disney/commerce/hkdlcommercelib/features/membership/domain/MembershipUseCase\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,319:1\n1573#2:320\n1604#2,3:321\n295#2,2:324\n1573#2:326\n1604#2,3:327\n295#2,2:330\n1607#2:332\n1607#2:333\n1573#2:334\n1604#2,4:335\n295#2,2:339\n295#2,2:341\n774#2:343\n865#2:344\n1761#2,3:345\n866#2:348\n1563#2:349\n1634#2,2:350\n295#2,2:352\n774#2:354\n865#2:355\n1761#2,3:356\n866#2:359\n1636#2:360\n1563#2:361\n1634#2,2:362\n1563#2:364\n1634#2,3:365\n1636#2:368\n1563#2:369\n1634#2,2:370\n1563#2:372\n1634#2,3:373\n1636#2:376\n1563#2:377\n1634#2,2:378\n1563#2:380\n1634#2,3:381\n1636#2:384\n774#2:385\n865#2,2:386\n*S KotlinDebug\n*F\n+ 1 MembershipUseCase.kt\ncom/disney/commerce/hkdlcommercelib/features/membership/domain/MembershipUseCase\n*L\n95#1:320\n95#1:321,3\n98#1:324,2\n109#1:326\n109#1:327,3\n112#1:330,2\n109#1:332\n95#1:333\n156#1:334\n156#1:335,4\n232#1:339,2\n245#1:341,2\n261#1:343\n261#1:344\n263#1:345,3\n261#1:348\n264#1:349\n264#1:350,2\n267#1:352,2\n270#1:354\n270#1:355\n271#1:356,3\n270#1:359\n264#1:360\n277#1:361\n277#1:362,2\n281#1:364\n281#1:365,3\n277#1:368\n297#1:369\n297#1:370,2\n298#1:372\n298#1:373,3\n297#1:376\n301#1:377\n301#1:378,2\n302#1:380\n302#1:381,3\n301#1:384\n306#1:385\n306#1:386,2\n*E\n"})
public final class MembershipUseCase {
    public static final int $stable = 8;
    private final DiscountUseCase discountUseCase;
    private final ProfileRoleBenefitsRepository profileRoleBenefitsRepository;
    private final TranslationUseCase translationUseCase;
    private final UiConfigUseCase uiConfigUseCase;

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.membership.domain.MembershipUseCase$getMembershipDisplayModel$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/commerce/hkdlcommercelib/features/membership/presentation/MembershipDisplayModel;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/commerce/hkdlcommercelib/features/membership/presentation/MembershipDisplayModel;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.membership.domain.MembershipUseCase$getMembershipDisplayModel$2", f = "MembershipUseCase.kt", i = {0, 0}, l = {42}, m = "invokeSuspend", n = {"config", RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE}, s = {"L$0", "L$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nMembershipUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MembershipUseCase.kt\ncom/disney/commerce/hkdlcommercelib/features/membership/domain/MembershipUseCase$getMembershipDisplayModel$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,319:1\n2746#2,3:320\n*S KotlinDebug\n*F\n+ 1 MembershipUseCase.kt\ncom/disney/commerce/hkdlcommercelib/features/membership/domain/MembershipUseCase$getMembershipDisplayModel$2\n*L\n47#1:320,3\n*E\n"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super MembershipDisplayModel>, Object> {
        final /* synthetic */ List<VoucherEntity> $checkoutEntitlementList;
        final /* synthetic */ CardResponse $checkoutSelectedCard;
        final /* synthetic */ String $listingId;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, List<VoucherEntity> list, CardResponse cardResponse, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$listingId = str;
            this.$checkoutEntitlementList = list;
            this.$checkoutSelectedCard = cardResponse;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MembershipUseCase.this.new AnonymousClass2(this.$listingId, this.$checkoutEntitlementList, this.$checkoutSelectedCard, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            String storeCode;
            boolean z;
            List<EntitlementResponse> entitlements;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OnePlatformUiConfig uiConfig = MembershipUseCase.this.getUiConfigUseCase().getUiConfig();
                if (uiConfig == null) {
                    throw new IllegalArgumentException("Configuration not found");
                }
                OnePlatformListing uiConfigByListingId = OnePlatformUiConfigExtKt.getUiConfigByListingId(uiConfig, this.$listingId);
                if (uiConfigByListingId == null || (storeCode = uiConfigByListingId.getStoreCode()) == null) {
                    throw new IllegalArgumentException("Store code not found");
                }
                ProfileRoleBenefitsRepository profileRoleBenefitsRepository = MembershipUseCase.this.getProfileRoleBenefitsRepository();
                this.L$0 = SpillingKt.nullOutSpilledVariable(uiConfig);
                this.L$1 = SpillingKt.nullOutSpilledVariable(storeCode);
                this.label = 1;
                obj = profileRoleBenefitsRepository.getProfileRoleBenefits(storeCode, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            ProfileRoleBenefitsResponse profileRoleBenefitsResponse = (ProfileRoleBenefitsResponse) obj;
            List<DiscountResponse> discounts = profileRoleBenefitsResponse != null ? profileRoleBenefitsResponse.getDiscounts() : null;
            boolean z2 = discounts == null || discounts.isEmpty();
            if (profileRoleBenefitsResponse == null || (entitlements = profileRoleBenefitsResponse.getEntitlements()) == null) {
                z = false;
            } else {
                List<EntitlementResponse> list = entitlements;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator<T> it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (!((EntitlementResponse) it.next()).getEligibilities().isEmpty()) {
                                z = false;
                            }
                        }
                    }
                }
                z = true;
            }
            MembershipUseCase membershipUseCase = MembershipUseCase.this;
            List<VoucherEntity> list2 = this.$checkoutEntitlementList;
            List discountDisplayItemList = membershipUseCase.getDiscountDisplayItemList(list2 != null && (list2.isEmpty() ^ true), this.$checkoutSelectedCard, profileRoleBenefitsResponse);
            List<DiscountItemDisplayModel> entitlementDisplayItemList = MembershipUseCase.this.getEntitlementDisplayItemList(this.$checkoutEntitlementList, profileRoleBenefitsResponse);
            return new MembershipDisplayModel(new MembershipDiscountSectionDisplayModel(MembershipUseCase.this.getTranslationUseCase().localize("membership_offer.description.discount.text"), discountDisplayItemList, z2 ? MembershipUseCase.this.getTranslationUseCase().localize("membership_offer.description.no_discount.text") : null), new MembershipEntitlementSectionDisplayModel(MembershipUseCase.this.getTranslationUseCase().localize("membership_offer.description.entitlement.text"), z ? null : MembershipUseCase.this.getTranslationUseCase().localize("membership_offer.label.select_all_entitlement.text"), MembershipUseCase.this.getDiscountUseCase().getToggleAllCheckboxRes(entitlementDisplayItemList), entitlementDisplayItemList, z ? MembershipUseCase.this.getTranslationUseCase().localize("membership_offer.description.no_entitlement.text") : null));
        }

        public final Object invoke(p0 p0Var, Continuation<? super MembershipDisplayModel> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public MembershipUseCase(ProfileRoleBenefitsRepository profileRoleBenefitsRepository, UiConfigUseCase uiConfigUseCase, TranslationUseCase translationUseCase, DiscountUseCase discountUseCase) {
        Intrinsics.checkNotNullParameter(profileRoleBenefitsRepository, "profileRoleBenefitsRepository");
        Intrinsics.checkNotNullParameter(uiConfigUseCase, "uiConfigUseCase");
        Intrinsics.checkNotNullParameter(translationUseCase, "translationUseCase");
        Intrinsics.checkNotNullParameter(discountUseCase, "discountUseCase");
        this.profileRoleBenefitsRepository = profileRoleBenefitsRepository;
        this.uiConfigUseCase = uiConfigUseCase;
        this.translationUseCase = translationUseCase;
        this.discountUseCase = discountUseCase;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<DiscountItemDisplayModel> getDiscountDisplayItemList(boolean isSelectedEntitlement, CardResponse checkoutSelectedCard, ProfileRoleBenefitsResponse response) {
        List<DiscountResponse> discounts;
        BenefitResponse benefitResponse;
        if (response == null || (discounts = response.getDiscounts()) == null) {
            return null;
        }
        List<DiscountResponse> list = discounts;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            DiscountResponse discountResponse = (DiscountResponse) obj;
            String cardCategory = discountResponse.getCardCategory();
            Locale locale = Locale.ROOT;
            String lowerCase = cardCategory.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            String lowerCase2 = discountResponse.getCardTier().toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            boolean z = discountResponse.isAllowBenefit() && !discountResponse.getBenefits().isEmpty();
            Map mapMapOf = MapsKt.mapOf(TuplesKt.to("{# of items}", String.valueOf(i)));
            String cardNumber = discountResponse.getCardNumber();
            String strLocalize = this.translationUseCase.localize("membership_discount.image.discount_" + lowerCase + "_" + lowerCase2 + ".url");
            Integer numValueOf = Integer.valueOf(R.drawable.icon_card_placeholder);
            String strLocalize2 = this.translationUseCase.localize("membership_discount.label.discount_" + lowerCase + "_" + lowerCase2 + ".text");
            String strLocalize3 = discountResponse.isPrimary() ? this.translationUseCase.localize("membership_offer.label.primary_card.text") : null;
            String cardNumber2 = discountResponse.getCardNumber();
            String cardNumber3 = discountResponse.getCardNumber();
            int i3 = R.drawable.icon_radio_selected;
            int i4 = R.drawable.icon_radio_unselected;
            String strLocalize4 = z ? null : this.translationUseCase.localize("membership_offer.label.not_applicable.text");
            String discountName = (!z || (benefitResponse = (BenefitResponse) CollectionsKt.firstOrNull(discountResponse.getBenefits())) == null) ? null : benefitResponse.getDiscountName();
            boolean zIsPrimary = isSelectedEntitlement ? discountResponse.isPrimary() : Intrinsics.areEqual(discountResponse.getCardNumber(), checkoutSelectedCard != null ? checkoutSelectedCard.getCardNumber() : null);
            String strApplyValue = ViewXKt.applyValue(AutomationID.MEMBERSHIP_OFFER_DISCOUNT_RADIO_BTN_NO_OF_ITEMS, mapMapOf);
            AutomationID automationID = AutomationID.MEMBERSHIP_OFFER_DISCOUNT_TEXT_NO_OF_ITEMS_OFFER_NAME;
            arrayList.add(new DiscountItemDisplayModel(cardNumber, strLocalize, numValueOf, strLocalize2, strLocalize3, cardNumber2, null, CollectionsKt.listOf(new DiscountOfferDisplayModel(cardNumber3, strLocalize4, discountName, null, zIsPrimary, z, i3, i4, new DiscountOfferAccessibility(strApplyValue, ViewXKt.applyValue(automationID, mapMapOf), ViewXKt.applyValue(automationID, mapMapOf), ViewXKt.applyValue(AutomationID.MEMBERSHIP_OFFER_DISCOUNT_TEXT_NO_OF_ITEMS_NO_OFFER_AVAILABLE, mapMapOf)), 8, null)), new DiscountItemAccessibility(ViewXKt.applyValue(AutomationID.MEMBERSHIP_OFFER_DISCOUNT_IMAGE_NO_OF_ITEMS_CARD, mapMapOf), ViewXKt.applyValue(AutomationID.MEMBERSHIP_OFFER_DISCOUNT_TEXT_NO_OF_ITEMS_CARD_NAME, mapMapOf), ViewXKt.applyValue(AutomationID.MEMBERSHIP_OFFER_DISCOUNT_TEXT_NO_OF_ITEMS_CARD_NUMBER, mapMapOf), ViewXKt.applyValue(AutomationID.MEMBERSHIP_OFFER_DISCOUNT_TEXT_NO_OF_ITEMS_IS_PRIMARY, mapMapOf), null, 16, null)));
            i = i2;
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<DiscountItemDisplayModel> getEntitlementDisplayItemList(List<VoucherEntity> checkoutEntitlementList, ProfileRoleBenefitsResponse response) {
        List<EntitlementResponse> entitlements;
        VoucherEntity voucherEntity;
        Iterator it;
        EligibilityEntity eligibilityEntity;
        List<EligibilityEntity> eligibilityList;
        Object next;
        Object next2;
        if (response == null || (entitlements = response.getEntitlements()) == null) {
            return null;
        }
        List<EntitlementResponse> list = entitlements;
        int i = 10;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it2 = list.iterator();
        int i2 = 0;
        while (it2.hasNext()) {
            Object next3 = it2.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            EntitlementResponse entitlementResponse = (EntitlementResponse) next3;
            String lowerCase = entitlementResponse.getCardCategory().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (checkoutEntitlementList != null) {
                Iterator<T> it3 = checkoutEntitlementList.iterator();
                do {
                    if (!it3.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it3.next();
                } while (!Intrinsics.areEqual(((VoucherEntity) next2).getCode(), entitlementResponse.getVoucherCode()));
                voucherEntity = (VoucherEntity) next2;
            } else {
                voucherEntity = null;
            }
            Map mapMapOf = MapsKt.mapOf(TuplesKt.to("{# of items}", String.valueOf(i2)));
            String voucherCode = entitlementResponse.getVoucherCode();
            String strLocalize = this.translationUseCase.localize("membership_discount.image.discount_" + lowerCase + "_.url");
            String strLocalize2 = this.translationUseCase.localize("membership_discount.label.entitlement_" + lowerCase + "_.text");
            String cardNumber = entitlementResponse.getCardNumber();
            List<EligibilityResponse> eligibilities = entitlementResponse.getEligibilities();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(eligibilities, i));
            Iterator it4 = eligibilities.iterator();
            int i4 = 0;
            while (it4.hasNext()) {
                Object next4 = it4.next();
                int i5 = i4 + 1;
                if (i4 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                EligibilityResponse eligibilityResponse = (EligibilityResponse) next4;
                if (voucherEntity == null || (eligibilityList = voucherEntity.getEligibilityList()) == null) {
                    it = it4;
                    eligibilityEntity = null;
                } else {
                    Iterator<T> it5 = eligibilityList.iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            it = it4;
                            next = null;
                            break;
                        }
                        next = it5.next();
                        it = it4;
                        if (Intrinsics.areEqual(((EligibilityEntity) next).getEligibilityId(), eligibilityResponse.getEligibilityId())) {
                            break;
                        }
                        it4 = it;
                    }
                    eligibilityEntity = (EligibilityEntity) next;
                }
                Map mapMapOf2 = MapsKt.mapOf(new Pair[]{TuplesKt.to("{# of items}", String.valueOf(i2)), TuplesKt.to("{# of entitlement}", String.valueOf(i4))});
                String eligibilityId = eligibilityResponse.getEligibilityId();
                TranslationUseCase translationUseCase = this.translationUseCase;
                String eligibilityTypeId = eligibilityResponse.getEligibilityTypeId();
                Iterator it6 = it2;
                StringBuilder sb = new StringBuilder();
                int i6 = i2;
                sb.append("type_id.");
                sb.append(eligibilityTypeId);
                sb.append(".name.text");
                arrayList2.add(new DiscountOfferDisplayModel(eligibilityId, null, translationUseCase.localize(sb.toString()), this.translationUseCase.localize("page_detail.label.voucher_valid_till.text") + " " + StringXKt.yyyyMmDd(eligibilityResponse.getExpiryDate()), eligibilityEntity != null, false, 0, 0, new DiscountOfferAccessibility(ViewXKt.applyValue(AutomationID.MEMBERSHIP_OFFER_ENTITLEMENT_NO_OF_ITEMS_ENTITLEMENT_CHECK_BOX_NO_OF_ENTITLEMENT, mapMapOf2), ViewXKt.applyValue(AutomationID.MEMBERSHIP_OFFER_ENTITLEMENT_NO_OF_ITEMS_ENTITLEMENT_TEXT_NO_OF_ENTITLEMENT_NAME, mapMapOf2), ViewXKt.applyValue(AutomationID.MEMBERSHIP_OFFER_ENTITLEMENT_NO_OF_ITEMS_ENTITLEMENT_TEXT_NO_OF_ENTITLEMENT_VALID_TILL, mapMapOf2), null, 8, null), 226, null));
                i4 = i5;
                i2 = i6;
                it4 = it;
                it2 = it6;
            }
            arrayList.add(new DiscountItemDisplayModel(voucherCode, strLocalize, null, strLocalize2, null, cardNumber, null, arrayList2, new DiscountItemAccessibility(ViewXKt.applyValue(AutomationID.MEMBERSHIP_OFFER_ENTITLEMENT_IMAGE_NO_OF_ITEMS_CARD, mapMapOf), ViewXKt.applyValue(AutomationID.MEMBERSHIP_OFFER_ENTITLEMENT_TEXT_NO_OF_ITEMS_CARD_NAME, mapMapOf), ViewXKt.applyValue(AutomationID.MEMBERSHIP_OFFER_ENTITLEMENT_TEXT_NO_OF_ITEMS_CARD_NUMBER, mapMapOf), null, null, 24, null), 20, null));
            i2 = i3;
            i = 10;
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object getMembershipDisplayModel$default(MembershipUseCase membershipUseCase, String str, CardResponse cardResponse, List list, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            cardResponse = null;
        }
        if ((i & 4) != 0) {
            list = null;
        }
        return membershipUseCase.getMembershipDisplayModel(str, cardResponse, list, continuation);
    }

    public final void cleanCacheData() {
        this.profileRoleBenefitsRepository.cleanCacheData();
    }

    public final CardResponse getCardByCardNumber(String cardNumber) {
        Object next;
        String cardCategory;
        Intrinsics.checkNotNullParameter(cardNumber, "cardNumber");
        ProfileRoleBenefitsResponse cachedProfileRoleBenefits = this.profileRoleBenefitsRepository.getProfileRoleBenefitsResponse();
        if (cachedProfileRoleBenefits == null) {
            return null;
        }
        Iterator<T> it = cachedProfileRoleBenefits.getDiscounts().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((DiscountResponse) next).getCardNumber(), cardNumber));
        DiscountResponse discountResponse = (DiscountResponse) next;
        if (discountResponse == null || (cardCategory = discountResponse.getCardCategory()) == null) {
            return null;
        }
        return new CardResponse(cardCategory, discountResponse.getCardNumber());
    }

    public final CardResponse getCardByVoucherCode(String voucherCode) {
        Object next;
        Intrinsics.checkNotNullParameter(voucherCode, "voucherCode");
        ProfileRoleBenefitsResponse cachedProfileRoleBenefits = this.profileRoleBenefitsRepository.getProfileRoleBenefitsResponse();
        if (cachedProfileRoleBenefits == null) {
            return null;
        }
        Iterator<T> it = cachedProfileRoleBenefits.getEntitlements().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((EntitlementResponse) next).getVoucherCode(), voucherCode));
        EntitlementResponse entitlementResponse = (EntitlementResponse) next;
        return new CardResponse(entitlementResponse != null ? entitlementResponse.getCardCategory() : null, entitlementResponse != null ? entitlementResponse.getCardNumber() : null);
    }

    public final DiscountUseCase getDiscountUseCase() {
        return this.discountUseCase;
    }

    public final Object getMembershipDisplayModel(String str, CardResponse cardResponse, List<VoucherEntity> list, Continuation<? super MembershipDisplayModel> continuation) {
        return i.g(g1.b(), new AnonymousClass2(str, list, cardResponse, null), continuation);
    }

    public final ProfileRoleBenefitsRepository getProfileRoleBenefitsRepository() {
        return this.profileRoleBenefitsRepository;
    }

    public final int getRemovedDiscountEntityCount(List<VoucherEntity> previousDisplayList, List<VoucherEntity> currentDisplayList) {
        Intrinsics.checkNotNullParameter(previousDisplayList, "previousDisplayList");
        Intrinsics.checkNotNullParameter(currentDisplayList, "currentDisplayList");
        List<VoucherEntity> list = previousDisplayList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            List<EligibilityEntity> eligibilityList = ((VoucherEntity) it.next()).getEligibilityList();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(eligibilityList, 10));
            Iterator<T> it2 = eligibilityList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((EligibilityEntity) it2.next()).getEligibilityId());
            }
            arrayList.add(arrayList2);
        }
        List listFlatten = CollectionsKt.flatten(arrayList);
        List<VoucherEntity> list2 = currentDisplayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it3 = list2.iterator();
        while (it3.hasNext()) {
            List<EligibilityEntity> eligibilityList2 = ((VoucherEntity) it3.next()).getEligibilityList();
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(eligibilityList2, 10));
            Iterator<T> it4 = eligibilityList2.iterator();
            while (it4.hasNext()) {
                arrayList4.add(((EligibilityEntity) it4.next()).getEligibilityId());
            }
            arrayList3.add(arrayList4);
        }
        List listFlatten2 = CollectionsKt.flatten(arrayList3);
        ArrayList arrayList5 = new ArrayList();
        for (Object obj : listFlatten) {
            if (!listFlatten2.contains((String) obj)) {
                arrayList5.add(obj);
            }
        }
        return arrayList5.size();
    }

    public final TranslationUseCase getTranslationUseCase() {
        return this.translationUseCase;
    }

    public final UiConfigUseCase getUiConfigUseCase() {
        return this.uiConfigUseCase;
    }

    public final List<VoucherEntity> getVoucherEntityBySelectedItem(List<DiscountItemDisplayModel> selectedItemList) {
        Object next;
        List<DiscountOfferDisplayModel> offerDisplayList;
        Intrinsics.checkNotNullParameter(selectedItemList, "selectedItemList");
        ProfileRoleBenefitsResponse cachedProfileRoleBenefits = this.profileRoleBenefitsRepository.getProfileRoleBenefitsResponse();
        if (cachedProfileRoleBenefits == null) {
            return null;
        }
        List<EntitlementResponse> entitlements = cachedProfileRoleBenefits.getEntitlements();
        ArrayList<EntitlementResponse> arrayList = new ArrayList();
        for (Object obj : entitlements) {
            EntitlementResponse entitlementResponse = (EntitlementResponse) obj;
            List<DiscountItemDisplayModel> list = selectedItemList;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(((DiscountItemDisplayModel) it.next()).getId(), entitlementResponse.getVoucherCode())) {
                        arrayList.add(obj);
                        break;
                    }
                }
            }
        }
        ArrayList<EntitlementResponse> arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        for (EntitlementResponse entitlementResponse2 : arrayList) {
            Iterator<T> it2 = selectedItemList.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!Intrinsics.areEqual(((DiscountItemDisplayModel) next).getId(), entitlementResponse2.getVoucherCode()));
            DiscountItemDisplayModel discountItemDisplayModel = (DiscountItemDisplayModel) next;
            List<EligibilityResponse> eligibilities = entitlementResponse2.getEligibilities();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : eligibilities) {
                EligibilityResponse eligibilityResponse = (EligibilityResponse) obj2;
                if (discountItemDisplayModel != null && (offerDisplayList = discountItemDisplayModel.getOfferDisplayList()) != null) {
                    List<DiscountOfferDisplayModel> list2 = offerDisplayList;
                    if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                        Iterator<T> it3 = list2.iterator();
                        while (it3.hasNext()) {
                            if (Intrinsics.areEqual(((DiscountOfferDisplayModel) it3.next()).getId(), eligibilityResponse.getEligibilityId())) {
                                arrayList3.add(obj2);
                                break;
                            }
                        }
                    }
                }
            }
            arrayList2.add(EntitlementResponse.copy$default(entitlementResponse2, null, null, arrayList3, null, null, null, 59, null));
        }
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        for (EntitlementResponse entitlementResponse3 : arrayList2) {
            String voucherCode = entitlementResponse3.getVoucherCode();
            List<EligibilityResponse> eligibilities2 = entitlementResponse3.getEligibilities();
            ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(eligibilities2, 10));
            for (EligibilityResponse eligibilityResponse2 : eligibilities2) {
                arrayList5.add(new EligibilityEntity(eligibilityResponse2.getEligibilityId(), eligibilityResponse2.getExpiryDate(), eligibilityResponse2.getEligibilityTypeId()));
            }
            arrayList4.add(new VoucherEntity(voucherCode, arrayList5));
        }
        return arrayList4;
    }
}

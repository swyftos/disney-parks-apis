package com.disney.commerce.hkdlcommercelib.features.checkout.applyoffer;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.commerce.hkdlcommercelib.constants.AutomationID;
import com.disney.commerce.hkdlcommercelib.domain.TranslationUseCase;
import com.disney.commerce.hkdlcommercelib.domain.entity.EligibilityEntity;
import com.disney.commerce.hkdlcommercelib.domain.entity.VoucherEntity;
import com.disney.commerce.hkdlcommercelib.domain.entity.response.DiscountList;
import com.disney.commerce.hkdlcommercelib.domain.entity.response.PriceSummary;
import com.disney.commerce.hkdlcommercelib.domain.entity.response.PricesCalculateData;
import com.disney.commerce.hkdlcommercelib.extensions.StringXKt;
import com.disney.commerce.hkdlcommercelib.features.membership.data.response.CardResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import u3.h;
import u3.w;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/ApplyOfferUseCase;", C4Constants.LogDomain.DEFAULT, "translationUseCase", "Lcom/disney/commerce/hkdlcommercelib/domain/TranslationUseCase;", "<init>", "(Lcom/disney/commerce/hkdlcommercelib/domain/TranslationUseCase;)V", "getTranslationUseCase", "()Lcom/disney/commerce/hkdlcommercelib/domain/TranslationUseCase;", "getApplyOfferSectionDisplayModel", "Lcom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/ApplyOfferSectionDisplayModel;", "calculateData", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/response/PricesCalculateData;", "voucherList", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/domain/entity/VoucherEntity;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nApplyOfferUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ApplyOfferUseCase.kt\ncom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/ApplyOfferUseCase\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,108:1\n113#2:109\n113#2:110\n1563#3:111\n1634#3,2:112\n1563#3:114\n1634#3,3:115\n1636#3:118\n1563#3:119\n1634#3,3:120\n*S KotlinDebug\n*F\n+ 1 ApplyOfferUseCase.kt\ncom/disney/commerce/hkdlcommercelib/features/checkout/applyoffer/ApplyOfferUseCase\n*L\n33#1:109\n35#1:110\n55#1:111\n55#1:112,2\n56#1:114\n56#1:115,3\n55#1:118\n66#1:119\n66#1:120,3\n*E\n"})
public final class ApplyOfferUseCase {
    public static final int $stable = 8;
    private final TranslationUseCase translationUseCase;

    @Inject
    public ApplyOfferUseCase(TranslationUseCase translationUseCase) {
        Intrinsics.checkNotNullParameter(translationUseCase, "translationUseCase");
        this.translationUseCase = translationUseCase;
    }

    public final ApplyOfferSectionDisplayModel getApplyOfferSectionDisplayModel(PricesCalculateData calculateData, List<VoucherEntity> voucherList) {
        boolean z;
        List listFlatten;
        PriceSummary priceSummary;
        List<DiscountList> discounts;
        Intrinsics.checkNotNullParameter(calculateData, "calculateData");
        if (CollectionsKt.plus(calculateData.getAvailableItems(), calculateData.getUpdatedItems()).isEmpty()) {
            return null;
        }
        boolean z2 = (voucherList == null || voucherList.isEmpty()) ? false : true;
        CardResponse applicableCard = calculateData.getApplicableCard();
        boolean z3 = (applicableCard != null ? applicableCard.getCardCategory() : null) != null;
        boolean z4 = z2 || z3;
        float fH = z4 ? h.h(12) : h.h(16);
        String strLocalize = this.translationUseCase.localize("checkout.title.discount.text");
        long jF = z4 ? w.f(16) : w.f(14);
        long jF2 = z4 ? w.f(24) : w.f(21);
        String strLocalize2 = z4 ? this.translationUseCase.localize("checkout.cta.edit.text") : null;
        int i = 10;
        if (z2) {
            List<VoucherEntity> list = voucherList;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                VoucherEntity voucherEntity = (VoucherEntity) it.next();
                List<EligibilityEntity> eligibilityList = voucherEntity.getEligibilityList();
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(eligibilityList, i));
                Iterator it2 = eligibilityList.iterator();
                while (it2.hasNext()) {
                    EligibilityEntity eligibilityEntity = (EligibilityEntity) it2.next();
                    Iterator it3 = it;
                    arrayList2.add(new ApplyOfferItemDisplayModel(this.translationUseCase.localize("type_id." + eligibilityEntity.getEligibilityTypeId() + ".name.text"), StringXKt.shortenStringWithEllipsis(voucherEntity.getCode())));
                    it = it3;
                    it2 = it2;
                    z3 = z3;
                }
                arrayList.add(arrayList2);
                i = 10;
            }
            z = z3;
            listFlatten = CollectionsKt.flatten(arrayList);
        } else {
            z = z3;
            if (!z || (priceSummary = calculateData.getPriceSummary()) == null || (discounts = priceSummary.getDiscounts()) == null) {
                listFlatten = null;
            } else {
                List<DiscountList> list2 = discounts;
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                Iterator<T> it4 = list2.iterator();
                while (it4.hasNext()) {
                    arrayList3.add(new ApplyOfferItemDisplayModel(((DiscountList) it4.next()).getDiscountName(), null));
                }
                listFlatten = arrayList3;
            }
        }
        return new ApplyOfferSectionDisplayModel(null, z4, fH, strLocalize, 0, jF, jF2, strLocalize2, listFlatten, new ApplyOfferBottomSheetDisplayModel(this.translationUseCase.localize("checkout.title.discount.text"), this.translationUseCase.localize("checkout.description.discount.text"), CollectionsKt.listOf(new ApplyOfferBottomSheetOptionItemDisplayModel[]{new ApplyOfferBottomSheetOptionItemDisplayModel(this.translationUseCase.localize("discount.label.membership_offer.text"), R.drawable.icon_membership_offer_title, new ApplyOfferType.Membership(null, 1, null), new OfferOptionItemAccessibility(AutomationID.OFFERS_BTN_BOTTOM_SHEET_MEMBERSHIP_OFFER.getValue(), AutomationID.OFFERS_BOTTOM_SHEET_TEXT_MEMBERSHIP_OFFER.getValue(), AutomationID.OFFERS_BOTTOM_SHEET_ICON_MEMBERSHIP_OFFER.getValue())), new ApplyOfferBottomSheetOptionItemDisplayModel(this.translationUseCase.localize("discount.label.voucher.text"), R.drawable.icon_voucher_title, ApplyOfferType.Voucher.INSTANCE, new OfferOptionItemAccessibility(AutomationID.OFFERS_BTN_BOTTOM_SHEET_VOUCHER.getValue(), AutomationID.OFFERS_BOTTOM_SHEET_TEXT_VOUCHER.getValue(), AutomationID.OFFERS_BOTTOM_SHEET_ICON_VOUCHER.getValue()))})), z ? this.translationUseCase.localize("checkout.description.applied_discount.text") : null, 0, 2065, null);
    }

    public final TranslationUseCase getTranslationUseCase() {
        return this.translationUseCase;
    }
}

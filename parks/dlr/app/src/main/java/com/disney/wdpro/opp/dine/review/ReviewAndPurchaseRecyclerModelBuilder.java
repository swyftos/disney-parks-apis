package com.disney.wdpro.opp.dine.review;

import com.disney.wdpro.opp.dine.common.OppSession;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.promos.OrderTotalPromoDetails;
import com.disney.wdpro.opp.dine.data.services.util.CollectionUtils;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.product.model.ProductPriceModel;
import com.disney.wdpro.opp.dine.restaurant.utils.ResourceWrapper;
import com.disney.wdpro.opp.dine.review.adapter.BaseAmountChargedToCardDA;
import com.disney.wdpro.opp.dine.review.adapter.BaseLabelAndPriceDA;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import com.disney.wdpro.opp.dine.ui.model.OrderSummaryViewModelWrapper;
import com.disney.wdpro.opp.dine.ui.model.PromotionItemRecyclerModel;
import com.disney.wdpro.opp.dine.util.OppDineUtils;
import com.disney.wdpro.opp.dine.util.OppPriceUtilsKt;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.paymentsui.model.BasicCardDetails;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\rJ\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0010H\u0002J \u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\r2\u0010\u0010\u0016\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0018\u00010\rJ\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0017H\u0002J\u0010\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u0017H\u0002J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001c\u001a\u00020\u0017H\u0002J\u0010\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u0017H\u0002J\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0017H\u0002J\u0010\u0010#\u001a\u00020\u00192\u0006\u0010$\u001a\u00020%H\u0002J4\u0010&\u001a\u0004\u0018\u00010'2\u0006\u0010(\u001a\u00020'2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00150\r2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00170\r2\u0006\u0010+\u001a\u00020,R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006-"}, d2 = {"Lcom/disney/wdpro/opp/dine/review/ReviewAndPurchaseRecyclerModelBuilder;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "oppSession", "Lcom/disney/wdpro/opp/dine/common/OppSession;", "resourceWrapper", "Lcom/disney/wdpro/opp/dine/restaurant/utils/ResourceWrapper;", "<init>", "(Lcom/disney/wdpro/opp/dine/common/OppSession;Lcom/disney/wdpro/opp/dine/restaurant/utils/ResourceWrapper;)V", "getOppSession", "()Lcom/disney/wdpro/opp/dine/common/OppSession;", "getResourceWrapper", "()Lcom/disney/wdpro/opp/dine/restaurant/utils/ResourceWrapper;", "buildPromotionsList", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/review/adapter/BaseLabelAndPriceDA$Model;", "promotions", "Lcom/disney/wdpro/opp/dine/ui/model/PromotionItemRecyclerModel;", "filterAppliedPromos", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "promo", "buildStoredValueCardModel", "Lcom/disney/wdpro/opp/dine/review/adapter/BaseAmountChargedToCardDA$Model;", "storedValueCards", "Lcom/disney/wdpro/paymentsui/model/BasicCardDetails;", "buildStoredValueCardTitle", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "basicCardDetails", "buildRemainingBalanceText", "cardDetails", "calculateRemainingBalanceForSvc", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "buildAmountChargedToSvcText", "buildSvcAccessibilityModel", "Lcom/disney/wdpro/opp/dine/review/adapter/BaseAmountChargedToCardDA$AccessibilityModel;", "storedValueCardDetails", "mapCardTypeEnumToMooPaymentType", "cardTypeEnum", "Lcom/disney/wdpro/payments/models/enums/CardTypeEnum;", "updateStoreValueCardModel", "Lcom/disney/wdpro/opp/dine/ui/model/OrderSummaryViewModelWrapper$Builder;", "orderSummaryBuilder", "currentModel", "currentCardsDetails", "updatedCard", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nReviewAndPurchaseRecyclerModelBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReviewAndPurchaseRecyclerModelBuilder.kt\ncom/disney/wdpro/opp/dine/review/ReviewAndPurchaseRecyclerModelBuilder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,194:1\n774#2:195\n865#2,2:196\n1563#2:198\n1634#2,3:199\n295#2,2:202\n1869#2,2:204\n295#2,2:207\n295#2,2:209\n1#3:206\n*S KotlinDebug\n*F\n+ 1 ReviewAndPurchaseRecyclerModelBuilder.kt\ncom/disney/wdpro/opp/dine/review/ReviewAndPurchaseRecyclerModelBuilder\n*L\n39#1:195\n39#1:196,2\n40#1:198\n40#1:199,3\n54#1:202,2\n75#1:204,2\n167#1:207,2\n175#1:209,2\n*E\n"})
public final class ReviewAndPurchaseRecyclerModelBuilder {
    public static final int $stable = 8;

    @NotNull
    private final OppSession oppSession;

    @NotNull
    private final ResourceWrapper resourceWrapper;

    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CardTypeEnum.values().length];
            try {
                iArr[CardTypeEnum.GIFT_CARD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CardTypeEnum.REWARDS_CARD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public ReviewAndPurchaseRecyclerModelBuilder(@NotNull OppSession oppSession, @NotNull ResourceWrapper resourceWrapper) {
        Intrinsics.checkNotNullParameter(oppSession, "oppSession");
        Intrinsics.checkNotNullParameter(resourceWrapper, "resourceWrapper");
        this.oppSession = oppSession;
        this.resourceWrapper = resourceWrapper;
    }

    private final String buildAmountChargedToSvcText(BasicCardDetails cardDetails) {
        String negativePriceFormat;
        ProductPriceModel priceInDollarsAndCentsFormat = OppDineUtils.getPriceInDollarsAndCentsFormat(OppPriceUtilsKt.toPriceInt(cardDetails.getAppliedAmount()));
        if (cardDetails.getCardType() == CardTypeEnum.REWARDS_CARD) {
            negativePriceFormat = this.resourceWrapper.getNegativeNumberFormat();
            Intrinsics.checkNotNull(negativePriceFormat);
        } else {
            negativePriceFormat = this.resourceWrapper.getNegativePriceFormat();
            Intrinsics.checkNotNull(negativePriceFormat);
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.US, negativePriceFormat, Arrays.copyOf(new Object[]{Integer.valueOf(priceInDollarsAndCentsFormat.getDollarsAbs()), Integer.valueOf(priceInDollarsAndCentsFormat.getCentsAbs())}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final String buildRemainingBalanceText(BasicCardDetails cardDetails) {
        String giftCardRemainingBalanceFormat;
        ProductPriceModel priceInDollarsAndCentsFormat = OppDineUtils.getPriceInDollarsAndCentsFormat(calculateRemainingBalanceForSvc(cardDetails));
        if (cardDetails.getCardType() == CardTypeEnum.REWARDS_CARD) {
            giftCardRemainingBalanceFormat = this.resourceWrapper.getRewardsCardRemainingBalanceFormat();
            Intrinsics.checkNotNull(giftCardRemainingBalanceFormat);
        } else {
            giftCardRemainingBalanceFormat = this.resourceWrapper.getGiftCardRemainingBalanceFormat();
            Intrinsics.checkNotNull(giftCardRemainingBalanceFormat);
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.US, giftCardRemainingBalanceFormat, Arrays.copyOf(new Object[]{Integer.valueOf(priceInDollarsAndCentsFormat.getDollarsAbs()), Integer.valueOf(priceInDollarsAndCentsFormat.getCentsAbs())}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final String buildStoredValueCardTitle(BasicCardDetails basicCardDetails) {
        int i = WhenMappings.$EnumSwitchMapping$0[basicCardDetails.getCardType().ordinal()];
        if (i == 1) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String giftCardLabelFormat = this.resourceWrapper.getGiftCardLabelFormat();
            Intrinsics.checkNotNullExpressionValue(giftCardLabelFormat, "getGiftCardLabelFormat(...)");
            String str = String.format(giftCardLabelFormat, Arrays.copyOf(new Object[]{basicCardDetails.getMaskedCardNumber()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        if (i != 2) {
            return FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
        String rewardsCardLabelFormat = this.resourceWrapper.getRewardsCardLabelFormat();
        Intrinsics.checkNotNullExpressionValue(rewardsCardLabelFormat, "getRewardsCardLabelFormat(...)");
        String str2 = String.format(rewardsCardLabelFormat, Arrays.copyOf(new Object[]{basicCardDetails.getMaskedCardNumber()}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    private final BaseAmountChargedToCardDA.AccessibilityModel buildSvcAccessibilityModel(BasicCardDetails storedValueCardDetails) {
        return new BaseAmountChargedToCardDA.AccessibilityModel(mapCardTypeEnumToMooPaymentType(storedValueCardDetails.getCardType()), OppPriceUtilsKt.toPriceInt(storedValueCardDetails.getAppliedAmount()), Integer.valueOf(calculateRemainingBalanceForSvc(storedValueCardDetails)));
    }

    private final int calculateRemainingBalanceForSvc(BasicCardDetails cardDetails) {
        return Math.max(OppPriceUtilsKt.toPriceInt(cardDetails.getBalance()) - OppPriceUtilsKt.toPriceInt(cardDetails.getAppliedAmount()), 0);
    }

    private final boolean filterAppliedPromos(PromotionItemRecyclerModel promo) {
        List promotions = this.oppSession.getOrderTotal().getPromotions();
        Object obj = null;
        if (promotions != null) {
            for (Object obj2 : promotions) {
                if (Intrinsics.areEqual(promo.getId(), ((OrderTotalPromoDetails) obj2).getId())) {
                    obj = obj2;
                    break;
                }
            }
            obj = (OrderTotalPromoDetails) obj;
        }
        if (obj == null) {
            return false;
        }
        boolean z = promo.isApplied() && promo.getDiscountAmountInCents() != 0;
        if (promo.isDiscount()) {
            return z;
        }
        return z && promo.isUserSelected();
    }

    private final String mapCardTypeEnumToMooPaymentType(CardTypeEnum cardTypeEnum) {
        int i = WhenMappings.$EnumSwitchMapping$0[cardTypeEnum.ordinal()];
        if (i != 1) {
            return i != 2 ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : "disney_rewards_card";
        }
        return "disney_gift_card";
    }

    @NotNull
    public final List<BaseLabelAndPriceDA.Model> buildPromotionsList(@NotNull List<? extends PromotionItemRecyclerModel> promotions) {
        Intrinsics.checkNotNullParameter(promotions, "promotions");
        if (com.disney.wdpro.commons.utils.d.a(promotions)) {
            return CollectionsKt.emptyList();
        }
        List listFilterNotNull = CollectionsKt.filterNotNull(promotions);
        ArrayList<PromotionItemRecyclerModel> arrayList = new ArrayList();
        for (Object obj : listFilterNotNull) {
            if (filterAppliedPromos((PromotionItemRecyclerModel) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        for (PromotionItemRecyclerModel promotionItemRecyclerModel : arrayList) {
            String title = promotionItemRecyclerModel.getTitle();
            Intrinsics.checkNotNullExpressionValue(title, "getTitle(...)");
            arrayList2.add(new BaseLabelAndPriceDA.Model(title, promotionItemRecyclerModel.getDiscountAmountInCents(), true));
        }
        return CollectionsKt.toList(arrayList2);
    }

    @Nullable
    public final List<BaseAmountChargedToCardDA.Model> buildStoredValueCardModel(@Nullable List<BasicCardDetails> storedValueCards) {
        List<BasicCardDetails> listFilterNotNull;
        ArrayList arrayList = new ArrayList();
        if (!CollectionUtils.isNullOrEmpty(storedValueCards) && storedValueCards != null && (listFilterNotNull = CollectionsKt.filterNotNull(storedValueCards)) != null) {
            for (BasicCardDetails basicCardDetails : listFilterNotNull) {
                arrayList.add(new BaseAmountChargedToCardDA.Model(buildStoredValueCardTitle(basicCardDetails), buildRemainingBalanceText(basicCardDetails), buildAmountChargedToSvcText(basicCardDetails), buildSvcAccessibilityModel(basicCardDetails)));
            }
        }
        return arrayList;
    }

    @NotNull
    public final OppSession getOppSession() {
        return this.oppSession;
    }

    @NotNull
    public final ResourceWrapper getResourceWrapper() {
        return this.resourceWrapper;
    }

    @Nullable
    public final OrderSummaryViewModelWrapper.Builder updateStoreValueCardModel(@NotNull OrderSummaryViewModelWrapper.Builder orderSummaryBuilder, @NotNull List<BaseAmountChargedToCardDA.Model> currentModel, @NotNull List<BasicCardDetails> currentCardsDetails, @NotNull DisplayCard updatedCard) {
        Object next;
        Object next2;
        Intrinsics.checkNotNullParameter(orderSummaryBuilder, "orderSummaryBuilder");
        Intrinsics.checkNotNullParameter(currentModel, "currentModel");
        Intrinsics.checkNotNullParameter(currentCardsDetails, "currentCardsDetails");
        Intrinsics.checkNotNullParameter(updatedCard, "updatedCard");
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(currentModel);
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!StringsKt.contains$default(((BaseAmountChargedToCardDA.Model) next).getTitle(), updatedCard.getDisplayNumber(), false, 2, (Object) null));
        BaseAmountChargedToCardDA.Model model = (BaseAmountChargedToCardDA.Model) next;
        int iIndexOf = CollectionsKt.indexOf(arrayList, model);
        if (iIndexOf < 0 || model == null) {
            return null;
        }
        Iterator<T> it2 = currentCardsDetails.iterator();
        do {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
        } while (!Intrinsics.areEqual(((BasicCardDetails) next2).getMaskedCardNumber(), updatedCard.getDisplayNumber()));
        BasicCardDetails basicCardDetails = (BasicCardDetails) next2;
        if (basicCardDetails == null) {
            return null;
        }
        basicCardDetails.setAppliedAmount(updatedCard.getAppliedAmount());
        basicCardDetails.setBalance(updatedCard.getBalance());
        arrayList.set(iIndexOf, new BaseAmountChargedToCardDA.Model(buildStoredValueCardTitle(basicCardDetails), buildRemainingBalanceText(basicCardDetails), buildAmountChargedToSvcText(basicCardDetails), buildSvcAccessibilityModel(basicCardDetails)));
        return orderSummaryBuilder.setStoredValueCardModel(arrayList);
    }
}

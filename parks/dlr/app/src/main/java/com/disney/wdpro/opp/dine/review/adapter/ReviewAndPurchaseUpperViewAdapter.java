package com.disney.wdpro.opp.dine.review.adapter;

import androidx.collection.m1;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.menu.adapter.FacilityPickUpTimeAccessibilityDA;
import com.disney.wdpro.opp.dine.mvvm.menu.adapter.FacilityPickUpTimeDA;
import com.disney.wdpro.opp.dine.review.adapter.visa_disclaimer.VisaBannerDA;
import com.disney.wdpro.opp.dine.review.adapter.visa_disclaimer.VisaDiscountReminderDA;
import com.disney.wdpro.opp.dine.review.model.SipAndSavorRecyclerModel;
import com.disney.wdpro.opp.dine.ui.adapter.ExpandableSelectorViewHolder;
import com.disney.wdpro.opp.dine.ui.cart.adapter.BaseDinePlanCartViewAdapter;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.BasePromoLineItemDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.CartFacilityDetailsAccessibilityDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.CartItemFooterCashAccessibilityDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.CartItemFooterCashDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.CartItemFooterDinePlanAccessibilityDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.CartItemFooterIncludedAccessibilityDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.CartItemFooterIncludedDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.CartItemFooterWithDinePlanDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.CartItemTitleAccessibilityDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.CartItemTitleDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.CartModifierAccessibilityDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.CartModifierComboTitleAccessibilityDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.CartModifierComboTitleDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.CartModifierDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.DinePlanCartDividerDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.DinePlanCartIncludedWithMealsHeaderAccessibilityDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.DinePlanCartIncludedWithMealsHeaderDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.DinePlanCartItemFooterBaseDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.PromoLineItemAccessibilityDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.ReviewAndPurchasePromoLineItemDA;
import com.disney.wdpro.opp.dine.ui.model.PackagingOptionsRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.PromoCodesRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.PromotionItemRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.PromotionsViewModelWrapper;
import com.disney.wdpro.opp.dine.ui.model.ReviewAndPurchaseViewModel;
import com.disney.wdpro.opp.dine.ui.model.VisaBannerModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 92\u00020\u0001:\u00019B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010\"\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u0015\u0010%\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020$¢\u0006\u0004\b%\u0010&J\u0015\u0010)\u001a\u00020\u00122\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*J\u0015\u0010-\u001a\u00020\u00122\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b-\u0010.J\u0015\u00100\u001a\u00020\u00122\u0006\u0010/\u001a\u00020+¢\u0006\u0004\b0\u0010.J\r\u00101\u001a\u00020\u0012¢\u0006\u0004\b1\u0010\u0016J\r\u00102\u001a\u00020\u0012¢\u0006\u0004\b2\u0010\u0016J\u0015\u00104\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u000203¢\u0006\u0004\b4\u00105J\r\u00106\u001a\u00020\u0012¢\u0006\u0004\b6\u0010\u0016J\r\u00107\u001a\u00020\u0012¢\u0006\u0004\b7\u0010\u0016R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u00108¨\u0006:"}, d2 = {"Lcom/disney/wdpro/opp/dine/review/adapter/ReviewAndPurchaseUpperViewAdapter;", "Lcom/disney/wdpro/opp/dine/ui/cart/adapter/BaseDinePlanCartViewAdapter;", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/opp/dine/ui/adapter/ExpandableSelectorViewHolder$ActionListener;", "expandableSelectorListener", "Lcom/disney/wdpro/opp/dine/review/adapter/PromotionsActions;", "promotionsActions", "Lcom/disney/wdpro/opp/dine/ui/cart/adapter/da/BasePromoLineItemDA$ActionListener;", "paymentSummaryActionListener", "Lcom/disney/wdpro/opp/dine/review/adapter/PaymentSheetErrorMessageDA$PaymentSheetErrorActions;", "paymentSheetErrorActions", "Lcom/disney/wdpro/opp/dine/review/adapter/SipAndSavorDA$ActionListener;", "learMoreSAPAction", "<init>", "(Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/opp/dine/ui/adapter/ExpandableSelectorViewHolder$ActionListener;Lcom/disney/wdpro/opp/dine/review/adapter/PromotionsActions;Lcom/disney/wdpro/opp/dine/ui/cart/adapter/da/BasePromoLineItemDA$ActionListener;Lcom/disney/wdpro/opp/dine/review/adapter/PaymentSheetErrorMessageDA$PaymentSheetErrorActions;Lcom/disney/wdpro/opp/dine/review/adapter/SipAndSavorDA$ActionListener;)V", "Lcom/disney/wdpro/opp/dine/ui/model/VisaBannerModel;", "model", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "addVisaBanner", "(Lcom/disney/wdpro/opp/dine/ui/model/VisaBannerModel;)V", "addHowToMessaging", "()V", "Lcom/disney/wdpro/opp/dine/ui/model/PromotionsViewModelWrapper;", "modelWrapper", "addPromos", "(Lcom/disney/wdpro/opp/dine/ui/model/PromotionsViewModelWrapper;)V", "Lcom/disney/wdpro/opp/dine/review/adapter/PaymentSheetErrorMessageDA$PaymentSheetErrorRecyclerModel;", "showPaymentSheetError", "(Lcom/disney/wdpro/opp/dine/review/adapter/PaymentSheetErrorMessageDA$PaymentSheetErrorRecyclerModel;)V", "Lcom/disney/wdpro/opp/dine/ui/model/ReviewAndPurchaseViewModel;", "reviewAndPurchaseViewModel", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "isHowToMessagingEnabled", "setReviewAndPurchaseDetails", "(Lcom/disney/wdpro/opp/dine/ui/model/ReviewAndPurchaseViewModel;Z)V", "Lcom/disney/wdpro/opp/dine/ui/model/PackagingOptionsRecyclerModel;", "updatePackagingOptions", "(Lcom/disney/wdpro/opp/dine/ui/model/PackagingOptionsRecyclerModel;)V", "Lcom/disney/wdpro/opp/dine/ui/model/PromoCodesRecyclerModel;", "promoCodesRecyclerModel", "updatePromoCodeSection", "(Lcom/disney/wdpro/opp/dine/ui/model/PromoCodesRecyclerModel;)V", "Lcom/disney/wdpro/fnb/commons/adapter/b;", "discountFaqModel", "updateDiscountFaqSection", "(Lcom/disney/wdpro/fnb/commons/adapter/b;)V", "currentPromotionsModel", "updateCurrentPromotionsLabel", "displayPromosLoader", "removePromotionsLoader", "Lcom/disney/wdpro/opp/dine/ui/model/PromotionItemRecyclerModel;", "displayPromotion", "(Lcom/disney/wdpro/opp/dine/ui/model/PromotionItemRecyclerModel;)V", "updatePromoItemSection", "displayVisaDiscountReminder", "Lcom/disney/wdpro/opp/dine/ui/model/ReviewAndPurchaseViewModel;", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nReviewAndPurchaseUpperViewAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReviewAndPurchaseUpperViewAdapter.kt\ncom/disney/wdpro/opp/dine/review/adapter/ReviewAndPurchaseUpperViewAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,364:1\n1#2:365\n*E\n"})
public final class ReviewAndPurchaseUpperViewAdapter extends BaseDinePlanCartViewAdapter {

    @Nullable
    private ReviewAndPurchaseViewModel reviewAndPurchaseViewModel;
    public static final int $stable = 8;

    @NotNull
    private static final com.disney.wdpro.fnb.commons.adapter.b REVIEW_FACILITY_PICKUP_TIME_DIVIDER = new com.disney.wdpro.fnb.commons.adapter.b() { // from class: com.disney.wdpro.opp.dine.review.adapter.ReviewAndPurchaseUpperViewAdapter$Companion$REVIEW_FACILITY_PICKUP_TIME_DIVIDER$1
        public int getViewType() {
            return 2601;
        }
    };

    public ReviewAndPurchaseUpperViewAdapter(@NotNull x xVar, @NotNull ExpandableSelectorViewHolder.ActionListener actionListener, @NotNull PromotionsActions promotionsActions, @NotNull BasePromoLineItemDA.ActionListener actionListener2, @NotNull PaymentSheetErrorMessageDA.PaymentSheetErrorActions paymentSheetErrorActions, @NotNull SipAndSavorDA.ActionListener actionListener3) {
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(actionListener, "expandableSelectorListener");
        Intrinsics.checkNotNullParameter(promotionsActions, "promotionsActions");
        Intrinsics.checkNotNullParameter(actionListener2, "paymentSummaryActionListener");
        Intrinsics.checkNotNullParameter(paymentSheetErrorActions, "paymentSheetErrorActions");
        Intrinsics.checkNotNullParameter(actionListener3, "learMoreSAPAction");
        m1 m1Var = ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters;
        m1Var.k(2010, new com.disney.wdpro.support.recyclerview.a(new CartItemTitleDA(), new CartItemTitleAccessibilityDA()));
        m1Var.k(2013, new com.disney.wdpro.support.recyclerview.a(new CartModifierComboTitleDA(), new CartModifierComboTitleAccessibilityDA()));
        m1Var.k(2012, new com.disney.wdpro.support.recyclerview.a(new CartModifierDA(), new CartModifierAccessibilityDA()));
        m1Var.k(2021, new com.disney.wdpro.support.recyclerview.a(new CartItemFooterCashDA((DinePlanCartItemFooterBaseDA.CartItemFooterViewActions) null, 1, (DefaultConstructorMarker) null), new CartItemFooterCashAccessibilityDA()));
        m1Var.k(2022, new com.disney.wdpro.support.recyclerview.a(new CartItemFooterWithDinePlanDA((DinePlanCartItemFooterBaseDA.CartItemFooterViewActions) null, 1, (DefaultConstructorMarker) null), new CartItemFooterDinePlanAccessibilityDA()));
        m1Var.k(2023, new com.disney.wdpro.support.recyclerview.a(new CartItemFooterIncludedDA((DinePlanCartItemFooterBaseDA.CartItemFooterViewActions) null, 1, (DefaultConstructorMarker) null), new CartItemFooterIncludedAccessibilityDA()));
        m1Var.k(2103, new com.disney.wdpro.support.recyclerview.a(new ReviewAndPurchasePromoLineItemDA(actionListener2), new PromoLineItemAccessibilityDA()));
        m1Var.k(PromotionItemDA.VIEW_TYPE, new com.disney.wdpro.support.recyclerview.a(new PromotionItemDA(promotionsActions), new PromotionItemAccessibilityDA()));
        m1Var.k(CurrentPromotionsLinkDA.VIEW_TYPE, new com.disney.wdpro.support.recyclerview.a(new CurrentPromotionsLinkDA(promotionsActions), new CurrentPromotionsLinkAccessibilityDA()));
        m1Var.k(DiscountsFaqLinkDA.VIEW_TYPE, new com.disney.wdpro.support.recyclerview.a(new DiscountsFaqLinkDA(promotionsActions), new DiscountsFaqLinkAccessibilityDA()));
        m1Var.k(PromotionsDA.VIEW_TYPE, new PromotionsDA(promotionsActions));
        m1Var.k(PromotionsLoaderDA.VIEW_TYPE, new PromotionsLoaderDA());
        m1Var.k(2020, new com.disney.wdpro.support.recyclerview.a(new DinePlanCartIncludedWithMealsHeaderDA(Integer.valueOf(R.layout.opp_dine_plan_cart_included_with_meal_header_view)), new DinePlanCartIncludedWithMealsHeaderAccessibilityDA()));
        m1Var.k(2008, CartFacilityDetailsAccessibilityDA.createDecorator());
        m1Var.k(FacilityPickUpTimeDA.VIEW_TYPE, FacilityPickUpTimeAccessibilityDA.INSTANCE.createDecorator(xVar));
        m1Var.k(REVIEW_FACILITY_PICKUP_TIME_DIVIDER.getViewType(), new com.disney.wdpro.commons.adapter.f(R.layout.opp_dine_facility_pick_up_time_divider));
        m1Var.k(2004, new com.disney.wdpro.commons.adapter.f(R.layout.opp_dine_review_how_to_messaging));
        m1Var.k(2007, new com.disney.wdpro.commons.adapter.f(R.layout.opp_dine_review_payment_divider));
        m1Var.k(PackagingOptionsDA.VIEW_TYPE, new com.disney.wdpro.support.recyclerview.a(new PackagingOptionsDA(actionListener), new PackagingOptionsAccessibilityDA()));
        m1Var.k(2019, new DinePlanCartDividerDA());
        m1Var.k(PaymentHeaderDA.VIEW_TYPE, new PaymentHeaderDA());
        m1Var.k(PaymentSheetErrorMessageDA.VIEW_TYPE, new com.disney.wdpro.support.recyclerview.a(new PaymentSheetErrorMessageDA(paymentSheetErrorActions), new PaymentSheetErrorAccessibilityDA()));
        m1Var.k(VisaDiscountReminderDA.VIEW_TYPE, new VisaDiscountReminderDA());
        m1Var.k(VisaBannerDA.VIEW_TYPE, new VisaBannerDA());
        m1Var.k(SipAndSavorDA.VIEW_TYPE, new com.disney.wdpro.support.recyclerview.a(new SipAndSavorDA(actionListener3), new SipAndSavorAccessibilityDA()));
    }

    private final void addHowToMessaging() {
        ((com.disney.wdpro.commons.adapter.e) this).items.add(new com.disney.wdpro.fnb.commons.adapter.b() { // from class: com.disney.wdpro.opp.dine.review.adapter.ReviewAndPurchaseUpperViewAdapter$addHowToMessaging$howToMessagingRecyclerViewType$1
            public int getViewType() {
                return 2004;
            }
        });
    }

    private final void addPromos(PromotionsViewModelWrapper modelWrapper) {
        List list = ((com.disney.wdpro.commons.adapter.e) this).items;
        addDivider();
        list.add(modelWrapper.getPromoCodesRecyclerModel());
        List promotionItemRecyclerModelList = modelWrapper.getPromotionItemRecyclerModelList();
        if (promotionItemRecyclerModelList != null && !promotionItemRecyclerModelList.isEmpty()) {
            list.addAll(promotionItemRecyclerModelList);
        }
        list.add(modelWrapper.getPromotionsLinkRecyclerModel());
        list.add(modelWrapper.getDiscountsFaqLinkRecyclerModel());
        addDivider();
    }

    private final void addVisaBanner(VisaBannerModel model) {
        ((com.disney.wdpro.commons.adapter.e) this).items.add(model);
    }

    public final void displayPromosLoader() {
        ReviewAndPurchaseViewModel reviewAndPurchaseViewModel = this.reviewAndPurchaseViewModel;
        if (reviewAndPurchaseViewModel == null || !reviewAndPurchaseViewModel.hasPromotions()) {
            return;
        }
        PromotionsViewModelWrapper promotionsViewModelWrapper = reviewAndPurchaseViewModel.getPromotionsViewModelWrapper();
        int iIndexOf = ((com.disney.wdpro.commons.adapter.e) this).items.indexOf(promotionsViewModelWrapper.getPromoCodesRecyclerModel());
        if (iIndexOf != -1) {
            com.disney.wdpro.fnb.commons.adapter.b promotionsLoaderRecyclerModel = promotionsViewModelWrapper.getPromotionsLoaderRecyclerModel();
            if (((com.disney.wdpro.commons.adapter.e) this).items.indexOf(promotionsLoaderRecyclerModel) != -1) {
                return;
            }
            int i = iIndexOf + 1;
            ((com.disney.wdpro.commons.adapter.e) this).items.add(i, promotionsLoaderRecyclerModel);
            notifyItemInserted(i);
        }
    }

    public final void displayPromotion(@NotNull PromotionItemRecyclerModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        ReviewAndPurchaseViewModel reviewAndPurchaseViewModel = this.reviewAndPurchaseViewModel;
        if (reviewAndPurchaseViewModel == null || !reviewAndPurchaseViewModel.hasPromotions()) {
            return;
        }
        reviewAndPurchaseViewModel.addPromotionRecyclerModel(model);
        int iIndexOf = ((com.disney.wdpro.commons.adapter.e) this).items.indexOf(reviewAndPurchaseViewModel.getPromotionsViewModelWrapper().getPromotionsLoaderRecyclerModel());
        if (iIndexOf != -1) {
            ((com.disney.wdpro.commons.adapter.e) this).items.set(iIndexOf, model);
            notifyItemChanged(iIndexOf);
        }
    }

    public final void displayVisaDiscountReminder() {
        List list = ((com.disney.wdpro.commons.adapter.e) this).items;
        ReviewAndPurchaseViewModel reviewAndPurchaseViewModel = this.reviewAndPurchaseViewModel;
        int iIndexOf = list.indexOf(reviewAndPurchaseViewModel != null ? reviewAndPurchaseViewModel.getVisaBannerModel() : null) - 1;
        if (iIndexOf != -1) {
            List list2 = ((com.disney.wdpro.commons.adapter.e) this).items;
            ReviewAndPurchaseViewModel reviewAndPurchaseViewModel2 = this.reviewAndPurchaseViewModel;
            list2.add(iIndexOf, reviewAndPurchaseViewModel2 != null ? reviewAndPurchaseViewModel2.getVisaDiscountReminderModel() : null);
            notifyItemInserted(iIndexOf);
        }
    }

    public final void removePromotionsLoader() {
        ReviewAndPurchaseViewModel reviewAndPurchaseViewModel = this.reviewAndPurchaseViewModel;
        if (reviewAndPurchaseViewModel == null || !reviewAndPurchaseViewModel.hasPromotions()) {
            return;
        }
        removeViewTypeAndNotify(reviewAndPurchaseViewModel.getPromotionsViewModelWrapper().getPromotionsLoaderRecyclerModel());
    }

    public final void setReviewAndPurchaseDetails(@NotNull ReviewAndPurchaseViewModel reviewAndPurchaseViewModel, boolean isHowToMessagingEnabled) {
        Intrinsics.checkNotNullParameter(reviewAndPurchaseViewModel, "reviewAndPurchaseViewModel");
        this.reviewAndPurchaseViewModel = reviewAndPurchaseViewModel;
        clearItemsAndNotify();
        List list = ((com.disney.wdpro.commons.adapter.e) this).items;
        list.add(reviewAndPurchaseViewModel.getFacilityDetailRecyclerModel());
        list.add(reviewAndPurchaseViewModel.getFacilityPickUpTimeRecyclerModel());
        list.add(REVIEW_FACILITY_PICKUP_TIME_DIVIDER);
        if (isHowToMessagingEnabled) {
            addHowToMessaging();
        }
        appendProductsAndIncludedWithMealsWithAccessibility(reviewAndPurchaseViewModel.getProductCards(), reviewAndPurchaseViewModel.getIncludedWithDinePlanCards());
        PackagingOptionsRecyclerModel packagingOptionsRecyclerModel = reviewAndPurchaseViewModel.getPackagingOptionsRecyclerModel();
        if (packagingOptionsRecyclerModel != null) {
            addDivider();
            list.add(packagingOptionsRecyclerModel);
        }
        PromotionsViewModelWrapper promotionsViewModelWrapper = reviewAndPurchaseViewModel.getPromotionsViewModelWrapper();
        if (promotionsViewModelWrapper != null) {
            addPromos(promotionsViewModelWrapper);
        }
        VisaBannerModel visaBannerModel = reviewAndPurchaseViewModel.getVisaBannerModel();
        Intrinsics.checkNotNullExpressionValue(visaBannerModel, "getVisaBannerModel(...)");
        addVisaBanner(visaBannerModel);
        SipAndSavorRecyclerModel sipAndSavorRecyclerModel = reviewAndPurchaseViewModel.getSipAndSavorRecyclerModel();
        if (sipAndSavorRecyclerModel != null) {
            list.add(sipAndSavorRecyclerModel);
        }
        if (reviewAndPurchaseViewModel.getUnifiedPaymentSheetModel() != null) {
            list.add(reviewAndPurchaseViewModel.getPaymentHeaderModel());
        }
        notifyDataSetChanged();
    }

    public final void showPaymentSheetError(@NotNull PaymentSheetErrorMessageDA.PaymentSheetErrorRecyclerModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        ((com.disney.wdpro.commons.adapter.e) this).items.clear();
        ((com.disney.wdpro.commons.adapter.e) this).items.add(model);
        notifyDataSetChanged();
    }

    public final void updateCurrentPromotionsLabel(@NotNull com.disney.wdpro.fnb.commons.adapter.b currentPromotionsModel) {
        int iIndexOf;
        Intrinsics.checkNotNullParameter(currentPromotionsModel, "currentPromotionsModel");
        ReviewAndPurchaseViewModel reviewAndPurchaseViewModel = this.reviewAndPurchaseViewModel;
        if (reviewAndPurchaseViewModel == null || !reviewAndPurchaseViewModel.hasPromotions() || (iIndexOf = ((com.disney.wdpro.commons.adapter.e) this).items.indexOf(reviewAndPurchaseViewModel.getPromotionsViewModelWrapper().getPromotionsLinkRecyclerModel())) == -1) {
            return;
        }
        ((com.disney.wdpro.commons.adapter.e) this).items.set(iIndexOf, currentPromotionsModel);
        notifyItemChanged(iIndexOf);
    }

    public final void updateDiscountFaqSection(@NotNull com.disney.wdpro.fnb.commons.adapter.b discountFaqModel) {
        int iIndexOf;
        Intrinsics.checkNotNullParameter(discountFaqModel, "discountFaqModel");
        ReviewAndPurchaseViewModel reviewAndPurchaseViewModel = this.reviewAndPurchaseViewModel;
        if (reviewAndPurchaseViewModel == null || !reviewAndPurchaseViewModel.hasPromotions() || (iIndexOf = ((com.disney.wdpro.commons.adapter.e) this).items.indexOf(reviewAndPurchaseViewModel.getPromotionsViewModelWrapper().getDiscountsFaqLinkRecyclerModel())) == -1) {
            return;
        }
        ((com.disney.wdpro.commons.adapter.e) this).items.set(iIndexOf, discountFaqModel);
        notifyItemChanged(iIndexOf);
    }

    public final void updatePackagingOptions(@NotNull PackagingOptionsRecyclerModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        int iIndexOf = ((com.disney.wdpro.commons.adapter.e) this).items.indexOf(model);
        if (iIndexOf != -1) {
            ((com.disney.wdpro.commons.adapter.e) this).items.set(iIndexOf, model);
            notifyItemChanged(iIndexOf);
        }
    }

    public final void updatePromoCodeSection(@NotNull PromoCodesRecyclerModel promoCodesRecyclerModel) {
        int iIndexOf;
        Intrinsics.checkNotNullParameter(promoCodesRecyclerModel, "promoCodesRecyclerModel");
        ReviewAndPurchaseViewModel reviewAndPurchaseViewModel = this.reviewAndPurchaseViewModel;
        if (reviewAndPurchaseViewModel == null || !reviewAndPurchaseViewModel.hasPromotions() || (iIndexOf = ((com.disney.wdpro.commons.adapter.e) this).items.indexOf(reviewAndPurchaseViewModel.getPromotionsViewModelWrapper().getPromoCodesRecyclerModel())) == -1) {
            return;
        }
        ((com.disney.wdpro.commons.adapter.e) this).items.set(iIndexOf, promoCodesRecyclerModel);
        notifyItemChanged(iIndexOf);
    }

    public final void updatePromoItemSection() {
        ReviewAndPurchaseViewModel reviewAndPurchaseViewModel = this.reviewAndPurchaseViewModel;
        if (reviewAndPurchaseViewModel == null || !reviewAndPurchaseViewModel.hasPromotions()) {
            return;
        }
        int size = reviewAndPurchaseViewModel.getPromotionsViewModelWrapper().getPromotionItemRecyclerModelList().size();
        for (int i = 0; i < size; i++) {
            int iIndexOf = ((com.disney.wdpro.commons.adapter.e) this).items.indexOf(reviewAndPurchaseViewModel.getPromotionsViewModelWrapper().getPromotionItemRecyclerModelList().get(i));
            if (iIndexOf != -1) {
                com.disney.wdpro.fnb.commons.adapter.b bVar = (com.disney.wdpro.fnb.commons.adapter.b) ((com.disney.wdpro.commons.adapter.e) this).items.get(iIndexOf);
                bVar.setEnabled(false);
                ((com.disney.wdpro.commons.adapter.e) this).items.set(iIndexOf, bVar);
                notifyItemChanged(iIndexOf);
            }
        }
    }
}

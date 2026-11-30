package com.disney.wdpro.opp.dine.review.adapter;

import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.ui.model.PackagingOptionsRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.PromoCodesRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.PromotionItemRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.ReviewAndPurchaseFooterRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.ReviewAndPurchaseViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\f¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\f¢\u0006\u0004\b\u0017\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\f¢\u0006\u0004\b\u001b\u0010\u0016J\u0015\u0010\u001d\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010 \u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u001f¢\u0006\u0004\b \u0010!J\u0015\u0010#\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\"¢\u0006\u0004\b#\u0010$J\u0015\u0010%\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\"¢\u0006\u0004\b%\u0010$J\r\u0010&\u001a\u00020\f¢\u0006\u0004\b&\u0010\u0016J\r\u0010'\u001a\u00020\f¢\u0006\u0004\b'\u0010\u0016J\r\u0010(\u001a\u00020\f¢\u0006\u0004\b(\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010,\u001a\u0004\b-\u0010.¨\u0006/"}, d2 = {"Lcom/disney/wdpro/opp/dine/review/adapter/ReviewAndPurchaseViewAdaptersCoordinator;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/review/adapter/ReviewAndPurchaseUpperViewAdapter;", "upperViewAdapter", "Lcom/disney/wdpro/opp/dine/review/adapter/ReviewAndPurchaseLowerViewAdapter;", "lowerViewAdapter", "<init>", "(Lcom/disney/wdpro/opp/dine/review/adapter/ReviewAndPurchaseUpperViewAdapter;Lcom/disney/wdpro/opp/dine/review/adapter/ReviewAndPurchaseLowerViewAdapter;)V", "Lcom/disney/wdpro/opp/dine/ui/model/ReviewAndPurchaseViewModel;", "model", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "isHowToMessagingEnabled", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "setReviewAndPurchaseDetails", "(Lcom/disney/wdpro/opp/dine/ui/model/ReviewAndPurchaseViewModel;Z)V", "Lcom/disney/wdpro/opp/dine/review/adapter/PaymentSheetErrorMessageDA$PaymentSheetErrorRecyclerModel;", "showPaymentSheetInitializationError", "(Lcom/disney/wdpro/opp/dine/review/adapter/PaymentSheetErrorMessageDA$PaymentSheetErrorRecyclerModel;)V", "Lcom/disney/wdpro/opp/dine/ui/model/ReviewAndPurchaseFooterRecyclerModel;", "updateFooter", "(Lcom/disney/wdpro/opp/dine/ui/model/ReviewAndPurchaseFooterRecyclerModel;)V", "displayPromosLoader", "()V", "hidePromosLoader", "Lcom/disney/wdpro/opp/dine/ui/model/PromotionItemRecyclerModel;", "displayPromo", "(Lcom/disney/wdpro/opp/dine/ui/model/PromotionItemRecyclerModel;)V", "updatePromoItemSection", "Lcom/disney/wdpro/opp/dine/ui/model/PromoCodesRecyclerModel;", "updatePromoCodeSection", "(Lcom/disney/wdpro/opp/dine/ui/model/PromoCodesRecyclerModel;)V", "Lcom/disney/wdpro/opp/dine/ui/model/PackagingOptionsRecyclerModel;", "updatePackagingOptions", "(Lcom/disney/wdpro/opp/dine/ui/model/PackagingOptionsRecyclerModel;)V", "Lcom/disney/wdpro/fnb/commons/adapter/b;", "updateDiscountFaqLabel", "(Lcom/disney/wdpro/fnb/commons/adapter/b;)V", "updateCurrentPromotionsLabel", "displayVisaReminder", "displayVisaRemovalWarning", "hideVisaRemovalWarning", "Lcom/disney/wdpro/opp/dine/review/adapter/ReviewAndPurchaseUpperViewAdapter;", "getUpperViewAdapter", "()Lcom/disney/wdpro/opp/dine/review/adapter/ReviewAndPurchaseUpperViewAdapter;", "Lcom/disney/wdpro/opp/dine/review/adapter/ReviewAndPurchaseLowerViewAdapter;", "getLowerViewAdapter", "()Lcom/disney/wdpro/opp/dine/review/adapter/ReviewAndPurchaseLowerViewAdapter;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ReviewAndPurchaseViewAdaptersCoordinator {
    public static final int $stable = 8;

    @NotNull
    private final ReviewAndPurchaseLowerViewAdapter lowerViewAdapter;

    @NotNull
    private final ReviewAndPurchaseUpperViewAdapter upperViewAdapter;

    public ReviewAndPurchaseViewAdaptersCoordinator(@NotNull ReviewAndPurchaseUpperViewAdapter reviewAndPurchaseUpperViewAdapter, @NotNull ReviewAndPurchaseLowerViewAdapter reviewAndPurchaseLowerViewAdapter) {
        Intrinsics.checkNotNullParameter(reviewAndPurchaseUpperViewAdapter, "upperViewAdapter");
        Intrinsics.checkNotNullParameter(reviewAndPurchaseLowerViewAdapter, "lowerViewAdapter");
        this.upperViewAdapter = reviewAndPurchaseUpperViewAdapter;
        this.lowerViewAdapter = reviewAndPurchaseLowerViewAdapter;
    }

    public final void displayPromo(@NotNull PromotionItemRecyclerModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.upperViewAdapter.displayPromotion(model);
    }

    public final void displayPromosLoader() {
        this.upperViewAdapter.displayPromosLoader();
    }

    public final void displayVisaReminder() {
        this.upperViewAdapter.displayVisaDiscountReminder();
    }

    public final void displayVisaRemovalWarning() {
        this.lowerViewAdapter.addVisaRemovalReminder();
    }

    @NotNull
    public final ReviewAndPurchaseLowerViewAdapter getLowerViewAdapter() {
        return this.lowerViewAdapter;
    }

    @NotNull
    public final ReviewAndPurchaseUpperViewAdapter getUpperViewAdapter() {
        return this.upperViewAdapter;
    }

    public final void hidePromosLoader() {
        this.upperViewAdapter.removePromotionsLoader();
    }

    public final void hideVisaRemovalWarning() {
        this.lowerViewAdapter.removeVisaRemovalReminder();
    }

    public final void setReviewAndPurchaseDetails(@NotNull ReviewAndPurchaseViewModel model, boolean isHowToMessagingEnabled) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.upperViewAdapter.setReviewAndPurchaseDetails(model, isHowToMessagingEnabled);
        this.lowerViewAdapter.setReviewAndPurchaseDetails(model);
    }

    public final void showPaymentSheetInitializationError(@NotNull PaymentSheetErrorMessageDA.PaymentSheetErrorRecyclerModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.upperViewAdapter.showPaymentSheetError(model);
        this.lowerViewAdapter.clearItems();
    }

    public final void updateCurrentPromotionsLabel(@NotNull com.disney.wdpro.fnb.commons.adapter.b model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.upperViewAdapter.updateCurrentPromotionsLabel(model);
    }

    public final void updateDiscountFaqLabel(@NotNull com.disney.wdpro.fnb.commons.adapter.b model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.upperViewAdapter.updateDiscountFaqSection(model);
    }

    public final void updateFooter(@NotNull ReviewAndPurchaseFooterRecyclerModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.lowerViewAdapter.updateFooter(model);
    }

    public final void updatePackagingOptions(@NotNull PackagingOptionsRecyclerModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.upperViewAdapter.updatePackagingOptions(model);
    }

    public final void updatePromoCodeSection(@NotNull PromoCodesRecyclerModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.upperViewAdapter.updatePromoCodeSection(model);
    }

    public final void updatePromoItemSection() {
        this.upperViewAdapter.updatePromoItemSection();
    }
}

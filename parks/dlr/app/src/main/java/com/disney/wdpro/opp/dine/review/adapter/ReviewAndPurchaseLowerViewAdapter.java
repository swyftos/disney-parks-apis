package com.disney.wdpro.opp.dine.review.adapter;

import android.content.Context;
import androidx.collection.m1;
import com.disney.wdpro.opp.dine.common.adapter.OppDividerDA;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.review.adapter.visa_disclaimer.VisaPaymentRemovalDA;
import com.disney.wdpro.opp.dine.ui.cart.adapter.BaseDinePlanCartViewAdapter;
import com.disney.wdpro.opp.dine.ui.cart.adapter.da.DinePlanCartDividerDA;
import com.disney.wdpro.opp.dine.ui.model.AlcoholCheckRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.OrderSummaryViewModelWrapper;
import com.disney.wdpro.opp.dine.ui.model.ReviewAndPurchaseFooterRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.ReviewAndPurchaseViewModel;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u0010\u001a\u00020\u000fJ\u0006\u0010\u0011\u001a\u00020\u000fJ\u000e\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0014J\u0006\u0010\u0015\u001a\u00020\u000fJ\u0010\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0017H\u0002R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/opp/dine/review/adapter/ReviewAndPurchaseLowerViewAdapter;", "Lcom/disney/wdpro/opp/dine/ui/cart/adapter/BaseDinePlanCartViewAdapter;", "context", "Landroid/content/Context;", "termAndConditionsActions", "Lcom/disney/wdpro/opp/dine/review/adapter/ReviewAndPurchaseTermsAndConditionsDA$Listener;", "purchaseListener", "Lcom/disney/wdpro/opp/dine/review/adapter/ReviewAndPurchaseFooterDA$Listener;", "alcoholCheckListener", "Lcom/disney/wdpro/opp/dine/review/adapter/AlcoholCheckDA$Listener;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/opp/dine/review/adapter/ReviewAndPurchaseTermsAndConditionsDA$Listener;Lcom/disney/wdpro/opp/dine/review/adapter/ReviewAndPurchaseFooterDA$Listener;Lcom/disney/wdpro/opp/dine/review/adapter/AlcoholCheckDA$Listener;)V", "reviewAndPurchaseViewModel", "Lcom/disney/wdpro/opp/dine/ui/model/ReviewAndPurchaseViewModel;", "setReviewAndPurchaseDetails", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "addVisaRemovalReminder", "removeVisaRemovalReminder", "updateFooter", "model", "Lcom/disney/wdpro/opp/dine/ui/model/ReviewAndPurchaseFooterRecyclerModel;", "clearItems", "addAlcoholCheck", "Lcom/disney/wdpro/opp/dine/ui/model/AlcoholCheckRecyclerModel;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nReviewAndPurchaseLowerViewAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReviewAndPurchaseLowerViewAdapter.kt\ncom/disney/wdpro/opp/dine/review/adapter/ReviewAndPurchaseLowerViewAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,124:1\n1#2:125\n360#3,7:126\n360#3,7:133\n*S KotlinDebug\n*F\n+ 1 ReviewAndPurchaseLowerViewAdapter.kt\ncom/disney/wdpro/opp/dine/review/adapter/ReviewAndPurchaseLowerViewAdapter\n*L\n89#1:126,7\n99#1:133,7\n*E\n"})
public final class ReviewAndPurchaseLowerViewAdapter extends BaseDinePlanCartViewAdapter {
    public static final int $stable = 8;

    @Nullable
    private ReviewAndPurchaseViewModel reviewAndPurchaseViewModel;

    public ReviewAndPurchaseLowerViewAdapter(@NotNull Context context, @NotNull ReviewAndPurchaseTermsAndConditionsDA.Listener listener, @NotNull ReviewAndPurchaseFooterDA.Listener listener2, @NotNull AlcoholCheckDA.Listener listener3) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "termAndConditionsActions");
        Intrinsics.checkNotNullParameter(listener2, "purchaseListener");
        Intrinsics.checkNotNullParameter(listener3, "alcoholCheckListener");
        m1 m1Var = ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters;
        m1Var.k(BaseDinePlanSummaryDA.VIEW_TYPE, new ReviewAndPurchaseDinePlanSummaryDA());
        m1Var.k(ReviewAndPurchaseTermsAndConditionsDA.VIEW_TYPE, new com.disney.wdpro.support.recyclerview.a(new ReviewAndPurchaseTermsAndConditionsDA(context, listener), new ReviewAndPurchaseTermsAndConditionsAccessibilityDA()));
        m1Var.k(BaseItemCountDA.VIEW_TYPE, new ItemCountDA());
        m1Var.k(ReviewAndPurchaseFooterDA.VIEW_TYPE, new com.disney.wdpro.support.recyclerview.a(new ReviewAndPurchaseFooterDA(listener2), new ReviewAndPurchaseFooterAccessibilityDA()));
        m1Var.k(AlcoholCheckDA.VIEW_TYPE, new AlcoholCheckDA(listener3));
        m1Var.k(2019, new DinePlanCartDividerDA());
        m1Var.k(14000, new OppDividerDA(0, 1, (DefaultConstructorMarker) null));
        m1Var.k(BaseLabelAndPriceDA.VIEW_TYPE, new com.disney.wdpro.support.recyclerview.a(new ReviewAndPurchaseLabelAndPriceDA(), new LabelAndPriceAccessibilityDA()));
        m1Var.k(BaseTotalPaymentDA.VIEW_TYPE, new com.disney.wdpro.support.recyclerview.a(new ReviewTotalPaymentDA(), new BaseTotalPaymentAccessibilityDA()));
        m1Var.k(BaseAmountChargedToCardDA.VIEW_TYPE, new com.disney.wdpro.support.recyclerview.a(new ReviewAndPurchaseAmountChargedToCardDA(), new AmountChargedToCardAccessibilityDA()));
        m1Var.k(VisaPaymentRemovalDA.VIEW_TYPE, new VisaPaymentRemovalDA());
    }

    private final void addAlcoholCheck(AlcoholCheckRecyclerModel model) {
        List list = ((com.disney.wdpro.commons.adapter.e) this).items;
        addDivider();
        list.add(model);
        addDivider();
    }

    public final void addVisaRemovalReminder() {
        List list = ((com.disney.wdpro.commons.adapter.e) this).items;
        if (list == null || list.isEmpty()) {
            return;
        }
        List list2 = ((com.disney.wdpro.commons.adapter.e) this).items;
        ReviewAndPurchaseViewModel reviewAndPurchaseViewModel = this.reviewAndPurchaseViewModel;
        list2.add(0, reviewAndPurchaseViewModel != null ? reviewAndPurchaseViewModel.getVisaPaymentRemovalModel() : null);
        notifyItemInserted(0);
    }

    public final void clearItems() {
        clearItemsAndNotify();
    }

    public final void removeVisaRemovalReminder() {
        List list = ((com.disney.wdpro.commons.adapter.e) this).items;
        Intrinsics.checkNotNullExpressionValue(list, "items");
        Iterator it = list.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            com.disney.wdpro.fnb.commons.adapter.b bVar = (com.disney.wdpro.fnb.commons.adapter.b) it.next();
            if (bVar != null && bVar.getViewType() == 13001) {
                break;
            } else {
                i++;
            }
        }
        if (i != -1) {
            ((com.disney.wdpro.commons.adapter.e) this).items.remove(i);
            notifyItemRemoved(i);
        }
    }

    public final void setReviewAndPurchaseDetails(@NotNull ReviewAndPurchaseViewModel reviewAndPurchaseViewModel) {
        Intrinsics.checkNotNullParameter(reviewAndPurchaseViewModel, "reviewAndPurchaseViewModel");
        this.reviewAndPurchaseViewModel = reviewAndPurchaseViewModel;
        clearItemsAndNotify();
        addDivider();
        OrderSummaryViewModelWrapper orderSummaryViewModelWrapper = reviewAndPurchaseViewModel.getOrderSummaryViewModelWrapper();
        if (orderSummaryViewModelWrapper != null) {
            List list = ((com.disney.wdpro.commons.adapter.e) this).items;
            List summaryDetails = orderSummaryViewModelWrapper.getSummaryDetails();
            Intrinsics.checkNotNullExpressionValue(summaryDetails, "getSummaryDetails(...)");
            list.addAll(summaryDetails);
        }
        AlcoholCheckRecyclerModel alcoholCheckRecyclerModel = reviewAndPurchaseViewModel.getAlcoholCheckRecyclerModel();
        if (alcoholCheckRecyclerModel != null) {
            addAlcoholCheck(alcoholCheckRecyclerModel);
        }
        ((com.disney.wdpro.commons.adapter.e) this).items.add(ReviewAndPurchaseTermsAndConditionsDA.REVIEW_FOOTER_VIEW_TYPE);
        ReviewAndPurchaseFooterRecyclerModel reviewAndPurchaseFooterRecyclerModel = reviewAndPurchaseViewModel.getReviewAndPurchaseFooterRecyclerModel();
        if (reviewAndPurchaseFooterRecyclerModel != null) {
            ((com.disney.wdpro.commons.adapter.e) this).items.add(reviewAndPurchaseFooterRecyclerModel);
        }
        notifyDataSetChanged();
    }

    public final void updateFooter(@NotNull ReviewAndPurchaseFooterRecyclerModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        ReviewAndPurchaseViewModel reviewAndPurchaseViewModel = this.reviewAndPurchaseViewModel;
        if (reviewAndPurchaseViewModel != null) {
            List list = ((com.disney.wdpro.commons.adapter.e) this).items;
            Intrinsics.checkNotNullExpressionValue(list, "items");
            Iterator it = list.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                } else if (((com.disney.wdpro.fnb.commons.adapter.b) it.next()).getViewType() == 2011) {
                    break;
                } else {
                    i++;
                }
            }
            if (i != -1) {
                reviewAndPurchaseViewModel.setReviewAndPurchaseFooterRecyclerModel(model);
                ((com.disney.wdpro.commons.adapter.e) this).items.remove(i);
                ((com.disney.wdpro.commons.adapter.e) this).items.add(i, model);
                notifyItemChanged(i);
                return;
            }
            ((com.disney.wdpro.commons.adapter.e) this).items.add(model);
            List list2 = ((com.disney.wdpro.commons.adapter.e) this).items;
            Intrinsics.checkNotNullExpressionValue(list2, "items");
            notifyItemInserted(CollectionsKt.getLastIndex(list2));
        }
    }
}

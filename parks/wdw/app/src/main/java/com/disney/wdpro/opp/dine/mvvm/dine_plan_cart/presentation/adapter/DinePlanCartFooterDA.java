package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.fnb.commons.views.ViewExtKt;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.databinding.OppDinePlanCartFooterViewBinding;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.adapter.model.DinePlanCartFooterCopyModel;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.adapter.model.DinePlanCartFooterRecyclerModel;
import com.disney.wdpro.opp.dine.mvvm.product.model.ProductPriceModel;
import com.disney.wdpro.opp.dine.ui.model.DinePlanCouponItem;
import com.disney.wdpro.opp.dine.ui.util.ViewExtensionKt;
import com.disney.wdpro.opp.dine.ui.widget.DinePlanCouponsView;
import com.disney.wdpro.opp.dine.util.OppDineUtils;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00122\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0013\u0014\u0012B\u0013\b\u0000\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/DinePlanCartFooterDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/DinePlanCartFooterDA$CartFooterViewHolder;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartFooterRecyclerModel;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/DinePlanCartFooterDA$Listener;", "listener", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/DinePlanCartFooterDA$Listener;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/DinePlanCartFooterDA$CartFooterViewHolder;", "holder", "item", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBindViewHolder", "(Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/DinePlanCartFooterDA$CartFooterViewHolder;Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartFooterRecyclerModel;)V", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/DinePlanCartFooterDA$Listener;", "Companion", "CartFooterViewHolder", "Listener", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DinePlanCartFooterDA implements com.disney.wdpro.commons.adapter.c<CartFooterViewHolder, DinePlanCartFooterRecyclerModel> {
    public static final int VIEW_TYPE = 2018;

    @Nullable
    private final Listener listener;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010!\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0019R\u0014\u0010\"\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u001cR\u0014\u0010#\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0019R\u0014\u0010$\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\u001cR\u0014\u0010%\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u001cR\u0014\u0010&\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010\u001cR\u0014\u0010'\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u001cR\u0011\u0010*\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006+"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/DinePlanCartFooterDA$CartFooterViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/opp/dine/databinding/OppDinePlanCartFooterViewBinding;", "binding", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/DinePlanCartFooterDA;Lcom/disney/wdpro/opp/dine/databinding/OppDinePlanCartFooterViewBinding;)V", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartFooterCopyModel;", "copyModel", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "setCopyModel", "(Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartFooterCopyModel;)V", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartFooterRecyclerModel;", "model", "bind", "(Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartFooterRecyclerModel;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "contentDescription", "setSubtotalContentDescription", "(Ljava/lang/CharSequence;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "priceIntegralFormat", "Ljava/lang/String;", "priceFractionFormat", "Landroid/view/View;", "cashContainer", "Landroid/view/View;", "Landroid/widget/TextView;", "cashTotalPrice", "Landroid/widget/TextView;", "cashTotalPriceCent", "Lcom/disney/wdpro/opp/dine/ui/widget/DinePlanCouponsView;", "diningPlanCouponsView", "Lcom/disney/wdpro/opp/dine/ui/widget/DinePlanCouponsView;", "couponsWarningView", "couponsWarningText", "subtotalContainer", "subtotalTextView", "modifyButton", "reviewOrderButton", "addMoreItemsButton", "getSubtotalText", "()Ljava/lang/String;", "subtotalText", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class CartFooterViewHolder extends RecyclerView.g0 {

        @NotNull
        private final TextView addMoreItemsButton;

        @NotNull
        private final View cashContainer;

        @NotNull
        private final TextView cashTotalPrice;

        @NotNull
        private final TextView cashTotalPriceCent;

        @NotNull
        private final TextView couponsWarningText;

        @NotNull
        private final View couponsWarningView;

        @NotNull
        private final DinePlanCouponsView diningPlanCouponsView;

        @NotNull
        private final TextView modifyButton;

        @NotNull
        private final String priceFractionFormat;

        @NotNull
        private final String priceIntegralFormat;

        @NotNull
        private final TextView reviewOrderButton;

        @NotNull
        private final View subtotalContainer;

        @NotNull
        private final TextView subtotalTextView;
        final /* synthetic */ DinePlanCartFooterDA this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CartFooterViewHolder(@NotNull final DinePlanCartFooterDA dinePlanCartFooterDA, OppDinePlanCartFooterViewBinding oppDinePlanCartFooterViewBinding) {
            super(oppDinePlanCartFooterViewBinding.getRoot());
            Intrinsics.checkNotNullParameter(oppDinePlanCartFooterViewBinding, "binding");
            this.this$0 = dinePlanCartFooterDA;
            RelativeLayout relativeLayout = oppDinePlanCartFooterViewBinding.oppDineCartFooterCashContainer;
            Intrinsics.checkNotNullExpressionValue(relativeLayout, "oppDineCartFooterCashContainer");
            this.cashContainer = relativeLayout;
            TextView textView = oppDinePlanCartFooterViewBinding.oppDineCartFooterTotalPrice;
            Intrinsics.checkNotNullExpressionValue(textView, "oppDineCartFooterTotalPrice");
            this.cashTotalPrice = textView;
            TextView textView2 = oppDinePlanCartFooterViewBinding.oppDineCartFooterTotalPriceCent;
            Intrinsics.checkNotNullExpressionValue(textView2, "oppDineCartFooterTotalPriceCent");
            this.cashTotalPriceCent = textView2;
            DinePlanCouponsView dinePlanCouponsView = oppDinePlanCartFooterViewBinding.oppDineCartFooterDiningPlanContainer;
            Intrinsics.checkNotNullExpressionValue(dinePlanCouponsView, "oppDineCartFooterDiningPlanContainer");
            this.diningPlanCouponsView = dinePlanCouponsView;
            LinearLayout linearLayout = oppDinePlanCartFooterViewBinding.oppDineCartFooterWarning.oppDinePlanWarningTwoCoupons;
            Intrinsics.checkNotNullExpressionValue(linearLayout, "oppDinePlanWarningTwoCoupons");
            this.couponsWarningView = linearLayout;
            TextView textView3 = oppDinePlanCartFooterViewBinding.oppDineCartFooterWarning.oppDinePlanCouponTitle;
            Intrinsics.checkNotNullExpressionValue(textView3, "oppDinePlanCouponTitle");
            this.couponsWarningText = textView3;
            RelativeLayout relativeLayout2 = oppDinePlanCartFooterViewBinding.oppDineCartFooterCashContainer;
            Intrinsics.checkNotNullExpressionValue(relativeLayout2, "oppDineCartFooterCashContainer");
            this.subtotalContainer = relativeLayout2;
            TextView textView4 = oppDinePlanCartFooterViewBinding.oppDineCartItemSubtotalTitle;
            Intrinsics.checkNotNullExpressionValue(textView4, "oppDineCartItemSubtotalTitle");
            this.subtotalTextView = textView4;
            TextView textView5 = oppDinePlanCartFooterViewBinding.oppDineCartFooterModifyButton;
            Intrinsics.checkNotNullExpressionValue(textView5, "oppDineCartFooterModifyButton");
            this.modifyButton = textView5;
            TextView textView6 = oppDinePlanCartFooterViewBinding.oppDineCartFooterReviewOrderButton;
            Intrinsics.checkNotNullExpressionValue(textView6, "oppDineCartFooterReviewOrderButton");
            this.reviewOrderButton = textView6;
            TextView textView7 = oppDinePlanCartFooterViewBinding.oppDineCartFooterAddMoreItems;
            Intrinsics.checkNotNullExpressionValue(textView7, "oppDineCartFooterAddMoreItems");
            this.addMoreItemsButton = textView7;
            Context context = ((RecyclerView.g0) this).itemView.getContext();
            String string = context.getString(R.string.opp_dine_menu_price_integral_format);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.priceIntegralFormat = string;
            String string2 = context.getString(R.string.opp_dine_menu_price_fraction_format);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            this.priceFractionFormat = string2;
            ViewExtensionKt.setSafeOnClickListener(textView5, new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.adapter.b
                public final Object invoke(Object obj) {
                    return DinePlanCartFooterDA.CartFooterViewHolder._init_$lambda$0(dinePlanCartFooterDA, (View) obj);
                }
            });
            ViewExtensionKt.setSafeOnClickListener(textView6, new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.adapter.c
                public final Object invoke(Object obj) {
                    return DinePlanCartFooterDA.CartFooterViewHolder._init_$lambda$1(dinePlanCartFooterDA, (View) obj);
                }
            });
            ViewExtensionKt.setSafeOnClickListener(textView7, new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.adapter.d
                public final Object invoke(Object obj) {
                    return DinePlanCartFooterDA.CartFooterViewHolder._init_$lambda$2(dinePlanCartFooterDA, (View) obj);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit _init_$lambda$0(DinePlanCartFooterDA dinePlanCartFooterDA, View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            Listener listener = dinePlanCartFooterDA.listener;
            if (listener != null) {
                listener.onModifyButtonClicked();
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit _init_$lambda$1(DinePlanCartFooterDA dinePlanCartFooterDA, View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            Listener listener = dinePlanCartFooterDA.listener;
            if (listener != null) {
                listener.onReviewOrderButtonClicked();
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit _init_$lambda$2(DinePlanCartFooterDA dinePlanCartFooterDA, View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            Listener listener = dinePlanCartFooterDA.listener;
            if (listener != null) {
                listener.onAddMoreItemsClicked();
            }
            return Unit.INSTANCE;
        }

        private final void setCopyModel(DinePlanCartFooterCopyModel copyModel) {
            if (copyModel == null) {
                return;
            }
            this.subtotalTextView.setText(copyModel.getSubtotal());
            this.diningPlanCouponsView.setCouponTitle(copyModel.getDiningPlanTotal());
            this.reviewOrderButton.setText(copyModel.getReviewOrderSummaryCTA());
            this.addMoreItemsButton.setText(copyModel.getAddMoreItemsCTA());
            this.modifyButton.setText(copyModel.getModifyOrderCTA());
            this.couponsWarningText.setText(copyModel.getDoubleEntitlementDisclaimer());
        }

        public final void bind(@NotNull DinePlanCartFooterRecyclerModel model) {
            Intrinsics.checkNotNullParameter(model, "model");
            List<DinePlanCouponItem> sortedDinePlanCartFooterItems = model.getSortedDinePlanCartFooterItems();
            setCopyModel(model.getCopyModel());
            if (model.hasDiningPlan()) {
                this.diningPlanCouponsView.setCoupons(sortedDinePlanCartFooterItems);
                ViewExtKt.j(this.diningPlanCouponsView);
            } else {
                ViewExtKt.i(this.diningPlanCouponsView);
            }
            if (model.getTotalPrice() > 0) {
                ViewExtKt.j(this.cashContainer);
                ProductPriceModel priceInDollarsAndCentsFormat = OppDineUtils.getPriceInDollarsAndCentsFormat(model.getTotalPrice());
                TextView textView = this.cashTotalPrice;
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format(Locale.getDefault(), this.priceIntegralFormat, Arrays.copyOf(new Object[]{Integer.valueOf(priceInDollarsAndCentsFormat.getDollars())}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                textView.setText(str);
                TextView textView2 = this.cashTotalPriceCent;
                String str2 = String.format(Locale.getDefault(), this.priceFractionFormat, Arrays.copyOf(new Object[]{Integer.valueOf(priceInDollarsAndCentsFormat.getCents())}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                textView2.setText(str2);
            } else {
                ViewExtKt.i(this.cashContainer);
            }
            this.couponsWarningView.setVisibility(model.getShowWarningMealMessage() ? 0 : 8);
            this.modifyButton.setVisibility(model.isEnabled() ? 8 : 0);
        }

        @NotNull
        public final String getSubtotalText() {
            return this.subtotalTextView.getText().toString();
        }

        public final void setSubtotalContentDescription(@Nullable CharSequence contentDescription) {
            this.subtotalContainer.setContentDescription(contentDescription);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/DinePlanCartFooterDA$Listener;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onModifyButtonClicked", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onReviewOrderButtonClicked", "onAddMoreItemsClicked", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Listener {
        void onAddMoreItemsClicked();

        void onModifyButtonClicked();

        void onReviewOrderButtonClicked();
    }

    public DinePlanCartFooterDA(@Nullable Listener listener) {
        this.listener = listener;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public CartFooterViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        OppDinePlanCartFooterViewBinding oppDinePlanCartFooterViewBindingInflate = OppDinePlanCartFooterViewBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(oppDinePlanCartFooterViewBindingInflate, "inflate(...)");
        return new CartFooterViewHolder(this, oppDinePlanCartFooterViewBindingInflate);
    }

    public void onBindViewHolder(@NotNull CartFooterViewHolder holder, @NotNull DinePlanCartFooterRecyclerModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}

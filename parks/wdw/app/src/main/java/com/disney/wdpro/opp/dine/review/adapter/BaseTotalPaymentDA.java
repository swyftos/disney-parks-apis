package com.disney.wdpro.opp.dine.review.adapter;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.mvvm.product.model.ProductPriceModel;
import com.disney.wdpro.opp.dine.ui.util.ViewExtensionKt;
import com.disney.wdpro.opp.dine.util.OppDineUtils;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b'\u0018\u0000 \u00122\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0013\u0014\u0012B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00020\u000f2\n\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/opp/dine/review/adapter/BaseTotalPaymentDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/opp/dine/review/adapter/BaseTotalPaymentDA$ViewHolder;", "Lcom/disney/wdpro/opp/dine/review/adapter/BaseTotalPaymentDA$Model;", "<init>", "()V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getLayoutId", "()I", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/opp/dine/review/adapter/BaseTotalPaymentDA$ViewHolder;", "holder", "item", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBindViewHolder", "(Lcom/disney/wdpro/opp/dine/review/adapter/BaseTotalPaymentDA$ViewHolder;Lcom/disney/wdpro/opp/dine/review/adapter/BaseTotalPaymentDA$Model;)V", "Companion", "ViewHolder", "Model", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class BaseTotalPaymentDA implements com.disney.wdpro.commons.adapter.c<ViewHolder, Model> {
    public static final int $stable = 0;
    public static final int VIEW_TYPE = 2001;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u0003\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\r\u001a\u0004\b\u0011\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/opp/dine/review/adapter/BaseTotalPaymentDA$Model;", "Lcom/disney/wdpro/fnb/commons/adapter/b;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "isOrderPlaced", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "totalAmountDue", "showEntitlementWarningMessage", "Lcom/disney/wdpro/opp/dine/review/adapter/BaseTotalPaymentCopyModel;", "copyModel", "<init>", "(ZIZLcom/disney/wdpro/opp/dine/review/adapter/BaseTotalPaymentCopyModel;)V", "getViewType", "()I", "Z", "()Z", "I", "getTotalAmountDue", "getShowEntitlementWarningMessage", "Lcom/disney/wdpro/opp/dine/review/adapter/BaseTotalPaymentCopyModel;", "getCopyModel", "()Lcom/disney/wdpro/opp/dine/review/adapter/BaseTotalPaymentCopyModel;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Model extends com.disney.wdpro.fnb.commons.adapter.b {
        public static final int $stable = com.disney.wdpro.fnb.commons.adapter.b.$stable;

        @NotNull
        private final BaseTotalPaymentCopyModel copyModel;
        private final boolean isOrderPlaced;
        private final boolean showEntitlementWarningMessage;
        private final int totalAmountDue;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Model(boolean z, int i, boolean z2, @NotNull BaseTotalPaymentCopyModel baseTotalPaymentCopyModel) {
            super(false, 1, (DefaultConstructorMarker) null);
            Intrinsics.checkNotNullParameter(baseTotalPaymentCopyModel, "copyModel");
            this.isOrderPlaced = z;
            this.totalAmountDue = i;
            this.showEntitlementWarningMessage = z2;
            this.copyModel = baseTotalPaymentCopyModel;
        }

        @NotNull
        public final BaseTotalPaymentCopyModel getCopyModel() {
            return this.copyModel;
        }

        public final boolean getShowEntitlementWarningMessage() {
            return this.showEntitlementWarningMessage;
        }

        public final int getTotalAmountDue() {
            return this.totalAmountDue;
        }

        public int getViewType() {
            return BaseTotalPaymentDA.VIEW_TYPE;
        }

        /* JADX INFO: renamed from: isOrderPlaced, reason: from getter */
        public final boolean getIsOrderPlaced() {
            return this.isOrderPlaced;
        }
    }

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0011R\u0014\u0010\u0017\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0011R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0015¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/opp/dine/review/adapter/BaseTotalPaymentDA$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Lcom/disney/wdpro/opp/dine/review/adapter/BaseTotalPaymentDA;Landroid/view/ViewGroup;)V", "Lcom/disney/wdpro/opp/dine/review/adapter/BaseTotalPaymentDA$Model;", "model", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "bind", "(Lcom/disney/wdpro/opp/dine/review/adapter/BaseTotalPaymentDA$Model;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "contentDescription", "setTotalPaymentContentDescription", "(Ljava/lang/CharSequence;)V", "Landroid/widget/TextView;", "dollarTextView", "Landroid/widget/TextView;", "centsTextView", "Landroid/view/View;", "totalPaymentView", "Landroid/view/View;", "totalPaymentTextView", "dollarSignTextView", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "priceFractionFormat", "Ljava/lang/String;", "entitlementWarningView", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ViewHolder extends RecyclerView.g0 {

        @NotNull
        private final TextView centsTextView;

        @NotNull
        private final TextView dollarSignTextView;

        @NotNull
        private final TextView dollarTextView;

        @NotNull
        private final View entitlementWarningView;

        @NotNull
        private final String priceFractionFormat;
        final /* synthetic */ BaseTotalPaymentDA this$0;

        @NotNull
        private final TextView totalPaymentTextView;

        @NotNull
        private final View totalPaymentView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull BaseTotalPaymentDA baseTotalPaymentDA, ViewGroup viewGroup) {
            super(ViewExtensionKt.inflate$default(viewGroup, baseTotalPaymentDA.getLayoutId(), false, 2, (Object) null));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = baseTotalPaymentDA;
            View viewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_dine_total_payment_dollar);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.dollarTextView = (TextView) viewFindViewById;
            View viewFindViewById2 = ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_dine_total_payment_dollar_cents);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.centsTextView = (TextView) viewFindViewById2;
            View viewFindViewById3 = ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_dine_total_payment_container);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.totalPaymentView = viewFindViewById3;
            View viewFindViewById4 = ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_dine_total_payment_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.totalPaymentTextView = (TextView) viewFindViewById4;
            View viewFindViewById5 = ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_dine_total_payment_dollar_sign);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.dollarSignTextView = (TextView) viewFindViewById5;
            String string = viewGroup.getContext().getString(R.string.opp_dine_menu_price_fraction_format);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.priceFractionFormat = string;
            View viewFindViewById6 = ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_dine_total_payment_entitlement_warning);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.entitlementWarningView = viewFindViewById6;
        }

        public final void bind(@NotNull Model model) {
            Intrinsics.checkNotNullParameter(model, "model");
            this.totalPaymentTextView.setText(model.getIsOrderPlaced() ? model.getCopyModel().getTotalPayment() : model.getCopyModel().getTotalPaymentDue());
            ProductPriceModel priceInDollarsAndCentsFormat = OppDineUtils.getPriceInDollarsAndCentsFormat(model.getTotalAmountDue());
            if (priceInDollarsAndCentsFormat.isNegativePrice()) {
                this.dollarTextView.setText(String.valueOf(priceInDollarsAndCentsFormat.getDollarsAbs()));
                TextView textView = this.centsTextView;
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format(Locale.US, this.priceFractionFormat, Arrays.copyOf(new Object[]{Integer.valueOf(priceInDollarsAndCentsFormat.getCentsAbs())}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                textView.setText(str);
                this.dollarSignTextView.setText(R.string.opp_dine_cart_footer_subtotal_price_minus_symbol);
            } else {
                this.dollarTextView.setText(String.valueOf(priceInDollarsAndCentsFormat.getDollars()));
                TextView textView2 = this.centsTextView;
                StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                String str2 = String.format(Locale.US, this.priceFractionFormat, Arrays.copyOf(new Object[]{Integer.valueOf(priceInDollarsAndCentsFormat.getCents())}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                textView2.setText(str2);
            }
            View view = this.entitlementWarningView;
            view.setVisibility(model.getShowEntitlementWarningMessage() ? 0 : 8);
            String doubleCouponDisclaimer = model.getCopyModel().getDoubleCouponDisclaimer();
            if (doubleCouponDisclaimer == null || StringsKt.isBlank(doubleCouponDisclaimer)) {
                return;
            }
            ((TextView) view.findViewById(R.id.opp_dine_plan_coupon_title)).setText(model.getCopyModel().getDoubleCouponDisclaimer());
        }

        public final void setTotalPaymentContentDescription(@NotNull CharSequence contentDescription) {
            Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
            this.totalPaymentView.setContentDescription(contentDescription);
        }
    }

    public abstract int getLayoutId();

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, parent);
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}

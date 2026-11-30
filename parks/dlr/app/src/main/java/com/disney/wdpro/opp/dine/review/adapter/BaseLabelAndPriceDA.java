package com.disney.wdpro.opp.dine.review.adapter;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.product.model.ProductPriceModel;
import com.disney.wdpro.opp.dine.ui.util.ViewExtensionKt;
import com.disney.wdpro.opp.dine.util.OppDineUtils;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b'\u0018\u0000 \u00122\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0013\u0014\u0012B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00020\u000f2\n\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/opp/dine/review/adapter/BaseLabelAndPriceDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/opp/dine/review/adapter/BaseLabelAndPriceDA$ViewHolder;", "Lcom/disney/wdpro/opp/dine/review/adapter/BaseLabelAndPriceDA$Model;", "<init>", "()V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getLayoutId", "()I", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/opp/dine/review/adapter/BaseLabelAndPriceDA$ViewHolder;", "holder", "item", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBindViewHolder", "(Lcom/disney/wdpro/opp/dine/review/adapter/BaseLabelAndPriceDA$ViewHolder;Lcom/disney/wdpro/opp/dine/review/adapter/BaseLabelAndPriceDA$Model;)V", "Companion", "ViewHolder", "Model", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class BaseLabelAndPriceDA implements com.disney.wdpro.commons.adapter.c<ViewHolder, Model> {
    public static final int $stable = 0;
    public static final int VIEW_TYPE = 1998;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB#\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0007\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/opp/dine/review/adapter/BaseLabelAndPriceDA$Model;", "Lcom/disney/wdpro/fnb/commons/adapter/b;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "label", "Lcom/disney/wdpro/opp/dine/mvvm/product/model/ProductPriceModel;", "priceModel", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "isPromotion", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/opp/dine/mvvm/product/model/ProductPriceModel;Z)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "price", "(Ljava/lang/String;IZ)V", "getViewType", "()I", "Ljava/lang/String;", "getLabel", "()Ljava/lang/String;", "Lcom/disney/wdpro/opp/dine/mvvm/product/model/ProductPriceModel;", "getPriceModel", "()Lcom/disney/wdpro/opp/dine/mvvm/product/model/ProductPriceModel;", "Z", "()Z", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Model extends com.disney.wdpro.fnb.commons.adapter.b {
        public static final int $stable = com.disney.wdpro.fnb.commons.adapter.b.$stable;
        private final boolean isPromotion;

        @NotNull
        private final String label;

        @NotNull
        private final ProductPriceModel priceModel;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        @JvmOverloads
        public Model(@NotNull String str, int i) {
            this(str, i, false, 4, (DefaultConstructorMarker) null);
            Intrinsics.checkNotNullParameter(str, "label");
        }

        @NotNull
        public final String getLabel() {
            return this.label;
        }

        @NotNull
        public final ProductPriceModel getPriceModel() {
            return this.priceModel;
        }

        public int getViewType() {
            return BaseLabelAndPriceDA.VIEW_TYPE;
        }

        /* JADX INFO: renamed from: isPromotion, reason: from getter */
        public final boolean getIsPromotion() {
            return this.isPromotion;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Model(@NotNull String str, @NotNull ProductPriceModel productPriceModel, boolean z) {
            super(false, 1, (DefaultConstructorMarker) null);
            Intrinsics.checkNotNullParameter(str, "label");
            Intrinsics.checkNotNullParameter(productPriceModel, "priceModel");
            this.label = str;
            this.priceModel = productPriceModel;
            this.isPromotion = z;
        }

        public /* synthetic */ Model(String str, ProductPriceModel productPriceModel, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, productPriceModel, (i & 4) != 0 ? false : z);
        }

        public /* synthetic */ Model(String str, int i, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i, (i2 & 4) != 0 ? false : z);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        @JvmOverloads
        public Model(@NotNull String str, int i, boolean z) {
            Intrinsics.checkNotNullParameter(str, "label");
            ProductPriceModel priceInDollarsAndCentsFormat = OppDineUtils.getPriceInDollarsAndCentsFormat(i);
            Intrinsics.checkNotNullExpressionValue(priceInDollarsAndCentsFormat, "getPriceInDollarsAndCentsFormat(...)");
            this(str, priceInDollarsAndCentsFormat, z);
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0017\u0010\u000f\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u000e\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/opp/dine/review/adapter/BaseLabelAndPriceDA$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Lcom/disney/wdpro/opp/dine/review/adapter/BaseLabelAndPriceDA;Landroid/view/ViewGroup;)V", "Lcom/disney/wdpro/opp/dine/review/adapter/BaseLabelAndPriceDA$Model;", "model", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "setLabelText", "(Lcom/disney/wdpro/opp/dine/review/adapter/BaseLabelAndPriceDA$Model;)V", "bind", "Landroid/widget/TextView;", "labelTextView", "Landroid/widget/TextView;", "priceTextView", "getPriceTextView", "()Landroid/widget/TextView;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "positivePriceFormat", "Ljava/lang/String;", "negativePriceFormat", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ViewHolder extends RecyclerView.g0 {

        @NotNull
        private final TextView labelTextView;

        @NotNull
        private final String negativePriceFormat;

        @NotNull
        private final String positivePriceFormat;

        @NotNull
        private final TextView priceTextView;
        final /* synthetic */ BaseLabelAndPriceDA this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull BaseLabelAndPriceDA baseLabelAndPriceDA, ViewGroup viewGroup) {
            super(ViewExtensionKt.inflate$default(viewGroup, baseLabelAndPriceDA.getLayoutId(), false, 2, (Object) null));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = baseLabelAndPriceDA;
            View viewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_dine_label_and_price_label);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.labelTextView = (TextView) viewFindViewById;
            View viewFindViewById2 = ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_dine_label_and_price_label_price);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.priceTextView = (TextView) viewFindViewById2;
            String string = ((RecyclerView.g0) this).itemView.getContext().getString(R.string.opp_dine_common_price_format);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.positivePriceFormat = string;
            String string2 = ((RecyclerView.g0) this).itemView.getContext().getString(R.string.opp_dine_common_price_format_negative);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            this.negativePriceFormat = string2;
        }

        private final void setLabelText(Model model) {
            this.labelTextView.setText(model.getIsPromotion() ? com.disney.wdpro.support.font.a.b(((RecyclerView.g0) this).itemView.getContext(), model.getLabel(), R.style.opp_dine_review_promotion_label, com.disney.wdpro.support.font.a.d(((RecyclerView.g0) this).itemView.getContext())) : model.getLabel());
        }

        public final void bind(@NotNull Model model) {
            Intrinsics.checkNotNullParameter(model, "model");
            setLabelText(model);
            ProductPriceModel priceModel = model.getPriceModel();
            TextView textView = this.priceTextView;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(Locale.US, priceModel.isNegativePrice() ? this.negativePriceFormat : this.positivePriceFormat, Arrays.copyOf(new Object[]{Integer.valueOf(priceModel.getDollarsAbs()), Integer.valueOf(priceModel.getCentsAbs())}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView.setText(str);
        }

        @NotNull
        public final TextView getPriceTextView() {
            return this.priceTextView;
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

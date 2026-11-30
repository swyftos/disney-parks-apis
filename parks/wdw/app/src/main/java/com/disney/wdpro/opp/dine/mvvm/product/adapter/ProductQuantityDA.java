package com.disney.wdpro.opp.dine.mvvm.product.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.databinding.OppDineProductQuantityBinding;
import com.disney.wdpro.opp.dine.ui.model.ProductQuantityRecyclerModel;
import com.disney.wdpro.opp.dine.ui.widget.OppDineStepperNumberPicker;
import com.disney.wdpro.opp.dine.ui.widget.StepperNumberPicker;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00122\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0013\u0014\u0012B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductQuantityDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductQuantityDA$ProductQuantityViewHolder;", "Lcom/disney/wdpro/opp/dine/ui/model/ProductQuantityRecyclerModel;", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductQuantityDA$ActionListener;", "listener", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductQuantityDA$ActionListener;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductQuantityDA$ProductQuantityViewHolder;", "holder", "item", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBindViewHolder", "(Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductQuantityDA$ProductQuantityViewHolder;Lcom/disney/wdpro/opp/dine/ui/model/ProductQuantityRecyclerModel;)V", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductQuantityDA$ActionListener;", "Companion", "ActionListener", "ProductQuantityViewHolder", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ProductQuantityDA implements com.disney.wdpro.commons.adapter.c<ProductQuantityViewHolder, ProductQuantityRecyclerModel> {
    public static final int VIEW_TYPE = 2102;

    @NotNull
    private final ActionListener listener;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductQuantityDA$ActionListener;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onQuantityChanged", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "quantity", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ActionListener {
        void onQuantityChanged(int quantity);
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0016\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductQuantityDA$ProductQuantityViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/opp/dine/databinding/OppDineProductQuantityBinding;", "binding", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductQuantityDA;Lcom/disney/wdpro/opp/dine/databinding/OppDineProductQuantityBinding;)V", "Lcom/disney/wdpro/opp/dine/ui/model/ProductQuantityRecyclerModel;", "model", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "bind", "(Lcom/disney/wdpro/opp/dine/ui/model/ProductQuantityRecyclerModel;)V", "Lcom/disney/wdpro/opp/dine/ui/widget/OppDineStepperNumberPicker;", "quantityStepper", "Lcom/disney/wdpro/opp/dine/ui/widget/OppDineStepperNumberPicker;", "Landroid/widget/TextView;", "header", "Landroid/widget/TextView;", "getHeader", "()Landroid/widget/TextView;", "Landroid/view/View;", "getQuantityCountView", "()Landroid/view/View;", "quantityCountView", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ProductQuantityViewHolder extends RecyclerView.g0 {

        @NotNull
        private final TextView header;

        @NotNull
        private final OppDineStepperNumberPicker quantityStepper;
        final /* synthetic */ ProductQuantityDA this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProductQuantityViewHolder(@NotNull final ProductQuantityDA productQuantityDA, OppDineProductQuantityBinding oppDineProductQuantityBinding) {
            super(oppDineProductQuantityBinding.getRoot());
            Intrinsics.checkNotNullParameter(oppDineProductQuantityBinding, "binding");
            this.this$0 = productQuantityDA;
            OppDineStepperNumberPicker oppDineStepperNumberPicker = oppDineProductQuantityBinding.oppDineProductQuantityStepper;
            Intrinsics.checkNotNullExpressionValue(oppDineStepperNumberPicker, "oppDineProductQuantityStepper");
            this.quantityStepper = oppDineStepperNumberPicker;
            TextView textView = oppDineProductQuantityBinding.oppDineProductQuantityHeader;
            Intrinsics.checkNotNullExpressionValue(textView, "oppDineProductQuantityHeader");
            this.header = textView;
            oppDineStepperNumberPicker.setMinValueSupported(1);
            oppDineStepperNumberPicker.setMaxValueSupported(999);
            oppDineStepperNumberPicker.setPlusButtonClickListener(new StepperNumberPicker.PlusButtonClickListener() { // from class: com.disney.wdpro.opp.dine.mvvm.product.adapter.h
                public final void onPlusButtonClicked() {
                    ProductQuantityDA.ProductQuantityViewHolder._init_$lambda$0(productQuantityDA, this);
                }
            });
            oppDineStepperNumberPicker.setMinusButtonClickListener(new StepperNumberPicker.MinusButtonClickListener() { // from class: com.disney.wdpro.opp.dine.mvvm.product.adapter.i
                public final void onMinusButtonClicked() {
                    ProductQuantityDA.ProductQuantityViewHolder._init_$lambda$1(productQuantityDA, this);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$0(ProductQuantityDA productQuantityDA, ProductQuantityViewHolder productQuantityViewHolder) {
            productQuantityDA.listener.onQuantityChanged(productQuantityViewHolder.quantityStepper.getValue());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$1(ProductQuantityDA productQuantityDA, ProductQuantityViewHolder productQuantityViewHolder) {
            productQuantityDA.listener.onQuantityChanged(productQuantityViewHolder.quantityStepper.getValue());
        }

        public final void bind(@NotNull ProductQuantityRecyclerModel model) {
            Intrinsics.checkNotNullParameter(model, "model");
            this.quantityStepper.setValue(model.getQuantity());
            this.header.setText(model.getStepperHeader());
        }

        @NotNull
        public final TextView getHeader() {
            return this.header;
        }

        @NotNull
        public final View getQuantityCountView() {
            return this.quantityStepper;
        }
    }

    public ProductQuantityDA(@NotNull ActionListener actionListener) {
        Intrinsics.checkNotNullParameter(actionListener, "listener");
        this.listener = actionListener;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public ProductQuantityViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        OppDineProductQuantityBinding oppDineProductQuantityBindingInflate = OppDineProductQuantityBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(oppDineProductQuantityBindingInflate, "inflate(...)");
        return new ProductQuantityViewHolder(this, oppDineProductQuantityBindingInflate);
    }

    public void onBindViewHolder(@NotNull ProductQuantityViewHolder holder, @NotNull ProductQuantityRecyclerModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}

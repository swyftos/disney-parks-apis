package com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dine.mvvm.common.adapter.WiredViewBinder;
import com.disney.wdpro.dine.mvvm.common.view.CacheViewHolder;
import com.disney.wdpro.dine.view.DineAddOnStepper;
import com.disney.wdpro.service.utils.Currency;
import hy.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u000e\u000fB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0002H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnSelectionViewBinder;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/WiredViewBinder;", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnSelectionViewBinder$AddOnSelectionOptionModel;", "selectionListener", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnSelectionViewBinder$AddOnSelectionOptionListener;", "layoutResource", "", "<init>", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnSelectionViewBinder$AddOnSelectionOptionListener;I)V", "bind", "", "viewHolder", "Lcom/disney/wdpro/dine/mvvm/common/view/CacheViewHolder;", "recyclerModel", "AddOnSelectionOptionListener", "AddOnSelectionOptionModel", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAddOnSelectionViewBinder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddOnSelectionViewBinder.kt\ncom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnSelectionViewBinder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,57:1\n1#2:58\n*E\n"})
public abstract class AddOnSelectionViewBinder extends WiredViewBinder<AddOnSelectionOptionModel> {

    @NotNull
    private final AddOnSelectionOptionListener selectionListener;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnSelectionViewBinder$AddOnSelectionOptionListener;", "", "onStepperMinusClicked", "", "model", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnSelectionViewBinder$AddOnSelectionOptionModel;", "newQuantity", "", "onStepperPlusClicked", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface AddOnSelectionOptionListener {
        void onStepperMinusClicked(@NotNull AddOnSelectionOptionModel model, int newQuantity);

        void onStepperPlusClicked(@NotNull AddOnSelectionOptionModel model, int newQuantity);
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u00020\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0004R\u0016\u0010\r\u001a\u0004\u0018\u00010\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\fR\u0014\u0010\u0011\u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\fR\u0014\u0010\u0015\u001a\u00020\u00128&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00168&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnSelectionViewBinder$AddOnSelectionOptionModel;", "Lcom/disney/wdpro/commons/adapter/g;", "", "getQuantity", "()I", "setQuantity", "(I)V", "quantity", "getMaxQuantity", "maxQuantity", "", "getDescription", "()Ljava/lang/String;", "description", "getGroupId", "groupId", "getProductId", c.PRODUCT_ID, "Lcom/disney/wdpro/service/utils/Currency;", "getPrice", "()Lcom/disney/wdpro/service/utils/Currency;", AnalyticsContextData.KEY_PRICE, "", "isMultiplePricePoints", "()Z", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface AddOnSelectionOptionModel extends g {
        @Nullable
        String getDescription();

        @NotNull
        String getGroupId();

        int getMaxQuantity();

        @NotNull
        Currency getPrice();

        @NotNull
        String getProductId();

        int getQuantity();

        @Override // com.disney.wdpro.commons.adapter.g
        /* synthetic */ int getViewType();

        /* JADX INFO: renamed from: isMultiplePricePoints */
        boolean getIsMultiplePricePoints();

        void setQuantity(int i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddOnSelectionViewBinder(@NotNull AddOnSelectionOptionListener addOnSelectionOptionListener, int i) {
        super(i);
        Intrinsics.checkNotNullParameter(addOnSelectionOptionListener, "selectionListener");
        this.selectionListener = addOnSelectionOptionListener;
    }

    @Override // com.disney.wdpro.dine.mvvm.common.adapter.WiredViewBinder
    public void bind(@NotNull CacheViewHolder viewHolder, @NotNull final AddOnSelectionOptionModel recyclerModel) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(recyclerModel, "recyclerModel");
        super.bind(viewHolder, recyclerModel);
        View view = ((RecyclerView.g0) viewHolder).itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.disney.wdpro.dine.view.DineAddOnStepper");
        DineAddOnStepper dineAddOnStepper = (DineAddOnStepper) view;
        dineAddOnStepper.setInitialValue(recyclerModel.getQuantity());
        String description = recyclerModel.getDescription();
        if (description != null) {
            dineAddOnStepper.setDescription(description);
        }
        dineAddOnStepper.setMaxValueSupported(recyclerModel.getMaxQuantity());
        dineAddOnStepper.setListener(new DineAddOnStepper.Listener() { // from class: com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter.AddOnSelectionViewBinder$bind$1$2
            @Override // com.disney.wdpro.dine.view.DineAddOnStepper.Listener
            public void onMinusButtonClicked(int currentValue) {
                this.this$0.selectionListener.onStepperMinusClicked(recyclerModel, currentValue);
            }

            @Override // com.disney.wdpro.dine.view.DineAddOnStepper.Listener
            public void onPlusButtonClicked(int currentValue) {
                this.this$0.selectionListener.onStepperPlusClicked(recyclerModel, currentValue);
            }
        });
    }
}

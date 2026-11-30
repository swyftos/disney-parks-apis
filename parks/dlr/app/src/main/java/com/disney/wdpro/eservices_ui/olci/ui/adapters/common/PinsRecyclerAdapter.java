package com.disney.wdpro.eservices_ui.olci.ui.adapters.common;

import android.content.Context;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.eservices_ui.commons.utils.ConversionUtilsKt;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ResortPinSection;
import com.disney.wdpro.eservices_ui.olci.databinding.ReviewAccountPinsBinding;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.model.OlciViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001:\u0002\u0013\u0014B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\f\u001a\u00020\r2\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u000e\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bJ\u001a\u0010\u000f\u001a\u00020\r2\n\u0010\u0006\u001a\u00060\u0007R\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0018\u00010\u0007R\u00020\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/common/PinsRecyclerAdapter;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "holder", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/common/PinsRecyclerAdapter$PinsViewHolder;", "listener", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/common/PinsRecyclerAdapter$PinAdapterListener;", "isRequiredScreen", "", "setListener", "", "setRequiredScreen", "bindViewHolder", "viewModel", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/OlciViewModel;", "requestFocus", "PinsViewHolder", "PinAdapterListener", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class PinsRecyclerAdapter {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    @Nullable
    private PinsViewHolder holder;
    private boolean isRequiredScreen;

    @Nullable
    private PinAdapterListener listener;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/common/PinsRecyclerAdapter$PinAdapterListener;", "", "onAddPin", "", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface PinAdapterListener {
        void onAddPin();
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/common/PinsRecyclerAdapter$PinsViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/eservices_ui/olci/databinding/ReviewAccountPinsBinding;", "binding", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/common/PinsRecyclerAdapter;Lcom/disney/wdpro/eservices_ui/olci/databinding/ReviewAccountPinsBinding;)V", "Lcom/disney/wdpro/eservices_ui/olci/databinding/ReviewAccountPinsBinding;", "getBinding", "()Lcom/disney/wdpro/eservices_ui/olci/databinding/ReviewAccountPinsBinding;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class PinsViewHolder extends RecyclerView.g0 {

        @NotNull
        private final ReviewAccountPinsBinding binding;
        final /* synthetic */ PinsRecyclerAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PinsViewHolder(@NotNull PinsRecyclerAdapter pinsRecyclerAdapter, ReviewAccountPinsBinding reviewAccountPinsBinding) {
            super(reviewAccountPinsBinding.getRoot());
            Intrinsics.checkNotNullParameter(reviewAccountPinsBinding, "binding");
            this.this$0 = pinsRecyclerAdapter;
            this.binding = reviewAccountPinsBinding;
        }

        @NotNull
        public final ReviewAccountPinsBinding getBinding() {
            return this.binding;
        }
    }

    public PinsRecyclerAdapter(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bindViewHolder$lambda$0$0$0(PinsRecyclerAdapter pinsRecyclerAdapter, View view) {
        PinAdapterListener pinAdapterListener = pinsRecyclerAdapter.listener;
        if (pinAdapterListener != null) {
            pinAdapterListener.onAddPin();
        }
    }

    public final void bindViewHolder(@NotNull PinsViewHolder holder, @NotNull OlciViewModel viewModel) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.holder = holder;
        ResortPinSection resortPinSection = viewModel.getResortPinSection();
        String strComponent1 = resortPinSection.component1();
        String strComponent2 = resortPinSection.component2();
        String strComponent3 = resortPinSection.component3();
        resortPinSection.component4();
        String strComponent5 = resortPinSection.component5();
        String strComponent6 = resortPinSection.component6();
        viewModel.getPinsCount();
        viewModel.getPinsToSetCount();
        boolean zArePinsEstablished = viewModel.arePinsEstablished();
        boolean zHasPinsNotSet = viewModel.hasPinsNotSet();
        ReviewAccountPinsBinding binding = holder.getBinding();
        binding.txtHotelAccountPinTitle.setText(strComponent1);
        binding.txtHotelAccountPinTitle.setContentDescription(strComponent2);
        binding.txtAccountPinIntro.setText(ConversionUtilsKt.stringToHtml(strComponent3));
        binding.txtSetPins.setText(strComponent5);
        binding.txtSetPins.setContentDescription("");
        if (zArePinsEstablished || !zHasPinsNotSet) {
            binding.txtSetPins.setVisibility(8);
            if (this.isRequiredScreen) {
                binding.txtAccountPinInfo.setText(strComponent6);
                binding.txtSetPins.setEnabled(false);
                return;
            } else {
                binding.layoutPinsNotEstablished.setVisibility(8);
                binding.layoutPinsEstablished.setVisibility(0);
                binding.txtPinsSet.setText(strComponent6);
                return;
            }
        }
        binding.layoutPinsEstablished.setVisibility(8);
        binding.layoutPinsNotEstablished.setVisibility(0);
        binding.txtAccountPinInfo.setText("");
        binding.txtAccountPinInfo.setContentDescription("");
        AppCompatTextView appCompatTextView = binding.txtSetPins;
        appCompatTextView.setVisibility(0);
        appCompatTextView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.olci.ui.adapters.common.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PinsRecyclerAdapter.bindViewHolder$lambda$0$0$0(this.a, view);
            }
        });
        Intrinsics.checkNotNull(appCompatTextView);
    }

    public final void requestFocus() {
        View view;
        PinsViewHolder pinsViewHolder = this.holder;
        if (pinsViewHolder == null || (view = ((RecyclerView.g0) pinsViewHolder).itemView) == null) {
            return;
        }
        view.requestFocus();
        view.sendAccessibilityEvent(8);
    }

    public final void setListener(@Nullable PinAdapterListener listener) {
        this.listener = listener;
    }

    public final void setRequiredScreen(boolean isRequiredScreen) {
        this.isRequiredScreen = isRequiredScreen;
    }
}

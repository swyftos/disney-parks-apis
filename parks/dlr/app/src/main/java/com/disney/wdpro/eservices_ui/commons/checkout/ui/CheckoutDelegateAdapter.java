package com.disney.wdpro.eservices_ui.commons.checkout.ui;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.eservices_ui.commons.checkout.CheckOutView;
import com.disney.wdpro.eservices_ui.commons.databinding.CheckoutSectionItemBinding;
import com.disney.wdpro.service.model.resort.ResortItem;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0016\u0017B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\r\u001a\u00020\f2\n\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0005J\u0015\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u001c\u0010\n\u001a\b\u0018\u00010\u0002R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0014R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/checkout/ui/CheckoutDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/eservices_ui/commons/checkout/ui/CheckoutDelegateAdapter$CheckoutViewHolder;", "Lcom/disney/wdpro/eservices_ui/commons/checkout/ui/CheckoutAdapterViewModel;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/eservices_ui/commons/checkout/ui/CheckoutDelegateAdapter$CheckoutViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/eservices_ui/commons/checkout/ui/CheckoutDelegateAdapter$CheckoutViewHolder;Lcom/disney/wdpro/eservices_ui/commons/checkout/ui/CheckoutAdapterViewModel;)V", "onPause", "Lcom/disney/wdpro/eservices_ui/commons/checkout/ui/CheckoutDelegateAdapter$CheckOutFragmentListener;", "listener", "setListener", "(Lcom/disney/wdpro/eservices_ui/commons/checkout/ui/CheckoutDelegateAdapter$CheckOutFragmentListener;)V", "Lcom/disney/wdpro/eservices_ui/commons/checkout/ui/CheckoutDelegateAdapter$CheckoutViewHolder;", "Lcom/disney/wdpro/eservices_ui/commons/checkout/ui/CheckoutDelegateAdapter$CheckOutFragmentListener;", "CheckoutViewHolder", "CheckOutFragmentListener", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CheckoutDelegateAdapter implements c<CheckoutViewHolder, CheckoutAdapterViewModel> {

    @Nullable
    private CheckoutViewHolder holder;

    @Nullable
    private CheckOutFragmentListener listener;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/checkout/ui/CheckoutDelegateAdapter$CheckOutFragmentListener;", "", "onUpdateCheckoutClicked", "", "onCheckoutViewCompleted", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface CheckOutFragmentListener {
        void onCheckoutViewCompleted();

        void onUpdateCheckoutClicked();
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\bR\u0018\u0010\n\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0014R\u0016\u0010\u0015\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0018\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/checkout/ui/CheckoutDelegateAdapter$CheckoutViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/eservices_ui/commons/databinding/CheckoutSectionItemBinding;", "binding", "<init>", "(Lcom/disney/wdpro/eservices_ui/commons/checkout/ui/CheckoutDelegateAdapter;Lcom/disney/wdpro/eservices_ui/commons/databinding/CheckoutSectionItemBinding;)V", "", "hideView", "()V", "Lcom/disney/wdpro/eservices_ui/commons/checkout/ui/CheckoutAdapterViewModel;", "checkoutAdapterViewModel", "setCheckoutAdapterViewModel", "(Lcom/disney/wdpro/eservices_ui/commons/checkout/ui/CheckoutAdapterViewModel;)V", "", "screenTitle", "", "dtrEnabled", "setCheckoutInfo", "(Ljava/lang/String;Ljava/lang/Boolean;)V", "setCheckViewListener", "Lcom/disney/wdpro/eservices_ui/commons/checkout/ui/CheckoutAdapterViewModel;", "_binding", "Lcom/disney/wdpro/eservices_ui/commons/databinding/CheckoutSectionItemBinding;", "Lcom/disney/wdpro/eservices_ui/commons/checkout/CheckOutView;", "checkOutView", "Lcom/disney/wdpro/eservices_ui/commons/checkout/CheckOutView;", "getCheckOutView", "()Lcom/disney/wdpro/eservices_ui/commons/checkout/CheckOutView;", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class CheckoutViewHolder extends RecyclerView.g0 {

        @NotNull
        private CheckoutSectionItemBinding _binding;

        @NotNull
        private final CheckOutView checkOutView;

        @Nullable
        private CheckoutAdapterViewModel checkoutAdapterViewModel;
        final /* synthetic */ CheckoutDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CheckoutViewHolder(@NotNull CheckoutDelegateAdapter checkoutDelegateAdapter, CheckoutSectionItemBinding checkoutSectionItemBinding) {
            super(checkoutSectionItemBinding.getRoot());
            Intrinsics.checkNotNullParameter(checkoutSectionItemBinding, "binding");
            this.this$0 = checkoutDelegateAdapter;
            this._binding = checkoutSectionItemBinding;
            CheckOutView checkOutView = checkoutSectionItemBinding.checkOutItemId;
            Intrinsics.checkNotNullExpressionValue(checkOutView, "checkOutItemId");
            this.checkOutView = checkOutView;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void hideView() {
            this._binding.checkOutSectionId.setVisibility(8);
        }

        public static /* synthetic */ void setCheckoutInfo$default(CheckoutViewHolder checkoutViewHolder, String str, Boolean bool, int i, Object obj) {
            if ((i & 1) != 0) {
                str = CheckOutView.SCREEN_TITLE_FOLIO;
            }
            if ((i & 2) != 0) {
                bool = null;
            }
            checkoutViewHolder.setCheckoutInfo(str, bool);
        }

        @NotNull
        public final CheckOutView getCheckOutView() {
            return this.checkOutView;
        }

        public final void setCheckViewListener() {
            final CheckoutSectionItemBinding checkoutSectionItemBinding = this._binding;
            final CheckoutDelegateAdapter checkoutDelegateAdapter = this.this$0;
            checkoutSectionItemBinding.checkOutItemId.setListener(new CheckOutView.CheckOutListener() { // from class: com.disney.wdpro.eservices_ui.commons.checkout.ui.CheckoutDelegateAdapter$CheckoutViewHolder$setCheckViewListener$1$1
                @Override // com.disney.wdpro.eservices_ui.commons.checkout.CheckOutView.CheckOutListener
                public void onHideView() {
                    this.this$0.hideView();
                    CheckoutDelegateAdapter.CheckOutFragmentListener checkOutFragmentListener = checkoutDelegateAdapter.listener;
                    if (checkOutFragmentListener != null) {
                        checkOutFragmentListener.onCheckoutViewCompleted();
                    }
                }

                @Override // com.disney.wdpro.eservices_ui.commons.checkout.CheckOutView.CheckOutListener
                public void onShowView() {
                    checkoutSectionItemBinding.checkOutSectionId.setVisibility(0);
                    CheckoutDelegateAdapter.CheckOutFragmentListener checkOutFragmentListener = checkoutDelegateAdapter.listener;
                    if (checkOutFragmentListener != null) {
                        checkOutFragmentListener.onCheckoutViewCompleted();
                    }
                }

                @Override // com.disney.wdpro.eservices_ui.commons.checkout.CheckOutView.CheckOutListener
                public void onUpdateCheckOutClicked() {
                    CheckoutDelegateAdapter.CheckOutFragmentListener checkOutFragmentListener = checkoutDelegateAdapter.listener;
                    if (checkOutFragmentListener != null) {
                        checkOutFragmentListener.onUpdateCheckoutClicked();
                    }
                }
            });
        }

        public final void setCheckoutAdapterViewModel(@NotNull CheckoutAdapterViewModel checkoutAdapterViewModel) {
            Intrinsics.checkNotNullParameter(checkoutAdapterViewModel, "checkoutAdapterViewModel");
            this.checkoutAdapterViewModel = checkoutAdapterViewModel;
        }

        public final void setCheckoutInfo(@NotNull String screenTitle, @Nullable Boolean dtrEnabled) {
            Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
            CheckoutSectionItemBinding checkoutSectionItemBinding = this._binding;
            CheckOutView checkOutView = checkoutSectionItemBinding.checkOutItemId;
            CheckoutAdapterViewModel checkoutAdapterViewModel = this.checkoutAdapterViewModel;
            ResortItem resortItem = checkoutAdapterViewModel != null ? checkoutAdapterViewModel.getResortItem() : null;
            CheckoutAdapterViewModel checkoutAdapterViewModel2 = this.checkoutAdapterViewModel;
            checkOutView.setCheckoutInfo(resortItem, checkoutAdapterViewModel2 != null ? checkoutAdapterViewModel2.getBalance() : null, screenTitle);
            if (Intrinsics.areEqual(screenTitle, CheckOutView.SCREEN_TITLE_FOLIO)) {
                checkoutSectionItemBinding.checkOutDividerStart.setVisibility(0);
                checkoutSectionItemBinding.checkOutDividerEnd.setVisibility(0);
            } else {
                if (Intrinsics.areEqual(dtrEnabled, Boolean.FALSE)) {
                    checkoutSectionItemBinding.checkOutDividerStartForDtr.setVisibility(0);
                }
                checkoutSectionItemBinding.checkOutDividerEndForDtr.setVisibility(0);
            }
        }
    }

    @Inject
    public CheckoutDelegateAdapter() {
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public final void onPause() {
        CheckOutView checkOutView;
        CheckoutViewHolder checkoutViewHolder = this.holder;
        if (checkoutViewHolder == null || (checkOutView = checkoutViewHolder.getCheckOutView()) == null) {
            return;
        }
        checkOutView.onPause();
    }

    public final void setListener(@NotNull CheckOutFragmentListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }

    @NotNull
    public CheckoutViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        CheckoutSectionItemBinding checkoutSectionItemBindingInflate = CheckoutSectionItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(checkoutSectionItemBindingInflate, "inflate(...)");
        return new CheckoutViewHolder(this, checkoutSectionItemBindingInflate);
    }

    public void onBindViewHolder(@NotNull CheckoutViewHolder holder, @NotNull CheckoutAdapterViewModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        this.holder = holder;
        holder.setCheckoutAdapterViewModel(item);
        holder.setCheckViewListener();
    }
}

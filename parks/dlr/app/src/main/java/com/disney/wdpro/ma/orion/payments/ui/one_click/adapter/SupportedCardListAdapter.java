package com.disney.wdpro.ma.orion.payments.ui.one_click.adapter;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h;
import androidx.recyclerview.widget.r;
import com.disney.wdpro.ma.orion.payments.databinding.ItemOrionSupportedCardBinding;
import com.disney.wdpro.ma.support.analytics.slist.MAAnalyticsSList;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.images.MADrawable;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactoryProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0002\u0014\u0015B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\f\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0011\u001a\u00020\u00102\n\u0010\u000e\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/adapter/SupportedCardListAdapter;", "Landroidx/recyclerview/widget/r;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "Lcom/disney/wdpro/ma/orion/payments/ui/one_click/adapter/SupportedCardListAdapter$SupportedCardViewHolder;", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "<init>", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;)V", "Landroid/view/ViewGroup;", "parent", MAAnalyticsSList.EMPTY, "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/disney/wdpro/ma/orion/payments/ui/one_click/adapter/SupportedCardListAdapter$SupportedCardViewHolder;", "holder", "position", MAAnalyticsSList.EMPTY, "onBindViewHolder", "(Lcom/disney/wdpro/ma/orion/payments/ui/one_click/adapter/SupportedCardListAdapter$SupportedCardViewHolder;I)V", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "DiffUtilCallback", "SupportedCardViewHolder", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SupportedCardListAdapter extends r<MAAssetType, SupportedCardViewHolder> {

    @NotNull
    private final MAAssetTypeRendererFactory rendererFactory;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/adapter/SupportedCardListAdapter$DiffUtilCallback;", "Landroidx/recyclerview/widget/h$f;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "<init>", "()V", "oldItem", "newItem", MAAnalyticsSList.EMPTY, "areItemsTheSame", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/assets/MAAssetType;)Z", "areContentsTheSame", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SuppressLint({"DiffUtilEquals"})
    public static final class DiffUtilCallback extends h.f<MAAssetType> {

        @NotNull
        public static final DiffUtilCallback INSTANCE = new DiffUtilCallback();

        private DiffUtilCallback() {
        }

        public boolean areContentsTheSame(@NotNull MAAssetType oldItem, @NotNull MAAssetType newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }

        public boolean areItemsTheSame(@NotNull MAAssetType oldItem, @NotNull MAAssetType newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/payments/ui/one_click/adapter/SupportedCardListAdapter$SupportedCardViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/ma/orion/payments/databinding/ItemOrionSupportedCardBinding;", "binding", "<init>", "(Lcom/disney/wdpro/ma/orion/payments/ui/one_click/adapter/SupportedCardListAdapter;Lcom/disney/wdpro/ma/orion/payments/databinding/ItemOrionSupportedCardBinding;)V", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "icon", MAAnalyticsSList.EMPTY, "bind", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;)V", "Lcom/disney/wdpro/ma/orion/payments/databinding/ItemOrionSupportedCardBinding;", "getBinding", "()Lcom/disney/wdpro/ma/orion/payments/databinding/ItemOrionSupportedCardBinding;", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView;", "cardAssetView", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView;", "orion-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class SupportedCardViewHolder extends RecyclerView.g0 {

        @NotNull
        private final ItemOrionSupportedCardBinding binding;

        @NotNull
        private final MAAssetView cardAssetView;
        final /* synthetic */ SupportedCardListAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SupportedCardViewHolder(@NotNull SupportedCardListAdapter supportedCardListAdapter, ItemOrionSupportedCardBinding itemOrionSupportedCardBinding) {
            super(itemOrionSupportedCardBinding.getRoot());
            Intrinsics.checkNotNullParameter(itemOrionSupportedCardBinding, "binding");
            this.this$0 = supportedCardListAdapter;
            this.binding = itemOrionSupportedCardBinding;
            MAAssetView mAAssetView = itemOrionSupportedCardBinding.supportedCardAsset;
            Intrinsics.checkNotNullExpressionValue(mAAssetView, "supportedCardAsset");
            this.cardAssetView = mAAssetView;
            mAAssetView.configure(new MAAssetView.MAAssetViewConfig(supportedCardListAdapter.rendererFactory, (MADrawable) null, (MADrawableFactoryProvider) null, 6, (DefaultConstructorMarker) null));
        }

        public final void bind(@NotNull MAAssetType icon) {
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.cardAssetView.drawAsset(icon);
        }

        @NotNull
        public final ItemOrionSupportedCardBinding getBinding() {
            return this.binding;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SupportedCardListAdapter(@NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        super(DiffUtilCallback.INSTANCE);
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "rendererFactory");
        this.rendererFactory = mAAssetTypeRendererFactory;
    }

    public void onBindViewHolder(@NotNull SupportedCardViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Object item = getItem(position);
        Intrinsics.checkNotNullExpressionValue(item, "getItem(...)");
        holder.bind((MAAssetType) item);
    }

    @NotNull
    public SupportedCardViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ItemOrionSupportedCardBinding itemOrionSupportedCardBindingInflate = ItemOrionSupportedCardBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(itemOrionSupportedCardBindingInflate, "inflate(...)");
        return new SupportedCardViewHolder(this, itemOrionSupportedCardBindingInflate);
    }
}

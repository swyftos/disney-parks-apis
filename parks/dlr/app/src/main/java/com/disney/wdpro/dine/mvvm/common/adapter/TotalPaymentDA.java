package com.disney.wdpro.dine.mvvm.common.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dine.mvvm.common.model.StringExtensionsKt;
import com.disney.wdpro.dine.mvvm.common.view.LayoutViewHolder;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.ui.databinding.DineUiPaymentTotalItemBinding;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u000f2\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u000f\u0010B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ%\u0010\r\u001a\u00020\f2\f\u0010\n\u001a\b\u0018\u00010\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/adapter/TotalPaymentDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/TotalPaymentDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/TotalPaymentModel;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/dine/mvvm/common/adapter/TotalPaymentDA$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/TotalPaymentDA$ViewHolder;Lcom/disney/wdpro/dine/mvvm/common/adapter/TotalPaymentModel;)V", "Companion", "ViewHolder", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TotalPaymentDA implements c<ViewHolder, TotalPaymentModel> {
    public static final double PRICE_SMALL_TEXT_VERTICAL_ADJUSTMENT_RATIO = 0.2d;
    public static final int VIEW_TYPE = 117;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/adapter/TotalPaymentDA$ViewHolder;", "Lcom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder;", "Lcom/disney/wdpro/dine/ui/databinding/DineUiPaymentTotalItemBinding;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/TotalPaymentDA;Landroid/view/ViewGroup;)V", "bind", "", "item", "Lcom/disney/wdpro/dine/mvvm/common/adapter/TotalPaymentModel;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTotalPaymentDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TotalPaymentDA.kt\ncom/disney/wdpro/dine/mvvm/common/adapter/TotalPaymentDA$ViewHolder\n+ 2 LayoutViewHolder.kt\ncom/disney/wdpro/dine/mvvm/common/view/LayoutViewHolder$Companion\n*L\n1#1,52:1\n20#2:53\n*S KotlinDebug\n*F\n+ 1 TotalPaymentDA.kt\ncom/disney/wdpro/dine/mvvm/common/adapter/TotalPaymentDA$ViewHolder\n*L\n34#1:53\n*E\n"})
    public final class ViewHolder extends LayoutViewHolder<DineUiPaymentTotalItemBinding> {
        final /* synthetic */ TotalPaymentDA this$0;

        /* JADX WARN: Illegal instructions before constructor call */
        public ViewHolder(@NotNull TotalPaymentDA totalPaymentDA, ViewGroup viewGroup) {
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = totalPaymentDA;
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
            DineUiPaymentTotalItemBinding dineUiPaymentTotalItemBindingInflate = DineUiPaymentTotalItemBinding.inflate(layoutInflaterFrom, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(dineUiPaymentTotalItemBindingInflate, "create(...)");
            super(dineUiPaymentTotalItemBindingInflate);
        }

        public final void bind(@NotNull TotalPaymentModel item) {
            Intrinsics.checkNotNullParameter(item, "item");
            DineUiPaymentTotalItemBinding binding = getBinding();
            binding.tvHeading.setText(item.getHeading());
            binding.tvDescription.setText(item.getDescription());
            if (item.getShowTotalCentsAsSuperScript()) {
                binding.tvTotal.setText(StringExtensionsKt.createPriceValueSpannable(item.getTotal(), binding.getRoot().getContext().getResources().getDimensionPixelSize(R.dimen.font_size_16), 0.2d));
            } else {
                binding.tvTotal.setText(item.getTotal());
                binding.tvTotal.setTextSize(0, binding.getRoot().getContext().getResources().getDimension(R.dimen.font_size_20));
            }
        }
    }

    @Inject
    public TotalPaymentDA() {
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, parent);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public void onBindViewHolder(@Nullable ViewHolder holder, @NotNull TotalPaymentModel item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (holder != null) {
            holder.bind(item);
        }
    }
}

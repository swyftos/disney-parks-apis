package com.disney.wdpro.opp.dine.mvvm.product.adapter;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.ui.model.OptionalModifierRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.ProductModifierRecyclerModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00122\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0013\u0014\u0012B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/OptionalModifiersDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/OptionalModifiersDA$ViewHolder;", "Lcom/disney/wdpro/opp/dine/ui/model/OptionalModifierRecyclerModel;", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/OptionalModifiersDA$ActionsListener;", "actionsListener", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/OptionalModifiersDA$ActionsListener;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/OptionalModifiersDA$ViewHolder;", "holder", "item", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBindViewHolder", "(Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/OptionalModifiersDA$ViewHolder;Lcom/disney/wdpro/opp/dine/ui/model/OptionalModifierRecyclerModel;)V", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/OptionalModifiersDA$ActionsListener;", "Companion", "ViewHolder", "ActionsListener", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OptionalModifiersDA implements com.disney.wdpro.commons.adapter.c<ViewHolder, OptionalModifierRecyclerModel> {
    public static final int VIEW_TYPE = 2015;

    @NotNull
    private final ActionsListener actionsListener;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/OptionalModifiersDA$ActionsListener;", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductModifierViewHolder$ActionsListener;", "onItemClick", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "item", "Lcom/disney/wdpro/opp/dine/ui/model/OptionalModifierRecyclerModel;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ActionsListener extends ProductModifierViewHolder.ActionsListener {
        void onItemClick(@Nullable OptionalModifierRecyclerModel item);
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/OptionalModifiersDA$ViewHolder;", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductModifierViewHolder;", "parent", "Landroid/view/ViewGroup;", "actionsListener", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/OptionalModifiersDA$ActionsListener;", "<init>", "(Landroid/view/ViewGroup;Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/OptionalModifiersDA$ActionsListener;)V", "textPrice", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "value", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "isSelected", "()Z", "bind", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "item", "Lcom/disney/wdpro/opp/dine/ui/model/ProductModifierRecyclerModel;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ViewHolder extends ProductModifierViewHolder {
        public static final int $stable = 8;

        @NotNull
        private final ActionsListener actionsListener;
        private boolean isSelected;
        private final TextView textPrice;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull ViewGroup viewGroup, @NotNull ActionsListener actionsListener) {
            super(viewGroup, R.layout.opp_dine_optional_modifier_item, actionsListener);
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            Intrinsics.checkNotNullParameter(actionsListener, "actionsListener");
            this.actionsListener = actionsListener;
            this.textPrice = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.text_price);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(ViewHolder viewHolder, OptionalModifierRecyclerModel optionalModifierRecyclerModel, View view) {
            viewHolder.actionsListener.onItemClick(optionalModifierRecyclerModel);
        }

        @Override // com.disney.wdpro.opp.dine.mvvm.product.adapter.ProductModifierViewHolder
        public void bind(@NotNull ProductModifierRecyclerModel item) {
            Intrinsics.checkNotNullParameter(item, "item");
            super.bind(item);
            final OptionalModifierRecyclerModel optionalModifierRecyclerModel = (OptionalModifierRecyclerModel) item;
            this.isSelected = optionalModifierRecyclerModel.isSelected();
            TextView textView = this.textPrice;
            textView.setText(optionalModifierRecyclerModel.getPriceOrDetail(textView.getContext()));
            boolean zIsExpanded = optionalModifierRecyclerModel.isExpanded();
            this.textPrice.setVisibility(zIsExpanded ? 8 : 0);
            setContainerModifierVisibility(zIsExpanded);
            ((RecyclerView.g0) this).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.opp.dine.mvvm.product.adapter.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    OptionalModifiersDA.ViewHolder.bind$lambda$0(this.a, optionalModifierRecyclerModel, view);
                }
            });
        }

        /* JADX INFO: renamed from: isSelected, reason: from getter */
        public final boolean getIsSelected() {
            return this.isSelected;
        }
    }

    public OptionalModifiersDA(@NotNull ActionsListener actionsListener) {
        Intrinsics.checkNotNullParameter(actionsListener, "actionsListener");
        this.actionsListener = actionsListener;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(parent, this.actionsListener);
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull OptionalModifierRecyclerModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}

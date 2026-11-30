package com.disney.wdpro.opp.dine.mvvm.product.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.databinding.OppDineProductCustomizationsHeaderItemBinding;
import com.disney.wdpro.opp.dine.ui.model.ProductCustomizationsHeaderRecyclerModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00122\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0013\u0014\u0012B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductCustomizationsHeaderDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductCustomizationsHeaderDA$ViewHolder;", "Lcom/disney/wdpro/opp/dine/ui/model/ProductCustomizationsHeaderRecyclerModel;", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductCustomizationsHeaderDA$ActionsListener;", "actionsListener", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductCustomizationsHeaderDA$ActionsListener;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductCustomizationsHeaderDA$ViewHolder;", "holder", "item", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBindViewHolder", "(Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductCustomizationsHeaderDA$ViewHolder;Lcom/disney/wdpro/opp/dine/ui/model/ProductCustomizationsHeaderRecyclerModel;)V", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductCustomizationsHeaderDA$ActionsListener;", "Companion", "ViewHolder", "ActionsListener", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ProductCustomizationsHeaderDA implements com.disney.wdpro.commons.adapter.c<ViewHolder, ProductCustomizationsHeaderRecyclerModel> {
    public static final int VIEW_TYPE = 2016;

    @NotNull
    private final ActionsListener actionsListener;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductCustomizationsHeaderDA$ActionsListener;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onCustomizationsClick", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "recyclerModel", "Lcom/disney/wdpro/opp/dine/ui/model/ProductCustomizationsHeaderRecyclerModel;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ActionsListener {
        void onCustomizationsClick(@NotNull ProductCustomizationsHeaderRecyclerModel recyclerModel);
    }

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductCustomizationsHeaderDA$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/opp/dine/databinding/OppDineProductCustomizationsHeaderItemBinding;", "binding", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductCustomizationsHeaderDA$ActionsListener;", "actionsListener", "<init>", "(Lcom/disney/wdpro/opp/dine/databinding/OppDineProductCustomizationsHeaderItemBinding;Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductCustomizationsHeaderDA$ActionsListener;)V", "Lcom/disney/wdpro/opp/dine/ui/model/ProductCustomizationsHeaderRecyclerModel;", "item", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "bind", "(Lcom/disney/wdpro/opp/dine/ui/model/ProductCustomizationsHeaderRecyclerModel;)V", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductCustomizationsHeaderDA$ActionsListener;", "Landroid/widget/ImageView;", "arrowImage", "Landroid/widget/ImageView;", "headerItem", "Lcom/disney/wdpro/opp/dine/ui/model/ProductCustomizationsHeaderRecyclerModel;", "Landroid/view/View;", "customizationHeaderBottomSeparator", "Landroid/view/View;", "Landroid/widget/TextView;", "header", "Landroid/widget/TextView;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ViewHolder extends RecyclerView.g0 {
        public static final int $stable = 8;

        @Nullable
        private final ActionsListener actionsListener;

        @NotNull
        private final ImageView arrowImage;

        @NotNull
        private final View customizationHeaderBottomSeparator;

        @NotNull
        private final TextView header;

        @Nullable
        private ProductCustomizationsHeaderRecyclerModel headerItem;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull OppDineProductCustomizationsHeaderItemBinding oppDineProductCustomizationsHeaderItemBinding, @Nullable ActionsListener actionsListener) {
            super(oppDineProductCustomizationsHeaderItemBinding.getRoot());
            Intrinsics.checkNotNullParameter(oppDineProductCustomizationsHeaderItemBinding, "binding");
            this.actionsListener = actionsListener;
            ImageView imageView = oppDineProductCustomizationsHeaderItemBinding.expandableViewArrow;
            Intrinsics.checkNotNullExpressionValue(imageView, "expandableViewArrow");
            this.arrowImage = imageView;
            View root = oppDineProductCustomizationsHeaderItemBinding.customizationHeaderBottomDivider.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            this.customizationHeaderBottomSeparator = root;
            TextView textView = oppDineProductCustomizationsHeaderItemBinding.productCustomizationHeader;
            Intrinsics.checkNotNullExpressionValue(textView, "productCustomizationHeader");
            this.header = textView;
            ((RecyclerView.g0) this).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.opp.dine.mvvm.product.adapter.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ProductCustomizationsHeaderDA.ViewHolder._init_$lambda$0(this.a, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$0(ViewHolder viewHolder, View view) {
            ActionsListener actionsListener;
            ProductCustomizationsHeaderRecyclerModel productCustomizationsHeaderRecyclerModel = viewHolder.headerItem;
            if (productCustomizationsHeaderRecyclerModel != null) {
                boolean z = false;
                if (productCustomizationsHeaderRecyclerModel != null && !productCustomizationsHeaderRecyclerModel.isExpanded()) {
                    z = true;
                }
                productCustomizationsHeaderRecyclerModel.setExpanded(z);
            }
            ProductCustomizationsHeaderRecyclerModel productCustomizationsHeaderRecyclerModel2 = viewHolder.headerItem;
            if (productCustomizationsHeaderRecyclerModel2 == null || (actionsListener = viewHolder.actionsListener) == null) {
                return;
            }
            actionsListener.onCustomizationsClick(productCustomizationsHeaderRecyclerModel2);
        }

        public final void bind(@NotNull ProductCustomizationsHeaderRecyclerModel item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.headerItem = item;
            this.arrowImage.setImageResource((item == null || !item.isExpanded()) ? R.drawable.ic_det_arrow_down_blue : R.drawable.ic_det_arrow_up_blue);
            View view = this.customizationHeaderBottomSeparator;
            ProductCustomizationsHeaderRecyclerModel productCustomizationsHeaderRecyclerModel = this.headerItem;
            view.setVisibility((productCustomizationsHeaderRecyclerModel == null || !productCustomizationsHeaderRecyclerModel.isExpanded()) ? 0 : 4);
            this.header.setText(item.getHeader());
        }
    }

    public ProductCustomizationsHeaderDA(@NotNull ActionsListener actionsListener) {
        Intrinsics.checkNotNullParameter(actionsListener, "actionsListener");
        this.actionsListener = actionsListener;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        OppDineProductCustomizationsHeaderItemBinding oppDineProductCustomizationsHeaderItemBindingInflate = OppDineProductCustomizationsHeaderItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(oppDineProductCustomizationsHeaderItemBindingInflate, "inflate(...)");
        return new ViewHolder(oppDineProductCustomizationsHeaderItemBindingInflate, this.actionsListener);
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull ProductCustomizationsHeaderRecyclerModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}

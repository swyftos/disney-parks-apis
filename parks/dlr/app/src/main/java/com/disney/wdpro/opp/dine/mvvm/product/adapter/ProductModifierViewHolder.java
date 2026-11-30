package com.disney.wdpro.opp.dine.mvvm.product.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.ui.model.ProductModifierItemRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.ProductModifierRecyclerModel;
import com.disney.wdpro.opp.dine.ui.widget.ExpandableFlowLayout;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\r\b\u0017\u0018\u00002\u00020\u0001:\u0001,B%\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ5\u0010\u0016\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0017¢\u0006\u0004\b\u0018\u0010\u000eJ\u0015\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0014¢\u0006\u0004\b\u001c\u0010\u001bJ\r\u0010\u001d\u001a\u00020\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u001f\u0010\u001eR*\u0010\"\u001a\u00020 2\u0006\u0010!\u001a\u00020 8\u0006@DX\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u0016\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010(R\u0018\u0010)\u001a\u0004\u0018\u00010\u000f8\u0004@\u0004X\u0085\u000e¢\u0006\u0006\n\u0004\b)\u0010(R\u0016\u0010*\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006-"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductModifierViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "parent", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "layoutRes", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductModifierViewHolder$ActionsListener;", "listener", "<init>", "(Landroid/view/ViewGroup;ILcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductModifierViewHolder$ActionsListener;)V", "Lcom/disney/wdpro/opp/dine/ui/model/ProductModifierRecyclerModel;", "item", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "bindGridLayout", "(Lcom/disney/wdpro/opp/dine/ui/model/ProductModifierRecyclerModel;)V", "Lcom/disney/wdpro/opp/dine/ui/widget/ExpandableFlowLayout;", "containerModifiers", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/ui/model/ProductModifierItemRecyclerModel;", "productsToAdd", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "isExpandable", "addProductsInContainerModifiers", "(Lcom/disney/wdpro/opp/dine/ui/model/ProductModifierRecyclerModel;Lcom/disney/wdpro/opp/dine/ui/widget/ExpandableFlowLayout;Ljava/util/List;Z)V", "bind", "visible", "setContainerModifierVisibility", "(Z)V", "setContainerModifierExpandableVisibility", "getContainerModifiers", "()Landroid/view/ViewGroup;", "getContainerModifiersExpandable", "Landroid/widget/TextView;", "value", "textTitle", "Landroid/widget/TextView;", "getTextTitle", "()Landroid/widget/TextView;", "setTextTitle", "(Landroid/widget/TextView;)V", "Lcom/disney/wdpro/opp/dine/ui/widget/ExpandableFlowLayout;", "containerModifiersExpandable", "actionsListener", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductModifierViewHolder$ActionsListener;", "ActionsListener", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class ProductModifierViewHolder extends RecyclerView.g0 {
    public static final int $stable = 8;

    @Nullable
    private final ActionsListener actionsListener;

    @NotNull
    private ExpandableFlowLayout containerModifiers;

    @JvmField
    @Nullable
    protected ExpandableFlowLayout containerModifiersExpandable;

    @NotNull
    private TextView textTitle;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductModifierViewHolder$ActionsListener;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onButtonClick", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "position", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "modifier", "Lcom/disney/wdpro/opp/dine/ui/model/ProductModifierRecyclerModel;", "selectedModifierItem", "Lcom/disney/wdpro/opp/dine/ui/model/ProductModifierItemRecyclerModel;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ActionsListener {
        void onButtonClick(int position, @Nullable ProductModifierRecyclerModel modifier, @Nullable ProductModifierItemRecyclerModel selectedModifierItem);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductModifierViewHolder(@NotNull ViewGroup viewGroup, int i, @Nullable ActionsListener actionsListener) {
        super(LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, false));
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View viewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.text_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.textTitle = (TextView) viewFindViewById;
        ExpandableFlowLayout expandableFlowLayoutFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.container_modifiers);
        Intrinsics.checkNotNullExpressionValue(expandableFlowLayoutFindViewById, "findViewById(...)");
        this.containerModifiers = expandableFlowLayoutFindViewById;
        ExpandableFlowLayout expandableFlowLayoutFindViewById2 = ((RecyclerView.g0) this).itemView.findViewById(R.id.container_modifiers_expandable);
        this.containerModifiersExpandable = expandableFlowLayoutFindViewById2;
        if (expandableFlowLayoutFindViewById2 != null && expandableFlowLayoutFindViewById2 != null) {
            expandableFlowLayoutFindViewById2.setExpanded(false);
        }
        this.actionsListener = actionsListener;
    }

    private final void addProductsInContainerModifiers(final ProductModifierRecyclerModel item, ExpandableFlowLayout containerModifiers, List<? extends ProductModifierItemRecyclerModel> productsToAdd, boolean isExpandable) {
        Context context = containerModifiers.getContext();
        int i = 0;
        for (final ProductModifierItemRecyclerModel productModifierItemRecyclerModel : productsToAdd) {
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.opp_dine_product_modifier_button, (ViewGroup) containerModifiers, false);
            TextView textView = (TextView) viewInflate.findViewById(R.id.button_actual_text);
            TextView textView2 = (TextView) viewInflate.findViewById(R.id.button_support_text);
            String displayLabel = productModifierItemRecyclerModel.getDisplayLabel(context);
            boolean zAreEqual = Intrinsics.areEqual(productModifierItemRecyclerModel.getId(), item.getSelectedModifierId());
            textView.setText(displayLabel);
            textView.setSelected(zAreEqual);
            textView2.setText(displayLabel);
            viewInflate.setSelected(zAreEqual);
            viewInflate.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.opp.dine.mvvm.product.adapter.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ProductModifierViewHolder.addProductsInContainerModifiers$lambda$0(this.a, item, productModifierItemRecyclerModel, view);
                }
            });
            containerModifiers.addView(viewInflate);
            if (isExpandable && i == 0) {
                containerModifiers.setFirstCollapsibleView(viewInflate);
            }
            i++;
        }
        if (isExpandable) {
            return;
        }
        containerModifiers.setExpanded(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addProductsInContainerModifiers$lambda$0(ProductModifierViewHolder productModifierViewHolder, ProductModifierRecyclerModel productModifierRecyclerModel, ProductModifierItemRecyclerModel productModifierItemRecyclerModel, View view) {
        ActionsListener actionsListener = productModifierViewHolder.actionsListener;
        if (actionsListener != null) {
            actionsListener.onButtonClick(productModifierViewHolder.getAdapterPosition(), productModifierRecyclerModel, productModifierItemRecyclerModel);
        }
    }

    private final void bindGridLayout(ProductModifierRecyclerModel item) {
        Map modifierMap = item.getModifierMap();
        this.containerModifiers.removeAllViews();
        this.containerModifiers.resetView();
        ExpandableFlowLayout expandableFlowLayout = this.containerModifiersExpandable;
        if (expandableFlowLayout != null) {
            if (expandableFlowLayout != null) {
                expandableFlowLayout.removeAllViews();
            }
            ExpandableFlowLayout expandableFlowLayout2 = this.containerModifiersExpandable;
            if (expandableFlowLayout2 != null) {
                expandableFlowLayout2.resetView();
            }
            setContainerModifierExpandableVisibility(item.isExpanded());
        }
        if (modifierMap.isEmpty()) {
            return;
        }
        int size = modifierMap.values().size();
        int noOfProductsToShow = item.isShowAllItems() ? size : item.getNoOfProductsToShow();
        ArrayList arrayList = new ArrayList(modifierMap.values());
        addProductsInContainerModifiers(item, this.containerModifiers, arrayList.subList(0, noOfProductsToShow), false);
        if (item.isShowAllItems()) {
            return;
        }
        List<? extends ProductModifierItemRecyclerModel> listSubList = arrayList.subList(noOfProductsToShow, size);
        ExpandableFlowLayout expandableFlowLayout3 = this.containerModifiersExpandable;
        if (expandableFlowLayout3 != null) {
            addProductsInContainerModifiers(item, expandableFlowLayout3, listSubList, true);
        }
    }

    public void bind(@NotNull ProductModifierRecyclerModel item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.textTitle.setText(item.getTitle());
        bindGridLayout(item);
    }

    @NotNull
    public final ViewGroup getContainerModifiers() {
        return this.containerModifiers;
    }

    @Nullable
    public final ViewGroup getContainerModifiersExpandable() {
        return this.containerModifiersExpandable;
    }

    @NotNull
    public final TextView getTextTitle() {
        return this.textTitle;
    }

    public final void setContainerModifierExpandableVisibility(boolean visible) {
        ExpandableFlowLayout expandableFlowLayout = this.containerModifiersExpandable;
        if (expandableFlowLayout != null) {
            expandableFlowLayout.setExpanded(visible);
        }
        ExpandableFlowLayout expandableFlowLayout2 = this.containerModifiersExpandable;
        if (expandableFlowLayout2 != null) {
            expandableFlowLayout2.setVisibility(visible ? 0 : 8);
        }
    }

    public final void setContainerModifierVisibility(boolean visible) {
        this.containerModifiers.setVisibility(visible ? 0 : 8);
    }

    protected final void setTextTitle(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.textTitle = textView;
    }
}

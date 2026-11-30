package com.disney.wdpro.recommender.ui.common;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.databinding.MenuItemBinding;
import com.disney.wdpro.recommender.services.model.PreferenceOption;
import com.disney.wdpro.recommender.ui.interfaces.RecyclerViewItemClickListener;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\n\b\u0007\u0018\u0000 \u001a2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u001b\u001c\u001aB\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011R(\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/recommender/ui/common/MenuItemAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/recommender/ui/common/MenuItemAdapter$MenuItemViewHolder;", "Lcom/disney/wdpro/recommender/ui/common/MenuItemAdapter$MenuItemViewType;", "Lcom/disney/wdpro/recommender/ui/interfaces/RecyclerViewItemClickListener;", "clickListener", "<init>", "(Lcom/disney/wdpro/recommender/ui/interfaces/RecyclerViewItemClickListener;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/recommender/ui/common/MenuItemAdapter$MenuItemViewHolder;", "holder", ScanAndGoApiPathConstants.PATH_ITEM, "", "onBindViewHolder", "(Lcom/disney/wdpro/recommender/ui/common/MenuItemAdapter$MenuItemViewHolder;Lcom/disney/wdpro/recommender/ui/common/MenuItemAdapter$MenuItemViewType;)V", "Lcom/disney/wdpro/recommender/ui/interfaces/RecyclerViewItemClickListener;", "", "", "selectedItems", "Ljava/util/List;", "getSelectedItems", "()Ljava/util/List;", "setSelectedItems", "(Ljava/util/List;)V", "Companion", "MenuItemViewType", "MenuItemViewHolder", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class MenuItemAdapter implements com.disney.wdpro.commons.adapter.c<MenuItemViewHolder, MenuItemViewType> {
    public static final int MENU_ITEM_VIEW_TYPE = 1004;

    @NotNull
    private final RecyclerViewItemClickListener clickListener;

    @NotNull
    private List<Object> selectedItems;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/recommender/ui/common/MenuItemAdapter$MenuItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/recommender/databinding/MenuItemBinding;", "binding", "<init>", "(Lcom/disney/wdpro/recommender/databinding/MenuItemBinding;)V", "Lcom/disney/wdpro/recommender/databinding/MenuItemBinding;", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/MenuItemBinding;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class MenuItemViewHolder extends RecyclerView.g0 {
        public static final int $stable = 8;

        @NotNull
        private final MenuItemBinding binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MenuItemViewHolder(@NotNull MenuItemBinding menuItemBinding) {
            super(menuItemBinding.getRoot());
            Intrinsics.checkNotNullParameter(menuItemBinding, "binding");
            this.binding = menuItemBinding;
        }

        @NotNull
        public final MenuItemBinding getBinding() {
            return this.binding;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u000e\u0010\t¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/recommender/ui/common/MenuItemAdapter$MenuItemViewType;", "Lcom/disney/wdpro/commons/adapter/g;", "", "menuItemData", "", "itemLimit", "<init>", "(Ljava/lang/Object;I)V", "getViewType", "()I", "Ljava/lang/Object;", "getMenuItemData", "()Ljava/lang/Object;", "I", "getItemLimit", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class MenuItemViewType implements com.disney.wdpro.commons.adapter.g {
        public static final int $stable = 8;
        private final int itemLimit;

        @Nullable
        private final Object menuItemData;

        public MenuItemViewType(@Nullable Object obj, int i) {
            this.menuItemData = obj;
            this.itemLimit = i;
        }

        public final int getItemLimit() {
            return this.itemLimit;
        }

        @Nullable
        public final Object getMenuItemData() {
            return this.menuItemData;
        }

        public int getViewType() {
            return MenuItemAdapter.MENU_ITEM_VIEW_TYPE;
        }

        public /* synthetic */ MenuItemViewType(Object obj, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(obj, (i2 & 2) != 0 ? -1 : i);
        }
    }

    public MenuItemAdapter(@NotNull RecyclerViewItemClickListener recyclerViewItemClickListener) {
        Intrinsics.checkNotNullParameter(recyclerViewItemClickListener, "clickListener");
        this.clickListener = recyclerViewItemClickListener;
        this.selectedItems = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$0(MenuItemAdapter menuItemAdapter, MenuItemViewType menuItemViewType, int i, MenuItemViewHolder menuItemViewHolder, Context context, View view) {
        boolean zContains = menuItemAdapter.selectedItems.contains(menuItemViewType);
        if (menuItemAdapter.selectedItems.size() >= i && !zContains) {
            RecyclerViewItemClickListener recyclerViewItemClickListener = menuItemAdapter.clickListener;
            View view2 = ((RecyclerView.g0) menuItemViewHolder).itemView;
            Intrinsics.checkNotNullExpressionValue(view2, "itemView");
            recyclerViewItemClickListener.onTooManyItemsSelected(view2, menuItemViewType);
            return;
        }
        if (zContains) {
            menuItemViewHolder.getBinding().menuItemCheckMark.setImageDrawable(androidx.core.content.a.getDrawable(context, R.drawable.item_default));
            menuItemAdapter.selectedItems.remove(menuItemViewType);
        } else {
            menuItemViewHolder.getBinding().menuItemCheckMark.setImageDrawable(androidx.core.content.a.getDrawable(context, R.drawable.item_selected));
            menuItemAdapter.selectedItems.add(menuItemViewType);
        }
        RecyclerViewItemClickListener recyclerViewItemClickListener2 = menuItemAdapter.clickListener;
        View view3 = ((RecyclerView.g0) menuItemViewHolder).itemView;
        Intrinsics.checkNotNullExpressionValue(view3, "itemView");
        recyclerViewItemClickListener2.onMenuItemCLick(view3, menuItemViewType);
    }

    @NotNull
    public final List<Object> getSelectedItems() {
        return this.selectedItems;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public final void setSelectedItems(@NotNull List<Object> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.selectedItems = list;
    }

    @NotNull
    public MenuItemViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        MenuItemBinding menuItemBindingInflate = MenuItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(menuItemBindingInflate, "inflate(...)");
        return new MenuItemViewHolder(menuItemBindingInflate);
    }

    public void onBindViewHolder(@NotNull final MenuItemViewHolder holder, @NotNull final MenuItemViewType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        final Context context = holder.getBinding().menuItemCheckMark.getContext();
        holder.getBinding().menuItemCheckMark.setImageDrawable(androidx.core.content.a.getDrawable(context, this.selectedItems.contains(item) ? R.drawable.item_selected : R.drawable.item_default));
        Object menuItemData = item.getMenuItemData();
        Intrinsics.checkNotNull(menuItemData, "null cannot be cast to non-null type com.disney.wdpro.recommender.services.model.PreferenceOption");
        final int itemLimit = item.getItemLimit();
        holder.getBinding().menuItemTitle.setText(((PreferenceOption) menuItemData).getDisplayName());
        holder.getBinding().menuItemButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.ui.common.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MenuItemAdapter.onBindViewHolder$lambda$0(this.a, item, itemLimit, holder, context, view);
            }
        });
        holder.getBinding().menuItemImage.setImageDrawable(l4.h.f(holder.getBinding().menuItemButton.getResources(), R.drawable.option_placeholder, (Resources.Theme) null));
    }
}

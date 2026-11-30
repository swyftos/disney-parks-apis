package com.disney.wdpro.recommender.ui.common;

import android.view.ViewGroup;
import androidx.collection.m1;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.recommender.ui.interfaces.CategoryTabInfo;
import com.disney.wdpro.recommender.ui.scroll.MenuOnThresholdDetectedListener;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\u000bJ\u0017\u0010 \u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b \u0010\u000bJ\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#R$\u0010$\u001a\u0004\u0018\u00010\u00198\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010\u001cR(\u0010*\u001a\b\u0012\u0004\u0012\u00020)0\f8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010\u000f\"\u0004\b-\u0010.R(\u00100\u001a\b\u0012\u0004\u0012\u00020\r0/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u00106\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u0010\b\"\u0004\b9\u0010:¨\u0006;"}, d2 = {"Lcom/disney/wdpro/recommender/ui/common/MenuRecyclerViewAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/recommender/ui/scroll/MenuOnThresholdDetectedListener$CategoryAdapterPosition;", "<init>", "()V", "", "getItemCount", "()I", "position", "getItemViewType", "(I)I", "", "", "getSelectedItems", "()Ljava/util/List;", "holder", "", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$g0;I)V", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "categoryTabPosition", "getAdapterPositionByCategoryTabPosition", "itemAdapterPosition", "getCategoryTabPositionByAdapterPosition", "", "hasReachedBottom", "()Z", "recyclerParent", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerParent", "()Landroidx/recyclerview/widget/RecyclerView;", "setRecyclerParent", "Lcom/disney/wdpro/commons/adapter/g;", "items", "Ljava/util/List;", "getItems", "setItems", "(Ljava/util/List;)V", "Landroidx/collection/m1;", "delegateAdapters", "Landroidx/collection/m1;", "getDelegateAdapters", "()Landroidx/collection/m1;", "setDelegateAdapters", "(Landroidx/collection/m1;)V", "itemLimit", "I", "getItemLimit", "setItemLimit", "(I)V", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public class MenuRecyclerViewAdapter extends RecyclerView.h<RecyclerView.g0> implements MenuOnThresholdDetectedListener.CategoryAdapterPosition {
    public static final int $stable = 8;
    private int itemLimit;

    @Nullable
    private RecyclerView recyclerParent;

    @NotNull
    private List<com.disney.wdpro.commons.adapter.g> items = new ArrayList();

    @NotNull
    private m1<Object> delegateAdapters = new m1<>(0, 1, (DefaultConstructorMarker) null);

    public final int getAdapterPositionByCategoryTabPosition(int categoryTabPosition) {
        int size = this.items.size();
        for (int i = 0; i < size; i++) {
            CategoryTabInfo categoryTabInfo = (com.disney.wdpro.commons.adapter.g) this.items.get(i);
            CategoryTabInfo categoryTabInfo2 = categoryTabInfo instanceof CategoryTabInfo ? categoryTabInfo : null;
            if (categoryTabInfo2 != null && categoryTabInfo2.getCategoryTabPosition() == categoryTabPosition) {
                return i;
            }
        }
        return -1;
    }

    @Override // com.disney.wdpro.recommender.ui.scroll.MenuOnThresholdDetectedListener.CategoryAdapterPosition
    public int getCategoryTabPositionByAdapterPosition(int itemAdapterPosition) {
        if (itemAdapterPosition > -1 && itemAdapterPosition < this.items.size()) {
            while (-1 < itemAdapterPosition) {
                CategoryTabInfo categoryTabInfo = (com.disney.wdpro.commons.adapter.g) this.items.get(itemAdapterPosition);
                if (categoryTabInfo instanceof CategoryTabInfo) {
                    return categoryTabInfo.getCategoryTabPosition();
                }
                itemAdapterPosition--;
            }
        }
        return -1;
    }

    @NotNull
    public final m1<Object> getDelegateAdapters() {
        return this.delegateAdapters;
    }

    public int getItemCount() {
        return this.items.size();
    }

    public final int getItemLimit() {
        return this.itemLimit;
    }

    public int getItemViewType(int position) {
        return this.items.get(position).getViewType();
    }

    @NotNull
    protected final List<com.disney.wdpro.commons.adapter.g> getItems() {
        return this.items;
    }

    @Nullable
    protected final RecyclerView getRecyclerParent() {
        return this.recyclerParent;
    }

    @NotNull
    public List<Object> getSelectedItems() {
        ArrayList arrayList = new ArrayList();
        if (this.delegateAdapters.d(MenuItemAdapter.MENU_ITEM_VIEW_TYPE)) {
            Object objE = this.delegateAdapters.e(MenuItemAdapter.MENU_ITEM_VIEW_TYPE);
            Intrinsics.checkNotNull(objE, "null cannot be cast to non-null type com.disney.wdpro.recommender.ui.common.MenuItemAdapter");
            arrayList.addAll(((MenuItemAdapter) objE).getSelectedItems());
        }
        return arrayList;
    }

    @Override // com.disney.wdpro.recommender.ui.scroll.MenuOnThresholdDetectedListener.CategoryAdapterPosition
    public boolean hasReachedBottom() {
        RecyclerView recyclerView = this.recyclerParent;
        Boolean boolValueOf = recyclerView != null ? Boolean.valueOf(recyclerView.canScrollVertically(1)) : null;
        Intrinsics.checkNotNull(boolValueOf);
        return !boolValueOf.booleanValue();
    }

    public void onAttachedToRecyclerView(@NotNull RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.recyclerParent = recyclerView;
    }

    public void onBindViewHolder(@NotNull RecyclerView.g0 holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        com.disney.wdpro.commons.adapter.g gVar = this.items.get(position);
        Object objE = this.delegateAdapters.e(gVar.getViewType());
        if (objE != null) {
            ((com.disney.wdpro.commons.adapter.c) objE).onBindViewHolder(holder, gVar);
        }
    }

    @NotNull
    public RecyclerView.g0 onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Object objE = this.delegateAdapters.e(viewType);
        Intrinsics.checkNotNull(objE, "null cannot be cast to non-null type com.disney.wdpro.commons.adapter.DelegateAdapter<androidx.recyclerview.widget.RecyclerView.ViewHolder, com.disney.wdpro.commons.adapter.RecyclerViewType>");
        RecyclerView.g0 g0VarOnCreateViewHolder = ((com.disney.wdpro.commons.adapter.c) objE).onCreateViewHolder(parent);
        Intrinsics.checkNotNullExpressionValue(g0VarOnCreateViewHolder, "onCreateViewHolder(...)");
        return g0VarOnCreateViewHolder;
    }

    public final void setDelegateAdapters(@NotNull m1<Object> m1Var) {
        Intrinsics.checkNotNullParameter(m1Var, "<set-?>");
        this.delegateAdapters = m1Var;
    }

    public final void setItemLimit(int i) {
        this.itemLimit = i;
    }

    protected final void setItems(@NotNull List<com.disney.wdpro.commons.adapter.g> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.items = list;
    }

    protected final void setRecyclerParent(@Nullable RecyclerView recyclerView) {
        this.recyclerParent = recyclerView;
    }
}

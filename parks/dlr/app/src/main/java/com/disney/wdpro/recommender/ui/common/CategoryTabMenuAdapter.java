package com.disney.wdpro.recommender.ui.common;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.databinding.CategoryTabMenuViewBinding;
import com.disney.wdpro.recommender.ui.interfaces.TabsMenuListener;
import com.disney.wdpro.recommender.ui.tab.TabMenuModel;
import com.disney.wdpro.recommender.ui.utils.AnimateRecyclerViewHolder;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00122\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0013\u0014\u0012B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/recommender/ui/common/CategoryTabMenuAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/recommender/ui/common/CategoryTabMenuAdapter$CategoryTabMenuViewHolder;", "Lcom/disney/wdpro/recommender/ui/common/CategoryTabMenuAdapter$CategoryTabMenuViewType;", "Lcom/disney/wdpro/recommender/ui/interfaces/TabsMenuListener;", "tabsMenuListener", "<init>", "(Lcom/disney/wdpro/recommender/ui/interfaces/TabsMenuListener;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/recommender/ui/common/CategoryTabMenuAdapter$CategoryTabMenuViewHolder;", "holder", ScanAndGoApiPathConstants.PATH_ITEM, "", "onBindViewHolder", "(Lcom/disney/wdpro/recommender/ui/common/CategoryTabMenuAdapter$CategoryTabMenuViewHolder;Lcom/disney/wdpro/recommender/ui/common/CategoryTabMenuAdapter$CategoryTabMenuViewType;)V", "Lcom/disney/wdpro/recommender/ui/interfaces/TabsMenuListener;", "Companion", "CategoryTabMenuViewType", "CategoryTabMenuViewHolder", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class CategoryTabMenuAdapter implements com.disney.wdpro.commons.adapter.c<CategoryTabMenuViewHolder, CategoryTabMenuViewType> {
    public static final int CATEGORY_TAB_MENU_VIEW_TYPE = 1005;

    @NotNull
    private final TabsMenuListener tabsMenuListener;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/recommender/ui/common/CategoryTabMenuAdapter$CategoryTabMenuViewHolder;", "Lcom/disney/wdpro/recommender/ui/utils/AnimateRecyclerViewHolder;", "binding", "Lcom/disney/wdpro/recommender/databinding/CategoryTabMenuViewBinding;", "<init>", "(Lcom/disney/wdpro/recommender/databinding/CategoryTabMenuViewBinding;)V", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/CategoryTabMenuViewBinding;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class CategoryTabMenuViewHolder extends AnimateRecyclerViewHolder {
        public static final int $stable = 8;

        @NotNull
        private final CategoryTabMenuViewBinding binding;

        /* JADX WARN: Illegal instructions before constructor call */
        public CategoryTabMenuViewHolder(@NotNull CategoryTabMenuViewBinding categoryTabMenuViewBinding) {
            Intrinsics.checkNotNullParameter(categoryTabMenuViewBinding, "binding");
            LinearLayout root = categoryTabMenuViewBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            super(root);
            this.binding = categoryTabMenuViewBinding;
        }

        @NotNull
        public final CategoryTabMenuViewBinding getBinding() {
            return this.binding;
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/recommender/ui/common/CategoryTabMenuAdapter$CategoryTabMenuViewType;", "Lcom/disney/wdpro/commons/adapter/g;", "", "Lcom/disney/wdpro/recommender/ui/tab/TabMenuModel;", "menuData", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)V", "", "getViewType", "()I", "Ljava/util/List;", "getMenuData", "()Ljava/util/List;", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "getRecommenderThemer", "()Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class CategoryTabMenuViewType implements com.disney.wdpro.commons.adapter.g {
        public static final int $stable = 8;

        @NotNull
        private final List<TabMenuModel> menuData;

        @NotNull
        private final RecommenderThemer recommenderThemer;

        public CategoryTabMenuViewType(@NotNull List<TabMenuModel> list, @NotNull RecommenderThemer recommenderThemer) {
            Intrinsics.checkNotNullParameter(list, "menuData");
            Intrinsics.checkNotNullParameter(recommenderThemer, "recommenderThemer");
            this.menuData = list;
            this.recommenderThemer = recommenderThemer;
        }

        @NotNull
        public final List<TabMenuModel> getMenuData() {
            return this.menuData;
        }

        @NotNull
        public final RecommenderThemer getRecommenderThemer() {
            return this.recommenderThemer;
        }

        public int getViewType() {
            return CategoryTabMenuAdapter.CATEGORY_TAB_MENU_VIEW_TYPE;
        }
    }

    public CategoryTabMenuAdapter(@NotNull TabsMenuListener tabsMenuListener) {
        Intrinsics.checkNotNullParameter(tabsMenuListener, "tabsMenuListener");
        this.tabsMenuListener = tabsMenuListener;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public CategoryTabMenuViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        CategoryTabMenuViewBinding categoryTabMenuViewBindingInflate = CategoryTabMenuViewBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(categoryTabMenuViewBindingInflate, "inflate(...)");
        return new CategoryTabMenuViewHolder(categoryTabMenuViewBindingInflate);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Type inference failed for: r2v2, types: [android.view.View, com.disney.wdpro.recommender.ui.tab.TabMenuView] */
    public void onBindViewHolder(@NotNull CategoryTabMenuViewHolder holder, @NotNull CategoryTabMenuViewType item) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        ?? r2 = holder.getBinding().tabMenuCategoryTabs;
        r2.setTabsMenuListener(this.tabsMenuListener);
        r2.getTabsMenuViewAdapter().setRecommenderThemer(item.getRecommenderThemer());
        r2.setItems(item.getMenuData());
        r2.setTabGridWidth(0);
        r2.setVisibility(0);
        r2.revealTabs();
        r2.selectCategoryByPosition(0);
    }
}

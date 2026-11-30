package com.disney.wdpro.recommender.ui.common;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.recommender.databinding.CategoryHeaderItemBinding;
import com.disney.wdpro.recommender.ui.tab.TabMenuCategoryRecyclerModel;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u000f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0010\u0011\u000fB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/recommender/ui/common/CategoryHeaderAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/recommender/ui/common/CategoryHeaderAdapter$CategoryHeaderViewHolder;", "Lcom/disney/wdpro/recommender/ui/common/CategoryHeaderAdapter$CategoryHeaderViewType;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/recommender/ui/common/CategoryHeaderAdapter$CategoryHeaderViewHolder;", "holder", ScanAndGoApiPathConstants.PATH_ITEM, "", "onBindViewHolder", "(Lcom/disney/wdpro/recommender/ui/common/CategoryHeaderAdapter$CategoryHeaderViewHolder;Lcom/disney/wdpro/recommender/ui/common/CategoryHeaderAdapter$CategoryHeaderViewType;)V", "Companion", "CategoryHeaderViewType", "CategoryHeaderViewHolder", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class CategoryHeaderAdapter implements com.disney.wdpro.commons.adapter.c<CategoryHeaderViewHolder, CategoryHeaderViewType> {
    public static final int $stable = 0;
    public static final int CATEGORY_HEADER_VIEW_TYPE = 1003;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/recommender/ui/common/CategoryHeaderAdapter$CategoryHeaderViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/recommender/databinding/CategoryHeaderItemBinding;", "binding", "<init>", "(Lcom/disney/wdpro/recommender/databinding/CategoryHeaderItemBinding;)V", "Lcom/disney/wdpro/recommender/databinding/CategoryHeaderItemBinding;", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/CategoryHeaderItemBinding;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class CategoryHeaderViewHolder extends RecyclerView.g0 {
        public static final int $stable = 8;

        @NotNull
        private final CategoryHeaderItemBinding binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CategoryHeaderViewHolder(@NotNull CategoryHeaderItemBinding categoryHeaderItemBinding) {
            super(categoryHeaderItemBinding.getRoot());
            Intrinsics.checkNotNullParameter(categoryHeaderItemBinding, "binding");
            this.binding = categoryHeaderItemBinding;
        }

        @NotNull
        public final CategoryHeaderItemBinding getBinding() {
            return this.binding;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/recommender/ui/common/CategoryHeaderAdapter$CategoryHeaderViewType;", "Lcom/disney/wdpro/commons/adapter/g;", "Lcom/disney/wdpro/recommender/ui/tab/TabMenuCategoryRecyclerModel;", "headerData", "<init>", "(Lcom/disney/wdpro/recommender/ui/tab/TabMenuCategoryRecyclerModel;)V", "", "getViewType", "()I", "Lcom/disney/wdpro/recommender/ui/tab/TabMenuCategoryRecyclerModel;", "getHeaderData", "()Lcom/disney/wdpro/recommender/ui/tab/TabMenuCategoryRecyclerModel;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class CategoryHeaderViewType implements com.disney.wdpro.commons.adapter.g {
        public static final int $stable = 8;

        @NotNull
        private final TabMenuCategoryRecyclerModel headerData;

        public CategoryHeaderViewType(@NotNull TabMenuCategoryRecyclerModel tabMenuCategoryRecyclerModel) {
            Intrinsics.checkNotNullParameter(tabMenuCategoryRecyclerModel, "headerData");
            this.headerData = tabMenuCategoryRecyclerModel;
        }

        @NotNull
        public final TabMenuCategoryRecyclerModel getHeaderData() {
            return this.headerData;
        }

        public int getViewType() {
            return CategoryHeaderAdapter.CATEGORY_HEADER_VIEW_TYPE;
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public CategoryHeaderViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        CategoryHeaderItemBinding categoryHeaderItemBindingInflate = CategoryHeaderItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(categoryHeaderItemBindingInflate, "inflate(...)");
        return new CategoryHeaderViewHolder(categoryHeaderItemBindingInflate);
    }

    public void onBindViewHolder(@NotNull CategoryHeaderViewHolder holder, @NotNull CategoryHeaderViewType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        TabMenuCategoryRecyclerModel headerData = item.getHeaderData();
        TextView textView = holder.getBinding().categoryHeaderTitle;
        String title = headerData.getTitle();
        if (title == null) {
            title = "";
        }
        textView.setText(title);
    }
}

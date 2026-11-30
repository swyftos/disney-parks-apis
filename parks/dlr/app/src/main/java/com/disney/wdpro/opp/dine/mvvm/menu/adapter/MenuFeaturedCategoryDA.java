package com.disney.wdpro.opp.dine.mvvm.menu.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.opp.dine.databinding.OppDineMenuFeaturedCategoryBinding;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.ui.model.FeaturedCategoryRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.MenuFeaturedProductRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.MenuProductBaseRecyclerModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00132\u0016\u0012\n\u0012\b\u0018\u00010\u0002R\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001:\u0002\u0014\u0013B\u0017\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0010\u001a\u00020\u000f2\f\u0010\r\u001a\b\u0018\u00010\u0002R\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuFeaturedCategoryDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuFeaturedCategoryDA$MenuFeaturedCategoryViewHolder;", "Lcom/disney/wdpro/opp/dine/ui/model/FeaturedCategoryRecyclerModel;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuItemActions;", "Lcom/disney/wdpro/opp/dine/ui/model/MenuProductBaseRecyclerModel;", "menuItemActions", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuItemActions;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuFeaturedCategoryDA$MenuFeaturedCategoryViewHolder;", "viewHolder", "recyclerModel", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBindViewHolder", "(Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuFeaturedCategoryDA$MenuFeaturedCategoryViewHolder;Lcom/disney/wdpro/opp/dine/ui/model/FeaturedCategoryRecyclerModel;)V", "Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuItemActions;", "Companion", "MenuFeaturedCategoryViewHolder", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMenuFeaturedCategoryDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenuFeaturedCategoryDA.kt\ncom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuFeaturedCategoryDA\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,81:1\n1#2:82\n*E\n"})
public final class MenuFeaturedCategoryDA implements com.disney.wdpro.commons.adapter.c<MenuFeaturedCategoryViewHolder, FeaturedCategoryRecyclerModel> {
    public static final int VIEW_TYPE = 1001;

    @Nullable
    private final MenuItemActions<MenuProductBaseRecyclerModel> menuItemActions;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u000b2\u0010\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuFeaturedCategoryDA$MenuFeaturedCategoryViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/opp/dine/databinding/OppDineMenuFeaturedCategoryBinding;", "binding", "Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuItemActions;", "Lcom/disney/wdpro/opp/dine/ui/model/MenuProductBaseRecyclerModel;", "actions", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuFeaturedCategoryDA;Lcom/disney/wdpro/opp/dine/databinding/OppDineMenuFeaturedCategoryBinding;Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuItemActions;)V", "Lcom/disney/wdpro/opp/dine/ui/model/FeaturedCategoryRecyclerModel;", "recyclerModel", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "bind", "(Lcom/disney/wdpro/opp/dine/ui/model/FeaturedCategoryRecyclerModel;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/ui/model/MenuFeaturedProductRecyclerModel;", "recyclerModelList", "displayProducts", "(Ljava/util/List;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/FeaturedItemViewAdapter;", "featuredItemViewAdapter", "Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/FeaturedItemViewAdapter;", "Landroid/widget/TextView;", "categoryName", "Landroid/widget/TextView;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class MenuFeaturedCategoryViewHolder extends RecyclerView.g0 {

        @NotNull
        private final TextView categoryName;

        @NotNull
        private final FeaturedItemViewAdapter featuredItemViewAdapter;

        @NotNull
        private final RecyclerView recyclerView;
        final /* synthetic */ MenuFeaturedCategoryDA this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MenuFeaturedCategoryViewHolder(@NotNull MenuFeaturedCategoryDA menuFeaturedCategoryDA, @Nullable OppDineMenuFeaturedCategoryBinding oppDineMenuFeaturedCategoryBinding, MenuItemActions<MenuProductBaseRecyclerModel> menuItemActions) {
            super(oppDineMenuFeaturedCategoryBinding.getRoot());
            Intrinsics.checkNotNullParameter(oppDineMenuFeaturedCategoryBinding, "binding");
            this.this$0 = menuFeaturedCategoryDA;
            Context context = oppDineMenuFeaturedCategoryBinding.getRoot().getContext();
            FeaturedItemViewAdapter featuredItemViewAdapter = new FeaturedItemViewAdapter(menuItemActions);
            this.featuredItemViewAdapter = featuredItemViewAdapter;
            TextView textView = oppDineMenuFeaturedCategoryBinding.categoryName;
            Intrinsics.checkNotNullExpressionValue(textView, "categoryName");
            this.categoryName = textView;
            RecyclerView recyclerView = oppDineMenuFeaturedCategoryBinding.featuredItemsRecyclerView;
            Intrinsics.checkNotNullExpressionValue(recyclerView, "featuredItemsRecyclerView");
            this.recyclerView = recyclerView;
            recyclerView.setLayoutManager(new LinearLayoutManager(context, 0, false));
            recyclerView.setAdapter(featuredItemViewAdapter);
        }

        public final void bind(@NotNull FeaturedCategoryRecyclerModel recyclerModel) {
            Intrinsics.checkNotNullParameter(recyclerModel, "recyclerModel");
            this.categoryName.setText(recyclerModel.getTitle());
            if (recyclerModel.hasProducts()) {
                displayProducts(recyclerModel.getProductList());
            }
        }

        public final void displayProducts(@Nullable List<MenuFeaturedProductRecyclerModel> recyclerModelList) {
            this.featuredItemViewAdapter.setFeaturedMenuItems(recyclerModelList);
        }
    }

    public MenuFeaturedCategoryDA(@Nullable MenuItemActions<MenuProductBaseRecyclerModel> menuItemActions) {
        this.menuItemActions = menuItemActions;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public MenuFeaturedCategoryViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        OppDineMenuFeaturedCategoryBinding oppDineMenuFeaturedCategoryBindingInflate = OppDineMenuFeaturedCategoryBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(oppDineMenuFeaturedCategoryBindingInflate, "inflate(...)");
        return new MenuFeaturedCategoryViewHolder(this, oppDineMenuFeaturedCategoryBindingInflate, this.menuItemActions);
    }

    public void onBindViewHolder(@Nullable MenuFeaturedCategoryViewHolder viewHolder, @Nullable FeaturedCategoryRecyclerModel recyclerModel) {
        if (recyclerModel == null || viewHolder == null) {
            return;
        }
        viewHolder.bind(recyclerModel);
    }
}

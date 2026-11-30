package com.disney.wdpro.opp.dine.mvvm.menu.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.databinding.OppMenuSubCategoryItemBinding;
import com.disney.wdpro.opp.dine.ui.model.MenuSubCategoryRecyclerModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00122\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0012\u0013\u0014B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuSubCategoryDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuSubCategoryDA$MenuSubCategoryViewHolder;", "Lcom/disney/wdpro/opp/dine/ui/model/MenuSubCategoryRecyclerModel;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuSubCategoryDA$Actions;", "actions", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuSubCategoryDA$Actions;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuSubCategoryDA$MenuSubCategoryViewHolder;", "holder", "item", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBindViewHolder", "(Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuSubCategoryDA$MenuSubCategoryViewHolder;Lcom/disney/wdpro/opp/dine/ui/model/MenuSubCategoryRecyclerModel;)V", "Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuSubCategoryDA$Actions;", "Companion", "MenuSubCategoryViewHolder", "Actions", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MenuSubCategoryDA implements com.disney.wdpro.commons.adapter.c<MenuSubCategoryViewHolder, MenuSubCategoryRecyclerModel> {
    public static final int VIEW_TYPE = 1003;

    @NotNull
    private final Actions actions;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuSubCategoryDA$Actions;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onSubCategoryItemClick", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "categoryId", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "categoryName", "parentCategoryName", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Actions {
        void onSubCategoryItemClick(@NotNull String categoryId, @NotNull String categoryName, @NotNull String parentCategoryName);
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuSubCategoryDA$MenuSubCategoryViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/opp/dine/databinding/OppMenuSubCategoryItemBinding;", "binding", "Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuSubCategoryDA$Actions;", "actions", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuSubCategoryDA;Lcom/disney/wdpro/opp/dine/databinding/OppMenuSubCategoryItemBinding;Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuSubCategoryDA$Actions;)V", "Lcom/disney/wdpro/opp/dine/ui/model/MenuSubCategoryRecyclerModel;", "item", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "bind", "(Lcom/disney/wdpro/opp/dine/ui/model/MenuSubCategoryRecyclerModel;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "contentDescription", "setContainerContentDescription", "(Ljava/lang/CharSequence;)V", "Lcom/disney/wdpro/opp/dine/databinding/OppMenuSubCategoryItemBinding;", "Lcom/disney/wdpro/opp/dine/ui/model/MenuSubCategoryRecyclerModel;", "Landroid/view/View;", "container", "Landroid/view/View;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class MenuSubCategoryViewHolder extends RecyclerView.g0 {

        @NotNull
        private final OppMenuSubCategoryItemBinding binding;

        @NotNull
        private final View container;

        @Nullable
        private MenuSubCategoryRecyclerModel item;
        final /* synthetic */ MenuSubCategoryDA this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MenuSubCategoryViewHolder(@NotNull MenuSubCategoryDA menuSubCategoryDA, @Nullable OppMenuSubCategoryItemBinding oppMenuSubCategoryItemBinding, final Actions actions) {
            super(oppMenuSubCategoryItemBinding.getRoot());
            Intrinsics.checkNotNullParameter(oppMenuSubCategoryItemBinding, "binding");
            this.this$0 = menuSubCategoryDA;
            this.binding = oppMenuSubCategoryItemBinding;
            RelativeLayout relativeLayout = oppMenuSubCategoryItemBinding.itemContainer;
            Intrinsics.checkNotNullExpressionValue(relativeLayout, "itemContainer");
            this.container = relativeLayout;
            ((RecyclerView.g0) this).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.opp.dine.mvvm.menu.adapter.m
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MenuSubCategoryDA.MenuSubCategoryViewHolder._init_$lambda$0(this.a, actions, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$0(MenuSubCategoryViewHolder menuSubCategoryViewHolder, Actions actions, View view) {
            MenuSubCategoryRecyclerModel menuSubCategoryRecyclerModel = menuSubCategoryViewHolder.item;
            if (menuSubCategoryRecyclerModel == null || actions == null) {
                return;
            }
            actions.onSubCategoryItemClick(menuSubCategoryRecyclerModel.getId(), menuSubCategoryRecyclerModel.getTitle(), menuSubCategoryRecyclerModel.getCategoryName());
        }

        public final void bind(@NotNull MenuSubCategoryRecyclerModel item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.item = item;
            OppMenuSubCategoryItemBinding oppMenuSubCategoryItemBinding = this.binding;
            oppMenuSubCategoryItemBinding.itemTitle.setText(item.getTitle());
            oppMenuSubCategoryItemBinding.itemCount.setText(String.valueOf(item.getItemCount()));
        }

        public final void setContainerContentDescription(@NotNull CharSequence contentDescription) {
            Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
            this.container.setContentDescription(contentDescription);
        }
    }

    public MenuSubCategoryDA(@NotNull Actions actions) {
        Intrinsics.checkNotNullParameter(actions, "actions");
        this.actions = actions;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public MenuSubCategoryViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        OppMenuSubCategoryItemBinding oppMenuSubCategoryItemBindingInflate = OppMenuSubCategoryItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(oppMenuSubCategoryItemBindingInflate, "inflate(...)");
        return new MenuSubCategoryViewHolder(this, oppMenuSubCategoryItemBindingInflate, this.actions);
    }

    public void onBindViewHolder(@NotNull MenuSubCategoryViewHolder holder, @NotNull MenuSubCategoryRecyclerModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}

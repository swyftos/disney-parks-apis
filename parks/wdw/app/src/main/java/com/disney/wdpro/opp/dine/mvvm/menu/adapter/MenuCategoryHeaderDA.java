package com.disney.wdpro.opp.dine.mvvm.menu.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.databinding.OppMenuCategoryItemBinding;
import com.disney.wdpro.opp.dine.ui.model.MenuCategoryRecyclerModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u000f2\u0016\u0012\n\u0012\b\u0018\u00010\u0002R\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001:\u0002\u0010\u000fB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ'\u0010\r\u001a\u00020\f2\f\u0010\n\u001a\b\u0018\u00010\u0002R\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuCategoryHeaderDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuCategoryHeaderDA$MenuCategoryViewHolder;", "Lcom/disney/wdpro/opp/dine/ui/model/MenuCategoryRecyclerModel;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuCategoryHeaderDA$MenuCategoryViewHolder;", "holder", "item", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBindViewHolder", "(Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuCategoryHeaderDA$MenuCategoryViewHolder;Lcom/disney/wdpro/opp/dine/ui/model/MenuCategoryRecyclerModel;)V", "Companion", "MenuCategoryViewHolder", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMenuCategoryHeaderDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenuCategoryHeaderDA.kt\ncom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuCategoryHeaderDA\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,50:1\n1#2:51\n*E\n"})
public final class MenuCategoryHeaderDA implements com.disney.wdpro.commons.adapter.c<MenuCategoryViewHolder, MenuCategoryRecyclerModel> {
    public static final int $stable = 0;
    public static final int VIEW_TYPE = 1000;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuCategoryHeaderDA$MenuCategoryViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/opp/dine/databinding/OppMenuCategoryItemBinding;", "binding", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuCategoryHeaderDA;Lcom/disney/wdpro/opp/dine/databinding/OppMenuCategoryItemBinding;)V", "Lcom/disney/wdpro/opp/dine/ui/model/MenuCategoryRecyclerModel;", "item", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "bind", "(Lcom/disney/wdpro/opp/dine/ui/model/MenuCategoryRecyclerModel;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "contentDescription", "setTitleContentDescription", "(Ljava/lang/CharSequence;)V", "Landroid/widget/TextView;", "title", "Landroid/widget/TextView;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class MenuCategoryViewHolder extends RecyclerView.g0 {
        final /* synthetic */ MenuCategoryHeaderDA this$0;

        @NotNull
        private final TextView title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MenuCategoryViewHolder(@NotNull MenuCategoryHeaderDA menuCategoryHeaderDA, OppMenuCategoryItemBinding oppMenuCategoryItemBinding) {
            super(oppMenuCategoryItemBinding.getRoot());
            Intrinsics.checkNotNullParameter(oppMenuCategoryItemBinding, "binding");
            this.this$0 = menuCategoryHeaderDA;
            TextView textView = oppMenuCategoryItemBinding.headerTitle;
            Intrinsics.checkNotNullExpressionValue(textView, "headerTitle");
            this.title = textView;
        }

        public final void bind(@NotNull MenuCategoryRecyclerModel item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.title.setText(item.getTitle());
        }

        public final void setTitleContentDescription(@Nullable CharSequence contentDescription) {
            this.title.setContentDescription(contentDescription);
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public MenuCategoryViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        OppMenuCategoryItemBinding oppMenuCategoryItemBindingInflate = OppMenuCategoryItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(oppMenuCategoryItemBindingInflate, "inflate(...)");
        return new MenuCategoryViewHolder(this, oppMenuCategoryItemBindingInflate);
    }

    public void onBindViewHolder(@Nullable MenuCategoryViewHolder holder, @Nullable MenuCategoryRecyclerModel item) {
        if (item == null || holder == null) {
            return;
        }
        holder.bind(item);
    }
}

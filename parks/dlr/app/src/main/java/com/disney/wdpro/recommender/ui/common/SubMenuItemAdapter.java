package com.disney.wdpro.recommender.ui.common;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.databinding.SubmenuItemBinding;
import com.disney.wdpro.recommender.ui.interfaces.PeekViewSubMenuActions;
import com.disney.wdpro.recommender.ui.model.SubMenuItem;
import com.disney.wdpro.recommender.ui.utils.SubMenuType;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00122\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0013\u0014\u0012B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/recommender/ui/common/SubMenuItemAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/recommender/ui/common/SubMenuItemAdapter$SubMenuItemAdapterViewHolder;", "Lcom/disney/wdpro/recommender/ui/common/SubMenuItemAdapter$SubMenuItemAdapterViewType;", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "<init>", "(Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/recommender/ui/common/SubMenuItemAdapter$SubMenuItemAdapterViewHolder;", "holder", ScanAndGoApiPathConstants.PATH_ITEM, "", "onBindViewHolder", "(Lcom/disney/wdpro/recommender/ui/common/SubMenuItemAdapter$SubMenuItemAdapterViewHolder;Lcom/disney/wdpro/recommender/ui/common/SubMenuItemAdapter$SubMenuItemAdapterViewType;)V", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "Companion", "SubMenuItemAdapterViewType", "SubMenuItemAdapterViewHolder", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class SubMenuItemAdapter implements com.disney.wdpro.commons.adapter.c<SubMenuItemAdapterViewHolder, SubMenuItemAdapterViewType> {
    public static final int SUBMENU_ITEM_VIEW_TYPE = 1027;

    @NotNull
    private final RecommenderThemer recommenderThemer;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/recommender/ui/common/SubMenuItemAdapter$SubMenuItemAdapterViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/recommender/databinding/SubmenuItemBinding;", "binding", "<init>", "(Lcom/disney/wdpro/recommender/databinding/SubmenuItemBinding;)V", "Lcom/disney/wdpro/recommender/databinding/SubmenuItemBinding;", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/SubmenuItemBinding;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class SubMenuItemAdapterViewHolder extends RecyclerView.g0 {
        public static final int $stable = 8;

        @NotNull
        private final SubmenuItemBinding binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SubMenuItemAdapterViewHolder(@NotNull SubmenuItemBinding submenuItemBinding) {
            super(submenuItemBinding.getRoot());
            Intrinsics.checkNotNullParameter(submenuItemBinding, "binding");
            this.binding = submenuItemBinding;
        }

        @NotNull
        public final SubmenuItemBinding getBinding() {
            return this.binding;
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/recommender/ui/common/SubMenuItemAdapter$SubMenuItemAdapterViewType;", "Lcom/disney/wdpro/commons/adapter/g;", "Lcom/disney/wdpro/recommender/ui/model/SubMenuItem;", "subMenuItem", "Lcom/disney/wdpro/recommender/ui/interfaces/PeekViewSubMenuActions;", "actions", "<init>", "(Lcom/disney/wdpro/recommender/ui/model/SubMenuItem;Lcom/disney/wdpro/recommender/ui/interfaces/PeekViewSubMenuActions;)V", "", "getViewType", "()I", "Lcom/disney/wdpro/recommender/ui/model/SubMenuItem;", "getSubMenuItem", "()Lcom/disney/wdpro/recommender/ui/model/SubMenuItem;", "Lcom/disney/wdpro/recommender/ui/interfaces/PeekViewSubMenuActions;", "getActions", "()Lcom/disney/wdpro/recommender/ui/interfaces/PeekViewSubMenuActions;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class SubMenuItemAdapterViewType implements com.disney.wdpro.commons.adapter.g {
        public static final int $stable = 8;

        @NotNull
        private final PeekViewSubMenuActions actions;

        @NotNull
        private final SubMenuItem subMenuItem;

        public SubMenuItemAdapterViewType(@NotNull SubMenuItem subMenuItem, @NotNull PeekViewSubMenuActions peekViewSubMenuActions) {
            Intrinsics.checkNotNullParameter(subMenuItem, "subMenuItem");
            Intrinsics.checkNotNullParameter(peekViewSubMenuActions, "actions");
            this.subMenuItem = subMenuItem;
            this.actions = peekViewSubMenuActions;
        }

        @NotNull
        public final PeekViewSubMenuActions getActions() {
            return this.actions;
        }

        @NotNull
        public final SubMenuItem getSubMenuItem() {
            return this.subMenuItem;
        }

        public int getViewType() {
            return SubMenuItemAdapter.SUBMENU_ITEM_VIEW_TYPE;
        }
    }

    public SubMenuItemAdapter(@NotNull RecommenderThemer recommenderThemer) {
        Intrinsics.checkNotNullParameter(recommenderThemer, "recommenderThemer");
        this.recommenderThemer = recommenderThemer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$0$0(SubMenuItemAdapterViewType subMenuItemAdapterViewType, View view) {
        PeekViewSubMenuActions actions = subMenuItemAdapterViewType.getActions();
        SubMenuType type = subMenuItemAdapterViewType.getSubMenuItem().getType();
        Intrinsics.checkNotNull(type);
        actions.onSubMenuItemClick(type, subMenuItemAdapterViewType.getSubMenuItem().getDeeplink());
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public SubMenuItemAdapterViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        SubmenuItemBinding submenuItemBindingInflate = SubmenuItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(submenuItemBindingInflate, "inflate(...)");
        return new SubMenuItemAdapterViewHolder(submenuItemBindingInflate);
    }

    public void onBindViewHolder(@NotNull SubMenuItemAdapterViewHolder holder, @NotNull final SubMenuItemAdapterViewType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        SubmenuItemBinding binding = holder.getBinding();
        binding.submenuIcon.setText(item.getSubMenuItem().getIcon());
        binding.submenuName.setText(item.getSubMenuItem().getName());
        binding.submenuContainer.setContentDescription(this.recommenderThemer.getString(MerlinStringType.CommonAccessibilityButton, MapsKt.mapOf(TuplesKt.to("text", item.getSubMenuItem().getName()))));
        binding.submenuContainer.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.ui.common.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SubMenuItemAdapter.onBindViewHolder$lambda$0$0(item, view);
            }
        });
    }
}

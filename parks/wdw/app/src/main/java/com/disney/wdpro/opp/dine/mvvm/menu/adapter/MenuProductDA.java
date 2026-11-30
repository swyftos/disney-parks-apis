package com.disney.wdpro.opp.dine.mvvm.menu.adapter;

import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.fnb.commons.views.ViewExtKt;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.ui.model.MenuProductBaseRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.MenuProductRecyclerModel;
import com.disney.wdpro.support.views.ExpandableFlowLayout;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00132\u0016\u0012\n\u0012\b\u0018\u00010\u0002R\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001:\u0002\u0014\u0013B\u0015\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0010\u001a\u00020\u000f2\f\u0010\r\u001a\b\u0018\u00010\u0002R\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuProductDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuProductDA$MenuProductViewHolder;", "Lcom/disney/wdpro/opp/dine/ui/model/MenuProductRecyclerModel;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuItemActions;", "Lcom/disney/wdpro/opp/dine/ui/model/MenuProductBaseRecyclerModel;", "actions", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuItemActions;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuProductDA$MenuProductViewHolder;", "holder", "item", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBindViewHolder", "(Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuProductDA$MenuProductViewHolder;Lcom/disney/wdpro/opp/dine/ui/model/MenuProductRecyclerModel;)V", "Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuItemActions;", "Companion", "MenuProductViewHolder", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MenuProductDA implements com.disney.wdpro.commons.adapter.c<MenuProductViewHolder, MenuProductRecyclerModel> {
    public static final int VIEW_TYPE = 100;

    @NotNull
    private final MenuItemActions<MenuProductBaseRecyclerModel> actions;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0011\u001a\u00020\u000fH\u0014J\b\u0010\u0012\u001a\u00020\u0013H\u0014J\b\u0010\u0014\u001a\u00020\u0013H\u0014J\u0012\u0010\u0015\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002H\u0016J\u0010\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0002H\u0002R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuProductDA$MenuProductViewHolder;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuProductBaseViewHolder;", "Lcom/disney/wdpro/opp/dine/ui/model/MenuProductRecyclerModel;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuProductDA;Landroid/view/ViewGroup;)V", "description", "Landroid/widget/TextView;", "snackIndicator", "unavailableLabel", "priceContainer", "Landroid/widget/LinearLayout;", "descriptionContainer", "unavailableItemAlpha45", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "availableItemAlpha100", "titleStyle", "onItemClick", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "assignReferenceToAllViewsById", "bind", "item", "setItemAsUnavailableIfNeeded", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMenuProductDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenuProductDA.kt\ncom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuProductDA$MenuProductViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,108:1\n1#2:109\n*E\n"})
    public final class MenuProductViewHolder extends MenuProductBaseViewHolder<MenuProductRecyclerModel> {
        private final int availableItemAlpha100;

        @Nullable
        private TextView description;

        @Nullable
        private LinearLayout descriptionContainer;

        @Nullable
        private LinearLayout priceContainer;

        @Nullable
        private TextView snackIndicator;
        final /* synthetic */ MenuProductDA this$0;
        private final int unavailableItemAlpha45;

        @Nullable
        private TextView unavailableLabel;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MenuProductViewHolder(@NotNull MenuProductDA menuProductDA, ViewGroup viewGroup) {
            super(viewGroup, R.layout.opp_menu_product_item, menuProductDA.actions);
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = menuProductDA;
            this.unavailableItemAlpha45 = 115;
            this.availableItemAlpha100 = 255;
        }

        private final void setItemAsUnavailableIfNeeded(MenuProductRecyclerModel item) {
            if (item.isAvailable()) {
                ImageView productImage = getProductImage();
                if (productImage != null) {
                    productImage.setImageAlpha(this.availableItemAlpha100);
                }
                ViewExtKt.i(this.unavailableLabel);
                ViewExtKt.j(this.priceContainer);
                ViewExtKt.j(this.descriptionContainer);
                return;
            }
            ImageView productImage2 = getProductImage();
            if (productImage2 != null) {
                productImage2.setImageAlpha(this.unavailableItemAlpha45);
            }
            TextView textView = this.unavailableLabel;
            if (textView != null) {
                textView.setText(item.getCopyModel().getUnavailableLabel());
            }
            ViewExtKt.j(this.unavailableLabel);
            ViewExtKt.i(this.priceContainer);
            ViewExtKt.i(this.descriptionContainer);
        }

        @Override // com.disney.wdpro.opp.dine.mvvm.menu.adapter.MenuProductBaseViewHolder
        protected void assignReferenceToAllViewsById() {
            setContainer(((RecyclerView.g0) this).itemView.findViewById(R.id.product_item_container));
            setTitleFlowLayout((ExpandableFlowLayout) ((RecyclerView.g0) this).itemView.findViewById(R.id.title_flow_layout));
            this.description = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.text_menu_item_description);
            setPrice((TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.text_menu_item_price));
            setPriceCents((TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.text_menu_item_price_cents));
            this.snackIndicator = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.text_menu_item_snack_indicator);
            setProductImage((ImageView) ((RecyclerView.g0) this).itemView.findViewById(R.id.menu_item_image));
            setProductImageContainer(((RecyclerView.g0) this).itemView.findViewById(R.id.menu_item_image_container));
            setProductDefaultImageView(((RecyclerView.g0) this).itemView.findViewById(R.id.menu_item_default_img_txt));
            this.unavailableLabel = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.unavailable_label);
            this.priceContainer = (LinearLayout) ((RecyclerView.g0) this).itemView.findViewById(R.id.text_menu_item_price_container);
            this.descriptionContainer = (LinearLayout) ((RecyclerView.g0) this).itemView.findViewById(R.id.text_menu_item_desc_container);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.disney.wdpro.opp.dine.mvvm.menu.adapter.MenuProductBaseViewHolder
        public void onItemClick() {
            MenuProductRecyclerModel item;
            MenuProductRecyclerModel item2 = getItem();
            if (item2 == null || !item2.isAvailable() || (item = getItem()) == null) {
                return;
            }
            this.this$0.actions.onClickMenuItem(item);
        }

        @Override // com.disney.wdpro.opp.dine.mvvm.menu.adapter.MenuProductBaseViewHolder
        protected int titleStyle() {
            MenuProductRecyclerModel item = getItem();
            return (item == null || !item.isAvailable()) ? R.style.TWDCFont_Heavy_B3_G700 : R.style.TWDCFont_Heavy_B3_D;
        }

        @Override // com.disney.wdpro.opp.dine.mvvm.menu.adapter.MenuProductBaseViewHolder
        public void bind(@Nullable MenuProductRecyclerModel item) {
            super.bind(item);
            if (item == null) {
                return;
            }
            TextView textView = this.snackIndicator;
            if (textView != null) {
                textView.setText(item.getCopyModel().getQualifiesAsSnack());
            }
            TextView textView2 = this.description;
            if (textView2 != null) {
                textView2.setText(item.getDescription());
            }
            TextView textView3 = this.description;
            if (textView3 != null) {
                String description = item.getDescription();
                textView3.setVisibility((description == null || StringsKt.isBlank(description)) ? 8 : 0);
            }
            TextView textView4 = this.snackIndicator;
            if (textView4 != null) {
                textView4.setVisibility(item.isDinePlanSnack() ? 0 : 8);
            }
            setItemAsUnavailableIfNeeded(item);
        }
    }

    public MenuProductDA(@NotNull MenuItemActions<MenuProductBaseRecyclerModel> menuItemActions) {
        Intrinsics.checkNotNullParameter(menuItemActions, "actions");
        this.actions = menuItemActions;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public MenuProductViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new MenuProductViewHolder(this, parent);
    }

    public void onBindViewHolder(@Nullable MenuProductViewHolder holder, @Nullable MenuProductRecyclerModel item) {
        if (holder != null) {
            holder.bind(item);
        }
    }
}

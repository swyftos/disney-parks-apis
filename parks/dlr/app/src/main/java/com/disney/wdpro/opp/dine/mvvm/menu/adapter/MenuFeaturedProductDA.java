package com.disney.wdpro.opp.dine.mvvm.menu.adapter;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.fnb.commons.views.ViewExtKt;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.ui.model.MenuFeaturedProductRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.MenuProductBaseRecyclerModel;
import com.disney.wdpro.support.views.ExpandableFlowLayout;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00132\u0016\u0012\n\u0012\b\u0018\u00010\u0002R\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001:\u0002\u0014\u0013B\u0017\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0010\u001a\u00020\u000f2\f\u0010\r\u001a\b\u0018\u00010\u0002R\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuFeaturedProductDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuFeaturedProductDA$MenuFeaturedProductViewHolder;", "Lcom/disney/wdpro/opp/dine/ui/model/MenuFeaturedProductRecyclerModel;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuItemActions;", "Lcom/disney/wdpro/opp/dine/ui/model/MenuProductBaseRecyclerModel;", "actions", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuItemActions;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuFeaturedProductDA$MenuFeaturedProductViewHolder;", "holder", "item", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBindViewHolder", "(Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuFeaturedProductDA$MenuFeaturedProductViewHolder;Lcom/disney/wdpro/opp/dine/ui/model/MenuFeaturedProductRecyclerModel;)V", "Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuItemActions;", "Companion", "MenuFeaturedProductViewHolder", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMenuFeaturedProductDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenuFeaturedProductDA.kt\ncom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuFeaturedProductDA\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,126:1\n1#2:127\n*E\n"})
public final class MenuFeaturedProductDA implements com.disney.wdpro.commons.adapter.c<MenuFeaturedProductViewHolder, MenuFeaturedProductRecyclerModel> {
    public static final int VIEW_TYPE = 700;

    @Nullable
    private final MenuItemActions<MenuProductBaseRecyclerModel> actions;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\r\u001a\u00020\u000eH\u0014J\b\u0010\u000f\u001a\u00020\u0010H\u0014J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuFeaturedProductDA$MenuFeaturedProductViewHolder;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuProductBaseViewHolder;", "Lcom/disney/wdpro/opp/dine/ui/model/MenuFeaturedProductRecyclerModel;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuFeaturedProductDA;Landroid/view/ViewGroup;)V", "animationEnd", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "cachedImageUrl", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "scrollListener", "Landroid/view/ViewTreeObserver$OnScrollChangedListener;", "assignReferenceToAllViewsById", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "titleStyle", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "setImage", "item", "Lcom/disney/wdpro/opp/dine/ui/model/MenuProductBaseRecyclerModel;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class MenuFeaturedProductViewHolder extends MenuProductBaseViewHolder<MenuFeaturedProductRecyclerModel> {
        private boolean animationEnd;

        @Nullable
        private String cachedImageUrl;

        @Nullable
        private ViewTreeObserver.OnScrollChangedListener scrollListener;
        final /* synthetic */ MenuFeaturedProductDA this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MenuFeaturedProductViewHolder(@NotNull MenuFeaturedProductDA menuFeaturedProductDA, ViewGroup viewGroup) {
            super(viewGroup, R.layout.opp_menu_featured_product_item, menuFeaturedProductDA.actions);
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = menuFeaturedProductDA;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void assignReferenceToAllViewsById$lambda$0(MenuFeaturedProductViewHolder menuFeaturedProductViewHolder) {
            Rect rect = new Rect();
            ((RecyclerView.g0) menuFeaturedProductViewHolder).itemView.getGlobalVisibleRect(rect);
            Rect rect2 = new Rect();
            ImageView productImage = menuFeaturedProductViewHolder.getProductImage();
            if (productImage != null) {
                productImage.getGlobalVisibleRect(rect2);
            }
            if (Rect.intersects(rect, rect2)) {
                return;
            }
            menuFeaturedProductViewHolder.animationEnd = true;
            String str = menuFeaturedProductViewHolder.cachedImageUrl;
            if (str == null || StringsKt.isBlank(str)) {
                return;
            }
            super.setImageToView(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setImage$lambda$0(MenuFeaturedProductViewHolder menuFeaturedProductViewHolder) {
            ViewExtKt.i(menuFeaturedProductViewHolder.getProductDefaultImageView());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setImage$lambda$1(MenuFeaturedProductViewHolder menuFeaturedProductViewHolder, zg.q qVar) {
            ViewExtKt.i(menuFeaturedProductViewHolder.getProductImage());
            ViewExtKt.j(menuFeaturedProductViewHolder.getProductDefaultImageView());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setImage$lambda$2(MenuFeaturedProductViewHolder menuFeaturedProductViewHolder) {
            menuFeaturedProductViewHolder.animationEnd = true;
            return Unit.INSTANCE;
        }

        @Override // com.disney.wdpro.opp.dine.mvvm.menu.adapter.MenuProductBaseViewHolder
        protected void assignReferenceToAllViewsById() {
            setContainer(((RecyclerView.g0) this).itemView.findViewById(R.id.product_item_container));
            setTitleFlowLayout((ExpandableFlowLayout) ((RecyclerView.g0) this).itemView.findViewById(R.id.title_flow_layout));
            setPrice((TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.text_menu_item_price));
            setPriceCents((TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.text_menu_item_price_cents));
            setProductImage((ImageView) ((RecyclerView.g0) this).itemView.findViewById(R.id.menu_item_image));
            setProductImageContainer(((RecyclerView.g0) this).itemView.findViewById(R.id.menu_item_image_container));
            setProductDefaultImageView(((RecyclerView.g0) this).itemView.findViewById(R.id.menu_item_default_img_txt));
            this.scrollListener = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.disney.wdpro.opp.dine.mvvm.menu.adapter.k
                @Override // android.view.ViewTreeObserver.OnScrollChangedListener
                public final void onScrollChanged() {
                    MenuFeaturedProductDA.MenuFeaturedProductViewHolder.assignReferenceToAllViewsById$lambda$0(this.a);
                }
            };
            ((RecyclerView.g0) this).itemView.getViewTreeObserver().addOnScrollChangedListener(this.scrollListener);
        }

        @Override // com.disney.wdpro.opp.dine.mvvm.menu.adapter.MenuProductBaseViewHolder
        public void setImage(@NotNull MenuProductBaseRecyclerModel item) {
            Intrinsics.checkNotNullParameter(item, "item");
            String imageUrl = item.getImageUrl();
            this.cachedImageUrl = imageUrl;
            if (imageUrl == null || StringsKt.isBlank(imageUrl)) {
                ViewExtKt.i(getProductImage());
                ViewExtKt.j(getProductDefaultImageView());
                View productImageContainer = getProductImageContainer();
                if (productImageContainer != null) {
                    ViewExtKt.j(productImageContainer);
                    return;
                }
                return;
            }
            super.setImageVisibility(imageUrl);
            int gifLoopCount = item.getGifLoopCount();
            ViewExtKt.j(getProductImage());
            ViewExtKt.j(getProductDefaultImageView());
            if (!com.disney.wdpro.fnb.commons.util.y.g(imageUrl) || gifLoopCount == 0 || this.animationEnd) {
                super.setImageToView(imageUrl);
                return;
            }
            ImageView productImage = getProductImage();
            if (productImage != null) {
                ViewExtKt.n(productImage, imageUrl, -1, gifLoopCount, new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.menu.adapter.h
                    public final Object invoke() {
                        return MenuFeaturedProductDA.MenuFeaturedProductViewHolder.setImage$lambda$0(this.a);
                    }
                }, new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.menu.adapter.i
                    public final Object invoke(Object obj) {
                        return MenuFeaturedProductDA.MenuFeaturedProductViewHolder.setImage$lambda$1(this.a, (zg.q) obj);
                    }
                }, new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.menu.adapter.j
                    public final Object invoke() {
                        return MenuFeaturedProductDA.MenuFeaturedProductViewHolder.setImage$lambda$2(this.a);
                    }
                });
            }
        }

        @Override // com.disney.wdpro.opp.dine.mvvm.menu.adapter.MenuProductBaseViewHolder
        protected int titleStyle() {
            return R.style.TWDCFont_Heavy_B3_D;
        }
    }

    public MenuFeaturedProductDA(@Nullable MenuItemActions<MenuProductBaseRecyclerModel> menuItemActions) {
        this.actions = menuItemActions;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public MenuFeaturedProductViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new MenuFeaturedProductViewHolder(this, parent);
    }

    public void onBindViewHolder(@Nullable MenuFeaturedProductViewHolder holder, @Nullable MenuFeaturedProductRecyclerModel item) {
        if (holder != null) {
            holder.bind(item);
        }
        if (item == null || holder == null) {
            return;
        }
        holder.setImage(item);
    }
}

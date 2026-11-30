package com.disney.wdpro.opp.dine.ui.cart.adapter.da;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.common.AccessibilityUtil;
import com.disney.wdpro.opp.dine.common.OppDineUtils;
import com.disney.wdpro.opp.dine.common.OppStringUtils;
import com.disney.wdpro.opp.dine.mvvm.product.model.ProductPriceModel;
import com.disney.wdpro.opp.dine.ui.cart.widget.DinePlanCartComboModifierView;
import com.disney.wdpro.opp.dine.ui.cart.widget.DinePlanCartModifierView;
import com.disney.wdpro.opp.dine.ui.model.CartItemTitleRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.ReceiptModifierComboMealRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.ReceiptModifierRecyclerModel;
import com.squareup.picasso.Picasso;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u000f2\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0010\u000fB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\r\u001a\u00020\f2\n\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/cart/adapter/da/DinePlanCartItemWithImageDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/opp/dine/ui/cart/adapter/da/DinePlanCartItemWithImageDA$DdpViewHolder;", "Lcom/disney/wdpro/opp/dine/ui/cart/adapter/da/DinePlanCartViewModeWrapper;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/opp/dine/ui/cart/adapter/da/DinePlanCartItemWithImageDA$DdpViewHolder;", "holder", "item", OppStringUtils.EMPTY_STRING, "onBindViewHolder", "(Lcom/disney/wdpro/opp/dine/ui/cart/adapter/da/DinePlanCartItemWithImageDA$DdpViewHolder;Lcom/disney/wdpro/opp/dine/ui/cart/adapter/da/DinePlanCartViewModeWrapper;)V", "Companion", "DdpViewHolder", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DinePlanCartItemWithImageDA implements com.disney.wdpro.commons.adapter.c<DdpViewHolder, DinePlanCartViewModeWrapper> {
    public static final int $stable = 0;
    public static final int VIEW_TYPE = 2902;

    @Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0016\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001b\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010\"\u001a\u00020\b2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0002¢\u0006\u0004\b\"\u0010#J\u001d\u0010&\u001a\u00020\b2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u001fH\u0002¢\u0006\u0004\b&\u0010#J\u0015\u0010)\u001a\u00020\b2\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010+\u001a\u0004\b,\u0010-R\u0014\u0010/\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00101\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00100R\u0014\u00103\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00106\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u00108\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010;\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010=\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u00109R\u0014\u0010>\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u00109R\u0014\u0010?\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u00109R\u0014\u0010@\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u00109¨\u0006A"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/cart/adapter/da/DinePlanCartItemWithImageDA$DdpViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Lcom/disney/wdpro/opp/dine/ui/cart/adapter/da/DinePlanCartItemWithImageDA;Landroid/view/ViewGroup;)V", "Lcom/disney/wdpro/opp/dine/ui/model/CartItemTitleRecyclerModel;", "titleModel", OppStringUtils.EMPTY_STRING, "setupTitle", "(Lcom/disney/wdpro/opp/dine/ui/model/CartItemTitleRecyclerModel;)V", "setUpTitleAccessibility", OppStringUtils.EMPTY_STRING, "contentDescription", "setProductTitleContainerContentDescription", "(Ljava/lang/CharSequence;)V", OppStringUtils.EMPTY_STRING, "positionAccessibility", OppStringUtils.EMPTY_STRING, "getHeaderPositionIncludedWithMeals", "(I)Ljava/lang/String;", "size", "getItemHeaderCardsCount", "totalItems", "getHeaderPosition", "(II)Ljava/lang/String;", "url", "setupProductImage", "(Ljava/lang/String;)V", "removeModifiersViews", "()V", OppStringUtils.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/ui/model/ReceiptModifierRecyclerModel;", "modifiers", "setupModifiers", "(Ljava/util/List;)V", "Lcom/disney/wdpro/opp/dine/ui/model/ReceiptModifierComboMealRecyclerModel;", "comboModifiers", "setupComboModifiers", "Lcom/disney/wdpro/opp/dine/ui/cart/adapter/da/DinePlanCartViewModeWrapper;", "model", "bind", "(Lcom/disney/wdpro/opp/dine/ui/cart/adapter/da/DinePlanCartViewModeWrapper;)V", "Landroid/view/ViewGroup;", "getParent", "()Landroid/view/ViewGroup;", "Landroid/widget/TextView;", "productTitle", "Landroid/widget/TextView;", "productPrice", "Landroid/widget/LinearLayout;", "cartDetailsContainer", "Landroid/widget/LinearLayout;", "Landroid/widget/ImageView;", "productImage", "Landroid/widget/ImageView;", "priceFormatText", "Ljava/lang/String;", "Landroid/view/View;", "productTitleContainer", "Landroid/view/View;", "priceFormatTextNegative", "headerPositionIncludedWithMeals", "itemHeaderCardsCountText", "headerPositionText", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDinePlanCartItemWithImageDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DinePlanCartItemWithImageDA.kt\ncom/disney/wdpro/opp/dine/ui/cart/adapter/da/DinePlanCartItemWithImageDA$DdpViewHolder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,215:1\n1869#2,2:216\n1869#2,2:218\n*S KotlinDebug\n*F\n+ 1 DinePlanCartItemWithImageDA.kt\ncom/disney/wdpro/opp/dine/ui/cart/adapter/da/DinePlanCartItemWithImageDA$DdpViewHolder\n*L\n168#1:216,2\n185#1:218,2\n*E\n"})
    public final class DdpViewHolder extends RecyclerView.g0 {

        @NotNull
        private final LinearLayout cartDetailsContainer;

        @NotNull
        private final String headerPositionIncludedWithMeals;

        @NotNull
        private final String headerPositionText;

        @NotNull
        private final String itemHeaderCardsCountText;

        @NotNull
        private final ViewGroup parent;

        @NotNull
        private final String priceFormatText;

        @NotNull
        private final String priceFormatTextNegative;

        @NotNull
        private final ImageView productImage;

        @NotNull
        private final TextView productPrice;

        @NotNull
        private final TextView productTitle;

        @NotNull
        private final View productTitleContainer;
        final /* synthetic */ DinePlanCartItemWithImageDA this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DdpViewHolder(@NotNull DinePlanCartItemWithImageDA dinePlanCartItemWithImageDA, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.ddp_item_with_image, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = dinePlanCartItemWithImageDA;
            this.parent = viewGroup;
            View viewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_review_cart_item_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.productTitle = (TextView) viewFindViewById;
            View viewFindViewById2 = ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_review_cart_item_price);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.productPrice = (TextView) viewFindViewById2;
            View viewFindViewById3 = ((RecyclerView.g0) this).itemView.findViewById(R.id.cart_card_details_container);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.cartDetailsContainer = (LinearLayout) viewFindViewById3;
            View viewFindViewById4 = ((RecyclerView.g0) this).itemView.findViewById(R.id.cart_card_product_image);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.productImage = (ImageView) viewFindViewById4;
            String string = ((RecyclerView.g0) this).itemView.getContext().getString(R.string.opp_dine_review_price_format);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.priceFormatText = string;
            View viewFindViewById5 = ((RecyclerView.g0) this).itemView.findViewById(R.id.container_cart_item_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.productTitleContainer = viewFindViewById5;
            String string2 = ((RecyclerView.g0) this).itemView.getContext().getString(R.string.opp_dine_review_price_format_negative);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            this.priceFormatTextNegative = string2;
            String string3 = ((RecyclerView.g0) this).itemView.getContext().getString(R.string.opp_dine_accessibility_cart_item_header_position_included_with_meals);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            this.headerPositionIncludedWithMeals = string3;
            String string4 = ((RecyclerView.g0) this).itemView.getContext().getString(R.string.opp_dine_accessibility_cart_item_header_cards_count);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            this.itemHeaderCardsCountText = string4;
            String string5 = ((RecyclerView.g0) this).itemView.getContext().getString(R.string.opp_dine_accessibility_cart_item_header_position);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            this.headerPositionText = string5;
        }

        private final String getHeaderPosition(int positionAccessibility, int totalItems) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(this.headerPositionText, Arrays.copyOf(new Object[]{Integer.valueOf(positionAccessibility), Integer.valueOf(totalItems)}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }

        private final String getHeaderPositionIncludedWithMeals(int positionAccessibility) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(this.headerPositionIncludedWithMeals, Arrays.copyOf(new Object[]{Integer.valueOf(positionAccessibility)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }

        private final String getItemHeaderCardsCount(int size) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(this.itemHeaderCardsCountText, Arrays.copyOf(new Object[]{Integer.valueOf(size)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }

        private final void removeModifiersViews() {
            while (this.cartDetailsContainer.getChildCount() > 1) {
                View childAt = this.cartDetailsContainer.getChildAt(1);
                if (childAt != null && ((childAt instanceof DinePlanCartModifierView) || (childAt instanceof DinePlanCartComboModifierView))) {
                    this.cartDetailsContainer.removeViewAt(1);
                    this.cartDetailsContainer.invalidate();
                }
            }
        }

        private final void setProductTitleContainerContentDescription(CharSequence contentDescription) {
            this.productTitleContainer.setContentDescription(contentDescription);
        }

        private final void setUpTitleAccessibility(CartItemTitleRecyclerModel titleModel) {
            String headerPosition;
            com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(((RecyclerView.g0) this).itemView.getContext());
            int positionAccessibility = titleModel.getPositionAccessibility();
            if (titleModel.isIncludedWithMealsAccessibility()) {
                headerPosition = getHeaderPositionIncludedWithMeals(positionAccessibility);
            } else {
                int totalItemsAccessibility = titleModel.getTotalItemsAccessibility();
                if (totalItemsAccessibility > 1 && positionAccessibility == 1) {
                    dVar.f(getItemHeaderCardsCount(totalItemsAccessibility));
                }
                headerPosition = getHeaderPosition(positionAccessibility, totalItemsAccessibility);
            }
            dVar.m(headerPosition).m(titleModel.getTitle()).m(((RecyclerView.g0) this).itemView.getContext().getString(R.string.opp_dine_accessibility_cart_item_header_base_price));
            CharSequence charSequenceP = AccessibilityUtil.appendPriceDescription(((RecyclerView.g0) this).itemView.getContext(), dVar, titleModel.getPrice()).p();
            Intrinsics.checkNotNullExpressionValue(charSequenceP, "toCharSequence(...)");
            setProductTitleContainerContentDescription(charSequenceP);
        }

        private final void setupComboModifiers(List<ReceiptModifierComboMealRecyclerModel> comboModifiers) {
            for (ReceiptModifierComboMealRecyclerModel receiptModifierComboMealRecyclerModel : comboModifiers) {
                LinearLayout linearLayout = this.cartDetailsContainer;
                Context context = ((RecyclerView.g0) this).itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                DinePlanCartComboModifierView dinePlanCartComboModifierView = new DinePlanCartComboModifierView(context, null);
                dinePlanCartComboModifierView.setComboModifiersInfo(receiptModifierComboMealRecyclerModel);
                linearLayout.addView(dinePlanCartComboModifierView);
                setupModifiers(receiptModifierComboMealRecyclerModel.getReceiptModifierRecyclerModels());
            }
        }

        private final void setupModifiers(List<? extends ReceiptModifierRecyclerModel> modifiers) {
            for (ReceiptModifierRecyclerModel receiptModifierRecyclerModel : modifiers) {
                Context context = ((RecyclerView.g0) this).itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                DinePlanCartModifierView dinePlanCartModifierView = new DinePlanCartModifierView(context, null);
                dinePlanCartModifierView.setModifierInfo(receiptModifierRecyclerModel);
                this.cartDetailsContainer.addView(dinePlanCartModifierView);
                AccessibilityUtil.setAccessibilityForModifier(dinePlanCartModifierView.getContext(), dinePlanCartModifierView, receiptModifierRecyclerModel);
            }
        }

        private final void setupProductImage(String url) {
            Picasso.get().load(url).transform(new com.disney.wdpro.support.widget.b()).placeholder(R.drawable.ic_product_placeholder).into(this.productImage);
        }

        private final void setupTitle(CartItemTitleRecyclerModel titleModel) {
            setUpTitleAccessibility(titleModel);
            this.productTitle.setText(titleModel.getTitle());
            ProductPriceModel priceInDollarsAndCentsFormat = OppDineUtils.getPriceInDollarsAndCentsFormat(titleModel.getPrice());
            if (priceInDollarsAndCentsFormat.isNegativePrice()) {
                TextView textView = this.productPrice;
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format(Locale.US, this.priceFormatTextNegative, Arrays.copyOf(new Object[]{Integer.valueOf(priceInDollarsAndCentsFormat.getDollarsAbs()), Integer.valueOf(priceInDollarsAndCentsFormat.getCentsAbs())}, 2));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                textView.setText(str);
                return;
            }
            TextView textView2 = this.productPrice;
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String str2 = String.format(Locale.US, this.priceFormatText, Arrays.copyOf(new Object[]{Integer.valueOf(priceInDollarsAndCentsFormat.getDollars()), Integer.valueOf(priceInDollarsAndCentsFormat.getCents())}, 2));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            textView2.setText(str2);
        }

        public final void bind(@NotNull DinePlanCartViewModeWrapper model) {
            Intrinsics.checkNotNullParameter(model, "model");
            ((RecyclerView.g0) this).itemView.setTag(model.getCartItemTitleRecyclerModel().getId());
            setupTitle(model.getCartItemTitleRecyclerModel());
            setupProductImage(model.getImageUrl());
            removeModifiersViews();
            if (model.getComboModifiers().isEmpty()) {
                setupModifiers(model.getModifiers());
            } else {
                setupComboModifiers(model.getComboModifiers());
            }
        }

        @NotNull
        public final ViewGroup getParent() {
            return this.parent;
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public DdpViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new DdpViewHolder(this, parent);
    }

    public void onBindViewHolder(@NotNull DdpViewHolder holder, @NotNull DinePlanCartViewModeWrapper item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}

package com.disney.wdpro.opp.dine.ui.cart.adapter.da;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.common.OppDineUtils;
import com.disney.wdpro.opp.dine.common.OppStringUtils;
import com.disney.wdpro.opp.dine.mvvm.product.model.ProductPriceModel;
import com.disney.wdpro.opp.dine.ui.model.CartItemTitleRecyclerModel;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\b'\u0018\u0000 \u00122\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0013\u0012B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00020\u000f2\n\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/cart/adapter/da/BaseCartItemTitleDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/opp/dine/ui/cart/adapter/da/BaseCartItemTitleDA$ViewHolder;", "Lcom/disney/wdpro/opp/dine/ui/model/CartItemTitleRecyclerModel;", "<init>", "()V", OppStringUtils.EMPTY_STRING, "getLayoutId", "()I", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/opp/dine/ui/cart/adapter/da/BaseCartItemTitleDA$ViewHolder;", "holder", "item", OppStringUtils.EMPTY_STRING, "onBindViewHolder", "(Lcom/disney/wdpro/opp/dine/ui/cart/adapter/da/BaseCartItemTitleDA$ViewHolder;Lcom/disney/wdpro/opp/dine/ui/model/CartItemTitleRecyclerModel;)V", "Companion", "ViewHolder", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class BaseCartItemTitleDA implements com.disney.wdpro.commons.adapter.c<ViewHolder, CartItemTitleRecyclerModel> {
    public static final int $stable = 0;
    public static final int VIEW_TYPE = 2010;

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u000f¢\u0006\u0004\b\u0015\u0010\u0013J\u001d\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u000f¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\"\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u001eR\u0014\u0010#\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u001eR\u0014\u0010$\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\u001eR\u0014\u0010%\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u001e¨\u0006&"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/cart/adapter/da/BaseCartItemTitleDA$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Lcom/disney/wdpro/opp/dine/ui/cart/adapter/da/BaseCartItemTitleDA;Landroid/view/ViewGroup;)V", "Lcom/disney/wdpro/opp/dine/ui/model/CartItemTitleRecyclerModel;", "item", OppStringUtils.EMPTY_STRING, "bind", "(Lcom/disney/wdpro/opp/dine/ui/model/CartItemTitleRecyclerModel;)V", OppStringUtils.EMPTY_STRING, "contentDescription", "setProductTitleContainerContentDescription", "(Ljava/lang/CharSequence;)V", OppStringUtils.EMPTY_STRING, "positionAccessibility", OppStringUtils.EMPTY_STRING, "getHeaderPositionIncludedWithMeals", "(I)Ljava/lang/String;", "size", "getItemHeaderCardsCount", "totalItems", "getHeaderPosition", "(II)Ljava/lang/String;", "Landroid/widget/TextView;", "productTitle", "Landroid/widget/TextView;", "productPrice", "priceFormatText", "Ljava/lang/String;", "Landroid/view/View;", "productTitleContainer", "Landroid/view/View;", "priceFormatTextNegative", "headerPositionIncludedWithMeals", "itemHeaderCardsCountText", "headerPositionText", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ViewHolder extends RecyclerView.g0 {

        @NotNull
        private final String headerPositionIncludedWithMeals;

        @NotNull
        private final String headerPositionText;

        @NotNull
        private final String itemHeaderCardsCountText;

        @NotNull
        private final String priceFormatText;

        @NotNull
        private final String priceFormatTextNegative;

        @NotNull
        private final TextView productPrice;

        @NotNull
        private final TextView productTitle;

        @NotNull
        private final View productTitleContainer;
        final /* synthetic */ BaseCartItemTitleDA this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull BaseCartItemTitleDA baseCartItemTitleDA, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(baseCartItemTitleDA.getLayoutId(), viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = baseCartItemTitleDA;
            View viewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_review_cart_item_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.productTitle = (TextView) viewFindViewById;
            View viewFindViewById2 = ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_review_cart_item_price);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.productPrice = (TextView) viewFindViewById2;
            String string = ((RecyclerView.g0) this).itemView.getContext().getString(R.string.opp_dine_review_price_format);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.priceFormatText = string;
            View viewFindViewById3 = ((RecyclerView.g0) this).itemView.findViewById(R.id.container_cart_item_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.productTitleContainer = viewFindViewById3;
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

        public final void bind(@NotNull CartItemTitleRecyclerModel item) {
            Intrinsics.checkNotNullParameter(item, "item");
            ((RecyclerView.g0) this).itemView.setTag(item.getId());
            this.productTitle.setText(item.getTitle());
            ProductPriceModel priceInDollarsAndCentsFormat = OppDineUtils.getPriceInDollarsAndCentsFormat(item.getPrice());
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

        @NotNull
        public final String getHeaderPosition(int positionAccessibility, int totalItems) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(this.headerPositionText, Arrays.copyOf(new Object[]{Integer.valueOf(positionAccessibility), Integer.valueOf(totalItems)}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }

        @NotNull
        public final String getHeaderPositionIncludedWithMeals(int positionAccessibility) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(this.headerPositionIncludedWithMeals, Arrays.copyOf(new Object[]{Integer.valueOf(positionAccessibility)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }

        @NotNull
        public final String getItemHeaderCardsCount(int size) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(this.itemHeaderCardsCountText, Arrays.copyOf(new Object[]{Integer.valueOf(size)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }

        public final void setProductTitleContainerContentDescription(@NotNull CharSequence contentDescription) {
            Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
            this.productTitleContainer.setContentDescription(contentDescription);
        }
    }

    public abstract int getLayoutId();

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, parent);
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull CartItemTitleRecyclerModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}

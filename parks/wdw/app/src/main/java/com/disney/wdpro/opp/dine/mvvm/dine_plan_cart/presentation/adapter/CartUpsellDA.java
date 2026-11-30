package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.fnb.commons.util.y;
import com.disney.wdpro.fnb.commons.views.ViewExtKt;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.data.services.order.model.MenuProduct;
import com.disney.wdpro.opp.dine.databinding.OppDineCartUpsellItemBinding;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.adapter.model.CartUpsellRecyclerModel;
import com.disney.wdpro.opp.dine.mvvm.product.model.ProductPriceModel;
import com.disney.wdpro.opp.dine.ui.widget.AspectRatioImageView;
import com.disney.wdpro.opp.dine.util.OppDineUtils;
import com.disney.wdpro.opp.dine.util.OppDineViewUtils;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u0000 \u00192\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u001a\u001b\u0019B\u0019\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0011\u001a\u00020\u00102\n\u0010\u000e\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/CartUpsellDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/CartUpsellDA$CartUpsellViewHolder;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/CartUpsellRecyclerModel;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/CartUpsellDA$CartUpsellItemActions;", "actions", "Landroid/content/Context;", "context", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/CartUpsellDA$CartUpsellItemActions;Landroid/content/Context;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/CartUpsellDA$CartUpsellViewHolder;", "holder", "item", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBindViewHolder", "(Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/CartUpsellDA$CartUpsellViewHolder;Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/CartUpsellRecyclerModel;)V", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/CartUpsellDA$CartUpsellItemActions;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "priceIntegralFormat", "Ljava/lang/String;", "priceFractionFormat", "cardContentDescription", "Companion", "CartUpsellItemActions", "CartUpsellViewHolder", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CartUpsellDA implements com.disney.wdpro.commons.adapter.c<CartUpsellViewHolder, CartUpsellRecyclerModel> {
    public static final int VIEW_TYPE = 2100;

    @Nullable
    private final CartUpsellItemActions actions;

    @NotNull
    private final String cardContentDescription;

    @NotNull
    private final String priceFractionFormat;

    @NotNull
    private final String priceIntegralFormat;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/CartUpsellDA$CartUpsellItemActions;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onUpsellItemClicked", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "product", "Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface CartUpsellItemActions {
        void onUpsellItemClicked(@Nullable MenuProduct product);
    }

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0013\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001dR\u0014\u0010 \u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001dR\u0014\u0010!\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0017¨\u0006\""}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/CartUpsellDA$CartUpsellViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/opp/dine/databinding/OppDineCartUpsellItemBinding;", "binding", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/CartUpsellDA;Lcom/disney/wdpro/opp/dine/databinding/OppDineCartUpsellItemBinding;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "imageUrl", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "gifLoopCount", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "setUpsellImage", "(Ljava/lang/String;I)V", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/CartUpsellRecyclerModel;", "model", "bind", "(Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/CartUpsellRecyclerModel;)V", "productName", "price", "setContentDescription", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/view/View;", "upsellCard", "Landroid/view/View;", "Landroid/widget/ImageView;", "upsellImageView", "Landroid/widget/ImageView;", "Landroid/widget/TextView;", "upsellTitleTextView", "Landroid/widget/TextView;", "upsellProductNameTextView", "upsellPriceTextView", "upsellPriceCentsTextView", "separatorAfterUpsellImage", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class CartUpsellViewHolder extends RecyclerView.g0 {

        @NotNull
        private final View separatorAfterUpsellImage;
        final /* synthetic */ CartUpsellDA this$0;

        @NotNull
        private final View upsellCard;

        @NotNull
        private final ImageView upsellImageView;

        @NotNull
        private final TextView upsellPriceCentsTextView;

        @NotNull
        private final TextView upsellPriceTextView;

        @NotNull
        private final TextView upsellProductNameTextView;

        @NotNull
        private final TextView upsellTitleTextView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CartUpsellViewHolder(@NotNull CartUpsellDA cartUpsellDA, OppDineCartUpsellItemBinding oppDineCartUpsellItemBinding) {
            super(oppDineCartUpsellItemBinding.getRoot());
            Intrinsics.checkNotNullParameter(oppDineCartUpsellItemBinding, "binding");
            this.this$0 = cartUpsellDA;
            CardView cardView = oppDineCartUpsellItemBinding.cartUpsellCard;
            Intrinsics.checkNotNullExpressionValue(cardView, "cartUpsellCard");
            this.upsellCard = cardView;
            AspectRatioImageView aspectRatioImageView = oppDineCartUpsellItemBinding.cartUpsellImage;
            Intrinsics.checkNotNullExpressionValue(aspectRatioImageView, "cartUpsellImage");
            this.upsellImageView = aspectRatioImageView;
            TextView textView = oppDineCartUpsellItemBinding.cartUpsellItemTitle;
            Intrinsics.checkNotNullExpressionValue(textView, "cartUpsellItemTitle");
            this.upsellTitleTextView = textView;
            TextView textView2 = oppDineCartUpsellItemBinding.cartUpsellItemProductName;
            Intrinsics.checkNotNullExpressionValue(textView2, "cartUpsellItemProductName");
            this.upsellProductNameTextView = textView2;
            TextView textView3 = oppDineCartUpsellItemBinding.cartUpsellItemPrice;
            Intrinsics.checkNotNullExpressionValue(textView3, "cartUpsellItemPrice");
            this.upsellPriceTextView = textView3;
            TextView textView4 = oppDineCartUpsellItemBinding.cartUpsellPriceCents;
            Intrinsics.checkNotNullExpressionValue(textView4, "cartUpsellPriceCents");
            this.upsellPriceCentsTextView = textView4;
            View view = oppDineCartUpsellItemBinding.graySeparator;
            Intrinsics.checkNotNullExpressionValue(view, "graySeparator");
            this.separatorAfterUpsellImage = view;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(CartUpsellDA cartUpsellDA, CartUpsellRecyclerModel cartUpsellRecyclerModel, View view) {
            CartUpsellItemActions cartUpsellItemActions = cartUpsellDA.actions;
            if (cartUpsellItemActions != null) {
                cartUpsellItemActions.onUpsellItemClicked(cartUpsellRecyclerModel.getProduct());
            }
        }

        private final void setUpsellImage(String imageUrl, int gifLoopCount) {
            if (imageUrl == null || StringsKt.isBlank(imageUrl)) {
                ViewExtKt.i(this.upsellImageView);
                ViewExtKt.i(this.separatorAfterUpsellImage);
                return;
            }
            ViewExtKt.j(this.upsellImageView);
            if (!y.g(imageUrl) || gifLoopCount == 0) {
                OppDineViewUtils.loadImage(this.upsellImageView, imageUrl, this.separatorAfterUpsellImage);
            } else {
                ViewExtKt.o(this.upsellImageView, imageUrl, R.drawable.opp_dine_product_img_placeholder, gifLoopCount, (Function0) null, (Function1) null, (Function0) null, 56, (Object) null);
            }
        }

        public final void bind(@NotNull final CartUpsellRecyclerModel model) {
            Intrinsics.checkNotNullParameter(model, "model");
            this.upsellTitleTextView.setText(model.getTitleLabel());
            this.upsellProductNameTextView.setText(model.getTitle());
            ProductPriceModel priceInDollarsAndCentsFormat = OppDineUtils.getPriceInDollarsAndCentsFormat(model.getPrice());
            TextView textView = this.upsellPriceTextView;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(Locale.getDefault(), this.this$0.priceIntegralFormat, Arrays.copyOf(new Object[]{Integer.valueOf(priceInDollarsAndCentsFormat.getDollars())}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView.setText(str);
            TextView textView2 = this.upsellPriceCentsTextView;
            String str2 = String.format(Locale.getDefault(), this.this$0.priceFractionFormat, Arrays.copyOf(new Object[]{Integer.valueOf(priceInDollarsAndCentsFormat.getCents())}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            textView2.setText(str2);
            setUpsellImage(model.getImageUrl(), model.getGifLoopCount());
            View view = this.upsellCard;
            final CartUpsellDA cartUpsellDA = this.this$0;
            view.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.adapter.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    CartUpsellDA.CartUpsellViewHolder.bind$lambda$0(cartUpsellDA, model, view2);
                }
            });
        }

        public final void setContentDescription(@Nullable String productName, @Nullable String price) {
            View view = this.upsellCard;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            Locale locale = Locale.getDefault();
            String str = this.this$0.cardContentDescription;
            if (productName == null) {
                productName = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
            }
            if (price == null) {
                price = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
            }
            String str2 = String.format(locale, str, Arrays.copyOf(new Object[]{productName, price}, 2));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            view.setContentDescription(str2);
        }
    }

    public CartUpsellDA(@Nullable CartUpsellItemActions cartUpsellItemActions, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.actions = cartUpsellItemActions;
        String string = context.getString(R.string.opp_dine_menu_price_integral_format);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.priceIntegralFormat = string;
        String string2 = context.getString(R.string.opp_dine_menu_price_fraction_format);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.priceFractionFormat = string2;
        String string3 = context.getString(R.string.opp_dine_accessibility_upsell_card);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        this.cardContentDescription = string3;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public CartUpsellViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        OppDineCartUpsellItemBinding oppDineCartUpsellItemBindingInflate = OppDineCartUpsellItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(oppDineCartUpsellItemBindingInflate, "inflate(...)");
        return new CartUpsellViewHolder(this, oppDineCartUpsellItemBindingInflate);
    }

    public void onBindViewHolder(@NotNull CartUpsellViewHolder holder, @NotNull CartUpsellRecyclerModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}

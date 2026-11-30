package com.disney.wdpro.opp.dine.mvvm.menu.adapter;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.fnb.commons.views.ViewExtKt;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.OppDisclaimer;
import com.disney.wdpro.opp.dine.mvvm.product.model.ProductPriceModel;
import com.disney.wdpro.opp.dine.ui.model.MenuFeaturedProductRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.MenuProductBaseRecyclerModel;
import com.disney.wdpro.opp.dine.util.OppDineUtils;
import com.disney.wdpro.support.views.ExpandableFlowLayout;
import com.squareup.picasso.Callback;
import com.squareup.picasso.Picasso;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000*\n\b\u0000\u0010\u0002*\u0004\u0018\u00010\u00012\u00020\u0003B'\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\rH$¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H$¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0015\u0010\u0012J\u0019\u0010\u0016\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\u0016\u0010\u000fJ\u0017\u0010\u0017\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0001H\u0014¢\u0006\u0004\b\u0017\u0010\u000fJ\u0019\u0010\u001a\u001a\u00020\r2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0004¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001c\u001a\u00020\r2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0004¢\u0006\u0004\b\u001c\u0010\u001bR$\u0010\f\u001a\u0004\u0018\u00018\u00008\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010\u000fR.\u0010#\u001a\u0004\u0018\u00010!2\b\u0010\"\u001a\u0004\u0018\u00010!8\u0006@DX\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R$\u0010*\u001a\u0004\u0018\u00010)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R$\u00101\u001a\u0004\u0018\u0001008\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R$\u00107\u001a\u0004\u0018\u0001008\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b7\u00102\u001a\u0004\b8\u00104\"\u0004\b9\u00106R$\u0010:\u001a\u0004\u0018\u00010!8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b:\u0010$\u001a\u0004\b;\u0010&\"\u0004\b<\u0010(R$\u0010>\u001a\u0004\u0018\u00010=8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR$\u0010D\u001a\u0004\u0018\u00010!8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bD\u0010$\u001a\u0004\bE\u0010&\"\u0004\bF\u0010(R\u0014\u0010G\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010I\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010HR\u0014\u0010J\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010L\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010KR\u0014\u0010M\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010KR\u0014\u0010N\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010KR\u0014\u0010P\u001a\u00020O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0014\u0010S\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0014\u0010U\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010TR\u001c\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010V¨\u0006W"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuProductBaseViewHolder;", "Lcom/disney/wdpro/opp/dine/ui/model/MenuProductBaseRecyclerModel;", "T", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "parent", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "layoutId", "Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuItemActions;", "actions", "<init>", "(Landroid/view/ViewGroup;ILcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuItemActions;)V", "item", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "setTitle", "(Lcom/disney/wdpro/opp/dine/ui/model/MenuProductBaseRecyclerModel;)V", "setPriceWithFormat", "assignReferenceToAllViewsById", "()V", "titleStyle", "()I", "onItemClick", "bind", "setImage", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "imageUrl", "setImageVisibility", "(Ljava/lang/String;)V", "setImageToView", "Lcom/disney/wdpro/opp/dine/ui/model/MenuProductBaseRecyclerModel;", "getItem", "()Lcom/disney/wdpro/opp/dine/ui/model/MenuProductBaseRecyclerModel;", "setItem", "Landroid/view/View;", "value", "container", "Landroid/view/View;", "getContainer", "()Landroid/view/View;", "setContainer", "(Landroid/view/View;)V", "Lcom/disney/wdpro/support/views/ExpandableFlowLayout;", "titleFlowLayout", "Lcom/disney/wdpro/support/views/ExpandableFlowLayout;", "getTitleFlowLayout", "()Lcom/disney/wdpro/support/views/ExpandableFlowLayout;", "setTitleFlowLayout", "(Lcom/disney/wdpro/support/views/ExpandableFlowLayout;)V", "Landroid/widget/TextView;", "price", "Landroid/widget/TextView;", "getPrice", "()Landroid/widget/TextView;", "setPrice", "(Landroid/widget/TextView;)V", "priceCents", "getPriceCents", "setPriceCents", "productImageContainer", "getProductImageContainer", "setProductImageContainer", "Landroid/widget/ImageView;", "productImage", "Landroid/widget/ImageView;", "getProductImage", "()Landroid/widget/ImageView;", "setProductImage", "(Landroid/widget/ImageView;)V", "productDefaultImageView", "getProductDefaultImageView", "setProductDefaultImageView", "integralFormat", "Ljava/lang/String;", "fractionFormat", "imageWidth", "I", "iconAffiliationHeight", "iconAffiliationPaddingTop", "iconAffiliationPaddingBottom", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "wordTextViewFontSize", "F", "Landroid/widget/LinearLayout$LayoutParams;", "wordTextViewParams", "Landroid/widget/LinearLayout$LayoutParams;", "iconImageViewParams", "Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuItemActions;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMenuProductBaseViewHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenuProductBaseViewHolder.kt\ncom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuProductBaseViewHolder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,206:1\n739#2,9:207\n1869#2,2:220\n37#3,2:216\n13805#4,2:218\n*S KotlinDebug\n*F\n+ 1 MenuProductBaseViewHolder.kt\ncom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuProductBaseViewHolder\n*L\n111#1:207,9\n121#1:220,2\n111#1:216,2\n112#1:218,2\n*E\n"})
public abstract class MenuProductBaseViewHolder<T extends MenuProductBaseRecyclerModel> extends RecyclerView.g0 {
    public static final int $stable = 8;

    @Nullable
    private final MenuItemActions<MenuProductBaseRecyclerModel> actions;

    @Nullable
    private View container;

    @NotNull
    private final String fractionFormat;
    private final int iconAffiliationHeight;
    private final int iconAffiliationPaddingBottom;
    private final int iconAffiliationPaddingTop;

    @NotNull
    private final LinearLayout.LayoutParams iconImageViewParams;
    private final int imageWidth;

    @NotNull
    private final String integralFormat;

    @Nullable
    private T item;

    @Nullable
    private TextView price;

    @Nullable
    private TextView priceCents;

    @Nullable
    private View productDefaultImageView;

    @Nullable
    private ImageView productImage;

    @Nullable
    private View productImageContainer;

    @Nullable
    private ExpandableFlowLayout titleFlowLayout;
    private final float wordTextViewFontSize;

    @NotNull
    private final LinearLayout.LayoutParams wordTextViewParams;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuProductBaseViewHolder(@NotNull ViewGroup viewGroup, int i, @Nullable MenuItemActions<MenuProductBaseRecyclerModel> menuItemActions) {
        super(LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, false));
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        Context context = viewGroup.getContext();
        Resources resources = context.getResources();
        this.actions = menuItemActions;
        String string = context.getString(R.string.opp_dine_menu_price_integral_format);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.integralFormat = string;
        String string2 = context.getString(R.string.opp_dine_menu_price_fraction_format);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.fractionFormat = string2;
        this.imageWidth = resources.getDimensionPixelOffset(R.dimen.opp_dine_menu_featured_item_card_width);
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.opp_dine_product_icon_height);
        this.iconAffiliationHeight = dimensionPixelSize;
        this.iconAffiliationPaddingTop = resources.getDimensionPixelSize(R.dimen.opp_dine_product_icon_padding_top);
        this.iconAffiliationPaddingBottom = resources.getDimensionPixelSize(R.dimen.opp_dine_product_icon_padding_bottom);
        this.wordTextViewFontSize = resources.getDimension(R.dimen.font_size_14);
        this.wordTextViewParams = new LinearLayout.LayoutParams(-2, -2);
        this.iconImageViewParams = new LinearLayout.LayoutParams(-2, dimensionPixelSize);
        assignReferenceToAllViewsById();
        ExpandableFlowLayout expandableFlowLayout = this.titleFlowLayout;
        if (expandableFlowLayout != null) {
            expandableFlowLayout.setExpanded(true);
        }
        ((RecyclerView.g0) this).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.opp.dine.mvvm.menu.adapter.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.onItemClick();
            }
        });
    }

    private final void setPriceWithFormat(MenuProductBaseRecyclerModel item) {
        ProductPriceModel priceInDollarsAndCentsFormat = OppDineUtils.getPriceInDollarsAndCentsFormat(item.getPrice());
        TextView textView = this.price;
        if (textView != null) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(this.integralFormat, Arrays.copyOf(new Object[]{Integer.valueOf(priceInDollarsAndCentsFormat.getDollars())}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView.setText(str);
        }
        TextView textView2 = this.priceCents;
        if (textView2 != null) {
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String str2 = String.format(this.fractionFormat, Arrays.copyOf(new Object[]{Integer.valueOf(priceInDollarsAndCentsFormat.getCents())}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            textView2.setText(str2);
        }
    }

    private final void setTitle(MenuProductBaseRecyclerModel item) {
        List listEmptyList;
        ExpandableFlowLayout expandableFlowLayout = this.titleFlowLayout;
        if (expandableFlowLayout != null) {
            expandableFlowLayout.removeAllViews();
        }
        String title = item.getTitle();
        Intrinsics.checkNotNullExpressionValue(title, "getTitle(...)");
        List listSplit = new Regex("\\s+").split(title, 0);
        if (listSplit.isEmpty()) {
            listEmptyList = CollectionsKt.emptyList();
            break;
        }
        ListIterator listIterator = listSplit.listIterator(listSplit.size());
        while (true) {
            if (listIterator.hasPrevious()) {
                if (((String) listIterator.previous()).length() != 0) {
                    listEmptyList = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                    break;
                }
            } else {
                listEmptyList = CollectionsKt.emptyList();
                break;
            }
        }
        for (String str : (String[]) listEmptyList.toArray(new String[0])) {
            ExpandableFlowLayout expandableFlowLayout2 = this.titleFlowLayout;
            TextView textView = new TextView(expandableFlowLayout2 != null ? expandableFlowLayout2.getContext() : null, null, 0, titleStyle());
            textView.setLayoutParams(this.wordTextViewParams);
            textView.setIncludeFontPadding(false);
            textView.setTextSize(0, this.wordTextViewFontSize);
            textView.setText(str);
            ExpandableFlowLayout expandableFlowLayout3 = this.titleFlowLayout;
            if (expandableFlowLayout3 != null) {
                expandableFlowLayout3.addView(textView);
            }
        }
        List iconDisclaimers = item.getIconDisclaimers();
        Intrinsics.checkNotNullExpressionValue(iconDisclaimers, "getIconDisclaimers(...)");
        Iterator it = iconDisclaimers.iterator();
        while (it.hasNext()) {
            String mediaUrl = ((OppDisclaimer) it.next()).getMediaUrl();
            if (mediaUrl != null && !StringsKt.isBlank(mediaUrl)) {
                ExpandableFlowLayout expandableFlowLayout4 = this.titleFlowLayout;
                ImageView imageView = new ImageView(expandableFlowLayout4 != null ? expandableFlowLayout4.getContext() : null);
                imageView.setAdjustViewBounds(true);
                imageView.setLayoutParams(this.iconImageViewParams);
                imageView.setPadding(0, this.iconAffiliationPaddingTop, 0, this.iconAffiliationPaddingBottom);
                Picasso.get().load(mediaUrl).into(imageView);
                ExpandableFlowLayout expandableFlowLayout5 = this.titleFlowLayout;
                if (expandableFlowLayout5 != null) {
                    expandableFlowLayout5.addView(imageView);
                }
            }
        }
    }

    protected abstract void assignReferenceToAllViewsById();

    public void bind(@Nullable T item) {
        this.item = item;
        if (item != null) {
            setTitle(item);
            setPriceWithFormat(item);
            setImage(item);
        }
    }

    @Nullable
    public final View getContainer() {
        return this.container;
    }

    @Nullable
    protected final T getItem() {
        return this.item;
    }

    @Nullable
    protected final TextView getPrice() {
        return this.price;
    }

    @Nullable
    protected final TextView getPriceCents() {
        return this.priceCents;
    }

    @Nullable
    protected final View getProductDefaultImageView() {
        return this.productDefaultImageView;
    }

    @Nullable
    protected final ImageView getProductImage() {
        return this.productImage;
    }

    @Nullable
    protected final View getProductImageContainer() {
        return this.productImageContainer;
    }

    @Nullable
    public final ExpandableFlowLayout getTitleFlowLayout() {
        return this.titleFlowLayout;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onItemClick() {
        MenuItemActions<MenuProductBaseRecyclerModel> menuItemActions;
        T t = this.item;
        if (t == null || (menuItemActions = this.actions) == null) {
            return;
        }
        menuItemActions.onClickMenuItem(t);
    }

    protected final void setContainer(@Nullable View view) {
        this.container = view;
    }

    protected void setImage(@NotNull MenuProductBaseRecyclerModel item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item instanceof MenuFeaturedProductRecyclerModel) {
            return;
        }
        String imageUrl = item.getImageUrl();
        setImageVisibility(imageUrl);
        setImageToView(imageUrl);
    }

    protected final void setImageToView(@Nullable final String imageUrl) {
        if (imageUrl == null || StringsKt.isBlank(imageUrl)) {
            setImageVisibility(imageUrl);
        } else {
            Picasso.get().load(imageUrl).noFade().resize(this.imageWidth, 0).into(this.productImage, new Callback(this) { // from class: com.disney.wdpro.opp.dine.mvvm.menu.adapter.MenuProductBaseViewHolder.setImageToView.1
                final /* synthetic */ MenuProductBaseViewHolder<T> this$0;

                {
                    this.this$0 = this;
                }

                public void onError(Exception e) {
                    ImageView productImage = this.this$0.getProductImage();
                    if (productImage != null) {
                        ViewExtKt.i(productImage);
                    }
                    View productDefaultImageView = this.this$0.getProductDefaultImageView();
                    if (productDefaultImageView != null) {
                        ViewExtKt.j(productDefaultImageView);
                    }
                    MenuItemActions menuItemActions = ((MenuProductBaseViewHolder) this.this$0).actions;
                    if (menuItemActions != null) {
                        String str = imageUrl;
                        MenuProductBaseRecyclerModel item = this.this$0.getItem();
                        String title = item != null ? item.getTitle() : null;
                        MenuProductBaseRecyclerModel item2 = this.this$0.getItem();
                        menuItemActions.menuItemImageLoadFailure(str, title, item2 != null ? item2.getId() : null);
                    }
                }

                public void onSuccess() {
                    ImageView productImage = this.this$0.getProductImage();
                    if (productImage != null) {
                        ViewExtKt.j(productImage);
                    }
                    View productDefaultImageView = this.this$0.getProductDefaultImageView();
                    if (productDefaultImageView != null) {
                        ViewExtKt.i(productDefaultImageView);
                    }
                }
            });
        }
    }

    protected final void setImageVisibility(@Nullable String imageUrl) {
        if (imageUrl != null && !StringsKt.isBlank(imageUrl)) {
            View view = this.productDefaultImageView;
            if (view != null) {
                ViewExtKt.j(view);
            }
            ImageView imageView = this.productImage;
            if (imageView != null) {
                ViewExtKt.i(imageView);
            }
            View view2 = this.productImageContainer;
            if (view2 != null) {
                ViewExtKt.j(view2);
                return;
            }
            return;
        }
        T t = this.item;
        if (t == null || !t.isShowDefaultImageIfEmpty()) {
            View view3 = this.productImageContainer;
            if (view3 != null) {
                ViewExtKt.i(view3);
                return;
            }
            return;
        }
        View view4 = this.productDefaultImageView;
        if (view4 != null) {
            ViewExtKt.j(view4);
        }
        ImageView imageView2 = this.productImage;
        if (imageView2 != null) {
            ViewExtKt.i(imageView2);
        }
        View view5 = this.productImageContainer;
        if (view5 != null) {
            ViewExtKt.j(view5);
        }
    }

    protected final void setItem(@Nullable T t) {
        this.item = t;
    }

    protected final void setPrice(@Nullable TextView textView) {
        this.price = textView;
    }

    protected final void setPriceCents(@Nullable TextView textView) {
        this.priceCents = textView;
    }

    protected final void setProductDefaultImageView(@Nullable View view) {
        this.productDefaultImageView = view;
    }

    protected final void setProductImage(@Nullable ImageView imageView) {
        this.productImage = imageView;
    }

    protected final void setProductImageContainer(@Nullable View view) {
        this.productImageContainer = view;
    }

    public final void setTitleFlowLayout(@Nullable ExpandableFlowLayout expandableFlowLayout) {
        this.titleFlowLayout = expandableFlowLayout;
    }

    protected abstract int titleStyle();
}

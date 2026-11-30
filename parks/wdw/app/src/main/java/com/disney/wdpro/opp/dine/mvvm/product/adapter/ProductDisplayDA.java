package com.disney.wdpro.opp.dine.mvvm.product.adapter;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.fnb.commons.util.y;
import com.disney.wdpro.fnb.commons.views.ViewExtKt;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.OppDisclaimer;
import com.disney.wdpro.opp.dine.databinding.MobileOrderProductDisplayLayoutBinding;
import com.disney.wdpro.opp.dine.mvvm.product.model.ProductDisplayRecyclerModel;
import com.disney.wdpro.opp.dine.mvvm.product.model.ProductPriceModel;
import com.disney.wdpro.opp.dine.ui.widget.AspectRatioImageView;
import com.disney.wdpro.opp.dine.util.OppDineUtils;
import com.disney.wdpro.opp.dine.util.OppDineViewUtils;
import com.disney.wdpro.support.views.ExpandableFlowLayout;
import com.squareup.picasso.Picasso;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00122\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0013\u0014\u0012B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\n\u001a\u00060\u0002R\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductDisplayDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductDisplayDA$ProductDisplayViewHolder;", "Lcom/disney/wdpro/opp/dine/mvvm/product/model/ProductDisplayRecyclerModel;", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductDisplayDA$ActionListener;", "listener", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductDisplayDA$ActionListener;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductDisplayDA$ProductDisplayViewHolder;", "holder", "item", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBindViewHolder", "(Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductDisplayDA$ProductDisplayViewHolder;Lcom/disney/wdpro/opp/dine/mvvm/product/model/ProductDisplayRecyclerModel;)V", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductDisplayDA$ActionListener;", "Companion", "ActionListener", "ProductDisplayViewHolder", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ProductDisplayDA implements com.disney.wdpro.commons.adapter.c<ProductDisplayViewHolder, ProductDisplayRecyclerModel> {
    public static final int VIEW_TYPE = 2107;

    @NotNull
    private final ActionListener listener;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u00020\u00032\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductDisplayDA$ActionListener;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onErrorLoadImage", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "error", "Ljava/lang/Exception;", "Lkotlin/Exception;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ActionListener {
        void onErrorLoadImage(@NotNull Exception error);
    }

    @Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\n2\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u001d\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\"\u001a\u00020!8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010'\u001a\u00020&8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0014\u0010,\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010-R\u0017\u00100\u001a\u00020/8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0017\u00104\u001a\u00020+8\u0006¢\u0006\f\n\u0004\b4\u0010-\u001a\u0004\b5\u00106R\u0017\u00107\u001a\u00020+8\u0006¢\u0006\f\n\u0004\b7\u0010-\u001a\u0004\b8\u00106R\u0017\u00109\u001a\u00020&8\u0006¢\u0006\f\n\u0004\b9\u0010(\u001a\u0004\b:\u0010*¨\u0006;"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductDisplayDA$ProductDisplayViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/opp/dine/databinding/MobileOrderProductDisplayLayoutBinding;", "binding", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductDisplayDA;Lcom/disney/wdpro/opp/dine/databinding/MobileOrderProductDisplayLayoutBinding;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "imageUrl", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "gifLoopCount", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "displayImage", "(Ljava/lang/String;I)V", "priceToDisplay", "displayPrice", "(I)V", "name", "addNameToFlowLayout", "(Ljava/lang/String;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/OppDisclaimer;", "disclaimers", "addIconDisclaimers", "(Ljava/util/List;)V", "Lcom/disney/wdpro/opp/dine/mvvm/product/model/ProductDisplayRecyclerModel;", "model", "bind", "(Lcom/disney/wdpro/opp/dine/mvvm/product/model/ProductDisplayRecyclerModel;)V", "Lcom/disney/wdpro/opp/dine/ui/widget/AspectRatioImageView;", "productImageView", "Lcom/disney/wdpro/opp/dine/ui/widget/AspectRatioImageView;", "getProductImageView", "()Lcom/disney/wdpro/opp/dine/ui/widget/AspectRatioImageView;", "Landroid/view/View;", "separatorAfterImageView", "Landroid/view/View;", "getSeparatorAfterImageView", "()Landroid/view/View;", "Landroid/widget/LinearLayout;", "productPriceFrame", "Landroid/widget/LinearLayout;", "getProductPriceFrame", "()Landroid/widget/LinearLayout;", "Landroid/widget/TextView;", "productDollarsTextView", "Landroid/widget/TextView;", "productCentsTextView", "Lcom/disney/wdpro/support/views/ExpandableFlowLayout;", "titleFlowLayout", "Lcom/disney/wdpro/support/views/ExpandableFlowLayout;", "getTitleFlowLayout", "()Lcom/disney/wdpro/support/views/ExpandableFlowLayout;", "productDescriptionTextView", "getProductDescriptionTextView", "()Landroid/widget/TextView;", "productNameSubtitleTextView", "getProductNameSubtitleTextView", "containerNameSubtitle", "getContainerNameSubtitle", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nProductDisplayDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProductDisplayDA.kt\ncom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductDisplayDA$ProductDisplayViewHolder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,198:1\n739#2,9:199\n1869#2,2:210\n37#3,2:208\n*S KotlinDebug\n*F\n+ 1 ProductDisplayDA.kt\ncom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductDisplayDA$ProductDisplayViewHolder\n*L\n150#1:199,9\n173#1:210,2\n150#1:208,2\n*E\n"})
    public final class ProductDisplayViewHolder extends RecyclerView.g0 {

        @NotNull
        private final LinearLayout containerNameSubtitle;

        @NotNull
        private final TextView productCentsTextView;

        @NotNull
        private final TextView productDescriptionTextView;

        @NotNull
        private final TextView productDollarsTextView;

        @NotNull
        private final AspectRatioImageView productImageView;

        @NotNull
        private final TextView productNameSubtitleTextView;

        @NotNull
        private final LinearLayout productPriceFrame;

        @NotNull
        private final View separatorAfterImageView;
        final /* synthetic */ ProductDisplayDA this$0;

        @NotNull
        private final ExpandableFlowLayout titleFlowLayout;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProductDisplayViewHolder(@NotNull ProductDisplayDA productDisplayDA, MobileOrderProductDisplayLayoutBinding mobileOrderProductDisplayLayoutBinding) {
            super(mobileOrderProductDisplayLayoutBinding.getRoot());
            Intrinsics.checkNotNullParameter(mobileOrderProductDisplayLayoutBinding, "binding");
            this.this$0 = productDisplayDA;
            AspectRatioImageView aspectRatioImageView = mobileOrderProductDisplayLayoutBinding.imageProduct;
            Intrinsics.checkNotNullExpressionValue(aspectRatioImageView, "imageProduct");
            this.productImageView = aspectRatioImageView;
            View view = mobileOrderProductDisplayLayoutBinding.graySeparatorAfterImage;
            Intrinsics.checkNotNullExpressionValue(view, "graySeparatorAfterImage");
            this.separatorAfterImageView = view;
            LinearLayout linearLayout = mobileOrderProductDisplayLayoutBinding.frameProductPrice;
            Intrinsics.checkNotNullExpressionValue(linearLayout, "frameProductPrice");
            this.productPriceFrame = linearLayout;
            TextView textView = mobileOrderProductDisplayLayoutBinding.textProductDollars;
            Intrinsics.checkNotNullExpressionValue(textView, "textProductDollars");
            this.productDollarsTextView = textView;
            TextView textView2 = mobileOrderProductDisplayLayoutBinding.textProductCents;
            Intrinsics.checkNotNullExpressionValue(textView2, "textProductCents");
            this.productCentsTextView = textView2;
            ExpandableFlowLayout expandableFlowLayout = mobileOrderProductDisplayLayoutBinding.titleFlowLayout;
            Intrinsics.checkNotNullExpressionValue(expandableFlowLayout, "titleFlowLayout");
            this.titleFlowLayout = expandableFlowLayout;
            TextView textView3 = mobileOrderProductDisplayLayoutBinding.textProductDescription;
            Intrinsics.checkNotNullExpressionValue(textView3, "textProductDescription");
            this.productDescriptionTextView = textView3;
            TextView textView4 = mobileOrderProductDisplayLayoutBinding.textProductSubtitle;
            Intrinsics.checkNotNullExpressionValue(textView4, "textProductSubtitle");
            this.productNameSubtitleTextView = textView4;
            LinearLayout linearLayout2 = mobileOrderProductDisplayLayoutBinding.containerNameSubtitle;
            Intrinsics.checkNotNullExpressionValue(linearLayout2, "containerNameSubtitle");
            this.containerNameSubtitle = linearLayout2;
        }

        private final void addIconDisclaimers(List<OppDisclaimer> disclaimers) {
            Resources resources = ((RecyclerView.g0) this).itemView.getResources();
            if (disclaimers != null) {
                for (OppDisclaimer oppDisclaimer : disclaimers) {
                    ImageView imageView = new ImageView(((RecyclerView.g0) this).itemView.getContext());
                    imageView.setAdjustViewBounds(true);
                    imageView.setLayoutParams(new LinearLayout.LayoutParams(-2, resources.getDimensionPixelSize(R.dimen.opp_dine_product_affiliation_icon_max_size)));
                    imageView.setPadding(0, resources.getDimensionPixelSize(R.dimen.opp_dine_product_affiliation_icon_padding_top), 0, resources.getDimensionPixelSize(R.dimen.opp_dine_product_affiliation_icon_padding_bottom));
                    Picasso.get().load(oppDisclaimer.getMediaUrl()).into(imageView);
                    this.titleFlowLayout.addView(imageView);
                }
            }
        }

        private final void addNameToFlowLayout(String name) {
            List listEmptyList;
            if (name == null) {
                name = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
            }
            List listSplit = new Regex("\\s+").split(name, 0);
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
                TextView textView = new TextView(((RecyclerView.g0) this).itemView.getContext(), null, 0, R.style.sb_S2N);
                textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
                textView.setIncludeFontPadding(false);
                textView.setText(str);
                textView.setTextSize(0, ((RecyclerView.g0) this).itemView.getResources().getDimension(R.dimen.font_size_18));
                textView.setImportantForAccessibility(2);
                textView.setSingleLine(true);
                textView.setEllipsize(null);
                this.titleFlowLayout.addView(textView);
            }
        }

        private final void displayImage(final String imageUrl, final int gifLoopCount) {
            if (imageUrl == null || imageUrl.length() == 0) {
                ViewExtKt.i(this.productImageView);
                ViewExtKt.i(this.separatorAfterImageView);
            } else if (y.g(imageUrl) && gifLoopCount != 0) {
                ViewExtKt.j(this.separatorAfterImageView);
                ViewExtKt.o(this.productImageView, imageUrl, R.drawable.opp_dine_product_img_placeholder, gifLoopCount, (Function0) null, (Function1) null, (Function0) null, 56, (Object) null);
                this.productImageView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.opp.dine.mvvm.product.adapter.e
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ProductDisplayDA.ProductDisplayViewHolder.displayImage$lambda$0(this.a, imageUrl, gifLoopCount, view);
                    }
                });
            } else {
                AspectRatioImageView aspectRatioImageView = this.productImageView;
                View view = this.separatorAfterImageView;
                final ProductDisplayDA productDisplayDA = this.this$0;
                OppDineViewUtils.loadImage(aspectRatioImageView, imageUrl, view, new OppDineViewUtils.LoadImageResultListener() { // from class: com.disney.wdpro.opp.dine.mvvm.product.adapter.ProductDisplayDA$ProductDisplayViewHolder$displayImage$2
                    public void onError(Exception error) {
                        Intrinsics.checkNotNullParameter(error, "error");
                        productDisplayDA.listener.onErrorLoadImage(error);
                    }

                    public void onSuccess() {
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void displayImage$lambda$0(ProductDisplayViewHolder productDisplayViewHolder, String str, int i, View view) {
            ViewExtKt.o(productDisplayViewHolder.productImageView, str, R.drawable.opp_dine_product_img_placeholder, i, (Function0) null, (Function1) null, (Function0) null, 56, (Object) null);
        }

        private final void displayPrice(int priceToDisplay) {
            ProductPriceModel priceInDollarsAndCentsFormat = OppDineUtils.getPriceInDollarsAndCentsFormat(priceToDisplay);
            Intrinsics.checkNotNullExpressionValue(priceInDollarsAndCentsFormat, "getPriceInDollarsAndCentsFormat(...)");
            this.productDollarsTextView.setText(((RecyclerView.g0) this).itemView.getContext().getString(R.string.opp_dine_product_price_dollars_format, Integer.valueOf(priceInDollarsAndCentsFormat.getDollars())));
            this.productCentsTextView.setText(((RecyclerView.g0) this).itemView.getContext().getString(R.string.opp_dine_product_price_cents_format, Integer.valueOf(priceInDollarsAndCentsFormat.getCents())));
        }

        public final void bind(@NotNull ProductDisplayRecyclerModel model) {
            Intrinsics.checkNotNullParameter(model, "model");
            this.titleFlowLayout.removeAllViews();
            displayImage(model.getDetailImageUrl(), model.getGifLoopCount());
            displayPrice(model.getPrice());
            addNameToFlowLayout(model.getName());
            addIconDisclaimers(model.getIconDisclaimers());
            this.productDescriptionTextView.setText(model.getDescription());
            if (model.getSubtitleCustomized() == null) {
                ViewExtKt.i(this.productNameSubtitleTextView);
            } else {
                ViewExtKt.j(this.productNameSubtitleTextView);
                this.productNameSubtitleTextView.setText(model.getSubtitleCustomized());
            }
        }

        @NotNull
        public final LinearLayout getContainerNameSubtitle() {
            return this.containerNameSubtitle;
        }

        @NotNull
        public final TextView getProductDescriptionTextView() {
            return this.productDescriptionTextView;
        }

        @NotNull
        public final AspectRatioImageView getProductImageView() {
            return this.productImageView;
        }

        @NotNull
        public final TextView getProductNameSubtitleTextView() {
            return this.productNameSubtitleTextView;
        }

        @NotNull
        public final LinearLayout getProductPriceFrame() {
            return this.productPriceFrame;
        }

        @NotNull
        public final View getSeparatorAfterImageView() {
            return this.separatorAfterImageView;
        }

        @NotNull
        public final ExpandableFlowLayout getTitleFlowLayout() {
            return this.titleFlowLayout;
        }
    }

    public ProductDisplayDA(@NotNull ActionListener actionListener) {
        Intrinsics.checkNotNullParameter(actionListener, "listener");
        this.listener = actionListener;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public ProductDisplayViewHolder onCreateViewHolder(@Nullable ViewGroup parent) {
        MobileOrderProductDisplayLayoutBinding mobileOrderProductDisplayLayoutBindingInflate = MobileOrderProductDisplayLayoutBinding.inflate(LayoutInflater.from(parent != null ? parent.getContext() : null), parent, false);
        Intrinsics.checkNotNullExpressionValue(mobileOrderProductDisplayLayoutBindingInflate, "inflate(...)");
        return new ProductDisplayViewHolder(this, mobileOrderProductDisplayLayoutBindingInflate);
    }

    public void onBindViewHolder(@NotNull ProductDisplayViewHolder holder, @NotNull ProductDisplayRecyclerModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}

package com.disney.wdpro.opp.dine.mvvm.product.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.databinding.OppDineProductInlineDisclaimerBinding;
import com.disney.wdpro.opp.dine.ui.model.ProductInlineDisclaimerRecyclerModel;
import com.disney.wdpro.opp.dine.ui.util.ViewExtensionKt;
import com.squareup.picasso.Picasso;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u00142\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0015\u0016\u0014B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductInlineDisclaimerDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductInlineDisclaimerDA$ProductInlineDisclaimerViewHolder;", "Lcom/disney/wdpro/opp/dine/ui/model/ProductInlineDisclaimerRecyclerModel;", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductInlineDisclaimerDA$ActionListener;", "listener", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductInlineDisclaimerDA$ActionListener;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductInlineDisclaimerDA$ProductInlineDisclaimerViewHolder;", "holder", "item", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBindViewHolder", "(Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductInlineDisclaimerDA$ProductInlineDisclaimerViewHolder;Lcom/disney/wdpro/opp/dine/ui/model/ProductInlineDisclaimerRecyclerModel;)V", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductInlineDisclaimerDA$ActionListener;", "getListener", "()Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductInlineDisclaimerDA$ActionListener;", "Companion", "ActionListener", "ProductInlineDisclaimerViewHolder", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ProductInlineDisclaimerDA implements com.disney.wdpro.commons.adapter.c<ProductInlineDisclaimerViewHolder, ProductInlineDisclaimerRecyclerModel> {
    public static final int NO_DEFAULT_ICON_ID = -1;
    public static final int VIEW_TYPE = 2106;

    @NotNull
    private final ActionListener listener;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductInlineDisclaimerDA$ActionListener;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onExpand", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "position", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "item", "Lcom/disney/wdpro/opp/dine/ui/model/ProductInlineDisclaimerRecyclerModel;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ActionListener {
        void onExpand(int position, @NotNull ProductInlineDisclaimerRecyclerModel item);
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductInlineDisclaimerDA$ProductInlineDisclaimerViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/opp/dine/databinding/OppDineProductInlineDisclaimerBinding;", "binding", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductInlineDisclaimerDA;Lcom/disney/wdpro/opp/dine/databinding/OppDineProductInlineDisclaimerBinding;)V", "Lcom/disney/wdpro/opp/dine/ui/model/ProductInlineDisclaimerRecyclerModel;", "model", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "bind", "(Lcom/disney/wdpro/opp/dine/ui/model/ProductInlineDisclaimerRecyclerModel;)V", "Landroid/widget/ImageView;", "iconImageView", "Landroid/widget/ImageView;", "Landroid/widget/TextView;", "titleTextView", "Landroid/widget/TextView;", "messageTextView", "linkTextView", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ProductInlineDisclaimerViewHolder extends RecyclerView.g0 {

        @NotNull
        private final ImageView iconImageView;

        @NotNull
        private final TextView linkTextView;

        @NotNull
        private final TextView messageTextView;
        final /* synthetic */ ProductInlineDisclaimerDA this$0;

        @NotNull
        private final TextView titleTextView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProductInlineDisclaimerViewHolder(@NotNull ProductInlineDisclaimerDA productInlineDisclaimerDA, OppDineProductInlineDisclaimerBinding oppDineProductInlineDisclaimerBinding) {
            super(oppDineProductInlineDisclaimerBinding.getRoot());
            Intrinsics.checkNotNullParameter(oppDineProductInlineDisclaimerBinding, "binding");
            this.this$0 = productInlineDisclaimerDA;
            View viewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.icon_image_view);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.iconImageView = (ImageView) viewFindViewById;
            View viewFindViewById2 = ((RecyclerView.g0) this).itemView.findViewById(R.id.title_text_view);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.titleTextView = (TextView) viewFindViewById2;
            View viewFindViewById3 = ((RecyclerView.g0) this).itemView.findViewById(R.id.message_text_view);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.messageTextView = (TextView) viewFindViewById3;
            View viewFindViewById4 = ((RecyclerView.g0) this).itemView.findViewById(R.id.link_text_view);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.linkTextView = (TextView) viewFindViewById4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$1$0(ProductInlineDisclaimerDA productInlineDisclaimerDA, ProductInlineDisclaimerViewHolder productInlineDisclaimerViewHolder, ProductInlineDisclaimerRecyclerModel productInlineDisclaimerRecyclerModel, View view) {
            productInlineDisclaimerDA.getListener().onExpand(productInlineDisclaimerViewHolder.getAdapterPosition(), productInlineDisclaimerRecyclerModel);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void bind(@NotNull final ProductInlineDisclaimerRecyclerModel model) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(model, "model");
            ImageView imageView = this.iconImageView;
            String mediaUrl = model.getMediaUrl();
            if ((mediaUrl == null || mediaUrl.length() == 0) && model.getDefaultIcon() == -1) {
                ViewExtensionKt.setAsGone(imageView);
            } else {
                String mediaUrl2 = model.getMediaUrl();
                if ((mediaUrl2 == null || mediaUrl2.length() == 0) && model.getDefaultIcon() != -1) {
                    imageView.setImageResource(model.getDefaultIcon());
                } else {
                    ImageView imageView2 = this.iconImageView;
                    ViewExtensionKt.setAsVisible(imageView2);
                    Picasso.get().load(model.getMediaUrl()).placeholder(model.getDefaultIcon()).error(model.getDefaultIcon()).into(imageView2);
                }
            }
            ViewExtensionKt.setTextAndChangeVisbility(this.titleTextView, model.getTitle());
            boolean zIsExpanded = model.isExpanded();
            if (zIsExpanded) {
                ViewExtensionKt.setAsGone(this.linkTextView);
                ViewExtensionKt.setTextAndChangeVisbility(this.messageTextView, model.getMessage());
            } else {
                if (zIsExpanded) {
                    throw new NoWhenBranchMatchedException();
                }
                ViewExtensionKt.setAsGone(this.messageTextView);
                TextView textView = this.linkTextView;
                final ProductInlineDisclaimerDA productInlineDisclaimerDA = this.this$0;
                ViewExtensionKt.setAsVisible(textView);
                textView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.opp.dine.mvvm.product.adapter.f
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ProductInlineDisclaimerDA.ProductInlineDisclaimerViewHolder.bind$lambda$1$0(productInlineDisclaimerDA, this, model, view);
                    }
                });
            }
        }
    }

    public ProductInlineDisclaimerDA(@NotNull ActionListener actionListener) {
        Intrinsics.checkNotNullParameter(actionListener, "listener");
        this.listener = actionListener;
    }

    @NotNull
    public final ActionListener getListener() {
        return this.listener;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public ProductInlineDisclaimerViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        OppDineProductInlineDisclaimerBinding oppDineProductInlineDisclaimerBindingInflate = OppDineProductInlineDisclaimerBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(oppDineProductInlineDisclaimerBindingInflate, "inflate(...)");
        return new ProductInlineDisclaimerViewHolder(this, oppDineProductInlineDisclaimerBindingInflate);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onBindViewHolder(@NotNull ProductInlineDisclaimerViewHolder holder, @NotNull ProductInlineDisclaimerRecyclerModel item) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}

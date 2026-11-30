package com.disney.wdpro.opp.dine.mvvm.product.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.databinding.OppDineProductDisclaimerBinding;
import com.disney.wdpro.opp.dine.ui.model.ProductDisclaimerRecyclerModel;
import com.disney.wdpro.opp.dine.ui.util.ViewExtensionKt;
import com.squareup.picasso.Picasso;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u000f2\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0010\u000fB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\r\u001a\u00020\f2\n\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductDisclaimerDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductDisclaimerDA$ProductDisclaimerViewHolder;", "Lcom/disney/wdpro/opp/dine/ui/model/ProductDisclaimerRecyclerModel;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductDisclaimerDA$ProductDisclaimerViewHolder;", "holder", "item", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBindViewHolder", "(Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductDisclaimerDA$ProductDisclaimerViewHolder;Lcom/disney/wdpro/opp/dine/ui/model/ProductDisclaimerRecyclerModel;)V", "Companion", "ProductDisclaimerViewHolder", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ProductDisclaimerDA implements com.disney.wdpro.commons.adapter.c<ProductDisclaimerViewHolder, ProductDisclaimerRecyclerModel> {
    public static final int $stable = 0;
    public static final int VIEW_TYPE = 2105;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductDisclaimerDA$ProductDisclaimerViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/opp/dine/databinding/OppDineProductDisclaimerBinding;", "binding", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductDisclaimerDA;Lcom/disney/wdpro/opp/dine/databinding/OppDineProductDisclaimerBinding;)V", "Lcom/disney/wdpro/opp/dine/ui/model/ProductDisclaimerRecyclerModel;", "model", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "bind", "(Lcom/disney/wdpro/opp/dine/ui/model/ProductDisclaimerRecyclerModel;)V", "Landroid/widget/TextView;", "titleTextView", "Landroid/widget/TextView;", "messageTextView", "Landroid/widget/ImageView;", "icon", "Landroid/widget/ImageView;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ProductDisclaimerViewHolder extends RecyclerView.g0 {

        @NotNull
        private final ImageView icon;

        @NotNull
        private final TextView messageTextView;
        final /* synthetic */ ProductDisclaimerDA this$0;

        @NotNull
        private final TextView titleTextView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProductDisclaimerViewHolder(@NotNull ProductDisclaimerDA productDisclaimerDA, OppDineProductDisclaimerBinding oppDineProductDisclaimerBinding) {
            super(oppDineProductDisclaimerBinding.getRoot());
            Intrinsics.checkNotNullParameter(oppDineProductDisclaimerBinding, "binding");
            this.this$0 = productDisclaimerDA;
            TextView textView = oppDineProductDisclaimerBinding.productDisclaimerTitleTextView;
            Intrinsics.checkNotNullExpressionValue(textView, "productDisclaimerTitleTextView");
            this.titleTextView = textView;
            TextView textView2 = oppDineProductDisclaimerBinding.productDisclaimerMessageTextView;
            Intrinsics.checkNotNullExpressionValue(textView2, "productDisclaimerMessageTextView");
            this.messageTextView = textView2;
            ImageView imageView = oppDineProductDisclaimerBinding.productDisclaimerIcon;
            Intrinsics.checkNotNullExpressionValue(imageView, "productDisclaimerIcon");
            this.icon = imageView;
        }

        public final void bind(@NotNull ProductDisclaimerRecyclerModel model) {
            Intrinsics.checkNotNullParameter(model, "model");
            String title = model.getTitle();
            if (title == null || title.length() == 0) {
                ViewExtensionKt.setAsGone(this.titleTextView);
            } else {
                TextView textView = this.titleTextView;
                ViewExtensionKt.setAsVisible(textView);
                textView.setText(model.getTitle());
            }
            String message = model.getMessage();
            if (message == null || message.length() == 0) {
                ViewExtensionKt.setAsGone(this.messageTextView);
            } else {
                TextView textView2 = this.messageTextView;
                ViewExtensionKt.setAsVisible(textView2);
                textView2.setText(model.getMessage());
            }
            String mediaUrl = model.getMediaUrl();
            if (mediaUrl == null || mediaUrl.length() == 0) {
                ViewExtensionKt.setAsGone(this.icon);
                return;
            }
            ImageView imageView = this.icon;
            ViewExtensionKt.setAsVisible(imageView);
            Picasso.get().load(model.getMediaUrl()).error(R.drawable.opp_inline_disclaimer_generic_icon).into(imageView);
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public ProductDisclaimerViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        OppDineProductDisclaimerBinding oppDineProductDisclaimerBindingInflate = OppDineProductDisclaimerBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(oppDineProductDisclaimerBindingInflate, "inflate(...)");
        return new ProductDisclaimerViewHolder(this, oppDineProductDisclaimerBindingInflate);
    }

    public void onBindViewHolder(@NotNull ProductDisclaimerViewHolder holder, @NotNull ProductDisclaimerRecyclerModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}

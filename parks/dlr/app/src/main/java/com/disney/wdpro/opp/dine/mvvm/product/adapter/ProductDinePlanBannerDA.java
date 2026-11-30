package com.disney.wdpro.opp.dine.mvvm.product.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.opp.dine.databinding.OppDineItemPersistentBannerBinding;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.product.model.ProductDinePlanBannerRecyclerModel;
import com.disney.wdpro.opp.dine.ui.widget.OppBannerView;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u000f2\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0010\u000fB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\b\u001a\u00060\u0002R\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\r\u001a\u00020\f2\n\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductDinePlanBannerDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductDinePlanBannerDA$ProductDinePlanBannerViewHolder;", "Lcom/disney/wdpro/opp/dine/mvvm/product/model/ProductDinePlanBannerRecyclerModel;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductDinePlanBannerDA$ProductDinePlanBannerViewHolder;", "holder", "item", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBindViewHolder", "(Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductDinePlanBannerDA$ProductDinePlanBannerViewHolder;Lcom/disney/wdpro/opp/dine/mvvm/product/model/ProductDinePlanBannerRecyclerModel;)V", "Companion", "ProductDinePlanBannerViewHolder", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ProductDinePlanBannerDA implements com.disney.wdpro.commons.adapter.c<ProductDinePlanBannerViewHolder, ProductDinePlanBannerRecyclerModel> {
    public static final int $stable = 0;
    public static final int VIEW_TYPE = 2108;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductDinePlanBannerDA$ProductDinePlanBannerViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/opp/dine/databinding/OppDineItemPersistentBannerBinding;", "binding", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductDinePlanBannerDA;Lcom/disney/wdpro/opp/dine/databinding/OppDineItemPersistentBannerBinding;)V", "Lcom/disney/wdpro/opp/dine/mvvm/product/model/ProductDinePlanBannerRecyclerModel;", "model", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "bind", "(Lcom/disney/wdpro/opp/dine/mvvm/product/model/ProductDinePlanBannerRecyclerModel;)V", "Lcom/disney/wdpro/opp/dine/ui/widget/OppBannerView;", "dinePlanBannerView", "Lcom/disney/wdpro/opp/dine/ui/widget/OppBannerView;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ProductDinePlanBannerViewHolder extends RecyclerView.g0 {

        @NotNull
        private final OppBannerView dinePlanBannerView;
        final /* synthetic */ ProductDinePlanBannerDA this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProductDinePlanBannerViewHolder(@NotNull ProductDinePlanBannerDA productDinePlanBannerDA, OppDineItemPersistentBannerBinding oppDineItemPersistentBannerBinding) {
            super(oppDineItemPersistentBannerBinding.getRoot());
            Intrinsics.checkNotNullParameter(oppDineItemPersistentBannerBinding, "binding");
            this.this$0 = productDinePlanBannerDA;
            OppBannerView oppBannerView = oppDineItemPersistentBannerBinding.oppDinePlanBanner;
            Intrinsics.checkNotNullExpressionValue(oppBannerView, "oppDinePlanBanner");
            this.dinePlanBannerView = oppBannerView;
        }

        public final void bind(@NotNull ProductDinePlanBannerRecyclerModel model) {
            Intrinsics.checkNotNullParameter(model, "model");
            this.dinePlanBannerView.setIcon(model.getIconRes());
            this.dinePlanBannerView.setMessage(model.getMessageRes());
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public ProductDinePlanBannerViewHolder onCreateViewHolder(@Nullable ViewGroup parent) {
        OppDineItemPersistentBannerBinding oppDineItemPersistentBannerBindingInflate = OppDineItemPersistentBannerBinding.inflate(LayoutInflater.from(parent != null ? parent.getContext() : null), parent, false);
        Intrinsics.checkNotNullExpressionValue(oppDineItemPersistentBannerBindingInflate, "inflate(...)");
        return new ProductDinePlanBannerViewHolder(this, oppDineItemPersistentBannerBindingInflate);
    }

    public void onBindViewHolder(@NotNull ProductDinePlanBannerViewHolder holder, @NotNull ProductDinePlanBannerRecyclerModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}

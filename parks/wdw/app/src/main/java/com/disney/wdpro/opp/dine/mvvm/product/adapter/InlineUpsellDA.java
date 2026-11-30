package com.disney.wdpro.opp.dine.mvvm.product.adapter;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.fnb.commons.views.ViewExtKt;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.ui.model.ProductModifierRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.ProductUpsellRecyclerModel;
import com.disney.wdpro.opp.dine.ui.util.SpannableUtils;
import com.disney.wdpro.opp.dine.util.OppDineViewUtils;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00122\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0013\u0012B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/InlineUpsellDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/InlineUpsellDA$ViewHolder;", "Lcom/disney/wdpro/opp/dine/ui/model/ProductUpsellRecyclerModel;", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductModifierViewHolder$ActionsListener;", "listener", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductModifierViewHolder$ActionsListener;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/InlineUpsellDA$ViewHolder;", "holder", "item", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBindViewHolder", "(Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/InlineUpsellDA$ViewHolder;Lcom/disney/wdpro/opp/dine/ui/model/ProductUpsellRecyclerModel;)V", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductModifierViewHolder$ActionsListener;", "Companion", "ViewHolder", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class InlineUpsellDA implements com.disney.wdpro.commons.adapter.c<ViewHolder, ProductUpsellRecyclerModel> {
    public static final int VIEW_TYPE = 2101;

    @NotNull
    private final ProductModifierViewHolder.ActionsListener listener;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0012\u0010\u0013\u001a\u00020\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u000bH\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/InlineUpsellDA$ViewHolder;", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductModifierViewHolder;", "parent", "Landroid/view/ViewGroup;", "listener", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductModifierViewHolder$ActionsListener;", "<init>", "(Landroid/view/ViewGroup;Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductModifierViewHolder$ActionsListener;)V", "imageView", "Landroid/widget/ImageView;", "titleFormat", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "defaultTypeface", "Landroid/graphics/Typeface;", "subTextTypeface", "bind", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "item", "Lcom/disney/wdpro/opp/dine/ui/model/ProductModifierRecyclerModel;", "displayImage", "imageUrl", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ViewHolder extends ProductModifierViewHolder {
        public static final int $stable = 8;

        @NotNull
        private final Typeface defaultTypeface;

        @NotNull
        private final ImageView imageView;

        @NotNull
        private final Typeface subTextTypeface;

        @NotNull
        private final String titleFormat;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull ViewGroup viewGroup, @Nullable ProductModifierViewHolder.ActionsListener actionsListener) {
            super(viewGroup, R.layout.opp_dine_required_modifier_item, actionsListener);
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            View viewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.inline_upsell_image);
            Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.ImageView");
            this.imageView = (ImageView) viewFindViewById;
            String string = viewGroup.getContext().getString(R.string.opp_dine_product_upsell_format);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.titleFormat = string;
            Context context = ((RecyclerView.g0) this).itemView.getContext();
            Typeface typefaceE = com.disney.wdpro.support.font.a.e(context);
            Intrinsics.checkNotNullExpressionValue(typefaceE, "getTWDCFontLightTypeface(...)");
            this.defaultTypeface = typefaceE;
            Typeface typefaceD = com.disney.wdpro.support.font.a.d(context);
            Intrinsics.checkNotNullExpressionValue(typefaceD, "getTWDCFontHeavyTypeface(...)");
            this.subTextTypeface = typefaceD;
        }

        private final void displayImage(String imageUrl) {
            if (imageUrl == null || StringsKt.isBlank(imageUrl)) {
                ViewExtKt.i(this.imageView);
            } else {
                OppDineViewUtils.loadImage(this.imageView, imageUrl, (View) null);
            }
        }

        @Override // com.disney.wdpro.opp.dine.mvvm.product.adapter.ProductModifierViewHolder
        public void bind(@NotNull ProductModifierRecyclerModel item) {
            Intrinsics.checkNotNullParameter(item, "item");
            super.bind(item);
            ProductUpsellRecyclerModel productUpsellRecyclerModel = (ProductUpsellRecyclerModel) item;
            Context context = ((RecyclerView.g0) this).itemView.getContext();
            String title = item.getTitle();
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(Locale.getDefault(), this.titleFormat, Arrays.copyOf(new Object[]{title}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            getTextTitle().setText(SpannableUtils.applyStyleToSubText(context, str, title, R.style.sb_B2N, R.style.sb_B1N, this.defaultTypeface, this.subTextTypeface), TextView.BufferType.SPANNABLE);
            displayImage(productUpsellRecyclerModel.getImageUrl());
        }
    }

    public InlineUpsellDA(@NotNull ProductModifierViewHolder.ActionsListener actionsListener) {
        Intrinsics.checkNotNullParameter(actionsListener, "listener");
        this.listener = actionsListener;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(parent, this.listener);
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull ProductUpsellRecyclerModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}

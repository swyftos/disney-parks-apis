package com.disney.wdpro.opp.dine.mvvm.product.adapter;

import android.content.Context;
import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.fnb.commons.views.ViewExtKt;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.OppDisclaimer;
import com.disney.wdpro.opp.dine.mvvm.product.model.ProductDisplayRecyclerModel;
import com.disney.wdpro.opp.dine.util.AccessibilityUtil;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\t\u001a\u00020\b2\n\u0010\u0007\u001a\u00060\u0002R\u00020\u0003H\u0002¢\u0006\u0004\b\t\u0010\nJ#\u0010\f\u001a\u00020\b2\n\u0010\u0007\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ#\u0010\u000e\u001a\u00020\b2\n\u0010\u0007\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\rJ!\u0010\u000f\u001a\u00020\b2\n\u0010\u0007\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\rJ!\u0010\u0010\u001a\u00020\b2\n\u0010\u0007\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductDisplayAccessibilityDA;", "Lcom/disney/wdpro/commons/adapter/a;", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductDisplayDA$ProductDisplayViewHolder;", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductDisplayDA;", "Lcom/disney/wdpro/opp/dine/mvvm/product/model/ProductDisplayRecyclerModel;", "<init>", "()V", "holder", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "updateSubtitleAccessibility", "(Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductDisplayDA$ProductDisplayViewHolder;)V", "model", "updateNameAndPriceAccessibility", "(Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductDisplayDA$ProductDisplayViewHolder;Lcom/disney/wdpro/opp/dine/mvvm/product/model/ProductDisplayRecyclerModel;)V", "onBindViewHolderAccessibility", "activateAccessibilityBehaviour", "deactivateAccessibilityBehaviour", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nProductDisplayAccessibilityDA.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProductDisplayAccessibilityDA.kt\ncom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductDisplayAccessibilityDA\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,97:1\n1869#2,2:98\n*S KotlinDebug\n*F\n+ 1 ProductDisplayAccessibilityDA.kt\ncom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductDisplayAccessibilityDA\n*L\n84#1:98,2\n*E\n"})
public final class ProductDisplayAccessibilityDA implements com.disney.wdpro.commons.adapter.a<ProductDisplayDA.ProductDisplayViewHolder, ProductDisplayRecyclerModel> {
    public static final int $stable = 0;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void activateAccessibilityBehaviour$lambda$0(ProductDisplayDA.ProductDisplayViewHolder productDisplayViewHolder) {
        ViewExtKt.i(productDisplayViewHolder.getProductImageView());
        ViewExtKt.i(productDisplayViewHolder.getSeparatorAfterImageView());
    }

    private final void updateNameAndPriceAccessibility(ProductDisplayDA.ProductDisplayViewHolder holder, ProductDisplayRecyclerModel model) {
        Context context = ((RecyclerView.g0) holder).itemView.getContext();
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(context);
        dVar.f(model.getName());
        List<OppDisclaimer> iconDisclaimers = model.getIconDisclaimers();
        if (iconDisclaimers != null) {
            Iterator<T> it = iconDisclaimers.iterator();
            while (it.hasNext()) {
                dVar.m(((OppDisclaimer) it.next()).getTitle());
            }
        }
        holder.getContainerNameSubtitle().setContentDescription(dVar.p());
        holder.getProductPriceFrame().setContentDescription(AccessibilityUtil.appendPriceDescription(context, new com.disney.wdpro.support.accessibility.d(context), model.getPrice()).p());
    }

    private final void updateSubtitleAccessibility(ProductDisplayDA.ProductDisplayViewHolder holder) {
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(((RecyclerView.g0) holder).itemView.getContext());
        dVar.f(holder.getProductNameSubtitleTextView().getText().toString()).k(R.string.opp_dine_accessibility_sub_header_suffix);
        holder.getProductNameSubtitleTextView().setContentDescription(dVar.p());
    }

    public final void activateAccessibilityBehaviour(@NotNull final ProductDisplayDA.ProductDisplayViewHolder holder, @NotNull ProductDisplayRecyclerModel model) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(model, "model");
        holder.getProductDescriptionTextView().setSingleLine(true);
        holder.getProductDescriptionTextView().setEllipsize(TextUtils.TruncateAt.END);
        if (model.getHasImageUrl()) {
            holder.getTitleFlowLayout().post(new Runnable() { // from class: com.disney.wdpro.opp.dine.mvvm.product.adapter.d
                @Override // java.lang.Runnable
                public final void run() {
                    ProductDisplayAccessibilityDA.activateAccessibilityBehaviour$lambda$0(holder);
                }
            });
        }
    }

    public final void deactivateAccessibilityBehaviour(@NotNull ProductDisplayDA.ProductDisplayViewHolder holder, @NotNull ProductDisplayRecyclerModel model) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(model, "model");
        if (model.getHasImageUrl()) {
            ViewExtKt.j(holder.getProductImageView());
            ViewExtKt.j(holder.getSeparatorAfterImageView());
        }
        holder.getProductDescriptionTextView().setSingleLine(false);
        holder.getProductDescriptionTextView().setEllipsize(null);
    }

    public void onBindViewHolderAccessibility(@NotNull ProductDisplayDA.ProductDisplayViewHolder holder, @NotNull ProductDisplayRecyclerModel model) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(model, "model");
        if (com.disney.wdpro.fnb.commons.util.h.e(((RecyclerView.g0) holder).itemView.getContext())) {
            activateAccessibilityBehaviour(holder, model);
        } else {
            deactivateAccessibilityBehaviour(holder, model);
        }
        updateNameAndPriceAccessibility(holder, model);
        updateSubtitleAccessibility(holder);
    }
}

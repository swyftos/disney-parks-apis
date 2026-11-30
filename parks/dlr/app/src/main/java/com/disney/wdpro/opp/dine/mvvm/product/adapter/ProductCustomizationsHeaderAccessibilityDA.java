package com.disney.wdpro.opp.dine.mvvm.product.adapter;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.ui.model.ProductCustomizationsHeaderRecyclerModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductCustomizationsHeaderAccessibilityDA;", "Lcom/disney/wdpro/commons/adapter/a;", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductCustomizationsHeaderDA$ViewHolder;", "Lcom/disney/wdpro/opp/dine/ui/model/ProductCustomizationsHeaderRecyclerModel;", "<init>", "()V", "holder", "model", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBindViewHolderAccessibility", "(Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductCustomizationsHeaderDA$ViewHolder;Lcom/disney/wdpro/opp/dine/ui/model/ProductCustomizationsHeaderRecyclerModel;)V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ProductCustomizationsHeaderAccessibilityDA implements com.disney.wdpro.commons.adapter.a<ProductCustomizationsHeaderDA.ViewHolder, ProductCustomizationsHeaderRecyclerModel> {
    public static final int $stable = 0;

    public void onBindViewHolderAccessibility(@NotNull ProductCustomizationsHeaderDA.ViewHolder holder, @NotNull ProductCustomizationsHeaderRecyclerModel model) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(model, "model");
        View view = ((RecyclerView.g0) holder).itemView;
        Intrinsics.checkNotNullExpressionValue(view, "itemView");
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(view.getContext());
        boolean zIsExpanded = model.isExpanded();
        dVar.a(R.string.opp_dine_product_customizations_header).k(R.string.opp_dine_accessibility_button_suffix).k(zIsExpanded ? R.string.opp_dine_accessibility_open : R.string.opp_dine_accessibility_closed).k(zIsExpanded ? R.string.opp_dine_accessibility_customizations_open_hint : R.string.opp_dine_accessibility_customizations_closed_hint);
        view.setContentDescription(dVar.p());
    }
}

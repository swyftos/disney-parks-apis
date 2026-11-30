package com.disney.wdpro.opp.dine.mvvm.menu.adapter;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.ui.model.MenuCategoryRecyclerModel;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u0016\u0012\n\u0012\b\u0018\u00010\u0002R\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\n\u001a\u00020\t2\f\u0010\u0007\u001a\b\u0018\u00010\u0002R\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuCategoryHeaderAccessibilityDA;", "Lcom/disney/wdpro/commons/adapter/a;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuCategoryHeaderDA$MenuCategoryViewHolder;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuCategoryHeaderDA;", "Lcom/disney/wdpro/opp/dine/ui/model/MenuCategoryRecyclerModel;", "<init>", "()V", "viewHolder", "recyclerModel", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBindViewHolderAccessibility", "(Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuCategoryHeaderDA$MenuCategoryViewHolder;Lcom/disney/wdpro/opp/dine/ui/model/MenuCategoryRecyclerModel;)V", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MenuCategoryHeaderAccessibilityDA implements com.disney.wdpro.commons.adapter.a<MenuCategoryHeaderDA.MenuCategoryViewHolder, MenuCategoryRecyclerModel> {
    public static final int $stable = 0;

    public void onBindViewHolderAccessibility(@Nullable MenuCategoryHeaderDA.MenuCategoryViewHolder viewHolder, @Nullable MenuCategoryRecyclerModel recyclerModel) {
        Resources resources;
        View view;
        String quantityString = null;
        Context context = (viewHolder == null || (view = ((RecyclerView.g0) viewHolder).itemView) == null) ? null : view.getContext();
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(context);
        int noOfProducts = recyclerModel != null ? recyclerModel.getNoOfProducts() : 0;
        String title = recyclerModel != null ? recyclerModel.getTitle() : null;
        if (title == null) {
            title = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        com.disney.wdpro.support.accessibility.d dVarF = dVar.f(title);
        if (context != null && (resources = context.getResources()) != null) {
            quantityString = resources.getQuantityString(R.plurals.opp_dine_accessibility_menu_category_header_items, noOfProducts, Integer.valueOf(noOfProducts));
        }
        dVarF.m(quantityString);
        if (viewHolder != null) {
            viewHolder.setTitleContentDescription(dVar.p());
        }
    }
}

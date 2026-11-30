package com.disney.wdpro.opp.dine.ui.cart.adapter.da;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.opp.dine.ui.model.DinePlanCartItemModifyRecyclerModel;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public class DinePlanCartItemModifyEmptyDA implements com.disney.wdpro.commons.adapter.c<CartItemModifyViewHolder, DinePlanCartItemModifyRecyclerModel> {
    public static final int VIEW_TYPE = 2031;

    class CartItemModifyViewHolder extends RecyclerView.g0 {
        CartItemModifyViewHolder(ViewGroup viewGroup) {
            super(new View(viewGroup.getContext()));
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public void onBindViewHolder(CartItemModifyViewHolder cartItemModifyViewHolder, DinePlanCartItemModifyRecyclerModel dinePlanCartItemModifyRecyclerModel) {
    }

    public CartItemModifyViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new CartItemModifyViewHolder(viewGroup);
    }
}

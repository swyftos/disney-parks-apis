package com.disney.wdpro.opp.dine.ui.cart.adapter.da;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.ui.model.DinePlanCartItemModifyCopyModel;
import com.disney.wdpro.opp.dine.ui.model.DinePlanCartItemModifyRecyclerModel;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public class DinePlanCartItemModifyDA implements com.disney.wdpro.commons.adapter.c<CartItemModifyViewHolder, DinePlanCartItemModifyRecyclerModel> {
    public static final int VIEW_TYPE = 2030;
    private final Listener listener;

    class CartItemModifyViewHolder extends RecyclerView.g0 {
        private final TextView deleteButton;
        private final TextView editButton;
        private boolean wasEditProductClicked;

        CartItemModifyViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.opp_dine_cart_item_modify_view, viewGroup, false));
            this.editButton = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_dine_cart_item_modify_edit);
            this.deleteButton = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_dine_cart_item_modify_delete);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$bind$0(DinePlanCartItemModifyRecyclerModel dinePlanCartItemModifyRecyclerModel, View view) {
            if (DinePlanCartItemModifyDA.this.listener != null) {
                DinePlanCartItemModifyDA.this.listener.onEditProductClicked(dinePlanCartItemModifyRecyclerModel);
                this.wasEditProductClicked = true;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$bind$1(DinePlanCartItemModifyRecyclerModel dinePlanCartItemModifyRecyclerModel, View view) {
            if (DinePlanCartItemModifyDA.this.listener == null || this.wasEditProductClicked) {
                return;
            }
            DinePlanCartItemModifyDA.this.listener.onDeleteProductClicked(dinePlanCartItemModifyRecyclerModel);
            this.wasEditProductClicked = false;
        }

        public void bind(final DinePlanCartItemModifyRecyclerModel dinePlanCartItemModifyRecyclerModel) {
            DinePlanCartItemModifyCopyModel copyModel = dinePlanCartItemModifyRecyclerModel.getCopyModel();
            if (copyModel != null) {
                this.editButton.setText(copyModel.getEditCta());
                this.deleteButton.setText(copyModel.getDeleteCta());
            }
            this.wasEditProductClicked = false;
            this.editButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.opp.dine.ui.cart.adapter.da.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.lambda$bind$0(dinePlanCartItemModifyRecyclerModel, view);
                }
            });
            this.deleteButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.opp.dine.ui.cart.adapter.da.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.lambda$bind$1(dinePlanCartItemModifyRecyclerModel, view);
                }
            });
        }
    }

    public interface Listener {
        void onDeleteProductClicked(DinePlanCartItemModifyRecyclerModel dinePlanCartItemModifyRecyclerModel);

        void onEditProductClicked(DinePlanCartItemModifyRecyclerModel dinePlanCartItemModifyRecyclerModel);
    }

    public DinePlanCartItemModifyDA(Listener listener) {
        this.listener = listener;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public CartItemModifyViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new CartItemModifyViewHolder(viewGroup);
    }

    public void onBindViewHolder(CartItemModifyViewHolder cartItemModifyViewHolder, DinePlanCartItemModifyRecyclerModel dinePlanCartItemModifyRecyclerModel) {
        cartItemModifyViewHolder.bind(dinePlanCartItemModifyRecyclerModel);
    }
}

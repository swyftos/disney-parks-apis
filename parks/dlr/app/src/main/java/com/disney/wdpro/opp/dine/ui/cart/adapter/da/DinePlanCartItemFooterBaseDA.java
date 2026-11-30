package com.disney.wdpro.opp.dine.ui.cart.adapter.da;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.ui.model.CartItemFooterCopyModel;
import com.disney.wdpro.opp.dine.ui.model.CartItemFooterRecyclerModel;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public abstract class DinePlanCartItemFooterBaseDA {
    private final CartItemFooterViewActions footerViewActions;

    public interface CartItemFooterViewActions {
        void onChangeDiningPlanClicked(String str);
    }

    class CartItemFooterViewHolder extends RecyclerView.g0 {
        TextView changeDiningPlanTextView;
        private String currentItemId;
        View itemTotalContainer;
        TextView itemTotalPerEntree;
        TextView primaryText;
        TextView secondaryText;

        CartItemFooterViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(DinePlanCartItemFooterBaseDA.this.getLayoutId().intValue(), viewGroup, false));
            this.changeDiningPlanTextView = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_dine_cart_item_change_dining_plan);
            this.primaryText = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_dine_cart_item_footer_primary_text);
            this.secondaryText = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_dine_cart_item_footer_secondary_text);
            this.itemTotalContainer = ((RecyclerView.g0) this).itemView.findViewById(R.id.item_total_container);
            this.itemTotalPerEntree = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_dine_cart_item_total_per_entree);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$bind$0(View view) {
            if (DinePlanCartItemFooterBaseDA.this.footerViewActions != null) {
                DinePlanCartItemFooterBaseDA.this.footerViewActions.onChangeDiningPlanClicked(this.currentItemId);
            }
        }

        protected void bind(CartItemFooterRecyclerModel cartItemFooterRecyclerModel) {
            CartItemFooterCopyModel cartItemFooterCopyModel = cartItemFooterRecyclerModel.getCartItemFooterCopyModel();
            if (cartItemFooterCopyModel != null) {
                this.changeDiningPlanTextView.setText(cartItemFooterCopyModel.getChangeDiningPlanOptionsCta());
                this.itemTotalPerEntree.setText(cartItemFooterCopyModel.getPerEntreeLabel());
            }
            String id = cartItemFooterRecyclerModel.getId();
            this.currentItemId = id;
            ((RecyclerView.g0) this).itemView.setTag(id);
            this.changeDiningPlanTextView.setVisibility(cartItemFooterRecyclerModel.hasToShowDinePlanOptions() ? 0 : 8);
            this.changeDiningPlanTextView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.opp.dine.ui.cart.adapter.da.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.a.lambda$bind$0(view);
                }
            });
        }

        void setContentDescription(CharSequence charSequence) {
            this.itemTotalContainer.setContentDescription(charSequence);
        }
    }

    DinePlanCartItemFooterBaseDA(CartItemFooterViewActions cartItemFooterViewActions) {
        this.footerViewActions = cartItemFooterViewActions;
    }

    abstract Integer getLayoutId();
}

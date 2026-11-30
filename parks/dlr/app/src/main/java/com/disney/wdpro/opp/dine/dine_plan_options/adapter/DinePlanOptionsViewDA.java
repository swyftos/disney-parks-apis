package com.disney.wdpro.opp.dine.dine_plan_options.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.data.services.order.model.CartEntryCouponUserSelection;
import com.disney.wdpro.opp.dine.dine_plan_options.model.DinePlanOptionWrapper;
import com.disney.wdpro.opp.dine.ui.model.DinePlanOptionsEntitlementRecyclerModel;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class DinePlanOptionsViewDA implements c<DinePlanEntitlementViewHolder, DinePlanOptionsEntitlementRecyclerModel> {
    public static final int VIEW_TYPE = 2900;
    private ActionsListener actionsListener;

    public interface ActionsListener {
        void onOptionSelected(int i, CartEntryCouponUserSelection cartEntryCouponUserSelection, DinePlanOptionsEntitlementRecyclerModel dinePlanOptionsEntitlementRecyclerModel);
    }

    class DinePlanEntitlementViewHolder extends RecyclerView.g0 {
        private TextView dinePlanOptionsTitleTextView;
        private RadioGroup radioGroup;

        DinePlanEntitlementViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.opp_dine_plan_options_layout, viewGroup, false));
            this.radioGroup = (RadioGroup) ((RecyclerView.g0) this).itemView.findViewById(R.id.container_entitlement);
            this.dinePlanOptionsTitleTextView = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.dine_plan_options_title);
        }

        public void bind(final DinePlanOptionsEntitlementRecyclerModel dinePlanOptionsEntitlementRecyclerModel) {
            this.dinePlanOptionsTitleTextView.setText(dinePlanOptionsEntitlementRecyclerModel.getTitle());
            List<DinePlanOptionWrapper> dinePlanOptions = dinePlanOptionsEntitlementRecyclerModel.getDinePlanOptions();
            if (dinePlanOptions == null || dinePlanOptions.isEmpty() || this.radioGroup.getChildCount() > 0) {
                return;
            }
            int i = -1;
            int i2 = 0;
            for (DinePlanOptionWrapper dinePlanOptionWrapper : dinePlanOptions) {
                RadioButton radioButton = (RadioButton) LayoutInflater.from(this.radioGroup.getContext()).inflate(R.layout.opp_dine_plan_options_radio_button, (ViewGroup) this.radioGroup, false);
                final CartEntryCouponUserSelection coupon = dinePlanOptionWrapper.getCoupon();
                radioButton.setText(dinePlanOptionWrapper.getDinePlanOptionText());
                if (coupon.equals(dinePlanOptionsEntitlementRecyclerModel.getSelectedCoupon())) {
                    i = i2;
                }
                i2++;
                radioButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.opp.dine.dine_plan_options.adapter.DinePlanOptionsViewDA.DinePlanEntitlementViewHolder.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        DinePlanOptionsViewDA.this.actionsListener.onOptionSelected(DinePlanEntitlementViewHolder.this.getAdapterPosition(), coupon, dinePlanOptionsEntitlementRecyclerModel);
                    }
                });
                this.radioGroup.addView(radioButton);
            }
            if (i >= 0) {
                final int id = this.radioGroup.getChildAt(i).getId();
                this.radioGroup.post(new Runnable() { // from class: com.disney.wdpro.opp.dine.dine_plan_options.adapter.DinePlanOptionsViewDA.DinePlanEntitlementViewHolder.2
                    @Override // java.lang.Runnable
                    public void run() {
                        DinePlanEntitlementViewHolder.this.radioGroup.check(id);
                    }
                });
            }
        }

        RadioGroup getRadioGroup() {
            return this.radioGroup;
        }
    }

    public DinePlanOptionsViewDA(ActionsListener actionsListener) {
        this.actionsListener = actionsListener;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public DinePlanEntitlementViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new DinePlanEntitlementViewHolder(viewGroup);
    }

    public void onBindViewHolder(DinePlanEntitlementViewHolder dinePlanEntitlementViewHolder, DinePlanOptionsEntitlementRecyclerModel dinePlanOptionsEntitlementRecyclerModel) {
        dinePlanEntitlementViewHolder.bind(dinePlanOptionsEntitlementRecyclerModel);
    }
}

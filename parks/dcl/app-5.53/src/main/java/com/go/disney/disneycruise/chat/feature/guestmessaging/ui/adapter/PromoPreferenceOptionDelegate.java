package com.go.disney.disneycruise.chat.feature.guestmessaging.ui.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.Switch;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.chat.R$id;
import com.go.disney.disneycruise.chat.R$layout;
import com.go.disney.disneycruise.chat.feature.guestmessaging.data.model.PromoPreferenceOption;
import com.go.disney.disneycruise.widget.adapter.Delegate;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class PromoPreferenceOptionDelegate implements Delegate<ViewHolder, PromoPreferenceOption> {
    private OnInteractionListener onInteractionListener;

    public interface OnInteractionListener {
        void onPromoOptionSelected(PromoPreferenceOption promoPreferenceOption);
    }

    public void setOnInteractionListener(OnInteractionListener onInteractionListener) {
        this.onInteractionListener = onInteractionListener;
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        return new ViewHolder(parent);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder holder, PromoPreferenceOption promoPreferenceOption) {
        holder.bind(promoPreferenceOption);
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private Switch switchPromoSelected;
        private TextView textViewPromoDescription;

        public ViewHolder(ViewGroup parent) {
            super(LayoutInflater.from(parent.getContext()).inflate(R$layout.view_promo_preference_option_item, parent, false));
            this.textViewPromoDescription = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.textview_promo_description);
            this.switchPromoSelected = (Switch) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.switch_promo_selected);
        }

        public void bind(final PromoPreferenceOption promoPreferenceOption) {
            this.textViewPromoDescription.setText(promoPreferenceOption.getLabel());
            this.switchPromoSelected.setEnabled(promoPreferenceOption.isEnabled());
            this.switchPromoSelected.setOnCheckedChangeListener(null);
            this.switchPromoSelected.setChecked(promoPreferenceOption.isSelected());
            this.switchPromoSelected.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.go.disney.disneycruise.chat.feature.guestmessaging.ui.adapter.PromoPreferenceOptionDelegate.ViewHolder.1
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                    promoPreferenceOption.setSelected(isChecked);
                    PromoPreferenceOptionDelegate.this.onInteractionListener.onPromoOptionSelected(promoPreferenceOption);
                }
            });
            ((RecyclerView.ViewHolder) this).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.chat.feature.guestmessaging.ui.adapter.PromoPreferenceOptionDelegate.ViewHolder.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (ViewHolder.this.switchPromoSelected.isEnabled()) {
                        ViewHolder.this.switchPromoSelected.toggle();
                    }
                }
            });
        }
    }
}

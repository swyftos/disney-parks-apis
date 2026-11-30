package com.disney.wdpro.opp.dine.review.adapter;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.ui.model.PromoCodesRecyclerModel;
import com.disney.wdpro.opp.dine.ui.widget.OppDineFloatLabelTextField;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public class PromotionsDA implements com.disney.wdpro.commons.adapter.c<PromoCodesViewHolder, PromoCodesRecyclerModel> {
    public static final int VIEW_TYPE = 4000;
    private ActionListener actions;

    public interface ActionListener {
        void onPromoCodeEntered(String str);
    }

    class PromoCodesViewHolder extends RecyclerView.g0 implements OppDineFloatLabelTextField.InputFieldActions {
        private final TextView header;
        private final TextView inLineErrorTextView;
        private final OppDineFloatLabelTextField textField;

        public PromoCodesViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.opp_dine_review_promo_codes, viewGroup, false));
            OppDineFloatLabelTextField oppDineFloatLabelTextFieldFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.promo_code_input);
            this.textField = oppDineFloatLabelTextFieldFindViewById;
            this.inLineErrorTextView = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.stack_error_message);
            this.header = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.opp_dine_review_promo_codes_title_text_view);
            oppDineFloatLabelTextFieldFindViewById.setListener(this);
            oppDineFloatLabelTextFieldFindViewById.setIsNotValidShownOnFocus(true);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void bind(PromoCodesRecyclerModel promoCodesRecyclerModel) {
            String promoCode;
            shouldEnableTextField(promoCodesRecyclerModel.isEnabled());
            if (promoCodesRecyclerModel.isUsePromoCodeForDisplayAndReset() && (promoCode = promoCodesRecyclerModel.getPromoCode()) != null) {
                this.textField.setText(promoCode);
            }
            this.header.setText(promoCodesRecyclerModel.getSectionTitle());
            this.textField.setHint(promoCodesRecyclerModel.getInputHint());
            this.textField.setLabel(promoCodesRecyclerModel.getInputHint());
            this.textField.setInvalidCodeErrorMessage(promoCodesRecyclerModel.getInvalidCode());
            this.inLineErrorTextView.setText(promoCodesRecyclerModel.getErrorCode());
            int errorType = promoCodesRecyclerModel.getErrorType();
            if (errorType == 0) {
                if (TextUtils.isEmpty(this.textField.getText())) {
                    return;
                }
                this.textField.showNotValid(true);
                this.inLineErrorTextView.setVisibility(8);
                return;
            }
            if (errorType == 1) {
                this.inLineErrorTextView.setText(promoCodesRecyclerModel.getErrorCode());
                this.inLineErrorTextView.setVisibility(0);
            } else if (errorType != 2) {
                this.inLineErrorTextView.setVisibility(8);
            } else {
                this.inLineErrorTextView.setText(promoCodesRecyclerModel.getNonEligibleCode());
                this.inLineErrorTextView.setVisibility(0);
            }
        }

        private void shouldEnableTextField(boolean z) {
            this.textField.setEnabled(z);
            this.textField.setFocusable(z);
        }

        public void onTextEntered(String str) {
            if (PromotionsDA.this.actions != null) {
                PromotionsDA.this.actions.onPromoCodeEntered(str);
            }
        }
    }

    public PromotionsDA(ActionListener actionListener) {
        this.actions = actionListener;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public PromoCodesViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        return new PromoCodesViewHolder(viewGroup);
    }

    public void onBindViewHolder(PromoCodesViewHolder promoCodesViewHolder, PromoCodesRecyclerModel promoCodesRecyclerModel) {
        promoCodesViewHolder.bind(promoCodesRecyclerModel);
    }
}

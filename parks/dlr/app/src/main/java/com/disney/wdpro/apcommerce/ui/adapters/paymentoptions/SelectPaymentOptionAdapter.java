package com.disney.wdpro.apcommerce.ui.adapters.paymentoptions;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.apcommerce.PassesResourceConstants;
import com.disney.wdpro.apcommerce.R;
import com.disney.wdpro.apcommerce.analytics.AnalyticsCommerceFlow;
import com.disney.wdpro.apcommerce.ui.adapters.paymentoptions.SelectPaymentOptionAdapter.PaymentOptionViewHolder;
import com.disney.wdpro.apcommerce.ui.managers.PassesResourceManager;
import com.disney.wdpro.apcommerce.ui.model.MultiplePaymentOption;
import com.disney.wdpro.apcommerce.util.PriceUtils;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.support.accessibility.DisneyCheckBox;
import com.disney.wdpro.support.accessibility.d;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class SelectPaymentOptionAdapter<VH extends PaymentOptionViewHolder, T extends MultiplePaymentOption> implements com.disney.wdpro.commons.adapter.c<VH, T> {
    private static final String APR = "APR";
    private static final String APR_FOR_ACCESSIBILITY = "Annual Percentage Rate";
    private String PAY_MONTHLY_DESCRIPTION;
    private final AnalyticsCommerceFlow analyticsCommerceFlow;
    private int layoutId;
    private PaymentOptionListener listener;
    private final PassesResourceManager passesResourceManager;

    public interface PaymentOptionListener {
        void onPayFullSelected(MultiplePaymentOption multiplePaymentOption);

        void onPayMonthlySelected(MultiplePaymentOption multiplePaymentOption, boolean z);

        void onResidentCheckboxStateChange(boolean z, MultiplePaymentOption multiplePaymentOption);
    }

    public class PaymentOptionViewHolder extends RecyclerView.g0 {
        MultiplePaymentOption boundItem;
        TextView downPaymentTextView;
        View fullPaymentOptionLayout;
        TextView fullPriceTextView;
        View monthPaymentDownPaymentLayout;
        View monthPaymentOptionLayout;
        TextView monthlyInterestTextView;
        TextView monthlyPriceTextView;
        TextView payFullLongDescription;
        RadioButton payFullRadioButton;
        TextView payMonthLongDescription;
        RadioButton payMonthlyRadioButton;
        DisneyCheckBox residentCheckbox;
        TextView sectionTitle;

        public PaymentOptionViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(SelectPaymentOptionAdapter.this.layoutId, viewGroup, false));
            this.monthPaymentOptionLayout = ((RecyclerView.g0) this).itemView.findViewById(R.id.layout_month_select_payment);
            this.fullPaymentOptionLayout = ((RecyclerView.g0) this).itemView.findViewById(R.id.layout_pay_full);
            this.monthPaymentDownPaymentLayout = ((RecyclerView.g0) this).itemView.findViewById(R.id.layout_down_payment);
            this.payFullLongDescription = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.textview_full_long_description);
            this.payMonthLongDescription = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.textview_month_long_description);
            this.residentCheckbox = ((RecyclerView.g0) this).itemView.findViewById(R.id.checkbox_adult_and_resident);
            this.payFullRadioButton = (RadioButton) ((RecyclerView.g0) this).itemView.findViewById(R.id.radiobutton_annual_payment);
            this.payMonthlyRadioButton = (RadioButton) ((RecyclerView.g0) this).itemView.findViewById(R.id.radiobutton_month_payment);
            this.monthlyPriceTextView = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.textview_month_price);
            this.fullPriceTextView = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.textview_annual_price);
            this.monthlyInterestTextView = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.textview_monthly_interest);
            this.downPaymentTextView = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.textview_down_payment);
            this.sectionTitle = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.section_title);
            initListeners();
        }

        private void initListeners() {
            this.payMonthlyRadioButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.apcommerce.ui.adapters.paymentoptions.SelectPaymentOptionAdapter.PaymentOptionViewHolder.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    PaymentOptionViewHolder.this.handleOptionChange(false);
                }
            });
            this.monthPaymentOptionLayout.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.apcommerce.ui.adapters.paymentoptions.SelectPaymentOptionAdapter.PaymentOptionViewHolder.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    PaymentOptionViewHolder.this.handleOptionChange(false);
                }
            });
            this.payFullRadioButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.apcommerce.ui.adapters.paymentoptions.SelectPaymentOptionAdapter.PaymentOptionViewHolder.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    PaymentOptionViewHolder.this.handleOptionChange(true);
                }
            });
            this.fullPaymentOptionLayout.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.apcommerce.ui.adapters.paymentoptions.SelectPaymentOptionAdapter.PaymentOptionViewHolder.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    PaymentOptionViewHolder.this.handleOptionChange(true);
                }
            });
        }

        public void handleOptionChange(boolean z) {
            handlePaymentDescriptionVisibility(z);
            if (SelectPaymentOptionAdapter.this.listener != null && this.boundItem != null) {
                if (z) {
                    SelectPaymentOptionAdapter.this.listener.onPayFullSelected(this.boundItem);
                } else {
                    SelectPaymentOptionAdapter.this.listener.onPayMonthlySelected(this.boundItem, this.residentCheckbox.f());
                }
            }
            setMonthlyContentDescription();
            setFullContentDescription();
        }

        public void handlePaymentDescriptionVisibility(boolean z) {
            this.payFullRadioButton.setChecked(z);
            this.payMonthlyRadioButton.setChecked(!z);
            this.payMonthLongDescription.setVisibility(!z ? 0 : 8);
            this.payFullLongDescription.setVisibility(z ? 0 : 8);
            this.residentCheckbox.setVisibility(z ? 8 : 0);
        }

        public void setFullContentDescription() {
            d dVar = new d(((RecyclerView.g0) this).itemView.getContext());
            if (this.payFullRadioButton.isChecked()) {
                dVar.k(R.string.ap_annual_payment_option).f(this.payFullLongDescription.getText().toString()).m(this.fullPriceTextView.getText().toString()).k(R.string.ap_radio_button).k(R.string.accessibility_selected).k(R.string.ap_radio_button_annual_2_of_2_accessibility);
            } else {
                dVar.k(R.string.ap_annual_payment_option).m(this.fullPriceTextView.getText().toString()).k(R.string.ap_radio_button).k(R.string.accessibility_unselected).k(R.string.ap_radio_button_annual_2_of_2_accessibility);
            }
            this.fullPaymentOptionLayout.setContentDescription(dVar.n());
        }

        public void setMonthlyContentDescription() {
            d dVar = new d(((RecyclerView.g0) this).itemView.getContext());
            if (this.payMonthlyRadioButton.isChecked()) {
                dVar.k(R.string.ap_month_payment_option).m(this.monthlyPriceTextView.getText().toString()).a(R.string.ap_per_month).m(this.monthlyInterestTextView.getText().toString().replace(SelectPaymentOptionAdapter.APR, SelectPaymentOptionAdapter.APR_FOR_ACCESSIBILITY));
                if (this.monthPaymentDownPaymentLayout.getVisibility() == 0) {
                    dVar.m(this.downPaymentTextView.getContentDescription() != null ? this.downPaymentTextView.getContentDescription().toString() : this.downPaymentTextView.getText().toString()).a(R.string.ap_down_payment_description);
                }
                dVar.m(SelectPaymentOptionAdapter.this.PAY_MONTHLY_DESCRIPTION).k(R.string.ap_radio_button).k(R.string.ap_radio_button_per_month_1_of_2_accessibility).k(R.string.accessibility_selected);
            } else {
                dVar.k(R.string.ap_month_payment_option).m(this.monthlyPriceTextView.getText().toString()).a(R.string.ap_per_month).m(this.monthlyInterestTextView.getText().toString().replace(SelectPaymentOptionAdapter.APR, SelectPaymentOptionAdapter.APR_FOR_ACCESSIBILITY));
                if (this.monthPaymentDownPaymentLayout.getVisibility() == 0) {
                    dVar.m(this.downPaymentTextView.getContentDescription() != null ? this.downPaymentTextView.getContentDescription().toString() : this.downPaymentTextView.getText().toString()).a(R.string.ap_down_payment_description);
                }
                dVar.k(R.string.ap_radio_button).k(R.string.accessibility_unselected).k(R.string.ap_radio_button_per_month_1_of_2_accessibility);
            }
            this.monthPaymentOptionLayout.setContentDescription(dVar.n());
        }

        public void setPrice(String str, TextView textView) {
            PriceUtils.setPriceSpannable(SelectPaymentOptionAdapter.this.passesResourceManager.getBrick(PassesResourceConstants.BrickConstants.CURRENCY) + str, textView);
        }
    }

    public SelectPaymentOptionAdapter(int i, PaymentOptionListener paymentOptionListener, PassesResourceManager passesResourceManager, AnalyticsCommerceFlow analyticsCommerceFlow) {
        this.layoutId = i;
        this.listener = paymentOptionListener;
        this.passesResourceManager = passesResourceManager;
        this.analyticsCommerceFlow = analyticsCommerceFlow;
    }

    private String getPassDetailsString(String str) {
        return this.analyticsCommerceFlow == AnalyticsCommerceFlow.AP_RENEW ? this.passesResourceManager.getRenewalsPassDetails(str) : this.passesResourceManager.getSalesPassDetails(str);
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public VH onCreateViewHolder(ViewGroup viewGroup) {
        return (VH) new PaymentOptionViewHolder(viewGroup);
    }

    public void onBindViewHolder(final VH vh, T t) {
        vh.boundItem = t;
        Context context = ((RecyclerView.g0) vh).itemView.getContext();
        vh.payFullRadioButton.setChecked(!t.isPayMonthly());
        vh.payMonthlyRadioButton.setChecked(t.isPayMonthly());
        vh.setPrice(t.getSubtotalPrice(), vh.fullPriceTextView);
        AnalyticsCommerceFlow analyticsCommerceFlow = AnalyticsCommerceFlow.AP_UPGRADE;
        String passDetailsString = getPassDetailsString("monthlyPaymentPerMonth");
        PriceUtils.setPriceWithTemplateAndStyledSuffix(passDetailsString, t.getPricePerMonth(), vh.monthlyPriceTextView, passDetailsString.substring(passDetailsString.indexOf("[price]") + 7), R.style.TWDCFont_Light_C2_D, "[price]");
        if (t.getShouldShowDownPayment()) {
            vh.monthPaymentDownPaymentLayout.setVisibility(0);
            PriceUtils.setPriceWithTemplate(getPassDetailsString("monthlyDownPayment"), t.getDownPayment(), vh.downPaymentTextView, "[price]");
        }
        vh.residentCheckbox.setOnCheckedChangeListener((CompoundButton.OnCheckedChangeListener) null);
        vh.residentCheckbox.setChecked(t.isAcceptTermsSelected());
        vh.residentCheckbox.setText(context.getString(t.getIsAdultAndResidentText()));
        this.PAY_MONTHLY_DESCRIPTION = getPassDetailsString("disclaimerMonthly");
        if (this.passesResourceManager != null) {
            vh.sectionTitle.setText(getPassDetailsString("titlePaymentType"));
            vh.payMonthLongDescription.setText(this.PAY_MONTHLY_DESCRIPTION);
            vh.payFullLongDescription.setText(getPassDetailsString("disclaimerFull"));
            vh.payMonthlyRadioButton.setText(getPassDetailsString("monthlyPayment"));
            vh.payFullRadioButton.setText(getPassDetailsString("fullPayment"));
            vh.residentCheckbox.setText(getPassDetailsString("residentCheckbox"));
            vh.monthlyInterestTextView.setText(getPassDetailsString("monthlyPaymentAPR"));
        }
        vh.residentCheckbox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.disney.wdpro.apcommerce.ui.adapters.paymentoptions.SelectPaymentOptionAdapter.1
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                if (SelectPaymentOptionAdapter.this.listener == null || vh.boundItem == null) {
                    return;
                }
                SelectPaymentOptionAdapter.this.listener.onResidentCheckboxStateChange(z, vh.boundItem);
            }
        });
        vh.setMonthlyContentDescription();
        vh.setFullContentDescription();
        vh.handlePaymentDescriptionVisibility(!t.isPayMonthly());
    }
}

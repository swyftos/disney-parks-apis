package com.disney.wdpro.hybrid_framework.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.hybrid_framework.R;
import com.disney.wdpro.payment_ui_lib.views.PaymentMethodRadioGroup;
import com.disney.wdpro.payment_ui_lib.views.PaymentMethodToggleButton;
import com.disney.wdpro.support.views.AvenirTextView;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FragmentPaymentPopupBinding implements ViewBinding {
    public final Button btnPurchase;
    public final ImageView icBackButton;
    public final CheckBox installmentTermsAndConditionsCheckBox;
    public final LinearLayout layoutChoosePayment;
    public final RelativeLayout layoutPopUp;
    public final LinearLayoutCompat llPay;
    public final CheckBox onetimePaymentTermsAndConditionsCheckBox;
    public final PaymentMethodToggleButton paymentMethodToggleBtn;
    public final MaterialTextView paymentReminder;
    public final LinearLayout progressLoaderBlocking;
    public final PaymentMethodRadioGroup radioGroupInstallmentPaymentMethod;
    public final PaymentMethodRadioGroup radioGroupOneTimePaymentMethod;
    public final RelativeLayout rlTitle;
    private final RelativeLayout rootView;
    public final AvenirTextView termsAndConditionsErrorText;
    public final LinearLayout termsAndConditionsLayout;
    public final AvenirTextView termsAndConditionsText;
    public final LinearLayout thirdPartySiteRedirectionNotificationLl;
    public final AvenirTextView thirdPartySiteRedirectionNotificationTv;
    public final MaterialTextView ticketSalesTotalPaymentDuePrice;

    private FragmentPaymentPopupBinding(RelativeLayout relativeLayout, Button button, ImageView imageView, CheckBox checkBox, LinearLayout linearLayout, RelativeLayout relativeLayout2, LinearLayoutCompat linearLayoutCompat, CheckBox checkBox2, PaymentMethodToggleButton paymentMethodToggleButton, MaterialTextView materialTextView, LinearLayout linearLayout2, PaymentMethodRadioGroup paymentMethodRadioGroup, PaymentMethodRadioGroup paymentMethodRadioGroup2, RelativeLayout relativeLayout3, AvenirTextView avenirTextView, LinearLayout linearLayout3, AvenirTextView avenirTextView2, LinearLayout linearLayout4, AvenirTextView avenirTextView3, MaterialTextView materialTextView2) {
        this.rootView = relativeLayout;
        this.btnPurchase = button;
        this.icBackButton = imageView;
        this.installmentTermsAndConditionsCheckBox = checkBox;
        this.layoutChoosePayment = linearLayout;
        this.layoutPopUp = relativeLayout2;
        this.llPay = linearLayoutCompat;
        this.onetimePaymentTermsAndConditionsCheckBox = checkBox2;
        this.paymentMethodToggleBtn = paymentMethodToggleButton;
        this.paymentReminder = materialTextView;
        this.progressLoaderBlocking = linearLayout2;
        this.radioGroupInstallmentPaymentMethod = paymentMethodRadioGroup;
        this.radioGroupOneTimePaymentMethod = paymentMethodRadioGroup2;
        this.rlTitle = relativeLayout3;
        this.termsAndConditionsErrorText = avenirTextView;
        this.termsAndConditionsLayout = linearLayout3;
        this.termsAndConditionsText = avenirTextView2;
        this.thirdPartySiteRedirectionNotificationLl = linearLayout4;
        this.thirdPartySiteRedirectionNotificationTv = avenirTextView3;
        this.ticketSalesTotalPaymentDuePrice = materialTextView2;
    }

    public static FragmentPaymentPopupBinding bind(View view) {
        int i = R.id.btn_purchase;
        Button button = (Button) ViewBindings.findChildViewById(view, i);
        if (button != null) {
            i = R.id.ic_back_button;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView != null) {
                i = R.id.installment_terms_and_conditions_check_box;
                CheckBox checkBox = (CheckBox) ViewBindings.findChildViewById(view, i);
                if (checkBox != null) {
                    i = R.id.layout_choose_payment;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                    if (linearLayout != null) {
                        RelativeLayout relativeLayout = (RelativeLayout) view;
                        i = R.id.ll_pay;
                        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) ViewBindings.findChildViewById(view, i);
                        if (linearLayoutCompat != null) {
                            i = R.id.onetime_payment_terms_and_conditions_check_box;
                            CheckBox checkBox2 = (CheckBox) ViewBindings.findChildViewById(view, i);
                            if (checkBox2 != null) {
                                i = R.id.payment_method_toggle_btn;
                                PaymentMethodToggleButton paymentMethodToggleButton = (PaymentMethodToggleButton) ViewBindings.findChildViewById(view, i);
                                if (paymentMethodToggleButton != null) {
                                    i = R.id.payment_reminder;
                                    MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                    if (materialTextView != null) {
                                        i = R.id.progress_loader_blocking;
                                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                        if (linearLayout2 != null) {
                                            i = R.id.radio_group_installment_payment_method;
                                            PaymentMethodRadioGroup paymentMethodRadioGroup = (PaymentMethodRadioGroup) ViewBindings.findChildViewById(view, i);
                                            if (paymentMethodRadioGroup != null) {
                                                i = R.id.radio_group_one_time_payment_method;
                                                PaymentMethodRadioGroup paymentMethodRadioGroup2 = (PaymentMethodRadioGroup) ViewBindings.findChildViewById(view, i);
                                                if (paymentMethodRadioGroup2 != null) {
                                                    i = R.id.rl_title;
                                                    RelativeLayout relativeLayout2 = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                                                    if (relativeLayout2 != null) {
                                                        i = R.id.terms_and_conditions_error_text;
                                                        AvenirTextView avenirTextView = (AvenirTextView) ViewBindings.findChildViewById(view, i);
                                                        if (avenirTextView != null) {
                                                            i = R.id.termsAndConditionsLayout;
                                                            LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                            if (linearLayout3 != null) {
                                                                i = R.id.terms_and_conditions_text;
                                                                AvenirTextView avenirTextView2 = (AvenirTextView) ViewBindings.findChildViewById(view, i);
                                                                if (avenirTextView2 != null) {
                                                                    i = R.id.third_party_site_redirection_notification_ll;
                                                                    LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                                    if (linearLayout4 != null) {
                                                                        i = R.id.third_party_site_redirection_notification_tv;
                                                                        AvenirTextView avenirTextView3 = (AvenirTextView) ViewBindings.findChildViewById(view, i);
                                                                        if (avenirTextView3 != null) {
                                                                            i = R.id.ticket_sales_total_payment_due_price;
                                                                            MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                                                            if (materialTextView2 != null) {
                                                                                return new FragmentPaymentPopupBinding(relativeLayout, button, imageView, checkBox, linearLayout, relativeLayout, linearLayoutCompat, checkBox2, paymentMethodToggleButton, materialTextView, linearLayout2, paymentMethodRadioGroup, paymentMethodRadioGroup2, relativeLayout2, avenirTextView, linearLayout3, avenirTextView2, linearLayout4, avenirTextView3, materialTextView2);
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentPaymentPopupBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentPaymentPopupBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_payment_popup, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}

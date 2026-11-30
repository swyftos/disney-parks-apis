package com.disney.wdpro.payment_ui_lib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.payment_ui_lib.R;
import com.disney.wdpro.payment_ui_lib.views.ChoosePeriodsPickerTextField;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class PaymentMethodOptionListItemBinding implements ViewBinding {
    public final ChoosePeriodsPickerTextField chooseInstallmentPeriodsText;
    public final MaterialTextView interestsTextview;
    public final View lineBottom;
    public final ImageView paymentIconIv;
    public final MaterialTextView paymentNameTv;
    public final RadioButton paymentRadioBtn;
    public final LinearLayout paymentTypeLl;
    public final MaterialTextView promotionTextview;
    public final MaterialTextView recommendLabelTv;
    public final MaterialTextView reminderTextview;
    private final LinearLayout rootView;
    public final ImageView unionPayMarkIv;

    private PaymentMethodOptionListItemBinding(LinearLayout linearLayout, ChoosePeriodsPickerTextField choosePeriodsPickerTextField, MaterialTextView materialTextView, View view, ImageView imageView, MaterialTextView materialTextView2, RadioButton radioButton, LinearLayout linearLayout2, MaterialTextView materialTextView3, MaterialTextView materialTextView4, MaterialTextView materialTextView5, ImageView imageView2) {
        this.rootView = linearLayout;
        this.chooseInstallmentPeriodsText = choosePeriodsPickerTextField;
        this.interestsTextview = materialTextView;
        this.lineBottom = view;
        this.paymentIconIv = imageView;
        this.paymentNameTv = materialTextView2;
        this.paymentRadioBtn = radioButton;
        this.paymentTypeLl = linearLayout2;
        this.promotionTextview = materialTextView3;
        this.recommendLabelTv = materialTextView4;
        this.reminderTextview = materialTextView5;
        this.unionPayMarkIv = imageView2;
    }

    public static PaymentMethodOptionListItemBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.choose_installment_periods_text;
        ChoosePeriodsPickerTextField choosePeriodsPickerTextField = (ChoosePeriodsPickerTextField) ViewBindings.findChildViewById(view, i);
        if (choosePeriodsPickerTextField != null) {
            i = R.id.interests_textview;
            MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
            if (materialTextView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.line_bottom))) != null) {
                i = R.id.payment_icon_iv;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    i = R.id.payment_name_tv;
                    MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                    if (materialTextView2 != null) {
                        i = R.id.payment_radio_btn;
                        RadioButton radioButton = (RadioButton) ViewBindings.findChildViewById(view, i);
                        if (radioButton != null) {
                            LinearLayout linearLayout = (LinearLayout) view;
                            i = R.id.promotion_textview;
                            MaterialTextView materialTextView3 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                            if (materialTextView3 != null) {
                                i = R.id.recommend_label_tv;
                                MaterialTextView materialTextView4 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                if (materialTextView4 != null) {
                                    i = R.id.reminder_textview;
                                    MaterialTextView materialTextView5 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                    if (materialTextView5 != null) {
                                        i = R.id.union_pay_mark_iv;
                                        ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                                        if (imageView2 != null) {
                                            return new PaymentMethodOptionListItemBinding(linearLayout, choosePeriodsPickerTextField, materialTextView, viewFindChildViewById, imageView, materialTextView2, radioButton, linearLayout, materialTextView3, materialTextView4, materialTextView5, imageView2);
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

    public static PaymentMethodOptionListItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PaymentMethodOptionListItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.payment_method_option_list_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }
}

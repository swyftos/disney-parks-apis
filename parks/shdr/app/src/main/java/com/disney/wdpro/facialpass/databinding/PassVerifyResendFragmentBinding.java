package com.disney.wdpro.facialpass.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facialpass.R;
import com.disney.wdpro.facialpass.ui.views.FacialErrorLabelEditView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class PassVerifyResendFragmentBinding implements ViewBinding {
    public final FacialErrorLabelEditView resendEditView;
    private final LinearLayout rootView;
    public final TextView showPopupButtonText;
    public final TextView submitTextView;
    public final TextView termsAndConditionsContentTextView;
    public final TextView termsAndConditionsTitleTextView;
    public final View titleBar;

    private PassVerifyResendFragmentBinding(LinearLayout linearLayout, FacialErrorLabelEditView facialErrorLabelEditView, TextView textView, TextView textView2, TextView textView3, TextView textView4, View view) {
        this.rootView = linearLayout;
        this.resendEditView = facialErrorLabelEditView;
        this.showPopupButtonText = textView;
        this.submitTextView = textView2;
        this.termsAndConditionsContentTextView = textView3;
        this.termsAndConditionsTitleTextView = textView4;
        this.titleBar = view;
    }

    public static PassVerifyResendFragmentBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.resendEditView;
        FacialErrorLabelEditView facialErrorLabelEditView = (FacialErrorLabelEditView) ViewBindings.findChildViewById(view, i);
        if (facialErrorLabelEditView != null) {
            i = R.id.showPopupButtonText;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.submitTextView;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    i = R.id.termsAndConditionsContentTextView;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView3 != null) {
                        i = R.id.termsAndConditionsTitleTextView;
                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView4 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.titleBar))) != null) {
                            return new PassVerifyResendFragmentBinding((LinearLayout) view, facialErrorLabelEditView, textView, textView2, textView3, textView4, viewFindChildViewById);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static PassVerifyResendFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PassVerifyResendFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.pass_verify_resend_fragment, viewGroup, false);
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

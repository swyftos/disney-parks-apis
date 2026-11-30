package com.disney.wdpro.facialpass.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facialpass.R;
import com.disney.wdpro.facialpass.ui.views.CountdownTextView;
import com.disney.wdpro.facialpass.ui.views.FacialErrorLabelEditView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class PassVerifyFragmentBinding implements ViewBinding {
    public final FacialErrorLabelEditView activateEditView;
    public final FacialErrorLabelEditView annualPassEditView;
    public final CountdownTextView countDownView;
    public final View facialVerifyLine;
    private final RelativeLayout rootView;
    public final LinearLayout submitLayout;
    public final TextView submitTextView;
    public final TextView termsAndConditionsContentTextView;
    public final TextView termsAndConditionsTitleTextView;
    public final ImageView titleBackImageView;
    public final TextView tvPassVerifyTitle;
    public final ImageView verifyBackgroundImageView;

    private PassVerifyFragmentBinding(RelativeLayout relativeLayout, FacialErrorLabelEditView facialErrorLabelEditView, FacialErrorLabelEditView facialErrorLabelEditView2, CountdownTextView countdownTextView, View view, LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, ImageView imageView, TextView textView4, ImageView imageView2) {
        this.rootView = relativeLayout;
        this.activateEditView = facialErrorLabelEditView;
        this.annualPassEditView = facialErrorLabelEditView2;
        this.countDownView = countdownTextView;
        this.facialVerifyLine = view;
        this.submitLayout = linearLayout;
        this.submitTextView = textView;
        this.termsAndConditionsContentTextView = textView2;
        this.termsAndConditionsTitleTextView = textView3;
        this.titleBackImageView = imageView;
        this.tvPassVerifyTitle = textView4;
        this.verifyBackgroundImageView = imageView2;
    }

    public static PassVerifyFragmentBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.activateEditView;
        FacialErrorLabelEditView facialErrorLabelEditView = (FacialErrorLabelEditView) ViewBindings.findChildViewById(view, i);
        if (facialErrorLabelEditView != null) {
            i = R.id.annualPassEditView;
            FacialErrorLabelEditView facialErrorLabelEditView2 = (FacialErrorLabelEditView) ViewBindings.findChildViewById(view, i);
            if (facialErrorLabelEditView2 != null) {
                i = R.id.countDownView;
                CountdownTextView countdownTextView = (CountdownTextView) ViewBindings.findChildViewById(view, i);
                if (countdownTextView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.facialVerifyLine))) != null) {
                    i = R.id.submitLayout;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                    if (linearLayout != null) {
                        i = R.id.submitTextView;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView != null) {
                            i = R.id.termsAndConditionsContentTextView;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView2 != null) {
                                i = R.id.termsAndConditionsTitleTextView;
                                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView3 != null) {
                                    i = R.id.titleBackImageView;
                                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                                    if (imageView != null) {
                                        i = R.id.tvPassVerifyTitle;
                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView4 != null) {
                                            i = R.id.verifyBackgroundImageView;
                                            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                                            if (imageView2 != null) {
                                                return new PassVerifyFragmentBinding((RelativeLayout) view, facialErrorLabelEditView, facialErrorLabelEditView2, countdownTextView, viewFindChildViewById, linearLayout, textView, textView2, textView3, imageView, textView4, imageView2);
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

    public static PassVerifyFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PassVerifyFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.pass_verify_fragment, viewGroup, false);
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

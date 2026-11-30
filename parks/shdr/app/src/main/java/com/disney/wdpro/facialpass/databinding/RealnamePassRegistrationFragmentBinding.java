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
import com.disney.wdpro.facialpass.ui.views.AnnualPassCardView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class RealnamePassRegistrationFragmentBinding implements ViewBinding {
    public final AnnualPassCardView activationCardView;
    public final TextView activationStepTitle;
    public final ImageView annualPassImageview;
    public final ImageView backImageview;
    public final RelativeLayout loaderLayout;
    public final TextView modifyUserNameTextView;
    private final RelativeLayout rootView;
    public final LinearLayout submitLayout;
    public final TextView submitTextView;
    public final TextView uploadSecondContent;
    public final LinearLayout uploadSecondLayout;
    public final TextView uploadSecondTitle;
    public final ImageView uploadSelfPhotoImage;
    public final LinearLayout uploadSelfPhotoLayout;
    public final TextView uploadSelfPhotoText;

    private RealnamePassRegistrationFragmentBinding(RelativeLayout relativeLayout, AnnualPassCardView annualPassCardView, TextView textView, ImageView imageView, ImageView imageView2, RelativeLayout relativeLayout2, TextView textView2, LinearLayout linearLayout, TextView textView3, TextView textView4, LinearLayout linearLayout2, TextView textView5, ImageView imageView3, LinearLayout linearLayout3, TextView textView6) {
        this.rootView = relativeLayout;
        this.activationCardView = annualPassCardView;
        this.activationStepTitle = textView;
        this.annualPassImageview = imageView;
        this.backImageview = imageView2;
        this.loaderLayout = relativeLayout2;
        this.modifyUserNameTextView = textView2;
        this.submitLayout = linearLayout;
        this.submitTextView = textView3;
        this.uploadSecondContent = textView4;
        this.uploadSecondLayout = linearLayout2;
        this.uploadSecondTitle = textView5;
        this.uploadSelfPhotoImage = imageView3;
        this.uploadSelfPhotoLayout = linearLayout3;
        this.uploadSelfPhotoText = textView6;
    }

    public static RealnamePassRegistrationFragmentBinding bind(View view) {
        int i = R.id.activation_card_view;
        AnnualPassCardView annualPassCardView = (AnnualPassCardView) ViewBindings.findChildViewById(view, i);
        if (annualPassCardView != null) {
            i = R.id.activation_step_title;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.annual_pass_imageview;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    i = R.id.back_imageview;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView2 != null) {
                        i = R.id.loader_layout;
                        RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                        if (relativeLayout != null) {
                            i = R.id.modify_user_name_text_view;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView2 != null) {
                                i = R.id.submit_layout;
                                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                if (linearLayout != null) {
                                    i = R.id.submit_text_view;
                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView3 != null) {
                                        i = R.id.upload_second_content;
                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView4 != null) {
                                            i = R.id.upload_second_layout;
                                            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                            if (linearLayout2 != null) {
                                                i = R.id.upload_second_title;
                                                TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                if (textView5 != null) {
                                                    i = R.id.upload_self_photo_image;
                                                    ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                                                    if (imageView3 != null) {
                                                        i = R.id.upload_self_photo_layout;
                                                        LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                        if (linearLayout3 != null) {
                                                            i = R.id.upload_self_photo_text;
                                                            TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                                            if (textView6 != null) {
                                                                return new RealnamePassRegistrationFragmentBinding((RelativeLayout) view, annualPassCardView, textView, imageView, imageView2, relativeLayout, textView2, linearLayout, textView3, textView4, linearLayout2, textView5, imageView3, linearLayout3, textView6);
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

    public static RealnamePassRegistrationFragmentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static RealnamePassRegistrationFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.realname_pass_registration_fragment, viewGroup, false);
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

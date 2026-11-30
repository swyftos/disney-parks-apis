package com.disney.wdpro.facialpass.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facialpass.R;
import com.disney.wdpro.facialpass.ui.views.FacialErrorLabelEditView;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class DialogChangeUserNameBinding implements ViewBinding {
    public final LinearLayoutCompat backgroundView;
    public final AppCompatImageView closeImageview;
    public final RelativeLayout contentLayout;
    public final FacialErrorLabelEditView facialLabelFirstName;
    public final FacialErrorLabelEditView facialLabelLastName;
    public final FrameLayout rootView;
    private final FrameLayout rootView_;
    public final LinearLayout submitLayout;
    public final MaterialTextView submitTextView;
    public final MaterialTextView titleText;

    private DialogChangeUserNameBinding(FrameLayout frameLayout, LinearLayoutCompat linearLayoutCompat, AppCompatImageView appCompatImageView, RelativeLayout relativeLayout, FacialErrorLabelEditView facialErrorLabelEditView, FacialErrorLabelEditView facialErrorLabelEditView2, FrameLayout frameLayout2, LinearLayout linearLayout, MaterialTextView materialTextView, MaterialTextView materialTextView2) {
        this.rootView_ = frameLayout;
        this.backgroundView = linearLayoutCompat;
        this.closeImageview = appCompatImageView;
        this.contentLayout = relativeLayout;
        this.facialLabelFirstName = facialErrorLabelEditView;
        this.facialLabelLastName = facialErrorLabelEditView2;
        this.rootView = frameLayout2;
        this.submitLayout = linearLayout;
        this.submitTextView = materialTextView;
        this.titleText = materialTextView2;
    }

    public static DialogChangeUserNameBinding bind(View view) {
        int i = R.id.background_view;
        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) ViewBindings.findChildViewById(view, i);
        if (linearLayoutCompat != null) {
            i = R.id.close_imageview;
            AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
            if (appCompatImageView != null) {
                i = R.id.content_layout;
                RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                if (relativeLayout != null) {
                    i = R.id.facial_label_first_name;
                    FacialErrorLabelEditView facialErrorLabelEditView = (FacialErrorLabelEditView) ViewBindings.findChildViewById(view, i);
                    if (facialErrorLabelEditView != null) {
                        i = R.id.facial_label_last_name;
                        FacialErrorLabelEditView facialErrorLabelEditView2 = (FacialErrorLabelEditView) ViewBindings.findChildViewById(view, i);
                        if (facialErrorLabelEditView2 != null) {
                            FrameLayout frameLayout = (FrameLayout) view;
                            i = R.id.submit_layout;
                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                            if (linearLayout != null) {
                                i = R.id.submit_text_view;
                                MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                if (materialTextView != null) {
                                    i = R.id.title_text;
                                    MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                    if (materialTextView2 != null) {
                                        return new DialogChangeUserNameBinding(frameLayout, linearLayoutCompat, appCompatImageView, relativeLayout, facialErrorLabelEditView, facialErrorLabelEditView2, frameLayout, linearLayout, materialTextView, materialTextView2);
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

    public static DialogChangeUserNameBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DialogChangeUserNameBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_change_user_name, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView_;
    }
}

package com.disney.wdpro.facialpass.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facialpass.R;
import com.disney.wdpro.facialpass.ui.views.FacialErrorLabelEditView;
import com.disney.wdpro.facialpass.ui.views.FacialErrorSelectItemView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class DialogFacialOptOutBinding implements ViewBinding {
    public final LinearLayoutCompat backgroundView;
    public final ImageView closeImageview;
    public final RelativeLayout contentLayout;
    public final FacialErrorLabelEditView facialLabelView;
    public final FacialErrorSelectItemView facialSelectView;
    public final FrameLayout rootView;
    private final FrameLayout rootView_;
    public final LinearLayout submitLayout;
    public final TextView submitTextView;
    public final AppCompatTextView titleText;

    private DialogFacialOptOutBinding(FrameLayout frameLayout, LinearLayoutCompat linearLayoutCompat, ImageView imageView, RelativeLayout relativeLayout, FacialErrorLabelEditView facialErrorLabelEditView, FacialErrorSelectItemView facialErrorSelectItemView, FrameLayout frameLayout2, LinearLayout linearLayout, TextView textView, AppCompatTextView appCompatTextView) {
        this.rootView_ = frameLayout;
        this.backgroundView = linearLayoutCompat;
        this.closeImageview = imageView;
        this.contentLayout = relativeLayout;
        this.facialLabelView = facialErrorLabelEditView;
        this.facialSelectView = facialErrorSelectItemView;
        this.rootView = frameLayout2;
        this.submitLayout = linearLayout;
        this.submitTextView = textView;
        this.titleText = appCompatTextView;
    }

    public static DialogFacialOptOutBinding bind(View view) {
        int i = R.id.background_view;
        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) ViewBindings.findChildViewById(view, i);
        if (linearLayoutCompat != null) {
            i = R.id.close_imageview;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView != null) {
                i = R.id.content_layout;
                RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                if (relativeLayout != null) {
                    i = R.id.facial_label_view;
                    FacialErrorLabelEditView facialErrorLabelEditView = (FacialErrorLabelEditView) ViewBindings.findChildViewById(view, i);
                    if (facialErrorLabelEditView != null) {
                        i = R.id.facial_select_view;
                        FacialErrorSelectItemView facialErrorSelectItemView = (FacialErrorSelectItemView) ViewBindings.findChildViewById(view, i);
                        if (facialErrorSelectItemView != null) {
                            FrameLayout frameLayout = (FrameLayout) view;
                            i = R.id.submit_layout;
                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                            if (linearLayout != null) {
                                i = R.id.submit_text_view;
                                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView != null) {
                                    i = R.id.title_text;
                                    AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(view, i);
                                    if (appCompatTextView != null) {
                                        return new DialogFacialOptOutBinding(frameLayout, linearLayoutCompat, imageView, relativeLayout, facialErrorLabelEditView, facialErrorSelectItemView, frameLayout, linearLayout, textView, appCompatTextView);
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

    public static DialogFacialOptOutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DialogFacialOptOutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_facial_opt_out, viewGroup, false);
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

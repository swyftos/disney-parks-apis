package com.disney.wdpro.myplanrevamp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.myplanrevamp.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class TemplateFilterLayoutBinding implements ViewBinding {
    public final View backView;
    public final LinearLayout bottomContentLl;
    public final ImageView closeIv;
    public final Button filterComplete;
    public final LinearLayout filterContentLl;
    public final Button filterReset;
    public final ConstraintLayout headerLl;
    public final RecyclerView recyclerView;
    private final ConstraintLayout rootView;
    public final ImageView shadowView;
    public final TextView titleTv;
    public final Guideline topGuideline;

    private TemplateFilterLayoutBinding(ConstraintLayout constraintLayout, View view, LinearLayout linearLayout, ImageView imageView, Button button, LinearLayout linearLayout2, Button button2, ConstraintLayout constraintLayout2, RecyclerView recyclerView, ImageView imageView2, TextView textView, Guideline guideline) {
        this.rootView = constraintLayout;
        this.backView = view;
        this.bottomContentLl = linearLayout;
        this.closeIv = imageView;
        this.filterComplete = button;
        this.filterContentLl = linearLayout2;
        this.filterReset = button2;
        this.headerLl = constraintLayout2;
        this.recyclerView = recyclerView;
        this.shadowView = imageView2;
        this.titleTv = textView;
        this.topGuideline = guideline;
    }

    public static TemplateFilterLayoutBinding bind(View view) {
        int i = R.id.back_view;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, i);
        if (viewFindChildViewById != null) {
            i = R.id.bottom_content_ll;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
            if (linearLayout != null) {
                i = R.id.close_iv;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    i = R.id.filter_complete;
                    Button button = (Button) ViewBindings.findChildViewById(view, i);
                    if (button != null) {
                        i = R.id.filter_content_ll;
                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                        if (linearLayout2 != null) {
                            i = R.id.filter_reset;
                            Button button2 = (Button) ViewBindings.findChildViewById(view, i);
                            if (button2 != null) {
                                i = R.id.header_ll;
                                ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                                if (constraintLayout != null) {
                                    i = R.id.recycler_view;
                                    RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                                    if (recyclerView != null) {
                                        i = R.id.shadow_view;
                                        ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                                        if (imageView2 != null) {
                                            i = R.id.title_tv;
                                            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                            if (textView != null) {
                                                i = R.id.top_guideline;
                                                Guideline guideline = (Guideline) ViewBindings.findChildViewById(view, i);
                                                if (guideline != null) {
                                                    return new TemplateFilterLayoutBinding((ConstraintLayout) view, viewFindChildViewById, linearLayout, imageView, button, linearLayout2, button2, constraintLayout, recyclerView, imageView2, textView, guideline);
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

    public static TemplateFilterLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static TemplateFilterLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.template_filter_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}

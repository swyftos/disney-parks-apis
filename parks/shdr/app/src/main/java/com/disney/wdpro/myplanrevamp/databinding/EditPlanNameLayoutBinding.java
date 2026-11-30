package com.disney.wdpro.myplanrevamp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.myplanrevamp.R;
import com.disney.wdpro.support.views.MulanTextField;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class EditPlanNameLayoutBinding implements ViewBinding {
    public final ImageView closeIv;
    public final LinearLayout contentLl;
    public final ConstraintLayout headerLl;
    public final MulanTextField planNameTf;
    private final ConstraintLayout rootView;
    public final View shadowView;
    public final TextView titleTv;

    private EditPlanNameLayoutBinding(ConstraintLayout constraintLayout, ImageView imageView, LinearLayout linearLayout, ConstraintLayout constraintLayout2, MulanTextField mulanTextField, View view, TextView textView) {
        this.rootView = constraintLayout;
        this.closeIv = imageView;
        this.contentLl = linearLayout;
        this.headerLl = constraintLayout2;
        this.planNameTf = mulanTextField;
        this.shadowView = view;
        this.titleTv = textView;
    }

    public static EditPlanNameLayoutBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.close_iv;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.content_ll;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
            if (linearLayout != null) {
                i = R.id.header_ll;
                ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                if (constraintLayout != null) {
                    i = R.id.plan_name_tf;
                    MulanTextField mulanTextField = (MulanTextField) ViewBindings.findChildViewById(view, i);
                    if (mulanTextField != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.shadow_view))) != null) {
                        i = R.id.title_tv;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView != null) {
                            return new EditPlanNameLayoutBinding((ConstraintLayout) view, imageView, linearLayout, constraintLayout, mulanTextField, viewFindChildViewById, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static EditPlanNameLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EditPlanNameLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.edit_plan_name_layout, viewGroup, false);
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

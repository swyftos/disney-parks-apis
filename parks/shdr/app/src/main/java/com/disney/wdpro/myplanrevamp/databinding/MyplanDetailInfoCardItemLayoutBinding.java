package com.disney.wdpro.myplanrevamp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.myplanrevamp.R;
import com.disney.wdpro.support.views.CustomExpandableTextView;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class MyplanDetailInfoCardItemLayoutBinding implements ViewBinding {
    public final View bottomDividerView;
    public final CustomExpandableTextView contentEtv;
    public final ImageView expandableIv;
    private final LinearLayout rootView;
    public final ConstraintLayout subTitleCl;
    public final MaterialTextView subTitleTv;

    private MyplanDetailInfoCardItemLayoutBinding(LinearLayout linearLayout, View view, CustomExpandableTextView customExpandableTextView, ImageView imageView, ConstraintLayout constraintLayout, MaterialTextView materialTextView) {
        this.rootView = linearLayout;
        this.bottomDividerView = view;
        this.contentEtv = customExpandableTextView;
        this.expandableIv = imageView;
        this.subTitleCl = constraintLayout;
        this.subTitleTv = materialTextView;
    }

    public static MyplanDetailInfoCardItemLayoutBinding bind(View view) {
        int i = R.id.bottom_divider_view;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, i);
        if (viewFindChildViewById != null) {
            i = R.id.content_Etv;
            CustomExpandableTextView customExpandableTextView = (CustomExpandableTextView) ViewBindings.findChildViewById(view, i);
            if (customExpandableTextView != null) {
                i = R.id.expandable_iv;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    i = R.id.sub_title_cl;
                    ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                    if (constraintLayout != null) {
                        i = R.id.sub_title_tv;
                        MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                        if (materialTextView != null) {
                            return new MyplanDetailInfoCardItemLayoutBinding((LinearLayout) view, viewFindChildViewById, customExpandableTextView, imageView, constraintLayout, materialTextView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MyplanDetailInfoCardItemLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MyplanDetailInfoCardItemLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.myplan_detail_info_card_item_layout, viewGroup, false);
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

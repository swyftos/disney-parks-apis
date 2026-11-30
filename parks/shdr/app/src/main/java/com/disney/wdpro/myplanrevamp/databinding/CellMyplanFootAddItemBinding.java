package com.disney.wdpro.myplanrevamp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.myplanrevamp.R;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class CellMyplanFootAddItemBinding implements ViewBinding {
    public final LinearLayout addBtn;
    public final LinearLayout addBtnLl;
    public final ImageView addIv;
    public final MaterialTextView addTv;
    public final TextView closeParkHourTv;
    public final TextView closeParkTv;
    public final CellMyplanListParkhourItemBinding openParkLl;
    private final LinearLayout rootView;

    private CellMyplanFootAddItemBinding(LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, ImageView imageView, MaterialTextView materialTextView, TextView textView, TextView textView2, CellMyplanListParkhourItemBinding cellMyplanListParkhourItemBinding) {
        this.rootView = linearLayout;
        this.addBtn = linearLayout2;
        this.addBtnLl = linearLayout3;
        this.addIv = imageView;
        this.addTv = materialTextView;
        this.closeParkHourTv = textView;
        this.closeParkTv = textView2;
        this.openParkLl = cellMyplanListParkhourItemBinding;
    }

    public static CellMyplanFootAddItemBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.add_btn;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
        if (linearLayout != null) {
            i = R.id.add_btn_ll;
            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
            if (linearLayout2 != null) {
                i = R.id.add_iv;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    i = R.id.add_tv;
                    MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                    if (materialTextView != null) {
                        i = R.id.close_park_hour_tv;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView != null) {
                            i = R.id.close_park_tv;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView2 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.open_park_ll))) != null) {
                                return new CellMyplanFootAddItemBinding((LinearLayout) view, linearLayout, linearLayout2, imageView, materialTextView, textView, textView2, CellMyplanListParkhourItemBinding.bind(viewFindChildViewById));
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CellMyplanFootAddItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CellMyplanFootAddItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.cell_myplan_foot_add_item, viewGroup, false);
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

package com.disney.wdpro.myplanrevamp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.myplanrevamp.R;
import com.disney.wdpro.support.views.SlideRecyclerView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class MyplanListFramentLayoutBinding implements ViewBinding {
    public final TextView hintTv;
    public final TextView openHourTv;
    public final TextView parkTv;
    public final SlideRecyclerView recyclerView;
    private final ConstraintLayout rootView;

    private MyplanListFramentLayoutBinding(ConstraintLayout constraintLayout, TextView textView, TextView textView2, TextView textView3, SlideRecyclerView slideRecyclerView) {
        this.rootView = constraintLayout;
        this.hintTv = textView;
        this.openHourTv = textView2;
        this.parkTv = textView3;
        this.recyclerView = slideRecyclerView;
    }

    public static MyplanListFramentLayoutBinding bind(View view) {
        int i = R.id.hint_tv;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.open_hour_tv;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView2 != null) {
                i = R.id.park_tv;
                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView3 != null) {
                    i = R.id.recyclerView;
                    SlideRecyclerView slideRecyclerView = (SlideRecyclerView) ViewBindings.findChildViewById(view, i);
                    if (slideRecyclerView != null) {
                        return new MyplanListFramentLayoutBinding((ConstraintLayout) view, textView, textView2, textView3, slideRecyclerView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MyplanListFramentLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MyplanListFramentLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.myplan_list_frament_layout, viewGroup, false);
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

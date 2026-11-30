package com.disney.wdpro.facilityui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facilityui.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FinderDetailModuleWaitTimesBinding implements ViewBinding {
    public final TextView detailModuleInfoWaitTimeEnding;
    public final TextView finderDetailWaitTime;
    private final LinearLayout rootView;
    public final TextView txtHeader;

    private FinderDetailModuleWaitTimesBinding(LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3) {
        this.rootView = linearLayout;
        this.detailModuleInfoWaitTimeEnding = textView;
        this.finderDetailWaitTime = textView2;
        this.txtHeader = textView3;
    }

    public static FinderDetailModuleWaitTimesBinding bind(View view) {
        int i = R.id.detail_module_info_wait_time_ending;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.finder_detail_wait_time;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView2 != null) {
                return new FinderDetailModuleWaitTimesBinding((LinearLayout) view, textView, textView2, (TextView) ViewBindings.findChildViewById(view, R.id.txt_header));
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FinderDetailModuleWaitTimesBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FinderDetailModuleWaitTimesBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.finder_detail_module_wait_times, viewGroup, false);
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

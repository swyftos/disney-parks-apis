package com.disney.wdpro.facilityui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facilityui.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class CellFinderBottomMapBinding implements ViewBinding {
    public final Button btnGetDirections;
    public final Button btnOrderFood;
    public final View dividerView;
    public final LinearLayout dpaTag;
    public final CellDefaultImageBinding flPinImage;
    public final View listDivider;
    public final LinearLayout llContent;
    private final LinearLayout rootView;
    public final TextView txtDistance;
    public final TextView txtHeight;
    public final TextView txtLocation;
    public final TextView txtStatus;
    public final TextView txtTitle;
    public final TextView txtWaitTime;
    public final LinearLayout waitTimeLayout;

    private CellFinderBottomMapBinding(LinearLayout linearLayout, Button button, Button button2, View view, LinearLayout linearLayout2, CellDefaultImageBinding cellDefaultImageBinding, View view2, LinearLayout linearLayout3, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, LinearLayout linearLayout4) {
        this.rootView = linearLayout;
        this.btnGetDirections = button;
        this.btnOrderFood = button2;
        this.dividerView = view;
        this.dpaTag = linearLayout2;
        this.flPinImage = cellDefaultImageBinding;
        this.listDivider = view2;
        this.llContent = linearLayout3;
        this.txtDistance = textView;
        this.txtHeight = textView2;
        this.txtLocation = textView3;
        this.txtStatus = textView4;
        this.txtTitle = textView5;
        this.txtWaitTime = textView6;
        this.waitTimeLayout = linearLayout4;
    }

    public static CellFinderBottomMapBinding bind(View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        int i = R.id.btn_get_directions;
        Button button = (Button) ViewBindings.findChildViewById(view, i);
        if (button != null) {
            i = R.id.btn_order_food;
            Button button2 = (Button) ViewBindings.findChildViewById(view, i);
            if (button2 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.divider_view))) != null) {
                i = R.id.dpa_tag;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                if (linearLayout != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.flPinImage))) != null) {
                    CellDefaultImageBinding cellDefaultImageBindingBind = CellDefaultImageBinding.bind(viewFindChildViewById2);
                    i = R.id.list_divider;
                    View viewFindChildViewById3 = ViewBindings.findChildViewById(view, i);
                    if (viewFindChildViewById3 != null) {
                        i = R.id.llContent;
                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                        if (linearLayout2 != null) {
                            i = R.id.txt_distance;
                            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView != null) {
                                i = R.id.txt_height;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView2 != null) {
                                    i = R.id.txt_location;
                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView3 != null) {
                                        i = R.id.txt_status;
                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView4 != null) {
                                            i = R.id.txt_title;
                                            TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                            if (textView5 != null) {
                                                i = R.id.txt_wait_time;
                                                TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                                if (textView6 != null) {
                                                    i = R.id.wait_time_layout;
                                                    LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                    if (linearLayout3 != null) {
                                                        return new CellFinderBottomMapBinding((LinearLayout) view, button, button2, viewFindChildViewById, linearLayout, cellDefaultImageBindingBind, viewFindChildViewById3, linearLayout2, textView, textView2, textView3, textView4, textView5, textView6, linearLayout3);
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

    public static CellFinderBottomMapBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CellFinderBottomMapBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.cell_finder_bottom_map, viewGroup, false);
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

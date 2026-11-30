package com.disney.wdpro.myplanrevamp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.myplanrevamp.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class MyplanDetailOrderCardLayoutBinding implements ViewBinding {
    public final View gradientView;
    public final LinearLayout orderIconLl;
    public final RecyclerView orderRecyclerView;
    private final CardView rootView;
    public final View strokeView;

    private MyplanDetailOrderCardLayoutBinding(CardView cardView, View view, LinearLayout linearLayout, RecyclerView recyclerView, View view2) {
        this.rootView = cardView;
        this.gradientView = view;
        this.orderIconLl = linearLayout;
        this.orderRecyclerView = recyclerView;
        this.strokeView = view2;
    }

    public static MyplanDetailOrderCardLayoutBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.gradient_view;
        View viewFindChildViewById2 = ViewBindings.findChildViewById(view, i);
        if (viewFindChildViewById2 != null) {
            i = R.id.order_icon_ll;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
            if (linearLayout != null) {
                i = R.id.order_recycler_view;
                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                if (recyclerView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.stroke_view))) != null) {
                    return new MyplanDetailOrderCardLayoutBinding((CardView) view, viewFindChildViewById2, linearLayout, recyclerView, viewFindChildViewById);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MyplanDetailOrderCardLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MyplanDetailOrderCardLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.myplan_detail_order_card_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }
}

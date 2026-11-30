package com.disney.wdpro.myplanrevamp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.myplanrevamp.R;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class MyplanDetailInifoCardLayoutBinding implements ViewBinding {
    public final CardView listCardView;
    public final RecyclerView recyclerView;
    private final CardView rootView;
    public final LinearLayout subTipLl;
    public final MaterialTextView timeTipTv;
    public final LinearLayout tipBgLl;
    public final ImageView tipIcon;
    public final MaterialTextView tipTitleTv;

    private MyplanDetailInifoCardLayoutBinding(CardView cardView, CardView cardView2, RecyclerView recyclerView, LinearLayout linearLayout, MaterialTextView materialTextView, LinearLayout linearLayout2, ImageView imageView, MaterialTextView materialTextView2) {
        this.rootView = cardView;
        this.listCardView = cardView2;
        this.recyclerView = recyclerView;
        this.subTipLl = linearLayout;
        this.timeTipTv = materialTextView;
        this.tipBgLl = linearLayout2;
        this.tipIcon = imageView;
        this.tipTitleTv = materialTextView2;
    }

    public static MyplanDetailInifoCardLayoutBinding bind(View view) {
        int i = R.id.list_card_view;
        CardView cardView = (CardView) ViewBindings.findChildViewById(view, i);
        if (cardView != null) {
            i = R.id.recycler_view;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
            if (recyclerView != null) {
                i = R.id.sub_tip_ll;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                if (linearLayout != null) {
                    i = R.id.time_tip_tv;
                    MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                    if (materialTextView != null) {
                        i = R.id.tip_bg_ll;
                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                        if (linearLayout2 != null) {
                            i = R.id.tip_icon;
                            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                            if (imageView != null) {
                                i = R.id.tip_title_tv;
                                MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                if (materialTextView2 != null) {
                                    return new MyplanDetailInifoCardLayoutBinding((CardView) view, cardView, recyclerView, linearLayout, materialTextView, linearLayout2, imageView, materialTextView2);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MyplanDetailInifoCardLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MyplanDetailInifoCardLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.myplan_detail_inifo_card_layout, viewGroup, false);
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

package com.disney.wdpro.smed_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.smed_ui.R;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ItemLuckyHistoryRoundBinding implements ViewBinding {
    public final LinearLayout groupSizeLinearLayout;
    public final MaterialTextView groupSizeTextView;
    public final LinearLayout guestsLinearLayout;
    public final MaterialTextView guestsTextView;
    public final MaterialTextView pastPrizeText;
    public final MaterialTextView rightIcon;
    private final CardView rootView;
    public final RecyclerView thumbnailRecycleView;

    private ItemLuckyHistoryRoundBinding(CardView cardView, LinearLayout linearLayout, MaterialTextView materialTextView, LinearLayout linearLayout2, MaterialTextView materialTextView2, MaterialTextView materialTextView3, MaterialTextView materialTextView4, RecyclerView recyclerView) {
        this.rootView = cardView;
        this.groupSizeLinearLayout = linearLayout;
        this.groupSizeTextView = materialTextView;
        this.guestsLinearLayout = linearLayout2;
        this.guestsTextView = materialTextView2;
        this.pastPrizeText = materialTextView3;
        this.rightIcon = materialTextView4;
        this.thumbnailRecycleView = recyclerView;
    }

    public static ItemLuckyHistoryRoundBinding bind(View view) {
        int i = R.id.group_size_linear_layout;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
        if (linearLayout != null) {
            i = R.id.group_size_text_view;
            MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
            if (materialTextView != null) {
                i = R.id.guests_linear_layout;
                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                if (linearLayout2 != null) {
                    i = R.id.guests_text_view;
                    MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                    if (materialTextView2 != null) {
                        i = R.id.past_prize_text;
                        MaterialTextView materialTextView3 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                        if (materialTextView3 != null) {
                            i = R.id.right_icon;
                            MaterialTextView materialTextView4 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                            if (materialTextView4 != null) {
                                i = R.id.thumbnail_recycle_view;
                                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                                if (recyclerView != null) {
                                    return new ItemLuckyHistoryRoundBinding((CardView) view, linearLayout, materialTextView, linearLayout2, materialTextView2, materialTextView3, materialTextView4, recyclerView);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ItemLuckyHistoryRoundBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemLuckyHistoryRoundBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_lucky_history_round, viewGroup, false);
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

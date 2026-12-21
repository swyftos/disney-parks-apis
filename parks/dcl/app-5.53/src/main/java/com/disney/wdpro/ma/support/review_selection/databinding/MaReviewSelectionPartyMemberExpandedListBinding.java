package com.disney.wdpro.ma.support.review_selection.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.ma.support.review_selection.R$id;
import com.disney.wdpro.ma.support.review_selection.R$layout;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class MaReviewSelectionPartyMemberExpandedListBinding implements ViewBinding {
    public final ConstraintLayout clMaReviewSelectionPartyHeaderContainer;
    public final RecyclerView lvMaReviewSelectionPartyList;
    private final ConstraintLayout rootView;
    public final TextView tvMaReviewSelectionPartyHeaderIcon;
    public final TextView tvMaReviewSelectionPartyHeaderText;

    private MaReviewSelectionPartyMemberExpandedListBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, RecyclerView recyclerView, TextView textView, TextView textView2) {
        this.rootView = constraintLayout;
        this.clMaReviewSelectionPartyHeaderContainer = constraintLayout2;
        this.lvMaReviewSelectionPartyList = recyclerView;
        this.tvMaReviewSelectionPartyHeaderIcon = textView;
        this.tvMaReviewSelectionPartyHeaderText = textView2;
    }

    public static MaReviewSelectionPartyMemberExpandedListBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.ma_review_selection_party_member_expanded_list, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static MaReviewSelectionPartyMemberExpandedListBinding bind(View view) {
        RecyclerView recyclerViewFindChildViewById;
        int i = R$id.cl_ma_review_selection_party_header_container;
        ConstraintLayout constraintLayoutFindChildViewById = ViewBindings.findChildViewById(view, i);
        if (constraintLayoutFindChildViewById != null && (recyclerViewFindChildViewById = ViewBindings.findChildViewById(view, (i = R$id.lv_ma_review_selection_party_list))) != null) {
            i = R$id.tv_ma_review_selection_party_header_icon;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R$id.tv_ma_review_selection_party_header_text;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    return new MaReviewSelectionPartyMemberExpandedListBinding((ConstraintLayout) view, constraintLayoutFindChildViewById, recyclerViewFindChildViewById, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}

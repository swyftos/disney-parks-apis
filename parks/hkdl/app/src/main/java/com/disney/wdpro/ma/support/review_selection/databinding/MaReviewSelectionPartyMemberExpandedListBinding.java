package com.disney.wdpro.ma.support.review_selection.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.support.review_selection.R;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
public final class MaReviewSelectionPartyMemberExpandedListBinding implements a {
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

    public static MaReviewSelectionPartyMemberExpandedListBinding bind(View view) {
        RecyclerView recyclerViewA;
        int i = R.id.cl_ma_review_selection_party_header_container;
        ConstraintLayout constraintLayoutA = b.a(view, i);
        if (constraintLayoutA != null && (recyclerViewA = b.a(view, (i = R.id.lv_ma_review_selection_party_list))) != null) {
            i = R.id.tv_ma_review_selection_party_header_icon;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.tv_ma_review_selection_party_header_text;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    return new MaReviewSelectionPartyMemberExpandedListBinding((ConstraintLayout) view, constraintLayoutA, recyclerViewA, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MaReviewSelectionPartyMemberExpandedListBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MaReviewSelectionPartyMemberExpandedListBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.ma_review_selection_party_member_expanded_list, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}

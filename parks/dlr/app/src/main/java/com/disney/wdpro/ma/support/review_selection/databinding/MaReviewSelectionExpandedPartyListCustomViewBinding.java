package com.disney.wdpro.ma.support.review_selection.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.ma.support.review_selection.R;
import com.disney.wdpro.ma.support.review_selection.adapter.delegates.expanded_party.MAReviewSelectionExpandedPartyListView;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
public final class MaReviewSelectionExpandedPartyListCustomViewBinding implements a {
    public final MAReviewSelectionExpandedPartyListView clMaReviewExpandedPartyList;
    private final MAReviewSelectionExpandedPartyListView rootView;

    private MaReviewSelectionExpandedPartyListCustomViewBinding(MAReviewSelectionExpandedPartyListView mAReviewSelectionExpandedPartyListView, MAReviewSelectionExpandedPartyListView mAReviewSelectionExpandedPartyListView2) {
        this.rootView = mAReviewSelectionExpandedPartyListView;
        this.clMaReviewExpandedPartyList = mAReviewSelectionExpandedPartyListView2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static MaReviewSelectionExpandedPartyListCustomViewBinding bind(View view) {
        if (view == 0) {
            throw new NullPointerException("rootView");
        }
        MAReviewSelectionExpandedPartyListView mAReviewSelectionExpandedPartyListView = (MAReviewSelectionExpandedPartyListView) view;
        return new MaReviewSelectionExpandedPartyListCustomViewBinding(mAReviewSelectionExpandedPartyListView, mAReviewSelectionExpandedPartyListView);
    }

    public static MaReviewSelectionExpandedPartyListCustomViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MaReviewSelectionExpandedPartyListCustomViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.ma_review_selection_expanded_party_list_custom_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public MAReviewSelectionExpandedPartyListView getRoot() {
        return this.rootView;
    }
}

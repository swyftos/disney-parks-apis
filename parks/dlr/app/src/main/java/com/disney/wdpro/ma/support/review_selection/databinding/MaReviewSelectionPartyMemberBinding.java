package com.disney.wdpro.ma.support.review_selection.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.review_selection.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
public final class MaReviewSelectionPartyMemberBinding implements a {
    public final MAAssetView ivMaReviewSelectionPartyMemberIcon;
    private final LinearLayout rootView;
    public final TextView tvMaReviewSelectionPartyMemberName;

    private MaReviewSelectionPartyMemberBinding(LinearLayout linearLayout, MAAssetView mAAssetView, TextView textView) {
        this.rootView = linearLayout;
        this.ivMaReviewSelectionPartyMemberIcon = mAAssetView;
        this.tvMaReviewSelectionPartyMemberName = textView;
    }

    public static MaReviewSelectionPartyMemberBinding bind(View view) {
        int i = R.id.iv_ma_review_selection_party_member_icon;
        MAAssetView mAAssetViewA = b.a(view, i);
        if (mAAssetViewA != null) {
            i = R.id.tv_ma_review_selection_party_member_name;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                return new MaReviewSelectionPartyMemberBinding((LinearLayout) view, mAAssetViewA, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MaReviewSelectionPartyMemberBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MaReviewSelectionPartyMemberBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.ma_review_selection_party_member, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}

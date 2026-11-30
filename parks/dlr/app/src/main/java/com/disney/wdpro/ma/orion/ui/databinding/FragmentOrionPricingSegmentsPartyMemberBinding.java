package com.disney.wdpro.ma.orion.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.google.android.material.card.MaterialCardView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class FragmentOrionPricingSegmentsPartyMemberBinding implements a {
    public final MAAssetView ivAvatar;
    public final MaterialCardView partyMemberCard;
    private final MaterialCardView rootView;
    public final TextView tvName;

    private FragmentOrionPricingSegmentsPartyMemberBinding(MaterialCardView materialCardView, MAAssetView mAAssetView, MaterialCardView materialCardView2, TextView textView) {
        this.rootView = materialCardView;
        this.ivAvatar = mAAssetView;
        this.partyMemberCard = materialCardView2;
        this.tvName = textView;
    }

    public static FragmentOrionPricingSegmentsPartyMemberBinding bind(View view) {
        int i = R.id.iv_avatar;
        MAAssetView mAAssetViewA = b.a(view, i);
        if (mAAssetViewA != null) {
            MaterialCardView materialCardView = (MaterialCardView) view;
            int i2 = R.id.tv_name;
            TextView textView = (TextView) b.a(view, i2);
            if (textView != null) {
                return new FragmentOrionPricingSegmentsPartyMemberBinding(materialCardView, mAAssetViewA, materialCardView, textView);
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentOrionPricingSegmentsPartyMemberBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentOrionPricingSegmentsPartyMemberBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_orion_pricing_segments_party_member, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public MaterialCardView getRoot() {
        return this.rootView;
    }
}

package com.disney.wdpro.ma.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
public final class MaPartyMemberItemViewBinding implements a {
    public final MAAssetView partyMemberIcon;
    public final TextView partyMemberName;
    private final LinearLayout rootView;

    private MaPartyMemberItemViewBinding(LinearLayout linearLayout, MAAssetView mAAssetView, TextView textView) {
        this.rootView = linearLayout;
        this.partyMemberIcon = mAAssetView;
        this.partyMemberName = textView;
    }

    public static MaPartyMemberItemViewBinding bind(View view) {
        int i = R.id.partyMemberIcon;
        MAAssetView mAAssetViewA = b.a(view, i);
        if (mAAssetViewA != null) {
            i = R.id.partyMemberName;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                return new MaPartyMemberItemViewBinding((LinearLayout) view, mAAssetViewA, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MaPartyMemberItemViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MaPartyMemberItemViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.ma_party_member_item_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}

package com.disney.wdpro.ma.detail.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.ma.detail.ui.R;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class PartyMemberBinding implements a {
    public final TextView experiencesInfo;
    public final MAAssetView partyMemberAvatar;
    public final LinearLayout partyMemberContainer;
    public final TextView partyMemberName;
    private final LinearLayout rootView;

    private PartyMemberBinding(LinearLayout linearLayout, TextView textView, MAAssetView mAAssetView, LinearLayout linearLayout2, TextView textView2) {
        this.rootView = linearLayout;
        this.experiencesInfo = textView;
        this.partyMemberAvatar = mAAssetView;
        this.partyMemberContainer = linearLayout2;
        this.partyMemberName = textView2;
    }

    public static PartyMemberBinding bind(View view) {
        MAAssetView mAAssetViewA;
        int i = R.id.experiencesInfo;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null && (mAAssetViewA = b.a(view, (i = R.id.partyMemberAvatar))) != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            i = R.id.partyMemberName;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                return new PartyMemberBinding(linearLayout, textView, mAAssetViewA, linearLayout, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static PartyMemberBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PartyMemberBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.party_member, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}

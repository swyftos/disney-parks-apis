package com.disney.wdpro.ma.support.list_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.ma.support.list_ui.R;
import com.disney.wdpro.ma.ui.views.MAYourPartyView;
import s9.a;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
public final class MaYourPartyItemViewBinding implements a {
    private final MAYourPartyView rootView;
    public final MAYourPartyView yourPartyView;

    private MaYourPartyItemViewBinding(MAYourPartyView mAYourPartyView, MAYourPartyView mAYourPartyView2) {
        this.rootView = mAYourPartyView;
        this.yourPartyView = mAYourPartyView2;
    }

    public static MaYourPartyItemViewBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        MAYourPartyView mAYourPartyView = (MAYourPartyView) view;
        return new MaYourPartyItemViewBinding(mAYourPartyView, mAYourPartyView);
    }

    public static MaYourPartyItemViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MaYourPartyItemViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.ma_your_party_item_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public MAYourPartyView getRoot() {
        return this.rootView;
    }
}

package com.disney.wdpro.ma.detail.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.ma.detail.ui.R;
import com.disney.wdpro.ma.detail.ui.detail.adapter.delegates.party.MADetailsPartyListView;
import s9.a;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class PassDetailsPartyListCustomViewBinding implements a {
    public final MADetailsPartyListView passDetailsPartyList;
    private final MADetailsPartyListView rootView;

    private PassDetailsPartyListCustomViewBinding(MADetailsPartyListView mADetailsPartyListView, MADetailsPartyListView mADetailsPartyListView2) {
        this.rootView = mADetailsPartyListView;
        this.passDetailsPartyList = mADetailsPartyListView2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static PassDetailsPartyListCustomViewBinding bind(View view) {
        if (view == 0) {
            throw new NullPointerException("rootView");
        }
        MADetailsPartyListView mADetailsPartyListView = (MADetailsPartyListView) view;
        return new PassDetailsPartyListCustomViewBinding(mADetailsPartyListView, mADetailsPartyListView);
    }

    public static PassDetailsPartyListCustomViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PassDetailsPartyListCustomViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.pass_details_party_list_custom_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public MADetailsPartyListView getRoot() {
        return this.rootView;
    }
}

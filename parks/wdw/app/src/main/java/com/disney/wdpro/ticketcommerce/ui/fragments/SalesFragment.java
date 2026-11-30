package com.disney.wdpro.ticketcommerce.ui.fragments;

/* JADX INFO: loaded from: classes28.dex */
public abstract class SalesFragment extends com.disney.wdpro.commons.f {
    public abstract String getScreenTitle();

    public void onResume() {
        super.onResume();
        if (getActivity() != null) {
            getActivity().getStackComponent().getToolbar().announceTitleContentDescription();
        }
    }
}

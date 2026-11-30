package com.disney.wdpro.park.fragments;

import android.os.Bundle;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import w00.k6;
import w00.m6;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class l1 extends com.disney.wdpro.commons.f {
    public String getAnalyticsPageName() {
        return "ignore";
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(m6.fragment_privacy_and_legal_detail_view, viewGroup, false);
        try {
            ((TextView) viewInflate.findViewById(k6.txt_detail_content)).setText(Html.fromHtml(getString(getArguments().getInt("contentResourceId", 0))));
            return viewInflate;
        } catch (NullPointerException e) {
            e.getMessage();
            return viewInflate;
        }
    }
}

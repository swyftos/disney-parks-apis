package com.disney.wdpro.park.fragments;

import android.os.Bundle;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.disney.wdpro.park.w6;
import com.disney.wdpro.park.y6;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public class l1 extends com.disney.wdpro.commons.f {
    public static final String CONTENT_EXTRA_KEY = "contentResourceId";

    public String getAnalyticsPageName() {
        return "ignore";
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(y6.fragment_privacy_and_legal_detail_view, viewGroup, false);
        try {
            ((TextView) viewInflate.findViewById(w6.txt_detail_content)).setText(Html.fromHtml(getString(getArguments().getInt(CONTENT_EXTRA_KEY, 0))));
            return viewInflate;
        } catch (NullPointerException e) {
            e.getMessage();
            return viewInflate;
        }
    }
}

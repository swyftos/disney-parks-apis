package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import com.disney.wdpro.dine.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class FragmentDineUiTermsAndConditionsBinding implements a {
    private final RelativeLayout rootView;
    public final WebView wvTermsAndConditions;

    private FragmentDineUiTermsAndConditionsBinding(RelativeLayout relativeLayout, WebView webView) {
        this.rootView = relativeLayout;
        this.wvTermsAndConditions = webView;
    }

    public static FragmentDineUiTermsAndConditionsBinding bind(View view) {
        int i = R.id.wv_terms_and_conditions;
        WebView webView = (WebView) b.a(view, i);
        if (webView != null) {
            return new FragmentDineUiTermsAndConditionsBinding((RelativeLayout) view, webView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentDineUiTermsAndConditionsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentDineUiTermsAndConditionsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_dine_ui_terms_and_conditions, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}

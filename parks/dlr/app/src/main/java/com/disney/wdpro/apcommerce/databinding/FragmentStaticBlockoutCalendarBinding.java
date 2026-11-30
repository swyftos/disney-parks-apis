package com.disney.wdpro.apcommerce.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.disney.wdpro.apcommerce.R;
import com.disney.wdpro.base_sales_ui_lib.views.ProgressLoaderBlocking;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class FragmentStaticBlockoutCalendarBinding implements a {
    public final ProgressLoaderBlocking progressLoaderBlocking;
    private final FrameLayout rootView;
    public final WebView staticBlockoutCalendarWebview;

    private FragmentStaticBlockoutCalendarBinding(FrameLayout frameLayout, ProgressLoaderBlocking progressLoaderBlocking, WebView webView) {
        this.rootView = frameLayout;
        this.progressLoaderBlocking = progressLoaderBlocking;
        this.staticBlockoutCalendarWebview = webView;
    }

    public static FragmentStaticBlockoutCalendarBinding bind(View view) {
        int i = R.id.progress_loader_blocking;
        ProgressLoaderBlocking progressLoaderBlocking = (ProgressLoaderBlocking) b.a(view, i);
        if (progressLoaderBlocking != null) {
            i = R.id.static_blockout_calendar_webview;
            WebView webView = (WebView) b.a(view, i);
            if (webView != null) {
                return new FragmentStaticBlockoutCalendarBinding((FrameLayout) view, progressLoaderBlocking, webView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentStaticBlockoutCalendarBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentStaticBlockoutCalendarBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_static_blockout_calendar, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}

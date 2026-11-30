package com.disney.wdpro.ticketsandpasses.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.ticketsandpasses.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class FragmentTicketsAndPassesStaticBlockoutCalendarBinding implements a {
    public final VistaRadialLoader calendarVistaLoader;
    private final FrameLayout rootView;
    public final WebView staticBlockoutCalendarWebview;

    private FragmentTicketsAndPassesStaticBlockoutCalendarBinding(FrameLayout frameLayout, VistaRadialLoader vistaRadialLoader, WebView webView) {
        this.rootView = frameLayout;
        this.calendarVistaLoader = vistaRadialLoader;
        this.staticBlockoutCalendarWebview = webView;
    }

    public static FragmentTicketsAndPassesStaticBlockoutCalendarBinding bind(View view) {
        int i = R.id.calendar_vista_loader;
        VistaRadialLoader vistaRadialLoaderA = b.a(view, i);
        if (vistaRadialLoaderA != null) {
            i = R.id.static_blockout_calendar_webview;
            WebView webView = (WebView) b.a(view, i);
            if (webView != null) {
                return new FragmentTicketsAndPassesStaticBlockoutCalendarBinding((FrameLayout) view, vistaRadialLoaderA, webView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentTicketsAndPassesStaticBlockoutCalendarBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentTicketsAndPassesStaticBlockoutCalendarBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_tickets_and_passes_static_blockout_calendar, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}

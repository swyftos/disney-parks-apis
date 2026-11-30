package com.disney.wdpro.ticketsandpasses.ui.fragments;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.disney.wdpro.analytics.t;
import com.disney.wdpro.commons.f;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.radial_spinner.d;
import com.disney.wdpro.support.radial_spinner.g;
import com.disney.wdpro.support.radial_spinner.h;
import com.disney.wdpro.support.radial_spinner.i;
import com.disney.wdpro.support.util.u;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Description;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Feature;
import com.disney.wdpro.ticketsandpasses.ui.R;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.webView.WebViewInstrumentationCallbacks;
import java.util.Collections;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Instrumented
public final class TicketsAndPassesStaticBlockoutCalendarFragment extends f {
    private static final String KEY_CALENDAR_DESCRIPTION = "calendarLinkDescription";
    private static final String KEY_CALENDAR_LINK_URL = "calendarLinkUrl";
    private static final String KEY_MOBILE_HEADER = "mobileHeader";
    private View baseView;
    private VistaRadialLoader vistaLoader;
    private WebView webViewStaticBlockoutCalendar;

    private void loadBlockoutCalendar() {
        String string = getArguments().getString(KEY_CALENDAR_LINK_URL);
        this.webViewStaticBlockoutCalendar.getSettings().setJavaScriptEnabled(true);
        this.webViewStaticBlockoutCalendar.getSettings().setDomStorageEnabled(true);
        WebView webView = this.webViewStaticBlockoutCalendar;
        WebViewInstrumentationCallbacks.loadUrlCalled(webView);
        webView.loadUrl(string);
        this.webViewStaticBlockoutCalendar.setWebViewClient(new WebViewClient() { // from class: com.disney.wdpro.ticketsandpasses.ui.fragments.TicketsAndPassesStaticBlockoutCalendarFragment.1
            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView2, String str) {
                TicketsAndPassesStaticBlockoutCalendarFragment.this.vistaLoader.stop();
                TicketsAndPassesStaticBlockoutCalendarFragment.this.vistaLoader.setVisibility(8);
            }
        });
    }

    public static TicketsAndPassesStaticBlockoutCalendarFragment newInstance(Feature feature) {
        return newInstance((String) feature.getValue().c(), ((Description) ((Map) feature.getDescriptions().c()).get(KEY_MOBILE_HEADER)).getText());
    }

    private void setupVistaLoader() {
        this.vistaLoader.i(new g("genie_loader.json", (i) null, h.MEDIUM, com.disney.wdpro.support.radial_spinner.f.STACKED, d.LOTTIE, (Function0) null, (Function0) null), new com.disney.wdpro.support.radial_spinner.a("LoadingView", TicketsAndPassesStaticBlockoutCalendarFragment.class.getSimpleName(), t.c.COMMERCE, t.b.FULL, Collections.EMPTY_MAP));
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    protected CharSequence getTitle() {
        return getArguments().getString(KEY_CALENDAR_DESCRIPTION);
    }

    public void onActivityCreated(Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(bundle);
        if (getActivity() != null) {
            getActivity().getStackComponent().c(getTitle());
        }
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_tickets_and_passes_static_blockout_calendar, viewGroup, false);
        this.vistaLoader = viewInflate.findViewById(R.id.calendar_vista_loader);
        this.webViewStaticBlockoutCalendar = (WebView) viewInflate.findViewById(R.id.static_blockout_calendar_webview);
        setupVistaLoader();
        loadBlockoutCalendar();
        return viewInflate;
    }

    public void onDetach() {
        super/*androidx.fragment.app.Fragment*/.onDetach();
    }

    public void onResume() {
        super.onResume();
        u.b(getActivity());
        View view = this.baseView;
        if (view != null) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.disney.wdpro.ticketsandpasses.ui.fragments.TicketsAndPassesStaticBlockoutCalendarFragment.2
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                @SuppressLint({"NewApi"})
                public void onGlobalLayout() {
                    TicketsAndPassesStaticBlockoutCalendarFragment.this.baseView.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                }
            });
        }
    }

    public void onViewCreated(View view, Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        this.baseView = view;
        this.vistaLoader.u();
        this.vistaLoader.setVisibility(0);
    }

    public static TicketsAndPassesStaticBlockoutCalendarFragment newInstance(String str, String str2) {
        TicketsAndPassesStaticBlockoutCalendarFragment ticketsAndPassesStaticBlockoutCalendarFragment = new TicketsAndPassesStaticBlockoutCalendarFragment();
        Bundle bundle = new Bundle();
        bundle.putString(KEY_CALENDAR_LINK_URL, str);
        bundle.putString(KEY_CALENDAR_DESCRIPTION, str2);
        ticketsAndPassesStaticBlockoutCalendarFragment.setArguments(bundle);
        return ticketsAndPassesStaticBlockoutCalendarFragment;
    }
}

package com.disney.wdpro.apcommerce.ui.fragments;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.apcommerce.R;
import com.disney.wdpro.base_sales_ui_lib.activities.SalesActivity;
import com.disney.wdpro.base_sales_ui_lib.fragments.CommonFragmentActions;
import com.disney.wdpro.base_sales_ui_lib.views.ProgressLoaderBlocking;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Description;
import com.disney.wdpro.ticketsandpasses.service.model.evas.Feature;
import com.google.common.base.s;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.newrelic.agent.android.webView.WebViewInstrumentationCallbacks;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Instrumented
public final class StaticBlockoutCalendarFragment extends Fragment implements TraceFieldInterface {
    private static final String KEY_CALENDAR_DESCRIPTION = "calendarLinkDescription";
    private static final String KEY_CALENDAR_LINK_URL = "calendarLinkUrl";
    private static final String KEY_FRAGMENT_TAG = "fragmentTag";
    private static final String MUST_IMPLEMENT_COMMON_FRAGMENT_ACTIONS = " must implement CommonFragmentActions";
    public Trace _nr_trace;
    private CommonFragmentActions actionListener;
    private String calendarLinkUrl;
    private ProgressLoaderBlocking progressLoaderBlocking;
    private WebView webViewStaticBlockoutCalendar;

    private CharSequence getFragmentTag() {
        return getArguments().getString(KEY_FRAGMENT_TAG);
    }

    private CharSequence getTitle() {
        return getArguments().getString(KEY_CALENDAR_DESCRIPTION);
    }

    private void loadBlockoutCalendar() {
        this.progressLoaderBlocking.setVisibility(0);
        this.webViewStaticBlockoutCalendar.getSettings().setJavaScriptEnabled(true);
        this.webViewStaticBlockoutCalendar.getSettings().setDomStorageEnabled(true);
        WebView webView = this.webViewStaticBlockoutCalendar;
        String str = this.calendarLinkUrl;
        WebViewInstrumentationCallbacks.loadUrlCalled(webView);
        webView.loadUrl(str);
        this.webViewStaticBlockoutCalendar.setWebViewClient(new WebViewClient() { // from class: com.disney.wdpro.apcommerce.ui.fragments.StaticBlockoutCalendarFragment.1
            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView2, String str2) {
                StaticBlockoutCalendarFragment.this.progressLoaderBlocking.setVisibility(8);
            }
        });
    }

    public static StaticBlockoutCalendarFragment newInstance(Feature feature, String str) {
        s.t(feature, "staticCalendar should not be null.");
        StaticBlockoutCalendarFragment staticBlockoutCalendarFragment = new StaticBlockoutCalendarFragment();
        Bundle bundle = new Bundle();
        bundle.putString(KEY_CALENDAR_LINK_URL, (String) feature.getValue().c());
        bundle.putString(KEY_CALENDAR_DESCRIPTION, ((Description) ((Map) feature.getDescriptions().c()).get("mobileHeader")).getText());
        bundle.putString(KEY_FRAGMENT_TAG, str);
        staticBlockoutCalendarFragment.setArguments(bundle);
        return staticBlockoutCalendarFragment;
    }

    private void setTitle(CharSequence charSequence, View view) {
        CommonFragmentActions commonFragmentActions = this.actionListener;
        if (commonFragmentActions == null || charSequence == null) {
            return;
        }
        commonFragmentActions.setTitle(charSequence, view);
    }

    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (getActivity() instanceof SalesActivity) {
            getActivity().showHeaderTitle();
            getActivity().setScreenTitleContentDescription(getTitle().toString());
            getActivity().getStackComponent().hideDismissNavigation();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Context context) {
        super.onAttach(context);
        try {
            this.actionListener = (CommonFragmentActions) context;
        } catch (ClassCastException unused) {
            throw new ClassCastException(getActivity().toString() + MUST_IMPLEMENT_COMMON_FRAGMENT_ACTIONS);
        }
    }

    public void onCreate(Bundle bundle) {
        TraceMachine.startTracing("StaticBlockoutCalendarFragment");
        try {
            TraceMachine.enterMethod(this._nr_trace, "StaticBlockoutCalendarFragment#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "StaticBlockoutCalendarFragment#onCreate", (ArrayList) null);
        }
        super.onCreate(bundle);
        this.calendarLinkUrl = getArguments().getString(KEY_CALENDAR_LINK_URL);
        TraceMachine.exitMethod();
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "StaticBlockoutCalendarFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "StaticBlockoutCalendarFragment#onCreateView", (ArrayList) null);
        }
        View viewInflate = layoutInflater.inflate(R.layout.fragment_static_blockout_calendar, viewGroup, false);
        this.progressLoaderBlocking = (ProgressLoaderBlocking) viewInflate.findViewById(R.id.progress_loader_blocking);
        this.webViewStaticBlockoutCalendar = (WebView) viewInflate.findViewById(R.id.static_blockout_calendar_webview);
        setTitle(getTitle(), viewInflate);
        TraceMachine.exitMethod();
        return viewInflate;
    }

    public void onStart() {
        super.onStart();
        loadBlockoutCalendar();
    }

    protected void onStop() {
        super.onStop();
    }
}

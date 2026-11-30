package com.disney.wdpro.commons;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.m0;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.sticky.StickyEventListener;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.squareup.otto.StickyEventBus;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes35.dex */
@Instrumented
public abstract class f extends Fragment implements StickyEventListener, bn.b, dagger.android.h, dn.a, TraceFieldInterface {
    private static final String STICKY_LISTENER_ID = "STICKY_LISTENER_ID";
    public Trace _nr_trace;

    @Inject
    public com.disney.wdpro.analytics.k analyticsHelper;

    @Inject
    dagger.android.f<Object> androidInjector;

    @Inject
    public AuthenticationManager authenticationManager;

    @Inject
    public StickyEventBus bus;
    protected com.disney.wdpro.aligator.c childNavigator;

    @Inject
    public com.disney.wdpro.analytics.o crashHelper;
    private String dynamicScreenId;
    private String dynamicScreenKey;

    @Inject
    public com.disney.wdpro.aligator.c.b navigationListener;
    private String screenKey;

    @Inject
    protected Optional<dn.b> screenReporter;

    @Inject
    dn.c screenReporterLifecycleObserver;
    private String stickyListenerId;
    private List<m0<?>> liveDatas = new ArrayList();
    private boolean isScreenNameAutoSent = true;

    private void inject() {
        ComponentCallbacks2 application;
        androidx.fragment.app.r activity = getActivity();
        if (activity == null || (application = activity.getApplication()) == null) {
            return;
        }
        com.disney.wdpro.commons.di.a aVarA = ((com.disney.wdpro.commons.di.b) application).A();
        this.bus = aVarA.getStickyEventBus();
        this.authenticationManager = aVarA.getAuthenticationManager();
        this.analyticsHelper = aVarA.getAnalyticsHelper();
        this.crashHelper = aVarA.a();
        this.navigationListener = aVarA.d();
        this.screenReporter = aVarA.c();
        this.screenReporterLifecycleObserver = aVarA.e();
    }

    private void trackPage() {
        this.analyticsHelper.d(getAnalyticsPageName(), getClass().getSimpleName(), this.analyticsHelper.r());
    }

    public void _nr_setTrace(Trace trace) {
        try {
            this._nr_trace = trace;
        } catch (Exception unused) {
        }
    }

    public dagger.android.b<Object> androidInjector() {
        return this.androidInjector;
    }

    protected void disableViews(Class... clsArr) {
        y.a((ViewGroup) getView(), false, clsArr);
    }

    protected void enableViews(Class... clsArr) {
        y.a((ViewGroup) getView(), true, clsArr);
    }

    public abstract String getAnalyticsPageName();

    @Override // dn.a
    public String getDynamicScreenId() {
        return this.dynamicScreenId;
    }

    @Override // dn.a
    public String getDynamicScreenKey() {
        return this.dynamicScreenKey;
    }

    @Override // dn.a
    public String getScreenKey() {
        return this.screenKey;
    }

    public String getStickyListenerId() {
        return this.stickyListenerId;
    }

    protected boolean isManualInjectionNeeded() {
        return false;
    }

    @Override // dn.a
    public boolean isScreenNameAutoSent() {
        return this.isScreenNameAutoSent;
    }

    protected <T> m0<T> manage(m0<T> m0Var) {
        this.liveDatas.add(m0Var);
        return m0Var;
    }

    @Override // bn.b
    public void navigate(String str, NavigationEntry navigationEntry) {
        this.childNavigator.o(navigationEntry);
    }

    public void onAttach(Context context) {
        if (isManualInjectionNeeded()) {
            inject();
        } else {
            dagger.android.support.a.b(this);
        }
        super.onAttach(context);
    }

    public void onCreate(Bundle bundle) {
        TraceMachine.startTracing("BaseFragment");
        try {
            TraceMachine.enterMethod(this._nr_trace, "BaseFragment#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "BaseFragment#onCreate", (ArrayList) null);
        }
        super.onCreate(bundle);
        this.childNavigator = new com.disney.wdpro.aligator.c(this, bundle, q.fragment_container, this.navigationListener);
        if (bundle == null) {
            this.stickyListenerId = getClass().getSimpleName() + AnalyticsContextData.COLON_SYMBOL + System.currentTimeMillis();
        } else {
            this.stickyListenerId = bundle.getString(STICKY_LISTENER_ID);
        }
        getLifecycle().a(this.screenReporterLifecycleObserver);
        TraceMachine.exitMethod();
    }

    public void onDestroyView() {
        Iterator<m0<?>> it = this.liveDatas.iterator();
        while (it.hasNext()) {
            it.next().removeObservers(this);
        }
        super.onDestroyView();
    }

    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (z) {
            return;
        }
        trackPage();
    }

    public void onPause() {
        super.onPause();
        this.bus.unregister(this);
    }

    public void onResume() {
        super.onResume();
        this.bus.register(this);
        if (isHidden()) {
            return;
        }
        trackPage();
    }

    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putString(STICKY_LISTENER_ID, this.stickyListenerId);
        this.childNavigator.s(bundle);
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    public void setDynamicScreenId(String str) {
        this.dynamicScreenId = str;
    }

    public void setDynamicScreenKey(String str) {
        this.dynamicScreenKey = str;
    }

    public void setScreenKey(String str) {
        this.screenKey = str;
    }

    public void setScreenNameAutoSent(boolean z) {
        this.isScreenNameAutoSent = z;
    }

    @Override // bn.b
    public void navigate(String str) {
        this.childNavigator.o(new IntentNavigationEntry.b(new Intent("android.intent.action.VIEW", Uri.parse(str))).m());
    }
}

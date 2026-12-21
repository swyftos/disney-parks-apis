package com.disney.wdpro.commons;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.di.CommonsComponent;
import com.disney.wdpro.commons.di.CommonsComponentProvider;
import com.disney.wdpro.commons.navigation.NavigationExecutor;
import com.disney.wdpro.commons.screenreporter.ScreenReporter;
import com.disney.wdpro.commons.screenreporter.ScreenReporterLifecycleObserver;
import com.disney.wdpro.commons.screenreporter.ScreenReportingData;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.sticky.StickyEventListener;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.squareup.otto.StickyEventBus;
import dagger.android.AndroidInjector;
import dagger.android.DispatchingAndroidInjector;
import dagger.android.HasAndroidInjector;
import dagger.android.support.AndroidSupportInjection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Instrumented
public abstract class BaseFragment extends Fragment implements StickyEventListener, NavigationExecutor, HasAndroidInjector, ScreenReportingData, TraceFieldInterface {
    public Trace _nr_trace;

    @Inject
    public AnalyticsHelper analyticsHelper;

    @Inject
    DispatchingAndroidInjector<Object> androidInjector;

    @Inject
    public AuthenticationManager authenticationManager;

    @Inject
    public StickyEventBus bus;
    protected Navigator childNavigator;

    @Inject
    public CrashHelper crashHelper;
    private String dynamicScreenId;
    private String dynamicScreenKey;

    @Inject
    public Navigator.NavigationListener navigationListener;
    private String screenKey;

    @Inject
    protected Optional<ScreenReporter> screenReporter;

    @Inject
    ScreenReporterLifecycleObserver screenReporterLifecycleObserver;
    private String stickyListenerId;
    private List<LiveData<?>> liveDatas = new ArrayList();
    private boolean isScreenNameAutoSent = true;

    public void _nr_setTrace(Trace trace) {
        try {
            this._nr_trace = trace;
        } catch (Exception unused) {
        }
    }

    public abstract String getAnalyticsPageName();

    protected boolean isManualInjectionNeeded() {
        return false;
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    private void inject() {
        ComponentCallbacks2 application;
        FragmentActivity activity = getActivity();
        if (activity == null || (application = activity.getApplication()) == null) {
            return;
        }
        CommonsComponent commonsComponent = ((CommonsComponentProvider) application).getCommonsComponent();
        this.bus = commonsComponent.getStickyEventBus();
        this.authenticationManager = commonsComponent.getAuthenticationManager();
        this.analyticsHelper = commonsComponent.getAnalyticsHelper();
        this.crashHelper = commonsComponent.getCrashHelper();
        this.navigationListener = commonsComponent.getNavigationListener();
        this.screenReporter = commonsComponent.getScreenReporter();
        this.screenReporterLifecycleObserver = commonsComponent.getScreenReporterLifecycleObserver();
    }

    public void onAttach(Context context) {
        if (isManualInjectionNeeded()) {
            inject();
        } else {
            AndroidSupportInjection.inject(this);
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
        this.childNavigator = new Navigator(this, bundle, R$id.fragment_container, this.navigationListener);
        if (bundle == null) {
            this.stickyListenerId = getClass().getSimpleName() + ":" + System.currentTimeMillis();
        } else {
            this.stickyListenerId = bundle.getString("STICKY_LISTENER_ID");
        }
        getLifecycle().addObserver(this.screenReporterLifecycleObserver);
        TraceMachine.exitMethod();
    }

    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putString("STICKY_LISTENER_ID", this.stickyListenerId);
        this.childNavigator.saveInstanceState(bundle);
    }

    protected <T> LiveData<T> manage(LiveData<T> liveData) {
        this.liveDatas.add(liveData);
        return liveData;
    }

    public void onDestroyView() {
        Iterator<LiveData<?>> it = this.liveDatas.iterator();
        while (it.hasNext()) {
            it.next().removeObservers(this);
        }
        super.onDestroyView();
    }

    private void trackPage() {
        this.analyticsHelper.trackStateWithSTEM(getAnalyticsPageName(), getClass().getSimpleName(), this.analyticsHelper.getDefaultContext());
    }

    public void onResume() {
        super.onResume();
        this.bus.register(this);
        if (isHidden()) {
            return;
        }
        trackPage();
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

    @Override // com.disney.wdpro.sticky.StickyEventListener
    public String getStickyListenerId() {
        return this.stickyListenerId;
    }

    @Override // com.disney.wdpro.commons.navigation.NavigationExecutor
    public void navigate(String str, NavigationEntry navigationEntry) {
        this.childNavigator.navigateTo((NavigationEntry<?>) navigationEntry);
    }

    @Override // dagger.android.HasAndroidInjector
    public AndroidInjector<Object> androidInjector() {
        return this.androidInjector;
    }

    @Override // com.disney.wdpro.commons.screenreporter.ScreenReportingData
    public String getScreenKey() {
        return this.screenKey;
    }

    @Override // com.disney.wdpro.commons.screenreporter.ScreenReportingData
    public String getDynamicScreenKey() {
        return this.dynamicScreenKey;
    }

    @Override // com.disney.wdpro.commons.screenreporter.ScreenReportingData
    public String getDynamicScreenId() {
        return this.dynamicScreenId;
    }

    @Override // com.disney.wdpro.commons.screenreporter.ScreenReportingData
    public boolean isScreenNameAutoSent() {
        return this.isScreenNameAutoSent;
    }
}
